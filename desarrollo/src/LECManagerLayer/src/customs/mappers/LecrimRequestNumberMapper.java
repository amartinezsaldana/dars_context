package customs.mappers;

import utilities.Utiles;

/**
 * Clase utilizada para mapear cada uno de los elementos de la cadena del
 * request number de las peticiones de lecrim de forma que no sea necesario
 * hacer el split del request number cada vez que se requiera acceder a alguna
 * de las partes que lo componen
 * 
 * El request number de las peticiones de LECRIM se compone tal que:
 * LEAALIAS(5)_CSPALIAS(3)_CATALOGCODE(5)_NUMID(6)_YEAR(2)
 * 
 * @author IYD-FCG
 *
 */
public class LecrimRequestNumberMapper {

	// Variables con valor por defecto de cada una de las partes que componen el
	// request number de
	private String leaAlias = "XXXXX";
	private String cspAlias = "XXX";
	private String catalogCode = "XXXXX";
	private String seqNumber = "XXXXXX";
	private String year = "XX";

	private static final String separator = "_";

	public LecrimRequestNumberMapper(String lecFileName) throws Exception {
		// String requestNumber =
		// leaOrg+"_"+cspAlias+"_"+"L"+"LC01"+"_"+"000001"+"_"+year;
		String[] lecNumberParts = lecFileName.split("_");

		try {

			if (lecNumberParts.length == 7) {
				// El lea id es introducido cuando se genera la cadena requestNumber.
				if (lecNumberParts[0].length() == 5) {
					leaAlias = lecNumberParts[0];
				}
				if (lecNumberParts[1].length() == 3) {
					cspAlias = lecNumberParts[1];
				}
				if (lecNumberParts[2].length() == 5) {
					catalogCode = lecNumberParts[2];
				}
				if (lecNumberParts[3].length() == 6) {
					seqNumber = lecNumberParts[3];
				}
				if (lecNumberParts[4].length() == 2) {
					year = lecNumberParts[4];
				}
			}
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error al mapear el request number de las peticiones de LECRIM :" + e.getMessage());
			throw e;
		}
		// else {
		// throw new Exception("El request number de la petición de lecrim que se
		// requiere mapear no es válido");
		// }
	}

	public String getLeaAlias() {
		return leaAlias;
	}

	public void setLeaAlias(String leaAlias) {
		this.leaAlias = leaAlias;
	}

	public String getCspAlias() {
		return cspAlias;
	}

	public void setCspAlias(String cspAlias) {
		this.cspAlias = cspAlias;
	}

	public String getCatalogCode() {
		return catalogCode;
	}

	public void setCatalogCode(String catalogCode) {
		this.catalogCode = catalogCode;
	}

	public String getSeqNumber() {
		return seqNumber;
	}

	public void setSeqNumber(String seqNumber) {
		this.seqNumber = seqNumber;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	// public void setLecrimReqNumberValues(String lecNumber) {
	// if(validateReqNumber()) {
	//
	// }
	// }
	//
	// public void setLecrimReqNumberValuesByFileName(String lecFileName) {
	//
	// }

	/**
	 * Método que devuelve la cadena del reqNumber de lecrim a partir de los
	 * atributos que están mapeados en la clase
	 * 
	 * @return
	 */
	public String getLecNumber() {

		String lecReqNumber = this.leaAlias + separator + this.cspAlias + separator + this.catalogCode + separator
				+ this.seqNumber + separator + this.year;

		return lecReqNumber;
	}

	// public boolean validateReqNumber() {
	// boolean isValid = false;
	// try {
	// if(!this.getLecNumber().contains("XX")) {
	// isValid = true;
	// };
	// }catch(Exception e) {
	// Utiles.logError.errorLog(this.getClass(),"Error al validat el requestNumber
	// de la clase: "+ this.getClass() , e);
	// throw e;
	// }
	// return isValid;
	// }
	//
	//
	// public boolean validateCatalogCode() {
	// boolean isValid = false;
	// try {
	// if(this.getCatalogCode().length() == 5 &&
	// !this.getLecNumber().contains("XXXXX")) {
	// isValid = true;
	// };
	// }catch(Exception e) {
	// Utiles.logError.errorLog(this.getClass(),"Error al validat el CatalogCode de
	// la clase: "+ this.getClass() , e);
	// throw e;
	// }
	// return isValid;
	//
	// }
	//
	//
	// public boolean validateLeaAlias() {
	// boolean isValid = false;
	// try {
	// if(this.getLeaAlias().length() == 5 &&
	// !this.getLeaAlias().equalsIgnoreCase("XXXXX")){
	//
	// isValid = true;
	// }
	// }catch(Exception e) {
	// Utiles.logError.errorLog(this.getClass(),"Error al validat el LeaAlias de la
	// clase: "+ this.getClass() , e);
	// throw e;
	// }
	// return isValid;
	// }
	//
	// public boolean validateCspAlias() {
	// boolean isValid = false;
	// try {
	//
	// }catch(Exception e) {
	// Utiles.logError.errorLog(this.getClass(),"Error al validat el CspAlias de la
	// clase: "+ this.getClass() , e);
	// throw e;
	// }
	// return isValid;
	// }
}
