
package customDAOs;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import dao.AbstractAuditDAO;

import org.apache.commons.beanutils.BeanUtils;

import customBeans.CustomSeqBean;

import exceptions.RdhiDAOException;

@SuppressWarnings("serial")
public class CustomSeqDAO extends AbstractAuditDAO {

	private int nextSeqId;
	private String select;
	
	public int getNextSeqId() {
		return nextSeqId;
	}

	public void setNextSeqId(int nextSeqId) {
		this.nextSeqId = nextSeqId;
	}
	
	public String getNextSeqQuery(String auditTable){
		select ="SELECT "+auditTable+"_SEQ.NEXTVAL as nextSeqId FROM DUAL";
		return select;
	}
	
	public String getNextSeqProcedure(String auditTable) throws RdhiDAOException{
		Connection con = null;
		CallableStatement callableStatement = null;
		String nextAuditSeqId = null;
		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String updateDataheaderCall = "{call GET_NEXT_AUDIT_SEQ(?,?)}";
		
		try {
			if(con==null){
				con = getBDP().getConnection(0);
            }
			callableStatement = con.prepareCall(updateDataheaderCall);

			callableStatement.setString("AUDIT_TABLE", auditTable);
			callableStatement.registerOutParameter("NEXT_AUDIT_ID", java.sql.Types.VARCHAR);
			
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			nextAuditSeqId = callableStatement.getString("NEXT_AUDIT_ID");
			return nextAuditSeqId;

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiDAOException(sqlE.getMessage());

		} finally {
			SQLException ex1 = null;
			SQLException ex2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					ex1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					ex2 = e;
				}
			}
			if(ex1 != null) {
				logError.errorLog(this.getClass(), ex1.getMessage(), ex1);
				throw new RdhiDAOException(ex1.getMessage());
			}
			if(ex2 != null) {
				logError.errorLog(this.getClass(), ex2.getMessage(), ex2);
				throw new RdhiDAOException(ex2.getMessage());
			}
		}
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
	public void load(ResultSet r) throws RdhiDAOException {
		try{
			nextSeqId = r.getInt("nextSeqId");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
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
	
}
