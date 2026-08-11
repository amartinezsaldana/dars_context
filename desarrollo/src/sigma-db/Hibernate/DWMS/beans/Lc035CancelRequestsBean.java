// Generated 17-ene-2020 11:05:40 by Hibernate Tools 3.5.0.Final
package hibernateBeans;


import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Lc035CancelRequestsBean  {


     private long LC035_ID;
     private Date LC035_CREATION_DATE;
     private long LC035_CREATE_USER;
     private long LC035_LC003_ID;

    public Lc035CancelRequestsBean() {
    }

	
    public Lc035CancelRequestsBean(long LC035_ID) {
        this.LC035_ID = LC035_ID;
    }
    public Lc035CancelRequestsBean(long LC035_ID, Date LC035_CREATION_DATE, long LC035_CREATE_USER, long LC035_LC003_ID) {
       this.LC035_ID = LC035_ID;
       this.LC035_CREATION_DATE = LC035_CREATION_DATE;
       this.LC035_CREATE_USER = LC035_CREATE_USER;
       this.LC035_LC003_ID = LC035_LC003_ID;
    }
   
    public long getLC035_ID() {
			     return LC035_ID;

    }
    
    public void setLC035_ID(long LC035_ID) {
        this.LC035_ID = LC035_ID;
    }
    public Date getLC035_CREATION_DATE() {
			     return LC035_CREATION_DATE;

    }
    
    public void setLC035_CREATION_DATE(Date LC035_CREATION_DATE) {
        this.LC035_CREATION_DATE = LC035_CREATION_DATE;
    }
    public long getLC035_CREATE_USER() {
			     return LC035_CREATE_USER;

    }
    
    public void setLC035_CREATE_USER(long LC035_CREATE_USER) {
        this.LC035_CREATE_USER = LC035_CREATE_USER;
    }
    public long getLC035_LC003_ID() {
			     return LC035_LC003_ID;

    }
    
    public void setLC035_LC003_ID(long LC035_LC003_ID) {
        this.LC035_LC003_ID = LC035_LC003_ID;
    }


public boolean compare( Lc035CancelRequestsBean Object) throws Exception {
        return true;       
    }

public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{
	try
	{
						    LC035_ID = Utiles.getParameter(req,"LC035_ID"+Utiles.esNulo(sufix));
				  	LC035_CREATION_DATE = Utiles.getParameterDate(req,"LC035_CREATION_DATE"+Utiles.esNulo(sufix));
				    LC035_CREATE_USER = Utiles.getParameter(req,"LC035_CREATE_USER"+Utiles.esNulo(sufix));
				    LC035_LC003_ID = Utiles.getParameter(req,"LC035_LC003_ID"+Utiles.esNulo(sufix));
	}
	catch(ParamRequestException e)
	{
		throw new RdhiBeanException(e.getMessage());
	}
}
	
}


