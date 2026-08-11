// Generated 17-ene-2020 11:05:40 by Hibernate Tools 3.5.0.Final
package hibernateBeans;


import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Lc036GetStatusRequestsBean  {


     private long LC036_ID;
     private Date LC036_CREATION_DATE;
     private long LC036_CREATE_USER;
     private long LC036_LC003_ID;

    public Lc036GetStatusRequestsBean() {
    }

	
    public Lc036GetStatusRequestsBean(long LC036_ID) {
        this.LC036_ID = LC036_ID;
    }
    public Lc036GetStatusRequestsBean(long LC036_ID, Date LC036_CREATION_DATE, long LC036_CREATE_USER, long LC036_LC003_ID) {
       this.LC036_ID = LC036_ID;
       this.LC036_CREATION_DATE = LC036_CREATION_DATE;
       this.LC036_CREATE_USER = LC036_CREATE_USER;
       this.LC036_LC003_ID = LC036_LC003_ID;
    }
   
    public long getLC036_ID() {
			     return LC036_ID;

    }
    
    public void setLC036_ID(long LC036_ID) {
        this.LC036_ID = LC036_ID;
    }
    public Date getLC036_CREATION_DATE() {
			     return LC036_CREATION_DATE;

    }
    
    public void setLC036_CREATION_DATE(Date LC036_CREATION_DATE) {
        this.LC036_CREATION_DATE = LC036_CREATION_DATE;
    }
    public long getLC036_CREATE_USER() {
			     return LC036_CREATE_USER;

    }
    
    public void setLC036_CREATE_USER(long LC036_CREATE_USER) {
        this.LC036_CREATE_USER = LC036_CREATE_USER;
    }
    public long getLC036_LC003_ID() {
			     return LC036_LC003_ID;

    }
    
    public void setLC036_LC003_ID(long LC036_LC003_ID) {
        this.LC036_LC003_ID = LC036_LC003_ID;
    }


public boolean compare( Lc036GetStatusRequestsBean Object) throws Exception {
        return true;       
    }

public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{
	try
	{
						    LC036_ID = Utiles.getParameter(req,"LC036_ID"+Utiles.esNulo(sufix));
				  	LC036_CREATION_DATE = Utiles.getParameterDate(req,"LC036_CREATION_DATE"+Utiles.esNulo(sufix));
				    LC036_CREATE_USER = Utiles.getParameter(req,"LC036_CREATE_USER"+Utiles.esNulo(sufix));
				    LC036_LC003_ID = Utiles.getParameter(req,"LC036_LC003_ID"+Utiles.esNulo(sufix));
	}
	catch(ParamRequestException e)
	{
		throw new RdhiBeanException(e.getMessage());
	}
}
	
}


