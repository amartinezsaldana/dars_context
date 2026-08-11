

import hibernateBeans.CourtsBean;
import hibernateDaos.CourtsDAO;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.WithControl.CustomCourtsDAO;

import utilities.manager.AbstractMgr;

public class ActualizarTablaJuzgadoMgr extends AbstractMgr {
	
	public String getdatosJuzgado(HttpServletRequest req){
		
		int numReg = 0;
		CourtsDAO courtDao = new CourtsDAO();
		CourtsDAO courtDaoForUpdate = new CourtsDAO();
		Vector beans = new Vector();
		File file = new File("c:/newfile.txt");
		FileOutputStream fop = null;
		String content = "This is the text content";
		
		try{
		
		//String query = "SELECT * FROM COURTS"	
		//Cargar los valores desde la base de datos
		beans = courtDao.getBeans(0, 0, -1, null ,"COURT_ID", "asc");				
		
		numReg = beans.size();
		
		List<Object> courtsList = Arrays.asList(beans.toArray());			
		Iterator<Object> courtListIterator = courtsList.iterator();
		

		//ArrayList<String> list = new ArrayList<String>();
		//Recorremos la lista y actualizamos el COURT_NUMBER de cada uno de los registros recuperados de la base de datos
		//en función de las 3 últimas cifras del COURT_CODE
		while(courtListIterator.hasNext()){
			CourtsBean courtB = (CourtsBean) courtListIterator.next();
			
			String courtId = courtB.getCOURT_CODE();
			
			//cogemos los 3 ultimos digitos del courtCode
			String subcourtId = courtId.substring(7);
//			if(!list.contains(subcourtId)){
//				list.add(subcourtId);
//				//list.size();
//			}
			//String query;
			String courtNumber;
			if (subcourtId.substring(0,1).equals("0")){
				//cogemos los códigos que solo tienen 2 cifras
				//query = "UPDATE COURTS set COURT_NUMBER= "+subcourtId.substring(1) + " WHERE COURT_ID = "+ courtId;
				courtNumber = subcourtId.substring(1);
			}
			else{
				//usamos los códigos de 3 cifras como COURT_NUMBER
				//query = "UPDATE COURTS set COURT_NUMBER= "+subcourtId + " WHERE COURT_ID = "+ courtId;
				courtNumber = subcourtId;
			}
			//actualizamos la fila correspondiente
			courtB.setCOURT_NUMBER(courtNumber);
			courtDaoForUpdate.beanToODB(courtB);
			//courtDaoForUpdate.setUpdate(query);
			courtDaoForUpdate.update(null, 0);
			content =content+ "\n"+ courtDaoForUpdate.getUpdate();
			
		}

			file = new File("c:/newfile.txt");
			fop = new FileOutputStream(file);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			// get the content in bytes
			byte[] contentInBytes = content.getBytes();

			fop.write(contentInBytes);
			fop.flush();
			fop.close();

		}catch (Exception e) {
			e.printStackTrace();
		}finally{
			if (fop != null) {
				try {
					fop.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
		return null;
	}
}
