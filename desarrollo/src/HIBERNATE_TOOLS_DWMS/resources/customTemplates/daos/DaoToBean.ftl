<#assign beanName = "${pojo.getDeclarationName()?substring(0,pojo.getDeclarationName()?length-3)}Bean">

public ${beanName} toBean() throws RdhiDAOException{
		try{
			${beanName} obj = new ${beanName}();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}