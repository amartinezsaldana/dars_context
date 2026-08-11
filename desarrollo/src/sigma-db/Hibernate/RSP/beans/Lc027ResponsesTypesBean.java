// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Lc027ResponsesTypesBean  {


     private long LC027_ID;
     private String LC027_DESC;
     private long LC027_MODULE_ID;
     private String LC027_SUFFIX_EXTENSION;

    public Lc027ResponsesTypesBean() {
    }

	
    public Lc027ResponsesTypesBean(long LC027_ID) {
        this.LC027_ID = LC027_ID;
    }
    public Lc027ResponsesTypesBean(long LC027_ID, String LC027_DESC, long LC027_MODULE_ID, String LC027_SUFFIX_EXTENSION) {
       this.LC027_ID = LC027_ID;
       this.LC027_DESC = LC027_DESC;
       this.LC027_MODULE_ID = LC027_MODULE_ID;
       this.LC027_SUFFIX_EXTENSION = LC027_SUFFIX_EXTENSION;
    }
   
    public long getLC027_ID() {
			     return LC027_ID;

    }
    
    public void setLC027_ID(long LC027_ID) {
        this.LC027_ID = LC027_ID;
    }
    public String getLC027_DESC() {
			 	 return Utiles.esNulo(LC027_DESC);

    }
    
    public void setLC027_DESC(String LC027_DESC) {
        this.LC027_DESC = LC027_DESC;
    }
    public long getLC027_MODULE_ID() {
			     return LC027_MODULE_ID;

    }
    
    public void setLC027_MODULE_ID(long LC027_MODULE_ID) {
        this.LC027_MODULE_ID = LC027_MODULE_ID;
    }
    public String getLC027_SUFFIX_EXTENSION() {
			 	 return Utiles.esNulo(LC027_SUFFIX_EXTENSION);

    }
    
    public void setLC027_SUFFIX_EXTENSION(String LC027_SUFFIX_EXTENSION) {
        this.LC027_SUFFIX_EXTENSION = LC027_SUFFIX_EXTENSION;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    LC027_ID = Utiles.getParameter(req,"LC027_ID"+Utiles.esNulo(sufix));
				    LC027_DESC = Utiles.getParameter(req,"LC027_DESC"+Utiles.esNulo(sufix));
				    LC027_MODULE_ID = Utiles.getParameter(req,"LC027_MODULE_ID"+Utiles.esNulo(sufix));
				    LC027_SUFFIX_EXTENSION = Utiles.getParameter(req,"LC027_SUFFIX_EXTENSION"+Utiles.esNulo(sufix));
}
	
}


