// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;


import java.sql.Blob;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class WarrantAttachmentsBean  {


     private long WARRANT_ATTACHMENT_ID;
     private Blob WARRANT_ATTACHMENT_CONTENT;
     private String WARRANT_FILENAME;

    public WarrantAttachmentsBean() {
    }

    public WarrantAttachmentsBean(long WARRANT_ATTACHMENT_ID, Blob WARRANT_ATTACHMENT_CONTENT, String WARRANT_FILENAME) {
       this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
       this.WARRANT_ATTACHMENT_CONTENT = WARRANT_ATTACHMENT_CONTENT;
       this.WARRANT_FILENAME = WARRANT_FILENAME;
    }
   
    public long getWARRANT_ATTACHMENT_ID() {
			     return WARRANT_ATTACHMENT_ID;

    }
    
    public void setWARRANT_ATTACHMENT_ID(long WARRANT_ATTACHMENT_ID) {
        this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
    }
    public Blob getWARRANT_ATTACHMENT_CONTENT() {
			     return WARRANT_ATTACHMENT_CONTENT;

    }
    
    public void setWARRANT_ATTACHMENT_CONTENT(Blob WARRANT_ATTACHMENT_CONTENT) {
        this.WARRANT_ATTACHMENT_CONTENT = WARRANT_ATTACHMENT_CONTENT;
    }
    public String getWARRANT_FILENAME() {
			 	 return Utiles.esNulo(WARRANT_FILENAME);

    }
    
    public void setWARRANT_FILENAME(String WARRANT_FILENAME) {
        this.WARRANT_FILENAME = WARRANT_FILENAME;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    WARRANT_ATTACHMENT_ID = Utiles.getParameter(req,"WARRANT_ATTACHMENT_ID"+Utiles.esNulo(sufix));
				   try
					{
				  		WARRANT_ATTACHMENT_CONTENT = Utiles.getParameterBlob(req,"WARRANT_ATTACHMENT_CONTENT"+Utiles.esNulo(sufix));
				  	}catch(ParamRequestException e)	{
						throw new RdhiBeanException(e.getMessage());
					}
				    WARRANT_FILENAME = Utiles.getParameter(req,"WARRANT_FILENAME"+Utiles.esNulo(sufix));
}
	
}


