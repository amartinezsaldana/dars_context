package GAITA_managers;

import java.math.BigInteger;

import javax.servlet.http.HttpServletRequest;

import managers.ADDBMgr;
import managers.HistoricalFlowStateMgr;
import managers.hi1.Hi1CatalogueRequestsMgr;
import managers.hi1.Hi1DiligenciasPreviasMgr;
import managers.hi1.Hi1InputFieldTelephonyMgr;
import managers.hi1.Hi1InputFieldValuesMgr;
import managers.hi1.Hi1RequestsMgr;
import utilities.ADUtiles;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.manager.AbstractMgr;
import customDaos.CustomHi1InputFieldValuesDAO;
import customDaos.CustomHi1InputFields;
import customDaos.CustomHi1OriginalRequestDAO;
import customDaos.CustomHi1RequestRefusedDao;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomWarrantsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedHi1_GAITA_Classes.SpecificFields;
import generatedHi1_GAITA_Classes.TargetKey;
import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.Hi1InputFieldValuesBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.CountriesDAO;
import hibernateDaos.CourtTypesDAO;
import hibernateDaos.CourtsDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1InputFieldTelephonyDAO;
import hibernateDaos.Hi1InputFieldValuesDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.Hi1RequestsOriginalBckDAO;
import hibernateDaos.ProcedureTypesDAO;
import hibernateDaos.ProvincesDAO;
import hibernateDaos.TownsDAO;
import hibernateDaos.WarrantsDAO;
import hibernateDaos.WarrantsOriginalBckDAO;

public class Hi1GaitaMgr extends AbstractMgr {

	/**
	 * Método que genera un nuevo campo de SpecificField
	 * @param specificFieldName
	 * @return
	 * @throws RdhiManagerException
	 */
	public SpecificFields.SpecificField nuevoSpecificField(String specificFieldName) throws RdhiManagerException {

		SpecificFields.SpecificField specificField = new SpecificFields.SpecificField();
		specificField.setFieldName(specificFieldName);		
		specificField.setSendToCSP(1);
		return specificField;
	}

	/**
	 * Método que en el que se introducen datos dentro de un SpecificField
	 * @param warrantsDAO
	 * @param hi1RequestNumber
	 * @param hi1RequestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public SpecificFields mapSpecificFields(WarrantsDAO warrantsDAO, String hi1RequestNumber, String dsName) throws RdhiManagerException {

		SpecificFields specificFields = new SpecificFields();

		try{

			CourtsDAO courtsDAO = new CourtsDAO();
			courtsDAO.setCOURT_ID(warrantsDAO.getCOURT_ID());
			courtsDAO.select(null,0);

			ProvincesDAO provincesDAO = new ProvincesDAO();
			provincesDAO.setPROVINCE_ID(courtsDAO.getPROVINCE_ID());
			provincesDAO.select(null,0);

			TownsDAO townsDAO = new TownsDAO();
			townsDAO.setTOWN_ID(courtsDAO.getTOWN_ID());
			townsDAO.select(null,0);

			DiligenciasPreviasDAO diligenciasPreviasDAO = new DiligenciasPreviasDAO();
			diligenciasPreviasDAO.setDILIG_PREV_ID(warrantsDAO.getDILIG_PREV_ID());
			diligenciasPreviasDAO.select(null,0);
			String year = Integer.toString(diligenciasPreviasDAO.getYEAR());

			ProcedureTypesDAO procedureTypesDAO = new ProcedureTypesDAO();
			procedureTypesDAO.setPROCEDURE_TYPE_ID(warrantsDAO.getPROCEDURE_TYPE_ID());
			procedureTypesDAO.select(null,0);
//			0003122: [Gaita] Se deben cambiar los campos Type of Judiciary y Number of Judiciary
			CourtTypesDAO courtTypesDAO = new CourtTypesDAO();
			courtTypesDAO.setCOURT_TYPE_ID(courtsDAO.getCOURT_TYPE_ID());
			courtTypesDAO.select(null, 0);
			
			if(courtsDAO.getCOURT_NUMBER().isEmpty() || Integer.parseInt(courtsDAO.getCOURT_NUMBER())==0){
				courtsDAO.setCOURT_NUMBER(Constants.ZERO_STR);
			}else{
				courtsDAO.setCOURT_NUMBER(Integer.parseInt(courtsDAO.getCOURT_NUMBER())+"");
			}
			
			String  procedure = warrantsDAO.getPROCEDURE_NUMBER();
			String[] numberProcedure = procedure.split("/");


			String[] array = hi1RequestNumber.split("_");
			String idNum = array[2];
			String externalRequestId = idNum+"/"+year;

			//Vamos a crear varios SpecificFields estaticos que siempre iran en el XML

			specificFields.getSpecificField().add(nuevoSpecificField("Province"));			// Este sera el elemento 0 del arrau
			specificFields.getSpecificField().add(nuevoSpecificField("Court Town"));
			specificFields.getSpecificField().add(nuevoSpecificField("Type of Judiciary"));
			specificFields.getSpecificField().add(nuevoSpecificField("Number of Judiciary"));
			specificFields.getSpecificField().add(nuevoSpecificField("Type of Procedure"));
			specificFields.getSpecificField().add(nuevoSpecificField("Number of procedure"));
			specificFields.getSpecificField().add(nuevoSpecificField("External Request ID"));
			specificFields.getSpecificField().add(nuevoSpecificField("Procedure Year"));

			String especialidad = ADUtiles.getEspecialidad(dsName);
			String unidad = ADUtiles.getUnidad(dsName);
			//Unidad
			specificFields.getSpecificField().add(nuevoSpecificField("Location"));
			//Especialidad
			specificFields.getSpecificField().add(nuevoSpecificField("Department"));

			specificFields.getSpecificField().get(0).setFieldValue(provincesDAO.getPROVINCE_NAME());
			specificFields.getSpecificField().get(1).setFieldValue(townsDAO.getTOWN_NAME());
//			0003122: [Gaita] Se deben cambiar los campos Type of Judiciary y Number of Judiciary
			specificFields.getSpecificField().get(2).setFieldValue(courtTypesDAO.getCOURT_TYPE_NAME().toUpperCase());
//			specificFields.getSpecificField().get(2).setFieldValue(courtsDAO.getCOURT_DESC());
			specificFields.getSpecificField().get(3).setFieldValue(courtsDAO.getCOURT_NUMBER());
			
			specificFields.getSpecificField().get(4).setFieldValue(procedureTypesDAO.getPROCEDURE_TYPE_DESC());
			specificFields.getSpecificField().get(5).setFieldValue(numberProcedure[0]);
			specificFields.getSpecificField().get(6).setFieldValue(externalRequestId);
			//0003159: [GAITA] Modificar el valor de caso_nivel_2 y Procedure Year
			specificFields.getSpecificField().get(7).setFieldValue(numberProcedure[1]);
//			specificFields.getSpecificField().get(7).setFieldValue(year);
			specificFields.getSpecificField().get(8).setFieldValue(unidad);
			specificFields.getSpecificField().get(9).setFieldValue(especialidad);


		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return specificFields;

	}

	/**
	 * Metodo para setear en el objeto targetKey los datos necesarios para la generacion del XML de GAITA.
	 * @param inputFieldId
	 * @param networkId
	 * @param isStereo
	 * @param liid
	 * @return
	 * @throws RdhiManagerException
	 */
	public TargetKey mapTargetKey(int inputFieldId, int networkId, int isStereo, String liid) throws RdhiManagerException {

		TargetKey targetKey = new TargetKey();
		String inputFieldValue = null;
		int intCriteriaId = 0;

		try {

			infoLog("--- Se define la parte del dato aportado en el TARGET KEY para el XML de GAITA");

			CustomHi1InputFieldValuesDAO customHi1InFieldValDao = new CustomHi1InputFieldValuesDAO();
			String query = customHi1InFieldValDao.getInputFieldValue(inputFieldId);
			Hi1InputFieldValuesBean bean = (Hi1InputFieldValuesBean) customHi1InFieldValDao.getBeanObject(query, 0);

			inputFieldValue = bean.getINPUT_FIELD_VALUE();
			intCriteriaId = bean.getINTERCEPTION_CRITERIA_ID();	

			targetKey.setName(inputFieldValue);

			BigInteger bigNetId = BigInteger.valueOf(networkId);
			targetKey.setNetworkId(bigNetId);
			BigInteger newWorkNum = new BigInteger("1");
			targetKey.setNetworkNum(newWorkNum);

			BigInteger bigIntCritId = BigInteger.valueOf(intCriteriaId);
			targetKey.setInterceptionCriteria(bigIntCritId);

			targetKey.setInterceptionId(inputFieldValue);
			targetKey.setInterceptionNum("1");

			BigInteger bigIsStereo = BigInteger.valueOf(isStereo);
			targetKey.setIsStereo(bigIsStereo);

			targetKey.setCaseId(liid);

		}
		catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return targetKey;
	}

	/**
	 * Método para formar el req_number que se debe incluir en el XML de GAITA
	 * @param hi1LiId
	 * @param year
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getGaitaReqNumber(String hi1LiId, int year)throws RdhiManagerException{

		 String[] parts = hi1LiId.split("_");
		 String GAITA_REQUEST_NUMBER = parts[0] +"_"+parts[1]+"_"+parts[2]+"_"+year;
		 return GAITA_REQUEST_NUMBER;
	}
	
	
	/**
	 * Transformamos la cadena de la diligencia previa del DWMS -> PATRIMONIO_2017_CGPJ_00_28079_DP_procNumber_2017
	 * En la cadena de la diligencia previa necesaria para formar el XML de GAITA ->  PATRIMONIO_28079_CGPJ00_DP_procNumber_2017
	 * @param dwmsDiligenciaPrevia
	 * @return
	 * @throws RdhiManagerException
	 */
	public String generarDiligenciaPreviaXMLGaita(WarrantsDAO warrantsDAO, String codCase)throws RdhiManagerException{
		String hi1XmlDiligenciaPreviaStr = "";
		try{
			
			CourtsDAO courtsDAO = new CourtsDAO();
			courtsDAO.setCOURT_ID(warrantsDAO.getCOURT_ID());
			courtsDAO.select(null,0);

			CourtTypesDAO courtDaoType = new CourtTypesDAO();
			courtDaoType.setCOURT_TYPE_ID(courtsDAO.getCOURT_TYPE_ID());
			courtDaoType.select(null, 0);
			
			TownsDAO townsDAO = new TownsDAO();
			townsDAO.setTOWN_ID(courtsDAO.getTOWN_ID());
			townsDAO.select(null,0);
			
			ProcedureTypesDAO procedureTypesDAO = new ProcedureTypesDAO();
			procedureTypesDAO.setPROCEDURE_TYPE_ID(warrantsDAO.getPROCEDURE_TYPE_ID());
			procedureTypesDAO.select(null,0);
			
			String procNumber = warrantsDAO.getPROCEDURE_NUMBER();
			//Reemplazamos la '/' de la cadena del numero de procedimiento (proc/2017 -> proc_2017)
			procNumber = procNumber.replace("/", "_");
			
			hi1XmlDiligenciaPreviaStr = codCase+"_"+townsDAO.getTOWN_CODE_XML()+"_"+courtDaoType.getCOURT_INITIALS()+courtsDAO.getCOURT_NUMBER()+"_"+procedureTypesDAO.getPROCEDURE_TYPES_INITIALS()+"_"+procNumber;
			
			return hi1XmlDiligenciaPreviaStr;
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

	}
	
	/**
	 * Método para formar la cadena del XML de GAITA para el nodo caso3 de casoETI (TMT_98_MADRID_LEY DE JURADO_98_2017);
	 * @param warrantsDAO
	 * @param dwmsDiligenciaPrevia
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getCasoLvl3(WarrantsDAO warrantsDAO)throws RdhiManagerException{
		String casoLvl3Str = "";
		
		try{
			CourtsDAO courtsDAO = new CourtsDAO();
			courtsDAO.setCOURT_ID(warrantsDAO.getCOURT_ID());
			courtsDAO.select(null,0);
			
			CourtTypesDAO courtDaoType = new CourtTypesDAO();
			courtDaoType.setCOURT_TYPE_ID(courtsDAO.getCOURT_TYPE_ID());
			courtDaoType.select(null, 0);

			TownsDAO townsDAO = new TownsDAO();
			townsDAO.setTOWN_ID(courtsDAO.getTOWN_ID());
			townsDAO.select(null,0);
			
			ProcedureTypesDAO procedureTypesDAO = new ProcedureTypesDAO();
			procedureTypesDAO.setPROCEDURE_TYPE_ID(warrantsDAO.getPROCEDURE_TYPE_ID());
			procedureTypesDAO.select(null,0);
			
			String procNumber = warrantsDAO.getPROCEDURE_NUMBER();
			//Reemplazamos la '/' de la cadena del numero de procedimiento (proc/2017 -> proc_2017)
			procNumber = procNumber.replace("/", "_");
			
			casoLvl3Str = courtDaoType.getCOURT_INITIALS()+"_"+courtsDAO.getCOURT_NUMBER()+"_"+townsDAO.getTOWN_NAME()
					+"_"+procedureTypesDAO.getPROCEDURE_TYPE_DESC()+"_"+procNumber;
			
			return casoLvl3Str;
					
		}catch(RdhiDAOException daoE){
			errorLog("Excepcion "+daoE.getClass().getName()+" en clase "+getManagerName()+": "+daoE.getMessage(),daoE);
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Método para crear una copia de un registro de HI1_REQUESTS en HI1_REQUESTS_ORIGINAL_BCK
	 * @param hi1PkId
	 * @param hiStateId
	 * @throws RdhiManagerException
	 */
	public void copyBackupHi1RequestRefused(int hi1PkId) throws RdhiManagerException{
		
		try{
			
			CustomHi1OriginalRequestDAO customHi1OriginalDao = new CustomHi1OriginalRequestDAO();
			customHi1OriginalDao.executeProcedureInsertHi1OriginalRequests(0, hi1PkId);
			
		}catch(RdhiDAOException daoE){
			errorLog("Excepcion "+daoE.getClass().getName()+" en clase "+getManagerName()+": "+daoE.getMessage(),daoE);
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	/**
	 * Método para crear una copia de un registro de WARRANTS en WARRANTS_ORIGINAL_BCK
	 * @param warrantPkId
	 * @throws RdhiManagerException
	 */
	public boolean copyBackupWarrantRefused(int warrantPkId) throws RdhiManagerException{
		
		try{
			
			 CustomWarrantsDAO customWarrantsDao = new CustomWarrantsDAO();
		        String quer = customWarrantsDao.getWarrantOriginalTmpItem(warrantPkId);
		        WarrantsBean warrantB = new WarrantsBean();
		       
		        warrantB = (WarrantsBean) customWarrantsDao.getBeanObject(quer, 0);
		        //Comprobamos si ya existe el registro en la tabla de bck
		        if( warrantB==null){
		        	WarrantsDAO warrantDao = new WarrantsDAO();
					warrantDao.setWARRANT_PK_ID(warrantPkId);
					//Conseguimos los datos pertenecientes al mandamiento
					warrantDao.select(null, 0);
					
					WarrantsBean warrantBean = warrantDao.toBean();
					
					WarrantsOriginalBckDAO warrantOriDao = new WarrantsOriginalBckDAO();
					warrantOriDao.setWARRANT_PK_ID(warrantPkId);
					warrantOriDao.delete(null, 0);
					warrantOriDao.beanToODB(warrantBean);
					//Lo insertamos en la tabla de bck
					warrantOriDao.insert(null, 0);
					return true;
		        }else {
		        	return false;
		        }
		}catch(RdhiDAOException daoE){
			errorLog("Excepcion "+daoE.getClass().getName()+" en clase "+getManagerName()+": "+daoE.getMessage(),daoE);
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	/**
	 * Método para actualizar el warrant y la columna de la diligencia previa en las peticiones en las que sea necesario
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void updateWarrantColumsRefused(HttpServletRequest req) throws RdhiManagerException{
	
		try{
			
			int warrantPkId = Utiles.getParameterInt(req, "warrant_Pk_Id",0);
			int procedureTypeId = Utiles.getParameterInt(req, "PROCEDURE_TYPE_ID",0);
			String procedureNumber = Utiles.getParameter(req, "PROCEDURE_NUMBER");
			int courtId = Utiles.getParameterInt(req, "COURT_ID",0);
			int warrantAttatchmentId = Utiles.getParameterInt(req, "WARRANT_ATTACHMENT_ID",0);
			String warrantDocumentDate = Utiles.getParameter(req, "WARRANT_DOCUMENT_DATE");
			
			String dilPrevYear = null;
			if(warrantDocumentDate != null && !warrantDocumentDate.isEmpty()) {
				dilPrevYear = warrantDocumentDate.split("/")[2].substring(0, 4);
				
				warrantDocumentDate = Utiles.formatStringtoGeneralizedTimeRDHI(warrantDocumentDate);
	
			}
			//CodGrupo_AAAA_InicialesDeJuzgado_ NumJuzgado_CodCiudadJuzgado_ CodTipoProcedimiento_NumProcedimiento/AAAA
			String numRefInterna = Utiles.getParameter(req, "NUM_REF_INTERNA");
			String userGroup = Utiles.getParameter(req, "USER_COD_GRUPO");
			
			WarrantsDAO warrantDao = new WarrantsDAO();
			warrantDao.setWARRANT_PK_ID(warrantPkId);
			warrantDao.select(null, 0);
			
			//Recuperamos el id del nodo del AD en la BBDD
			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(userGroup);
			int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
			
			int diligPreviaId=warrantDao.getDILIG_PREV_ID();
			//se comprueba si hay que generar una diligencia previa
			if(warrantDao.getCOURT_ID()!=courtId ||
					warrantDao.getPROCEDURE_TYPE_ID()!= procedureTypeId || 
					!warrantDao.getPROCEDURE_NUMBER().equals(procedureNumber)){
				Hi1DiligenciasPreviasMgr diligPrevMgr = new Hi1DiligenciasPreviasMgr();
				diligPreviaId = diligPrevMgr.generarDiligenciaPrevia(userGroup, Integer.parseInt(dilPrevYear), procedureTypeId, procedureNumber, courtId, ADHNodeId);
				warrantDao.setDILIG_PREV_ID(diligPreviaId);
			}
			
			warrantDao.setPROCEDURE_TYPE_ID(procedureTypeId);
			warrantDao.setPROCEDURE_NUMBER(procedureNumber);
			warrantDao.setCOURT_ID(courtId);
			warrantDao.setWARRANT_ATTACHMENT_ID(warrantAttatchmentId);
			warrantDao.setWARRANT_DOCUMENT_DATE(warrantDocumentDate);
			warrantDao.setNUM_REF_INTERNA(numRefInterna);
			
			warrantDao.update(null, 0);
			
			CustomHi1RequestRefusedDao hi1Dao = new CustomHi1RequestRefusedDao(null);
			//se actualizan los id de las diligencias previas que pertenecen a ese mandamiento
			hi1Dao.setWarrantPkId(warrantPkId);
			hi1Dao.setDiligPreviaId(diligPreviaId);
			String query = hi1Dao.getUpdateWarrantDilig();
			hi1Dao.executeUpdateDDBB(query);

			infoLog("---- Datos actualizados del warrant "+ warrantPkId);
		}catch(RdhiDAOException daoE){
			errorLog("Excepcion "+daoE.getClass().getName()+" en clase "+getManagerName()+": "+daoE.getMessage(),daoE);
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
/**
 * Método para actualizar la peticion de hi1
 * @param req
 * @throws RdhiManagerException
 */
	public void updateHi1RequestRefused(HttpServletRequest req) throws RdhiManagerException{
		try{
			boolean changeObjetive = false;
			int hi1PkId = Utiles.getParameterInt(req, "hi1PkId",0);
			String isAPI = Utiles.readConfig(Constants.API_CONFIGURATION_HI1, "DWMSConfig");
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			hi1Dao.setHI1_REQUEST_PK_ID(hi1PkId);
			hi1Dao.select(null, 0);
			
			int inputFieldId = hi1Dao.getINPUT_FIELD_ID();
			String startHour = Utiles.getParameter(req, "START_HOUR");
			String endHour = Utiles.getParameter(req, "END_HOUR");
			String startDate = Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getParameter(req,"START_DATE"), startHour);
			String endDate = Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getParameter(req,"END_DATE"),endHour);
			
			String commentsToCsp = Utiles.getParameter(req, "COMMENTS_TO_CSP");
			String commentsToAdmin = Utiles.getParameter(req, "COMMENTS_TO_ADMIN");
			/*Eliminamos los espacios en blanco de los comentarios y dejamos solo 1 espacio de separación entre palabras.*/
			commentsToCsp = commentsToCsp.trim().replaceAll("\\s+", " ");
			commentsToAdmin = commentsToAdmin.trim().replaceAll("\\s+", " ");
			
			int hi1RequestTypeId = Utiles.getParameterInt(req, "HI1_REQUEST_TYPE_ID",0);
			int interceptionModeId = Utiles.getParameterInt(req, "INTERCEPTION_MODE_ID",0);
			int interceptionCriteriaId = Utiles.getParameterInt(req, "INTERCEPTION_CRITERIA_ID",0);
			int hi1DeliveryAudioTypeId = Utiles.getParameterInt(req, "HI1_DELIVERY_AUDIO_TYPE_ID",0);
			String inputFieldValue = Utiles.getParameter(req, "INPUT_FIELD_VALUE");
			String networkIdString = Utiles.getParameter(req, "NETWORK_ID");
			int networkId = Integer.parseInt(networkIdString);
			
			
			int hi1FileTypeId = Hi1Constants.HI1_FILE_TYPE_REQUEST_CODE;
			/*Obtenemos el CR_ID para insertarlo en la tabla HI1_REQUESTS*/
			Hi1CatalogueRequestsMgr hi1CatReqMgr = new Hi1CatalogueRequestsMgr();
			int crId = hi1CatReqMgr.getCrId(hi1FileTypeId, hi1RequestTypeId, interceptionCriteriaId);
			
			
			
			
			String inputFieldValueAux = "";
			int countryId = 0;
			CountriesDAO countriesDao = null;
			if(!Utiles.getParameter(req, "COUNTRY_ID").isEmpty()){
				countryId = Utiles.getParameterInt(req, "COUNTRY_ID");
				
				countriesDao = new CountriesDAO();
			countriesDao.setCOUNTRY_ID(countryId);
			countriesDao.select(null, 0);
			}
			
			CustomHi1InputFields hi1InputTelephony = new CustomHi1InputFields(null);
			hi1InputTelephony.setHi1TelephonyId(inputFieldId);
			//hacemos count sobre la tabla HI1_INPUT_FIELD_TELEPHONY para ver si el id pertenece a esta.
			String hi1InputTelQuery = hi1InputTelephony.getCountTelephonyByTelephonyId();
			int inputTelephonyNItems = hi1InputTelephony.executeSelectCount(hi1InputTelQuery);
			
			if (interceptionCriteriaId == Hi1Constants.INT_CRITERIA_FIJO || interceptionCriteriaId == Hi1Constants.INT_CRITERIA_MOVIL){
				if(countriesDao!=null)  {
					inputFieldValueAux = inputFieldValue.trim();
				}
			}
			//Comprobamos a que tabla pertenece el dato
			if(inputTelephonyNItems>0){
				Hi1InputFieldTelephonyDAO hi1InputFieldTelephony = new Hi1InputFieldTelephonyDAO();
				hi1InputFieldTelephony.setHI1_INPUT_FIELD_TELEPHONY_ID(inputFieldId);
				hi1InputFieldTelephony.select(null, 0);
				if(hi1InputFieldTelephony.getINTERCEPTION_CRITERIA_ID() != interceptionCriteriaId||
						!hi1InputFieldTelephony.getINPUT_FIELD_TELEPHONY_VALUE().equals(inputFieldValueAux)){
					changeObjetive = true;
				}
			}else{
				Hi1InputFieldValuesDAO hi1InputFieldValues = new Hi1InputFieldValuesDAO();
				hi1InputFieldValues.setINPUT_FIELD_ID(inputFieldId);
				hi1InputFieldValues.select(null, 0);
	
				if(hi1InputFieldValues.getINTERCEPTION_CRITERIA_ID() != interceptionCriteriaId||
						!hi1InputFieldValues.getINPUT_FIELD_VALUE().equals(inputFieldValue)){
					changeObjetive = true;
				}
			}
			//Comprobamos si tenemos que cambiar el objetivo
			if(changeObjetive){
				/*Primero, vamos a insertar los datos en HI1_INPUT_FIELD_VALUES o en HI1_INPUT_FIELD_TELEPHONY
				 * Dependiendo del tipo de Dato Aportado (INTERCEPTION_CRITERIA) que hayamos elegido*/
				if (interceptionCriteriaId == Hi1Constants.INT_CRITERIA_FIJO || interceptionCriteriaId == Hi1Constants.INT_CRITERIA_MOVIL){
					
					Hi1InputFieldTelephonyMgr hi1InpFieldTelephonyMgr = new Hi1InputFieldTelephonyMgr();
					inputFieldId = hi1InpFieldTelephonyMgr.insertInputFieldTelephony(countryId, inputFieldValueAux, interceptionCriteriaId);
					
				} else {
					Hi1InputFieldValuesMgr hi1InputFieldValuesMgr = new Hi1InputFieldValuesMgr();
					inputFieldId = hi1InputFieldValuesMgr.insertInputFieldValues(inputFieldValue, interceptionCriteriaId);
				}
			}
				
			hi1Dao.setSTART_DATE(startDate);
			hi1Dao.setEND_DATE(endDate);
			hi1Dao.setCOMMENTS_TO_ADMIN(commentsToAdmin);
			hi1Dao.setCSP_MESSAGE(commentsToCsp);
			hi1Dao.setINTERCEPTION_MODE_ID(interceptionModeId);
			hi1Dao.setNETWORK_ID(networkId);
			hi1Dao.setDELIVERY_AUDIO_TYPE_ID(hi1DeliveryAudioTypeId);
			hi1Dao.setCR_ID(crId);
			hi1Dao.setINPUT_FIELD_ID(inputFieldId);
			
			Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
			hi1ReqMgr.updateHi1Requests(hi1Dao);
			
			CustomHi1RequestRefusedDao hi1RefDao = new CustomHi1RequestRefusedDao(null);
					Hi1RequestsOriginalBckDAO hi1OriDao = new Hi1RequestsOriginalBckDAO();
					hi1OriDao.setHI1_REQUEST_PK_ID(hi1PkId);
			 
			 hi1OriDao.select(null, 0);
			 int warrantPkId = hi1OriDao.getWARRANT_ID();
			 CustomWarrantsDAO customWarrantsDao = new CustomWarrantsDAO();
		        String quer = customWarrantsDao.getWarrantOriginalTmpItem(warrantPkId);
		        WarrantsBean warrantB = new WarrantsBean();
		       
		        warrantB = (WarrantsBean) customWarrantsDao.getBeanObject(quer, 0);
		      //Comprobamos si existe la bck del mandamiento 
		        if( warrantB!=null){
		        	
					hi1RefDao.setWarrantPkId(warrantPkId);
					hi1RefDao.setHi1PkId(hi1PkId);
			        String hi1OriDiligQuery = hi1RefDao.getUpdateWarrantDiligTmpHi1Id();
			        hi1RefDao.executeUpdateDDBB(hi1OriDiligQuery);
		        }
		        //Actualizamos el estado a modificación enviada a admin
		        CustomHi1RequestsDAO customHi1Dao = new CustomHi1RequestsDAO();
				String query = customHi1Dao.updateHi1State(hi1PkId, Constants.MODIFY_SENT_TO_ADMIN);
//				0002922: Error en el control de errores al confirmar una peticion HIA
				try{
					HistoricalFlowStateMgr historicalFlowStateMgr = new HistoricalFlowStateMgr();
					historicalFlowStateMgr.updateHistoricalStatusForHi1ByUserAction(hi1PkId, ADConstants.ACC_ROL_ILC_MODIFICACION_RECHAZO, "", Utiles.getParameter(req, "connectedUserName"), AuditConstants.HI1_MODULE, hi1OriDao.getHI1_FILE_TYPE_ID());
				}catch (Exception e) {
					errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				}
				
				customHi1Dao.executeParamQuery(0, query);
			
		}catch(RdhiDAOException daoE){
			errorLog("Excepcion "+daoE.getClass().getName()+" en clase "+getManagerName()+": "+daoE.getMessage(),daoE);
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Método para confirmar la modificacion por rechazo
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void confirmModifyByRefused(HttpServletRequest req) throws RdhiManagerException{
		
		try{
			
			int hi1PkId = Utiles.getParameterInt(req, "hi1_Pk_Id",0);
			
			
	        
	        Hi1RequestsOriginalBckDAO hi1ReqOri = new Hi1RequestsOriginalBckDAO();
	        hi1ReqOri.setHI1_REQUEST_PK_ID(hi1PkId);
	        hi1ReqOri.select(null, 0);
	        int warrantId = hi1ReqOri.getWARRANT_ID();
	        
	        CustomWarrantsDAO customWarrantsDao = new CustomWarrantsDAO();
	        
	        String quer = customWarrantsDao.getWarrantOriginalTmpItem(warrantId);
	        WarrantsBean warrantB = new WarrantsBean();
	       
	        warrantB = (WarrantsBean) customWarrantsDao.getBeanObject(quer, 0);
	        //Comprobamos si existe bck del mandamiento
	        if( warrantB!=null){
	        	
	        	CustomHi1RequestRefusedDao hi1RefDao = new CustomHi1RequestRefusedDao(null);
		        hi1RefDao.setWarrantPkId(warrantId);
		        String hi1OriDiligQuery = hi1RefDao.getUpdateConfirmWarrantDiligTmp();
		        //Actualizamos las diligencias previas
		        hi1RefDao.executeUpdateDDBB(hi1OriDiligQuery);
		        
		        WarrantsOriginalBckDAO warrantDao = new WarrantsOriginalBckDAO();
		        warrantDao.setWARRANT_PK_ID(warrantId);
		        warrantDao.delete(null, 0);
	        }
	        
	        int hi1FileTypeId = hi1ReqOri.getHI1_FILE_TYPE_ID();
	        String fileNameHi1Ori = hi1ReqOri.getFILE_NAME();
	        hi1ReqOri.delete(null, 0);
	        
	       //Actualizamos el estado a modificación confirmada
	        CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
	        String query = customHi1ReqDao.updateHi1State(hi1PkId, Constants.MODIFY_CONFIRMED);
	        customHi1ReqDao.getBeanObject(query, 0);
	        
//			0002922: Error en el control de errores al confirmar una peticion HIA
			try{
				/*Actualizacion del HISTORICO*/
				HistoricalFlowStateMgr historicalFlowStateMgr = new HistoricalFlowStateMgr();
		        historicalFlowStateMgr.updateHistoricalStatusForHi1ByUserAction(hi1PkId, ADConstants.ACC_ROL_ILC_CONFIRMAR_MOD_RECHAZO, fileNameHi1Ori,"", AuditConstants.HI1_MODULE, hi1FileTypeId);
			}catch (Exception e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			}
			infoLog("---- Peticion confirmada correctamente "+ hi1PkId);
		}catch(RdhiDAOException daoE){
			errorLog("Excepcion "+daoE.getClass().getName()+" en clase "+getManagerName()+": "+daoE.getMessage(),daoE);
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Método para rechazar una modificación por rechazo
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void rejectModifyByRefused(HttpServletRequest req) throws RdhiManagerException{
		
		try{
			
			int hi1PkId = Utiles.getParameterInt(req, "hi1_Pk_Id",0);
			
			CustomHi1RequestRefusedDao hi1Dao = new CustomHi1RequestRefusedDao(null);
			Hi1RequestsOriginalBckDAO hi1OriDao = new Hi1RequestsOriginalBckDAO();
			hi1OriDao.setHI1_REQUEST_PK_ID(hi1PkId);
			hi1OriDao.select(null, 0);
	        
	        int warrantPkId = hi1OriDao.getWARRANT_ID();
	        
	        
	        CustomWarrantsDAO customWarrantsDao = new CustomWarrantsDAO();
	        String quer = customWarrantsDao.getWarrantOriginalTmpItem(warrantPkId);
	        WarrantsBean warrantBean = new WarrantsBean();
	       
	        warrantBean = (WarrantsBean) customWarrantsDao.getBeanObject(quer, 0);
	        //se comprueba si hay registro del mandamiento en la tabla temporal, de ser así también hacemos el rollback sobre él
	        if( warrantBean!=null){
	        	//restauramos las diligencias previas en todas las peticiones del mandamiento
	        	hi1Dao.setWarrantPkId(warrantPkId);
		        String hi1OriDiligQuery = hi1Dao.getUpdateRefWarrantDiligTmp();
		        hi1Dao.executeUpdateDDBB(hi1OriDiligQuery);
		        String hi1OriDiligQuery2 = hi1Dao.getUpdateRefWarrantDiligHi1();
		        hi1Dao.executeUpdateDDBB(hi1OriDiligQuery2);
		        
	        	customWarrantsDao.executeParamQuery(0, customWarrantsDao.getRollbackOriginalTmpItem(warrantPkId));
	        	
	        	WarrantsOriginalBckDAO wOriDao = new WarrantsOriginalBckDAO();
	        	wOriDao.setWARRANT_PK_ID(warrantPkId);
	        	wOriDao.delete(null, 0);
	        }
	       //ejecutamos el procedimiento para restaurar la peticion original
	        CustomHi1OriginalRequestDAO customHi1OriginalDao = new CustomHi1OriginalRequestDAO();
			customHi1OriginalDao.executeProcedureRejectHi1OriginalRequests(0, hi1PkId);
	        //cambiamos el estado a modificación rechazada
	        CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
	        String query = customHi1ReqDao.updateHi1State(hi1PkId, Constants.MODIFY_REJECTED);
	        customHi1ReqDao.getBeanObject(query, 0);
//			0002922: Error en el control de errores al confirmar una peticion HIA
			try{
	        HistoricalFlowStateMgr historicalFlowStateMgr = new HistoricalFlowStateMgr();
	        historicalFlowStateMgr.updateHistoricalStatusForHi1ByUserAction(hi1PkId, ADConstants.ACC_ROL_ILC_RECHAZAR_MOD_RECHAZO, "", Utiles.getParameter(req, "connectedUserName"), AuditConstants.HI1_MODULE, hi1OriDao.getHI1_FILE_TYPE_ID());
			}catch (Exception e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			}
			infoLog("---- Peticion rechazada correctamente "+ hi1PkId);
	        
	        
		}catch(RdhiDAOException daoE){
			errorLog("Excepcion "+daoE.getClass().getName()+" en clase "+getManagerName()+": "+daoE.getMessage(),daoE);
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Método para comprobar si un registro existe ya en WARRANTS_ORIGINAL_BCK
	 * @param warrantPkId
	 * @throws RdhiManagerException
	 */
	public boolean CheckIfWarrantExistInTmp(int warrantPkId) throws RdhiManagerException{
		
		try{
			
			 CustomWarrantsDAO customWarrantsDao = new CustomWarrantsDAO();
		        String quer = customWarrantsDao.getWarrantOriginalTmpItem(warrantPkId);
		        WarrantsBean warrantB = new WarrantsBean();
		       
		        warrantB = (WarrantsBean) customWarrantsDao.getBeanObject(quer, 0);
		        
		        if( warrantB!=null){
					return true;
		        }else {
		        	return false;
		        }
		}catch(RdhiDAOException daoE){
			errorLog("Excepcion "+daoE.getClass().getName()+" en clase "+getManagerName()+": "+daoE.getMessage(),daoE);
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
}
