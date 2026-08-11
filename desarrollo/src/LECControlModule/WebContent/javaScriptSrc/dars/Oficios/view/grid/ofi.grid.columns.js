/**
 * Clase para la definicion de las columnas para los diferentes grids de LECRIM
 */


/**
 * Columnas del grid principal de peticiones
 */
Ext.define('ofi.grid.oficiosColumnConfig', {
	columns: [     
		{
			 xtype: 'gridcolumn',
			 align: 'center',
			 flex: 1,
			 minWidth: 160,
		     sortable: true,
		     resizable: true,
		     autoSizeColumn : true,
			 hidden: false,
		     text: "C&oacute;digo del Oficio",
		     dataIndex: 'LC002_OFICIO_XML_ID',
			 filter: {
					xtype: 'fc.grid.defaultFilter',
					emptyText: '',
			 }
		 },
		 {
			 xtype: 'gridcolumn',
			 align: 'center',
			 flex: 1,
			 minWidth: 160,
		     sortable: true,
		     resizable: true,
		     autoSizeColumn : true,
			 hidden: false,
		     text: "Juzgado",
		     dataIndex: 'COURT_SHOW',
		     align:'center',
			 filter: {
					xtype: 'fc.grid.defaultFilter',
					emptyText: '',
			 },
		     renderer: function(value, metaData, record)
 			 {
 				var court = record.get('COURT_SHOW');				
 				metaData.tdAttr = 'data-qtip="'+court+'" ';
 				return value;
 			 }
		 },
		 {
			xtype: 'gridcolumn',
			align: 'center',
			flex: 1,
			minWidth: 160,
		    sortable: true,
		    resizable: true,
		    autoSizeColumn : true,
			hidden: false, 
			text: "C&oacute;digo de Grupo",
			dataIndex: 'COD_H_NODE_STR',
			filter: {
					xtype: 'fc.grid.defaultFilter',
					emptyText: '',
			}
		},
 	    {
			xtype: 'gridcolumn',
			align: 'center',
			flex: 1,
			minWidth: 160,
		    sortable: true,
		    resizable: true,
		    autoSizeColumn : true,
			hidden: false, 
			text: "Operadora",
			dataIndex: 'CSP_SHOW',
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			},
	        renderer: function(value, metaData, record)
			{
				var cspShow = record.get('CSP_SHOW');				
				metaData.tdAttr = 'data-qtip="'+cspShow+'" ';
				return value;
			}
		},
		{
			xtype: 'datecolumn',
			align: 'center',
			flex: 1,
			minWidth: 160,
		    sortable: true,
		    resizable: true,
		    autoSizeColumn : true,
			hidden: false, 
 	        text: "Fecha del Oficio",
 	        dataIndex: 'LC002_DOCUMENT_DATE',
			format: 'd/m/Y H:i:s',
			renderer: new Ext.util.Format.dateRenderer('d/m/Y H:i:s'),
			filter: {
				type: 'dbdate',
				dateFormat: 'd/m/Y',
				fields: {
					lt: {
						text: fc.multilanguage.gridDateFilter.before[fc.language]
					},
					gt: {
						text: fc.multilanguage.gridDateFilter.after[fc.language]
					},
					eq: {
						text: fc.multilanguage.gridDateFilter.on[fc.language]
					}
				}
			}
 	    },
 		{
			xtype: 'datecolumn',
			align: 'center',
			flex: 1,
			minWidth: 160,
		    sortable: true,
		    resizable: true,
		    autoSizeColumn : true,
			hidden: false, 
 	        text: "Fecha de creaci\u00F3n en el Sistema",
 	        dataIndex: 'LC002_CREATION_DATE',
			format: 'd/m/Y H:i:s',
			renderer: new Ext.util.Format.dateRenderer('d/m/Y H:i:s'),
			filter: {
				type: 'dbdate',
				dateFormat: 'd/m/Y',
				fields: {
					lt: {
						text: fc.multilanguage.gridDateFilter.before[fc.language]
					},
					gt: {
						text: fc.multilanguage.gridDateFilter.after[fc.language]
					},
					eq: {
						text: fc.multilanguage.gridDateFilter.on[fc.language]
					}
				}
			}
 	    },
		{
			xtype: 'gridcolumn',
			align: 'center',
			flex: 1,
			minWidth: 160,
		    sortable: true,
		    resizable: true,
		    autoSizeColumn : true,
			hidden: false, 
 			text: "N\u00ba de Procedimiento",
 			dataIndex: 'LC002_PROC_NUMBER',
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			}
 		 },
		 {
 			 xtype: 'gridcolumn',
			 align: 'center',
			 flex: 1,
			 minWidth: 160,
		     sortable: true,
		     resizable: true,
		     autoSizeColumn : true,
			 hidden: true, 
		     text: "Tipo de procedimiento",
		     dataIndex: 'PROCEDURE_TYPE_SHOW',
			 filter: {
					xtype: 'fc.grid.defaultFilter',
					emptyText: '',
			 },
		     renderer: function(value, metaData, record)
 			 {
 				var procType = record.get('PROCEDURE_TYPE_DESC');				
 				metaData.tdAttr = 'data-qtip="'+procType+'" ';
 				return value;
 			 }
		 },			 
 		{
 			xtype: 'gridcolumn',
			align: 'center',
			flex: 1,
			minWidth: 160,
		    sortable: true,
		    resizable: true,
		    autoSizeColumn : true,
			hidden: false, 
 			text: "Tipo de peticiones",
 			dataIndex: 'LC034_ID',
			filter: {
            	type: 'list',
            	options: [[1,'LEC']]	
			},
 	        renderer: function(value, metaData, record) {
 	        	var requestType = record.get('LC034_REQUEST_TYPE_NAME');
 	        	value = requestType;
 	        	return value;
 	        }
 		},
 		{
 			xtype: 'gridcolumn',
			align: 'center',
			flex: 1,
			minWidth: 160,
		    sortable: true,
		    resizable: true,
		    autoSizeColumn : true,
			hidden: false, 
 			text: "Estado",
 			dataIndex: 'LC033_ID',
			filter: {
            	type: 'list',
            	options: [[1,'Pendiente'], [2,'Pte. Por Rechazo'],[3, 'Tramitado']]	 	
			},
 	        renderer: function(value, metaData, record) {
 	        	var stateValue = record.get('LC033_STATE_NAME');
 	        	value = stateValue;
 	        	return value;
 	        }
 		}
	],
	getColumns: function(){
		return this.columns;
	}
});
