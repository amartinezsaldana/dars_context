package restResponses;

import org.json.JSONException;

import restResponses.base.GenericResponse;

public class ChangePwdResponse extends GenericResponse {
	
	private String user;
	
	public ChangePwdResponse(String user) {
		super();
	}

	public String getChangePwdResponse() throws JSONException{
		setOKResponse(user);
		return getResponse();
	}
	
	public String getChangePwdErrorResponse() throws JSONException{
		setKOResponse("Error al intentar cambiar la contraseña ");
		return getResponse();
	}
	
}
