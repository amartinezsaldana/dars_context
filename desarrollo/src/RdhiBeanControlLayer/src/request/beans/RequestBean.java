package request.beans;

import java.io.Serializable;

public class RequestBean implements Serializable{
	private DataHeaderBean dataHeader;
	private MessageBean message;
	private InputFieldGenericBean inputFieldGeneric;
	private InputFieldAddressBean inputFieldAddress;
	private InputFieldCoordinatesBean inputFieldCoordinates;
	private InputFieldIpPortBean inputFieldIpPort;
	private InputFieldNameBean inputFieldName;
	private InputFieldNumSerieBean inputFieldNumSerieBean;
	private InputFieldAuthenticationInfoBean inputFieldAuthenticationInfoBean;
	private InputFieldPaymentsBean inputFieldPaymentsBean;
	
	public RequestBean() {
	}

	public RequestBean(DataHeaderBean dataHeader, MessageBean message,
			InputFieldGenericBean inputFieldGeneric,
			InputFieldAddressBean inputFieldAddress,
			InputFieldCoordinatesBean inputFieldCoordinates,
			InputFieldIpPortBean inputFieldIpPort,
			InputFieldNameBean inputFieldName,
			InputFieldNumSerieBean inputFieldNumSerieBean,
			InputFieldAuthenticationInfoBean inputFieldAuthenticationInfoBean,
			InputFieldPaymentsBean inputFieldPaymentsBean) {
		super();
		this.dataHeader = dataHeader;
		this.message = message;
		this.inputFieldGeneric = inputFieldGeneric;
		this.inputFieldAddress = inputFieldAddress;
		this.inputFieldCoordinates = inputFieldCoordinates;
		this.inputFieldIpPort = inputFieldIpPort;
		this.inputFieldName = inputFieldName;
		this.inputFieldNumSerieBean = inputFieldNumSerieBean;
		this.inputFieldAuthenticationInfoBean = inputFieldAuthenticationInfoBean;
		this.inputFieldPaymentsBean = inputFieldPaymentsBean;
	}

	public RequestBean(DataHeaderBean dataHeader, MessageBean message,
			InputFieldGenericBean inputFieldGeneric) {
		super();
		this.dataHeader = dataHeader;
		this.message = message;
		this.inputFieldGeneric = inputFieldGeneric;
	}

	public RequestBean(DataHeaderBean dataHeader, MessageBean message,
			InputFieldAddressBean inputFieldAddress) {
		super();
		this.dataHeader = dataHeader;
		this.message = message;
		this.inputFieldAddress = inputFieldAddress;
	}

	public RequestBean(DataHeaderBean dataHeader, MessageBean message,
			InputFieldIpPortBean inputFieldIpPortBean) {
		super();
		this.dataHeader = dataHeader;
		this.message = message;
		this.inputFieldIpPort = inputFieldIpPortBean;
	}

	public RequestBean(DataHeaderBean dataHeader, MessageBean message,
			InputFieldNameBean inputFieldNameBean) {
		super();
		this.dataHeader = dataHeader;
		this.message = message;
		this.inputFieldName = inputFieldNameBean;
	}

	public RequestBean(DataHeaderBean dataHeader, MessageBean message,
			InputFieldCoordinatesBean inputFieldCoordinates) {
		super();
		this.dataHeader = dataHeader;
		this.message = message;
		this.inputFieldCoordinates = inputFieldCoordinates;
	}
	
	public RequestBean(DataHeaderBean dataHeader, MessageBean message,
			InputFieldNumSerieBean inputFieldNumSerieBean) {
		super();
		this.dataHeader = dataHeader;
		this.message = message;
		this.inputFieldNumSerieBean = inputFieldNumSerieBean;
	}
	
	public RequestBean(DataHeaderBean dataHeader, MessageBean message,
			InputFieldAuthenticationInfoBean inputFieldAuthenticationInfoBean) {
		super();
		this.dataHeader = dataHeader;
		this.message = message;
		this.inputFieldAuthenticationInfoBean = inputFieldAuthenticationInfoBean;
	}
	
	public RequestBean(DataHeaderBean dataHeader, MessageBean message,
			InputFieldPaymentsBean inputFieldPaymentsBean) {
		super();
		this.dataHeader = dataHeader;
		this.message = message;
		this.inputFieldPaymentsBean = inputFieldPaymentsBean;
	}

	public DataHeaderBean getDataHeader() {
		return dataHeader;
	}

	public void setDataHeader(DataHeaderBean dataHeader) {
		this.dataHeader = dataHeader;
	}

	public MessageBean getMessage() {
		return message;
	}

	public void setMessage(MessageBean message) {
		this.message = message;
	}

	public InputFieldGenericBean getInputFieldGeneric() {
		return inputFieldGeneric;
	}

	public void setInputFieldGeneric(InputFieldGenericBean inputFieldGeneric) {
		this.inputFieldGeneric = inputFieldGeneric;
	}

	public InputFieldAddressBean getInputFieldAddress() {
		return inputFieldAddress;
	}

	public void setInputFieldAddress(InputFieldAddressBean inputFieldAddress) {
		this.inputFieldAddress = inputFieldAddress;
	}

	public InputFieldCoordinatesBean getInputFieldCoordinates() {
		return inputFieldCoordinates;
	}

	public void setInputFieldCoordinates(
			InputFieldCoordinatesBean inputFieldCoordinates) {
		this.inputFieldCoordinates = inputFieldCoordinates;
	}

	public InputFieldIpPortBean getInputFieldIpPort() {
		return inputFieldIpPort;
	}

	public void setInputFieldIpPort(InputFieldIpPortBean inputFieldIpPort) {
		this.inputFieldIpPort = inputFieldIpPort;
	}

	public InputFieldNameBean getInputFieldName() {
		return inputFieldName;
	}

	public void setInputFieldName(InputFieldNameBean inputFieldName) {
		this.inputFieldName = inputFieldName;
	}
	public InputFieldAuthenticationInfoBean getInputFieldAuthenticationInfoBean() {
		return inputFieldAuthenticationInfoBean;
	}

	public void setInputFieldAuthenticationInfoBean(
			InputFieldAuthenticationInfoBean inputFieldAuthenticationInfoBean) {
		this.inputFieldAuthenticationInfoBean = inputFieldAuthenticationInfoBean;
	}

	public InputFieldNumSerieBean getInputFieldNumSerieBean() {
		return inputFieldNumSerieBean;
	}

	public void setInputFieldNumSerieBean(
			InputFieldNumSerieBean inputFieldNumSerieBean) {
		this.inputFieldNumSerieBean = inputFieldNumSerieBean;
	}

	public InputFieldPaymentsBean getInputFieldPaymentsBean() {
		return inputFieldPaymentsBean;
	}

	public void setInputFieldPaymentsBean(InputFieldPaymentsBean inputFieldPaymentsBean) {
		this.inputFieldPaymentsBean = inputFieldPaymentsBean;
	}
}
