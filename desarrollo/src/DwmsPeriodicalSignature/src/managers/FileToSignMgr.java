package managers;

import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.IOUtils;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignResponse;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse;

import signatures.trustedX.CadesSignature;
import utilities.Utiles;
import utils.Constants;
import utils.Utils;

public class FileToSignMgr {
	
	public static void fileCreatedEvent(File createdFile) throws Exception{
		FileInputStream fis = null;
		try {
			Utiles.log.debugLog("Obteniendo tiempo inicial");
			long startTime = System.currentTimeMillis();
			
			//Utilizaremos el almacen de certificados si fuera definido en el fichero de configuracion
			if("true".equals(Utiles.readConfigWithException(Constants.USE_CACERTS))){
		        System.setProperty("javax.net.ssl.trustStore", Utiles.readConfigWithException(Constants.CACERTS_LOCATION));
		        System.setProperty("javax.net.ssl.trustStorePassword", Utiles.readConfigWithException(Constants.CACERTS_PASSWORD));
			}
			Utiles.log.debugLog("El fichero " + createdFile.getAbsolutePath() + " ha sido recibido");
			
			 //El Hash debe ser legible para que nos sirva, del mismo modo que se hace en SoapUI.
			Utiles.log.debugLog("Creamos el Hash SHA-512 del fichero a firmar");
			fis = new FileInputStream(createdFile);
			String readableHash = Utils.getReadableHash(IOUtils.toByteArray(fis), Constants.SHA_512);
	        fis.close();
			Utiles.log.debugLog("Hash: " + readableHash);
	        
			Utiles.log.debugLog("Comienza el firmado de CAdES-T");
			CadesSignature cadesSignature = new CadesSignature();
			SignResponse signResponse = cadesSignature.sign(readableHash.getBytes());

			Utiles.log.infoLog("Firma CAdES-T terminada con resultado: " + signResponse.getResult().getResultMajor());
			
			if(!Constants.CADES_T_RESULT_MAJOR.equals(signResponse.getResult().getResultMajor().getPath())){
				Exception e = new Exception("El proceso de firmado de CAdES-T ha fallado para el fichero de entrada " + createdFile.getName());
				throw e;
			}
			
			byte[] byteSignCadesT = signResponse.getSignatureObject().getBase64Signature().get_value();
			
			//Dormirmos el hilo dos segundos como nos aconsejaron entre la creacion de la firma y su actualizacion.
			Utiles.log.debugLog("Tiempo de espera entre el firmado y la actualizacion: "+ Utiles.readConfigWithException(Constants.TRUSTEDX_TIMEBETWEENSIGNANDUPDATE));
			TimeUnit.SECONDS.sleep(Integer.parseInt(Utiles.readConfigWithException(Constants.TRUSTEDX_TIMEBETWEENSIGNANDUPDATE)));
			
			//Actualizamos CAdES-T a XL
			Utiles.log.debugLog("Comienza la actualizacion de CAdES-T a XL");
			VerifyResponse cadesXL = cadesSignature.update(readableHash.getBytes(),byteSignCadesT);
			Utiles.log.infoLog("Update de firma terminada con resultado: " + cadesXL.getResult().getResultMajor());
			
			if(!Constants.CADES_T_RESULT_MAJOR.equals(cadesXL.getResult().getResultMajor().getPath()) || !Constants.RESULT_MINOR.equals(cadesXL.getResult().getResultMinor().getPath())){
				Exception e = new Exception("El proceso de actualizacion de CAdES-T a XL ha fallado para el fichero de entrada " + createdFile.getName());
				throw e;
			}
			long endTime = System.currentTimeMillis();
			Utiles.log.debugLog("Tiempo de firmado y Actualización a CAdES-XL: " + (endTime - startTime) + " milisegundos");
			
			//Enviamos a la carpeta definida en el outputPath el fichero original, la firma CadesT. Indicamos como parametro la extension que tendra el fichero de firma.
			cadesSignature.sendSignedFile(createdFile, cadesXL.getOptionalOutputs().getUpdatedSignature().getSignatureObject().getBase64Signature().toString(),Utiles.readConfigWithException(Constants.TRUSTEDX_FORMAT));
			
			//Verificacion online de la firma de CAdES-XL-Detached.
			//VerifyResponse validateXLSignature = cadesSignature.verify(encodedBytes, cadesXL.getOptionalOutputs().getUpdatedSignature().getSignatureObject().getBase64Signature().get_value());
			//Utiles.log.debugLog("Validacion terminada con resultado: " + validateXLSignature.getResult().getResultMajor());
			
		}catch(Exception e) {
			try { if (fis != null) fis.close(); } catch (Exception et) {
				Utiles.logError.errorLog(FileToSignMgr.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignatureMgr : "+e.getMessage(),et);
			}
			Utiles.logError.errorLog(FileToSignMgr.class,"Excepcion "+e.getClass().getName()+" en clase FileToSignMgr : "+e.getMessage(),e);
			throw e;
		}
	}
}