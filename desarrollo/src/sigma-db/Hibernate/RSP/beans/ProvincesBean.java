// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class ProvincesBean  {


     private long PROVINCE_ID;
     private String PROVINCE_NAME;
     private long COUNTRY_ID;
     private String PROVINCE_CODE;

    public ProvincesBean() {
    }

    public ProvincesBean(long PROVINCE_ID, String PROVINCE_NAME, long COUNTRY_ID, String PROVINCE_CODE) {
       this.PROVINCE_ID = PROVINCE_ID;
       this.PROVINCE_NAME = PROVINCE_NAME;
       this.COUNTRY_ID = COUNTRY_ID;
       this.PROVINCE_CODE = PROVINCE_CODE;
    }
   
    public long getPROVINCE_ID() {
			     return PROVINCE_ID;

    }
    
    public void setPROVINCE_ID(long PROVINCE_ID) {
        this.PROVINCE_ID = PROVINCE_ID;
    }
    public String getPROVINCE_NAME() {
			 	 return Utiles.esNulo(PROVINCE_NAME);

    }
    
    public void setPROVINCE_NAME(String PROVINCE_NAME) {
        this.PROVINCE_NAME = PROVINCE_NAME;
    }
    public long getCOUNTRY_ID() {
			     return COUNTRY_ID;

    }
    
    public void setCOUNTRY_ID(long COUNTRY_ID) {
        this.COUNTRY_ID = COUNTRY_ID;
    }
    public String getPROVINCE_CODE() {
			 	 return Utiles.esNulo(PROVINCE_CODE);

    }
    
    public void setPROVINCE_CODE(String PROVINCE_CODE) {
        this.PROVINCE_CODE = PROVINCE_CODE;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    PROVINCE_ID = Utiles.getParameter(req,"PROVINCE_ID"+Utiles.esNulo(sufix));
				    PROVINCE_NAME = Utiles.getParameter(req,"PROVINCE_NAME"+Utiles.esNulo(sufix));
				    COUNTRY_ID = Utiles.getParameter(req,"COUNTRY_ID"+Utiles.esNulo(sufix));
				    PROVINCE_CODE = Utiles.getParameter(req,"PROVINCE_CODE"+Utiles.esNulo(sufix));
}
	
}


