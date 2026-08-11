// Generated 17-ene-2020 11:08:39 by Hibernate Tools 3.5.0.Final
package hibernateBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class AuditLeBean  {


     private String AU_LE_ID;
     private String AU_LE_DATE;
     private long AUDIT_ACTION_ID;
     private String USER_NAME;
     private String LE_REFERENCE_NUMBER;
     private String COD_GRUPO;

    public AuditLeBean() {
    }

    public AuditLeBean(String AU_LE_ID, String AU_LE_DATE, long AUDIT_ACTION_ID, String USER_NAME, String LE_REFERENCE_NUMBER, String COD_GRUPO) {
       this.AU_LE_ID = AU_LE_ID;
       this.AU_LE_DATE = AU_LE_DATE;
       this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
       this.USER_NAME = USER_NAME;
       this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
       this.COD_GRUPO = COD_GRUPO;
    }
   
    public String getAU_LE_ID() {
			 	 return Utiles.esNulo(AU_LE_ID);

    }
    
    public void setAU_LE_ID(String AU_LE_ID) {
        this.AU_LE_ID = AU_LE_ID;
    }
    public String getAU_LE_DATE() {
			 	 return Utiles.esNulo(AU_LE_DATE);

    }
    
    public void setAU_LE_DATE(String AU_LE_DATE) {
        this.AU_LE_DATE = AU_LE_DATE;
    }
    public long getAUDIT_ACTION_ID() {
			     return AUDIT_ACTION_ID;

    }
    
    public void setAUDIT_ACTION_ID(long AUDIT_ACTION_ID) {
        this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
    }
    public String getUSER_NAME() {
			 	 return Utiles.esNulo(USER_NAME);

    }
    
    public void setUSER_NAME(String USER_NAME) {
        this.USER_NAME = USER_NAME;
    }
    public String getLE_REFERENCE_NUMBER() {
			 	 return Utiles.esNulo(LE_REFERENCE_NUMBER);

    }
    
    public void setLE_REFERENCE_NUMBER(String LE_REFERENCE_NUMBER) {
        this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
    }
    public String getCOD_GRUPO() {
			 	 return Utiles.esNulo(COD_GRUPO);

    }
    
    public void setCOD_GRUPO(String COD_GRUPO) {
        this.COD_GRUPO = COD_GRUPO;
    }


public boolean compare( AuditLeBean Object) throws Exception {
           if(!this.getAU_LE_ID().equals(Object.getAU_LE_ID() ) ){
           		return false;
           }
           if(!this.getAU_LE_DATE().equals(Object.getAU_LE_DATE() ) ){
           		return false;
           }
           if(!this.getUSER_NAME().equals(Object.getUSER_NAME() ) ){
           		return false;
           }
           if(!this.getLE_REFERENCE_NUMBER().equals(Object.getLE_REFERENCE_NUMBER() ) ){
           		return false;
           }
           if(!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO() ) ){
           		return false;
           }
        return true;       
    }

public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{
	try
	{
						    AU_LE_ID = Utiles.getParameter(req,"AU_LE_ID"+Utiles.esNulo(sufix));
				    AU_LE_DATE = Utiles.getParameter(req,"AU_LE_DATE"+Utiles.esNulo(sufix));
				    AUDIT_ACTION_ID = Utiles.getParameter(req,"AUDIT_ACTION_ID"+Utiles.esNulo(sufix));
				    USER_NAME = Utiles.getParameter(req,"USER_NAME"+Utiles.esNulo(sufix));
				    LE_REFERENCE_NUMBER = Utiles.getParameter(req,"LE_REFERENCE_NUMBER"+Utiles.esNulo(sufix));
				    COD_GRUPO = Utiles.getParameter(req,"COD_GRUPO"+Utiles.esNulo(sufix));
	}
	catch(ParamRequestException e)
	{
		throw new RdhiBeanException(e.getMessage());
	}
}
	
}


