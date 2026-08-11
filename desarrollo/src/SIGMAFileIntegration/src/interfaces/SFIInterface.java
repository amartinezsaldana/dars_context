package interfaces;

import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import messageTypes.SFIMessage;

public interface SFIInterface {
	
	/**
	 * Metodo encargado de firmar las peticiones que se encuentren en PENDIENTE DE FIRMA
	 * 
	 * @param msg
	 * @throws Exception
	 */
	public void signRequests(SFIMessage msg) throws Exception;
	
	
	/**
	 * Metodo encargado de enviar las peticiones que se encuentren en PENDIENTE DE ENVIO
	 * 
	 * @param msg
	 * @throws Exception
	 */
	public void sendRequests(SFIMessage msg) throws Exception;

}
