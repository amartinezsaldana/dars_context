// Generated 17-ene-2020 11:15:02 by Hibernate Tools 3.5.0.Final
package hibernateBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class CourtsBean  {


     private long COURT_ID;
     private String COURT_CODE;
     private String COURT_DESC;
     private String COURT_SHOW;
     private String COURT_NUMBER;
     private long COURT_TYPE_ID;
     private long TOWN_ID;
     private long PROVINCE_ID;
     private String FUNCTIONAL_UNIT_CODE;

    public CourtsBean() {
    }

	
    public CourtsBean(long COURT_ID, String COURT_DESC, long COURT_TYPE_ID, long TOWN_ID, long PROVINCE_ID) {
        this.COURT_ID = COURT_ID;
        this.COURT_DESC = COURT_DESC;
        this.COURT_TYPE_ID = COURT_TYPE_ID;
        this.TOWN_ID = TOWN_ID;
        this.PROVINCE_ID = PROVINCE_ID;
    }
    public CourtsBean(long COURT_ID, String COURT_CODE, String COURT_DESC, String COURT_SHOW, String COURT_NUMBER, long COURT_TYPE_ID, long TOWN_ID, long PROVINCE_ID, String FUNCTIONAL_UNIT_CODE) {
       this.COURT_ID = COURT_ID;
       this.COURT_CODE = COURT_CODE;
       this.COURT_DESC = COURT_DESC;
       this.COURT_SHOW = COURT_SHOW;
       this.COURT_NUMBER = COURT_NUMBER;
       this.COURT_TYPE_ID = COURT_TYPE_ID;
       this.TOWN_ID = TOWN_ID;
       this.PROVINCE_ID = PROVINCE_ID;
       this.FUNCTIONAL_UNIT_CODE = FUNCTIONAL_UNIT_CODE;
    }
   
    public long getCOURT_ID() {
			     return COURT_ID;

    }
    
    public void setCOURT_ID(long COURT_ID) {
        this.COURT_ID = COURT_ID;
    }
    public String getCOURT_CODE() {
			 	 return Utiles.esNulo(COURT_CODE);

    }
    
    public void setCOURT_CODE(String COURT_CODE) {
        this.COURT_CODE = COURT_CODE;
    }
    public String getCOURT_DESC() {
			 	 return Utiles.esNulo(COURT_DESC);

    }
    
    public void setCOURT_DESC(String COURT_DESC) {
        this.COURT_DESC = COURT_DESC;
    }
    public String getCOURT_SHOW() {
			 	 return Utiles.esNulo(COURT_SHOW);

    }
    
    public void setCOURT_SHOW(String COURT_SHOW) {
        this.COURT_SHOW = COURT_SHOW;
    }
    public String getCOURT_NUMBER() {
			 	 return Utiles.esNulo(COURT_NUMBER);

    }
    
    public void setCOURT_NUMBER(String COURT_NUMBER) {
        this.COURT_NUMBER = COURT_NUMBER;
    }
    public long getCOURT_TYPE_ID() {
			     return COURT_TYPE_ID;

    }
    
    public void setCOURT_TYPE_ID(long COURT_TYPE_ID) {
        this.COURT_TYPE_ID = COURT_TYPE_ID;
    }
    public long getTOWN_ID() {
			     return TOWN_ID;

    }
    
    public void setTOWN_ID(long TOWN_ID) {
        this.TOWN_ID = TOWN_ID;
    }
    public long getPROVINCE_ID() {
			     return PROVINCE_ID;

    }
    
    public void setPROVINCE_ID(long PROVINCE_ID) {
        this.PROVINCE_ID = PROVINCE_ID;
    }
    public String getFUNCTIONAL_UNIT_CODE() {
			 	 return Utiles.esNulo(FUNCTIONAL_UNIT_CODE);

    }
    
    public void setFUNCTIONAL_UNIT_CODE(String FUNCTIONAL_UNIT_CODE) {
        this.FUNCTIONAL_UNIT_CODE = FUNCTIONAL_UNIT_CODE;
    }


public boolean compare( CourtsBean Object) throws Exception {
           if(!this.getCOURT_CODE().equals(Object.getCOURT_CODE() ) ){
           		return false;
           }
           if(!this.getCOURT_DESC().equals(Object.getCOURT_DESC() ) ){
           		return false;
           }
           if(!this.getCOURT_SHOW().equals(Object.getCOURT_SHOW() ) ){
           		return false;
           }
           if(!this.getCOURT_NUMBER().equals(Object.getCOURT_NUMBER() ) ){
           		return false;
           }
           if(!this.getFUNCTIONAL_UNIT_CODE().equals(Object.getFUNCTIONAL_UNIT_CODE() ) ){
           		return false;
           }
        return true;       
    }

public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{
	try
	{
						    COURT_ID = Utiles.getParameter(req,"COURT_ID"+Utiles.esNulo(sufix));
				    COURT_CODE = Utiles.getParameter(req,"COURT_CODE"+Utiles.esNulo(sufix));
				    COURT_DESC = Utiles.getParameter(req,"COURT_DESC"+Utiles.esNulo(sufix));
				    COURT_SHOW = Utiles.getParameter(req,"COURT_SHOW"+Utiles.esNulo(sufix));
				    COURT_NUMBER = Utiles.getParameter(req,"COURT_NUMBER"+Utiles.esNulo(sufix));
				    COURT_TYPE_ID = Utiles.getParameter(req,"COURT_TYPE_ID"+Utiles.esNulo(sufix));
				    TOWN_ID = Utiles.getParameter(req,"TOWN_ID"+Utiles.esNulo(sufix));
				    PROVINCE_ID = Utiles.getParameter(req,"PROVINCE_ID"+Utiles.esNulo(sufix));
				    FUNCTIONAL_UNIT_CODE = Utiles.getParameter(req,"FUNCTIONAL_UNIT_CODE"+Utiles.esNulo(sufix));
	}
	catch(ParamRequestException e)
	{
		throw new RdhiBeanException(e.getMessage());
	}
}
	
}


