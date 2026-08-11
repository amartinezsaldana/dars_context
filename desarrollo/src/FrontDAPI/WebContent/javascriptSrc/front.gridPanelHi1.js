/**
 * Definicion del Grid de HI1 para el m�dulo de Mandamientos Judiciales
 */

Ext.define('front.panelGridHI1', {
	extend: 'Ext.grid.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			plugins: Ext.create('Ext.grid.filters.Filters',{
				pluginId: 'hi1PluginGridId',
				menuFilterText : 'Filtros'}), //plugin para filtrar
		    collapsible: false,
		    //store: hi1.StoreGridSentRequests,
		    loadMask: true,
		    region: 'center',
			/*Utilizamos la propiedad enableTextSelection, para permitir a los
			usuarios seleccionar texto de las filas del grid*/
			viewConfig: {
			    enableTextSelection: true
			  },
			emptyText: 'No hay datos para mostrar',
			
			/**
			 * Ticket 0003154, se cambia la ordenaci�n de las columnas dinamicamente.
			 */
//			columns:[
//			{
//			     text: "Estado",
//			     dataIndex: 'HI_STATE_ID',
//			     sortable: true,
//			     align:'center',
//			     width: 75,
//				 hidden: false,
//			     filter: {
//			    	dbTable: 'HI1_REQUEST_GRID_VIEW',
//			    	type: 'list',
//			     	options: [[2,'Editando'], [3,'Enviado a Admin'], [4,'Visto por Admin'], [5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado'], [9,'Cerrado temporal']]
//			     },
//			    renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var rdhiStatus = record.get('HI_STATE_ID');
//					var rdhiStatusShow = record.get('HI_STATE_SHOW');
//					metadata.tdAttr = 'data-qtip="'+rdhiStatusShow+'" ';
//					metadata.css = 'rdhiStatus_'+rdhiStatus;
//					if(front.globalVariables.isAPI==='false'){
//						//0003126: [Gaita] Cambiar filtro de estados para que modificaci�n por rechazo solo aparezca en gaita
//						columnIndexNumber = this.visibleColumnManager.getHeaderByDataIndex('HI_STATE_ID').fullColumnIndex;
//						this.columnManager.columns[columnIndexNumber].filter.options.push([10, 'Modificaci&oacute;n enviada a Admin']);
//						this.columnManager.columns[columnIndexNumber].filter.options.push([11, 'Modificaci&oacute;n Confirmada']);
//						this.columnManager.columns[columnIndexNumber].filter.options.push([12, 'Modificaci&oacute;n Rechazada']);
//					}
//					//return rdhiStatus;
//				}
//			 },
//			 {
//			     text: "Integr.",
//			     dataIndex: 'API_STATUS_ID',
//			     sortable: false,
//			     align:'center',
//			     width: 65,
//				 hidden: false,
//				 //Deshabilita el menu para filtrar y ordenar
//				 //menuDisabled: true,
//			     filter: {
//			    	dbTable: 'HI1_REQUEST_GRID_VIEW',
//			     	type: 'list',
//			     	options: [[1,'Ok'], [2,'Pendiente'], [3,'Error']]//dynaFilters('FLOW_STATE')
//			     },
//			     renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			     {
//			    	 var apiStatus = record.get('API_STATUS_ID');
//			    	 var cspStatusShow = '';
//			    	 if( record.get('INT_CSP_MESSAGE')!='' && (record.get('CSP_STATUS_ID')==3 || record.get('CSP_STATUS_ID')==5)){
//			    		 cspStatusShow = record.get('INT_CSP_MESSAGE');
//			    	 }else{
//			    		 cspStatusShow = record.get('CSP_STATUS_SHOW');
//			    	 }
//			    	 
//			    	 var mcStatusShow = '';
//			    	 if( record.get('INT_MC_MESSAGE')!='' && record.get('MC_STATUS_ID')==1){
//			    		 mcStatusShow = record.get('INT_MC_MESSAGE');
//			    	 }else{
//			    		 mcStatusShow = record.get('MC_STATUS_SHOW');
//			    	 }
//			    	 
//			    	 var wmsStatusShow = '';
//			    	 if( record.get('INT_WMS_MESSAGE')!='' && record.get('WMS_STATUS_ID')==1){
//			    		 wmsStatusShow = record.get('INT_WMS_MESSAGE');
//			    	 }else{
//			    		 wmsStatusShow = record.get('WMS_STATUS_SHOW');
//			    	 }
//			    	 var qtip = "<b>Estado Operadora: </b>"+cspStatusShow+"</br><b>Estado WMS: </b>"+wmsStatusShow+"</br><b>Estado Centro de Monitorizaci&oacute;n: </b>"+mcStatusShow;
//			    	 metadata.tdAttr = 'data-qtip="'+qtip+'" ';
//			    	 metadata.css = 'apiRequestsStatus_'+apiStatus;
//			    	 //return rdhiStatus;
//			     }
//			 },
//	 	    {
//				text: "LIID",
//				dataIndex: 'LIID',
//				sortable: true,
//				align: 'center',
//				hidden: false,
//				width: '25%',
//				filter:  {
//					dbTable: 'HI1_REQUEST_GRID_VIEW',
//					type: 'frontFilterString'
////					type: 'string',
////					fieldType: 'string'
////,
////		            itemDefaults: {
////		                emptyText: ''
////		            }
//		        }
//			},
//			{
//	 			text: "Creado por </br> Usuario",
//	 			dataIndex: 'USER_NAME',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			filter: {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'frontFilterString'
////	 				type: 'string',
////	 				fieldType: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        }
//	 		},
//	 		{
//	 			text: "Tipo de Archivo",
//	 			dataIndex: 'HI1_FILE_TYPE_ID',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			width: '15%',
//	 			filter: {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'list',
//			     	options: [[1,'Alta'], [2,'Prorroga'], [3,'Cese']]
//	 	        },
//	 	       renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var hi1FileDesc = record.get('HI1_FILE_TYPE_DESC');
//					metadata.tdAttr = 'data-qtip="'+hi1FileDesc+'" ';
//					//metadata.css = 'rdhiStatus_'+hiStatus;
//					return hi1FileDesc;
//				}
//	 		},
//	 		{
//	 			text: "N\u00ba referencia interna",
//	 			dataIndex: 'NUM_REF_INTERNA',
//	 			sortable: true,
//	 			align: 'center',
//	 			width: '20%',
//	 			hidden: true,
//	 			dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//	 			filter:  {
//	 				type: 'frontFilterString'
////	 				type: 'string',
////	 				fieldType: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        }
//	 		},
//	 		{
//	 			text: "N\u00ba procedimiento",
//	 			dataIndex: 'PROCEDURE_NUMBER',
//	 			sortable: true,
//	 			align: 'center',
//	 			width: '18%',
//	 			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//	 			hidden: true,
//	 			filter:  {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'frontFilterString'
////	 				type: 'string',
////	 				fieldType: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        }
//	 		},
//			{
//		        text: "Original </br> Mandamiento",
//		        dataIndex: 'ORIGINAL_WARRANT_DATE',
//		        sortable: true,
//		        align:'center',
//				hidden: false,
//				filter: {
//					//DBtable -> tabla sobre la que realizar el filtrado
//					dbTable: 'HI1_REQUEST_GRID_VIEW',
//	            	type: 'boolean',	
//	            	noText: 'No',
//	            	yesText: 'Si',
//	            	defaultValue: null
//		        },
//		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//		        	//Comprobamos el valor de la fecha para devolver en el grid un si, en caso de que sea distinto de nulo, si no, devolveremos un no
//					var originalWarrant = 'No';
//					if(record.get('ORIGINAL_WARRANT_DATE')!=null){
//						originalWarrant = 'Si';
//					}					
//					return originalWarrant;
//				}
//		    },
////		    {
////				text: "C&oacute;digo de Grupo",
////				dataIndex: 'COD_GRUPO',
////				sortable: true,
////				align: 'center',
////				//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
////		        width: '18%',
////				hidden: false,
////				filter:  {
////					dbTable: 'HI1_REQUEST_GRID_VIEW',
////					type: 'string',
////		            itemDefaults: {
////		                emptyText: ''
////		            }
////		        }
////			},
//		    {
//				text: "C&oacute;digo de Grupo",
//				dataIndex: 'READABLE_COD_GRUPO',
//				sortable: true,
//				align: 'center',
//				//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//		        width: '18%',
//				hidden: false,
//				filter:  {
//					dbTable: 'HI1_REQUEST_GRID_VIEW',
//					type: 'frontFilterString'
////					type: 'string',
////		            itemDefaults: {
////		                emptyText: ''
////		            }
//		        }
//			},
//	 		{
//	 			text: "N\u00ba mandamiento judicial",
//	 			dataIndex: 'WARRANT_ID_XML',
//	 			sortable: true,
//	 			align: 'center',
//	 			width: '20%',
//	 			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//	 			hidden: true,
//	 			filter:  {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'frontFilterString'
////	 				type: 'string',
////	 				fieldType: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        }
//	 		},
//	 	    {
//	 	        text: "Operadora",
//	 	        dataIndex: 'CSP_SHOW',
//	 	        sortable: true,
//	 	        align:'center',
//	 	        width: '13%',
//	 			hidden: false,
//	 	        filter: {
//	 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	        	type: 'frontFilterString'
////	 	        	type: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        },
//	 	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//	 			{
//	 				var cspShow = record.get('CSP_SHOW');				
//	 				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
//	 				return value;
//	 			}
//	 	    },
////		    {
////		        text: "Prioridad",
////		        dataIndex: 'HI1_PRIORITY_DESC',
////		        sortable: true,
////		        align:'center',
////				hidden: true,
////				dbTable: 'HI1_PRIORITIES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
////		        filter: {
////		        	type: 'list',
////		        	options: [['Normal', 'Normal'], ['Urgente', 'Urgente']]
////		        },
////		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
////				{
////					var priorityShow = record.get('HI1_PRIORITY_DESC');				
////					metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
////					/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
////					 * ID que hacemos a trav�s del dataIndex del store del grid.*/
////					value=priorityShow;
////					return value;
////				}
////		    },
//	 	   {
//		        text: "Prioridad",
//		        dataIndex: 'HI1_PRIORITY_ID',
//		        sortable: true,
//		        align:'center',
//				hidden: true,
//		        filter: {
//					//DBtable -> tabla sobre la que realizar el filtrado
//					dbTable: 'HI1_REQUEST_GRID_VIEW',
//	            	type: 'list',
//		        	options: [[0,'Normal'], [1,'Urgente']]
//		        },
//		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var priorityShow = record.get('HI1_PRIORITY_DESC');				
//					metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
//					/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
//					 * ID que hacemos a trav�s del dataIndex del store del grid.*/
//					value=priorityShow;
//					return value;
//				}
//		    },
//		    {
//	 			text: "Peticion",
//	 			dataIndex: 'HI1_REQUEST_TYPE_ID',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			width: '20%',
//	 			filter: {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'list',
//	 				options: [[1,'Email'], [2,'Internet'], [3,'Interceptacion Telefonica']]
//	 	        },
//	 	        renderer: function(value, metadata, record, rowIndex, colIndex, store){
//					var input = record.get('HI1_REQUEST_TYPE_NAME');
//					var catalog = record.get('CR_SHOW');
//					metadata.tdAttr = 'data-qtip="'+catalog+'" ';
//					metadata.css = input.toLowerCase()+'InputField';
//					return input;
//	 	        }
//	 		},   
//	 	   {
//	 			text: "Tipo de Dato Aportado",
//	 			dataIndex: 'INTERCEPTION_CRITERIA_ID',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			width: '20%',
//	 			filter: {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'list',
//	 				options: [[524288,'Email'], [1048576,'Internet'], [1,'Fijo'],[2,'IMSI'], [4,'IMEI'], [8,'Movil']]
//	 	        },
//		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var input = record.get('INPUT_FIELD_TYPE_VALUE');
//					metadata.tdAttr = 'data-qtip="'+input+'" ';
//					//metadata.css = input.toLowerCase()+'InputField';
//					return input;
//				}
//	 		},
//	 	   {
//	 			text: "Dato Aportado",
//	 			dataIndex: 'INPUT_FIELD_VALUE',
//	 			sortable: true,
//	 			align: 'center',
//	 			width: '20%',
//	 			hidden: false,
//	 			filter: {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'frontFilterString'
////	 	        	type: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        },
//		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var input = record.get('INPUT_FIELD_VALUE');
//					metadata.tdAttr = 'data-qtip="'+input+'" ';
//					metadata.css = input.toLowerCase()+'InputField';
//					return value;
//				}
//	 		},
//	 		{
//	 	        text: "Fecha de creaci\u00F3n",
//	 	        dataIndex: 'CREATION_DATE',
//	 	        xtype: 'datecolumn',
//	 	        sortable: true,
//	 	        align:'center',
//	 			hidden: false,
//	 			width: '20%',
//	 	        format: 'd/m/Y H:i:s',
//	 	        filter: {
//	 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	        	type: 'date',
//	 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	        }
//	 	    },
//	 	    {
//	 	    	text: "Fecha de inicio",
//	 	    	dataIndex: 'START_DATE',
//	 	    	xtype: 'datecolumn',
//	 	    	sortable: true,
//	 	    	align:'center',
//	 	    	hidden: true,
//	 	    	width: '20%',
//	 	    	//flex: 1,
//	 	    	format: 'd/m/Y H:i:s',
//	 	    	filter: {
//	 	    		dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	    		type: 'date',
//	 	    		fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	    	}
//	 	    },
//	 	    {
//	 	    	text: "Fecha de fin",
//	 	    	dataIndex: 'END_DATE',
//	 	    	xtype: 'datecolumn',
//	 	    	sortable: true,
//	 	    	align:'center',
//	 	    	hidden: true,
//	 	    	width: '20%',
//	 	    	//flex: 1,
//	 	    	format: 'd/m/Y H:i:s',
//	 	    	filter: {
//	 	    		dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	    		type: 'date',
//	 	    		fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	    	}
//	 	    },
//
//	 	    {
//	 	    	text: "Fecha de Creaci&oacute;n del Mandamiento",
//	 	    	dataIndex: 'WARRANT_CREATION_DATE',
//	 	    	xtype: 'datecolumn',
//	 	    	sortable: true,
//	 	    	align:'center',
//	 	    	hidden: true,
//	 	    	width: '20%',
//	 	    	format: 'd/m/Y H:i:s',
//	 	    	filter: {
//	 	    		dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	    		type: 'date',
//	 	    		fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	    	}
//	 	    },
//	 	    {
//	 	    	text: "Fecha del mandamiento",
//	 	    	dataIndex: 'WARRANT_DOCUMENT_DATE',
//	 	    	xtype: 'datecolumn',
//	 	    	sortable: true,
//	 	    	align:'center',
//	 	    	hidden: false,
//	 	    	width: '20%',
//	 	    	format: 'd/m/Y H:i:s',
//	 	    	filter: {
//	 	    		dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	    		type: 'date',
//	 	    		fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	    	}
//	 	    }
//	 	    
//	 	    ],
			
			columns: getWarrantILCGridColumns(),
			
	 	    listeners:{
 				beforeRender: function(){
 					  agregarUnidadEspecialidad(me,'READABLE_COD_GRUPO');
 				},
	 	    	rowdblclick: function(grid, record, trElement, rowIndex, evt){				//Evento del doble click en el grid
	         		
	         		//Marcamos la fila seleccionada para no perdir el checkbox tras hacer dobleclick
	         		grid.getSelectionModel().select(rowIndex);
	         		var gridId = grid.id;
	         		//Tras mostrar la ventana si el estado de la peticion es 'Enviada al administrador' si el usuario
	         		//que visualiza a peticion es un administrador, la actualizarmos a vista por admin.
             		if(record.data.HI_STATE_ID==front.globalVariables.hiStatePteValidar){
             			if(ad.actionVariables.MJConfirmarPetIlc){
             				actualizarHi1State(record.data.HI1_REQUEST_PK_ID, front.globalVariables.hiStateVistoAdmin);
             			}
             		}
             		
             		var editingUserName = null;	
            		var title = 'Datos de la Petici&oacute;n: '+record.data.LIID;
            		var panelId = this.attributes.panelId;
            		var originGridItemId = this.attributes.originGridItemId;
            		
            		//Comprobamos si hay algun usuario editando la peticion actualmente
            		Ext.Ajax.request({
            			url : "/Hi1ControlModule/GetHi1RequestEditingUser" ,
            			method: 'POST',
            			params: {
            				hi1RequestPkId: record.data.HI1_REQUEST_PK_ID,
	        				userName: front.globalVariables.userName
            			},
            			success: function(result,request){
            				var json = doJSON(result.responseText);

            				if(json.success)
            				{
            					editingUserName = getParametro(json.parametros, "editingUserName");
            				}											
            			},
            			failure: function (result,request){
            				Ext.Ajax.request({
            					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar al obtener el estado de la peticion&audit=false',
            					method: 'POST'
            				});  
            			}, 
            			callback: function(result,request){
            				//Comprobamos si se ha encontrado algun usuario
            				if(editingUserName!==null){
            					title += '&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;'+"<img border='0' src='/FrontDAPI/images/editingTitle.png' />"+'&emsp;El usuario <strong>'+editingUserName.valor+'</strong> est&aacute; editando esta petici&oacute;n';
            				}
		             		//Definimos la ventana de visualizacion de datos de las peticiones
			         		Ext.create('Ext.window.Window',{
			         		    title: title,
			         		    id: grid.id+'_datosPeticion',
			         		    closeAction:'destroy',
			         		   /*renderizamos la ventana contra el panel completo del grid en lugar del panel interior de las filas*/
			        		    renderTo: panelId,//grid.up('panel').id,
			         		    resizable: false,
			         		    maximizable: false,
			         		    draggable:false,
			         		    monitorResize:true,
			         		    layout: 'border',
			         		    items: [
		         		            //Va a tener 3 elementos adicionales
		         		            //El formulario con sus datos
		         		            //getHi1DataFormPanel(record, gridId, grid.id+'_datosPeticion'),
		         		            //front.hi1OpenForm(record, gridId, grid.id+'_datosPeticion'),
		         		            front.hi1OpenForm(record, gridId, grid.id+'_datosPeticion', originGridItemId),		         		            
		         		            //El campo de texto para Rechazar en caso de que le damos al boton de Rechazar
		         		            //rejectComment = Ext.create('hi1RejectFormPanel', {
		         		           rejectComment = Ext.create('front.hi1RejectFormPanel', {
		         		            	id:grid.id+'_rejectFormPanel',
		         		            	region: 'south',
		         		            	attributes:{
		         		            		gridId: grid.id
		         		            	}
		         		            }),
		         		         //tabPanel que contendra el grid de peticiones duplicadas y el pdf del mandamiento.
	    	    		    		Ext.create('front.hi1duplicateReq.tabPanel', {
	    	    		    			height: '35%',
	    	    		    			items: [	
	    	    		    			        Ext.create( 'front.panel.PDF',{
	    	    		    			        	id: grid.id+'_PDF_panel',	    	    		    			        	
	    	    		    			        	attributes:{
	    	    		    			        		//Pasamos como parametro el warrant_attach_id
	    	    		    			        		warrant_id: record.get('WARRANT_ATTACHMENT_ID')
	    	    		    			        	} 
	    	    		    			        })										
	    	    		    			        ]
	    	    		    		})
	    	    		    		,
		         		            //Un campo oculto que nos dara el ESTADO PREVIO
		         		            {
			   		        			 xtype: 'numberfield',
			   		        			 id: grid.id+'_hi1PrevStatus',
			   		        			 name: 'PREV_STATUS',
			   		        			 labelSeparator : "",
			   		        			 hidden: true,
			   		        			 allowBlank: true
		   		    				 }        		            
			         		      ],       
			         		    listeners:{
			         			    beforeclose: function(window,eOpts){	
			         					//Al cerrar la ventana, si devolvemos la peticion a su estado anterior en caso de haber cambiado su estado a editando.
			        					var reqState = Ext.getCmp(grid.id+'_hi1PrevStatus').getValue();
//		
//			        					//Si estaba siendo editada la movemos a pendiente validar.
//			        					if(reqState===front.globalVariables.hiStateEditando){
//			        						reqState = front.globalVariables.hiStatePteValidar;
//			        					}
//			        					//Si el estado es Pendiente Validar y el usuario es administrador cambiaremos el estado a Visto por el Admin.
//			        					if (reqState == front.globalVariables.hiStatePteValidar && ad.actionVariables.MJConfirmarPetIlc){
//		        							reqState = front.globalVariables.hiStateVistoAdmin;
//			        					}
		        						if(reqState >= front.globalVariables.hiStateEditando && reqState <= front.globalVariables.hiStateCerrado){
//		        							actualizarHi1StateAndDelEditingUser(record.data.HI1_REQUEST_PK_ID, reqState, '');
		        							rollbackHiState(record.data.HI1_REQUEST_PK_ID, front.auditVariables.ILC_MODULE);
		            					}	        					
			            				//grid.unmask();
			            				//Refrescamos el grid
			            				//Ext.getCmp('hi1GridId'+front.globalVariables.formOrGrid).getStore().load();
			            				var panel = Ext.getCmp(grid.up('window').id);
		    	    			    	panel.unmask();
			         				},
			         				beforerender:function(window,eOpts){
			         					if (record.data.HI1_FILE_TYPE_DESC == "Prorroga"){
			         						this.setTitle('Datos de la prorroga: '+record.data.LIID);
			         					} else if (record.data.HI1_FILE_TYPE_DESC == "Cese"){
			         						this.setTitle('Datos del cese: '+record.data.LIID);
			         					}
		
			         					//grid.mask();
			         					//window.setWidth((hi1.globalVariables.windowsWidth *9.5)/10);
			         					//window.setHeight((hi1.globalVariables.windowsHeight*9.5)/10);
			         					var panel = Ext.getCmp(grid.up('window').id);
		    	    			    	panel.mask();
		    	    					window.setWidth(panel.getWidth());
		    	    					window.setHeight(panel.getHeight());
			         					
			         					if(record.data.HI_STATE_ID != front.globalVariables.hiStateRechazado){
			        						//Si el estado es distinto de rechazado el panel de rechazo no aparecer� para ningun usuario
			        						rejectComment.collapse();   
			        		    		}else{
			        		    			//Si el estado es rechazado mostraremos el panel en modo lectura y sin boton de enviado.
			        		    			rejectComment.expand();
			        		    			Ext.getCmp(rejectComment.id+'_rejectTextArea').setEditable(false);
			        		    			Ext.getCmp(rejectComment.id+'_rejectTextArea').setReadOnly(true);
			        		    			Ext.getCmp(rejectComment.id+'_aceptarRechazo').hide();
			        		    		}
			         					
			         				}
			         		    }
			         		}).show();
            			}

            		});
	         	}
	 	    },
	 	    
	 	// ACTUALIZADO para el ticket 4839
	 	   viewConfig : {
	 		  enableTextSelection: true,
	 		    listeners : {
	 		     refresh : function (dataview) {
	 		      Ext.each(dataview.panel.columns, function (column) {
	 		       if (column.autoSizeColumn === true)
	 		        column.autoSize();
	 		      })
	 		     }
	 		    }
	 		   },
	 	    
		    tools:[
		            {
		                type:'refresh',
		                tooltip: 'Actualizar',
		                handler: function () {
		             	   reloadGridByComponentId(this.up('grid').id);
		                }
		            },
		            {
		                type:'clearFilter',
		                tooltip: 'Limpiar filtros',
		                handler: function () { 
		             	   Ext.getCmp(this.up('grid').id).filters.clearFilters();
		             	   reloadGridByComponentId(this.up('grid').id);//Cargamos de nuevo los datos para mostrar solo los correspondientes a esa pagina
		                }
		            }
		        ]
		});
		me.callParent(arguments);
	}
});

/*Funcion utilizada para recargar el grid cuya id pasamos como parametro*/
function reloadGridByCompId(gridId){

	Ext.getCmp(gridId).store.load();
}