package managers.hi1;

import hibernateBeans.DiligenciasPreviasBean;
import hibernateDaos.CourtTypesDAO;
import hibernateDaos.CourtsDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.ProcedureTypesDAO;
import hibernateDaos.TownsDAO;

import java.util.Vector;

import customDaos.CustomDiligenciasPreviasDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.ADUtiles;
import utilities.manager.AbstractMgr;

public class Hi1DiligenciasPreviasMgr extends AbstractMgr {
	

	/**
	 * Metodo que se encarga de insertar un nuevo registro en la tabla de DILIGENCIAS_PREVIAS
	 */
	//public int insertDiligPrevia(String diligenciaPrevName, String userGroup, int year) throws RdhiManagerException, RdhiDAOException {
	public int insertDiligPrevia(String diligenciaPrevName, String userGroup, int year, int ADHNodeId) throws RdhiManagerException, RdhiDAOException {
		
		int diligenciaPreviaId = 0;
		
		try 
		{  	
			DiligenciasPreviasDAO diligPrevDao = new DiligenciasPreviasDAO();
			diligPrevDao.setDILIG_PREV_NAME(diligenciaPrevName);
			diligPrevDao.setCOD_GRUPO(userGroup);
			diligPrevDao.setYEAR(year);
			diligPrevDao.setAD_H_NODE_ID(ADHNodeId);
			
			diligenciaPreviaId = diligPrevDao.insert(null, 0);
			
		}
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiDAOException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return diligenciaPreviaId;
	}

	/**
	 * Método que utilizaremos para usar una diligencia nueva o alguna existente en función de condiciones.
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiDAOException
	 */
	//public int generarDiligenciaPrevia(String userGroupDN, int year, int procedureTypeId, String procedureNumber,int courtId) throws RdhiManagerException, RdhiDAOException {
	public int generarDiligenciaPrevia(String userGroupDN, int year, int procedureTypeId, String procedureNumber,int courtId, int ADHNodeId) throws RdhiManagerException, RdhiDAOException {
		
		int diligenciaPreviaId = 0;
		DiligenciasPreviasDAO diligPrevDao = new DiligenciasPreviasDAO();
		CustomDiligenciasPreviasDAO customDiligPrevDao = new CustomDiligenciasPreviasDAO();
		CourtsDAO courtDao = new CourtsDAO();
		CourtTypesDAO courtDaoType = new CourtTypesDAO();
		TownsDAO townDao = new TownsDAO();
		ProcedureTypesDAO procTypesDao = new ProcedureTypesDAO();
		Vector<DiligenciasPreviasBean> beans = new Vector<DiligenciasPreviasBean>();
		
		String diligenciaPrevName;
		String query = "";
		/*Obtenemos el CODIGODEGRUPO de la cadena OU=......*/
		String userGroup = ADUtiles.getCodGrupo(userGroupDN);
		
		try 
		{  	
			courtDao.setCOURT_ID(courtId);
			courtDao.select(null, 0);
			
			courtDaoType.setCOURT_TYPE_ID(courtDao.getCOURT_TYPE_ID());
			courtDaoType.select(null, 0);
			
			townDao.setTOWN_ID(courtDao.getTOWN_ID());
			townDao.select(null,0);
			
			procTypesDao.setPROCEDURE_TYPE_ID(procedureTypeId);
			procTypesDao.select(null,0);
			
			//Entorno DGP
//			if(Utiles.readConfig("organization", "DwmsConfig").equals(Constants.ORG_DGP) || Utiles.readConfig("organization", "DwmsConfig").equals(Constants.ORG_PFN)){
				//comprobamos si existe alguna diligencia previa con el mismo nombre en cualquier año.
				query = customDiligPrevDao.getSelectByNameNoYear(userGroup,  procTypesDao.getPROCEDURE_TYPES_INITIALS(), procedureNumber,townDao.getTOWN_CODE_XML() , courtDao.getCOURT_NUMBER() , courtDaoType.getCOURT_INITIALS());
//			}
			//Entorno GC
//			else if(Utiles.readConfig("organization", "DwmsConfig").equals(Constants.ORG_GC)){
//				//Comprobamos si para el año que pasamos como parámetro ya existe una diligencia previa con el mismo nombre
//				query = customDiligPrevDao.getSelectByNameWithYear(userGroup, year, procTypesDao.getPROCEDURE_TYPES_INITIALS(), procedureNumber,townDao.getTOWN_CODE_XML() , courtDao.getCOURT_NUMBER() , courtDaoType.getCOURT_INITIALS());
//			}
			
			//Comprobamos si existe una diligencia previa igual en BBDD
			beans = diligPrevDao.getVectorBeans(query, 0);
			if(beans!=null && !beans.isEmpty()){
				diligenciaPreviaId = beans.get(0).getDILIG_PREV_ID();
			}
			//Si no hemos encontrado ningun registro, creamos una diligencia nueva.
			else{
				diligenciaPrevName = generarNombreDiligenciaPrevia(userGroup, year, procTypesDao.getPROCEDURE_TYPES_INITIALS(), procedureNumber,townDao.getTOWN_CODE_XML() , courtDao.getCOURT_NUMBER() , courtDaoType.getCOURT_INITIALS());
				//diligenciaPreviaId = insertDiligPrevia(diligenciaPrevName, userGroupDN, year);
				diligenciaPreviaId = insertDiligPrevia(diligenciaPrevName, userGroupDN, year, ADHNodeId);
			}
			
		

		}
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiDAOException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return diligenciaPreviaId;
		
	}
	
	/**
	 * Método que usaremos para la cadena que corresponde a la hora de crear una diligencia previa nueva.
	 * @return
	 */
	public String generarNombreDiligenciaPrevia(String userGroup, int year, String procedureTypeInitials, String procedureNumber,String  townCodeXml, String courtNumber , String courtInitials){
		
		String nombreDiligenciaPrevia = userGroup+"_"+year+"_"+courtInitials+"_"+courtNumber+"_"+townCodeXml+"_"+procedureTypeInitials+"_"+procedureNumber;
		return nombreDiligenciaPrevia;
		
	}
	

	/**
	 * Método para recuperar el código de grupo de una diligencia pasada como parámetro.
	 * @param diligPreviaId
	 * @return
	 */
	public String getDiligenciaCodGrupo(int diligPreviaId) throws RdhiManagerException, RdhiDAOException{
		
		String codGrupo ="";
		try{
			DiligenciasPreviasDAO diligPreviaDao = new DiligenciasPreviasDAO();
			diligPreviaDao.setDILIG_PREV_ID(diligPreviaId);
			diligPreviaDao.select(null, 0);
			
			codGrupo = diligPreviaDao.getCOD_GRUPO();
			
			
		}catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiDAOException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return codGrupo;
	}

}
