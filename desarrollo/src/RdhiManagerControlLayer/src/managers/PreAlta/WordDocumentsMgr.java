package managers.PreAlta;

import static com.tutego.jrtf.RtfPara.p;

import java.io.ByteArrayOutputStream;
import java.io.CharArrayWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;

import com.tutego.jrtf.Rtf;
import com.tutego.jrtf.RtfPara;
import com.tutego.jrtf.RtfUnit;

import static com.tutego.jrtf.RtfHeader.*;
import static com.tutego.jrtf.RtfText.*;
import dao.AbstractRdhiDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import hibernateBeans.CatalogueRequestsBean;
import hibernateBeans.CspsBean;
import hibernateBeans.InputFieldAddrInfBean;
import hibernateBeans.InputFieldAuthInfBean;
import hibernateBeans.InputFieldCoordinatesBean;
import hibernateBeans.InputFieldIpPortBean;
import hibernateBeans.InputFieldNamesBean;
import hibernateBeans.InputFieldNumSerieBean;
import hibernateBeans.InputFieldPaymentsBean;
import hibernateBeans.InputFieldTelephonyBean;
import hibernateBeans.InputFieldsBean;
import hibernateBeans.PrealtaRequestsBean;
import hibernateBeans.PrealtasBean;
import hibernateDaos.CatalogueRequestsDAO;
import hibernateDaos.CspsDAO;
import hibernateDaos.InputFieldAddrInfDAO;
import hibernateDaos.InputFieldAuthInfDAO;
import hibernateDaos.InputFieldCoordinatesDAO;
import hibernateDaos.InputFieldIpPortDAO;
import hibernateDaos.InputFieldNamesDAO;
import hibernateDaos.InputFieldNumSerieDAO;
import hibernateDaos.InputFieldPaymentsDAO;
import hibernateDaos.InputFieldTelephonyDAO;
import hibernateDaos.InputFieldTypesDAO;
import hibernateDaos.InputFieldsDAO;
import hibernateDaos.PrealtaDoctextDescDAO;
import hibernateDaos.PrealtaDoctextTitleDAO;
import utilities.FiltroRDHI;
import utilities.Utiles;
import utilities.constants.WordConstants;
import utilities.manager.AbstractMgr;

/**
 * Clase encargada de generar el documento .doc a partir de los Beans de datos.
 * Usa POI. Devuelve un ByteArrayInputStream para devolver un .doc binario.
 * 
 * @author Daniel
 *
 */
public class WordDocumentsMgr extends AbstractMgr {

	private HttpServletRequest req;
	private HashMap<String, List<RtfPara>> entradas;

	public WordDocumentsMgr(HttpServletRequest req) {
		this.req = req;
		infoLog("Creada instancia de WordDocumentsMgr");
	}

	public ByteArrayOutputStream build(PrealtasBean prealta, Vector<PrealtaRequestsBean> prealtaRequests)
			throws IOException, RdhiException, RdhiDAOException, ParseException, RdhiManagerException {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		CharArrayWriter caw = new CharArrayWriter();
		entradas = new HashMap<String, List<RtfPara>>();

		infoLog("Vamos a crear el RTF");
		infoLog("Hay que añadir " + prealtaRequests.size() + " peticiones");
		buildHashMap(prealtaRequests);
		Rtf.rtf().header(color(0xff, 0, 0).at(0)).section(addPreAltaRequests(prealta)).out(caw);

		baos.write((new String(caw.toCharArray())).getBytes("UTF-8"));
		return baos;
		
		
	}

	private void buildHashMap(Vector<PrealtaRequestsBean> prealtaRequests)
			throws RdhiException, RdhiDAOException, ParseException, RdhiManagerException {

		try{
			for (int i = 0; i < prealtaRequests.size(); i++) {
				if (isHIAPetition(prealtaRequests.get(i))) {
					infoLog("Añadiendo la petición "+i);
					AbstractRdhiDAO dao = getDAODeDatoAportado(prealtaRequests.get(i));
					Vector<FiltroRDHI> filtrosDAO = cargarFiltrosRDHI(this.req, dao.getTabla());

					filtrosDAO.add(new FiltroRDHI(getPKDeDatoAportado(prealtaRequests.get(i)),
							prealtaRequests.get(i).getINPUT_FIELD_ID()));

					Vector<?> beans = new Vector<Object>();
					beans = dao.getBeans(0, filtrosDAO);
					CatalogueRequestsBean[] catalogueRequests = getCatalogueRequests(prealtaRequests.get(i));
					String desc = getInputFieldTypeDesc(prealtaRequests.get(i).getINPUT_FIELD_TYPE_ID());
					String key = getCadenaDeDatoAportado(prealtaRequests.get(i), beans.get(0), desc);

//					if(prealtaRequests.get(i).getINPUT_FIELD_TYPE_ID()==21 || prealtaRequests.get(i).getINPUT_FIELD_TYPE_ID()==22 ){
//						InputFieldPaymentsBean bean = (InputFieldPaymentsBean) beans.get(0);
//						prealtaRequests.get(i).setSTART_DATE(bean.getINPUT_FIELD_PAYMENT_DATE());
//					}

					for (int j = 0; j < catalogueRequests.length; j++) {
						if (!entradas.containsKey(key)) {
							entradas.put(key, new ArrayList<RtfPara>());
						}
						entradas.get(key).add(p(creaCadenaPeticionCatalog(catalogueRequests[j].getCR_PREALTA(),
								prealtaRequests.get(i))).indentFirstLine(0.25, RtfUnit.CM));
						/*Si la peticion es de tipo 99, añadimos el texto introducido*/
						if(prealtaRequests.get(i).getINPUT_FIELD_TYPE_ID()== 99){
							InputFieldsBean bean = (InputFieldsBean) beans.get(0);
							
							String formatedStr = getAditionalInfo(prealtaRequests.get(i).getCR_ID(), bean.getINPUT_FIELD_VALUE());									
							entradas.get(key).add(p(formatedStr).indentFirstLine(0.25, RtfUnit.CM));
							//entradas.get(key).add(p(String.format("Descripción adicional: "+bean.getINPUT_FIELD_VALUE())).indentFirstLine(0.25, RtfUnit.CM));

						}
					}
				}
			}

		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Método para recuperar la cadena del dato aportado correspondiente al tipo 99 para la descripción adicional
	 * @throws RdhiManagerException 
	 */
	private String getAditionalInfo(int crId, String value) throws RdhiManagerException{

		try{
			PrealtaDoctextDescDAO preAltaDescDao = new PrealtaDoctextDescDAO();
			preAltaDescDao.setPREALTA_TEXT_ID(WordConstants.ID_TEXT_ADDITIONAL_INFO);
			preAltaDescDao.select(null, 0);

			String[] replacementList = {value};
			String[] searchList = {"#DOC_ADDITIONAL_TEXT#"};
			return StringUtils.replaceEach(preAltaDescDao.getDOC_TEXT(), searchList, replacementList);
			
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	private RtfPara[] addPreAltaRequests(PrealtasBean prealta)
			throws RdhiException, RdhiDAOException, ParseException {
		List<RtfPara> ret = new ArrayList<RtfPara>();
		String cspAddressStr="";
		for (String key : entradas.keySet()) {
			ret.add(p(bold(key)));
			ret.add(p(" "));
			for (RtfPara rp : entradas.get(key)) {
				ret.add(rp);
				ret.add(p(" "));
			}
			ret.add(p(" "));
			ret.add(p(" "));
		}
		CspsBean cspB = getCSPBeanFromPreAlta(prealta);
		ret.add(p("Operadora " + cspB.getCSP_SHOW()));
		
		/*Si la operadora tiene dirección postal, lo añadiremos al documento Word de la pre-alta */
		cspAddressStr = getCspAddresStr(cspB);
		if(!cspAddressStr.equalsIgnoreCase("")){
			ret.add(p(bold("\nDirección postal de la operadora:")));
			ret.add(p(cspAddressStr));
		}

		return ret.toArray(new RtfPara[ret.size()]);
	}
	
	private String getCspAddresStr(CspsBean cspB) throws RdhiException{
		String cspAddressStr="";
		try{
			if(cspB.getCSP_ADDRESS()!=null && !cspB.getCSP_ADDRESS().equalsIgnoreCase("")){
			 cspAddressStr = cspB.getCSP_ADDRESS();
			}
		}catch(Exception e){
			throw new RdhiException(e.getMessage());
		}
		return cspAddressStr;		
	}

	private RtfPara[] buildParagraphForPreAltaRequest(PrealtaRequestsBean prealtaRequest) throws RdhiException, RdhiDAOException, ParseException, RdhiManagerException {
		if (isHIAPetition(prealtaRequest)) {
			AbstractRdhiDAO dao = getDAODeDatoAportado(prealtaRequest);
			Vector<FiltroRDHI> filtrosDAO = cargarFiltrosRDHI(this.req, dao.getTabla());

			filtrosDAO.add(new FiltroRDHI(getPKDeDatoAportado(prealtaRequest), prealtaRequest.getINPUT_FIELD_ID()));

			Vector<?> beans = new Vector<Object>();
			beans = dao.getBeans(0, filtrosDAO);

			CatalogueRequestsBean[] catalogueRequests = getCatalogueRequests(prealtaRequest);

			RtfPara[] ret = new RtfPara[catalogueRequests.length + 1];
			String desc = getInputFieldTypeDesc(prealtaRequest.getINPUT_FIELD_TYPE_ID());
			ret[0] = p(getCadenaDeDatoAportado(prealtaRequest, beans.get(0), desc));
			/*Para cada peticion de pre-alta insertamos la linea correspondiente en el documento*/
			for (int i = 0; i < catalogueRequests.length; i++) {
				ret[i + 1] = p(
						creaCadenaPeticionCatalog(catalogueRequests[i].getCATALOGUE_REQUEST_VALUE(), prealtaRequest))
								.indentFirstLine(0.25, RtfUnit.CM);
			}

			return ret;

		} else {
			RtfPara[] ret = new RtfPara[1];
			ret[0] = p("");
			return ret;
		}
	}

	private String creaCadenaPeticionCatalog(String catalogueRequestValue, PrealtaRequestsBean prealtaRequests)
			throws ParseException, RdhiManagerException {
		try{
		DateFormat format = new SimpleDateFormat("yyyyMMddHHmmssZ");
		DateFormat hourFormat = new SimpleDateFormat("HH:mm:ss");
		DateFormat dayFormat = new SimpleDateFormat("dd-MM-yyyy");

		String formatedContent = null;
		
		/*recuperamos la cadena que debe ir en el documento word*/
		PrealtaDoctextDescDAO preAltaDescDao = new PrealtaDoctextDescDAO();
		preAltaDescDao.setPREALTA_TEXT_ID(prealtaRequests.getCR_ID());
		preAltaDescDao.select(null, 0);
		
		//Este caso deberia aplicarse a todas las peticiones dle catalogo menos a los input 21 y 22
		if(!prealtaRequests.getEND_DATE().isEmpty()){
			
			Date endDate = format.parse(prealtaRequests.getEND_DATE());
			Date startDate = format.parse(prealtaRequests.getSTART_DATE());
			
			String[] replacementList = {hourFormat.format(startDate),dayFormat.format(startDate),hourFormat.format(endDate),dayFormat.format(endDate)};
			formatedContent = StringUtils.replaceEach(preAltaDescDao.getDOC_TEXT(),  WordConstants.DOC_DATE_LIST_GENERIC, replacementList);
		}
		else if(prealtaRequests.getINPUT_FIELD_TYPE_ID()==21 || prealtaRequests.getINPUT_FIELD_TYPE_ID()==22){
			
			InputFieldPaymentsDAO paymentDao = new InputFieldPaymentsDAO();
			paymentDao.setINPUT_FIELD_PAYMENT_ID(prealtaRequests.getINPUT_FIELD_ID());
			paymentDao.select(null, 0);			
			Date startDate = format.parse(paymentDao.getINPUT_FIELD_PAYMENT_DATE());
			
			String[] replacementList = {hourFormat.format(startDate),dayFormat.format(startDate),paymentDao.getINPUT_FIELD_PAYMENT_AMOUNT()};
			formatedContent = StringUtils.replaceEach(preAltaDescDao.getDOC_TEXT(), WordConstants.DOC_DATE_LIST_PAYMENT, replacementList);
		}
		
		return formatedContent;
		
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	private boolean isHIAPetition(PrealtaRequestsBean prealtaRequest) {
		return prealtaRequest.getIS_HIA() == 0;
	}

	private AbstractRdhiDAO getDAODeDatoAportado(PrealtaRequestsBean prealtaRequest) throws RdhiException {
		switch (prealtaRequest.getINPUT_FIELD_TYPE_ID()) {
		case 1:
		case 2:
			return new InputFieldTelephonyDAO();
		case 99:
		case 3:
		case 4:
		case 5:
		case 12:
		case 14:
		case 17:
		case 19:
		case 20:
			return new InputFieldsDAO();
		case 11:
		case 13:
			return new InputFieldAddrInfDAO();
		case 6:
		case 7:
		case 8:
		case 9:
			return new InputFieldAuthInfDAO();
		case 15:
			return new InputFieldCoordinatesDAO();
		case 16:
			return new InputFieldNumSerieDAO();
		case 18:
			return new InputFieldIpPortDAO();
		case 21:
		case 22:
			return new InputFieldPaymentsDAO();
		case 10:
			return new InputFieldNamesDAO();
		default:
			throw new RdhiException("El tipo de dato en la base de datos no es conocido.");
		}
	}

	private String getPKDeDatoAportado(PrealtaRequestsBean prealtaRequest) throws RdhiException {
		switch (prealtaRequest.getINPUT_FIELD_TYPE_ID()) {
		case 1:
		case 2:
			return "INPUT_FIELD_TELEPHONY_ID";
		case 99:
		case 3:
		case 4:
		case 5:
		case 12:
		case 14:
		case 17:
		case 19:
		case 20:
			return "INPUT_FIELD_ID";
		case 6:
		case 7:
		case 8:
		case 9:
			return "INPUT_FIELD_AUTH_INF_ID";
		case 11:
		case 13:
			return "INPUT_FIELD_ADD_INF_ID";
		case 15:
			return "INPUT_FIELD_COORD_ID";
		case 16:
			return "INPUT_FIELD_NUM_SERIE_ID";
		case 18:
			return "INPUT_FIELD_IP_PORT_ID";
		case 21:
		case 22:
			return "INPUT_FIELD_PAYMENT_ID";
		case 10:
			return "INPUT_FIELD_NAME_ID";
		default:
			throw new RdhiException("El tipo de dato en la base de datos no es conocido.");
		}
	}

	/**
	 * Método para recuperar y generar la cadena del documento word de preAlta en funcion del tipo de dato aportado de las peticiones de la misma.
	 * @param prealtaRequest
	 * @param datoAportado
	 * @param desc
	 * @return
	 * @throws RdhiException
	 * @throws RdhiDAOException
	 */
	private String getCadenaDeDatoAportado(PrealtaRequestsBean prealtaRequest, Object datoAportado, String desc)
			throws RdhiException, RdhiDAOException {
		try{
			String inputDataFormatString = "";
			PrealtaDoctextTitleDAO DocTitle = new PrealtaDoctextTitleDAO();
			
			switch (prealtaRequest.getINPUT_FIELD_TYPE_ID()) {
			case 1: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldTelephonyBean bean = (InputFieldTelephonyBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_NUMBER()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_1_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 2: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldTelephonyBean bean = (InputFieldTelephonyBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_NUMBER()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(),  WordConstants.INPUT_TYPE_2_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 3: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldsBean bean = (InputFieldsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_VALUE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(),  WordConstants.INPUT_TYPE_3_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 4: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldsBean bean = (InputFieldsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_VALUE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(),  WordConstants.INPUT_TYPE_4_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 5: {	
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldsBean bean = (InputFieldsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_VALUE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(),  WordConstants.INPUT_TYPE_5_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 6: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldAuthInfBean bean = (InputFieldAuthInfBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_AUTH_INF_DOCUMENT(), bean.getINPUT_FIELD_AUTH_INF_TYPE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(),  WordConstants.INPUT_TYPE_6_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 7: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldAuthInfBean bean = (InputFieldAuthInfBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_AUTH_INF_DOCUMENT(), bean.getINPUT_FIELD_AUTH_INF_TYPE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(),  WordConstants.INPUT_TYPE_7_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 8: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldAuthInfBean bean = (InputFieldAuthInfBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_AUTH_INF_DOCUMENT(), bean.getINPUT_FIELD_AUTH_INF_TYPE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(),  WordConstants.INPUT_TYPE_8_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 9: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldAuthInfBean bean = (InputFieldAuthInfBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_AUTH_INF_DOCUMENT(), bean.getINPUT_FIELD_AUTH_INF_TYPE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_9_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 10: {				
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldNamesBean bean = (InputFieldNamesBean) datoAportado;
				
				String[] replacementList = {bean.getSALUTATION(), bean.getFIRSTNAME(), bean.getMIDDLE_NAMES(), bean.getSURNAME_PREFIX(), bean.getSURNAME(),
						bean.getSURNAME_SUFIX(), bean.getSECOND_SURNAME_PREFIX(), bean.getSECOND_SURNAME(), bean.getSECOND_SURNAME_SUFFIX()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_10_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;

			}
			case 11: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldAddrInfBean bean = (InputFieldAddrInfBean) datoAportado;
				
				String[] replacementList = {bean.getSTREET_NAME(), bean.getBUILDING_NUMBER(), bean.getBUILDING_NAME(), bean.getFLAT_NUMBER(),
						bean.getTOWN_CODE(), bean.getPROVINCE_CODE(), bean.getPOSTAL_CODE(), bean.getCOUNTRY_CODE(), bean.getPO_BOX() };
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_11_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 12: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldsBean bean = (InputFieldsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_VALUE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_12_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 13: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldAddrInfBean bean = (InputFieldAddrInfBean) datoAportado;
				
				String[] replacementList = {bean.getSTREET_NAME(), bean.getBUILDING_NUMBER(), bean.getBUILDING_NAME(), bean.getFLAT_NUMBER(),
						bean.getTOWN_CODE(), bean.getPROVINCE_CODE(), bean.getPOSTAL_CODE(), bean.getCOUNTRY_CODE(), bean.getPO_BOX() };
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_13_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 14: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldsBean bean = (InputFieldsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_VALUE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_14_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 15: {
				
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldCoordinatesBean bean = (InputFieldCoordinatesBean) datoAportado;
				
				String[] replacementList = {bean.getLATITUDE(), bean.getLONGITUDE(), bean.getAZIMUTH(), bean.getMAP_DATUM()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_15_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 16: {				
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldNumSerieBean bean = (InputFieldNumSerieBean) datoAportado;
				
				String[] replacementList = {bean.getDEVICE_ID_TYPE(), bean.getTELEPHONY_DEVICE_ID(), bean.getSUBSCRIBER_ID(), bean.getNATIONAL_TELEPHONY_DEVICE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_16_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 17: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldsBean bean = (InputFieldsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_VALUE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_17_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 18: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				
				InputFieldIpPortBean bean = (InputFieldIpPortBean) datoAportado;
				String ipValue="";
				if(bean.getIP_V4_BINARY_ADD()!= null || !bean.getIP_V4_BINARY_ADD().isEmpty()){
					ipValue = bean.getIP_V4_BINARY_ADD();
				}else if(bean.getIP_V6_BINARY_ADD()!= null || !bean.getIP_V6_BINARY_ADD().isEmpty()){
					ipValue = bean.getIP_V6_BINARY_ADD();
				}else if(bean.getIP_TEXT_ADD()!= null || !bean.getIP_TEXT_ADD().isEmpty()){
					ipValue= bean.getIP_TEXT_ADD();
				}

				String[] replacementList = {ipValue, String.valueOf(bean.getPORT_NUMBER())};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_18_RESERVED_WORDS, replacementList);
				//return inputDataFormatString;
				break;
			}
			case 19: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldsBean bean = (InputFieldsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_VALUE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_19_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 20: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldsBean bean = (InputFieldsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_VALUE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_20_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 21: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldPaymentsBean bean = (InputFieldPaymentsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_PAYMENT_METHOD_NUM(), bean.getINPUT_FIELD_PAYMENT_DATE(), bean.getINPUT_FIELD_PAYMENT_AMOUNT()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_21_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 22: {				
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldPaymentsBean bean = (InputFieldPaymentsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_PAYMENT_METHOD_NUM(), bean.getINPUT_FIELD_PAYMENT_DATE(), bean.getINPUT_FIELD_PAYMENT_AMOUNT()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_22_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			case 99: {
				DocTitle.setPREALTA_TITLE_ID(prealtaRequest.getINPUT_FIELD_TYPE_ID());
				DocTitle.select(null, 0);
				InputFieldsBean bean = (InputFieldsBean) datoAportado;
				
				String[] replacementList = {bean.getINPUT_FIELD_VALUE()};
				inputDataFormatString = StringUtils.replaceEach(DocTitle.getDOC_TEXT_TITLE(), WordConstants.INPUT_TYPE_99_RESERVED_WORDS, replacementList);
				
				//return inputDataFormatString;
				break;
			}
			default:
				throw new RdhiException("El tipo de dato en la base de datos no es conocido.");
			}
			return inputDataFormatString;
			
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		}
	}

	private CatalogueRequestsBean[] getCatalogueRequests(PrealtaRequestsBean prealtaRequest) throws RdhiDAOException {
		infoLog("Obteniendo los beans de catalogueRequests de la Pre-Alta");
		CatalogueRequestsBean[] catalogueRequests = null;

		CatalogueRequestsDAO crdao = new CatalogueRequestsDAO();
		Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(this.req, crdao.getTabla());

		filtros.add(new FiltroRDHI("CR_ID", prealtaRequest.getCR_ID()));

		Vector<?> beans = new Vector<Object>();
		beans = crdao.getBeans(0, filtros);

		catalogueRequests = new CatalogueRequestsBean[beans.size()];
		for (int i = 0; i < beans.size(); i++) {
			catalogueRequests[i] = (CatalogueRequestsBean) beans.get(i);
		}

		return catalogueRequests;
	}

	private String getCSPName(PrealtasBean prealta) throws RdhiDAOException {
		CspsDAO dao = new CspsDAO();
		Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, dao.getTabla());
		
		Vector<?> beans = new Vector<Object>();
		filtros.add(new FiltroRDHI("CSP_ID", prealta.getCSP_ID()));
		
		beans = dao.getBeans(0, filtros);
		
		return ((CspsBean) beans.get(0)).getCSP_SHOW();
	}
	
	private CspsBean getCSPBeanFromPreAlta(PrealtasBean prealta) throws RdhiDAOException {
		CspsDAO dao = new CspsDAO();
		Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, dao.getTabla());
		
		Vector<?> beans = new Vector<Object>();
		filtros.add(new FiltroRDHI("CSP_ID", prealta.getCSP_ID()));
		
		beans = dao.getBeans(0, filtros);
		
		return (CspsBean) beans.get(0);
	}
	
	private String getInputFieldTypeDesc (int inputFieldTypeId) throws RdhiDAOException {
		
		String inputFieldTypeDesc = null;
		
		try {
			
			InputFieldTypesDAO inputFieldTypesDAO = new InputFieldTypesDAO();
			inputFieldTypesDAO.setIN_FIELD_TYPE_ID(inputFieldTypeId);
			inputFieldTypesDAO.select(null, 0);
			
			inputFieldTypeDesc = inputFieldTypesDAO.getIN_FIELD_TYPE_PREALTA();
			
		}
		catch (Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
		
		return inputFieldTypeDesc;
	}
}
