package managers;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.jms.JMSException;
import javax.naming.NamingException;

import es.dars.core.db.oracle.aq.topic.JmsConsumerOracleAQ;
import es.dars.core.db.oracle.aq.topic.JmsPublisherOracleAQ;
import exceptions.JmsAqException;
import messageTypes.SFIMessage;
import utilities.DBConfigObject;
import utilities.manager.AbstractMgr;

public class SFIAqMgr extends AbstractMgr{
	
	private JmsPublisherOracleAQ<SFIMessage> publisherSFI = null;
	private JmsConsumerOracleAQ<SFIMessage> consumerSFI = null;
	private List<String> recipientsSFI = null;
	
	
	/**
	 * Metodo que crea el objeto para poder publicar mensajes en la cola pasada por parametro
	 * La lista destinatarios sera el nombre del modulo que publica el mensaje para que sea consumido
	 * en su correspondiente hilo de ejecucion  
	 * 
	 * @param module
	 * @param queueName
	 * @throws Exception
	 */
	public void createPublisherSFI(String module, String queueName, DBConfigObject dbConfigObj) throws JmsAqException, Exception{
		try {			
			// Creamos el publicador de mensajes (TODO Cambiar parte de la contraseña cuando se arregle)		
			publisherSFI = new JmsPublisherOracleAQ<SFIMessage>(dbConfigObj.getUrl(), dbConfigObj.getUsername(), dbConfigObj.getPassword(), queueName);
				
			// Añadimos los destinatarios que consumiran los mensajes de la cola
			recipientsSFI = new ArrayList<String>();
			recipientsSFI.add(module);
			
			infoLog("Publicador creado con exito para la cola "+queueName+" con destinatario "+module);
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
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void createConsumerSFI(String queueName, DBConfigObject dbConfigObj) throws JmsAqException, Exception{
		try {
			// Creamos el consumidor de mensajes (TODO Cambiar parte de la contraseña cuando se arregle)
			consumerSFI = new JmsConsumerOracleAQ(dbConfigObj.getUrl(), dbConfigObj.getUsername(), dbConfigObj.getPassword(), queueName);
			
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
	public SFIMessage consumeMessageSFI(String consumerName) throws JmsAqException, Exception{
		SFIMessage message = null;
		
		try {
			//Consumimos el mensaje para el modulo correspondiente
			infoLog("Consumiendo mensaje en la cola para el destinatario "+consumerName);	
			message = consumerSFI.consumeQueue(consumerName);
		}catch(JMSException e) {
			infoErrorLog("Error al consumir el mensaje de la cola para el destinatario "+consumerName+". "+e.getMessage());
			throw new JmsAqException(e.getMessage());
		}
		catch(Exception e) {
			throw e;
		}
		
		return message;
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
	public void publishMessageSFI(int payloadId, int moduleId, int processType) throws JmsAqException, Exception{
		
		try {
			//Creamos el mensaje a publicar
			SFIMessage message = new SFIMessage(payloadId, moduleId, processType);
			
			//Publicamos el mensaje
			infoLog("Publicando mensaje "+payloadId+" en la cola");		
			publisherSFI.publishQueue(message, recipientsSFI, 0, 0);	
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
