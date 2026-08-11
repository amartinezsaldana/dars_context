package managers;

import customBeans.CustomIncBean;
import customDAOs.CustomCommentsDAO;
import hibernateDAOs.IncCommentsDAO;
import net.sf.json.JSONObject;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.constants.SgiConstants;
import utilities.manager.AbstractMgr;

/**
 * Clase para la gestion de los comentarios de una incidencia.
 * @author DARS
 *
 */
public class IncCommentMgr extends AbstractMgr {

	public int insertComment(JSONObject jsonData) throws RdhiManagerException{
		try{
			IncCommentsDAO commentDao = new IncCommentsDAO();
			//commentDao.loadJson(jsonData);
			commentDao.setCOM_USER_CODE(jsonData.getString("CREATION_USER_CODE"));
			commentDao.setCOM_COD_GRUPO(jsonData.getString("CREATION_COD_GRUPO"));
			commentDao.setINC_ID(jsonData.getInt("inc_id"));
			commentDao.setCOM_TYPE_ID(jsonData.getInt("comment_type_id"));
			commentDao.setCOMMENT_DATA(jsonData.getString("INC_COMMENTS").trim().replaceAll("\\s+", " "));
			commentDao.setCOMMENT_DATE(jsonData.getString("inc_creation_date"));
			
			//return commentDao.InsertData();
			int commentId = commentDao.InsertData();
			return commentId;
		}catch(RdhiDAOException daoE){
			infoErrorLog("-- Se ha producido un error al insertar los comentarios de la incidencia.");
			throw new RdhiManagerException(daoE.getMessage());
		}
		catch(Exception e){
			infoErrorLog("-- Se ha producido un error al insertar los comentarios de la incidencia.");
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para insertar un comentario relacionado con una incidencia en BBDD
	 * @param jsonData
	 * @throws RdhiManagerException
	 */
	//public void insertComment(String comment, String date, int incId, int commentTypeId, String userCode, String codGrupo) throws RdhiManagerException{
	public int insertComment(String comment, String date, int incId, int commentTypeId, String userCode, String codGrupo) throws RdhiManagerException{
		try{
			IncCommentsDAO commentDao = new IncCommentsDAO();
			commentDao.setCOM_USER_CODE(userCode);
			commentDao.setCOM_COD_GRUPO(codGrupo);
			commentDao.setINC_ID(incId);
			commentDao.setCOM_TYPE_ID(commentTypeId);
			commentDao.setCOMMENT_DATA(comment);
			commentDao.setCOMMENT_DATE(date);
			
			//return commentDao.InsertData();
			int commentId = commentDao.InsertData();
			return commentId;
			
		}catch(RdhiDAOException daoE){
			infoErrorLog("-- Se ha producido un error al insertar los comentarios de la incidencia.");
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			infoErrorLog("-- Se ha producido un error al insertar los comentarios de la incidencia.");
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * Metodo para recuperar todos los tipos de comentarios con la fecha más reicente de una determinada incidencia.
	 * Esta carga es necesaria para la carga inicial de los datos del formulario.
	 * @param incId
	 * @return
	 * @throws RdhiManagerException
	 */
	public CustomIncBean loadIncComments(CustomIncBean custBean)throws RdhiManagerException{
		
		try{
			CustomCommentsDAO custCommDao = new CustomCommentsDAO();
			
			//Mapeamos los bindParam en el DAO
			custCommDao.setINC_ID(custBean.getINC_PK_ID());
			//Recuperamos los datos del comentario generico más reciente
			custCommDao.setCOM_TYPE_ID(SgiConstants.INC_COMMENT_TYPE_GENERIC);
			custCommDao = (CustomCommentsDAO) custCommDao.selectObjectFromDAO(custCommDao.getLastCommentQuery(SgiConstants.INC_COMMENT_TYPE_GENERIC), custCommDao);
			custBean.setINC_COMMENTS(custCommDao.getGENERIC_COMMENT_DATA());
			//custBean.setINC_COMMENTS_DATE(custCommDao.getGENERIC_COMMENT_DATE());
			
			//Recuperamos los datos del comentario de rechazo más reciente
			custCommDao.setCOM_TYPE_ID(SgiConstants.INC_COMMENT_TYPE_REJECT);
			custCommDao = (CustomCommentsDAO) custCommDao.selectObjectFromDAO(custCommDao.getLastCommentQuery(SgiConstants.INC_COMMENT_TYPE_REJECT), custCommDao);
			custBean.setINC_REJECT_COMMENTS(custCommDao.getREJECT_COMMENT_DATA());
			//custBean.setINC_REJECT_DATE(custCommDao.getREJECT_COMMENT_DATE());
			
			//Recuperamos los datos del comentario de cierre más reciente
			custCommDao.setCOM_TYPE_ID(SgiConstants.INC_COMMENT_TYPE_CLOSE);
			custCommDao = (CustomCommentsDAO) custCommDao.selectObjectFromDAO(custCommDao.getLastCommentQuery(SgiConstants.INC_COMMENT_TYPE_CLOSE), custCommDao);
			custBean.setINC_CLOSE_COMMENTS(custCommDao.getCLOSE_COMMENT_DATA());
			//custBean.setINC_CLOSE_DATE(custCommDao.getCLOSE_COMMENT_DATE());
			
		}catch(Exception e){
			errorLog("-- Error al cargar los datos de los comentarios de de la incidencia.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		return custBean;
	}
}
