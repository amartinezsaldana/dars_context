// Generated 17-ene-2020 11:15:02 by Hibernate Tools 3.5.0.Final
package hibernateBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class CourtTypesBean  {


     private long COURT_TYPE_ID;
     private String COURT_TYPE_NAME;
     private String COURT_TYPE_CODE;
     private String COURT_INITIALS;

    public CourtTypesBean() {
    }

	
    public CourtTypesBean(long COURT_TYPE_ID, String COURT_TYPE_NAME) {
        this.COURT_TYPE_ID = COURT_TYPE_ID;
        this.COURT_TYPE_NAME = COURT_TYPE_NAME;
    }
    public CourtTypesBean(long COURT_TYPE_ID, String COURT_TYPE_NAME, String COURT_TYPE_CODE, String COURT_INITIALS) {
       this.COURT_TYPE_ID = COURT_TYPE_ID;
       this.COURT_TYPE_NAME = COURT_TYPE_NAME;
       this.COURT_TYPE_CODE = COURT_TYPE_CODE;
       this.COURT_INITIALS = COURT_INITIALS;
    }
   
    public long getCOURT_TYPE_ID() {
			     return COURT_TYPE_ID;

    }
    
    public void setCOURT_TYPE_ID(long COURT_TYPE_ID) {
        this.COURT_TYPE_ID = COURT_TYPE_ID;
    }
    public String getCOURT_TYPE_NAME() {
			 	 return Utiles.esNulo(COURT_TYPE_NAME);

    }
    
    public void setCOURT_TYPE_NAME(String COURT_TYPE_NAME) {
        this.COURT_TYPE_NAME = COURT_TYPE_NAME;
    }
    public String getCOURT_TYPE_CODE() {
			 	 return Utiles.esNulo(COURT_TYPE_CODE);

    }
    
    public void setCOURT_TYPE_CODE(String COURT_TYPE_CODE) {
        this.COURT_TYPE_CODE = COURT_TYPE_CODE;
    }
    public String getCOURT_INITIALS() {
			 	 return Utiles.esNulo(COURT_INITIALS);

    }
    
    public void setCOURT_INITIALS(String COURT_INITIALS) {
        this.COURT_INITIALS = COURT_INITIALS;
    }


public boolean compare( CourtTypesBean Object) throws Exception {
           if(!this.getCOURT_TYPE_NAME().equals(Object.getCOURT_TYPE_NAME() ) ){
           		return false;
           }
           if(!this.getCOURT_TYPE_CODE().equals(Object.getCOURT_TYPE_CODE() ) ){
           		return false;
           }
           if(!this.getCOURT_INITIALS().equals(Object.getCOURT_INITIALS() ) ){
           		return false;
           }
        return true;       
    }

public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{
	try
	{
						    COURT_TYPE_ID = Utiles.getParameter(req,"COURT_TYPE_ID"+Utiles.esNulo(sufix));
				    COURT_TYPE_NAME = Utiles.getParameter(req,"COURT_TYPE_NAME"+Utiles.esNulo(sufix));
				    COURT_TYPE_CODE = Utiles.getParameter(req,"COURT_TYPE_CODE"+Utiles.esNulo(sufix));
				    COURT_INITIALS = Utiles.getParameter(req,"COURT_INITIALS"+Utiles.esNulo(sufix));
	}
	catch(ParamRequestException e)
	{
		throw new RdhiBeanException(e.getMessage());
	}
}
	
}


