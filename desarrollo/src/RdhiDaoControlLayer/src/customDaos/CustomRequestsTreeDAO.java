package customDaos;

import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.UserReqPermissionsDAO;
import hibernateRspWithControlDaos.WarrantsDAO;

import java.sql.ResultSet;
import java.util.Vector;

import org.apache.commons.beanutils.BeanUtils;

import utilities.FiltroRDHI;
import utilities.constants.Constants;
import customBeans.CustomRequestsTreeBean;
import dao.AbstractRdhiDAO;
import exceptions.RdhiDAOException;

public class CustomRequestsTreeDAO extends AbstractRdhiDAO {
	private String COD_GRUPO;
	private String REQUEST_ID;

	@Override
	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COD_GRUPO = r.getString("COD_GRUPO");
			REQUEST_ID = r.getString("REQUEST_ID");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}

	@Override
	public String getUpdate() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getInsert() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getSelect() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public String getDelete() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getTabla() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getAlias() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public String getREQUEST_ID() {
		return REQUEST_ID;
	}

	public void setREQUEST_ID(String rEQUEST_ID) {
		REQUEST_ID = rEQUEST_ID;
	}
	
	public String getTreeSelect(Vector<FiltroRDHI> filtros, String userName){
		select = "select case " +
				"when "+SentRequestsDAO.ALIAS+".SENT_REQUEST_PK_ID is not null then "+SentRequestsDAO.ALIAS+".cod_grupo " +
				"when "+Hi1RequestsDAO.ALIAS+".HI1_REQUEST_PK_ID is not null then "+Hi1RequestsDAO.ALIAS+".cod_grupo " +
				"end as COD_GRUPO, " +
				"case when "+SentRequestsDAO.ALIAS+".SENT_REQUEST_PK_ID is not null then "+SentRequestsDAO.ALIAS+".request_number " +
				"when "+Hi1RequestsDAO.ALIAS+".HI1_REQUEST_PK_ID is not null then "+Hi1RequestsDAO.ALIAS+".liid " +
				"end as REQUEST_ID " +
				"from "+UserReqPermissionsDAO.TABLA+" "+UserReqPermissionsDAO.ALIAS +
				" left join "+SentRequestsDAO.TABLA+" "+SentRequestsDAO.ALIAS+" on "+SentRequestsDAO.ALIAS+".SENT_REQUEST_PK_ID = "+UserReqPermissionsDAO.ALIAS+".HI_REQUEST_ID and "+UserReqPermissionsDAO.ALIAS+".module_req_id = "+Constants.CD_MODULE +
				" left join "+Hi1RequestsDAO.TABLA+" "+Hi1RequestsDAO.ALIAS+" on "+Hi1RequestsDAO.ALIAS+".HI1_REQUEST_PK_ID = "+UserReqPermissionsDAO.ALIAS+".HI_REQUEST_ID and "+UserReqPermissionsDAO.ALIAS+".module_req_id = "+Constants.ILC_MODULE +
				" left join "+DiligenciasPreviasDAO.TABLA+" "+DiligenciasPreviasDAO.ALIAS+ " on (" +
				DiligenciasPreviasDAO.ALIAS+".dilig_prev_id = "+SentRequestsDAO.ALIAS+".dilig_prev_id " +
				"or "+DiligenciasPreviasDAO.ALIAS+".dilig_prev_id = "+Hi1RequestsDAO.ALIAS+".dilig_prev_id) " +
				"left join "+WarrantsDAO.TABLA+" "+WarrantsDAO.ALIAS+" on(" +
				WarrantsDAO.ALIAS+".dilig_prev_id = "+SentRequestsDAO.ALIAS+".dilig_prev_id " +
				"or "+WarrantsDAO.ALIAS+".dilig_prev_id = "+Hi1RequestsDAO.ALIAS+".dilig_prev_id) " +
				"where "+UserReqPermissionsDAO.ALIAS +".USER_NAME = '"+userName + "' " +
				"and "+UserReqPermissionsDAO.ALIAS+".VISIBILITY = "+Constants.VISIBILITY_YES+
				" and (("+Hi1RequestsDAO.ALIAS+".hi1_request_id is not null and "+Hi1RequestsDAO.ALIAS+".is_deleted = "+Constants.REQUEST_DELETE_NO+") " +
				"or ("+SentRequestsDAO.ALIAS+".SENT_REQUEST_PK_ID is not null and "+SentRequestsDAO.ALIAS+".is_deleted = "+Constants.REQUEST_DELETE_NO+"))";
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		return select;
	}
	
	/**
	 * Método que pasa los datos a CustomRequestsTreeBean.
	 */	
	public CustomRequestsTreeBean toBean() throws RdhiDAOException {
		try {
			CustomRequestsTreeBean obj = new CustomRequestsTreeBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(
					"Error al obtener datos de CustomHi1RequestsBean");
		}
	}

}
