package utilities.constants;

public class OmvConstants {

	/*PROPIEDADES DEL HASHMAP DE DATOS USADOS PARA GENERAR LOS PDF DE LAS OMV*/
	public static final String IMAGE_TOP_LEFT = "image_top_left";
	public static final String IMAGE_TOP_RIGHT = "image_top_right";
	public static final String IMAGE_FIRMA = "image_firma";
	public static final String IMAGE_BOTTOM = "image_bot";
	
	public static final String MAP_LEA_SHOW = "lea_show";
	public static final String MAP_CSP_SHOW = "csp_show";
	public static final String MAP_ASUNTO = "asunto";
	public static final String MAP_CREATION_DATE = "creation_date";
	public static final String MAP_COURT_SHOW = "court";
	public static final String MAP_DILIG_PREV_NAME = "dilig_prev";
	public static final String MAP_LEA_ALIAS = "lea_alias";
	public static final String MAP_DELIVERY_MODE = "deliv_mode";
	public static final String MAP_INPUT_VALUE ="input_value";
	public static final String MAP_REQ_NUMBER = "req_num";
	public static final String MAP_REQ_TYPE = "req_type";
	public static final String MAP_START_DATE = "start_date";
	public static final String MAP_END_DATE = "end_date";
	public static final String MAP_CATALOG_SHOW = "catalog_show";
	public static final String MAP_CSP_COMMENTS = "csp_comments";
	public static final String MAP_REQ_TEXT = "req_text";
	
	public static final String MAP_CSP_ALIAS = "csp_alias";
	public static final String MAP_WARRANT_ID_XML = "warrant_id_xml";
	
	public static final String HIA_PDF_ASUNTO = "Solicitud de petición de retención de datos.";
	public static final String HI1_PDF_ASUNTO =	"Solicitud de petición de intervención de datos.";	
	
	public static final String HI1_DELIVERY_MODE = "ESTEREO"; 
	
	/*CONSTANTES USADAS PARA OPERACIONES O CONCATENACION DE CADENAS*/
	public static final String PDF_EXTENSION = ".pdf";
	public static final String PDF_NO_DOT= "pdf";
	public static final String ZIP_EXTENSION = ".zip";
	public static final String PNG_EXTENSION = ".png";
	public static final String DOC_EXTENSION = ".doc";
	
	/*CONSTANTE QUE REPRESENTA EL VALOR DEL CSP_ALIAS PARA ORANGE*/
	public static final String CSP_ORANGE = "FTE";
	
	/*CONSTANTES PARA LOS NOMBRES DE LAS PLANTILLAS JASPER*/
	public static final String PATH_PLANTILLAS = "Ruta_plantillas";
	public static final String PLANTILLA_HIA = "Plantilla_DR_OMV.jasper";
	public static final String PLANTILLA_HI1 = "Plantilla_LI_OMV.jasper";
	public static final String PLANTILLA_OFICIO = "Plantilla_OFICIOS.jasper";
	
	/*CONSTANTES PARA LOS NOMBRES DE LAS IMAGENES USADAS EN LA GENERACION DEL PDF CON JASPER*/
	public static final String IMG_DR = "DR";
	public static final String IMG_ILC = "ILC";
	public static final String IMG_SHIELD = "Imagen_izq_cabecera";
	public static final String IMG_HEAD = "Imagen_der_cabecera";
	public static final String IMG_SIGN = "Imagen_firma";
	public static final String IMG_FOOT= "Imagen_pie";
}
