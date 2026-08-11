package managers;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import adBeans.ADTreeNodeBean;
import exceptions.RdhiManagerException;

public class CustomTreeNodeMgr extends AbstractMgr {
	/**
	 * Metodo para crear los nodos que representan las carpetas con las peticiones de CD e ILC
	 */
	public String loadFictNode(HttpServletRequest req, String userName)throws RdhiManagerException {
		String responseMgr = null;
		Vector beans = new Vector();
		
		try {
			Utiles.log.infoLog("Cargando el nodo que contendrá las peticiones de CD");
			String warrantsId = Utiles.getParameter(req, "nodeId", "0");
			
			ADTreeNodeBean aDTreeNodeBean = new ADTreeNodeBean();
			aDTreeNodeBean.setTEXT_NODE("CD");
			aDTreeNodeBean.setQTIP_NODE("CD");
			aDTreeNodeBean.setID_NODE(warrantsId);
			aDTreeNodeBean.setICON_CLS_NODE("iconCls");
			aDTreeNodeBean.setLEVEL_NODE(Integer.parseInt(Utiles.readConfig("LevelCDReq", "DwmsConfig")));
			SentRequestsTreeMgr sentRequestsTreeMgr = new SentRequestsTreeMgr();
			//Comprobamos si existen peticiones de CD
			if (sentRequestsTreeMgr.existDrRequests(req, userName)){
				aDTreeNodeBean.setHAS_CHILDS(1);
			}
			else {
				aDTreeNodeBean.setHAS_CHILDS(0);
			}
			beans.add(aDTreeNodeBean);
				
			Utiles.log.infoLog("Cargando el nodo que contendrá las peticiones de ILC");
			aDTreeNodeBean = new ADTreeNodeBean();
			aDTreeNodeBean.setTEXT_NODE("ILC");
			aDTreeNodeBean.setQTIP_NODE("ILC");
			aDTreeNodeBean.setID_NODE(warrantsId);
			aDTreeNodeBean.setICON_CLS_NODE("iconCls");
			aDTreeNodeBean.setLEVEL_NODE(Integer.parseInt(Utiles.readConfig("LevelIlcReq", "DwmsConfig")));
			Hi1RequestsTreeMgr hi1RequestsTreeMgr = new Hi1RequestsTreeMgr();
			//Comprobamos si existen peticiones de ILC
			if (hi1RequestsTreeMgr.existIlcRequests(req, userName)){
				aDTreeNodeBean.setHAS_CHILDS(1);
			}
			else {
				aDTreeNodeBean.setHAS_CHILDS(0);
			}
			beans.add(aDTreeNodeBean);
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans, beans.size());
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
}
