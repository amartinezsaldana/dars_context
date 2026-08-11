package utils;

import java.io.IOException;
import org.apache.commons.io.IOUtils;

public class ShellComunicationMgr {
	/**
	 * Consultamos si el fichero que se pasa como parametro esta siendo utilizado por un proceso.
	 * @param fileName
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public static String isFileBlockedInLinux(String fileName) throws IOException, InterruptedException {
		//String command = "lsof | grep " + fileName + " | wc -l";
		String command[] = {
				"/bin/sh",
				"-c",
				"lsof | grep  '"+ fileName + "' | wc -l"
		};
		Process p = Runtime.getRuntime().exec(command);
		p.waitFor();
		return IOUtils.toString(p.getInputStream()).trim();
	}
}