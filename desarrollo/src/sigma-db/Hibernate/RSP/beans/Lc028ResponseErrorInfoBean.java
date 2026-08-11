// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Lc028ResponseErrorInfoBean  {


     private long LC0028_ID;
     private long LC0028_LC025_ID;
     private String LC028_ERROR_INFO;
     private String LC028_ERROR_CONTACT_INFO;

    public Lc028ResponseErrorInfoBean() {
    }

	
    public Lc028ResponseErrorInfoBean(long LC0028_ID, long LC0028_LC025_ID) {
        this.LC0028_ID = LC0028_ID;
        this.LC0028_LC025_ID = LC0028_LC025_ID;
    }
    public Lc028ResponseErrorInfoBean(long LC0028_ID, long LC0028_LC025_ID, String LC028_ERROR_INFO, String LC028_ERROR_CONTACT_INFO) {
       this.LC0028_ID = LC0028_ID;
       this.LC0028_LC025_ID = LC0028_LC025_ID;
       this.LC028_ERROR_INFO = LC028_ERROR_INFO;
       this.LC028_ERROR_CONTACT_INFO = LC028_ERROR_CONTACT_INFO;
    }
   
    public long getLC0028_ID() {
			     return LC0028_ID;

    }
    
    public void setLC0028_ID(long LC0028_ID) {
        this.LC0028_ID = LC0028_ID;
    }
    public long getLC0028_LC025_ID() {
			     return LC0028_LC025_ID;

    }
    
    public void setLC0028_LC025_ID(long LC0028_LC025_ID) {
        this.LC0028_LC025_ID = LC0028_LC025_ID;
    }
    public String getLC028_ERROR_INFO() {
			 	 return Utiles.esNulo(LC028_ERROR_INFO);

    }
    
    public void setLC028_ERROR_INFO(String LC028_ERROR_INFO) {
        this.LC028_ERROR_INFO = LC028_ERROR_INFO;
    }
    public String getLC028_ERROR_CONTACT_INFO() {
			 	 return Utiles.esNulo(LC028_ERROR_CONTACT_INFO);

    }
    
    public void setLC028_ERROR_CONTACT_INFO(String LC028_ERROR_CONTACT_INFO) {
        this.LC028_ERROR_CONTACT_INFO = LC028_ERROR_CONTACT_INFO;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    LC0028_ID = Utiles.getParameter(req,"LC0028_ID"+Utiles.esNulo(sufix));
				    LC0028_LC025_ID = Utiles.getParameter(req,"LC0028_LC025_ID"+Utiles.esNulo(sufix));
				    LC028_ERROR_INFO = Utiles.getParameter(req,"LC028_ERROR_INFO"+Utiles.esNulo(sufix));
				    LC028_ERROR_CONTACT_INFO = Utiles.getParameter(req,"LC028_ERROR_CONTACT_INFO"+Utiles.esNulo(sufix));
}
	
}


