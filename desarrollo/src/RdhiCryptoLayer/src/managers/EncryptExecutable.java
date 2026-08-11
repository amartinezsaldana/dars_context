package managers;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

public class EncryptExecutable {
	public static final String CIFRAR = "cipher";
	public static final String DESCIFRAR = "decipher";
	/**
	 * @param args
	 */
	public static void main(String[] args) {
	/*Argumentos:
	0. Metodo a invocar
	1. Fichero a cifrar descifrar
	2. Localizacion de la clave.
	3. Fichero de salida
	4. Encoding
	*/
		try {
			//decipher Z:/Montero/FirmaDigital/RedInterna/Salida/CNI01_FTE_R1J12_000170_15_20160215155219_rqmsg_tosign.xml C:/testCifrado/clave.txt C:/testCifrado/salida.xml
			if(args.length != 5) {
				System.out.println("Se ha introducido un numero invalido de parametros. Inserte los siguientes parametros:\n"+
						"1. Metodo a invocar " + CIFRAR + "/" + DESCIFRAR + "\n2. Fichero a "+CIFRAR + "/" + DESCIFRAR + "\n3. Localizacion de la clave. \n4. Fichero de salida\n5. Codificacion ( soportado UTF-8 y ISO-8859-1)");
				System.exit(-1);
			}
			if(!"UTF-8".equals(args[4]) && !"ISO-8859-1".equals(args[4].toUpperCase())){
				System.out.println("Codificacion incorrecta. Debe ser UTF-8 o ISO-8859-1");
			}
			if(CIFRAR.equals(args[0])) {
				EncryptMgr emEncryptMgr = new EncryptMgr();
				emEncryptMgr.cipher(args[1], args[2],args[3],args[4]);
				System.out.println("Cifrado realizado correctamente. Fichero almacenado en la ruta "+args[3]);
				
			}else if(DESCIFRAR.equals(args[0])) {
				EncryptMgr emEncryptMgr = new EncryptMgr();
				emEncryptMgr.decipher(args[1], args[2],args[3],args[4]);
				System.out.println("Descifrado realizado correctamente. Fichero almacenado en la ruta "+args[3]);

			}else {
				System.out.println("El metodo a invocar ( primer parametro) debe tener uno de los siguientes valores: " + CIFRAR + " o " + DESCIFRAR);
			}
			
		}catch (BadPaddingException e) {
			System.out.println("Excepcion generada durante la ejecucion: "+e.getMessage());
		} catch (IllegalBlockSizeException e) {
			System.out.println("Excepcion generada durante la ejecucion: "+e.getMessage());
		}catch (Exception e) {
			System.out.println("Excepcion generada durante la ejecucion: "+e.getMessage());
		}
	}
}
