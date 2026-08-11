// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class CourtTypesBean  {


     private long COURT_TYPE_ID;
     private String COURT_TYPE_NAME;
     private String COURT_TYPE_CODE;

    public CourtTypesBean() {
    }

	
    public CourtTypesBean(long COURT_TYPE_ID, String COURT_TYPE_NAME) {
        this.COURT_TYPE_ID = COURT_TYPE_ID;
        this.COURT_TYPE_NAME = COURT_TYPE_NAME;
    }
    public CourtTypesBean(long COURT_TYPE_ID, String COURT_TYPE_NAME, String COURT_TYPE_CODE) {
       this.COURT_TYPE_ID = COURT_TYPE_ID;
       this.COURT_TYPE_NAME = COURT_TYPE_NAME;
       this.COURT_TYPE_CODE = COURT_TYPE_CODE;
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



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    COURT_TYPE_ID = Utiles.getParameter(req,"COURT_TYPE_ID"+Utiles.esNulo(sufix));
				    COURT_TYPE_NAME = Utiles.getParameter(req,"COURT_TYPE_NAME"+Utiles.esNulo(sufix));
				    COURT_TYPE_CODE = Utiles.getParameter(req,"COURT_TYPE_CODE"+Utiles.esNulo(sufix));
}
	
}


