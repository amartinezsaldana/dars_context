// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo04PukBean  {


     private long TIPO_04_ID;
     private String ICC;
     private String PUK1;
     private String PUK2;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo04PukBean() {
    }

	
    public Tipo04PukBean(long TIPO_04_ID, long RESPONSE_ID) {
        this.TIPO_04_ID = TIPO_04_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo04PukBean(long TIPO_04_ID, String ICC, String PUK1, String PUK2, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_04_ID = TIPO_04_ID;
       this.ICC = ICC;
       this.PUK1 = PUK1;
       this.PUK2 = PUK2;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_04_ID() {
			     return TIPO_04_ID;

    }
    
    public void setTIPO_04_ID(long TIPO_04_ID) {
        this.TIPO_04_ID = TIPO_04_ID;
    }
    public String getICC() {
			 	 return Utiles.esNulo(ICC);

    }
    
    public void setICC(String ICC) {
        this.ICC = ICC;
    }
    public String getPUK1() {
			 	 return Utiles.esNulo(PUK1);

    }
    
    public void setPUK1(String PUK1) {
        this.PUK1 = PUK1;
    }
    public String getPUK2() {
			 	 return Utiles.esNulo(PUK2);

    }
    
    public void setPUK2(String PUK2) {
        this.PUK2 = PUK2;
    }
    public long getRECORD_NUMBER() {
			     return RECORD_NUMBER;

    }
    
    public void setRECORD_NUMBER(long RECORD_NUMBER) {
        this.RECORD_NUMBER = RECORD_NUMBER;
    }
    public String getADDITIONAL_OTHER_INFO() {
			 	 return Utiles.esNulo(ADDITIONAL_OTHER_INFO);

    }
    
    public void setADDITIONAL_OTHER_INFO(String ADDITIONAL_OTHER_INFO) {
        this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
    }
    public String getADDITIONAL_CONTACT_INFO() {
			 	 return Utiles.esNulo(ADDITIONAL_CONTACT_INFO);

    }
    
    public void setADDITIONAL_CONTACT_INFO(String ADDITIONAL_CONTACT_INFO) {
        this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
    }
    public long getRESPONSE_ID() {
			     return RESPONSE_ID;

    }
    
    public void setRESPONSE_ID(long RESPONSE_ID) {
        this.RESPONSE_ID = RESPONSE_ID;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    TIPO_04_ID = Utiles.getParameter(req,"TIPO_04_ID"+Utiles.esNulo(sufix));
				    ICC = Utiles.getParameter(req,"ICC"+Utiles.esNulo(sufix));
				    PUK1 = Utiles.getParameter(req,"PUK1"+Utiles.esNulo(sufix));
				    PUK2 = Utiles.getParameter(req,"PUK2"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


