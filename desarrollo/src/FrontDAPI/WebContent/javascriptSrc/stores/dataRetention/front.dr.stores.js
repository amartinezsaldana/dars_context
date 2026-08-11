Ext.define('front.drDuplicatedStore', {
	extend: 'Ext.data.Store',
	model: 'front.drDuplicatesModel',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
	//Atributo custom para almacenar el requestNumber a excluir de la buscade en BBDD.
	customAttr:{
		filterReqNumber: ''
	},
	proxy: {
		type: 'ajax',
		url : '/FrontDAPI/LoadDuplicateRequest',
		reader: {
			type: 'json',
			root: 'registros',
			totalProperty: 'totalCount'
		}
	},
	sorters:[
	         {
	        	 property : 'REQUEST_NUMBER',
	        	 direction: 'DESC' 
	         }
	         ],
	         autoLoad: false,
	         listeners:{
	        	 beforeload:function(store){
	        		 //Antes de cargar el store seteamos el reqNumber que debemos de usar.
	        		 var reqNumber = store.customAttr.filterReqNumber;
	        		 //añadimos como parametro el request number para el filtrado de la query
	        		 if(reqNumber!= '' && reqNumber!= null){
	        			 this.proxy.extraParams.req_number = reqNumber;
	        		 }
	        	 }
	         }
});