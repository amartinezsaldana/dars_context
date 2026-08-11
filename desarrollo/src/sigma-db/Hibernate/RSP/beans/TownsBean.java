// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class TownsBean  {


     private long TOWN_ID;
     private String TOWN_NAME;
     private long HAS_COURT;
     private String TOWN_SHOW;
     private String PROVINCE_CODE;
     private String TOWN_CODE;
     private String TOWN_CODE_XML;

    public TownsBean() {
    }

	
    public TownsBean(long TOWN_ID, String TOWN_NAME, long HAS_COURT, String TOWN_SHOW, String PROVINCE_CODE, String TOWN_CODE) {
        this.TOWN_ID = TOWN_ID;
        this.TOWN_NAME = TOWN_NAME;
        this.HAS_COURT = HAS_COURT;
        this.TOWN_SHOW = TOWN_SHOW;
        this.PROVINCE_CODE = PROVINCE_CODE;
        this.TOWN_CODE = TOWN_CODE;
    }
    public TownsBean(long TOWN_ID, String TOWN_NAME, long HAS_COURT, String TOWN_SHOW, String PROVINCE_CODE, String TOWN_CODE, String TOWN_CODE_XML) {
       this.TOWN_ID = TOWN_ID;
       this.TOWN_NAME = TOWN_NAME;
       this.HAS_COURT = HAS_COURT;
       this.TOWN_SHOW = TOWN_SHOW;
       this.PROVINCE_CODE = PROVINCE_CODE;
       this.TOWN_CODE = TOWN_CODE;
       this.TOWN_CODE_XML = TOWN_CODE_XML;
    }
   
    public long getTOWN_ID() {
			     return TOWN_ID;

    }
    
    public void setTOWN_ID(long TOWN_ID) {
        this.TOWN_ID = TOWN_ID;
    }
    public String getTOWN_NAME() {
			 	 return Utiles.esNulo(TOWN_NAME);

    }
    
    public void setTOWN_NAME(String TOWN_NAME) {
        this.TOWN_NAME = TOWN_NAME;
    }
    public long getHAS_COURT() {
			     return HAS_COURT;

    }
    
    public void setHAS_COURT(long HAS_COURT) {
        this.HAS_COURT = HAS_COURT;
    }
    public String getTOWN_SHOW() {
			 	 return Utiles.esNulo(TOWN_SHOW);

    }
    
    public void setTOWN_SHOW(String TOWN_SHOW) {
        this.TOWN_SHOW = TOWN_SHOW;
    }
    public String getPROVINCE_CODE() {
			 	 return Utiles.esNulo(PROVINCE_CODE);

    }
    
    public void setPROVINCE_CODE(String PROVINCE_CODE) {
        this.PROVINCE_CODE = PROVINCE_CODE;
    }
    public String getTOWN_CODE() {
			 	 return Utiles.esNulo(TOWN_CODE);

    }
    
    public void setTOWN_CODE(String TOWN_CODE) {
        this.TOWN_CODE = TOWN_CODE;
    }
    public String getTOWN_CODE_XML() {
			 	 return Utiles.esNulo(TOWN_CODE_XML);

    }
    
    public void setTOWN_CODE_XML(String TOWN_CODE_XML) {
        this.TOWN_CODE_XML = TOWN_CODE_XML;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    TOWN_ID = Utiles.getParameter(req,"TOWN_ID"+Utiles.esNulo(sufix));
				    TOWN_NAME = Utiles.getParameter(req,"TOWN_NAME"+Utiles.esNulo(sufix));
				    HAS_COURT = Utiles.getParameter(req,"HAS_COURT"+Utiles.esNulo(sufix));
				    TOWN_SHOW = Utiles.getParameter(req,"TOWN_SHOW"+Utiles.esNulo(sufix));
				    PROVINCE_CODE = Utiles.getParameter(req,"PROVINCE_CODE"+Utiles.esNulo(sufix));
				    TOWN_CODE = Utiles.getParameter(req,"TOWN_CODE"+Utiles.esNulo(sufix));
				    TOWN_CODE_XML = Utiles.getParameter(req,"TOWN_CODE_XML"+Utiles.esNulo(sufix));
}
	
}


