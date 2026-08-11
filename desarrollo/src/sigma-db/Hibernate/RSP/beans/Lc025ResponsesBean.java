// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;


import java.sql.Timestamp;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Lc025ResponsesBean  {


     private long LC025_ID;
     private long LC025_LC003_ID;
     private Timestamp LC025_RECEPTION_DATE;
     private Date LC025_CREATION_DATE;
     private long LC025_RSP_STATUS_ID;
     private long LC025_RSP_PROC_STATE_ID;
     private long LC025_DATA_TYPE;
     private String LC025_ADDITIONAL_OTHER_INFO;
     private String LC025_ADDITIONAL_CONTACT_INFO;
     private String LC025_FILENAME;
     private String LC025_FILEPATH;
     private long LC025_LC027_ID;
     private long LC025_ETSI_TYPE;

    public Lc025ResponsesBean() {
    }

	
    public Lc025ResponsesBean(long LC025_ID, long LC025_LC003_ID, Timestamp LC025_RECEPTION_DATE, Date LC025_CREATION_DATE, long LC025_DATA_TYPE, String LC025_FILENAME, long LC025_LC027_ID) {
        this.LC025_ID = LC025_ID;
        this.LC025_LC003_ID = LC025_LC003_ID;
        this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
        this.LC025_CREATION_DATE = LC025_CREATION_DATE;
        this.LC025_DATA_TYPE = LC025_DATA_TYPE;
        this.LC025_FILENAME = LC025_FILENAME;
        this.LC025_LC027_ID = LC025_LC027_ID;
    }
    public Lc025ResponsesBean(long LC025_ID, long LC025_LC003_ID, Timestamp LC025_RECEPTION_DATE, Date LC025_CREATION_DATE, long LC025_RSP_STATUS_ID, long LC025_RSP_PROC_STATE_ID, long LC025_DATA_TYPE, String LC025_ADDITIONAL_OTHER_INFO, String LC025_ADDITIONAL_CONTACT_INFO, String LC025_FILENAME, String LC025_FILEPATH, long LC025_LC027_ID, long LC025_ETSI_TYPE) {
       this.LC025_ID = LC025_ID;
       this.LC025_LC003_ID = LC025_LC003_ID;
       this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
       this.LC025_CREATION_DATE = LC025_CREATION_DATE;
       this.LC025_RSP_STATUS_ID = LC025_RSP_STATUS_ID;
       this.LC025_RSP_PROC_STATE_ID = LC025_RSP_PROC_STATE_ID;
       this.LC025_DATA_TYPE = LC025_DATA_TYPE;
       this.LC025_ADDITIONAL_OTHER_INFO = LC025_ADDITIONAL_OTHER_INFO;
       this.LC025_ADDITIONAL_CONTACT_INFO = LC025_ADDITIONAL_CONTACT_INFO;
       this.LC025_FILENAME = LC025_FILENAME;
       this.LC025_FILEPATH = LC025_FILEPATH;
       this.LC025_LC027_ID = LC025_LC027_ID;
       this.LC025_ETSI_TYPE = LC025_ETSI_TYPE;
    }
   
    public long getLC025_ID() {
			     return LC025_ID;

    }
    
    public void setLC025_ID(long LC025_ID) {
        this.LC025_ID = LC025_ID;
    }
    public long getLC025_LC003_ID() {
			     return LC025_LC003_ID;

    }
    
    public void setLC025_LC003_ID(long LC025_LC003_ID) {
        this.LC025_LC003_ID = LC025_LC003_ID;
    }
    public Timestamp getLC025_RECEPTION_DATE() {
			     return LC025_RECEPTION_DATE;

    }
    
    public void setLC025_RECEPTION_DATE(Timestamp LC025_RECEPTION_DATE) {
        this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
    }
    public Date getLC025_CREATION_DATE() {
			     return LC025_CREATION_DATE;

    }
    
    public void setLC025_CREATION_DATE(Date LC025_CREATION_DATE) {
        this.LC025_CREATION_DATE = LC025_CREATION_DATE;
    }
    public long getLC025_RSP_STATUS_ID() {
			     return LC025_RSP_STATUS_ID;

    }
    
    public void setLC025_RSP_STATUS_ID(long LC025_RSP_STATUS_ID) {
        this.LC025_RSP_STATUS_ID = LC025_RSP_STATUS_ID;
    }
    public long getLC025_RSP_PROC_STATE_ID() {
			     return LC025_RSP_PROC_STATE_ID;

    }
    
    public void setLC025_RSP_PROC_STATE_ID(long LC025_RSP_PROC_STATE_ID) {
        this.LC025_RSP_PROC_STATE_ID = LC025_RSP_PROC_STATE_ID;
    }
    public long getLC025_DATA_TYPE() {
			     return LC025_DATA_TYPE;

    }
    
    public void setLC025_DATA_TYPE(long LC025_DATA_TYPE) {
        this.LC025_DATA_TYPE = LC025_DATA_TYPE;
    }
    public String getLC025_ADDITIONAL_OTHER_INFO() {
			 	 return Utiles.esNulo(LC025_ADDITIONAL_OTHER_INFO);

    }
    
    public void setLC025_ADDITIONAL_OTHER_INFO(String LC025_ADDITIONAL_OTHER_INFO) {
        this.LC025_ADDITIONAL_OTHER_INFO = LC025_ADDITIONAL_OTHER_INFO;
    }
    public String getLC025_ADDITIONAL_CONTACT_INFO() {
			 	 return Utiles.esNulo(LC025_ADDITIONAL_CONTACT_INFO);

    }
    
    public void setLC025_ADDITIONAL_CONTACT_INFO(String LC025_ADDITIONAL_CONTACT_INFO) {
        this.LC025_ADDITIONAL_CONTACT_INFO = LC025_ADDITIONAL_CONTACT_INFO;
    }
    public String getLC025_FILENAME() {
			 	 return Utiles.esNulo(LC025_FILENAME);

    }
    
    public void setLC025_FILENAME(String LC025_FILENAME) {
        this.LC025_FILENAME = LC025_FILENAME;
    }
    public String getLC025_FILEPATH() {
			 	 return Utiles.esNulo(LC025_FILEPATH);

    }
    
    public void setLC025_FILEPATH(String LC025_FILEPATH) {
        this.LC025_FILEPATH = LC025_FILEPATH;
    }
    public long getLC025_LC027_ID() {
			     return LC025_LC027_ID;

    }
    
    public void setLC025_LC027_ID(long LC025_LC027_ID) {
        this.LC025_LC027_ID = LC025_LC027_ID;
    }
    public long getLC025_ETSI_TYPE() {
			     return LC025_ETSI_TYPE;

    }
    
    public void setLC025_ETSI_TYPE(long LC025_ETSI_TYPE) {
        this.LC025_ETSI_TYPE = LC025_ETSI_TYPE;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    LC025_ID = Utiles.getParameter(req,"LC025_ID"+Utiles.esNulo(sufix));
				    LC025_LC003_ID = Utiles.getParameter(req,"LC025_LC003_ID"+Utiles.esNulo(sufix));
				    LC025_RECEPTION_DATE = Utiles.getParameter(req,"LC025_RECEPTION_DATE"+Utiles.esNulo(sufix));
				  	try{
				  		LC025_CREATION_DATE = Utiles.getParameterDate(req,"LC025_CREATION_DATE"+Utiles.esNulo(sufix));
				  	}catch(ParamRequestException e){
						throw new RdhiBeanException(e.getMessage());
					}
				    LC025_RSP_STATUS_ID = Utiles.getParameter(req,"LC025_RSP_STATUS_ID"+Utiles.esNulo(sufix));
				    LC025_RSP_PROC_STATE_ID = Utiles.getParameter(req,"LC025_RSP_PROC_STATE_ID"+Utiles.esNulo(sufix));
				    LC025_DATA_TYPE = Utiles.getParameter(req,"LC025_DATA_TYPE"+Utiles.esNulo(sufix));
				    LC025_ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"LC025_ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    LC025_ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"LC025_ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    LC025_FILENAME = Utiles.getParameter(req,"LC025_FILENAME"+Utiles.esNulo(sufix));
				    LC025_FILEPATH = Utiles.getParameter(req,"LC025_FILEPATH"+Utiles.esNulo(sufix));
				    LC025_LC027_ID = Utiles.getParameter(req,"LC025_LC027_ID"+Utiles.esNulo(sufix));
				    LC025_ETSI_TYPE = Utiles.getParameter(req,"LC025_ETSI_TYPE"+Utiles.esNulo(sufix));
}
	
}


