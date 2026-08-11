/* Definicion del grid para LE */

/*Funcion utilizada para recargar el grid cuya id pasamos como parametro*/
function reloadGridByCompId(gridId){

	Ext.getCmp(gridId).store.load();
}	

/**le.globalVariables.formOrGrid variable global que usaremos para definir dinamicamente los ids tanto del grid, como de todos aquellos
 * componentes que están contenidos dentro del mismo, lo formaremos mediante concatenacion de ids.
 */

Ext.define('le.Grid', {
	extend: 'Ext.grid.Panel',
	initComponent: function () {
		var me = this;
		/*Solucion para los problemas de visualizacion de los Qtip*/
		if(Ext.isIE9) {    
			Ext.override(Ext.layout.container.Auto, {
				measureContentWidth: function() {
					var width = this.callParent(arguments);
					return ++width;
				}
			});
		}
		Ext.apply(me, {
			plugins: Ext.create('Ext.grid.filters.Filters',{
				pluginId: 'lePluginGridId'+le.globalVariables.formOrGrid,
				menuFilterText : 'Filtros'}
			), //plugin para filtrar
			id: 'leGridId'+le.globalVariables.formOrGrid,
			tabIndex: 'leGridId'+le.globalVariables.formOrGrid,
			anchor:'100% 100%',
			collapsible: false,
			loadMask: true,
			autoScroll: true,
			region: 'center',
			bodyPadding: 10,
			/*Utilizamos la propiedad enableTextSelection, para permitir a los
	usuarios seleccionar texto de las filas del grid*/
			viewConfig: {
				enableTextSelection: true
			},
			emptyText: 'No hay datos para mostrar',
			selModel: { 
				allowDeselect: false,
				mode: 'SINGLE',
				showHeaderCheckbox: false,
		        listeners: {
		            selectionchange: function(sm, selections) {
		            	//comprobamos si hay algun elemento seleccionado
		            	if(selections.length>0){
		            		checkIfLeIsDownloable(me);
		            	}else{
		            		me.down('component[itemId/="leDownloadButton"]').disable();
		            	}
		            }
		        }
		    },
			columns:[
			         {
			        	 text: "Estado",
			        	 dataIndex: 'LE_STATE_ID',
			        	 sortable: true,
			        	 align:'center',
			        	 width: '10%',
			        	 hidden: false,
			        	 dbTable: 'DWMS_LEGAL_EVIDENCES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			        	 filter: {
			        		 type: 'list',
			        		 options: [ [1,'Pendiente'], [2,'En Curso'], [3,'Finalizada'], [4,'Error'], [5,'Borrador']]
			        	 },
			        	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			        	 {
			        		 var leStateId = record.get('LE_STATE_ID');
			        		 var arr= [ 'Pendiente', 'En Curso','Finalizada','Error','Borrador'];
			        		 var leState = arr[leStateId-1];
			        		 leState = leState.replace(/\s+/g, '');
			        		 leState = leState.replace('(','');
			        		 leState = leState.replace(')','');
			        		 metadata.tdAttr = 'data-qtip="'+leState+'" ';
			        		 metadata.css = leState.toLowerCase()+'LeState';
			        	 }
			         },
			         {
			        	 text: "N\u00ba referencia LE",
			        	 dataIndex: 'LE_REFERENCE_NUMBER',
			        	 sortable: true,
			        	 align: 'center',
			        	 width: '20%',
			        	 hidden: false,
			        	 dbTable: 'DWMS_LEGAL_EVIDENCES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			        	 filter:  {
			        		 type: 'frontFilterString'
//			        		 type: 'string',
//			        		 fieldType: 'string',
//			        		 itemDefaults: {
//			        			 emptyText: ''
//			        		 }
			        	 }
			         },
			         {
			        	 text: "Fecha de creaci\u00F3n",
			        	 dataIndex: 'LE_DATE',
			        	 xtype: 'datecolumn',
			        	 sortable: true,
			        	 width: '20%',
			        	 align:'center',
			        	 hidden: false,
			        	 dbTable: 'DWMS_LEGAL_EVIDENCES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			        	 format: 'd/m/Y H:i:s',
			        	 filter: {
			        		 type: 'date',
			        		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			        	 }
			         },
			         {
			        	 text: "Ruta de almacenamiento",
			        	 dataIndex: 'LE_FILE_PATH',
			        	 sortable: true,
			        	 align:'left',
			        	 width: 500,
			        	 hidden: false,
			        	 dbTable: 'DWMS_LEGAL_EVIDENCES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			        	 filter: {
			        		 type: 'frontFilterString'
//			        		 type: 'string',
//			        		 itemDefaults: {
//			        			 emptyText: ''
//			        		 }
			        	 }
			         }
			         ]
			,
			tools:[
			       {
			    	   type:'refresh',
			    	   tooltip: 'Actualizar',
			    	   handler: function () {
			    		   reloadGridByCompId('leGridId'+le.globalVariables.formOrGrid);
			    	   }
			       },
			       {
			    	   type:'clearFilter',
			    	   tooltip: 'Limpiar filtros',
			    	   handler: function () { 
			    		   Ext.getCmp('leGridId'+le.globalVariables.formOrGrid).filters.clearFilters();
			    		   reloadGridByCompId('leGridId'+le.globalVariables.formOrGrid);        	   
			    	   }
			       }
			       ]
			,
			dockedItems: [
		                  {
		                 	itemId : 'leGridToolbarButton', 
		             	    xtype: 'toolbar',
		             	    dock: 'left',
		             	    padding: '10 0 0 0',
		             	    //solo se muestra si tenemos permisos de descarga
		             	    hidden: !ad.actionVariables.ADActionDescargarEL,
		             	    items: [ 
									//Botón para descargar una evidencia legal seleccionada
									Ext.create('front.button', {
										itemId:'leDownloadButton', 
										cls:'le.grid.button.btnDownloadLe',
										iconCls:'gridDownloadLe', 
										scale: 'large', 
										disabled: true,
										tooltip: front.multilanguage.Le.downloadLeButtonTooltip[front.language],
										handler : function() {
											downloadLe(me);
										}})
		             	             ]
		                  }
		                  ]
		});
		me.callParent(arguments);
	}
});


