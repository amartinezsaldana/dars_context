/* Definicion del grid para HIA */

/**front.globalVariables.formOrGrid variable global que usaremos para definir dinamicamente los ids tanto del grid, como de todos aquellos
 * componentes que est�n contenidos dentro del mismo, lo formaremos mediante concatenacion de ids.
 */
Ext.define('front.panelGridHIA', {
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
		pluginId: 'frontPluginGridId',
		menuFilterText : 'Filtros'}), //plugin para filtrar
    collapsible: false,
    autoScroll: true,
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
//    columns:[
//		{
//			text: "Estado de</br>monitorizaci\u00f3n",
//			dataIndex: 'RDHI_STATE',
//			sortable: true,
//			align: 'center',
//			//dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//			filter: {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//		    	type: 'list',
//		    	/*No esta incluido el estado 1: Borrador, ya que actualmente no tiene ning�n uso.*/
//		    	options: [ [2,'Editando'], [3,'Enviado al Administrador'], [4,'Visto por Administrador'] ,[5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado']]
//		    },
//		    renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var rdhiStatus = record.get('HI_STATE_SHOW');
//				var rdhiStatusId = record.get('RDHI_STATE');
//				metadata.tdAttr = 'data-qtip="'+rdhiStatus+'" ';
//				metadata.css = 'rdhiStatus_'+rdhiStatusId;
//				//return rdhiStatus;
//			}
//		
//		},
//		{
//	        text: "Fecha de creaci\u00F3n",
//	        dataIndex: 'CREATION_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//	        //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//	        width: '16%',
//	        format: 'd/m/Y H:i:s',
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//	        text: "Estado",
//	        dataIndex: 'FLOW_STATE_ID',
//	        sortable: true,
//	        align:'center',
//	        width: 65,
//			hidden: false,
//	        //dbTable: 'FLOW_STATES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'list',
//	        	options: [[0,'Borrador'], [1,'Enviado'], [2,'Activo'], [3,'Respuesta Incompleta Recibida'], [4,'Respuesta Completa Recibida'], [5,'Cerrado'], [6,'Cancel Enviado'], [7,'Cerrado (Cancelado)'], [8,'Cerrado (Error)'],[11,'Cerrado (Rechazado)']]//dynaFilters('FLOW_STATE')
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var flowState = record.get('FLOW_STATE_SHOW').replace(/\s+/g, '');
//				flowState = flowState.replace('(','');
//				flowState = flowState.replace(')','');
//				metadata.tdAttr = 'data-qtip="'+record.get('FLOW_STATE_SHOW')+'" ';
//				metadata.css = flowState.toLowerCase()+'RequestState';
//			}
//	    },
//	    {
//			text: "Dato Aportado",
//			dataIndex: 'INPUT_FIELD_VALUE',
//			sortable: true,
//			align: 'center',
//	        width: '20%',
//			hidden: false,
//			filter: {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////				itemDefaults: {
////	                emptyText: ''
////	            }
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var input = record.get('QTIP');
//				input = input.replace('(','');
//				input = input.replace(')','');
//				metadata.tdAttr = 'data-qtip="'+input+'" ';
//				metadata.css = input.toLowerCase()+'InputField';
//				return value;
//			}
//		},
//		{
//	        text: "Petici\u00F3n",
//	        dataIndex: 'CR_PREALTA',
//	        sortable: true,
//	        align:'center',
//	        width: '13%',
//			hidden: false,
//	        //dbTable: 'CATALOGUE_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'frontFilterString'
////	        	type: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var cspShow = record.get('CATALOGUE_REQUEST_SHOW');				
//				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
//				return value;
//			}
//	    },
//		{
//	        text: "Operadora",
//	        dataIndex: 'CSP_SHOW',
//	        sortable: true,
//	        align:'center',
//	        width: '13%',
//			hidden: false,
//	        //dbTable: 'CSPS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'frontFilterString'
////	        	type: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var cspShow = record.get('CSP_SHOW');				
//				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
//				return value;
//			}
//	    },
//	    {
//			text: "C&oacute;digo de Grupo",
//			dataIndex: 'READABLE_COD_GRUPO',
//			sortable: true,
//			align: 'center',
//			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//	        width: '18%',
//			hidden: false,
//			filter:  {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//		},
//		{
//			text: "N\u00ba procedimiento",
//			dataIndex: 'PROCEDURE_NUMBER',
//			sortable: true,
//			align: 'center',
//			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//	        width: '18%',
//			hidden: false,
//			//dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//			filter:  {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////				fieldType: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//		},
//		{
//	        text: "Prioridad",
//	        dataIndex: 'PRIORITY_ID',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//			//dbTable: 'SENT_REQUESTS',
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//            	type: 'list',
//	        	options: [[1,'Normal'], [2,'Urgente'], [3,'De emergencia']]
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var priorityShow = record.get('PRIORITY_DESC');				
//				metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
//				/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
//				 * ID que hacemos a trav�s del dataIndex del store del grid.*/
//				value=priorityShow;
//				return value;
//			}
//	    },
//	    {
//	        text: "Creada por </br> Usuario",
//	        dataIndex: 'USER_NAME',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//			//dbTable: 'SENT_REQUESTS',
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'frontFilterString'
////	        	type: 'string',
////				fieldType: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//	    },
//		{
//	        text: "Original </br> Mandamiento",
//	        dataIndex: 'ORIGINAL_WARRANT_DATE',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//			//dbTable: 'WARRANTS',
//			filter: {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//            	type: 'boolean',	
//            	noText: 'No',
//            	yesText: 'Si',
//            	defaultValue: null
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//	        	//Comprobamos el valor de la fecha para devolver en el grid un si, en caso de que sea distinto de nulo, si no, devolveremos un no
//				var originalWarrant = 'No';
//				if(record.get('ORIGINAL_WARRANT_DATE')!=null){
//					originalWarrant = 'Si';
//				}
//				
//				return originalWarrant;
//			}
//	    },
//	    {
//			text: "DR ID",
//			dataIndex: 'REQUEST_NUMBER',
//			sortable: true,
//			//dbTable: 'SENT_REQUESTS',
//			align: 'center',
//			hidden: false,
//	        width: '25%',
//			filter:  {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////				fieldType: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//		},
//		/// A partir de aqui, las columnas ya no van a ser visibles
//		
//		{
//			text: "N\u00ba referencia interna",
//			dataIndex: 'NUM_REF_INTERNA',
//			sortable: true,
//			align: 'center',
//	        width: '20%',
//			hidden: true,
//			//dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//			filter:  {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////				fieldType: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//		},
//		{
//			text: "N\u00ba mandamiento judicial",
//			dataIndex: 'WARRANT_ID_XML',
//			sortable: true,
//			align: 'center',
//			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//	        width: '20%',
//			hidden: true,
//			//dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//			filter:  {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////				fieldType: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//		},    
//		{
//			text: "Tipo de Dato Aportado",
//			dataIndex: 'IN_FIELD_TYPE_SHOW',
//			sortable: true,
//			align: 'center',
//	        width: '20%',
//			hidden: true,
//			//dbTable:'INPUT_FIELD_TYPES',
//			filter: {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var input = record.get('IN_FIELD_TYPE_SHOW');
//				metadata.tdAttr = 'data-qtip="'+input+'" ';
//				return value;
//			}
//		},
//		
//	    {
//	        text: "Fecha de inicio",
//	        dataIndex: 'START_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: true,
//			width: '20%',
//	        //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//	        format: 'd/m/Y H:i:s',
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//	        text: "Fecha de fin",
//	        dataIndex: 'END_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: true,
//			width: '20%',
//	        //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//	        format: 'd/m/Y H:i:s',
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//	        text: "Fecha de Creaci&oacute;n del Mandamiento",
//	        dataIndex: 'WARRANT_CREATION_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: true,
//			width: '20%',
//	        //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//	        format: 'd/m/Y H:i:s',
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//	        text: "Fecha del mandamiento",
//	        dataIndex: 'WARRANT_DOCUMENT_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//			width: '20%',
//	        //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//	        format: 'd/m/Y H:i:s',
//	        filter: {
//	        	dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//			text: "Estado </br> solicitado",
//			dataIndex: 'REQUEST_STATUS_ID',
//			sortable: true,
//			align: 'center',
//			hidden: true,
//			//dbTable: 'REQUEST_STATUS',
//			filter: {
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'list',
//	        	options: [[0,'Estado Solicitado'], [1,'Preparado'], [2,'Resultado Incompleto Preparado'], [3,'No Preparado'], [4,'Error'], [5,'En Entrega'], [6,'Request ID Invalido']]
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var StatusRequested = record.get('REQUEST_STATUS_SHOW').replace(/\s+/g, '');
//				StatusRequested = StatusRequested.replace('(','');
//				StatusRequested = StatusRequested.replace(')','');
//				metadata.tdAttr = 'data-qtip="'+StatusRequested+'" ';
//				metadata.css = StatusRequested.toLowerCase()+'StatusRequested';
//			}
//		}
//    ],
	
	/************---------------------------------------------------------*/
	
    columns: getWarrantDRGridColumns()
	,
	
	/************---------------------------------------------------------*/
	
    listeners:{
			beforeRender: function(){
				  agregarUnidadEspecialidad(me,'READABLE_COD_GRUPO');
			  },
        rowdblclick: function(grid, record, trElement, rowIndex, evt){				//Evento del doble click en el grid
    		
    		//Marcamos la fila seleccionada para no perdir el checkbox tras hacer dobleclick
    		grid.getSelectionModel().select(rowIndex);

    		//Tras mostrar la ventana si el estado de la peticion es 'Enviada al administrador' si el usuario
    		//que visualiza a peticion es un administrador, la actualizarmos a vista por admin.
    		if(record.data.RDHI_STATE==front.globalVariables.hiStatePteValidar){
    			if(ad.actionVariables.MJConfirmarPetCd){
    				actualizarRdhiStatus(record.data.REQUEST_NUMBER, front.globalVariables.hiStateVistoAdmin);
    			}
    		}
    		
    		var editingUserName = null;	
    		var title = 'Datos de la Petici&oacute;n: '+record.data.REQUEST_NUMBER;
    		var panelId = this.attributes.panelId;
    		var originGridItemId = this.attributes.originGridItemId;
    		//Comprobamos si hay algun usuario editando la peticion actualmente
    		Ext.Ajax.request({
    			url : "/RdhiControlModule/GetRequestEditingUser" ,
    			method: 'POST',
    			params: {
    				request_number: record.data.REQUEST_NUMBER,
    				connected_user: front.globalVariables.userName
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
    					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la peticion al cambiar el usuario propietario&audit=false',
    					method: 'POST'
    				});  
    			}, 
    			callback: function(result,request){
    				//Comprobamos si se ha encontrado algun usuario
    				if(editingUserName!==null){
    					title += '&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;'+"<img border='0' src='/FrontDAPI/images/editingTitle.png' />"+'&emsp;El usuario <strong>'+editingUserName.valor+'</strong> est&aacute; editando esta petici&oacute;n';
    				}
    				
    				var requestWindow = Ext.create('Ext.window.Window',{
    	    		    title: title,
    	    		    id: grid.id+'_datosPeticion',
    	    		    closeAction:'destroy',
    	    		    itemId: 'ventanaDWMS',
    	    		    /*renderizamos la ventana contra el panel completo del grid 
    	    		     * en lugar del panel interior de las filas*/
    	    		    renderTo: panelId,//grid.up('window').id,
    	    		    resizable: false,
    	    		    maximizable: false,
    	    		    draggable:false,
    	    		    monitorResize:true,
    	    		    layout: 'border',
    	    		    region: 'center',
    	    		    constrain : true,
    	    		    maximized: true,
    	    		    items: [    
    	    		            getDataDrFormPanel(record, grid.id, originGridItemId)
    	    		            ,
    	    		            rejectComment = Ext.create('rejectFormPanel', {
    	    		    			id:grid.id+'_rejectFormPanel',
    	    		    			region: 'south',
    			    				attributes:{
    			    					 gridId: grid.id
    			    				}	
    	    		    		}),
    	    		    		//tabPanel que contendra el grid de peticiones duplicadas y el pdf del mandamiento.
    	    		    		Ext.create('front.duplicateReq.tabPanel', {
    	    		    			items: [	
    	    		    			        Ext.create( 'front.panel.PDF',{
    	    		    			        	id: grid.id+'_PDF_panel',
    	    		    			        	constraintTo: grid.id+'_datosPeticion',
    	    		    			        	attributes:{
    	    		    			        		//Pasamos como parametro el warrant_attach_id
    	    		    			        		warrant_id: record.get('WARRANT_ATTACHMENT_ID')
    	    		    			        	} 
    	    		    			        })										
    	    		    			        ]
    	    		    		})
    	    		    		,
    	    		    		{
    	    		            	xtype: 'numberfield',
    	    		            	id: grid.id+'_prevStatus',
    	    		            	name: 'PREV_STATUS',
    	    		            	labelSeparator : "",
    	    		            	hidden: true,
    	    		            	allowBlank: true
    	    		    		}
    	    		            ],       
    	    		    listeners:{
    	    			    beforeclose: function(window,eOpts){

    	    					//Al cerrar la ventana, si devolvemos la peticion a su estado anterior en caso de haber cambiado su estado a editando.
    	    					var reqState = Ext.getCmp(grid.id+'_prevStatus').getValue();
    	    					if(reqState === front.globalVariables.hiStateEditando){
    	    						reqState=front.globalVariables.hiStatePteValidar;
    	    					}
    	    					
    	    					//Si el estado es Pendiente Validar y el usuario es administrador cambiaremos el estado a Visto por el Admin.
    	    					if (reqState == front.globalVariables.hiStatePteValidar && ad.actionVariables.MJConfirmarPetCd){
    								reqState = front.globalVariables.hiStateVistoAdmin;
    	    					}
    	    					
    	    					if(reqState >= 2 && reqState <= 8){
//    	        					actualizarRdhiStatus(record.data.REQUEST_NUMBER, reqState);
    	        					rollbackHiState(record.data.SENT_REQUEST_PK_ID, front.auditVariables.CD_MODULE);
    	    					}
    	    			    	var panel = Ext.getCmp(grid.up('window').id);
    	    			    	//Ponemos un zIndex para poder realiza el unmask
    	    			    	//panel.setZIndex(80000);
    	    			    	panel.unmask();
    	    			    	//panel.enable();
    	    					//grid.unmask();
    	    					reloadGridByCompId(grid.id);
    	    				},
    	    				beforerender:function(window,eOpts){
    	    					var panel = Ext.getCmp(grid.up('window').id);
    	    			    	panel.mask();
    	    			    	//panel.disable();
    	    					//grid.mask();
    	    			    	//window.setStyle({'z-index': '80000'});
    	    			    	//window.getEl().setStyle('z-index','80000');
    	    					window.setWidth(panel.getWidth());
    	    					window.setHeight(panel.getHeight());
    	    					
    	    					if(record.data.RDHI_STATE!=front.globalVariables.hiStateRechazado){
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
    				
    	    		//Configuramos los zIndex para que la ventana de la peticion este siempre arriba
    	    		//var warrantWindow = Ext.getCmp(grid.up('window').id);
    	    		//warrantWindow.setZIndex(80);
    	    		//requestWindow.setZIndex(80000);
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
        	   reloadGridByCompId(this.up('grid').id);
           }
       },
       {
           type:'clearFilter',
           tooltip: 'Limpiar filtros',
           handler: function () { 
        	   Ext.getCmp(this.up('grid').id).filters.clearFilters();
        	   reloadGridByCompId(this.up('grid').id);        	   
           }
       }
    ]
	});
	me.callParent(arguments);
	}
});