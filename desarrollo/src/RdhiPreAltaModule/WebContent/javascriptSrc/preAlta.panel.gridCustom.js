
/**
 * Funcion que devuelve las columnas del grid de peticiones de preAlta segun organizacion
 * 
 * @returns
 */
function getPreAltaGridColumns() {	
	var columnsConfig;
	
	if (ad.actionVariables.CDActivarNIV){
		columnsConfig = getCustomConfigColumnsPreAlta();
	}else{
		columnsConfig = getDefaultConfigColumnsPreAlta();
	}
	return columnsConfig;
}


/**
 * Funcion que devuelve la configuracion de columnas especial (con NIV)
 * 
 * @returns
 */
function getCustomConfigColumnsPreAlta(){
		var columnsConfig = [
	//		{
	//		text: "Info Adicional",
	//		sortable: false,
	//		align: 'center',
	//		dbTable: 'PREALTAS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	//		width: '14%',
	//		filter: {
	//	    	type: 'list',
	//	    	options: [ ['0','Sin info adicional'], ['1','Con info Adicional']]
	//	    },
	//	    renderer: function(value, metadata, record, rowIndex, colIndex, store)
	//		{
	//			var addAttId = record.get('ADDITIONAL_ATTACHMENT_ID');
	//			if (addAttId!=0){
	//				metadata.tdAttr = 'data-qtip= Info';
	//				metadata.css = 'info_image';
	//			}else{
	//				metadata.tdAttr = 'data-qtip=Sin info';
	//			}						
	//		}
	//	},
		{
			text: "Petici\u00F3n",
			dataIndex: 'CATALOGUE_REQUEST_SHOW',
			sortable: true,
			align: 'center',
			dbTable: 'CATALOGUE_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '30%',
			filter: {
				type: 'frontFilterString'
	//        	type: 'string',
	//            itemDefaults: {
	//                emptyText: ''
	//            }
	        }
		},
		{
			text: "Estado",
			dataIndex: 'PREALTA_REQUEST_STATE_NAME',
			sortable: true,
			align: 'center',
			dbTable: 'PREALTA_REQUEST_STATES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '15%',
			filter: {
	        	type: 'list',
	        	 options: [['Pendiente','Pendiente'], ['Generada','Generada'], ['Rechazada','Rechazada']]
	        }
		},
		{
			text: "Operadora",
			dataIndex: 'CSP_SHOW',
			sortable: true,
			align: 'center',
			dbTable: 'CSPS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '20%',
			filter: {
				type: 'frontFilterString'
	//        	type: 'string',
	//            itemDefaults: {
	//                emptyText: ''
	//            }
	        }
		},
		{
			text: "Dato Aportado",
			dataIndex: 'INPUT_FIELD_VALUE',
			sortable: false,
			align: 'center',
			dbTable: 'PREALTA_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '17%',
			filter: {
				type: 'frontFilterString'
	//        	type: 'string',
	//            itemDefaults: {
	//                emptyText: ''
	//            }
	        }
		},
		{
			text: "Tipo de dato",
			dataIndex: 'IN_FIELD_TYPE_SHOW',
			sortable: true,
			align: 'center',
			dbTable: 'INPUT_FIELD_TYPES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '25%',
			filter: {
				type: 'frontFilterString'
	//        	type: 'string',
	//            itemDefaults: {
	//                emptyText: ''
	//            }
	        }
		},
		{
		    text: "Fecha de inicio",
		    dataIndex: 'START_DATE',
		    xtype: 'datecolumn',
		    sortable: true,
		    align:'center',
			hidden: false,
		    dbTable: 'PREALTA_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
		    //flex: 1,
			width: '20%',
		    format: 'd/m/Y H:i:s',
		    filter: {
		    	type: 'date',
		    	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
		    }
		},
		{
		    text: "Fecha de fin",
		    dataIndex: 'END_DATE',
		    xtype: 'datecolumn',
		    sortable: true,
		    align:'center',
			hidden: false,
		    dbTable: 'PREALTA_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
		    //flex: 1,
			width: '20%',
		    format: 'd/m/Y H:i:s',
		    filter: {
		    	type: 'date',
		    	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
		    }
		},
		{
			text: "N.I.V.",
			dataIndex: 'NIV',
			sortable: true,
			align: 'center',
			width: '20%',
			hidden: false,
			filter:  {
			dbTable: 'PREALTA_REQUESTS',
			type: 'frontFilterString'
		    }	
		}
	];
		
	return columnsConfig;
}


/**
 * Funcion que devuelve la configuracion de columnas por defecto
 * 
 * @returns
 */
function getDefaultConfigColumnsPreAlta(){
		var columnsConfig = [
	//		{
	//		text: "Info Adicional",
	//		sortable: false,
	//		align: 'center',
	//		dbTable: 'PREALTAS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	//		width: '14%',
	//		filter: {
	//	    	type: 'list',
	//	    	options: [ ['0','Sin info adicional'], ['1','Con info Adicional']]
	//	    },
	//	    renderer: function(value, metadata, record, rowIndex, colIndex, store)
	//		{
	//			var addAttId = record.get('ADDITIONAL_ATTACHMENT_ID');
	//			if (addAttId!=0){
	//				metadata.tdAttr = 'data-qtip= Info';
	//				metadata.css = 'info_image';
	//			}else{
	//				metadata.tdAttr = 'data-qtip=Sin info';
	//			}						
	//		}
	//	},
		{
			text: "Petici\u00F3n",
			dataIndex: 'CATALOGUE_REQUEST_SHOW',
			sortable: true,
			align: 'center',
			dbTable: 'CATALOGUE_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '30%',
			filter: {
				type: 'frontFilterString'
	//        	type: 'string',
	//            itemDefaults: {
	//                emptyText: ''
	//            }
	        }
		},
		{
			text: "Estado",
			dataIndex: 'PREALTA_REQUEST_STATE_NAME',
			sortable: true,
			align: 'center',
			dbTable: 'PREALTA_REQUEST_STATES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '15%',
			filter: {
	        	type: 'list',
	        	 options: [['Pendiente','Pendiente'], ['Generada','Generada'], ['Rechazada','Rechazada']]
	        }
		},
		{
			text: "Operadora",
			dataIndex: 'CSP_SHOW',
			sortable: true,
			align: 'center',
			dbTable: 'CSPS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '20%',
			filter: {
				type: 'frontFilterString'
	//        	type: 'string',
	//            itemDefaults: {
	//                emptyText: ''
	//            }
	        }
		},
		{
			text: "Dato Aportado",
			dataIndex: 'INPUT_FIELD_VALUE',
			sortable: false,
			align: 'center',
			dbTable: 'PREALTA_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '17%',
			filter: {
				type: 'frontFilterString'
	//        	type: 'string',
	//            itemDefaults: {
	//                emptyText: ''
	//            }
	        }
		},
		{
			text: "Tipo de dato",
			dataIndex: 'IN_FIELD_TYPE_SHOW',
			sortable: true,
			align: 'center',
			dbTable: 'INPUT_FIELD_TYPES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			//flex: 1,
			width: '25%',
			filter: {
				type: 'frontFilterString'
	//        	type: 'string',
	//            itemDefaults: {
	//                emptyText: ''
	//            }
	        }
		},
		{
		    text: "Fecha de inicio",
		    dataIndex: 'START_DATE',
		    xtype: 'datecolumn',
		    sortable: true,
		    align:'center',
			hidden: false,
		    dbTable: 'PREALTA_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
		    //flex: 1,
			width: '20%',
		    format: 'd/m/Y H:i:s',
		    filter: {
		    	type: 'date',
		    	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
		    }
		},
		{
		    text: "Fecha de fin",
		    dataIndex: 'END_DATE',
		    xtype: 'datecolumn',
		    sortable: true,
		    align:'center',
			hidden: false,
		    dbTable: 'PREALTA_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
		    //flex: 1,
			width: '20%',
		    format: 'd/m/Y H:i:s',
		    filter: {
		    	type: 'date',
		    	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
		    }
		}
	];
		
	return columnsConfig;
}