package managers;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Vector;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.BasicAttribute;
import javax.naming.directory.DirContext;
import javax.naming.directory.ModificationItem;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.InitialLdapContext;
import javax.naming.ldap.LdapContext;

import utilities.Utiles;
import utilities.constants.ADConstants;
import adBeans.ADOrgUnitBean;
import adBeans.ADUsersBean;
import exceptions.ADException;

public class ADMgr {
	private LdapContext ctx = null;
	private String searchBase = null;
	
	public ADMgr(String username, String password, String[] domainName, String searchBase) throws ADException{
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
	 * @throws Exception 
	 * @throws URISyntaxException 
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	@SuppressWarnings("unchecked")
	private void getConnection(String username, String password, String domainName) throws FileNotFoundException, IOException, URISyntaxException, Exception {
		Utiles.log.infoLog("Configurando la conexión");
    	if (password!=null){
            password = password.trim();
            if (password.length()==0) password = null;
        }
 
        //bind by using the specified username/password
        @SuppressWarnings("rawtypes")
		Hashtable props = new Hashtable();
        props.put(Context.SECURITY_AUTHENTICATION, "simple");
        props.put(Context.SECURITY_PRINCIPAL, username);
        props.put(Context.SECURITY_PROTOCOL,"ssl");
        if (password!=null) props.put(Context.SECURITY_CREDENTIALS, password);
        
        String keystore = Utiles.readConfig("ADcerts", "DwmsConfig");

        System.setProperty("javax.net.ssl.trustStore", keystore);
 
        String ldapURL = "ldaps://" + domainName + "/";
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
	
	/**
	 * Metodo que obtiene la informacion del usuario en el directorio activo
	 * 
	 * @param userName
	 * @return
	 * @throws Exception
	 */
	public ADUsersBean getUserData(String userName, String userRol) throws Exception{
		ADUsersBean userBean = new ADUsersBean();
		
		Utiles.log.debugLog("Recuperando datos del usuario "+userName);
	    NamingEnumeration<SearchResult> answerGroups;
		
		try {
			//Definimos los atributos que se van a recuperar del usuario
			String returnedAtts[]={ADConstants.ADMemberOf, ADConstants.ADDn, ADConstants.ADCodGrupo, ADConstants.ADCodGrupoList, ADConstants.sAMAccountName};
	
		    Utiles.log.debugLog("Realizamos la búsqueda del usuario");
		    // Search for objects using the filter 
		    NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=user)(samAccountName="+userName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
			
		    //Loop through the search results 
		    if (answer.hasMoreElements()){ 
		    	SearchResult sr = (SearchResult)answer.next(); 
		    	Attributes attrs = sr.getAttributes(); 
		    	Attribute memberOf = attrs.get(ADConstants.ADMemberOf);
		    	
		    	userBean.setUSER_NAME(attrs.get(ADConstants.sAMAccountName).get().toString());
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
	
	/**
	 * Metodo que obtiene la informacion del usuario en el direcotrio activo
	 * sin pasar 
	 * @param userName
	 * @return
	 * @throws Exception
	 */
	public ADUsersBean getUserDataToChangePwd(String userName) throws Exception{
		ADUsersBean userBean = new ADUsersBean();
		
		Utiles.log.debugLog("Recuperando datos del usuario "+userName);
		
		try {
			//Definimos los atributos que se van a recuperar del usuario
	        String returnedAtts[]={ADConstants.ADDn}; 
	
		    Utiles.log.debugLog("Realizamos la búsqueda del usuario");
		    // Search for objects using the filter 
		    NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=user)(samAccountName="+userName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
			 
		    //Loop through the search results 
		    if (answer.hasMoreElements()){ 
		    	SearchResult sr = (SearchResult)answer.next(); 
		    	Attributes attrs = sr.getAttributes(); 
		    	
		    	userBean.setUSER_NAME(userName);
		    	userBean.setDN(attrs.get(ADConstants.ADDn).get().toString());
		    	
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
	
	/**
	 * Metodo que obtiene la informacion del usuario en el directorio activo
	 * 
	 * @param userName
	 * @return
	 * @throws Exception
	 */
	public ArrayList<String> getUserRoles(String userName) throws Exception{
		ArrayList<String> userRolList = new ArrayList<String>();
		
		Utiles.log.debugLog("Recuperando roles del usuario "+userName);
	    NamingEnumeration<SearchResult> answerGroups;
		
		try {
			//Definimos los atributos que se van a recuperar del usuario
	        String returnedAtts[]={ADConstants.ADMemberOf}; 
	
		    Utiles.log.debugLog("Realizamos la búsqueda del usuario");
		    // Search for objects using the filter 
		    NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=user)(samAccountName="+userName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
			 
		    //Loop through the search results 
		    if (answer.hasMoreElements()){ 
		    	SearchResult sr = (SearchResult)answer.next(); 
		    	Attributes attrs = sr.getAttributes(); 
		    	Attribute memberOf = attrs.get(ADConstants.ADMemberOf);
		    	
		    	Utiles.log.debugLog("Recuperamos el atributo memberOf");
		    	if (memberOf != null) {// null if this user belongs to no group at
		    		//roles = new String[memberOf.size()];
		    		for (int i = 0; i < memberOf.size(); i++) {
		    			Attributes atts = this.ctx.getAttributes(memberOf.get(i).toString(), new String[] { "CN" });
		    			Attribute att = atts.get("CN");
		    			Utiles.log.debugLog("Recuperamos la información de los roles "+(String) att.get());
		    			//Necesitamos saber si el grupo define un rol
		    			String returnedAttsG[]={ADConstants.ADIsRol}; 
			    		answerGroups = searchAD("(&(objectClass=group)("+ADConstants.ADIsRol+"=1)(cn="+att.get()+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAttsG);
			    		
			    		if (answerGroups.hasMoreElements()){ 
			    			// userRolList -> contiene la lista de los roles a los que pertenece el usuario.
			    			userRolList.add((String) att.get());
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
		
		return userRolList;
	}
	
	/**
	 * Método que obtiene el tiempo de expiración de la pass de un usuario
	 * @param user nombre del usuario
	 * @return String tiempo de expiración de la pass
	 * @author LHC
	 * @throws ADException 
	 * 
	 */
	public int getPassExpirationTimeFromUser(String user) throws ADException {
		String lastSet = "";
		String policity = "";
		int daysLeft = 0;
		Long parseDays;
		Long laux;
		Long currentDateMillis;
		Long auxDaysMillis;
		Date currentDate;
		Date passDate;
		int auxMins;
		int auxDays;
		
		Utiles.log.debugLog("Recuperando tiempo de expiracion de pass del usuario "+user);
		
	    try {
	    	//Definimos los atributos que se van a recuperar del usuario, en este caso el accountExpires
	        String returnedAtts[]={ADConstants.ADPwdLastSet}; 
	    	
	        Utiles.log.debugLog("Realizamos la búsqueda del usuario");
		    // Search for objects using the filter 
		    NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=user)(samAccountName="+user+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
	    	
		  //Loop through the search results 
			while (answer.hasMoreElements()){ 
		       SearchResult sr = (SearchResult)answer.next(); 
	
		       Attributes attrs = sr.getAttributes(); 
		       lastSet = (String)attrs.get(ADConstants.ADPwdLastSet).get();
		    }
			
			/*Cogemos la política de expiración de contraseña del AD*/
			String returnedAtts2[]={ADConstants.ADPwdMaxAge}; 
			NamingEnumeration<SearchResult> answer2 = searchAD("(&(objectClass=domainDNS))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts2);
	        //Loop through the search results 
			while (answer2.hasMoreElements()){ 
		       SearchResult sr = (SearchResult)answer2.next(); 
	
		       Attributes attrs = sr.getAttributes(); 
		       policity = (String)attrs.get(ADConstants.ADPwdMaxAge).get();
		    }
			/*Parseamos la política recibida para coger los días*/
			parseDays = Long.parseLong(policity);
			laux= (long)-86400000 * (long)10000;
			parseDays = parseDays / laux;
			/*Cogemos la fecha actual, la fecha de último cambio de contraseña y las restamos para saber los días que lleva activa la pass*/
			currentDate = new Date(System.currentTimeMillis());
			
			long nanoseconds = Long.parseLong(lastSet);

	        long mills = (nanoseconds/10000000);
	        long unix = (((1970-1601) * 365) - 3 + Math.round((1970-1601)/4) ) * 86400L;
	        long timeStamp = mills - unix ;
	       
			passDate = new Date(timeStamp*1000L);
			auxDays = (int) ((currentDate.getTime()-passDate.getTime())/86400000);
			/*Cogemos los días de la política y los restamos a los días activos de la pass para saber los días que le quedan*/
			daysLeft = (int) (parseDays - auxDays);
			
	    } catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los datos del usuario desde AD. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los datos del usuario desde AD. "+e.getMessage(), e);
			throw e;
		}
	    
		return daysLeft;
	}
	
	/**
	 * Metodo para modificar el password del usuario por el recibido en newPWd
	 * 
	 * @param userName
	 * @param newPwd
	 * @param ctx
	 * @return
	 * @throws ADException 
	 */
	
	public static boolean changePwd(String userName, String newPwd, LdapContext ctx) throws ADException{
		try {
			//set password is a ldap modfy operation
	        ModificationItem[] mods = new ModificationItem[1];
	
	        //Replace the "unicdodePwd" attribute with a new value
	        //Password must be both Unicode and a quoted string
	        String newQuotedPassword = "\"" + newPwd + "\"";
	        byte[] newUnicodePassword = newQuotedPassword.getBytes("UTF-16LE");
	
	        mods[0] = new ModificationItem(DirContext.REPLACE_ATTRIBUTE, new BasicAttribute("unicodePwd", newUnicodePassword));
	
	        // Perform the update
	        ctx.modifyAttributes(userName, mods);
	   
	        Utiles.log.debugLog("Reset Password for: " + userName); 
		} catch (UnsupportedEncodingException e) {
			Utiles.logError.errorLog(ADMgr.class, "Error al modificar la contraseña "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (NamingException e) {
			Utiles.logError.errorLog(ADMgr.class, "Error al modificar la contraseña "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
        
		return true;
	}
	
	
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
	 * Metodo que realiza una busqueda en el directorio activo con los parametros recibidos
	 * 
	 * @param searchFilter
	 * @param searchBase
	 * @param searchScope
	 * @param searchAtts
	 * @return
	 * @throws ADException
	 */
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
	
	/**
	 * Metodo que devolvera una lista en la que se indicara si se puede realizar las acciones
	 * Seguira el mismo orden que el de returnedAtts
	 * 
	 * @param roles Lista de roles del usuario
	 * @param returnedAtts 
	 * @return
	 * @throws ADException
	 */
	public HashMap<String, Integer> getUserActionsValue(String role, List<String> returnedAtts) throws ADException{
		Utiles.log.infoLog("Obteniendo valores de las acciones para el role "+role);
		HashMap<String, Integer> accionesUsuario;
		try {
			String actionValue = "";
			
			//Recupereamos los valores de todos los grupos
			String[] actionsArray = new String[returnedAtts.size()];
			
		    //Buscamos el grupo del rol para recuperar sus atributos
			@SuppressWarnings("rawtypes")
			NamingEnumeration answer = searchAD("(&(objectCategory=group)(name="+role+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts.toArray(actionsArray));
			
			SearchResult rslt = (SearchResult) answer.next();
            Attributes attrs = rslt.getAttributes();
            Attribute att;
            
            accionesUsuario = new HashMap<String, Integer>();
            
            //Creamos la lista indicando si se podra realizar la accion
			for (int i = 0; i < actionsArray.length; ++i){
	            att = attrs.get(actionsArray[i]);
	            actionValue = (String) att.get();
	            accionesUsuario.put(actionsArray[i], Integer.parseInt(actionValue));
			}
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener las acciones que puede realizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener las acciones que puede realizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
	    
		return accionesUsuario;
	}
	 /**
	 * Metodo para recuperar las ous hijas de la ou recibida como parametro y del nivel indicado en ouLevel
	 * 
	 * @param ou
	 * @throws ADException 
	 * @throws NamingException 
	 */
	public List<String> getVisibleListGroups(String userOU, int ouLevel) throws ADException{
		List<String> groupList = new ArrayList<String>();
		Utiles.log.infoLog("Obteniendo la lista de grupos visibles por el usuario para la OU "+userOU);
		try {
			String returnedAtts[]={ADConstants.ADDn}; 
			/*Recuperamos unicamente los nodos que estan en el nivel de grupos*/
			NamingEnumeration<SearchResult> answer = searchAD("(&(objectclass=organizationalUnit)(ADNivelOU="+ouLevel+"))", userOU, SearchControls.SUBTREE_SCOPE, returnedAtts);
			/*NamingEnumeration<SearchResult> answer = null;
			if( Utiles.readConfig("organization", "DwmsConfig").equals(Constants.ORG_GC)){
				answer = searchAD("(&(objectclass=organizationalUnit))", userOU, SearchControls.SUBTREE_SCOPE, returnedAtts);
			}else if(Utiles.readConfig("organization", "DwmsConfig").equals(Constants.ORG_DGP)
					||Utiles.readConfig("organization", "DwmsConfig").equals(Constants.ORG_PFN)){
				answer = searchAD("(&(objectclass=organizationalUnit)(ADNivelOU="+ouLevel+"))", userOU, SearchControls.SUBTREE_SCOPE, returnedAtts);
			}*/
			/*TODO modificar para cargar todos los nodos en lugar del unico*/
			//if(GC)
			//recuperamos todos los nodos del usuario y los que cuelgan de el
			//NamingEnumeration<SearchResult> answer = searchAD("(&(objectclass=organizationalUnit))", userOU, SearchControls.SUBTREE_SCOPE, returnedAtts);
			//fin if
			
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
	
	public String getUserOU(String userName) throws ADException{
		String userOU = "";
		Utiles.log.infoLog("Obteniendo la OU del usuario "+userName);
		
		try {
			//Definimos los atributos que se van a recuperar del usuario
	        String returnedAtts[]={ADConstants.ADDn}; 
	
		    Utiles.log.infoLog("Realizamos la búsqueda del usuario");
		    // Search for objects using the filter 
			NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=user)(samAccountName="+userName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
			
			//Loop through the search results 
			while (answer.hasMoreElements()){ 
		       SearchResult sr = (SearchResult)answer.next(); 
	
		       Attributes attrs = sr.getAttributes(); 
		       userOU = (String)attrs.get(ADConstants.ADDn).get();
		       //Nos quedamos con la parte de la OU
		       userOU = userOU.substring(userOU.indexOf(",")+1, userOU.length());
		    }
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return userOU;
	}
	
	public boolean elementHasChilds(String elementName, int level) throws ADException{
		boolean hasChilds = false;
		@SuppressWarnings("unused")
		String searchFilter = "";
		
		Utiles.log.infoLog("Comprobando si la OU ("+elementName+") tiene hijos");
		
		try {
			//TODO Comprobar en base de datos
			if (Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig")) == (level+1)){
				return true;
			}
			
			String returnedAtts[]={ADConstants.ADDn}; 
			NamingEnumeration<SearchResult> answer = searchAD("(|(objectclass=user)(objectclass=organizationalUnit))", elementName, SearchControls.SUBTREE_SCOPE, returnedAtts);

		    //Loop through the search results 
			while (answer.hasMoreElements() && !hasChilds){
				SearchResult sr = (SearchResult)answer.next(); 
				
				Attributes attrs = sr.getAttributes();
				if (!elementName.equals((String)attrs.get(ADConstants.ADDn).get())){
					Utiles.log.infoLog("La OU tiene hijos");
					hasChilds = true;
				}
		    }
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return hasChilds;
	}
	
	//Obtenemos las ous de los usuarios que cumplen el filtro del arbol
	//Filtrado
	@SuppressWarnings("unused")
	private List<String> getUsersOusFiltered(String oUDnName, String[] searchAtts, String filtro) throws ADException, NamingException{
		String dn = "";
		List<String> listOus = new ArrayList<String>();
		String searchFilter = "(&(objectclass=user)(name=*"+filtro+"*))";
		NamingEnumeration<SearchResult> answer = searchAD(searchFilter, oUDnName, SearchControls.SUBTREE_SCOPE, searchAtts);
		
		//Loop through the search results 
		while (answer.hasMoreElements()){ 
			SearchResult sr = (SearchResult)answer.next(); 

			Attributes attrs = sr.getAttributes(); 
			dn = (String)attrs.get(ADConstants.ADDn).get();
			listOus.add(dn);
		}
		
		return listOus;
	}
	
	//metodo para filtrado
	//TODO
	@SuppressWarnings("unused")
	private void getOusFromUsersDn(List<String> listDns, String oUDnName, int ouLevel, String[] searchAtts) throws ADException{
		String[] partesDn;
		String ouName, searchFilter;
		
		for (int i = 0; i < listDns.size(); ++i){
			partesDn = listDns.get(i).split(",OU=");
			ouName = partesDn[partesDn.length - (ouLevel+1)];
			searchFilter = "(&(objectclass=organizationalUnit)(name="+ouName+"))";
			searchAD(searchFilter, oUDnName, SearchControls.OBJECT_SCOPE, searchAtts);
			//TODO anadir a un vector de orgUnits
		}
	}
	
	private NamingEnumeration<SearchResult> loadOus(String oUDnName, int searchScope, int ouLevel, String[] searchAtts) throws ADException{
		String searchFilter = "";
		
		if (searchScope == SearchControls.OBJECT_SCOPE){
			searchFilter = "(&(objectclass=organizationalUnit))";
		}
		else{
			searchFilter = "(&(objectclass=organizationalUnit)("+ADConstants.ADNivelOU+"="+(ouLevel+1)+"))";
		}
		
		return searchAD(searchFilter, oUDnName, searchScope, searchAtts);
	}
	
	//Filtrado
	private NamingEnumeration<SearchResult> loadFilteredOUs(String oUDnName, int searchScope, int ouLevel, String[] searchAtts, String filtro) throws ADException{
		String searchFilter = "";
		NamingEnumeration<SearchResult> answer = null;
		
		if (searchScope == SearchControls.OBJECT_SCOPE){
			//Buscar en todo el arbol, debajo mia, si existe un usuario o una ou q coincida con el filtro
			searchFilter = "(|(&(objectClass=user)(name=*"+filtro+"*))(&(objectClass=organizationalUnit)(name=*"+filtro+"*)))";
			answer = searchAD(searchFilter, oUDnName, SearchControls.SUBTREE_SCOPE, searchAtts);
			if (answer.hasMoreElements()){
				//Si exise algo cargo la ou
				answer = searchAD(searchFilter, oUDnName, searchScope, searchAtts);
			}
		}
		else{
			//buscar las ous q coincidan con el filtro
			searchFilter = "(&(objectclass=organizationalUnit)("+ADConstants.ADNivelOU+"="+(ouLevel+1)+")(name=*"+filtro+"*))";
			answer = searchAD(searchFilter, oUDnName, searchScope, searchAtts);
			//+
			//buscar las ous de los usuarios q coinciden con el filtro para un nivel = level+1
		}
		
		return answer;
	}
	
	public Vector<ADOrgUnitBean> getOUs(String oUDnName, int searchScope, int level, String filtro) throws ADException{
		Vector<ADOrgUnitBean> ouList = new Vector<ADOrgUnitBean>();
		ADOrgUnitBean adOrgUnitBean = null;
		NamingEnumeration<SearchResult> answer;
		
		Utiles.log.infoLog("Obteniendo las OU hijas de "+oUDnName);
		
		try {
			String returnedAtts[]={ADConstants.ADName, ADConstants.ADNivelOU, ADConstants.ADDn}; 
			
			if (null != filtro && !filtro.isEmpty()){
				answer = loadFilteredOUs(oUDnName, searchScope, level, returnedAtts, filtro);
			}
			else{
				answer = loadOus(oUDnName, searchScope, level, returnedAtts);
				//loadOus de los usuarios
			}
	
		    //Loop through the search results
			Utiles.log.infoLog("Creando vector de OUs");
			while (answer.hasMoreElements()){ 
				SearchResult sr = (SearchResult)answer.next(); 
				
				adOrgUnitBean = new ADOrgUnitBean();
				Attributes attrs = sr.getAttributes();
				
				Utiles.log.debugLog("Cargando datos de la OU "+(String)attrs.get(ADConstants.ADDn).get());
				
				adOrgUnitBean.setOU_NAME((String)attrs.get(ADConstants.ADName).get());
				adOrgUnitBean.setDN_NAME((String)attrs.get(ADConstants.ADDn).get());
				adOrgUnitBean.setOU_LEVEL(Integer.parseInt((String)attrs.get(ADConstants.ADNivelOU).get()));
				adOrgUnitBean.setOU_HAS_CHILDS(elementHasChilds((String)attrs.get(ADConstants.ADDn).get(), level));
				
				ouList.add(adOrgUnitBean);
		    }
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return ouList;
	}
	
	public String getOuDnName(String ouName) throws ADException{
		String dn = "";
		
		Utiles.log.infoLog("Obteniendo distinguishedName de la OU");
		try {
			//Definimos los atributos que se van a recuperar del usuario
	        String returnedAtts[]={ADConstants.ADDn}; 
			NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=organizationalUnit)(name="+ouName+"))", this.searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
			
			//Loop through the search results 
			while (answer.hasMoreElements()){ 
		       SearchResult sr = (SearchResult)answer.next(); 
	
		       Attributes attrs = sr.getAttributes(); 
		       dn = (String)attrs.get(ADConstants.ADDn).get();
		    }
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener DN de la OU. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener DN de la OU. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return dn;
	}
	
	/*public Vector<ADUsersBean> loadUsersFromOU(String ouName, String searchBase, String filtro) throws ADException{
		Vector<ADUsersBean> usuarios = new Vector<ADUsersBean>();
		ADUsersBean userBean = null;
		
		try{
			String returnedAtts[]={"cn"}; 
	
		    //specify the LDAP search filter
			String searchFilter = "";
			if (null != filtro && !filtro.isEmpty()){
				searchFilter = "(&(objectclass=user)(ADCodGrupo="+ouName+")(name=*"+filtro+"*))";
			}
			else{
				searchFilter = "(&(objectclass=user)(ADCodGrupo="+ouName+"))";
			}
			      
			NamingEnumeration<SearchResult> answer = searchAD(searchFilter,searchBase, SearchControls.SUBTREE_SCOPE, returnedAtts);
	
		    //Loop through the search results 
			while (answer.hasMoreElements()){
				userBean = new ADUsersBean();
				SearchResult sr = (SearchResult)answer.next(); 
				
				Attributes attrs = sr.getAttributes(); 
				userBean.setUSER_NAME(attrs.get("cn").get().toString());
				usuarios.add(userBean);
		    }
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los grupos que puede visualizar el usuario. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return usuarios;
	}*/
	
	public Vector<ADUsersBean> loadUsersFromOU(String searchBase, String userName, String filtro) throws ADException{
		Vector<ADUsersBean> usuarios = new Vector<ADUsersBean>();
		ADUsersBean userBean = null;
		
		Utiles.log.infoLog("Obtenemos los usuarios de la OU: "+searchBase);
		
		try{
			String returnedAtts[]={ADConstants.ADCn}; 
	
		    //specify the LDAP search filter
			String searchFilter = "";
			int levelScope = SearchControls.ONELEVEL_SCOPE;
			if (null != filtro && !filtro.isEmpty()){
				searchFilter = "(&(objectclass=user)(!(cn="+userName+"))(name=*"+filtro+"*))";
				//Buscamos en todo el arbol
				levelScope = SearchControls.SUBTREE_SCOPE;
			}
			else{
				searchFilter = "(&(objectclass=user)(!(cn="+userName+")))";
			}
			      
			NamingEnumeration<SearchResult> answer = searchAD(searchFilter,searchBase, levelScope, returnedAtts);
	
		    //Loop through the search results 
			Utiles.log.infoLog("Obteniendo información de los usuarios recuperados");
			while (answer.hasMoreElements()){
				userBean = new ADUsersBean();
				SearchResult sr = (SearchResult)answer.next(); 
				
				Attributes attrs = sr.getAttributes(); 
				//userBean.setUSER_NAME(attrs.get("cn").get().toString());
				//userBean = getUserData(attrs.get(ADConstants.ADCn).get().toString());
				userBean = getUserData(attrs.get(ADConstants.ADCn).get().toString(), "");
				usuarios.add(userBean);
		    }
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los usuarios que pertenecen a la OU. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los usuarios que pertenecen a la OU. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return usuarios;
	}
	
	/**
	 * Se obtiene los usuarios que pertenecen a la OU, incluyendose a si mismo.
	 * Se incluye al usuario conectado pq tiene que formar parte de la lista que se envia en el API
	 * 
	 * @param searchBase
	 * @param userName
	 * @param filtro
	 * @return
	 * @throws ADException
	 */
	public Vector<String> loadUsersNamesFromOU(String searchBase, String userName, String filtro) throws ADException{
		Vector<String> usuarios = new Vector<String>();
		//ADUsersBean userBean = null;
		
		Utiles.log.infoLog("Obtenemos los usuarios de la OU: "+searchBase);
		
		try{
			String returnedAtts[]={ADConstants.ADCn}; 
	
		    //specify the LDAP search filter
			String searchFilter = "";
			int levelScope = SearchControls.ONELEVEL_SCOPE;
			if (null != filtro && !filtro.isEmpty()){
				searchFilter = "(&(objectclass=user)(name=*"+filtro+"*))";
				//Buscamos en todo el arbol
				levelScope = SearchControls.SUBTREE_SCOPE;
			}
			else{
				searchFilter = "(objectclass=user)";
			}
			      
			NamingEnumeration<SearchResult> answer = searchAD(searchFilter,searchBase, levelScope, returnedAtts);
	
		    //Loop through the search results 
			Utiles.log.infoLog("Obteniendo información de los usuarios recuperados");
			while (answer.hasMoreElements()){
				//userBean = new ADUsersBean();
				SearchResult sr = (SearchResult)answer.next(); 
				
				Attributes attrs = sr.getAttributes(); 
				//userBean.setUSER_NAME(attrs.get("cn").get().toString());
				//userBean = getUserData(attrs.get(ADConstants.ADCn).get().toString());
				//userBean = getUserData(attrs.get(ADConstants.ADCn).get().toString(), "");
				usuarios.add(attrs.get(ADConstants.ADCn).get().toString());
		    }
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los nombres de los usuarios que pertenecen a la OU. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los nombres de los usuarios que pertenecen a la OU. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return usuarios;
	}
	
	/**
	 * Metodo para obtener el leaId a partir del grupo del usuario
	 * 
	 * @param dnCodGrupo
	 * @return
	 * @throws ADException
	 */
	public String getLeaFromUserGroup(String dnCodGrupo) throws ADException{
		String leaName = "";
		
		Utiles.log.infoLog("Obteniendo leaId de "+dnCodGrupo);
		try {
			//Definimos los atributos que se van a recuperar del usuario
	        String returnedAtts[]={ADConstants.ADLeaIdOU}; 
			NamingEnumeration<SearchResult> answer = searchAD("(&(objectClass=organizationalUnit))", dnCodGrupo, SearchControls.OBJECT_SCOPE, returnedAtts);
			
			//Loop through the search results 
			while (answer.hasMoreElements()){ 
		       SearchResult sr = (SearchResult)answer.next(); 
	
		       Attributes attrs = sr.getAttributes();
		       //Comprobamos si lo que esta configurado en el directorio activo tiene valor o no.
		       if(attrs.get(ADConstants.ADLeaIdOU)!=null){
		    	   leaName = (String)attrs.get(ADConstants.ADLeaIdOU).get();
		       }
		    }
		} catch (NamingException e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener leaId de la OU. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error al obtener leaId de la OU. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		
		return leaName;
	}
	
	public boolean changePwd(String userName, String newPwd) throws Exception{		//userName tiene que ser el DistinguishedName
		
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
	   
	        Utiles.log.debugLog("Reset Password for: " + userName); 
	        
		} catch (UnsupportedEncodingException e) {
			Utiles.logError.errorLog(ADMgr.class, "Error al modificar la contraseña "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		} catch (NamingException e) {
			Utiles.logError.errorLog(ADMgr.class, "Error al modificar la contraseña "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
        
		return true;
	}
	
	public void moveUser(String oldName, String newName) throws ADException{
		try {
			this.ctx.rename(oldName, newName);
		} catch (NamingException e) {
			Utiles.logError.errorLog(ADMgr.class, "Error al renombrar el usuario "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
	}
	public LdapContext getCtx() {
		return ctx;
	}

}