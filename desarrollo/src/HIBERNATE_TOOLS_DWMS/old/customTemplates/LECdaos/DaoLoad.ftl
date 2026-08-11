public void load(ResultSet r) throws RdhiDAOException{
		try {
		<#foreach property in pojo.getAllPropertiesIterator()>
			<#if !property.isComposite()>
			<#if pojo.getJavaTypeName(property, jdk5)?cap_first == "Byte[]">
				${pojo.getPropertyName(property)}=r.getBytes("${pojo.getPropertyName(property)}");
			<#else>
				${pojo.getPropertyName(property)}=r.get${pojo.getJavaTypeName(property, jdk5)?cap_first}("${pojo.getPropertyName(property)}");
			</#if>
			<#else>
				${property.name}.load(r);
			</#if>
		 </#foreach> 
		}catch(Exception e){
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "+this.getClass().getName());
		}
	}

/**  
* Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
*/	
public void loadJson(JSONObject jsonData) throws RdhiDAOException{
		try {
		<#foreach property in pojo.getAllPropertiesIterator()>
		<#if !property.isComposite()>
		if(jsonData.has("${pojo.getPropertyName(property)}")){
		<#if pojo.getJavaTypeName(property, jdk5)?cap_first == "Date">
			${pojo.getPropertyName(property)} = Utiles.parseJSONStringToDate(jsonData.getString("${pojo.getPropertyName(property)}"));
		<#elseif pojo.getJavaTypeName(property, jdk5)?cap_first == "Blob">
		<#elseif pojo.getJavaTypeName(property, jdk5)?cap_first == "Timestamp">
		    ${pojo.getPropertyName(property)} = Utiles.parseJSONStringToTimestamp(jsonData.getString("${pojo.getPropertyName(property)}"));
		<#elseif pojo.getJavaTypeName(property, jdk5)?cap_first == "Byte[]">
			${pojo.getPropertyName(property)}=jsonData.getString("${pojo.getPropertyName(property)}").getBytes();
		<#else>
			${pojo.getPropertyName(property)}=jsonData.get${pojo.getJavaTypeName(property, jdk5)?cap_first}("${pojo.getPropertyName(property)}");
		</#if>
		}
		<#else>
			${property.name}.loadJson(jsonData);
		</#if>
		
		 </#foreach> 
		}catch(Exception e){
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de "+this.getClass().getName());
		}
	}