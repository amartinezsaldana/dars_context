// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class CountriesBean  {


     private long COUNTRY_ID;
     private String COUNTRY_CODE;
     private String COUNTRY_NAME;

    public CountriesBean() {
    }

    public CountriesBean(long COUNTRY_ID, String COUNTRY_CODE, String COUNTRY_NAME) {
       this.COUNTRY_ID = COUNTRY_ID;
       this.COUNTRY_CODE = COUNTRY_CODE;
       this.COUNTRY_NAME = COUNTRY_NAME;
    }
   
    public long getCOUNTRY_ID() {
			     return COUNTRY_ID;

    }
    
    public void setCOUNTRY_ID(long COUNTRY_ID) {
        this.COUNTRY_ID = COUNTRY_ID;
    }
    public String getCOUNTRY_CODE() {
			 	 return Utiles.esNulo(COUNTRY_CODE);

    }
    
    public void setCOUNTRY_CODE(String COUNTRY_CODE) {
        this.COUNTRY_CODE = COUNTRY_CODE;
    }
    public String getCOUNTRY_NAME() {
			 	 return Utiles.esNulo(COUNTRY_NAME);

    }
    
    public void setCOUNTRY_NAME(String COUNTRY_NAME) {
        this.COUNTRY_NAME = COUNTRY_NAME;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    COUNTRY_ID = Utiles.getParameter(req,"COUNTRY_ID"+Utiles.esNulo(sufix));
				    COUNTRY_CODE = Utiles.getParameter(req,"COUNTRY_CODE"+Utiles.esNulo(sufix));
				    COUNTRY_NAME = Utiles.getParameter(req,"COUNTRY_NAME"+Utiles.esNulo(sufix));
}
	
}


