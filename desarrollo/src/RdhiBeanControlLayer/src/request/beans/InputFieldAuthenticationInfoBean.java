package request.beans;

import java.io.Serializable;

public class InputFieldAuthenticationInfoBean implements Serializable {

	/**
	 * Contiene la nacionalidad del documento
	 */
	private String nationality;
	/**
	 * Puede contener varios tipos de documento: DNI, PASAPORTE, CIF,NIE.
	 */
	private String documentNumber;
	
	public InputFieldAuthenticationInfoBean() {
		super();
	}

	public InputFieldAuthenticationInfoBean(String type,
			String documentNumber) {
		super();
		this.nationality = type;
		this.documentNumber = documentNumber;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getDocumentNumber() {
		return documentNumber;
	}

	public void setDocumentNumber(String documentNumber) {
		this.documentNumber = documentNumber;
	}
}