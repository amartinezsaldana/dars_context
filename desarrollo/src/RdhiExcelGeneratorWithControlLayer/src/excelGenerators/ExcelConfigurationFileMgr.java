package excelGenerators;

import java.util.LinkedHashMap;

import utilities.constants.ExcelConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;

public class ExcelConfigurationFileMgr extends AbstractMgr{
	
	public ExcelConfigurationFileMgr() {
		
	}
	
	public LinkedHashMap<String, String> obtainHeaderInfo(String lineaProperties, String[] cabeceraTipoEtsi) throws RdhiManagerException {
		LinkedHashMap<String, String> mapElementosVisibles = new LinkedHashMap<String, String>();;
		try {
			/**
			 * Argumentos de entrada: linea del Properties del tipoetsi determinado.
			 * Argumentos de salida: mapa con los elementos del header seleccionados.
			 */
			//Aqui tendríamos que cambiar el valor del split por el que tengamos en el fichero properties determinado
			String tokens[] = lineaProperties.split(ExcelConstants.EXCEL_CONFIGURATION_SEPARADOR_FICHEROS_CONFIGURACION);
		
			//El integer determinará el orden.
			for(int i = 0 ; i < tokens.length ; i++) {
				//Parte en la que se construyen los pares de NOMBRE_POR_DEFECTO y NOMBRE_MODIFICADO
				String[] headerProperties = tokens[i].split(ExcelConstants.EXCEL_CONFIGURATION_SEPARADOR_COLUMNA);
				if(headerProperties.length != 3) {
					throw new RdhiManagerException("Fichero de configuracion de Excels mal formado");
				}
				boolean visibilidad = Boolean.parseBoolean(headerProperties[2]);
				if(visibilidad) {
					//El guion nos indica que se quiere conservar el nombre original.
					if(headerProperties[1].equals("-")) {
						mapElementosVisibles.put(headerProperties[0],  headerProperties[0]);
					}else {
						mapElementosVisibles.put(headerProperties[0],  headerProperties[1]);
					}
				}
			}
		}catch(ArrayIndexOutOfBoundsException e) {
			errorLog("Fichero de configuracion de Excels mal formado", e);
			throw new RdhiManagerException("Fichero de configuracion de Excels mal formado");
		}catch(Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return mapElementosVisibles;
	}
}