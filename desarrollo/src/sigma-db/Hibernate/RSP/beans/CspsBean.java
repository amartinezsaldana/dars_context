// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class CspsBean  {


     private long CSP_ID;
     private String CSP_DESC;
     private String CSP_SHOW;
     private String CSP_ALIAS;
     private String CSP_HOST_ALIAS;
     private long CSP_HIDDEN;

    public CspsBean() {
    }

	
    public CspsBean(long CSP_ID, String CSP_DESC, long CSP_HIDDEN) {
        this.CSP_ID = CSP_ID;
        this.CSP_DESC = CSP_DESC;
        this.CSP_HIDDEN = CSP_HIDDEN;
    }
    public CspsBean(long CSP_ID, String CSP_DESC, String CSP_SHOW, String CSP_ALIAS, String CSP_HOST_ALIAS, long CSP_HIDDEN) {
       this.CSP_ID = CSP_ID;
       this.CSP_DESC = CSP_DESC;
       this.CSP_SHOW = CSP_SHOW;
       this.CSP_ALIAS = CSP_ALIAS;
       this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
       this.CSP_HIDDEN = CSP_HIDDEN;
    }
   
    public long getCSP_ID() {
			     return CSP_ID;

    }
    
    public void setCSP_ID(long CSP_ID) {
        this.CSP_ID = CSP_ID;
    }
    public String getCSP_DESC() {
			 	 return Utiles.esNulo(CSP_DESC);

    }
    
    public void setCSP_DESC(String CSP_DESC) {
        this.CSP_DESC = CSP_DESC;
    }
    public String getCSP_SHOW() {
			 	 return Utiles.esNulo(CSP_SHOW);

    }
    
    public void setCSP_SHOW(String CSP_SHOW) {
        this.CSP_SHOW = CSP_SHOW;
    }
    public String getCSP_ALIAS() {
			 	 return Utiles.esNulo(CSP_ALIAS);

    }
    
    public void setCSP_ALIAS(String CSP_ALIAS) {
        this.CSP_ALIAS = CSP_ALIAS;
    }
    public String getCSP_HOST_ALIAS() {
			 	 return Utiles.esNulo(CSP_HOST_ALIAS);

    }
    
    public void setCSP_HOST_ALIAS(String CSP_HOST_ALIAS) {
        this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
    }
    public long getCSP_HIDDEN() {
			     return CSP_HIDDEN;

    }
    
    public void setCSP_HIDDEN(long CSP_HIDDEN) {
        this.CSP_HIDDEN = CSP_HIDDEN;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    CSP_ID = Utiles.getParameter(req,"CSP_ID"+Utiles.esNulo(sufix));
				    CSP_DESC = Utiles.getParameter(req,"CSP_DESC"+Utiles.esNulo(sufix));
				    CSP_SHOW = Utiles.getParameter(req,"CSP_SHOW"+Utiles.esNulo(sufix));
				    CSP_ALIAS = Utiles.getParameter(req,"CSP_ALIAS"+Utiles.esNulo(sufix));
				    CSP_HOST_ALIAS = Utiles.getParameter(req,"CSP_HOST_ALIAS"+Utiles.esNulo(sufix));
				    CSP_HIDDEN = Utiles.getParameter(req,"CSP_HIDDEN"+Utiles.esNulo(sufix));
}
	
}


