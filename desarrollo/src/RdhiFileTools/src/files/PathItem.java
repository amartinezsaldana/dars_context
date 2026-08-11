package files;

import hibernateBeans.Hi1RequestsBean;
import hibernateBeans.LeasBean;
import hibernateDaos.CspsDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.IntDestSystemsDAO;
import hibernateDaos.IntegrationSourceSystemDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;
import hibernateLecBeans.Lc002OficiosBean;
import hibernateLecBeans.Lc003RequestsBean;
import hibernateLecDaos.Lc002OficiosDAO;
import hibernateLecDaos.custom.CustomLc003RequestsDAO;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import utilities.Utiles;
import utilities.constants.Hi1Constants;
import customDaos.CustomDataHeadersDAO;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomLeasDAO;
import customDaos.CustomSentRequestsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiSQLConnectionException;

public class PathItem {

	private String year = null;
	private String csp = null;
	private String id_warrant = null;
	private String requestNumber = null;
	private String date = null;
	private String month = null;
	private String day = null;
	private String id = null;
	private String leaRoot = null;
	private String timeStamp = null;
	private String organization = null;

	//Atributos para LE.
	private String cod_grupo = null;
	private String le = null;
	private String dvdId = null;
	private String diligenciaPrevia = null;
	private String mandamiento = null;
	private String solicitud = null;
	private String respuesta = null;
	//Atributos para API
	private String mc = null;
	
	//Atributos sistema incidencias
	private String refNumber = null;
	private String attachType = null;
	
	//Atributos para el modulo de LECRIM
	private String lecNumber = null;
	private String idOficio = null;
	
	/*Constructors*/
	public PathItem(){
		
	}
	
	/*Get/Set methods*/
	public String getYear(){
		return year;
	}
	public void setYear(String year){
		this.year = year;
	}
	
	
	public String getCsp(){
		return csp;
	}
	public void setCsp(String csp){
		this.csp = csp;
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getIdWarrant(){
		return id_warrant;
	}
	public void setIdWarrant(String id_warrant){
		this.id_warrant = id_warrant;
	}
	
	
	public String getReqNum(){
		return requestNumber;
	}
	public void setReqNum(String requestNumber){
		this.requestNumber = requestNumber;
	}
	
	public String getDate(){
		return date;
	}
	public void setDate(String date){
		this.date = date;
	}
	
	public String getMonth(){
		return month;
	}
	public void setMonth(String month){
		this.month = month;
	}
	
	public String getCodGrupo() {
		return cod_grupo;
	}
	public void setCodGrupo(String cod_grupo) {
		this.cod_grupo = cod_grupo;
	}
	
	public String getLe() {
		return le;
	}
	public void setLe(String le) {
		this.le = le;
	}
	
	public String getDvdId() {
		return dvdId;
	}

	public void setDvd(String dvd) {
		this.dvdId = dvd;
	}

	public String getDiligenciaPrevia() {
		return diligenciaPrevia;
	}
	
	public void setDiligenciaPrevia(String diligenciaPrevia) {
		this.diligenciaPrevia = diligenciaPrevia;
	}

	public String getMandamiento() {
		return mandamiento;
	}
	
	public void setMandamiento(String mandamiento) {
		this.mandamiento = mandamiento;
	}

	public String getSolicitud() {
		return solicitud;
	}
	
	public void setSolicitud(String solicitud) {
		this.solicitud = solicitud;
	}
	
	public String getRespuesta() {
		return respuesta;
	}

	public void setRespuesta(String respuesta) {
		this.respuesta = respuesta;
	}
	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}
	
	public String getLeaRoot() {
		return leaRoot;
	}

	public void setLeaRoot(String leaRoot) {
		this.leaRoot = leaRoot;
	}

	public String getTimeStamp() {
		return timeStamp;
	}

	public void setTimeStamp(String timeStamp) {
		this.timeStamp = timeStamp;
	}
	
	public String getOrganization() {
		return organization;
	}

	public void setOrganization(String organization) {
		this.organization = organization;
	}

	public String getMc() {
		return mc;
	}

	public void setMc(String mc) {
		this.mc = mc;
	}

	public String getRefNumber() {
		return refNumber;
	}

	public void setRefNumber(String refNumber) {
		this.refNumber = refNumber;
	}

	public String getAttachType() {
		return attachType;
	}

	public void setAttachType(String attachType) {
		this.attachType = attachType;
	}

	public String getLecNumber() {
		return lecNumber;
	}

	public void setLecNumber(String lecNumber) {
		this.lecNumber = lecNumber;
	}

	public String getIdOficio() {
		return idOficio;
	}

	public void setIdOficio(String idOficio) {
		this.idOficio = idOficio;
	}
	
	
	public PathItem(String year, String csp, String id_warrant, String req_num, String date, String month){
		setYear(year);
		setCsp(csp);
		setIdWarrant(id_warrant);
		setReqNum(req_num);
		setDate(date);
		setMonth(month);
	}
	
	public PathItem createPathItemForLe(String cod_grupo, String le, String dvdId, String diligencia, String mandamiento, String solicitud, String respuesta) {
		PathItem path = new PathItem();
		path.setCodGrupo(cod_grupo);
		path.setLe(le);
		path.setDvd(dvdId);
		path.setDiligenciaPrevia(diligencia);
		path.setMandamiento(mandamiento);
		path.setSolicitud(solicitud);
		path.setRespuesta(respuesta);
		return path;
	}

	/**
	 * funcion que inicializa los datos a partir de un req num para HIA
	 * 
	 * NOTA: DATE no se insertará
	 * 
	 * @param req_num
	 * @throws RdhiDAOException 
	 */
	public void loadHiAPathItembyReqNum (String req_num) throws RdhiSQLConnectionException,RdhiDAOException {
		
		try{
			if(!req_num.equals("XXXXX_XXX_XXXXX_XXXXXX_XX")){
				CustomSentRequestsDAO sentReqDao = new CustomSentRequestsDAO();
				SentRequestsDAO srDAO = new SentRequestsDAO();
				WarrantsDAO warrantDao = new WarrantsDAO();
				
				String querySentRequest = sentReqDao.getSelectFromRequestNumber(req_num);
				srDAO.getBean(null, querySentRequest, 0);
				
				if(srDAO.getSENT_REQUEST_PK_ID() != 0){
					CustomDataHeadersDAO dhDAO = new CustomDataHeadersDAO();
					
					String queryDH = dhDAO.getSelectFromReqNumber(req_num);
					dhDAO.getBean(null, queryDH, 0);
					
					warrantDao.setWARRANT_PK_ID(dhDAO.getWARRANT_ID());
					warrantDao.select(null, 0);
					
					
					/*Construimos el aNo del mandamiento*/
					String idWarrant = warrantDao.getWARRANT_ID_XML();
					String sWarrCreationDate = warrantDao.getWARRANT_DOCUMENT_DATE();
					
					String warrantYear = idWarrant.split("_")[1];
					
					warrantYear = sWarrCreationDate.substring(0,2) + warrantYear;
					
					setYear(warrantYear);
					
					/*Obtenemos el CSP*/
		
						String csp = srDAO.getREQUEST_NUMBER().split("_")[1];
						setCsp(csp);
					/*Obtenemos el Id Warrant*/
					setIdWarrant(warrantDao.getWARRANT_ID_XML());
					
					/*Insertamos el req_num*/
					setReqNum(req_num);
				}
			}
		}
		catch(RdhiSQLConnectionException e){
			throw e;
		}catch(Exception e){
			throw new RdhiDAOException(e.getMessage());
		}
	}
	
	

	/**
	 * Metodo que inicializa los datos del PathItem a partir de un LEC_NUMBER
	 * 
	 * @param lecNumber
	 * @throws RdhiSQLConnectionException
	 * @throws RdhiDAOException
	 */
	public void loadLecPathItembyLecNum (String lecNumber) throws RdhiSQLConnectionException,RdhiDAOException {
		
		try{
			if(!lecNumber.equals("XXXXX_XXX_XXXXX_XXXXXX_XX")){
				CustomLc003RequestsDAO customLc003RequestsDao = new CustomLc003RequestsDAO();
				Lc003RequestsBean lc003RequestsBean = new Lc003RequestsBean();
				
				//Obtenemos los datos de la peticion
				customLc003RequestsDao.setHashMapValue("P_LEC_NUMBER", lecNumber);
				customLc003RequestsDao.setHashMapValue("P_DELETED", 0);
				
				String queryLecRequest = customLc003RequestsDao.getSelectRequestByLecNumber();
				lc003RequestsBean = (Lc003RequestsBean)customLc003RequestsDao.selectObjectWithHash(queryLecRequest, lc003RequestsBean);
				
				if(lc003RequestsBean.getLC003_ID() != 0){
					Lc002OficiosDAO lc002OficiosDao = new Lc002OficiosDAO();
					Lc002OficiosBean lc002OficiosBean = new Lc002OficiosBean();
					CspsDAO cspDao = new CspsDAO();
										
					//Obtenemos los datos del oficio
					lc002OficiosDao.setLC002_ID(lc003RequestsBean.getLC003_LC002_ID());
					lc002OficiosBean = (Lc002OficiosBean)lc002OficiosDao.SelectData(lc002OficiosBean);
					
					//Obtenemos los datos del CSP
					cspDao.setCSP_ID((int)lc002OficiosBean.getLC002_CSP_ID());
					cspDao.select(null, 0);
					
					//Obtenemos la fecha de creacion del oficio
					long timestamp = lc002OficiosBean.getLC002_CREATION_DATE().getTime();
					Calendar cal = Calendar.getInstance();
					cal.setTimeInMillis(timestamp);

					//Insertamos los valores en el objteo PathItem
					setYear(String.valueOf(cal.get(Calendar.YEAR)));
					setCsp(cspDao.getCSP_ALIAS());
					setIdOficio(lc002OficiosBean.getLC002_OFICIO_XML_ID());
					setLecNumber(lecNumber);
				}
			}
		}
		catch(RdhiSQLConnectionException e){
			throw e;
		}catch(Exception e){
			throw new RdhiDAOException(e.getMessage());
		}
	}
	
	
	/**
	 * funcion que inicializa los datos a partir de un req num para HI1
	 * 
	 * NOTA: DATE no se insertará
	 * 
	 * @param req_num
	 * @throws RdhiDAOException 
	 */
	public void loadHi1PathItembyLiid (String requestId) throws RdhiDAOException {
		
		try
		{
			
			CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			WarrantsDAO warrantDao = new WarrantsDAO();
			
			String query = customHi1RequestsDAO.getSelectFromApiRequestId(requestId);
			hi1RequestsDAO.getBean(null, query, 0);
			
			warrantDao.setWARRANT_PK_ID(hi1RequestsDAO.getWARRANT_ID());
			warrantDao.select(null, 0);
			
			/*Construimos el aNo del mandamiento*/
			String idWarrant = warrantDao.getWARRANT_ID_XML();
			String sWarrCreationDate = warrantDao.getWARRANT_DOCUMENT_DATE();
			
			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1RequestsDAO.getLEA_ID());
			leasDao.select(null, 0);
			
			String warrantYear = idWarrant.split("_")[1];
			String leaAlias = leasDao.getLEA_ALIAS();
			
			CustomLeasDAO customLeasDao = new CustomLeasDAO();
			String query1 = customLeasDao.getSelectByLeaAlias(leaAlias);
			LeasBean beans = (LeasBean) customLeasDao.getBeanObject(query1, 0);
			
			IntDestSystemsDAO intDestSysDao = new IntDestSystemsDAO();
			intDestSysDao.setINT_DEST_SYSTEM_ID(beans.getLEA_MC_SYSTEM_ID());
			intDestSysDao.select(null, 0);
			
			warrantYear = sWarrCreationDate.substring(0,2) + warrantYear;
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
			String date = sdf.format(new Date());
			
			/*Insertamos el año, que sera el del Mandamiento Judicial*/
			setYear(warrantYear);
			
			/*Obtenemos el CSP*/
			String csp = hi1RequestsDAO.getLIID().split("_")[1];
			setCsp(csp);
			
			/*Obtenemos el Id Warrant*/
			setIdWarrant(warrantDao.getWARRANT_ID_XML());
			
			/*Insertamos el req_num*/
			setReqNum(hi1RequestsDAO.getLIID());
			
			/*Insertamos el Date*/
			setDate(date);
			
			/*Insertamos el Monitoring Center (MC)*/
			setMc(intDestSysDao.getINT_MC_SYSTEM_PATH());
			
		}
		catch (Exception e)
		{
			throw new RdhiDAOException(e.getMessage());
		}
		
		
	}
	
	/**
	 * funcion que inicializa los datos a partir de un req num para HI1
	 * 
	 * NOTA: DATE no se insertará
	 * 
	 * @param req_num
	 * @throws RdhiDAOException 
	 */
	public void loadHi1PathItembyDefault (PathItem piIntegration) throws RdhiDAOException {
		
		try
		{
			
			/*Insertamos el año, que sera el del Mandamiento Judicial*/
			setYear(piIntegration.getYear());
			
			/*Obtenemos el CSP*/
			setCsp(piIntegration.getCsp());
			
			/*Obtenemos el Id Warrant*/
			setIdWarrant(piIntegration.getIdWarrant());
			
			/*Insertamos el req_num*/
			setReqNum(piIntegration.getReqNum());
			
			/*Insertamos el Date*/
			setDate(piIntegration.getDate());
			
			/*Insertamos el Monitoring Center (MC)*/
			IntDestSystemsDAO intDestSysDao = new IntDestSystemsDAO();
			intDestSysDao.setINT_DEST_SYSTEM_ID(Hi1Constants.DS_VERINT);
			intDestSysDao.select(null, 0);
			setMc(intDestSysDao.getINT_MC_SYSTEM_PATH());
			
		}
		catch (Exception e)
		{
			throw new RdhiDAOException(e.getMessage());
		}
		
		
	}
	
	/**
	 * funcion que inicializa los datos a partir de un HI_REQUEST_PK_ID para HI1
	 * 
	 * NOTA: DATE no se insertará
	 * 
	 * @param req_num
	 * @throws RdhiDAOException 
	 */
	public void loadHi1PathItembyPkId(int pkId) throws RdhiDAOException {
		
		try
		{
			
			CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			WarrantsDAO warrantDao = new WarrantsDAO();
			
			String query = customHi1RequestsDAO.getSelectFromRequestPkId(pkId);
			hi1RequestsDAO.getBean(null, query, 0);
			
			warrantDao.setWARRANT_PK_ID(hi1RequestsDAO.getWARRANT_ID());
			warrantDao.select(null, 0);
			
			/*Construimos el aNo del mandamiento*/
			String idWarrant = warrantDao.getWARRANT_ID_XML();
			String sWarrCreationDate = warrantDao.getWARRANT_DOCUMENT_DATE();
			
			String warrantYear = idWarrant.split("_")[1];
			
			warrantYear = sWarrCreationDate.substring(0,2) + warrantYear;
			
			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1RequestsDAO.getLEA_ID());
			leasDao.select(null, 0);
			
			String leaAlias = leasDao.getLEA_ALIAS();
			
			CustomLeasDAO customLeasDao = new CustomLeasDAO();
			String query1 = customLeasDao.getSelectByLeaAlias(leaAlias);
			LeasBean beans = (LeasBean) customLeasDao.getBeanObject(query1, 0);
			
			IntDestSystemsDAO intDestSysDao = new IntDestSystemsDAO();
			intDestSysDao.setINT_DEST_SYSTEM_ID(beans.getLEA_MC_SYSTEM_ID());
			intDestSysDao.select(null, 0);
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
			String date = sdf.format(new Date());
			
			/*Insertamos el año, que sera el del Mandamiento Judicial*/
			setYear(warrantYear);
			
			/*Obtenemos el CSP*/
			String csp = hi1RequestsDAO.getLIID().split("_")[1];
			setCsp(csp);
			
			/*Obtenemos el Id Warrant*/
			setIdWarrant(warrantDao.getWARRANT_ID_XML());
			
			/*Insertamos el req_num*/
			setReqNum(hi1RequestsDAO.getLIID());
			
			/*Insertamos el Monitoring Center*/
			setMc(intDestSysDao.getINT_MC_SYSTEM_PATH());
			
			/*Insertamos el DATE*/
			setDate(date);

			
		}
		catch (Exception e)
		{
			throw new RdhiDAOException(e.getMessage());
		}
		
		
	}
	
	/**
	 * funcion que inicializa los datos a partir de un HI_REQUEST_PK_ID para HI1
	 * Si mcSourceSystemId es 0 no inicializara el valor mc para el objeto
	 * 
	 * NOTA: DATE no se insertará
	 * 
	 * @param req_num
	 * @throws RdhiDAOException 
	 */
	public void loadApiPathItemByPkId(int pkId, int mcSourceSystemId) throws RdhiDAOException {
		
		try
		{
			
			CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			WarrantsDAO warrantDao = new WarrantsDAO();
			
			String query = customHi1RequestsDAO.getSelectFromRequestPkId(pkId);
			hi1RequestsDAO.getBean(null, query, 0);
			warrantDao.setWARRANT_PK_ID(hi1RequestsDAO.getWARRANT_ID());
			warrantDao.select(null, 0);
			
			/*Construimos el aNo del mandamiento*/
			String idWarrant = warrantDao.getWARRANT_ID_XML();
			String sWarrCreationDate = warrantDao.getWARRANT_CREATION_DATE();
			
			String warrantYear = idWarrant.split("_")[1];
			
			warrantYear = sWarrCreationDate.substring(0,2) + warrantYear;
			
			setYear(warrantYear);
			
			/*Obtenemos el CSP*/
			String csp = hi1RequestsDAO.getLIID().split("_")[1];
			setCsp(csp);
			
			/*Obtenemos el Id Warrant*/
			setIdWarrant(warrantDao.getWARRANT_ID_XML());
			
			/*Insertamos el req_num*/
			setReqNum(hi1RequestsDAO.getLIID());
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
			String date = sdf.format(new Date());
			/*Insertamos el Date*/
			setDate(date);
			
//			String leaAlias = idWarrant.split("_")[0];
//			CustomLeasDAO customLeasDAO = new CustomLeasDAO();
//			String queryLeas = customLeasDAO.getSelectFromAlias(leaAlias);
//			LeasBean leasBean = (LeasBean) customLeasDAO.getBeanObject(queryLeas, 0);
			if (mcSourceSystemId != 0){
				IntegrationSourceSystemDAO integrationSourceSystemDAO = new IntegrationSourceSystemDAO();
				integrationSourceSystemDAO.setINTEGRATION_SOURCE_SYSTEM_ID(mcSourceSystemId);
				integrationSourceSystemDAO.select(null, 0);
				
				IntDestSystemsDAO intDestSystemsDAO = new IntDestSystemsDAO();
				intDestSystemsDAO.setINT_DEST_SYSTEM_ID(integrationSourceSystemDAO.getLEA_MC_SYSTEM_ID());
				intDestSystemsDAO.select(null, 0);
				
				this.setMc(intDestSystemsDAO.getINT_MC_SYSTEM_PATH());
			}
		}
		catch (Exception e)
		{
			throw new RdhiDAOException(e.getMessage());
		}
	}
	
	
	/**
	 * Metodo que asigna los valores al objeto PathItem
	 * 
	 * @param hi1ReqPkId
	 * @throws Exception
	 */
	public void loadApiPathItem(int hi1ReqPkId) throws Exception{
		Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
		LeasDAO leasDao = new LeasDAO();
		IntDestSystemsDAO intDestSysDao = new IntDestSystemsDAO();
		WarrantsDAO warrantsDao = new WarrantsDAO();
		String year = null;
		String warrantIdXml = null;
		String mc = null;
		String liid = null;
		
		try {
			/* Obtenemos los datos de la peticion de HI1 */
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1ReqPkId);
			hi1ReqDao.select(null, 0);
			
			/* Obtenemos el valor del LIID */
			liid = hi1ReqDao.getLIID();		
			
			/* Obtenemos los datos del MC al que se enviara el fichero */
			leasDao.setLEA_ID(hi1ReqDao.getLEA_ID());
			leasDao.select(null, 0);		
			
			intDestSysDao.setINT_DEST_SYSTEM_ID(leasDao.getLEA_MC_SYSTEM_ID());
			intDestSysDao.select(null, 0);			
			mc = intDestSysDao.getINT_DEST_SYSTEM_DESC();		
			
			/* Obtenemos el WARRANT_ID_XML */
			warrantsDao.setWARRANT_PK_ID(hi1ReqDao.getWARRANT_ID());
			warrantsDao.select(null, 0);
			warrantIdXml = warrantsDao.getWARRANT_ID_XML();		
			
			/* Obtenemos la cadena del año actual */
			Calendar cal = Calendar.getInstance();
			year = String.valueOf(cal.get(Calendar.YEAR));
			
			/* Insertamos los valores en el objeto PathItem */
			setYear(year);
			setMc(mc);
			setIdWarrant(warrantIdXml);
			setReqNum(liid);
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que carga el PathItem para la ruta de plantillas de Excel en Pre-Alta
	 * 
	 * @throws Exception
	 */
	public void loadExcelTemplatePathItem() throws Exception{
		try {
			setOrganization(Utiles.readConfig("organization", "DWMSConfig"));
		}
		catch(Exception e) {
			Utiles.log.infoErrorLog("Error al cargar el PathItem de la plantilla Excel: " + e.getMessage());
			throw e;
		}
	}

}
