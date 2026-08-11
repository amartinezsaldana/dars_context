package utils;

import java.security.MessageDigest;
import utilities.Utiles;

public class Utils {

	/**
	 * Metodo que nos genera un hash en formato legible
	 * 
	 * @param fileToBeHashed
	 * @param hashType
	 * @return
	 * @throws Exception
	 */
	public static String getReadableHash(byte[] fileToBeHashed, String hashType)
			throws Exception {
		try {
			// Generacion del hash con el algoritmo SHA-512
			MessageDigest md = MessageDigest.getInstance(hashType);
			byte[] rawHash = md.digest(fileToBeHashed);
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < rawHash.length; i++) {
				sb.append(Integer.toString((rawHash[i] & 0xff) + 0x100, 16).substring(1));
			}
			return sb.toString();
		} catch (Exception e) {
			Utiles.logError.errorLog(Utils.class,"Excepcion " + e.getClass().getName() + " en clase Utils : " + e.getMessage(), e);
			throw e;
		}
	}
}