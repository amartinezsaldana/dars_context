package managers.PreAlta.excel;


import java.sql.SQLException;

import javax.jms.JMSException;
import javax.naming.NamingException;

import aqjms.JmsExcelConsumerOracleAQ;
import aqjms.JmsExcelPublisherOracleAQ;
import exceptions.JmsAqException;
import utilities.DBConfigObject;
import utilities.manager.AbstractMgr;

public class PAExcelAqMgr extends AbstractMgr{
	
	private JmsExcelPublisherOracleAQ<ExcelMessage> publisher = null;
	private JmsExcelConsumerOracleAQ<ExcelMessage> consumer = null;
	
	
	/**
	 * Metodo que crea el objeto para poder publicar mensajes en la cola pasada por parametro
	 * La lista destinatarios sera el nombre del modulo que publica el mensaje para que sea consumido
	 * en su correspondiente hilo de ejecucion  
	 * 
	 * @param module
	 * @param queueName
	 * @throws Exception
	 */
	public void createPublisher(String queueName, DBConfigObject dbConfigObj) throws JmsAqException, Exception{
		try {			
			// Creamos el publicador de mensajes (TODO Cambiar parte de la contraseña cuando se arregle)		
			publisher = new JmsExcelPublisherOracleAQ<ExcelMessage>(dbConfigObj.getUrl(), dbConfigObj.getUsername(), dbConfigObj.getPassword(), queueName);
			
			infoLog("Publicador creado con exito para la cola "+queueName);
		}
		catch(SQLException | NamingException e) {
			infoErrorLog("Error inicializando el publicador de mensajes de la cola "+queueName+". "+e.getMessage());
			throw new JmsAqException(e.getMessage());
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	/**
	 * Metodo que crea el objeto para poder consumir mensajes de la pasada por parametro
	 * La lista destinatarios sera el nombre del modulo que publica el mensaje para que sea consumido
	 * en su correspondiente hilo de ejecucion 
	 * 
	 * @param queueName
	 * @throws Exception
	 */
	public void createConsumer(String queueName, DBConfigObject dbConfigObj) throws JmsAqException, Exception{
		try {
			// Creamos el consumidor de mensajes (TODO Cambiar parte de la contraseña cuando se arregle)
			consumer = new JmsExcelConsumerOracleAQ<ExcelMessage>(dbConfigObj.getUrl(), dbConfigObj.getUsername(), dbConfigObj.getPassword(), queueName);
			
			infoLog("Consumidor creado con exito para la cola "+queueName);
		} 
		catch (SQLException | NamingException e) {
			infoErrorLog("Error inicializando el consumidor de mensajes de la cola "+queueName+". "+e.getMessage() );
			throw new JmsAqException(e.getMessage());
		}
		catch(Exception e) {
			throw e;
		}
	}	
	

	/**
	 * Metodo que consumira el mensaje de la cola correspondiente para el destinatario pasado por parametro
	 * 
	 * @param consumerName
	 * @return
	 * @throws JmsAqException
	 * @throws Exception
	 */
	public void consumeMessage(String consumerName) throws JmsAqException, Exception{
		
		try {
			//Consumimos el mensaje para el modulo correspondiente
			infoLog("Consumiendo mensaje en la cola para el destinatario "+consumerName);	
			consumer.consumeQueue();
		}catch(JMSException e) {
			infoErrorLog("Error al consumir el mensaje de la cola para el destinatario "+consumerName+". "+e.getMessage());
			throw new JmsAqException(e.getMessage());
		}
		catch(Exception e) {
			throw e;
		}
	}	
	
	
	/**
	 * Metodo que sera llamado para realizar la publicacion de un mensaje en una cola
	 * 
	 * @param moduleName
	 * @param queueName
	 * @param payloadId
	 * @param moduleId
	 * @param processType
	 * @throws JmsAqException
	 * @throws Exception
	 */
	public void publishMessage(int excelId, int inFieldId, int crId) throws JmsAqException, Exception{
		
		try {
			//Creamos el mensaje a publicar
			ExcelMessage message = new ExcelMessage(excelId, inFieldId, crId);
			
			//Publicamos el mensaje
			infoLog("Publicando mensaje para el excel"+excelId+" en la cola");		
			publisher.publishQueue(message, 0);		
			infoLog("Mensaje publicado con éxito");
		}catch(JMSException | SQLException e) {
			infoErrorLog("Se ha producido un error al publicar el mensaje en la cola. "+e.getMessage());
			throw new JmsAqException(e.getMessage());
		}
		catch(Exception e) {
			throw e;
		}
	}

}
