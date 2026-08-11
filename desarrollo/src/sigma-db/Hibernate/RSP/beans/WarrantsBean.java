// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class WarrantsBean  {


     private long WARRANT_PK_ID;
     private String WARRANT_ID_XML;
     private String WARRANT_CREATION_DATE;
     private long WARRANT_ATTACHMENT_ID;
     private long PROCEDURE_TYPE_ID;
     private String PROCEDURE_NUMBER;

    public WarrantsBean() {
    }

	
    public WarrantsBean(long WARRANT_PK_ID) {
        this.WARRANT_PK_ID = WARRANT_PK_ID;
    }
    public WarrantsBean(long WARRANT_PK_ID, String WARRANT_ID_XML, String WARRANT_CREATION_DATE, long WARRANT_ATTACHMENT_ID, long PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER) {
       this.WARRANT_PK_ID = WARRANT_PK_ID;
       this.WARRANT_ID_XML = WARRANT_ID_XML;
       this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
       this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
       this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
       this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
    }
   
    public long getWARRANT_PK_ID() {
			     return WARRANT_PK_ID;

    }
    
    public void setWARRANT_PK_ID(long WARRANT_PK_ID) {
        this.WARRANT_PK_ID = WARRANT_PK_ID;
    }
    public String getWARRANT_ID_XML() {
			 	 return Utiles.esNulo(WARRANT_ID_XML);

    }
    
    public void setWARRANT_ID_XML(String WARRANT_ID_XML) {
        this.WARRANT_ID_XML = WARRANT_ID_XML;
    }
    public String getWARRANT_CREATION_DATE() {
			 	 return Utiles.esNulo(WARRANT_CREATION_DATE);

    }
    
    public void setWARRANT_CREATION_DATE(String WARRANT_CREATION_DATE) {
        this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
    }
    public long getWARRANT_ATTACHMENT_ID() {
			     return WARRANT_ATTACHMENT_ID;

    }
    
    public void setWARRANT_ATTACHMENT_ID(long WARRANT_ATTACHMENT_ID) {
        this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
    }
    public long getPROCEDURE_TYPE_ID() {
			     return PROCEDURE_TYPE_ID;

    }
    
    public void setPROCEDURE_TYPE_ID(long PROCEDURE_TYPE_ID) {
        this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
    }
    public String getPROCEDURE_NUMBER() {
			 	 return Utiles.esNulo(PROCEDURE_NUMBER);

    }
    
    public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
        this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    WARRANT_PK_ID = Utiles.getParameter(req,"WARRANT_PK_ID"+Utiles.esNulo(sufix));
				    WARRANT_ID_XML = Utiles.getParameter(req,"WARRANT_ID_XML"+Utiles.esNulo(sufix));
				    WARRANT_CREATION_DATE = Utiles.getParameter(req,"WARRANT_CREATION_DATE"+Utiles.esNulo(sufix));
				    WARRANT_ATTACHMENT_ID = Utiles.getParameter(req,"WARRANT_ATTACHMENT_ID"+Utiles.esNulo(sufix));
				    PROCEDURE_TYPE_ID = Utiles.getParameter(req,"PROCEDURE_TYPE_ID"+Utiles.esNulo(sufix));
				    PROCEDURE_NUMBER = Utiles.getParameter(req,"PROCEDURE_NUMBER"+Utiles.esNulo(sufix));
}
	
}


