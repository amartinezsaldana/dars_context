public void load(ResultSet r) throws RdhiDAOException{
		try {
		<#foreach property in pojo.getAllPropertiesIterator()>
			${pojo.getPropertyName(property)}=r.get${pojo.getJavaTypeName(property, jdk5)?cap_first}("${pojo.getPropertyName(property)}");
		 </#foreach> 
		}catch(Exception e){
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "+this.getClass().getName());
		}
	}

/**  
* Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
*/	
public void loadJson(JSONObject jsonData) throws RdhiDAOException{
		try {
		<#foreach property in pojo.getAllPropertiesIterator()>
		if(jsonData.containsKey(${pojo.getPropertyName(property)})){
			${pojo.getPropertyName(property)}=jsonData.get${pojo.getJavaTypeName(property, jdk5)?cap_first}("${pojo.getPropertyName(property)}");
		}
		 </#foreach> 
		}catch(Exception e){
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de "+this.getClass().getName());
		}
	}	