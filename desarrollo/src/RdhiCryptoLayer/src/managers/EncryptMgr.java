package managers;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.io.IOUtils;

import cryptoutilities.Utiles;

public class EncryptMgr {
	/**
	 * Metodo que cifra un fichero
	 * @param fileName	Localizacion del fichero a cifrar
	 * @param encoding  Codificacion del fichero ( UTF-8 , ISO-8859-1)
	 * @return byte array cifrado con la clave almacenada en el fichero determinado en por la propiedad CIPHER_KEY_PATH
	 * @throws Exception
	 */
	public byte[] cipher(String fileName) throws Exception{
		/* Crear cifrador */
		Cipher cifrador;
		try {
			cifrador = Cipher.getInstance("AES");
			Utiles.log.infoLog("Recogiendo la clave de codificacion.");

			//Obtenemos la clave
			File file = new File(Utiles.readConfig("CIPHER_KEY_PATH"));
			FileInputStream fis = new FileInputStream(file);
			byte[] clave = new byte[(int) file.length()];
			fis.read(clave);
			fis.close();
			
			//2. create the key
			SecretKey keyValue = new SecretKeySpec(clave, "AES");
			
			/* Inicializar cifrador en modo CIFRADO */
			cifrador.init(Cipher.ENCRYPT_MODE, keyValue);
			
			FileInputStream in = new FileInputStream(fileName);
			byte[] buffer = IOUtils.toByteArray(in);

			Utiles.log.infoLog("Cifrando la entrada.");
			 
			byte[] bufferCifrado;
			
			bufferCifrado = cifrador.doFinal(buffer); // Pasa texto claro leido al cifrador
			Utiles.log.infoLog("Proceso de cifrado completo.");

			in.close();
			return bufferCifrado;
		} catch (NoSuchAlgorithmException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (NoSuchPaddingException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (InvalidKeyException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch(Exception e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo para el ejecutable individual
	 * @param fileName
	 * @param keyPath
	 * @param outputFile
	 * @throws Exception
	 */
	public void cipher(String fileName,String keyPath, String outputFile, String encoding) throws Exception{
		/* Crear cifrador */
		Cipher cifrador;
		try {
			cifrador = Cipher.getInstance("AES");
			System.out.println("Recogiendo la clave de codificacion.");

			//Obtenemos la clave
			File file = new File(keyPath);
			FileInputStream fis = new FileInputStream(file);
			byte[] clave = new byte[(int) file.length()];
			fis.read(clave);
			fis.close();
			
			//2. create the key
			SecretKey keyValue = new SecretKeySpec(clave, "AES");
			
			/* Inicializar cifrador en modo CIFRADO */
			cifrador.init(Cipher.ENCRYPT_MODE, keyValue);
		
			System.out.println("Cifrando la entrada.");

			FileInputStream in = new FileInputStream(fileName);
			
			byte[] buffer = IOUtils.toByteArray(in);
			byte[] bufferCifrado;
			
			bufferCifrado = cifrador.doFinal(new String(buffer).getBytes(encoding)); // Pasa texto claro leido al cifrador
			System.out.println("Proceso de cifrado completo.");
			
			FileOutputStream fos = new FileOutputStream(outputFile);
			fos.write(bufferCifrado);
			fos.close();
			
			in.close();
		} catch (NoSuchAlgorithmException e) {
			throw e;
		} catch (NoSuchPaddingException e) {
			throw e;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		} catch (InvalidKeyException e) {
			throw e;
		} catch(Exception e) {
			throw e;
		}
	}
	/**
	 * Metodo que cifra un byte array.
	 * @param fileContent Byte array de entrada
	 * @param encoding Codificacion del contenido del bytearray
	 * @return Byte array cifrado.
	 * @throws Exception
	 */
	public byte[] cipherFileContent(byte[] fileContent,String encoding) throws Exception {
		/* Crear cifrador */
		Cipher cifrador;
		try {
			cifrador = Cipher.getInstance("AES");
			Utiles.log.infoLog("Recogiendo la clave de codificacion.");
			
			//Obtenemos la clave
			File file = new File(Utiles.readConfig("CIPHER_KEY_PATH"));
			
			FileInputStream fis = new FileInputStream(file);
			byte[] clave = new byte[(int) file.length()];
			fis.read(clave);
			fis.close();
			
			//2. create the key
			SecretKey keyValue = new SecretKeySpec(clave, "AES");
			
			Utiles.log.infoLog("Cifrando la entrada.");

			/* Inicializar cifrador en modo CIFRADO */
			cifrador.init(Cipher.ENCRYPT_MODE, keyValue);
		
			byte[] bufferCifrado;
			bufferCifrado = cifrador.doFinal(new String(fileContent).getBytes(encoding)); // Pasa texto claro leido al cifrador
			Utiles.log.infoLog("Proceso de cifrado completo.");

			return bufferCifrado;

		} catch (NoSuchAlgorithmException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (NoSuchPaddingException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (InvalidKeyException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch(Exception e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que descifra el fichero indicado como parametro.
	 * @param filePath Fichero o ruta a fichero a descifrar
	 * @return
	 * @throws Exception
	 */
	public String decipher(String filePath,String encoding) throws Exception{
		/* Crear cifrador */
		Cipher cifrador;
		try {
			cifrador = Cipher.getInstance("AES");
			Utiles.log.infoLog("Recogiendo la clave de codificacion.");

			//Obtenemos la clave
			File file = new File(Utiles.readConfig("CIPHER_KEY_PATH"));
			FileInputStream fis = new FileInputStream(file);
			byte[] clave = new byte[(int) file.length()];
			fis.read(clave);
			fis.close();
			
			//2. create the key
			SecretKey keyValue = new SecretKeySpec(clave, "AES");
			
			/* Poner cifrador en modo DESCIFRADO */
			cifrador.init(Cipher.DECRYPT_MODE, keyValue);
			
			Utiles.log.infoLog("Descifrando la entrada.");

			InputStream in = new FileInputStream(filePath);
			byte[] byteArray = IOUtils.toByteArray(in);
			
			in.close();
			//Devolvemos el contenido descifrado con el encoding que se ha recibido por parametro.
			String output = new String(cifrador.doFinal(byteArray),encoding);
			Utiles.log.infoLog("Proceso de descifrar completo.");

			return output.trim();

		} catch (NoSuchAlgorithmException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (NoSuchPaddingException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch (InvalidKeyException e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		} catch(Exception e) {
			Utiles.logError.errorLog(EncryptMgr.class, e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo para descifrar, es usado en el caso de las pruebas ya que se le pasan todos los argumentos.
	 * @param fileName
	 * @param keyPath
	 * @param outputFile
	 * @throws Exception
	 */
	public void decipher(String fileName,String keyPath,String outputFile, String encoding) throws Exception{
		/* Crear cifrador */
		Cipher cifrador;
		try {
			cifrador = Cipher.getInstance("AES");
			System.out.println("Recogiendo la clave de codificacion.");
			//Obtenemos la clave
			File file = new File(keyPath);
			FileInputStream fis = new FileInputStream(file);
			byte[] clave = new byte[(int) file.length()];
			fis.read(clave);
			fis.close();
			
			//2. create the key
			SecretKey keyValue = new SecretKeySpec(clave, "AES");
			
			/* Poner cifrador en modo DESCIFRADO */
			cifrador.init(Cipher.DECRYPT_MODE, keyValue);
			
			System.out.println("Descifrando la entrada.");
			File input = new File(fileName);
			InputStream in = new FileInputStream(input);
			byte[] byteArray = IOUtils.toByteArray(in);
			byte[] bytesEncodeados = new String(cifrador.doFinal(byteArray),encoding).getBytes(encoding);
			
			FileOutputStream fos = new FileOutputStream(new File(outputFile));
			fos.write(bytesEncodeados);
			fos.close();
			
			in.close();
			System.out.println("Proceso de descifrar completo.");

		} catch (NoSuchAlgorithmException e) {
			throw e;
		} catch (NoSuchPaddingException e) {
			throw e;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		} catch (InvalidKeyException e) {
			throw e;
		} catch(Exception e) {
			throw e;
		}
	}
}