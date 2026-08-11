// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class ErrorTypesBean  {


     private long ERROR_TYPE_ID;
     private String ERROR_CODE;
     private String ERROR_DESC;

    public ErrorTypesBean() {
    }

    public ErrorTypesBean(long ERROR_TYPE_ID, String ERROR_CODE, String ERROR_DESC) {
       this.ERROR_TYPE_ID = ERROR_TYPE_ID;
       this.ERROR_CODE = ERROR_CODE;
       this.ERROR_DESC = ERROR_DESC;
    }
   
    public long getERROR_TYPE_ID() {
			     return ERROR_TYPE_ID;

    }
    
    public void setERROR_TYPE_ID(long ERROR_TYPE_ID) {
        this.ERROR_TYPE_ID = ERROR_TYPE_ID;
    }
    public String getERROR_CODE() {
			 	 return Utiles.esNulo(ERROR_CODE);

    }
    
    public void setERROR_CODE(String ERROR_CODE) {
        this.ERROR_CODE = ERROR_CODE;
    }
    public String getERROR_DESC() {
			 	 return Utiles.esNulo(ERROR_DESC);

    }
    
    public void setERROR_DESC(String ERROR_DESC) {
        this.ERROR_DESC = ERROR_DESC;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    ERROR_TYPE_ID = Utiles.getParameter(req,"ERROR_TYPE_ID"+Utiles.esNulo(sufix));
				    ERROR_CODE = Utiles.getParameter(req,"ERROR_CODE"+Utiles.esNulo(sufix));
				    ERROR_DESC = Utiles.getParameter(req,"ERROR_DESC"+Utiles.esNulo(sufix));
}
	
}


