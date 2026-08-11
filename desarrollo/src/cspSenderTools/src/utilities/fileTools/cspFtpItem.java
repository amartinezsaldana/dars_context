package utilities.fileTools;

import org.json.JSONException;
import org.json.JSONObject;

import utilities.Utiles;
import utilities.constants.FtpItemsConstants;

/**
 * Clase con la que almacenaremos los datos de las conexiones con los CSP
 * 
 * @author DARS
 *
 */
public class cspFtpItem {
	
	private String protocol = null;
	private String url = null;
	private String port = null;
	private String user = null;
	private String pass = null;
	private boolean isKey = false;
	private String knownHosts = null;
	private String ftppath = null;
	private String csp = null;
	private boolean allowTempName = false;
	private String tempNameExt = null;
	
	/*Constructors*/
	public cspFtpItem(){
		
	}
	
	public cspFtpItem(String protocol, String url
					, String port, String user
					, String pass, boolean isKey
					, String knownHosts, String ftppath
					, String csp, boolean allowTempName
					, String tempNameExt){
		setProtocol(protocol);
		setUrl(url);
		setPort(port);
		setUser(user);
		setPass(pass);
		setIsKey(isKey);
		setKnownHosts(knownHosts);
		setFtpPath(ftppath);
		setCsp(csp);
		setAllowTempName(allowTempName);
		setTempNameExt(tempNameExt);
		
	}
	
	public cspFtpItem(JSONObject jsoCspFtpItem) throws JSONException{
		try {
			setProtocol(jsoCspFtpItem.getString(FtpItemsConstants.protocol));
			setUrl(jsoCspFtpItem.getString(FtpItemsConstants.url));
			setPort(jsoCspFtpItem.getString(FtpItemsConstants.port));
			setUser(jsoCspFtpItem.getString(FtpItemsConstants.user));
			setPass(jsoCspFtpItem.getString(FtpItemsConstants.pass));
			setIsKey(jsoCspFtpItem.getBoolean(FtpItemsConstants.isKey));
			setKnownHosts(jsoCspFtpItem.getString(FtpItemsConstants.knownHosts));
			setFtpPath(jsoCspFtpItem.getString(FtpItemsConstants.path));
			setCsp(jsoCspFtpItem.getString(FtpItemsConstants.csp));
			setAllowTempName(jsoCspFtpItem.getBoolean(FtpItemsConstants.allowTempName));
			setTempNameExt(jsoCspFtpItem.getString(FtpItemsConstants.tempNameExt));
		} catch (JSONException e) {
			Utiles.logError.errorLog(cspFtpItem.class, "Error al leer un elemento de cspConfiguration.txt", e);
			throw e;
		}
		
	}
	
	
	/*Get/Set methods*/
	public String getProtocol(){
		return protocol;
	}
	public void setProtocol(String protocol){
		this.protocol = protocol;
	}
	
	public String getUrl(){
		return url;
	}
	public void setUrl(String url){
		this.url = url;
	}
	
	public String getPort(){
		return port;
	}
	public void setPort(String port){
		this.port = port;
	}
	
	public String getUser(){
		return user;
	}
	public void setUser(String user){
		this.user = user;
	}
	
	public String getPass(){
		return pass;
	}
	public void setPass(String pass){
		this.pass = pass;
	}
	
	public boolean getIsKey(){
		return isKey;
	}
	public void setIsKey(boolean isKey){
		this.isKey = isKey;
	}
	
	public String getKnownHosts(){
		return knownHosts;
	}
	public void setKnownHosts(String knownHosts){
		this.knownHosts = knownHosts;
	}
	
	public String getFtpPath(){
		return ftppath;
	}
	public void setFtpPath(String ftppath){
		this.ftppath = ftppath;
	}
	
	public String getCsp(){
		return csp;
	}
	public void setCsp(String csp){
		this.csp = csp;
	}
	
	public boolean getAllowTempName(){
		return allowTempName;
	}
	
	public void setAllowTempName(boolean allowTempName){
		this.allowTempName = allowTempName;
	}
	
	public String getTempNameExt(){
		return tempNameExt;
	}
	
	public void setTempNameExt(String tempNameExt){
		this.tempNameExt = tempNameExt;
	}
}
