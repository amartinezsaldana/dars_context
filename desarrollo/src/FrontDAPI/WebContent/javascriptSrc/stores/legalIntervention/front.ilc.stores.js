Ext.define('front.hi1DuplicatedStore', {
	extend: 'Ext.data.Store',
	model: 'front.hi1DuplicatesModel',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
	//Atributo custom para almacenar el requestNumber a excluir de la buscade en BBDD.
	customAttr:{
		filterHi1PkId: ''
	},
	proxy: {
		type: 'ajax',
		url : '/FrontDAPI/LoadHi1DuplicateRequest',
		reader: {
			type: 'json',
			root: 'registros',
			totalProperty: 'totalCount'
		}
	},
	sorters:[
	         {
	        	 property : 'HI1_REQUEST_PK_ID',
	        	 direction: 'DESC' 
	         }
	         ],
	         autoLoad: false,
	         listeners:{
	        	 beforeload:function(store){	        		
	        		 var hi1PkId = store.customAttr.filterHi1PkId;
	        		 //Añadimos como parametro el hi1PkId de la petición para el filtrado de la query
	        		 if(hi1PkId != 0 && hi1PkId!= null && hi1PkId != ''){
	        			 this.proxy.extraParams.hi1_pk_id = hi1PkId;
	        		 }
	        	 }
	         }
});