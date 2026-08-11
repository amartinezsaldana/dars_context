package aqjms;

import java.io.Serializable;
import java.sql.SQLException;

import javax.jms.JMSException;
import javax.jms.ObjectMessage;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueConnectionFactory;
import javax.jms.QueueSender;
import javax.jms.QueueSession;
import javax.jms.Session;
import javax.naming.NamingException;

import es.dars.core.db.oracle.aq.topic.JmsPublisherOracleAQ;
import oracle.jdbc.pool.OracleDataSource;
import oracle.jms.AQjmsFactory;
import oracle.jms.AQjmsQueueSender;
import oracle.jms.AQjmsSession;

public class JmsExcelPublisherOracleAQ<T extends Serializable> extends JmsPublisherOracleAQ{

	private OracleDataSource _dataSource = null;
	private String _nombreCola = null;

	public JmsExcelPublisherOracleAQ(String dbUrl, String dbUserName, String dbUserPassword, String nombreCola)
			throws SQLException, NamingException {
		super(dbUrl, dbUserName, dbUserPassword, nombreCola);
		_nombreCola = nombreCola;
		createOracleDataSource(dbUrl, dbUserName, dbUserPassword);
	}

	public JmsExcelPublisherOracleAQ(OracleDataSource ods, String nombreCola) {
		super(ods, nombreCola);
		_nombreCola = nombreCola;
		_dataSource = ods;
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
	 * Método que obtiene una conexión a la cola de mensajes para poder
	 * interactuar con ella.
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
	 * Este método publica un mensaje en la cola. Donde se le pasa tanto el
	 * mensaje, como la lista de destinatarios y el número de segundos trascurridos
	 * los cuales si no se ha leído el mensaje expirará. Los mensajes expirados
	 * pasan a una cola de error, donde podemos verlos. Estos mensajes se deben
	 * purgar cuando ya no deseemos hacer nada con ellos.
	 * 
	 * MUY IMPORTANTE: si indicamos un tiempo de expriración 0 nunca expirarán los
	 * mensajes y podrán ser leídos en el momento que deseemos.
	 * 
	 * @return
	 * @throws JMSException
	 * @throws SQLException
	 */

	public void publishQueue(T mensajeT, int segundosExpirar) throws JMSException, SQLException {

		QueueConnection qConexion = null;
		QueueSession qSesion = null;
		Queue cola = null;
		QueueSender productor = null;
		ObjectMessage mensaje = null;

		// Obtenemos una conexión al Topic de mensajes y con ella
		// creamos una sesión.
		qConexion = getConnection();
		qSesion = qConexion.createQueueSession(true, Session.CLIENT_ACKNOWLEDGE);

		qConexion.start();

		// Dado el nombre del Topic y el usuario que puede acceder a él,
		// obtenemos una referencia al topic.
		cola = ((AQjmsSession) qSesion).getQueue(_dataSource.getUser(), _nombreCola);

		// Creamos un productor de mensajes del topic, pasándole
		// una referencia al topic.
		productor = ((AQjmsSession) qSesion).createSender(cola);

		// Creamos un mensaje y lo publicamos.
		mensaje = qSesion.createObjectMessage(mensajeT);

		// Asignamos un tiempo de expiración del mensaje en la cola en segundos.
		((AQjmsQueueSender) productor).setTimeToLive(segundosExpirar * 1000);

		// Publicamos el mensaje.
		((AQjmsQueueSender) productor).send(mensaje);

		// Cerramos la lectura de forma ordenada lo que provocará su
		// borrado de la cola de mensajes.
		qSesion.commit();

		// Cerramos la sesión y conexión a la cola de mensajes.
		qSesion.close();
		qConexion.close();

	}
}
