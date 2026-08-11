package managers;

import java.util.concurrent.TimeUnit;

import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignResponse;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse;

import signatures.XadesSignature;
import utilities.Utiles;
import utils.Constants;

public class XadesSignatureMgr {
	public byte[] signXadesT(byte[] createdFile) throws Exception {
		try {
			XadesSignature xadesSignature = new XadesSignature();
	        //El Hash debe ser legible para que nos sirva, del mismo modo que se hace en SoapUI.
			//String readableHash = Utils.getReadableHash(createdFile, Constants.SHA_512);
	        //Utiles.log.debugLog("Hash: " + readableHash);
	        
			Utiles.log.debugLog("Comienza el firmado de XAdES-T");
			SignResponse signResponse = (SignResponse) xadesSignature.sign(createdFile);

			Utiles.log.infoLog("Firma XAdES-T terminada con resultado: " + signResponse.getResult().getResultMajor());
			
			if(!Constants.CADES_T_RESULT_MAJOR.equals(signResponse.getResult().getResultMajor().getPath())){
				Exception e = new Exception("El proceso de firmado de XAdES-T ha fallado para el fichero de entrada");
				throw e;
			}
			
			return signResponse.getOptionalOutputs().getDocumentWithSignature().getBase64XML();
		}catch(Exception e) {
			Utiles.logError.errorLog(XadesSignatureMgr.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignatureMgr : "+e.getMessage(),e);
			throw e;
		}
	}
	public byte[] signXadesXL(byte[] createdFile) throws Exception {
		try {
			XadesSignature xadesSignature = new XadesSignature();

			//Firma XADES-T
			Utiles.log.debugLog("Obteniendo tiempo inicial");
			long startTime = System.currentTimeMillis();
			
			byte[] byteSignXadesT = signXadesT(createdFile);
			
			//Dormirmos el hilo dos segundos como nos aconsejaron entre la creacion de la firma y su actualizacion.
			Utiles.log.debugLog("Tiempo de espera entre el firmado y la actualizacion: "+ Utiles.readConfigWithException(Constants.TRUSTEDX_TIMEBETWEENSIGNANDUPDATE));
			TimeUnit.SECONDS.sleep(Integer.parseInt(Utiles.readConfigWithException(Constants.TRUSTEDX_TIMEBETWEENSIGNANDUPDATE)));
			
			//Actualizamos XAdES-T a XL
			Utiles.log.debugLog("Comienza la actualizacion de XAdES-T a XL");
			VerifyResponse xadesXL = (VerifyResponse) xadesSignature.update(null,byteSignXadesT);
			Utiles.log.infoLog("Update de firma terminada con resultado: " + xadesXL.getResult().getResultMajor());
			
			if(!Constants.CADES_T_RESULT_MAJOR.equals(xadesXL.getResult().getResultMajor().getPath()) || !Constants.RESULT_MINOR.equals(xadesXL.getResult().getResultMinor().getPath())){
				Exception e = new Exception("El proceso de actualizacion de XAdES-T a XL ha fallado para el fichero de entrada");
				throw e;
			}
			long endTime = System.currentTimeMillis();
			Utiles.log.debugLog("Tiempo de firmado y Actualización a XAdES-XL: " + (endTime - startTime) + " milisegundos");
			
			return xadesXL.getOptionalOutputs().getDocumentWithSignature().getBase64XML();
		} catch (Exception e) {
			Utiles.logError.errorLog(XadesSignatureMgr.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignatureMgr : "+e.getMessage(),e);
			throw e;
		}
	}
	public String verifyXadesXL(byte[] createdFile) throws Exception {
		//XADES-XL
		XadesSignature xadesSgn = new XadesSignature();
		VerifyResponse xadesXL;
		
		//XADES-XL
		xadesXL = xadesSgn.verify(null, createdFile);
		return xadesXL.getResult().getResultMajor().getPath() + " - " + xadesXL.getResult().getResultMinor().getPath();
	}
}
