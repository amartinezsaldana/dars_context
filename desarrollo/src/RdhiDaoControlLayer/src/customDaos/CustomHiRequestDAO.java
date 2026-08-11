package customDaos;

import java.sql.ResultSet;

import dao.AbstractRdhiDAO;
import exceptions.RdhiDAOException;

public class CustomHiRequestDAO extends AbstractRdhiDAO {

	private String ORIGINAL_WARRANT;
	
	public CustomHiRequestDAO() {
	}
	
//	public void markOriginalWarrantTransaction(int rdhiId, String originalWarrantDate, int warrantPkId, int cspId)  throws SQLException, RdhiDAOException{
//
//		Statement stm = null;
//		boolean cerrarConexion=false;
//		Connection con = null;
//
//		try {
//			if(con==null){
//				con = getBDP().getConnection(rdhiId);
//				cerrarConexion=true;
//			}
//
//			con.setAutoCommit(false);
//			stm = con.createStatement();
//
//			log.infoLog("********************** INICIO DE TRANSACCIÓN *************************");
//
//			log.infoLog("Ejecutamos el update de ORIGINAL_WARRANT_DATE de la tabla SENT_REQUESTS");
//			CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
//			String hiAQuery = custSentReqDao.getMarkOriginalWarrantHiA(originalWarrantDate, warrantPkId, cspId);
//			stm.executeUpdate(hiAQuery);
//
//			log.infoLog("Ejecutamos el update de ORIGINAL_WARRANT_DATE de la tabla HI1_REQUESTS");
//			CustomHi1RequestsDAO custhi1ReqDao = new CustomHi1RequestsDAO();            
//			String hi1Query = custhi1ReqDao.getMarkOriginalWarrantHi1(originalWarrantDate, warrantPkId, cspId);            
//			stm.executeUpdate(hi1Query);
//
//			log.infoLog("********************** FIN DE TRANSACCIÓN *************************");
//
//			//Si todo ha ido bien hacemos commit;
//			con.commit();
//
//		}catch (SQLException e){
//			con.rollback();
//			logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiDAOException(e.getMessage());
//		}catch (Exception e){
//			con.rollback();
//			logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiDAOException(e.getMessage());
//		}finally {
//			getBDP().closeStatement(stm);
//			if (cerrarConexion){
//				getBDP().closeConnection(con);
//			}
//		}
//
//	}
	
	public void setFILENAME(String oRIGINAL_WARRANT) {
		this.ORIGINAL_WARRANT = oRIGINAL_WARRANT;
	}

	public String getORIGINAL_WARRANT() {
		return this.ORIGINAL_WARRANT;
	}
	
	@Override
	public void load(ResultSet r) throws RdhiDAOException {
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
	public Object toBean() throws RdhiDAOException {
		return null;
	}

}
