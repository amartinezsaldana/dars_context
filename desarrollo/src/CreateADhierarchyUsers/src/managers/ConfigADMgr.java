package managers;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.BasicAttribute;
import javax.naming.directory.BasicAttributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.ModificationItem;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.InitialLdapContext;
import javax.naming.ldap.LdapContext;

import adBeans.ADUsersBean;

import com.sun.org.apache.xml.internal.security.utils.Base64;

import tools.UtilesConfigAD;
import utilities.Utiles;
import utilities.constants.ADConstants;
import exceptions.ADException;

public class ConfigADMgr {
	private LdapContext ctx = null;
	private String searchBase = null;
	
	public ConfigADMgr(String username, String password, String[] domainName, String searchBase) throws ADException{
		//Cuando se haya inicializado el context es que ya tenemos conexion
		for (int i = 0; i < domainName.length && this.ctx == null; ++i){
			try {
				Utiles.log.infoLog("Intentando conectar con "+domainName[i]);
				getConnection(username, password, domainName[i]);
				this.searchBase = searchBase;
			} catch (NamingException e) {
				 Utiles.log.infoErrorLog("Error al conectar a " + Arrays.asList(domainName) + ": " + e.getMessage());
			}
			catch(ADException e){
	        	Utiles.logError.errorLog(this.getClass(), "Error al conectar a " + Arrays.asList(domainName), e);
	        	throw e;
	        }
	        catch(Exception e){
	        	Utiles.logError.errorLog(this.getClass(), "Error al conectar a " + Arrays.asList(domainName), e);
	        	throw new ADException(e.getMessage());
	        }
		}
	}

	//Despues de obtener la conexion se deberia realizar un close para liberar los recursos de memoria
	/**
	 * Metodo para obtener la conexion al directorio activo con el usuario y password recibido
	 * 
	 * @param username
	 * @param password
	 * @param domainName URLs en la que se encuentra el directorio activo
	 * @throws ADException
	 * @throws NamingException 
	 */
	private void getConnection(String username, String password, String domainName) throws ADException, NamingException {
		Utiles.log.infoLog("Configurando la conexión");
    	if (password!=null){
            password = password.trim();
            if (password.length()==0) password = null;
        }
 
        //bind by using the specified username/password
        Hashtable props = new Hashtable();
        props.put(Context.SECURITY_AUTHENTICATION, "simple");
        props.put(Context.SECURITY_PRINCIPAL, username);
        if (password!=null) props.put(Context.SECURITY_CREDENTIALS, password);
 
        String ldapURL = "ldap://" + domainName + "/";
        Utiles.log.debugLog("Intentamos conectarnos a la url: "+ldapURL);
        props.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
        props.put(Context.PROVIDER_URL, ldapURL);
        
        try{
        	Utiles.log.debugLog("Inicializando context");
            ctx = new InitialLdapContext(props, null);
            Utiles.log.debugLog("Context inicializado");
        }
        catch(NamingException e){
        	Utiles.logError.errorLog(this.getClass(), "Error al conectar a " + domainName, e);
        	throw e;
        }
        catch(Exception e){
        	Utiles.logError.errorLog(this.getClass(), "Error al conectar a " + domainName, e);
        	throw new ADException(e.getMessage());
        }
    }
	
//	/**
//	 * Metodo que obtiene la informacion del usuario en el direcotrio activo
//	 * 
//	 * @param userName
//	 * @return
//	 * @throws Exception
//	 */
//	public ADUsersBean getUserData(String userName, String userRol) throws Exception{
//		ADUsersBean userBean = new ADUsersBean();
//		
//		Utiles.log.debugLog("Recuperando datos del usuario "+userName);
//	    NamingEnumeration<SearchResult> answerGroups;
//		
//		try {
//			//Definimos los atributos que se van a recuperar del usuario
//	        String returnedAtts[]={ADConstants.ADSn, ADConstants.ADMemberOf, ADConstants.ADCodGrupo, ADConstants.ADDn}; 
//	
//		    Utiles.log.debugLog("Realizamos la búsqueda del usuario");
//		    // Search for objects using the filter 
//		    NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=user)(samAccountName="+userName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
//			 
//		    //Loop through the search results 
//		    if (answer.hasMoreElements()){ 
//		    	SearchResult sr = (SearchResult)answer.next(); 
//		    	Attributes attrs = sr.getAttributes(); 
//		    	Attribute memberOf = attrs.get(ADConstants.ADMemberOf);
//		    	
//		    	userBean.setUSER_NAME(userName);
//		    	userBean.setCOD_GRUPO(attrs.get(ADConstants.ADCodGrupo).get().toString());
//		    	userBean.setDN(attrs.get(ADConstants.ADDn).get().toString());
//		    	
//		    	/** Debido al añadido de la funcionalidad de seleccion de rol de usuario en el login de la aplicacion, no será necesario
//		    	 * cargar los roles de AD, pero si setear el rol recibido como parametro*/
//		    	if(null!=userRol && !userRol.isEmpty()){
//		    		userBean.setUSER_ROLE_NAME(userRol);
//		    	}
//		    	//Cargaremos el rol del AD
//		    	else{
//			    	Utiles.log.debugLog("Recuperamos el atributo memberOf");
//			    	if (memberOf != null) {// null if this user belongs to no group at
//			    		//roles = new String[memberOf.size()];
//			    		for (int i = 0; i < memberOf.size(); i++) {
//			    			Attributes atts = this.ctx.getAttributes(memberOf.get(i).toString(), new String[] { "CN" });
//			    			Attribute att = atts.get("CN");
//			    			Utiles.log.debugLog("Recuperamos la información del rol "+(String) att.get());
//			    			//Necesitamos saber si el grupo define un rol
//			    			String returnedAttsG[]={ADConstants.ADCn, ADConstants.ADIsRol}; 
//				    		answerGroups = searchAD("(&(objectClass=group)("+ADConstants.ADIsRol+"=1)(cn="+att.get()+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAttsG);
//				    		
//				    		if (answerGroups.hasMoreElements()){ 
//				    			userBean.setUSER_ROLE_NAME((String) att.get());
//				    		}
//			    		}
//			    	}
//		    	}
//		    } 
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener los datos del usuario desde AD. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener los datos del usuario desde AD. "+e.getMessage(), e);
//			throw e;
//		}
//		
//		return userBean;
//	}
//	
//	/**
//	 * Metodo que obtiene la informacion del usuario en el direcotrio activo
//	 * 
//	 * @param userName
//	 * @return
//	 * @throws Exception
//	 */
//	public ArrayList<String> getUserRoles(String userName) throws Exception{
//		ADUsersBean userBean = new ADUsersBean();
//		ArrayList<String> userRolList = new ArrayList<String>();
//		
//		Utiles.log.debugLog("Recuperando roles del usuario "+userName);
//	    NamingEnumeration<SearchResult> answerGroups;
//		
//		try {
//			//Definimos los atributos que se van a recuperar del usuario
//	        String returnedAtts[]={ADConstants.ADSn, ADConstants.ADMemberOf, ADConstants.ADCodGrupo, ADConstants.ADDn}; 
//	
//		    Utiles.log.debugLog("Realizamos la búsqueda del usuario");
//		    // Search for objects using the filter 
//		    NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=user)(samAccountName="+userName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
//			 
//		    //Loop through the search results 
//		    if (answer.hasMoreElements()){ 
//		    	SearchResult sr = (SearchResult)answer.next(); 
//		    	Attributes attrs = sr.getAttributes(); 
//		    	Attribute memberOf = attrs.get(ADConstants.ADMemberOf);
//		    	
//		    	userBean.setUSER_NAME(userName);
//		    	userBean.setCOD_GRUPO(attrs.get(ADConstants.ADCodGrupo).get().toString());
//		    	userBean.setDN(attrs.get(ADConstants.ADDn).get().toString());
//		    	
//		    	Utiles.log.debugLog("Recuperamos el atributo memberOf");
//		    	if (memberOf != null) {// null if this user belongs to no group at
//		    		//roles = new String[memberOf.size()];
//		    		for (int i = 0; i < memberOf.size(); i++) {
//		    			Attributes atts = this.ctx.getAttributes(memberOf.get(i).toString(), new String[] { "CN" });
//		    			Attribute att = atts.get("CN");
//		    			Utiles.log.debugLog("Recuperamos la información de los roles "+(String) att.get());
//		    			//Necesitamos saber si el grupo define un rol
//		    			String returnedAttsG[]={ADConstants.ADCn, ADConstants.ADIsRol}; 
//			    		answerGroups = searchAD("(&(objectClass=group)("+ADConstants.ADIsRol+"=1)(cn="+att.get()+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAttsG);
//			    		
//			    		if (answerGroups.hasMoreElements()){ 
//			    			// userRolList -> contiene la lista de los roles a los que pertenece el usuario.
//			    			userRolList.add((String) att.get());
//			    		}
//		    		}
//		    	}
//		    } 
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener los datos del usuario desde AD. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener los datos del usuario desde AD. "+e.getMessage(), e);
//			throw e;
//		}
//		
//		return userRolList;
//	}
//	
//	/**
//	 * Metodo para modificar el password del usuario por el recibido en newPWd
//	 * 
//	 * @param userName
//	 * @param newPwd
//	 * @param ctx
//	 * @return
//	 */
//	/*
//	public static boolean changePwd(String userName, String newPwd, LdapContext ctx){
//		try {
//			//set password is a ldap modfy operation
//	        ModificationItem[] mods = new ModificationItem[1];
//	
//	        //Replace the "unicdodePwd" attribute with a new value
//	        //Password must be both Unicode and a quoted string
//	        String newQuotedPassword = "\"" + newPwd + "\"";
//	        byte[] newUnicodePassword = newQuotedPassword.getBytes("UTF-16LE");
//	
//	        mods[0] = new ModificationItem(DirContext.REPLACE_ATTRIBUTE, new BasicAttribute("unicodePwd", newUnicodePassword));
//	
//	        // Perform the update
//	        ctx.modifyAttributes(userName, mods);
//	   
//	        System.out.println("Reset Password for: " + userName); 
//		} catch (UnsupportedEncodingException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (NamingException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//        
//		return true;
//	}
//	*/
//	
//	/**
//	 * Metodo que realiza una busqueda en el directorio activo con los parametros recibidos
//	 * 
//	 * @param searchFilter
//	 * @param searchBase
//	 * @param searchScope
//	 * @param searchAtts
//	 * @return
//	 * @throws ADException
//	 */
//	private NamingEnumeration<SearchResult> searchAD(String searchFilter, String searchBase, int searchScope, String[]searchAtts) throws ADException{
//		NamingEnumeration<SearchResult> answer = null;
//		
//		try {
//			Utiles.log.debugLog("Realizando búsqueda para "+searchFilter+ " desde "+searchBase);
//			SearchControls searchCtls = new SearchControls();
//			searchCtls.setReturningAttributes(searchAtts); 
//	
//		    //Specify the search scope 
//			searchCtls.setSearchScope(searchScope); 
//	
//		    //Especificamos la base de la busqueda para que busque a partir de la OU a la que pertenece el usuario
//			answer = this.ctx.search(searchBase, searchFilter, searchCtls);
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al realizar una búsqueda: "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al realizar una búsqueda: "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//		
//		return answer;
//	}
//	
//	/**
//	 * Metodo que devolvera una lista en la que se indicara si se puede realizar las acciones
//	 * Seguira el mismo orden que el de returnedAtts
//	 * 
//	 * @param roles Lista de roles del usuario
//	 * @param returnedAtts 
//	 * @return
//	 * @throws ADException
//	 */
//	public List<Integer> getUserActionsValue(String role, List<String> returnedAtts) throws ADException{
//		List<Integer> actions = new ArrayList<Integer>();
//		System.out.println("Obteniendo valores de las acciones para el role "+role);
//		
//		try {
//			String actionValue = "";
//			
//			//Recupereamos los valores de todos los grupos
//			String[] actionsArray = new String[returnedAtts.size()];
//			
//		    //Buscamos el grupo del rol para recuperar sus atributos
//			NamingEnumeration answer = searchAD("(&(objectCategory=group)(name="+role+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts.toArray(actionsArray));
//			
//			SearchResult rslt = (SearchResult) answer.next();
//            Attributes attrs = rslt.getAttributes();
//            Attribute att;
//            
//            //Creamos la lista indicando si se podra realizar la accion
//			for (int i = 0; i < actionsArray.length; ++i){
//	            att = attrs.get(actionsArray[i]);
//	            actionValue = (String) att.get();
//	            actions.add(i, Integer.parseInt(actionValue));    
//			}
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener las acciones que puede realizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener las acciones que puede realizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//	    
//		return actions;
//	}
//	 
//	 /**
//	 * Metodo para recuperar las ous hijas de la ou recibida como parametro y del nivel indicado en ouLevel
//	 * 
//	 * @param ou
//	 * @throws ADException 
//	 * @throws NamingException 
//	 */
//	public List<String> getVisibleListGroups(String userOU, int ouLevel) throws ADException{
//		List<String> groupList = new ArrayList<String>();
//		System.out.println("Obteniendo la lista de grupos visibles por el usuario para la OU "+userOU);
//		
//		try {
//			String returnedAtts[]={ADConstants.ADDn}; 
//			NamingEnumeration<SearchResult> answer = searchAD("(&(objectclass=organizationalUnit)(ADNivelOU="+ouLevel+"))", userOU, SearchControls.SUBTREE_SCOPE, returnedAtts);
//
//		    //Loop through the search results 
//			while (answer.hasMoreElements()){ 
//		       SearchResult sr = (SearchResult)answer.next(); 
//	
//		       Attributes attrs = sr.getAttributes(); 
//		       groupList.add((String)attrs.get(ADConstants.ADDn).get());
//		    }
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//		
//		return groupList;
//	 }
//	
//	public String getUserOU(String userName) throws ADException{
//		String userOU = "";
//		System.out.println("Obteniendo la OU del usuario "+userName);
//		
//		try {
//			//Definimos los atributos que se van a recuperar del usuario
//	        String returnedAtts[]={ADConstants.ADDn}; 
//	
//		    System.out.println("Realizamos la búsqueda del usuario");
//		    // Search for objects using the filter 
//			NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=user)(samAccountName="+userName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
//			
//			//Loop through the search results 
//			while (answer.hasMoreElements()){ 
//		       SearchResult sr = (SearchResult)answer.next(); 
//	
//		       Attributes attrs = sr.getAttributes(); 
//		       userOU = (String)attrs.get(ADConstants.ADDn).get();
//		       //Nos quedamos con la parte de la OU
//		       userOU = userOU.substring(userOU.indexOf(",")+1, userOU.length());
//		    }
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//		
//		return userOU;
//	}
//	
//	public boolean elementHasChilds(String elementName, int level) throws ADException{
//		boolean hasChilds = false;
//		String searchFilter = "";
//		
//		System.out.println("Comprobando si la OU ("+elementName+") tiene hijos");
//		
//		try {
//			//TODO Comprobar en base de datos
//			if (Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig")) == (level+1)){
//				return true;
//			}
//			
//			String returnedAtts[]={ADConstants.ADDn}; 
//			NamingEnumeration<SearchResult> answer = searchAD("(|(objectclass=user)(objectclass=organizationalUnit))", elementName, SearchControls.SUBTREE_SCOPE, returnedAtts);
//
//		    //Loop through the search results 
//			while (answer.hasMoreElements() && !hasChilds){
//				SearchResult sr = (SearchResult)answer.next(); 
//				
//				Attributes attrs = sr.getAttributes();
//				if (!elementName.equals((String)attrs.get(ADConstants.ADDn).get())){
//					System.out.println("La OU tiene hijos");
//					hasChilds = true;
//				}
//		    }
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//		
//		return hasChilds;
//	}
//	
//	//Obtenemos las ous de los usuarios que cumplen el filtro del arbol
//	//Filtrado
//	private List<String> getUsersOusFiltered(String oUDnName, String[] searchAtts, String filtro) throws ADException, NamingException{
//		String dn = "";
//		List<String> listOus = new ArrayList<String>();
//		String searchFilter = "(&(objectclass=user)(name=*"+filtro+"*))";
//		NamingEnumeration<SearchResult> answer = searchAD(searchFilter, oUDnName, SearchControls.SUBTREE_SCOPE, searchAtts);
//		
//		//Loop through the search results 
//		while (answer.hasMoreElements()){ 
//			SearchResult sr = (SearchResult)answer.next(); 
//
//			Attributes attrs = sr.getAttributes(); 
//			dn = (String)attrs.get(ADConstants.ADDn).get();
//			listOus.add(dn);
//		}
//		
//		return listOus;
//	}
//	
//	//metodo para filtrado
//	//TODO
//	private void getOusFromUsersDn(List<String> listDns, String oUDnName, int ouLevel, String[] searchAtts) throws ADException{
//		String[] partesDn;
//		String ouName, searchFilter;
//		
//		for (int i = 0; i < listDns.size(); ++i){
//			partesDn = listDns.get(i).split(",OU=");
//			ouName = partesDn[partesDn.length - (ouLevel+1)];
//			searchFilter = "(&(objectclass=organizationalUnit)(name="+ouName+"))";
//			searchAD(searchFilter, oUDnName, SearchControls.OBJECT_SCOPE, searchAtts);
//			//TODO anadir a un vector de orgUnits
//		}
//	}
//	
//	private NamingEnumeration<SearchResult> loadOus(String oUDnName, int searchScope, int ouLevel, String[] searchAtts) throws ADException{
//		String searchFilter = "";
//		
//		if (searchScope == SearchControls.OBJECT_SCOPE){
//			searchFilter = "(&(objectclass=organizationalUnit))";
//		}
//		else{
//			searchFilter = "(&(objectclass=organizationalUnit)("+ADConstants.ADNivelOU+"="+(ouLevel+1)+"))";
//		}
//		
//		return searchAD(searchFilter, oUDnName, searchScope, searchAtts);
//	}
//	
//	//Filtrado
//	private NamingEnumeration<SearchResult> loadFilteredOUs(String oUDnName, int searchScope, int ouLevel, String[] searchAtts, String filtro) throws ADException{
//		String searchFilter = "";
//		NamingEnumeration<SearchResult> answer = null;
//		
//		if (searchScope == SearchControls.OBJECT_SCOPE){
//			//Buscar en todo el arbol, debajo mia, si existe un usuario o una ou q coincida con el filtro
//			searchFilter = "(|(&(objectClass=user)(name=*"+filtro+"*))(&(objectClass=organizationalUnit)(name=*"+filtro+"*)))";
//			answer = searchAD(searchFilter, oUDnName, SearchControls.SUBTREE_SCOPE, searchAtts);
//			if (answer.hasMoreElements()){
//				//Si exise algo cargo la ou
//				answer = searchAD(searchFilter, oUDnName, searchScope, searchAtts);
//			}
//		}
//		else{
//			//buscar las ous q coincidan con el filtro
//			searchFilter = "(&(objectclass=organizationalUnit)("+ADConstants.ADNivelOU+"="+(ouLevel+1)+")(name=*"+filtro+"*))";
//			answer = searchAD(searchFilter, oUDnName, searchScope, searchAtts);
//			//+
//			//buscar las ous de los usuarios q coinciden con el filtro para un nivel = level+1
//		}
//		
//		return answer;
//	}
//	
//	public Vector<ADOrgUnitBean> getOUs(String oUDnName, int searchScope, int level, String filtro) throws ADException{
//		Vector<ADOrgUnitBean> ouList = new Vector<ADOrgUnitBean>();
//		ADOrgUnitBean adOrgUnitBean = null;
//		NamingEnumeration<SearchResult> answer;
//		
//		System.out.println("Obteniendo las OU hijas de "+oUDnName);
//		
//		try {
//			String returnedAtts[]={ADConstants.ADName, ADConstants.ADNivelOU, ADConstants.ADDn}; 
//			
//			if (null != filtro && !filtro.isEmpty()){
//				answer = loadFilteredOUs(oUDnName, searchScope, level, returnedAtts, filtro);
//			}
//			else{
//				answer = loadOus(oUDnName, searchScope, level, returnedAtts);
//				//loadOus de los usuarios
//			}
//	
//		    //Loop through the search results
//			System.out.println("Creando vector de OUs");
//			while (answer.hasMoreElements()){ 
//				SearchResult sr = (SearchResult)answer.next(); 
//				
//				adOrgUnitBean = new ADOrgUnitBean();
//				Attributes attrs = sr.getAttributes();
//				
//				Utiles.log.debugLog("Cargando datos de la OU "+(String)attrs.get(ADConstants.ADDn).get());
//				
//				adOrgUnitBean.setOU_NAME((String)attrs.get(ADConstants.ADName).get());
//				adOrgUnitBean.setDN_NAME((String)attrs.get(ADConstants.ADDn).get());
//				adOrgUnitBean.setOU_LEVEL(Integer.parseInt((String)attrs.get(ADConstants.ADNivelOU).get()));
//				adOrgUnitBean.setOU_HAS_CHILDS(elementHasChilds((String)attrs.get(ADConstants.ADDn).get(), level));
//				
//				ouList.add(adOrgUnitBean);
//		    }
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//		
//		return ouList;
//	}
//	
//	public String getOuDnName(String ouName) throws ADException{
//		String dn = "";
//		
//		System.out.println("Obteniendo distinguishedName de la OU");
//		try {
//			//Definimos los atributos que se van a recuperar del usuario
//	        String returnedAtts[]={ADConstants.ADDn}; 
//			NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=organizationalUnit)(name="+ouName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
//			
//			//Loop through the search results 
//			while (answer.hasMoreElements()){ 
//		       SearchResult sr = (SearchResult)answer.next(); 
//	
//		       Attributes attrs = sr.getAttributes(); 
//		       dn = (String)attrs.get(ADConstants.ADDn).get();
//		    }
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener DN de la OU. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener DN de la OU. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//		
//		return dn;
//	}
//	
//	/*public Vector<ADUsersBean> loadUsersFromOU(String ouName, String searchBase, String filtro) throws ADException{
//		Vector<ADUsersBean> usuarios = new Vector<ADUsersBean>();
//		ADUsersBean userBean = null;
//		
//		try{
//			String returnedAtts[]={"cn"}; 
//	
//		    //specify the LDAP search filter
//			String searchFilter = "";
//			if (null != filtro && !filtro.isEmpty()){
//				searchFilter = "(&(objectclass=user)(ADCodGrupo="+ouName+")(name=*"+filtro+"*))";
//			}
//			else{
//				searchFilter = "(&(objectclass=user)(ADCodGrupo="+ouName+"))";
//			}
//			      
//			NamingEnumeration<SearchResult> answer = searchAD(searchFilter,searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
//	
//		    //Loop through the search results 
//			while (answer.hasMoreElements()){
//				userBean = new ADUsersBean();
//				SearchResult sr = (SearchResult)answer.next(); 
//				
//				Attributes attrs = sr.getAttributes(); 
//				userBean.setUSER_NAME(attrs.get("cn").get().toString());
//				usuarios.add(userBean);
//		    }
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//		
//		return usuarios;
//	}*/
//	
//	public Vector<ADUsersBean> loadUsersFromOU(String searchBase, String userName, String filtro) throws ADException{
//		Vector<ADUsersBean> usuarios = new Vector<ADUsersBean>();
//		ADUsersBean userBean = null;
//		
//		System.out.println("Obtenemos los usuarios de la OU: "+searchBase);
//		
//		try{
//			String returnedAtts[]={ADConstants.ADCn}; 
//	
//		    //specify the LDAP search filter
//			String searchFilter = "";
//			int levelScope = SearchControls.ONELEVEL_SCOPE;
//			if (null != filtro && !filtro.isEmpty()){
//				searchFilter = "(&(objectclass=user)(!(cn="+userName+"))(name=*"+filtro+"*))";
//				//Buscamos en todo el arbol
//				levelScope = SearchControls.SUBTREE_SCOPE;
//			}
//			else{
//				searchFilter = "(&(objectclass=user)(!(cn="+userName+")))";
//			}
//			      
//			NamingEnumeration<SearchResult> answer = searchAD(searchFilter,searchBase, levelScope, returnedAtts);
//	
//		    //Loop through the search results 
//			System.out.println("Obteniendo información de los usuarios recuperados");
//			while (answer.hasMoreElements()){
//				userBean = new ADUsersBean();
//				SearchResult sr = (SearchResult)answer.next(); 
//				
//				Attributes attrs = sr.getAttributes(); 
//				//userBean.setUSER_NAME(attrs.get("cn").get().toString());
//				//userBean = getUserData(attrs.get(ADConstants.ADCn).get().toString());
//				userBean = getUserData(attrs.get(ADConstants.ADCn).get().toString(), "");
//				usuarios.add(userBean);
//		    }
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//		
//		return usuarios;
//	}
//	
//	/**
//	 * Metodo para obtener el leaId a partir del grupo del usuario
//	 * 
//	 * @param dnCodGrupo
//	 * @return
//	 * @throws ADException
//	 */
//	public String getLeaFromUserGroup(String dnCodGrupo) throws ADException{
//		String leaName = "";
//		
//		System.out.println("Obteniendo leaId de "+dnCodGrupo);
//		try {
//			//Definimos los atributos que se van a recuperar del usuario
//	        String returnedAtts[]={ADConstants.ADLeaIdOU}; 
//			NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=organizationalUnit))", dnCodGrupo, SearchControls.OBJECT_SCOPE, returnedAtts);
//			
//			//Loop through the search results 
//			while (answer.hasMoreElements()){ 
//		       SearchResult sr = (SearchResult)answer.next(); 
//	
//		       Attributes attrs = sr.getAttributes(); 
//		       leaName = (String)attrs.get(ADConstants.ADLeaIdOU).get();
//		    }
//		} catch (NamingException e) {
//			System.out.println(this.getClass(), "Error al obtener leaId de la OU. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		} catch (Exception e) {
//			System.out.println(this.getClass(), "Error al obtener leaId de la OU. "+e.getMessage(), e);
//			throw new ADException(e.getMessage());
//		}
//		
//		return leaName;
//	}
	
	/**
	 * Metodo para cerrar la conexion con el AD
	 * 
	 * @throws ADException
	 */
	public void close() throws ADException{
		try {
			this.ctx.close();
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al cerrar la conexión. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al cerrar la conexión. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
	}
	
	/**
	 * Método que inserta una OU
	 * 
	 * @param ouName
	 * @param parentOuDN
	 * @param ouLevel
	 * @param aDLeaIdOU
	 * @return
	 * @throws Exception
	 */
	public String addOU(String ouName, String parentOuDN, int ouLevel, String aDLeaIdOU) throws Exception{
		
		Utiles.log.debugLog("Insertando nueva OU: "+ouName);
				
		// Create a container set of attributes
        Attributes containerForOU = new BasicAttributes();

        // Create the objectclass to add
        Attribute objClasses = new BasicAttribute("objectClass");
        objClasses.add("top");
        objClasses.add("organizationalUnit");

        // Assign the username, first name, and last name
        Utiles.log.debugLog("Asignamos el nivel");
        Attribute aDNivelOU = new BasicAttribute("ADNivelOU", String.valueOf(ouLevel));
            
        containerForOU.put(objClasses);
        containerForOU.put(aDNivelOU);
        
        if(aDLeaIdOU != null){
        	Utiles.log.debugLog("Asignamos el leaId");
        	Attribute aDLeaIdOu = new BasicAttribute("ADLeaIdOU", aDLeaIdOU);
        	containerForOU.put(aDLeaIdOu);
        }
        
        // Create the entry
        try {
        	String ouDN = getOuDN(ouName, parentOuDN);
            ctx.createSubcontext(ouDN, containerForOU);
            Utiles.log.debugLog("OU añadida OK con DN = "+ouDN);
            
            return ouDN;
        } catch (Exception e) {
        	Utiles.logError.errorLog(this.getClass(), "Error al crear la OU. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
        }
	}
	
	/**
	 * Método que inserta un usuario en el Directorio Activo,
	 * con todos nuestros atributos configurados
	 * 
	 * @param userName
	 * @param parentDN
	 * @return
	 * @throws Exception
	 */
	public String addUser(String userName, String parentDN, String pass) throws Exception{
		
		Utiles.log.debugLog("Insertando nuevo usuario: "+userName);
				
		// Create a container set of attributes
        Attributes containerForUser = new BasicAttributes();

        // Create the objectclass to add
        Attribute objClasses = new BasicAttribute("objectClass");
        objClasses.add("top");
        objClasses.add("person");
        objClasses.add("organizationalPerson");
        objClasses.add("user");

        // Assign the username, first name, and last name
        String cnValue = userName;
        Attribute cn = new BasicAttribute("cn", cnValue);
        Attribute sAMAccountName = new BasicAttribute("sAMAccountName", userName);
        Attribute givenName = new BasicAttribute("givenName", userName);
        Attribute aDCodGrupo = new BasicAttribute("aDCodGrupo", parentDN);
        Attribute aDCodGrupoList = new BasicAttribute("aDCodGrupoList",parentDN);
        
//        int UF_ACCOUNTDISABLE = 0x0002;
        int UF_PASSWD_NOTREQD = 0x0020;
//        int UF_PASSWD_CANT_CHANGE = 0x0040;
        int UF_NORMAL_ACCOUNT = 0x0200;
        int UF_DONT_EXPIRE_PASSWD = 0x10000;
//        int UF_PASSWORD_EXPIRED = 0x800000;
        
        // Add these to the container
        containerForUser.put(objClasses);
        containerForUser.put(sAMAccountName);
        containerForUser.put(cn);
        containerForUser.put(givenName);
        containerForUser.put(aDCodGrupo);
        containerForUser.put(aDCodGrupoList);

        // Create the entry
        try {
        	String userDN = getUserDN(cnValue, parentDN);
            ctx.createSubcontext(userDN, containerForUser);
            
            String args = userDN.replace(",", "###") + " " + pass;
            Utiles.log.infoLog("args="+args);
            String scriptPath = UtilesConfigAD.readConfig("script_path");
            Utiles.log.debugLog("Ejecutamos powershell "+scriptPath+" "+args);
            //UtilesConfigAD.executePowershell(scriptPath, args);
            String filePath = UtilesConfigAD.readConfig("command_file_path");
            String command = "powershell.exe  \""+scriptPath+"\" "+args;
            UtilesConfigAD.writeCommandInFile(filePath, command);
            //Modificar userAccountControl
            Utiles.log.debugLog("Ejecutado ok");
            
          //set password is a ldap modfy operation
	        ModificationItem[] mods = new ModificationItem[1];
	
	        Utiles.log.debugLog("Modificando userAccountControl");
	        mods[0] = new ModificationItem(DirContext.REPLACE_ATTRIBUTE, new BasicAttribute("userAccountControl",Integer.toString(UF_NORMAL_ACCOUNT + UF_PASSWD_NOTREQD)));
	
	        // Perform the update
	        ctx.modifyAttributes(userDN, mods);
            
	        Utiles.log.debugLog("Modificado ok");
            return userDN;
        } catch (Exception e) {
        	Utiles.logError.errorLog(this.getClass(), "Error al crear el usuario " +userName+". "+e.getMessage(), e);
			throw new ADException(e.getMessage());
        }
	}
	
/**
 * Metodo que añade un usuario a la propiedad "member" de un grupo 
 * 
 * @param userDN
 * @param roleName
 * @return
 * @throws Exception
 * 
 * NOTA: No se añade el grupo a la propiedas "memberOf" del usuario, sino que 
 * se añade el usuario a la propiedad "member" del grupo
 * 
 * fuente: http://stackoverflow.com/questions/21147625/java-ldap-add-group-to-user-issue-error-code-53-will-not-perform
 * 
 */
	public boolean addUserToArole(String userDN, String roleName) throws Exception{
		
		Utiles.log.debugLog("Añadiendo el usuario: "+userDN+" al Rol: "+roleName);
		String domainBase = UtilesConfigAD.readConfig("ldap_search_base");
				
		// Create a container set of attributes
        Attributes containerForRole = new BasicAttributes();

        // Create the entry
        try {
            Attribute member = new BasicAttribute("member", userDN);
            containerForRole.put(member);
            ctx.modifyAttributes("CN="+roleName+",OU=Roles,"+domainBase, LdapContext.ADD_ATTRIBUTE, containerForRole); 
            return true;
        } catch (Exception e) {
        	Utiles.logError.errorLog(this.getClass(), "Error al asignar el role al usuario "+userDN+". "+e.getMessage(), e);
            return false;
        }
	}
	
	/**
	 * Método que nos forma el distinguishedName del usuario que vamos a insertar
	 * 
	 * @param aUsername
	 * @param parentDN
	 * 
	 * @return
	 */
	private static String getUserDN(String aUsername, String parentDN) {
		String distinguishedName = "CN=" + aUsername + ","+parentDN;
		Utiles.log.debugLog(distinguishedName);
        return distinguishedName;
    }
	
	/**
	 * Método que devuelve el DN de una OU.
	 * 
	 * Si es una OU de nivel 1, el @param parentOuDn deberá ser "DC=dars,DC=es"
	 * 
	 * @param oUname
	 * @param parentOuDn
	 * @return
	 */
	private static String getOuDN(String oUname, String parentOuDn) {
		String oUdistinguishedName = "OU=" + oUname +"," + parentOuDn;
		Utiles.log.debugLog(oUdistinguishedName);
        return oUdistinguishedName;
    }
	
	/**
	 * Metodo para modificar el password de un usuario
	 * 
	 * Pendiente de probar
	 * 
	 * @param userName
	 * @param newPwd
	 * @return
	 */
	public boolean changePwd(String userName, String newPwd){
		try {
			//set password is a ldap modfy operation
	        ModificationItem[] mods = new ModificationItem[1];
	
	        //Replace the "unicdodePwd" attribute with a new value
	        //Password must be both Unicode and a quoted string
	        String newQuotedPassword = "\"" + newPwd + "\"";
	        byte[] newUnicodePassword = newQuotedPassword.getBytes("UTF-16LE");
	
	        mods[0] = new ModificationItem(DirContext.REPLACE_ATTRIBUTE, new BasicAttribute("unicodePwd", newUnicodePassword));
	
	        // Perform the update
	        this.ctx.modifyAttributes(userName, mods);
	   
	        System.out.println("Reset Password for: " + userName); 
		} catch (UnsupportedEncodingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al cambiar el password del usuario. "+e.getMessage(), e);
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al cambiar el password del usuario. "+e.getMessage(), e);
		}
        
		return true;
	}
	
	/**
	 * Metodo para modificar la OU del usuario (cambiarlo de grupo al que pertenece)
	 * 
	 * @param oldName Distinguished Name antiguo
	 * @param newName Distinguished Name nuevo
	 */
	public void moveUser(String oldName, String newName){
		try {
			this.ctx.rename(oldName, newName);
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al cambiar la OU del usuario. "+e.getMessage(), e);
		}
	}
	
//	/**
//	 * Método que nos forma el aDCodGrupo del usuario que vamos a insertar
//	 * 
//	 * @param grupoOU
//	 * @param superGrupoOU
//	 * @param rootOU
//	 * @param domainRoot
//	 * @return
//	 */
//	private static String getUserAdCodGrupo(String grupoOU, String superGrupoOU, String rootOU, String domainRoot) {
//		String aDCodGrupo = "OU=" + grupoOU + ",OU=" + superGrupoOU +",OU=" +rootOU+"," + domainRoot;
//		System.out.println(aDCodGrupo);
//        return aDCodGrupo;
//    }
	
	
	/*****************************************/

	private NamingEnumeration<SearchResult> searchAD(String searchFilter, String searchBase, int searchScope, String[]searchAtts) throws ADException{
		NamingEnumeration<SearchResult> answer = null;
		
		try {
			Utiles.log.debugLog("Realizando búsqueda para "+searchFilter+ " desde "+searchBase);
			SearchControls searchCtls = new SearchControls();
			searchCtls.setReturningAttributes(searchAtts); 
	
		    //Specify the search scope 
			searchCtls.setSearchScope(searchScope); 
	
		    //Especificamos la base de la busqueda para que busque a partir de la OU a la que pertenece el usuario
			answer = this.ctx.search(searchBase, searchFilter, searchCtls);
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al realizar una búsqueda: "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al realizar una búsqueda: "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return answer;
	}
	
	
	public List<String> getVisibleListGroups(String userOU, int ouLevel) throws ADException{
		List<String> groupList = new ArrayList<String>();
		Utiles.log.infoLog("Obteniendo la lista de grupos visibles por el usuario para la OU "+userOU);
		try {
			String returnedAtts[]={ADConstants.ADDn}; 
			NamingEnumeration<SearchResult> answer = searchAD("(&(objectclass=organizationalUnit)(ADNivelOU="+ouLevel+"))", userOU, SearchControls.SUBTREE_SCOPE, returnedAtts);

		    //Loop through the search results 
			while (answer.hasMoreElements()){ 
		       SearchResult sr = (SearchResult)answer.next(); 
	
		       Attributes attrs = sr.getAttributes(); 
		       groupList.add((String)attrs.get(ADConstants.ADDn).get());
		    }
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return groupList;
	 }
	
	
	public ADUsersBean getUserData(String userName, String userRol) throws Exception{
		ADUsersBean userBean = new ADUsersBean();
		
		Utiles.log.debugLog("Recuperando datos del usuario "+userName);
	    NamingEnumeration<SearchResult> answerGroups;
		
		try {
			//Definimos los atributos que se van a recuperar del usuario
	        String returnedAtts[]={ADConstants.ADMemberOf, ADConstants.ADDn, ADConstants.ADCodGrupo, ADConstants.ADCodGrupoList}; 
	
		    Utiles.log.debugLog("Realizamos la búsqueda del usuario");
		    // Search for objects using the filter 
		    NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=user)(samAccountName="+userName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
			 
		    //Loop through the search results 
		    if (answer.hasMoreElements()){ 
		    	SearchResult sr = (SearchResult)answer.next(); 
		    	Attributes attrs = sr.getAttributes(); 
		    	Attribute memberOf = attrs.get(ADConstants.ADMemberOf);
		    	
		    	userBean.setUSER_NAME(userName);
		    	userBean.setCOD_GRUPO(attrs.get(ADConstants.ADCodGrupo).get().toString());
		    	userBean.setDN(attrs.get(ADConstants.ADDn).get().toString());
		    	
		    	Utiles.log.debugLog("Recuperamos la lista de codigos de grupo");
		    	//TODO Deberia de estar definido este campo SIEMPRE en el futuro, de momento dejamos la condicion hasta que este preparado el AD.
		    	if(attrs.get(ADConstants.ADCodGrupoList) != null) {
			    	
			    	String listaCodGrupo = "";
			    	for(int i = 0 ; i< attrs.get(ADConstants.ADCodGrupoList).size(); i++) {
			    		listaCodGrupo = listaCodGrupo.concat("\""+attrs.get(ADConstants.ADCodGrupoList).get(i)+"\",");
			    	}
			    	userBean.setCOD_GRUPO_LIST(listaCodGrupo.substring(0, listaCodGrupo.length()-1));
		    	}
		    	/** Debido al añadido de la funcionalidad de seleccion de rol de usuario en el login de la aplicacion, no será necesario
		    	 * cargar los roles de AD, pero si setear el rol recibido como parametro*/
		    	if(null!=userRol && !userRol.isEmpty()){
		    		userBean.setUSER_ROLE_NAME(userRol);
		    	}
		    	//Cargaremos el rol del AD
		    	else{
			    	Utiles.log.debugLog("Recuperamos el atributo memberOf");
			    	if (memberOf != null) {// null if this user belongs to no group at
			    		//roles = new String[memberOf.size()];
			    		for (int i = 0; i < memberOf.size(); i++) {
			    			Attributes atts = this.ctx.getAttributes(memberOf.get(i).toString(), new String[] { "CN" });
			    			Attribute att = atts.get("CN");
			    			Utiles.log.debugLog("Recuperamos la información del rol "+(String) att.get());
			    			//Necesitamos saber si el grupo define un rol
			    			String returnedAttsG[]={ADConstants.ADCn, ADConstants.ADIsRol}; 
				    		answerGroups = searchAD("(&(objectClass=group)("+ADConstants.ADIsRol+"=1)(cn="+att.get()+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAttsG);
				    		
				    		if (answerGroups.hasMoreElements()){ 
				    			userBean.setUSER_ROLE_NAME((String) att.get());
				    		}
			    		}
			    	}
		    	}
		    } 
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los datos del usuario desde AD. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los datos del usuario desde AD. "+e.getMessage(), e);
			throw e;
		}
		
		return userBean;
	}
}
