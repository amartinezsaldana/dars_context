package managers;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Vector;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import tools.UtilesConfigAD;
import utilities.Utiles;
import customBeans.ADUsersBean;
import customBeans.ADUsersBeanGC;
import customBeans.ReadExcelResultBean;
import customBeans.ReadExcelResultBeanGC;

public class ExcelReaderMgr {
	public static ReadExcelResultBeanGC readExcelGC(String filePath, int numColConfigGroups) throws Exception {
		ReadExcelResultBeanGC readExcelResultBean = new ReadExcelResultBeanGC();
		try{
	        /**
	         *  String: clave del hashmap. Será la concatenación de las OU existentes. 
	         *  	Ej: DG|MADRID|PJ
	         *  NOTA: NO tiene que contenes los 4 niveles
	         *  
	         *  Vector<ADUsersBeanGC>> : Vector de beans de usuario, donde:
	         *  	private String USER_NAME => COLUMNA "USER" DEL EXCEL
					private String COD_GRUPO => concatenación de las 4 OUs. Clave + OUs DEFAULT hasta llegar al GRUPO
						Ej: "DG|MADRID|PJ|GRUPODEFAULT"
					private Vector<String> USER_ROLE_NAME => vector con el nombre de los roles del usuario
					private String DN => distinguised name del usuario
						Ej: "CN=nombreUsuario,OU=PJ,OU=MADRID,OU=DG,OU=RootGC,DC=dars,DC=es"
					private String PASS => password del usuario
	         */
			HashMap<String, Vector<ADUsersBeanGC>> hierarchyElements = new HashMap<String, Vector<ADUsersBeanGC>>();
	        
	        Utiles.log.infoLog("Abrimos el fichero: "+filePath);
			FileInputStream inputStream = new FileInputStream(new File(filePath));
			Workbook workbook = new HSSFWorkbook(inputStream);
	
			int sheet_index = new Integer(UtilesConfigAD.readConfig("sheet_index"));
			int data_row_index = new Integer(UtilesConfigAD.readConfig("data_row_index"));
			
			Utiles.log.infoLog("Obtenemos la pestaña "+sheet_index+" del Excel.");
			//cogemos la 2ª fila del excel, que es en la que tenemos la definición de niveles del arbol
		    Sheet sheet = workbook.getSheetAt(sheet_index);
		    HSSFRow hssfRow = (HSSFRow) sheet.getRow(1); 
		   
		    short minColIx = hssfRow.getFirstCellNum(); //get the first column index for a row
		    short maxColIx = hssfRow.getLastCellNum(); //get the last column index for a row
		    
		    Iterator<Row> iterator = sheet.iterator();
		    //Saltamos la fila 0: "INFORMACIÓN PARA EL ÁRBOL" | "INFORMACIÓN DEL USUARIO (ninguna de las columnas puede estar vacía)"
		    Row row = iterator.next();
		    for (int i=1; i<data_row_index; i++){
			    //Saltamos la fila n:
			    row = iterator.next();
		    }
		    
		    
		    Utiles.log.infoLog("Empezamos a leer la info de estrucutra del arbol");
	        	        
	        while (iterator.hasNext()) {
	            row = iterator.next();
	            Utiles.log.debugLog("Fila "+row.getRowNum());
	            
	            String organizacion = null;
	            String unidad = null;
	            String especialidad = null;
	            String grupo = null;
	            
	            String user = null;
	            String password = null;
	            String roles = null;
	            
	            String codGrupo = null;
	            
	            Cell cell = null;
	            for (int i = minColIx; i < maxColIx; ++i){
	            	cell = row.getCell(i,row.CREATE_NULL_AS_BLANK);
	            	cell.setCellType(Cell.CELL_TYPE_STRING);
	            	//System.out.println("Celda "+cell.getRowIndex()+","+cell.getColumnIndex());
	            	switch (i){
		            	case 0:
		            		//ORGANIZACIÓN
		            		//System.out.println("ORGANIZACION = "+cell.getStringCellValue());
		            		organizacion = cell.getStringCellValue().isEmpty()?UtilesConfigAD.readConfig("ou_level_"+i):cell.getStringCellValue();
		            		break;
		            	case 1:
		            		//UNIDAD
		            		//System.out.println("UNIDAD = "+cell.getStringCellValue());
		            		unidad = cell.getStringCellValue().isEmpty()?UtilesConfigAD.readConfig("ou_level_"+i):cell.getStringCellValue();
		            		break;
		            	case 2:
		            		//ESPECIALIDAD
		            		//System.out.println("ESPECIALIDAD = "+cell.getStringCellValue());
		            		especialidad = cell.getStringCellValue().isEmpty()?UtilesConfigAD.readConfig("ou_level_"+i):cell.getStringCellValue();
		            		break;
		            	case 3:
		            		//GRUPO
		            		//System.out.println("GRUPO = "+cell.getStringCellValue());
		            		grupo = cell.getStringCellValue().isEmpty()?UtilesConfigAD.readConfig("ou_level_"+i):cell.getStringCellValue();
		            		break;
		            	case 4:
		            		//USER
		            		//System.out.println("USER = "+cell.getStringCellValue());
		            		user = cell.getStringCellValue();
		            		break;
		            	case 5:
		            		//PASSWORD
		            		//System.out.println("PASSWORD = "+cell.getStringCellValue());
		            		password = cell.getStringCellValue();
		            		break;
		            	case 6:
		            		//ROLES
		            		//System.out.println("ROLES = "+cell.getStringCellValue());
		            		roles = cell.getStringCellValue();
		            		break;
	            	}

	            }
	            Utiles.log.infoLog("Fila "+cell.getRowIndex()+"\t--> "+organizacion+"\t|"+unidad+"\t|"+especialidad+"\t|"+grupo+"\t|"+user+"\t|"+password+"\t|"+roles);
	            ADUsersBeanGC userBeanGC = new ADUsersBeanGC();
	            userBeanGC.setUSER_NAME(user);
	            codGrupo = organizacion+"|"+unidad+"|"+especialidad+"|"+grupo;
	            userBeanGC.setCOD_GRUPO(codGrupo);
	            userBeanGC.setPASS(password);
	            userBeanGC.setDN(UtilesConfigAD.getUserDNfromOUs(user, grupo, especialidad, unidad, organizacion, UtilesConfigAD.readConfig("ou_root_name"), UtilesConfigAD.readConfig("ldap_search_base")));
	            userBeanGC.setUSER_ROLE_NAME(new Vector<String>(Arrays.asList(roles.split("-"))));
	            
	            Vector<ADUsersBeanGC> adUsersBeanGcVector = new Vector<ADUsersBeanGC>();
	            adUsersBeanGcVector.add(userBeanGC);
	            
	            String key = codGrupo;//UtilesConfigAD.getGCHashMapKey(user, grupo, especialidad, unidad, organizacion);
	            
	            if (hierarchyElements.containsKey(key)){
	            	Vector<ADUsersBeanGC> existingVector = hierarchyElements.get(key);
	            	existingVector.add(userBeanGC);
	            	
	            	hierarchyElements.put(key, existingVector);
        		}
        		else{
        			hierarchyElements.put(key, adUsersBeanGcVector);
        		}
	        }
	        
	        Utiles.log.infoLog("Cerramos el excel");
	        workbook.close();
	        inputStream.close();
	        
	        readExcelResultBean.setUsuarios(hierarchyElements);
	        
	        Utiles.log.infoLog("Devolvemos la información recuperada del excel");
		} catch (IOException e){
			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al leer el fichero excel. "+e.getMessage(), e);
			throw e;
		} catch (Exception e){
			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al leer el fichero excel. "+e.getMessage(), e);
			throw e;
		}
		
		return readExcelResultBean;
	}
	
	
	public static ReadExcelResultBean readExcelCNP(String filePath, int numColConfigGroups) throws Exception {
		ReadExcelResultBean readExcelResultBean = new ReadExcelResultBean();
		
		try{
	        Set<String> superGrupos = new HashSet<String>();
	        HashMap<String, Set<String>> hierarchyElements = new HashMap<String, Set<String>>();
	        Set<String> groupList = new HashSet<String>();
	        Set<String> uniqueUserList = new HashSet<String>();
	        String prevCellValue = "";
	        ADUsersBean user = new ADUsersBean();
	        HashMap<String, Vector<ADUsersBean>> userList = new HashMap<String, Vector<ADUsersBean>>();
	        Vector<ADUsersBean> userForGroup = new Vector<ADUsersBean>();
	        HashMap<String, String> groupLea = new HashMap<String, String>();
	        Utiles.log.infoLog("Abrimos el fichero "+filePath);
			FileInputStream inputStream = new FileInputStream(new File(filePath));
			Workbook workbook = new HSSFWorkbook(inputStream);
	
			Utiles.log.infoLog("Obtenemos la primera hoja");
		    Sheet sheet = workbook.getSheetAt(0);
		    HSSFRow row = (HSSFRow) sheet.getRow(0); //Get first row
		   
		    short minColIx = row.getFirstCellNum(); //get the first column index for a row
		    short maxColIx = row.getLastCellNum(); //get the last column index for a row
		    Iterator<Row> iterator = sheet.iterator();
		    Row nextRow = iterator.next();
		    boolean addUser = false;
		    
		    Utiles.log.infoLog("Leemos el fichero excel");
	        while (iterator.hasNext()) {
	            nextRow = iterator.next();
	            Utiles.log.debugLog("Fila "+nextRow.getRowNum());
	            //Utiles.log.infoLog("Fila: "+nextRow.getRowNum());
	            Cell cell = null;
	            for (int i = minColIx; i < maxColIx; ++i){
	            	cell = nextRow.getCell(i);
	            	 Utiles.log.infoLog("Celda: "+cell);
	            	cell.setCellType(Cell.CELL_TYPE_STRING);
	            	if (i == 0){
	            		Utiles.log.infoLog("valor de la celda en la pos 0 "+ cell.getStringCellValue());
	            		superGrupos.add(cell.getStringCellValue());
	            		prevCellValue = cell.getStringCellValue();
	            	} else if(i < numColConfigGroups){
	            		if (hierarchyElements.containsKey(prevCellValue)){
	            			groupList = hierarchyElements.get(prevCellValue);
	            		}
	            		else{
	            			groupList = new HashSet<String>();
	            		}
	            		groupList.add(cell.getStringCellValue());
	            		hierarchyElements.put(prevCellValue, groupList);
	            		prevCellValue = cell.getStringCellValue();
	            	} else if (i == numColConfigGroups){
	            		//lea - grupos
	            		groupLea.put(prevCellValue, cell.getStringCellValue());
	            	} else if (i == numColConfigGroups+1){
	            		user = new ADUsersBean();
	            		addUser = false;
	            		if (!uniqueUserList.contains(cell.getStringCellValue())){
	            			uniqueUserList.add(cell.getStringCellValue());
	            			user.setUSER_NAME(cell.getStringCellValue());
	            			user.setCOD_GRUPO(prevCellValue);
	            			addUser = true;
	            		}
	            	} else if (i == numColConfigGroups+2){
	            		if (addUser){
	            			user.setPASS(cell.getStringCellValue());
	            		}
	            	} else if (i == numColConfigGroups+3){
	            		if (addUser){
		            		user.setUSER_ROLE_NAME(cell.getStringCellValue());
		            		if (userList.containsKey(user.getCOD_GRUPO())){
		            			userForGroup = userList.get(user.getCOD_GRUPO());
		            		}
		            		else{
		            			userForGroup = new Vector<ADUsersBean>();
		            		}
		            		userForGroup.add(user);
		            		userList.put(user.getCOD_GRUPO(), userForGroup);
	            		}
	            	}
	            }
	        }
	        
	        Utiles.log.infoLog("Cerramos el excel");
	        workbook.close();
	        inputStream.close();
	        
	        readExcelResultBean.setSuperGrupos(superGrupos);
	        readExcelResultBean.setGrupos(hierarchyElements);
	        readExcelResultBean.setListaUsuarios(userList);
	        readExcelResultBean.setGrupoLea(groupLea);
	        
//	        Iterator<String> itr = superGrupos.iterator();
//	        while (itr.hasNext()){
//	        	System.out.println(itr.next().toString());
//	        }
//	        
//	        for (String key : hierarchyElements.keySet()) {
//	            System.out.println(key);
//	            Set<String> aux = hierarchyElements.get(key);
//	            itr = aux.iterator();
//	            while (itr.hasNext()){
//	            	System.out.println("\t"+itr.next().toString());
//	            }
//	        }
	        
	        Utiles.log.infoLog("Devolvemos la información recuperada del excel");
		} catch (IOException e){
			Utiles.log.infoLog(e.toString());
			Utiles.log.infoLog(e.getCause().toString());
			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al leer el fichero excel. "+e.getMessage(), e);
			throw e;
		} catch (Exception e){
			Utiles.log.infoLog(e.toString());
			Utiles.log.infoLog(e.getCause().toString());
			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al leer el fichero excel. "+e.getMessage(), e);
			throw e;
		}
		
		return readExcelResultBean;
	}
}

