package core;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.Test;


public class BBDDTestingModule { 
	
	/***PRUEBAS CONTRA LA BASE DE DATOS DE LECRIM (particionado por tabla arrastrando columnas)*/	
	public Connection initDWMSTESTING() throws SQLException{
		try{
		String url = "jdbc:oracle:oci:@172.23.5.30:1521/DWMS";
		String dbUser = "DWMS_TESTING_USER"; 
		String dbPass = "DWMS_TESTING";
		
		Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
		return conn;
		
		}catch(Exception e){
			throw e;
		}
	}	
	
	@Test
	public void selectFromDBPartitionColumn() throws SQLException{

		Connection conn = null;
		ResultSet rs = null;
		try {
			
			conn = initDWMSTESTING();
			Statement stmt = conn.createStatement();
			
			String query = " SELECT * /*+MONITOR*/ FROM LC002_OFICIOS JOIN LC003_REQUESTS ON LC003_REQUESTS.LC003_LC002_ID = LC002_OFICIOS.LC002_ID "+  
					" JOIN LC004_REQ_FILES ON LC003_REQUESTS.LC003_ID = LC004_REQ_FILES.LC004_LC003_ID "+
					" WHERE ( LC002_OFICIOS.LC002_DATE = '10/01/18' "+
					" AND LC003_REQUESTS.LC003_LC002_DATE = '10/01/18'  "+ 
					" AND LC004_REQ_FILES.LC004_LC002_DATE = '10/01/18' ) OR " +
					" ( LC002_OFICIOS.LC002_DATE = '10/03/18' "+
					" AND LC003_REQUESTS.LC003_LC002_DATE = '10/03/18' "+ 
					" AND LC004_REQ_FILES.LC004_LC002_DATE = '10/03/18' )";
//					" WHERE ( LC002_OFICIOS.LC002_DATE = '10/01/18' OR LC002_OFICIOS.LC002_DATE = '10/03/18') "+
//					" AND( LC003_REQUESTS.LC003_LC002_DATE = '10/01/18' OR LC003_REQUESTS.LC003_LC002_DATE  = '10/03/18') "+ 
//					" AND ( LC004_REQ_FILES.LC004_LC002_DATE = '10/01/18' OR LC004_REQ_FILES.LC004_LC002_DATE = '10/03/18') " 
					;
			
			/***********/
			/************/
			
			System.out.println(query);
			rs = stmt.executeQuery(query);
			
			System.out.println("Consulta realizada correctamente ");
//			while(rs.next()){
//				System.out.println(rs.getInt("numrows"));
//			}
			
			//conn.close();
		} catch (Exception e) {
			System.out.println("Se ha producido un error al lanzar la query contra la BBDD");
			//System.err.println(e.getMessage());
			e.printStackTrace();
		}finally{
			closeConnection(conn);
			closeResultset(rs);
		}
	}

	/******************------------------------------------------------------------------------------------**************/
	/*** PRUEBAS CONTRA LA BASE DE DATOS DE TESTING DESA (PARTICIONADO REFERENCIAL) */
	public Connection initLECRIM() throws SQLException{
		try{
		String url = "jdbc:oracle:oci:@172.23.5.30:1521/DWMS";
		String dbUser = "DWMS_LECRIM"; 
		String dbPass = "DWMS_LECRIM";
		
		Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
		return conn;
		
		}catch(Exception e){
			throw e;
		}
	}
	
	@Test
	public void selectFromDBReference() throws SQLException{

		Connection conn = null;
		ResultSet rs= null;
		try {			
			conn = initLECRIM();
			Statement stmt = conn.createStatement();

			String query = "SELECT * /*+MONITOR*/ FROM LC002_OFICIOS " +
					"JOIN LC003_REQUESTS ON LC003_REQUESTS.LC003_LC002_ID = LC002_OFICIOS.LC002_ID " +
					" JOIN LC004_REQ_FILES ON LC003_REQUESTS.LC003_ID = LC004_REQ_FILES.LC004_LC003_ID "+
					" WHERE LC002_OFICIOS.LC002_DATE = '10/01/18' " +
					" OR LC002_OFICIOS.LC002_DATE = '10/03/18'";
			/***********************/
			/***********************/
			
			rs = stmt.executeQuery(query);
			
			System.out.println(query);
			//rs = stmt.executeQuery("SELECT COUNT(LC003_ID) as numrows  /*+MONITOR*/  FROM LC003_REQUESTS");
			System.out.println("Consulta realizada correctamente ");
//			while(rs.next()){
//				System.out.println(rs.getInt("numrows"));
//			}
			
			//conn.close();
		} catch (Exception e) {
			System.out.println("Se ha producido un error al lanzar la query contra la BBDD");
			//System.err.println(e.getMessage());
			e.printStackTrace();
		}finally{
			closeConnection(conn);
			closeResultset(rs);
		}
	}
	

	/*cerramos el resulset*/
    public static void closeConnection(Connection conn) {
        try {
            if (null != conn) {
                conn.close();
                conn = null;
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
    }

    /*Cerramos el resulset*/
    public static void closeResultset(ResultSet rs) {
        try {
            if (null != rs) {
                rs.close();
                rs = null;
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
    }
	
	
	
}
