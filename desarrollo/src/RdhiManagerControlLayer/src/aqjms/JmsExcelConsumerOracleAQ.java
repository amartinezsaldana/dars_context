package aqjms;

import java.io.Serializable;
import java.sql.SQLException;

import javax.jms.JMSException;
import javax.jms.ObjectMessage;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueConnectionFactory;
import javax.jms.QueueReceiver;
import javax.jms.QueueSession;
import javax.jms.Session;
import javax.naming.NamingException;

import core.Pa002ExcelFileBean;
import dars.sigma.generic.factories.ExcelRequestFactory;
import dars.sigma.generic.interfaces.ExcelRequestInterface;
import es.dars.core.db.oracle.aq.topic.JmsConsumerOracleAQ;
import managers.PreAlta.PreAltaMgr;
import managers.PreAlta.excel.ExcelMessage;
import managers.PreAlta.excel.ExcelRequestGenMgr;
import oracle.jdbc.pool.OracleDataSource;
import oracle.jms.AQjmsFactory;
import oracle.jms.AQjmsSession;
import utilities.DBConfigObject;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.SFIConstants;

public class JmsExcelConsumerOracleAQ<T extends Serializable> extends JmsConsumerOracleAQ{
	
	private OracleDataSource _dataSource = null;
	private String _nombreCola = null;

	public JmsExcelConsumerOracleAQ(String dbUrl, String dbUserName, String dbUserPassword, String nombreCola)
			throws SQLException, NamingException {
		super(dbUrl, dbUserName, dbUserPassword, nombreCola);
		_nombreCola = nombreCola;
		createOracleDataSource(dbUrl, dbUserName, dbUserPassword);
	}

	public JmsExcelConsumerOracleAQ(OracleDataSource ods, String nombreCola) {
		super(ods, nombreCola);
		_nombreCola = nombreCola;
		_dataSource = ods;
	}
	
	
	public JmsExcelConsumerOracleAQ(DBConfigObject dbConfigObj, String nombreCola) 
			throws SQLException, NamingException{
		super(dbConfigObj.getUrl(), dbConfigObj.getUsername(), dbConfigObj.getPassword(), nombreCola);
		_nombreCola = nombreCola;
		createOracleDataSource(dbConfigObj.getUrl(), dbConfigObj.getUsername(), dbConfigObj.getPassword());
	}

	/**
	 * Crea un objeto de tipo OracleDataSource con los datos de la conexion de base
	 * de datos recibidos de forma individual donde se ubica la cola de mensajes con
	 * la que vamos a intereactuar.
	 * 
	 * @param dbUrl
	 *            Url a la base de datos.
	 * @param dbUserName
	 *            Nombre de usuario de acceso a la base de datos.
	 * @param dbUserPassword
	 *            Password de usuario de acceso a la base de datos.
	 * @throws SQLException
	 * @throws NamingException
	 */
	private void createOracleDataSource(String dbUrl, String dbUserName, String dbUserPassword)
			throws SQLException, NamingException {
		_dataSource = new OracleDataSource();
		_dataSource.setURL(dbUrl);
		_dataSource.setUser(dbUserName);
		_dataSource.setPassword(dbUserPassword);
	}

	/**
	 * Método que obtiene una conexión a la cola de mensajes para poder interactuar
	 * con ella.
	 * 
	 * @return
	 * @throws JMSException
	 */
	private QueueConnection getConnection() throws JMSException {

		QueueConnectionFactory qFactoria = null;
		QueueConnection qConexion = null;

		// Obtenemos una factor?a de QueueConnection.
		qFactoria = AQjmsFactory.getQueueConnectionFactory(_dataSource);

		// Creamos una QueueConnection.
		qConexion = qFactoria.createQueueConnection();

		return qConexion;
	}

	/**
	 * Este metodo se pone a leer mensajes de la cola de forma bloqueante. Cuando
	 * lee uno se desbloquea y finaliza, devolviendo los datos del mismo (un
	 * mensaje).
	 * 
	 * @return
	 * @throws JMSException
	 */
	public void consumeQueue() throws JMSException {
		// Inicializamos variables.
		QueueConnection qConexion = null;
		QueueSession qSesion = null;
		QueueReceiver receiver = null;
		ObjectMessage mensaje = null;
		ExcelMessage excelMessage = null;
		
		try {
			// Obtenemos una conexión al Topic de mensajes y con ella
			// creamos una sesión.
			qConexion = getConnection();
			qSesion = qConexion.createQueueSession(true, Session.CLIENT_ACKNOWLEDGE);

			qConexion.start();

			// Iniciamos la cola.
			Queue cola = ((AQjmsSession) qSesion).getQueue(_dataSource.getUser(), _nombreCola);

			// Creamos un consumidor de mensajes del topic, pasándole
			// una referencia al topic e indicando el nombre del consumidor.
			receiver = ((AQjmsSession) qSesion).createReceiver(cola);
			mensaje = (ObjectMessage) receiver.receive(60000);

			// Procesamos el mensaje recibido de la cola.
			if(mensaje != null) {					
				Utiles.log.infoLog("Procesando el fichero Excel recibido");
				
				excelMessage = (ExcelMessage) (mensaje.getObject());
			
				PreAltaMgr prealtaMgr = new PreAltaMgr();
				ExcelRequestGenMgr excelReqGenMgr = new ExcelRequestGenMgr();

				/* Obtenemos la imlementacion correspondiente a partir del inputTypeId */
				ExcelRequestFactory excelReqFactory = new ExcelRequestFactory();
				ExcelRequestInterface excelReqInterface = excelReqFactory.getMgr(excelMessage.getInputTypeId());
				
				/* Recuperamos la informacion relacionada con el fichero Excel a procesar */
				Pa002ExcelFileBean excelData = excelReqGenMgr.getExcelDataFromId(excelMessage.getExcelId());
				
				/* Procesamos el Excel que recibimos de la cola */
				excelReqInterface.processExcel(excelMessage.getInputTypeId(), excelData, excelMessage.getCrId());
				
				/* Actualizamos el estado de la peticion de nuevo a Pendiente */
				prealtaMgr.updatePrealtaState((int)excelData.getPA002_PREALTA_ID(), Constants.PREALTA_PENDIENTE);
				
			}else {
				Utiles.log.infoLog("-- No hay mensajes disponibles para consumir en la cola de envío para el destinatario: "+SFIConstants.PREALTA_MODULE_NAME+" --");
			}

			// Cerramos la lectura de forma ordenada lo que provocará su
			// borrado de la cola de mensajes.
			qSesion.commit();

			// Cerramos la sesión y conexión a la cola de mensajes.
			qSesion.close();
			qConexion.close();
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Se ha producido un error en el procesamiento del Excel. Se procede a realizar el rollback.");
			// Cerramos la lectura de forma ordenada realizando un rollback reinsertando el
			// mensaje en la cola.
			qSesion.rollback();

			// Cerramos la sesión y conexión a la cola de mensajes.
			qSesion.close();
			qConexion.close();

			// Creamos y lanzamos la excepcion.
			JMSException jmsException = new JMSException(e.getMessage());
			throw jmsException;
		}
	}

}
