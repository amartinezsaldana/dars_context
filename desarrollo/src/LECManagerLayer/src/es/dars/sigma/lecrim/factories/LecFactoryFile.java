package es.dars.sigma.lecrim.factories;

import es.dars.sigma.generic.interfaces.ResponseFileTypeInterface;
import es.dars.sigma.lecrim.interfaces.implement.LecResponseAckFileImpl;
import es.dars.sigma.lecrim.interfaces.implement.LecResponseCancelFileImpl;
import es.dars.sigma.lecrim.interfaces.implement.LecResponseErrorFileImpl;
import es.dars.sigma.lecrim.interfaces.implement.LecResponseMessageFileImpl;
import es.dars.sigma.lecrim.interfaces.implement.LecResponseStatusFileImpl;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.XmlFileConstants;

public class LecFactoryFile {

	/*
	 * File type, extensión del fichero para procesar (rqack, rpmsg)
	 */
	/**
	 * Método que devuelve la implementacion de la interfaz
	 * ResponseFileTypeInterface a partir de la extensión del fichero recibido
	 * 
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public ResponseFileTypeInterface getMgr(String fileName) throws Exception {

		String fileTypeExtension = getFileExtensionFromFileName(fileName);
		ResponseFileTypeInterface rspInterfacefileName = null;

		switch (fileTypeExtension) {
		case XmlFileConstants.RDHI_SUFFIX_REQUEST_ACKNOWLEDGEMENT_FILE:
			rspInterfacefileName = new LecResponseAckFileImpl();
			break;
		case XmlFileConstants.RDHI_SUFFIX_RESPONSE_MESSAGE_FILE:
			rspInterfacefileName = new LecResponseMessageFileImpl();
			break;
		case XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE:
			rspInterfacefileName = new LecResponseErrorFileImpl();
			break;
		case XmlFileConstants.RDHI_SUFFIX_CANCEL_ACKNOWLEDGEMENT_FILE:
			rspInterfacefileName = new LecResponseCancelFileImpl();
			break;
		case XmlFileConstants.RDHI_SUFFIX_STATUS_MESSAGE_FILE:
			rspInterfacefileName = new LecResponseStatusFileImpl();
			break;
		default:
			throw new Exception("Error al cargar la factoría de ficheros de LECRIM, el módulo ");
		}
		return rspInterfacefileName;
	}

	private String getFileExtensionFromFileName(String fileName) throws Exception {

		try {
			String xmlType = fileName.substring(fileName.lastIndexOf("_"), fileName.lastIndexOf(".")) + "."
					+ Constants.XML_EXTENSION;
			return xmlType;
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error al obtener la extensión del fichero desde fileName: " + e.getMessage());
			throw e;
		}
	}
}
