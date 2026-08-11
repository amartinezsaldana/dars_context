package request.beans;

import java.io.Serializable;

public class DataHeaderBean implements Serializable{
	private String countryCode;	
	private String creationDate; //Formato dd/mm/yyyy hh:mm:ss
	private String creationWarrantDate;  //Formato dd/mm/yyyy hh:mm:ss
	private String warrantID;
	private byte[] warrantAttachment;
	private String warrantFileName;
	private String courtTown;
	private String courtProvince;
	private String courtType;
	private String courtNumber;
	private String procedureType;
	private String procedureNumber;
	private String courtCode;
	private String CSP;
	private String leaID;
	private String catalogueRequestID;
	private String idNum;
	
	public DataHeaderBean() {
		super();
	}

	public DataHeaderBean(String countryCode, String requestNumber, String cSP,
			String creationDate, String creationWarrantDate,
			String warrantID, byte[] warrantAttachment, String warrantFileName,
			String courtTown, String courtProvince, String courtType,
			String courtNumber, String procedureType, String procedureNumber,
			String reqAgente, String reqCatalogue, String idNum) {
		super();
		this.countryCode = countryCode;
		CSP = cSP;
		this.creationDate = creationDate;
		this.creationWarrantDate = creationWarrantDate;
		this.warrantID = warrantID;
		this.warrantAttachment = warrantAttachment;
		this.warrantFileName = warrantFileName;
		this.courtTown = courtTown;
		this.courtProvince = courtProvince;
		this.courtType = courtType;
		this.courtNumber = courtNumber;
		this.procedureType = procedureType;
		this.procedureNumber = procedureNumber;
		this.leaID=reqAgente;
		this.catalogueRequestID = reqCatalogue;
		this.idNum=idNum;
	}

	public String getLeaID() {
		return leaID;
	}

	public void setLeaID(String reqNumber_AGENTE) {
		this.leaID = reqNumber_AGENTE;
	}

	public String getCatalogueRequestID() {
		return catalogueRequestID;
	}

	public void setCatalogueRequestID(String catalogueRequestID) {
		this.catalogueRequestID = catalogueRequestID;
	}

	public String getIdNum() {
		return idNum;
	}

	public void setIdNum(String idNum) {
		this.idNum = idNum;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getCSP() {
		return CSP;
	}

	public void setCSP(String cSP) {
		CSP = cSP;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String craetionDate) {
		this.creationDate = craetionDate;
	}
	
	public String getCreationWarrantDate() {
		return creationWarrantDate;
	}

	public void setCreationWarrantDate(String creationWarrantDate) {
		this.creationWarrantDate = creationWarrantDate;
	}

	public String getWarrantID() {
		return warrantID;
	}

	public void setWarrantID(String warrantID) {
		this.warrantID = warrantID;
	}

	public byte[] getWarrantAttachment() {
		return warrantAttachment;
	}

	public void setWarrantAttachment(byte[] warrantAttachment) {
		this.warrantAttachment = warrantAttachment;
	}

	public String getWarrantFileName() {
		return warrantFileName;
	}

	public void setWarrantFileName(String warrantFileName) {
		this.warrantFileName = warrantFileName;
	}

	public String getCourtTown() {
		return courtTown;
	}

	public void setCourtTown(String courtTown) {
		this.courtTown = courtTown;
	}

	public String getCourtProvince() {
		return courtProvince;
	}

	public void setCourtProvince(String courtProvince) {
		this.courtProvince = courtProvince;
	}

	public String getCourtType() {
		return courtType;
	}

	public void setCourtType(String courtType) {
		this.courtType = courtType;
	}

	public String getCourtNumber() {
		return courtNumber;
	}

	public void setCourtNumber(String courtNumber) {
		this.courtNumber = courtNumber;
	}

	public String getProcedureType() {
		return procedureType;
	}

	public void setProcedureType(String procedureType) {
		this.procedureType = procedureType;
	}

	public String getProcedureNumber() {
		return procedureNumber;
	}

	public void setProcedureNumber(String procedureNumber) {
		this.procedureNumber = procedureNumber;
	}

	public String getCourtCode() {
		return courtCode;
	}

	public void setCourtCode(String courtCode) {
		this.courtCode = courtCode;
	}
}
