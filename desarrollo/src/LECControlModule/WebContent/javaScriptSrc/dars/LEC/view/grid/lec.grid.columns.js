/**
 * Clase para la definicion de las columnas para los diferentes grids de LECRIM
 */


/**
 * Columnas del grid principal de peticiones
 */
Ext.define('lec.grid.requestsColumnConfig', {
	columns: [
		{
			xtype: 'gridcolumn',
			align: 'center',
			flex: 1,
			minWidth: 160,
			dataIndex: 'LC003_HI_STATE_ID',
			text: 'Estado de</br>monitorizaci&oacute;n',
			sortable: true,
			resizable: true,
			filter: {
				type: 'list',
				options: [ 
					[2,'Editando'], 
					[3,'Enviado al Administrador'], 
					[4,'Visto por Administrador'], 
					[5,'Confirmado'], 
					[6,'Rechazado'], 
					[7,'Enviado a Operadora'], 
					[8,'Cerrado']
				]
			},
      	  renderer: function(value, metadata, record)
    	  {
    		  var status = record.get('HI_STATE_SHOW');
    		  var statusId = record.get('LC003_HI_STATE_ID');
    		  metadata.tdAttr = 'data-qtip="'+status+'" ';
    		  metadata.css = 'lecStatus_'+statusId;
    	  }
		},
		{
			xtype: 'datecolumn',
			flex: 1,
			minWidth: 160,
			align: 'center',
			dataIndex: 'LC003_CREATION_DATE',
			text: 'Fecha de</br>creaci&oacute;n',
			sortable: true,
			format: 'd/m/Y H:i:s',
			renderer: Ext.util.Format.dateRenderer('d/m/Y H:i:s'),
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
			flex: 1,
			minWidth: 100,
			align: 'center',
			dataIndex: 'LC003_FLOW_STATE_ID',
			text: 'Estado de</br>flujo',
			sortable: true,
			resizable: true,
			filter: {
				type: 'list',
	        	options: [
	        		[0,'Borrador'], 
	        		[1,'Enviado'], 
	        		[2,'Activo'], 
	        		[3,'Respuesta Incompleta Recibida'], 
	        		[4,'Respuesta Completa Recibida'], 
	        		[5,'Cerrado'], 
	        		[6,'Cancel Enviado'], 
	        		[7,'Cerrado (Cancelado)'],
	        		[8,'Cerrado (Error)'],
	        		[11,'Cerrado (Rechazado)']
	        	]
			},
			renderer: function(value, metadata, record){
	    		  var status = record.get('FLOW_STATE_SHOW');
	    		  var statusId = record.get('LC003_FLOW_STATE_ID');
	    		  metadata.tdAttr = 'data-qtip="'+status+'" ';
	    		  metadata.css = 'RequestState_'+statusId;
			}
		},
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 160,
			align: 'center',
			dataIndex: 'LC019_IN_FIELD_VALUE',
			text: 'Dato Aportado',
			sortable: true,
			resizable: true,
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			}
		},
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 160,
			align: 'center',
			dataIndex: 'CSP_SHOW',
			text: 'Operadora',
			sortable: true,
			resizable: true,
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			}
		},
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 160,
			align: 'center',
			dataIndex: 'COD_H_NODE_STR',
			text: 'Grupo',
			sortable: true,
			resizable: true,
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			}
		},
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 160,
			align: 'center',
			dataIndex: 'LC002_PROC_NUMBER',
			text: 'N&uacute;mero de</br>procedimiento',
			sortable: true,
			resizable: true,
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			}
		},
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 80,
			align: 'center',
			dataIndex: 'PRIORITY_ID',
			text: 'Prioridad',
			sortable: true,
			resizable: true,
			filter: {
            	type: 'list',
	        	options: [
	        		[1,'Normal'], 
	        		[2,'Urgente'], 
	        		[3,'De emergencia']
	        	]
			},
			renderer: function(value, metaData, record){
				return record.get('PRIORITY_DESC');
			}
		},
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 160,
			align: 'center',
			dataIndex: 'USER_CODE',
			text: 'Creada por usuario:',
			sortable: true,
			resizable: true,
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			}
		},
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 220,
			align: 'center',
			dataIndex: 'LC003_LEC_NUMBER',
			text: 'LecrimID',
			sortable: true,
			resizable: true,
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			}
		},
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 120,
			align: 'center',
			dataIndex: 'IN_FIELD_TYPE_VALUE',
			text: 'Tipo de</br>dato aportado',
			sortable: true,
			resizable: true,
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			}
		},
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 190,
			align: 'center',
			dataIndex: 'LC002_OFICIO_XML_ID',
			text: 'Oficio',
			sortable: true,
			resizable: true,
			filter: {
				xtype: 'fc.grid.defaultFilter',
				emptyText: '',
			}
		},
		{
			xtype: 'datecolumn',
			flex: 1,
			minWidth: 160,
			align: 'center',
			dataIndex: 'LC003_START_DATE',
			text: 'Fecha Inicio',
			sortable: true,
			resizable: true,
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
			flex: 1,
			minWidth: 160,
			align: 'center',
			dataIndex: 'LC003_END_DATE',
			text: 'Fecha Fin',
			sortable: true,
			resizable: true,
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
	],
	getColumns: function(){
		return this.columns;
	}
});
