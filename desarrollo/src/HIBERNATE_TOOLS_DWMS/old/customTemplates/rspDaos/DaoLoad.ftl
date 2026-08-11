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