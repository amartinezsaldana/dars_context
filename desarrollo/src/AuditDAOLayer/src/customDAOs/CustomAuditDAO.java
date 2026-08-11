
package customDAOs;

import java.sql.ResultSet;

import dao.AbstractAuditDAO;

import org.apache.commons.beanutils.BeanUtils;

import customBeans.CustomSeqBean;

import exceptions.RdhiDAOException;

@SuppressWarnings("serial")
public class CustomAuditDAO extends AbstractAuditDAO {


	private String delete;	

	/**
	 * Método para formar una query dinámica para borrar un único elemento de la tabla de auditoria correspondiente
	 * @param tabla
	 * @param column
	 * @param data
	 * @param actionId
	 * @return
	 */
	public String getAuditDeleteQuery(String tabla,String column, String data, int actionId) {
		delete = "DELETE FROM "+ tabla +" WHERE " + column +" LIKE ('"+data+"') AND AUDIT_ACTION_ID ="+actionId;
		
		return delete;
	}
	
	/**
	 * Método para formar una query dinámica para borrar varios elementos de la tabla de auditoria correspondiente
	 * @param tabla
	 * @param column
	 * @param data
	 * @param actionId
	 * @return
	 */
	public String getAuditDeleteListQuery(String tabla,String column, String data, int actionId) {
		delete = "DELETE FROM "+ tabla +" WHERE " + column +" IN ('"+data+"') AND AUDIT_ACTION_ID ="+actionId;
		
		return delete;
	}

	@Override
	public CustomSeqBean toBean() throws RdhiDAOException {
		try {
			CustomSeqBean obj = new CustomSeqBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

	@Override
	public String getUpdate() {
		return null;
	}

	@Override
	public String getInsert() {
		return null;
	}

	@Override
	public String getSelect() {
		return null;
	}

	@Override
	public String getDelete() {
		return null;
	}

	@Override
	public String getTabla() {
		return null;
	}

	@Override
	public String getAlias() {
		return null;
	}

	@Override
	public void load(ResultSet r) throws RdhiDAOException {}
	
}
