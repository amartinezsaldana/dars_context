// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class DataHeadersBean  {


     private long DATA_HEADER_ID;
     private String TIMESTAMP;
     private long COUNTRY_ID;
     private String REQUEST_NUMBER;
     private long CSP_ID;
     private long WARRANT_ID;
     private long COURT_ID;

    public DataHeadersBean() {
    }

	
    public DataHeadersBean(long DATA_HEADER_ID, long COUNTRY_ID, long CSP_ID) {
        this.DATA_HEADER_ID = DATA_HEADER_ID;
        this.COUNTRY_ID = COUNTRY_ID;
        this.CSP_ID = CSP_ID;
    }
    public DataHeadersBean(long DATA_HEADER_ID, long COUNTRY_ID, String REQUEST_NUMBER, long CSP_ID, long WARRANT_ID, long COURT_ID) {
       this.DATA_HEADER_ID = DATA_HEADER_ID;
       this.COUNTRY_ID = COUNTRY_ID;
       this.REQUEST_NUMBER = REQUEST_NUMBER;
       this.CSP_ID = CSP_ID;
       this.WARRANT_ID = WARRANT_ID;
       this.COURT_ID = COURT_ID;
    }
   
    public long getDATA_HEADER_ID() {
			     return DATA_HEADER_ID;

    }
    
    public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
        this.DATA_HEADER_ID = DATA_HEADER_ID;
    }
    public String getTIMESTAMP() {
			 	 return Utiles.esNulo(TIMESTAMP);

    }
    
    public void setTIMESTAMP(String TIMESTAMP) {
        this.TIMESTAMP = TIMESTAMP;
    }
    public long getCOUNTRY_ID() {
			     return COUNTRY_ID;

    }
    
    public void setCOUNTRY_ID(long COUNTRY_ID) {
        this.COUNTRY_ID = COUNTRY_ID;
    }
    public String getREQUEST_NUMBER() {
			 	 return Utiles.esNulo(REQUEST_NUMBER);

    }
    
    public void setREQUEST_NUMBER(String REQUEST_NUMBER) {
        this.REQUEST_NUMBER = REQUEST_NUMBER;
    }
    public long getCSP_ID() {
			     return CSP_ID;

    }
    
    public void setCSP_ID(long CSP_ID) {
        this.CSP_ID = CSP_ID;
    }
    public long getWARRANT_ID() {
			     return WARRANT_ID;

    }
    
    public void setWARRANT_ID(long WARRANT_ID) {
        this.WARRANT_ID = WARRANT_ID;
    }
    public long getCOURT_ID() {
			     return COURT_ID;

    }
    
    public void setCOURT_ID(long COURT_ID) {
        this.COURT_ID = COURT_ID;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    DATA_HEADER_ID = Utiles.getParameter(req,"DATA_HEADER_ID"+Utiles.esNulo(sufix));
				    TIMESTAMP = Utiles.getParameter(req,"TIMESTAMP"+Utiles.esNulo(sufix));
				    COUNTRY_ID = Utiles.getParameter(req,"COUNTRY_ID"+Utiles.esNulo(sufix));
				    REQUEST_NUMBER = Utiles.getParameter(req,"REQUEST_NUMBER"+Utiles.esNulo(sufix));
				    CSP_ID = Utiles.getParameter(req,"CSP_ID"+Utiles.esNulo(sufix));
				    WARRANT_ID = Utiles.getParameter(req,"WARRANT_ID"+Utiles.esNulo(sufix));
				    COURT_ID = Utiles.getParameter(req,"COURT_ID"+Utiles.esNulo(sufix));
}
	
}


