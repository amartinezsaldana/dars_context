import hibernateBeans.${pojo.getDeclarationName()?substring(0,pojo.getDeclarationName()?length-3)}Bean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;


