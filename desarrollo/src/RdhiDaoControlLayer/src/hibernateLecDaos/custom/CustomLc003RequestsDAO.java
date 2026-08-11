// Generated 18-jul-2018 12:21:05 by Hibernate Tools 3.4.0.CR1
package hibernateLecDaos.custom;

import java.sql.Timestamp;
import java.util.Date;

import hibernateLecDaos.Lc003RequestsDAO;

public class CustomLc003RequestsDAO extends Lc003RequestsDAO {
	
	private String PI_LC003_LEC_NUMBER;
	private long PI_LC003_LC002_ID;
	private Timestamp PI_LC003_START_DATE;
	private Timestamp PI_LC003_END_DATE;
	private long PI_LC003_HI_STATE_ID;
	private long PI_LC003_FLOW_STATE_ID;
	private long PI_LC003_LC009_ID;
	private long PI_LC003_AD_H_NODE_ID;
	private long PI_LC003_CREATE_USER;
	private String PI_LC003_EDITING_USER;
	private long PI_LC003_IS_DELETED;
	private Date PI_LC003_LC002_DATE;
	private long PI_LC003_PRIORITY_ID;
	private long PI_LC003_CO001_ID;
	
	public String getPI_LC003_LEC_NUMBER() {
		return PI_LC003_LEC_NUMBER;
	}


	public void setPI_LC003_LEC_NUMBER(String pI_LC003_LEC_NUMBER) {
		PI_LC003_LEC_NUMBER = pI_LC003_LEC_NUMBER;
	}


	public long getPI_LC003_LC002_ID() {
		return PI_LC003_LC002_ID;
	}


	public void setPI_LC003_LC002_ID(long pI_LC003_LC002_ID) {
		PI_LC003_LC002_ID = pI_LC003_LC002_ID;
	}


	public Timestamp getPI_LC003_START_DATE() {
		return PI_LC003_START_DATE;
	}


	public void setPI_LC003_START_DATE(Timestamp pI_LC003_START_DATE) {
		PI_LC003_START_DATE = pI_LC003_START_DATE;
	}


	public Timestamp getPI_LC003_END_DATE() {
		return PI_LC003_END_DATE;
	}


	public void setPI_LC003_END_DATE(Timestamp pI_LC003_END_DATE) {
		PI_LC003_END_DATE = pI_LC003_END_DATE;
	}


	public long getPI_LC003_HI_STATE_ID() {
		return PI_LC003_HI_STATE_ID;
	}


	public void setPI_LC003_HI_STATE_ID(long pI_LC003_HI_STATE_ID) {
		PI_LC003_HI_STATE_ID = pI_LC003_HI_STATE_ID;
	}


	public long getPI_LC003_FLOW_STATE_ID() {
		return PI_LC003_FLOW_STATE_ID;
	}


	public void setPI_LC003_FLOW_STATE_ID(long pI_LC003_FLOW_STATE_ID) {
		PI_LC003_FLOW_STATE_ID = pI_LC003_FLOW_STATE_ID;
	}


	public long getPI_LC003_LC009_ID() {
		return PI_LC003_LC009_ID;
	}


	public void setPI_LC003_LC009_ID(long pI_LC003_LC009_ID) {
		PI_LC003_LC009_ID = pI_LC003_LC009_ID;
	}


	public long getPI_LC003_AD_H_NODE_ID() {
		return PI_LC003_AD_H_NODE_ID;
	}


	public void setPI_LC003_AD_H_NODE_ID(long pI_LC003_AD_H_NODE_ID) {
		PI_LC003_AD_H_NODE_ID = pI_LC003_AD_H_NODE_ID;
	}


	public long getPI_LC003_CREATE_USER() {
		return PI_LC003_CREATE_USER;
	}


	public void setPI_LC003_CREATE_USER(long pI_LC003_CREATE_USER) {
		PI_LC003_CREATE_USER = pI_LC003_CREATE_USER;
	}


	public String getPI_LC003_EDITING_USER() {
		return PI_LC003_EDITING_USER;
	}


	public void setPI_LC003_EDITING_USER(String pI_LC003_EDITING_USER) {
		PI_LC003_EDITING_USER = pI_LC003_EDITING_USER;
	}


	public long getPI_LC003_IS_DELETED() {
		return PI_LC003_IS_DELETED;
	}


	public void setPI_LC003_IS_DELETED(long pI_LC003_IS_DELETED) {
		PI_LC003_IS_DELETED = pI_LC003_IS_DELETED;
	}


	public Date getPI_LC003_LC002_DATE() {
		return PI_LC003_LC002_DATE;
	}


	public void setPI_LC003_LC002_DATE(Date pI_LC003_LC002_DATE) {
		PI_LC003_LC002_DATE = pI_LC003_LC002_DATE;
	}


	public long getPI_LC003_PRIORITY_ID() {
		return PI_LC003_PRIORITY_ID;
	}


	public void setPI_LC003_PRIORITY_ID(long pI_LC003_PRIORITY_ID) {
		PI_LC003_PRIORITY_ID = pI_LC003_PRIORITY_ID;
	}


	public long getPI_LC003_CO001_ID() {
		return PI_LC003_CO001_ID;
	}


	public void setPI_LC003_CO001_ID(long pI_LC003_CO001_ID) {
		PI_LC003_CO001_ID = pI_LC003_CO001_ID;
	}


	/**
	 * Metodo que devuelve la query para obtener los datos de una peticion de LECRIM a partir de su LC003_LEC_NUMBER
	 * @return
	 */
	public String getSelectRequestByLecNumber() {
		select = "SELECT * FROM "+TABLA+" WHERE LC003_LEC_NUMBER = :P_LEC_NUMBER AND LC003_IS_DELETED = :P_DELETED";
		return select;
	}

	/**
	 * Metodo que devuelve la query para obtener los datos de las peticiones de un oficio
	 * @return
	 */
	public String getSelectRequestsFromOficio() {
		select = "SELECT * FROM " + TABLA + " WHERE LC003_LC002_ID = :P_OFICIO_ID AND LC003_IS_DELETED = :P_DELETED";		
		return select;
	}
	
	
	/**
	 * Metodo que devuelve la query para obtener los datos de las peticiones de un oficio que se encuentren en un estado determinado
	 * @return
	 */
	public String getSelectRequestsFromOficioByState() {
		select = "SELECT * FROM " + TABLA + " WHERE LC003_LC002_ID = :P_OFICIO_ID AND LC003_HI_STATE_ID = :P_STATE_ID AND "
				+ "LC003_CO001_ID = :P_CO001_ID AND LC003_IS_DELETED = :P_DELETED";		
		return select;
	}
	
	/**
	 * Metodo que devuelve la query para obtener el numero de peticiones de un oficio que se encuentren en un estado determinado
	 * @return
	 */
	public String getSelectCountRequestsFromOficioByState() {
		select = "SELECT COUNT(*) FROM " + TABLA + " WHERE LC003_LC002_ID = :P_OFICIO_ID AND LC003_HI_STATE_ID = :P_STATE_ID AND "
				+ "LC003_CO001_ID = :P_CO001_ID AND LC003_IS_DELETED = :P_DELETED";		
		return select;
	}
	
	/**
	 * Método para devolver la query para obtener el numero de peticiones que pertenecen a un oficio.
	 * @return
	 */
	public String getSelectCountRequestsFromOficio() {
		select = "SELECT COUNT(*) FROM " + TABLA + " WHERE LC003_LC002_ID = :LC003_LC002_ID AND LC003_IS_DELETED = :LC003_IS_DELETED";		
		return select;
	}
	
}
