package reception.utilities;

import java.util.Comparator;

import org.apache.commons.io.FilenameUtils;

public class FileNameComparator implements Comparator<String> {

	@Override
	public int compare(String s1, String s2) {
		int ret = 0;

		s1 = FilenameUtils.getName(s1);
		s2 = FilenameUtils.getName(s2);

		String[] s1Parts = s1.split("_");
		String[] s2Parts = s2.split("_");

		// si no tiene 7 bloques
		if (s1Parts.length != 7 || s2Parts.length != 7) {
			if (s1Parts.length != 7 && s2Parts.length != 7) {
				ret = 0;
			} else if (s1Parts.length != 7) {
				ret = 1;
			} else {
				ret = -1;
			}
			// Utiles.log.infoLog("Comparando :<" + s1 + "> y <" + s2 + ">. Resultado
			// defecto: "+ ret);

		} else {
			// Ordeno por el bloque 5 porque es el de la fecha
			String s1Date = s1Parts[5];
			String s2Date = s2Parts[5];

			ret = s1Date.compareTo(s2Date);
			// Utiles.log.infoLog("Comparando :<" + s1 + "> y <" + s2 + "> , Parte a
			// comparar: <" + s1Date + "> y <" + s2Date + ">. Resultado: "+ ret);
		}

		return ret;

	}

}
