package customDaos;

import utilities.DAOs.AbstractDAO;
import exceptions.RdhiDAOException;

public class CustomHi1RequestRefusedDao extends AbstractDAO {

	public CustomHi1RequestRefusedDao(String dbConnection) {
		super(dbConnection);
		// TODO Auto-generated constructor stub
	}

	private static final long serialVersionUID = 1L;
	public static final String TABLA = "HI1_REQUESTS";
	public static final String ALIAS = "hi1_requests";
	private int warrantPkId;
	private int diligPreviaId;
	private int hi1PkId;
	
	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}
	/**
	 * Método que devuelve la query para actualizar la diligencia previa de las hi1_requests de un mandamiento
	 * @return
	 */
	public String getUpdateWarrantDilig(){
		
		String query = "update "+TABLA+" set DILIG_PREV_ID=:diligPreviaId where WARRANT_ID=:warrantPkId";
		
		return query;
	}
	
	/**
	 * Método que devuelve la query para actualizar la diligencia previa de las HI1_REQUESTS_ORIGINAL_BCK de un mandamientoBck y una hi1Request
	 * @return
	 */
	public String getUpdateWarrantDiligTmpHi1Id(){
		
		String query = "update HI1_REQUESTS_ORIGINAL_BCK set DILIG_PREV_ID=(select DILIG_PREV_ID from WARRANTS_ORIGINAL_BCK where WARRANT_PK_ID=:warrantPkId ) where WARRANT_ID=:warrantPkId and HI1_REQUEST_PK_ID=:hi1PkId ";
		
		return query;
	}
	
	/**
	 * Método que devuelve la query para actualizar la diligencia previa de las HI1_REQUESTS_ORIGINAL_BCK de un mandamiento
	 * @return
	 */
	public String getUpdateConfirmWarrantDiligTmp(){
		
		String query = "update HI1_REQUESTS_ORIGINAL_BCK set DILIG_PREV_ID=(select DILIG_PREV_ID from WARRANTS where WARRANT_PK_ID=:warrantPkId ) where WARRANT_ID=:warrantPkId ";
		
		return query;
	}
	
	/**
	 * Método que devuelve la query para actualizar la diligencia previa de las HI1_REQUESTS_ORIGINAL_BCK de un mandamientoBck
	 * @return
	 */
	public String getUpdateRefWarrantDiligTmp(){
		
		String query = "update HI1_REQUESTS_ORIGINAL_BCK set DILIG_PREV_ID=(select DILIG_PREV_ID from WARRANTS_ORIGINAL_BCK where WARRANT_PK_ID=:warrantPkId ) where WARRANT_ID=:warrantPkId ";
		
		return query;
	}
	
	/**
	 * Método que devuelve la query para actualizar la diligencia previa de las HI1_REQUESTS de un mandamientoBck
	 * @return
	 */
	public String getUpdateRefWarrantDiligHi1(){
		
		String query = "update HI1_REQUESTS set DILIG_PREV_ID=(select DILIG_PREV_ID from WARRANTS_ORIGINAL_BCK where WARRANT_PK_ID=:warrantPkId ) where WARRANT_ID=:warrantPkId ";
		
		return query;
	}

	public int getWarrantPkId() {
		return warrantPkId;
	}

	public void setWarrantPkId(int warrantPkId) {
		this.warrantPkId = warrantPkId;
	}

	public int getDiligPreviaId() {
		return diligPreviaId;
	}

	public void setDiligPreviaId(int diligPreviaId) {
		this.diligPreviaId = diligPreviaId;
	}

	public int getHi1PkId() {
		return hi1PkId;
	}

	public void setHi1PkId(int hi1PkId) {
		this.hi1PkId = hi1PkId;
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
	public String getPkColumnName() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object toBean() throws RdhiDAOException {
		// TODO Auto-generated method stub
		return null;
	}
	
}
