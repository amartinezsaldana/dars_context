// Generated 17-ene-2020 11:08:39 by Hibernate Tools 3.5.0.Final
package hibernateBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class AuditDrBean  {


     private String AU_DR_ID;
     private String AU_DR_DATE;
     private long AUDIT_ACTION_ID;
     private String USER_NAME;
     private String DR_REQUEST_ID;
     private String COD_GRUPO;
     private String ORIGINAL_DR_REQUEST_ID;

    public AuditDrBean() {
    }

	
    public AuditDrBean(String AU_DR_ID, String AU_DR_DATE, long AUDIT_ACTION_ID, String USER_NAME, String DR_REQUEST_ID, String COD_GRUPO) {
        this.AU_DR_ID = AU_DR_ID;
        this.AU_DR_DATE = AU_DR_DATE;
        this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
        this.USER_NAME = USER_NAME;
        this.DR_REQUEST_ID = DR_REQUEST_ID;
        this.COD_GRUPO = COD_GRUPO;
    }
    public AuditDrBean(String AU_DR_ID, String AU_DR_DATE, long AUDIT_ACTION_ID, String USER_NAME, String DR_REQUEST_ID, String COD_GRUPO, String ORIGINAL_DR_REQUEST_ID) {
       this.AU_DR_ID = AU_DR_ID;
       this.AU_DR_DATE = AU_DR_DATE;
       this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
       this.USER_NAME = USER_NAME;
       this.DR_REQUEST_ID = DR_REQUEST_ID;
       this.COD_GRUPO = COD_GRUPO;
       this.ORIGINAL_DR_REQUEST_ID = ORIGINAL_DR_REQUEST_ID;
    }
   
    public String getAU_DR_ID() {
			 	 return Utiles.esNulo(AU_DR_ID);

    }
    
    public void setAU_DR_ID(String AU_DR_ID) {
        this.AU_DR_ID = AU_DR_ID;
    }
    public String getAU_DR_DATE() {
			 	 return Utiles.esNulo(AU_DR_DATE);

    }
    
    public void setAU_DR_DATE(String AU_DR_DATE) {
        this.AU_DR_DATE = AU_DR_DATE;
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
    public String getDR_REQUEST_ID() {
			 	 return Utiles.esNulo(DR_REQUEST_ID);

    }
    
    public void setDR_REQUEST_ID(String DR_REQUEST_ID) {
        this.DR_REQUEST_ID = DR_REQUEST_ID;
    }
    public String getCOD_GRUPO() {
			 	 return Utiles.esNulo(COD_GRUPO);

    }
    
    public void setCOD_GRUPO(String COD_GRUPO) {
        this.COD_GRUPO = COD_GRUPO;
    }
    public String getORIGINAL_DR_REQUEST_ID() {
			 	 return Utiles.esNulo(ORIGINAL_DR_REQUEST_ID);

    }
    
    public void setORIGINAL_DR_REQUEST_ID(String ORIGINAL_DR_REQUEST_ID) {
        this.ORIGINAL_DR_REQUEST_ID = ORIGINAL_DR_REQUEST_ID;
    }


public boolean compare( AuditDrBean Object) throws Exception {
           if(!this.getAU_DR_ID().equals(Object.getAU_DR_ID() ) ){
           		return false;
           }
           if(!this.getAU_DR_DATE().equals(Object.getAU_DR_DATE() ) ){
           		return false;
           }
           if(!this.getUSER_NAME().equals(Object.getUSER_NAME() ) ){
           		return false;
           }
           if(!this.getDR_REQUEST_ID().equals(Object.getDR_REQUEST_ID() ) ){
           		return false;
           }
           if(!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO() ) ){
           		return false;
           }
           if(!this.getORIGINAL_DR_REQUEST_ID().equals(Object.getORIGINAL_DR_REQUEST_ID() ) ){
           		return false;
           }
        return true;       
    }

public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{
	try
	{
						    AU_DR_ID = Utiles.getParameter(req,"AU_DR_ID"+Utiles.esNulo(sufix));
				    AU_DR_DATE = Utiles.getParameter(req,"AU_DR_DATE"+Utiles.esNulo(sufix));
				    AUDIT_ACTION_ID = Utiles.getParameter(req,"AUDIT_ACTION_ID"+Utiles.esNulo(sufix));
				    USER_NAME = Utiles.getParameter(req,"USER_NAME"+Utiles.esNulo(sufix));
				    DR_REQUEST_ID = Utiles.getParameter(req,"DR_REQUEST_ID"+Utiles.esNulo(sufix));
				    COD_GRUPO = Utiles.getParameter(req,"COD_GRUPO"+Utiles.esNulo(sufix));
				    ORIGINAL_DR_REQUEST_ID = Utiles.getParameter(req,"ORIGINAL_DR_REQUEST_ID"+Utiles.esNulo(sufix));
	}
	catch(ParamRequestException e)
	{
		throw new RdhiBeanException(e.getMessage());
	}
}
	
}


