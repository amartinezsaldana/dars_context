package test.mbeans;

import java.util.Calendar;
import java.util.Date;

import javax.naming.InitialContext;

import generatedClasses.RetainedDataMessage;
import hibernateLecDaos.Lc003RequestsDAO;
import managers.xml.LecXmlGenerationMgr;
import utilities.Utiles;

public class SystemConfig implements SystemConfigMBean {

	private final InitialContext envContext;

	public SystemConfig(final InitialContext envContext) {
		this.envContext = envContext;
		System.out.println("new hello " + envContext);
	}

	////////// TEST

	// public String generateXmlFromId(int dbId) {
	// String fileData = "Leeerooooyyy Jennnkiinsss";
	// try {
	// Files.write(Paths.get("E:||fichero.txt"), fileData.getBytes());
	// } catch (IOException e) {
	// // TODO Auto-generated catch block
	// e.printStackTrace();
	// }
	// File pruebaFichero = new File("E:/fichero.txt");
	// try {
	// pruebaFichero.createNewFile();
	// } catch (IOException e) {
	// // TODO Auto-generated catch block
	// e.printStackTrace();
	// }
	// System.out.println("se ha ejecutado do config manualmente");
	// try {
	// LecRequestGenTest_26102018 lecGeneration = new LecRequestGenTest_26102018();
	// String fileName = lecGeneration.generateXMLFromDB();
	// return "generado el fichero XML:"+ fileName;
	// }catch(Exception e) {
	// return e.getMessage();
	// }
	//////////////
	@Override
	public String generateXmlFromId(int dbId) {

		String fileName = "ERROR";
		try {
			// https://stackoverflow.com/questions/20447002/jndi-context-initialization-fails-in-tomcat-when-connecting-via-jmx
			// https://stackoverflow.com/questions/7571160/custom-mbean-in-tomcat-cannot-find-javaurlcontextfactory-when-creating-initial
			// https://stackoverflow.com/questions/24941829/how-to-create-jndi-context-in-spring-boot-with-embedded-tomcat-container
			// ClassLoader origLoader = Thread.currentThread().getContextClassLoader();
			// Thread.currentThread().setContextClassLoader(this.getClass().getClassLoader());
			// InitialContext ctx = new InitialContext();
			// Object obj = ctx.lookup("java:comp/env/jdbc/DataSourceRDHI");
			// Thread.currentThread().setContextClassLoader(origLoader);

			// TEST FCG
			// Object obj = envContext.lookup("java:comp/env/jdbc/DataSourceRDHI");

			ClassLoader origLoader = Thread.currentThread().getContextClassLoader();
			Thread.currentThread().setContextClassLoader(this.getClass().getClassLoader());
			InitialContext ctx = new InitialContext();
			Object obj = ctx.lookup("java:comp/env/jdbc/DataSourceRDHI");
			Thread.currentThread().setContextClassLoader(origLoader);

			Lc003RequestsDAO lecReqDao = new Lc003RequestsDAO();

			String outFilePath = "E:/SIGMA/RUTAS/LECRIM/lecGenerationMBEAN/";
			// String inFilePath = "E:/SIGMA/RUTAS/LECRIM/lecReception/";
			LecXmlGenerationMgr lecXmlMgr = new LecXmlGenerationMgr();
			// String fileName = "";
			RetainedDataMessage retDataMsg = new RetainedDataMessage();
			try {
				LecXmlGenerationMgr lecMgr = new LecXmlGenerationMgr();
				retDataMsg = lecMgr.mapJaxBDataFromDB(39811);

				Calendar todayCalendar = Calendar.getInstance();
				Date date = todayCalendar.getTime();
				String dateToSec = Utiles.formatDateToSecLec(date);

				fileName = retDataMsg.getRetainedDataHeader().getRequestID().getRequestNumber() + "_" + dateToSec + "_"
						+ "rqmsg" + ".xml";
				String filePath = outFilePath;

				lecXmlMgr.generateXmlOnPath(retDataMsg, fileName, filePath);
				// return fileName;
			} catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;

		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}

}
