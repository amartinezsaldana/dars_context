// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class SignaturesTypesBean  {


     private long SIGNATURES_TYPES_ID;
     private String SIGNATURES_TYPES_NAME;
     private String SIGNATURES_TYPES_EXTENSION;

    public SignaturesTypesBean() {
    }

    public SignaturesTypesBean(long SIGNATURES_TYPES_ID, String SIGNATURES_TYPES_NAME, String SIGNATURES_TYPES_EXTENSION) {
       this.SIGNATURES_TYPES_ID = SIGNATURES_TYPES_ID;
       this.SIGNATURES_TYPES_NAME = SIGNATURES_TYPES_NAME;
       this.SIGNATURES_TYPES_EXTENSION = SIGNATURES_TYPES_EXTENSION;
    }
   
    public long getSIGNATURES_TYPES_ID() {
			     return SIGNATURES_TYPES_ID;

    }
    
    public void setSIGNATURES_TYPES_ID(long SIGNATURES_TYPES_ID) {
        this.SIGNATURES_TYPES_ID = SIGNATURES_TYPES_ID;
    }
    public String getSIGNATURES_TYPES_NAME() {
			 	 return Utiles.esNulo(SIGNATURES_TYPES_NAME);

    }
    
    public void setSIGNATURES_TYPES_NAME(String SIGNATURES_TYPES_NAME) {
        this.SIGNATURES_TYPES_NAME = SIGNATURES_TYPES_NAME;
    }
    public String getSIGNATURES_TYPES_EXTENSION() {
			 	 return Utiles.esNulo(SIGNATURES_TYPES_EXTENSION);

    }
    
    public void setSIGNATURES_TYPES_EXTENSION(String SIGNATURES_TYPES_EXTENSION) {
        this.SIGNATURES_TYPES_EXTENSION = SIGNATURES_TYPES_EXTENSION;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    SIGNATURES_TYPES_ID = Utiles.getParameter(req,"SIGNATURES_TYPES_ID"+Utiles.esNulo(sufix));
				    SIGNATURES_TYPES_NAME = Utiles.getParameter(req,"SIGNATURES_TYPES_NAME"+Utiles.esNulo(sufix));
				    SIGNATURES_TYPES_EXTENSION = Utiles.getParameter(req,"SIGNATURES_TYPES_EXTENSION"+Utiles.esNulo(sufix));
}
	
}


