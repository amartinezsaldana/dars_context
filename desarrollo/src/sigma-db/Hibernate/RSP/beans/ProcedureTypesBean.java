// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class ProcedureTypesBean  {


     private long PROCEDURE_TYPE_ID;
     private String PROCEDURE_TYPE_DESC;
     private String PROCEDURE_TYPE_SHOW;

    public ProcedureTypesBean() {
    }

	
    public ProcedureTypesBean(long PROCEDURE_TYPE_ID, String PROCEDURE_TYPE_DESC) {
        this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
        this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
    }
    public ProcedureTypesBean(long PROCEDURE_TYPE_ID, String PROCEDURE_TYPE_DESC, String PROCEDURE_TYPE_SHOW) {
       this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
       this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
       this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
    }
   
    public long getPROCEDURE_TYPE_ID() {
			     return PROCEDURE_TYPE_ID;

    }
    
    public void setPROCEDURE_TYPE_ID(long PROCEDURE_TYPE_ID) {
        this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
    }
    public String getPROCEDURE_TYPE_DESC() {
			 	 return Utiles.esNulo(PROCEDURE_TYPE_DESC);

    }
    
    public void setPROCEDURE_TYPE_DESC(String PROCEDURE_TYPE_DESC) {
        this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
    }
    public String getPROCEDURE_TYPE_SHOW() {
			 	 return Utiles.esNulo(PROCEDURE_TYPE_SHOW);

    }
    
    public void setPROCEDURE_TYPE_SHOW(String PROCEDURE_TYPE_SHOW) {
        this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    PROCEDURE_TYPE_ID = Utiles.getParameter(req,"PROCEDURE_TYPE_ID"+Utiles.esNulo(sufix));
				    PROCEDURE_TYPE_DESC = Utiles.getParameter(req,"PROCEDURE_TYPE_DESC"+Utiles.esNulo(sufix));
				    PROCEDURE_TYPE_SHOW = Utiles.getParameter(req,"PROCEDURE_TYPE_SHOW"+Utiles.esNulo(sufix));
}
	
}


