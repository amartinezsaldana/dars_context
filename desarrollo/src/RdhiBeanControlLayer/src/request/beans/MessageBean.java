package request.beans;

import java.io.Serializable;

public class MessageBean implements Serializable{
	private String requestPriority;
	private String deliveryPointHIB;
	private String deliveryPointHIA;
	private byte[] attachedFile;
	private String attachedFileName;
	private String comments;
	private String beforeRequestID;
	private String startDate; //Formato dd/mm/yyyy hh:mm:ss
	private String endDate; //Formato dd/mm/yyyy hh:mm:ss
	
	public MessageBean() {
		super();
	}

	public MessageBean(String requestPriority,
			String deliveryPointHIB, String deliveryPointHIA,
			byte[] attachedFile, String attachedFileName, String comments, String beforeRequestID, String startDate, String endDate) {
		super();
		this.requestPriority = requestPriority;
		this.deliveryPointHIB = deliveryPointHIB;
		this.deliveryPointHIA = deliveryPointHIA;
		this.attachedFile = attachedFile;
		this.attachedFileName = attachedFileName;
		this.comments = comments;
		this.beforeRequestID = beforeRequestID;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public String getRequestPriority() {
		return requestPriority;
	}

	public void setRequestPriority(String requestPriority) {
		this.requestPriority = requestPriority;
	}

	public String getDeliveryPointHIB() {
		return deliveryPointHIB;
	}

	public void setDeliveryPointHIB(String deliveryPointHIB) {
		this.deliveryPointHIB = deliveryPointHIB;
	}

	public String getDeliveryPointHIA() {
		return deliveryPointHIA;
	}

	public void setDeliveryPointHIA(String deliveryPointHIA) {
		this.deliveryPointHIA = deliveryPointHIA;
	}

	public byte[] getAttachedFile() {
		return attachedFile;
	}

	public void setAttachedFile(byte[] attachedFile) {
		this.attachedFile = attachedFile;
	}

	public String getAttachedFileName() {
		return attachedFileName;
	}

	public void setAttachedFileName(String attachedFileName) {
		this.attachedFileName = attachedFileName;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getBeforeRequestID() {
		return beforeRequestID;
	}

	public void setBeforeRequestID(String beforeRequestID) {
		this.beforeRequestID = beforeRequestID;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
}
