package responseToBean;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBIntrospector;

import generatedClasses.IPAddress;
import generatedClasses.IPAddressSetOrRangeOrMask;
import generatedClasses.NAAssignedAddress;
import generatedClasses.NAServiceUsage;
import generatedClasses.ResponseRecord;
import generatedClasses.TimeSpan;
import hibernateRspWithControlDaos.Tipo17InfoIpYPuertosDAO;
import utilities.JAXBClassNamesConstants;
import utilities.Utiles;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo17InfoIpYPuertosDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo17DAO {
	public List<Tipo17InfoIpYPuertosDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo17InfoIpYPuertosDAO> listOfCustomTipoDAO = new ArrayList<Tipo17InfoIpYPuertosDAO>();
		for (ResponseRecord responseRecord : responseRecordList) {	
			//Generamos un objeto con las partes comunes de un Record para que los diferentes NAAssignedAddress los almacenen.
			Tipo17InfoIpYPuertosDAO commonInfo = new Tipo17InfoIpYPuertosDAO();
			//FIXME FCG pendiente pruebas version 2.2.0
			//commonInfo.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? "" : responseRecord.getRecordNumber().toString());
			commonInfo.setRECORD_NUMBER(responseRecord.getRecordNumber()== null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ));
			if(responseRecord.getAdditionalInformation() != null) {
				commonInfo.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
				commonInfo.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
			}
			NAServiceUsage naServiceUsage;
			try{
				naServiceUsage= responseRecord.getRecordPayload().getNetworkAccess().getNaServiceUsage();
				if(naServiceUsage == null) throw new Exception();
			}catch(Exception e){
				Tipo17InfoIpYPuertosDAO customTipo17InfoIpYPuertosDAO = new Tipo17InfoIpYPuertosDAO();
				customTipo17InfoIpYPuertosDAO.setRECORD_NUMBER(commonInfo.getRECORD_NUMBER());
				customTipo17InfoIpYPuertosDAO.setADDITIONAL_CONTACT_INFO(commonInfo.getADDITIONAL_CONTACT_INFO());
				customTipo17InfoIpYPuertosDAO.setADDITIONAL_OTHER_INFO(commonInfo.getADDITIONAL_OTHER_INFO());
				listOfCustomTipoDAO.add(customTipo17InfoIpYPuertosDAO);
				continue;
			}
			commonInfo.setNUMERO_LINEA_GPRS(naServiceUsage.getGprsInformation()   == null ||naServiceUsage.getGprsInformation().getMSISDN() == null ? null : naServiceUsage.getGprsInformation().getMSISDN());
			commonInfo.setNUMERO_LINEA_ADSL(naServiceUsage.getDialUpInformation() == null || naServiceUsage.getDialUpInformation().getDiallingNumber() == null ? null : naServiceUsage.getDialUpInformation().getDiallingNumber());

			TimeSpan interval = naServiceUsage.getInterval();
			if(interval != null){
				commonInfo.setFECHA_INICIO_ASIGN_IP(interval.getStartTime() == null ? null : interval.getStartTime());
				commonInfo.setFECHA_FIN_ASIGN_IP(interval.getEndTime() == null ? null : interval.getEndTime());
				commonInfo.setDURACION_ASIGN_IP(interval.getDurationTime() == null ? null : String.valueOf(interval.getDurationTime().intValue()));
			}


			if(naServiceUsage.getNaAssignedAddress()!=null && naServiceUsage.getNaAssignedAddress().getNAAssignedAddress() != null && naServiceUsage.getNaAssignedAddress().getNAAssignedAddress().size()>0){



				for(NAAssignedAddress nAssignedAddress : naServiceUsage.getNaAssignedAddress().getNAAssignedAddress()) {
					//Generamos un nuevo registro con toda la informacion que tenemos tras el Unmarshall. 
					Tipo17InfoIpYPuertosDAO customTipo17InfoIpYPuertosDAO = new Tipo17InfoIpYPuertosDAO();
					customTipo17InfoIpYPuertosDAO.setRECORD_NUMBER(commonInfo.getRECORD_NUMBER());
					customTipo17InfoIpYPuertosDAO.setADDITIONAL_CONTACT_INFO(commonInfo.getADDITIONAL_CONTACT_INFO());
					customTipo17InfoIpYPuertosDAO.setADDITIONAL_OTHER_INFO(commonInfo.getADDITIONAL_OTHER_INFO());
					customTipo17InfoIpYPuertosDAO.setFECHA_INICIO_ASIGN_IP(commonInfo.getFECHA_INICIO_ASIGN_IP());
					customTipo17InfoIpYPuertosDAO.setFECHA_FIN_ASIGN_IP(commonInfo.getFECHA_FIN_ASIGN_IP());
					customTipo17InfoIpYPuertosDAO.setDURACION_ASIGN_IP(commonInfo.getDURACION_ASIGN_IP());
					customTipo17InfoIpYPuertosDAO.setNUMERO_LINEA_GPRS(commonInfo.getNUMERO_LINEA_GPRS());
					customTipo17InfoIpYPuertosDAO.setNUMERO_LINEA_ADSL(commonInfo.getNUMERO_LINEA_ADSL());
					//Tratar List<Object> y conseguir almacenar el puertño asignado, fechas etc.
					List<IPAddress> ipAddresses = new ArrayList<IPAddress>();
					//Recibimos de un NAAssignedAddress tendremos una Lista de Objects, Dentro habrá IPAddress,BigInteger y TimeSpan.
					for(Object object : nAssignedAddress.getAddressSetOrRangeOrMaskAndPortNumberAndAddressType()) {
						String tipoDeClase = ((JAXBElement<?>) object).getDeclaredType().getName();
						//Dentro de los IPAddressSetOrRangeOrMaskName tendremos datos de IP.
						if(JAXBClassNamesConstants.IPAddressSetOrRangeOrMaskName.equals(tipoDeClase)) {
							IPAddressSetOrRangeOrMask ipMask = (IPAddressSetOrRangeOrMask) JAXBIntrospector.getValue(object);
							if(ipMask.getSet() != null && ipMask.getSet().getIPAddress() != null) {
								ipAddresses = ipMask.getSet().getIPAddress();
							}
							if(ipMask.getRange() != null  ) {
								if(ipMask.getRange().getPrefix() != null)
									customTipo17InfoIpYPuertosDAO.setIPV6_CON_RANGO(ipMask.getRange().getPrefix().getIPv6BinaryAddress() == null ? null : Utiles.bytesToHex(ipMask.getRange().getPrefix().getIPv6BinaryAddress()));
								customTipo17InfoIpYPuertosDAO.setRANGO_IPV6(ipMask.getRange().getSubnetlength() == 0 ? null : String.valueOf(ipMask.getRange().getSubnetlength()));
							}
						}else if(JAXBClassNamesConstants.BigIntegerName.equals(tipoDeClase)) {
							BigInteger bigInteger = (BigInteger) JAXBIntrospector.getValue(object);
							customTipo17InfoIpYPuertosDAO.setPUERTO_ASIGNADO(bigInteger.toString());

							//Si nos llega un TimeSpan serán los tiempos de Fecha de Inicio y Fin de asignacion PUERTO
						}else if(JAXBClassNamesConstants.TimeSpanName.equals(tipoDeClase)) {
							TimeSpan timeSpan = (TimeSpan) JAXBIntrospector.getValue(object);
							customTipo17InfoIpYPuertosDAO.setFECHA_INICIO_ASIGN_PUERTO(timeSpan.getStartTime() == null ? null : timeSpan.getStartTime());
							customTipo17InfoIpYPuertosDAO.setFECHA_FIN_ASIGN_PUERTO(timeSpan.getEndTime() == null ? null : timeSpan.getEndTime());
						}
					}
					//Insertamos al final para poder tener toda la informacion de PUERTO_ASIGNADO y FECHAS de asignacion de PUERTO rellenas.
					for(IPAddress address : ipAddresses) {
						//TODO: Formater ips que vienen en hexadecimal ya
						Tipo17InfoIpYPuertosDAO customTipo17InfoIpYPuertosDAOAux = new Tipo17InfoIpYPuertosDAO();
						
						customTipo17InfoIpYPuertosDAOAux.setRECORD_NUMBER(customTipo17InfoIpYPuertosDAO.getRECORD_NUMBER());
						customTipo17InfoIpYPuertosDAOAux.setADDITIONAL_CONTACT_INFO(customTipo17InfoIpYPuertosDAO.getADDITIONAL_CONTACT_INFO());
						customTipo17InfoIpYPuertosDAOAux.setADDITIONAL_OTHER_INFO(customTipo17InfoIpYPuertosDAO.getADDITIONAL_OTHER_INFO());
						customTipo17InfoIpYPuertosDAOAux.setFECHA_INICIO_ASIGN_IP(customTipo17InfoIpYPuertosDAO.getFECHA_INICIO_ASIGN_IP());
						customTipo17InfoIpYPuertosDAOAux.setFECHA_FIN_ASIGN_IP(customTipo17InfoIpYPuertosDAO.getFECHA_FIN_ASIGN_IP());
						customTipo17InfoIpYPuertosDAOAux.setDURACION_ASIGN_IP(customTipo17InfoIpYPuertosDAO.getDURACION_ASIGN_IP());
						customTipo17InfoIpYPuertosDAOAux.setNUMERO_LINEA_GPRS(customTipo17InfoIpYPuertosDAO.getNUMERO_LINEA_GPRS());
						customTipo17InfoIpYPuertosDAOAux.setNUMERO_LINEA_ADSL(customTipo17InfoIpYPuertosDAO.getNUMERO_LINEA_ADSL());
						
						customTipo17InfoIpYPuertosDAOAux.setIPV6_CON_RANGO(customTipo17InfoIpYPuertosDAO.getIPV6_CON_RANGO());
						customTipo17InfoIpYPuertosDAOAux.setRANGO_IPV6(customTipo17InfoIpYPuertosDAO.getRANGO_IPV6());
						customTipo17InfoIpYPuertosDAOAux.setPUERTO_ASIGNADO(customTipo17InfoIpYPuertosDAO.getPUERTO_ASIGNADO());
						customTipo17InfoIpYPuertosDAOAux.setFECHA_INICIO_ASIGN_PUERTO(customTipo17InfoIpYPuertosDAO.getFECHA_INICIO_ASIGN_PUERTO());
						customTipo17InfoIpYPuertosDAOAux.setFECHA_FIN_ASIGN_PUERTO(customTipo17InfoIpYPuertosDAO.getFECHA_FIN_ASIGN_PUERTO());
						
						customTipo17InfoIpYPuertosDAOAux.setIPV4((address.getIPv4BinaryAddress() == null) ? null : Utiles.bytesToHex(address.getIPv4BinaryAddress()));
						customTipo17InfoIpYPuertosDAOAux.setIPV6((address.getIPv6BinaryAddress() == null) ? null : Utiles.bytesToHex(address.getIPv6BinaryAddress()));
						listOfCustomTipoDAO.add(customTipo17InfoIpYPuertosDAOAux);
					}
					//Puede darse el caso de que no vengan Set en un IPAddress, por ello insertaremos si nos ha venido un rango dentro de ipMask.
					if(customTipo17InfoIpYPuertosDAO.getRANGO_IPV6() == null|| customTipo17InfoIpYPuertosDAO.getIPV6_CON_RANGO() == null || ipAddresses.size()==0) {
						
						listOfCustomTipoDAO.add(customTipo17InfoIpYPuertosDAO);
					}
				}

			}else{
				Tipo17InfoIpYPuertosDAO customTipo17InfoIpYPuertosDAO = new Tipo17InfoIpYPuertosDAO();
				customTipo17InfoIpYPuertosDAO.setRECORD_NUMBER(commonInfo.getRECORD_NUMBER());
				customTipo17InfoIpYPuertosDAO.setADDITIONAL_CONTACT_INFO(commonInfo.getADDITIONAL_CONTACT_INFO());
				customTipo17InfoIpYPuertosDAO.setADDITIONAL_OTHER_INFO(commonInfo.getADDITIONAL_OTHER_INFO());
				customTipo17InfoIpYPuertosDAO.setFECHA_INICIO_ASIGN_IP(commonInfo.getFECHA_INICIO_ASIGN_IP());
				customTipo17InfoIpYPuertosDAO.setFECHA_FIN_ASIGN_IP(commonInfo.getFECHA_FIN_ASIGN_IP());
				customTipo17InfoIpYPuertosDAO.setDURACION_ASIGN_IP(commonInfo.getDURACION_ASIGN_IP());
				customTipo17InfoIpYPuertosDAO.setNUMERO_LINEA_GPRS(commonInfo.getNUMERO_LINEA_GPRS());
				customTipo17InfoIpYPuertosDAO.setNUMERO_LINEA_ADSL(commonInfo.getNUMERO_LINEA_ADSL());
				listOfCustomTipoDAO.add(customTipo17InfoIpYPuertosDAO);
			}
			

		}
		return listOfCustomTipoDAO;
	}
}