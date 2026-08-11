/** 
 * Funcion que convierte el valor de la propiedad del fichero de configuracion 
 * pasado como parametro al correspondiente booleano
 **/
function convertStringToBoolean(propertyString){
	//Comparamos el valor que tiene la propiedad si es 'true', booleanProperty será true, en cualquier otro caso será false.
	var booleanProperty = (propertyString.toLowerCase() === 'true');
	return booleanProperty;
}

/** 
 * Funcion para actualizar el estado de las peticiones del grid 
 * cuando son vistas por un administrador
 **/
function actualizarHi1State(hi1RequestId, hi1State){
	
		Ext.Ajax.request({
			url : "UpdateRequestHi1State" ,
			method: 'POST',
			params: {
				hi1_state: hi1State,
				hi1RequestId: hi1RequestId
		    },
			success: function(response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=INFO estado actualizado',
					method: 'POST'
				}); 
			},
			failure: function (response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado HI1 de la peticion&audit=false',
					method: 'POST'
				});  
			}

		});
	
}

/*Funcion utilizada para recargar el grid cuya id pasamos como parametro*/
function reloadGridByCompId(gridId){

	Ext.getCmp(gridId).store.load();
}

/*Funcion para marcar el original recibido*/
function markOriginalWarrantHi1(hi1RequestPkId, gridId){
	
	Ext.Ajax.request({
		url : "MarkOriginalWarrantHi1" ,
		method: 'POST',
		params: {
			hi1RequestPkId: hi1RequestPkId			
	    },
		success: function(response){
			var json = doJSON(response.responseText);
			
			if(json.success){

				var warrant = getParametro(json.parametros, "warrantRef");
				var operadora = getParametro(json.parametros, "operadora");
				
				var title = 'INFO';
				var msgInfo = 'Se ha marcardo el mandamiento como original recibido.';
				var windInfo = hi1CreateWindowInfoOnGrid(title, msgInfo , gridId, front.globalVariables.INFO);
				windInfo.show();
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=INFO Marcado el original del mandamiento'+
					" para las peticiones con mandamiento "+warrant.valor+" y operadora "+operadora.valor+
					" obtenidos de la petici&oacute;n "+hi1RequestNumber ,
					method: 'POST'
				});
			}
			 
		},
		failure: function (response){
			
			var title = 'ERROR';
			var msgError = 'Se ha producido un error al marcar el original del mandamiento.';
			var windError = hi1CreateWindowInfo(title, msgError , gridId, front.globalVariables.ERROR);
			windError.show();
        			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al marcar el original del mandamiento para '+requestNumber+ '&audit=false',
				method: 'POST'
			});

			return;	   
		}

	});	
	
}

/**
 * Funcion que sirve para mostrar el historico de una peticion HI1
 * @param fpId
 * @param json
 * @param requestNumber
 * @param gridId
 */
function showHistorical(fpId,json,requestNumber,gridId){
	
	  //JSON con la informacion de historico en String
	  var rawJSON = getParametro(json.parametros, "historicalJson").valor;
	  
	  //Creamos un array de objetos para ser visualizado en un grid.
	  var historicalArray = eval('([' + rawJSON + '])');

	  var usersStore = new Ext.data.JsonStore({
		  fields: [ 'estado', 'usuario', 'nombreFichero','fechaModEstado','requestNumber' ],
		  model: hi1.historicalFlowState,
		  data: historicalArray,
		  proxy:{
		    type:'memory',
		    reader:{
		    	 type: 'json',
		        }
		    }
		});
	  
	  //Ventana de historico
	  Ext.create('Ext.window.Window', {
		id: gridId + '_formHistoricoPeticion',
		title : 'Hist&oacute;rico de la petici&oacute;n: ' + requestNumber,
		width : (hi1.globalVariables.windowsWidth * 7) / 8,
		maxHeight: (hi1.globalVariables.windowsHeight * 2) / 3,
		region : 'center',
		border : false,
		bodyBorder : false,
		draggable : false,
		resizable : false,
		overflowY: 'auto',
		autoHeight: true,
		renderTo: gridId,
		layout: 'fit',
		items : {
			store : usersStore,
			xtype : 'grid',
			columns : [ {
				text : 'Estado',
				flex : 5,
				sortable : false,
				hideable : false,
				dataIndex : 'estado'
			}, {
				text : 'Usuario',
				flex : 1,
				sortable : false,
				hideable : false,
				dataIndex : 'usuario'
			}, {
				text : 'Nombre fichero',
				flex : 2,
				sortable : false,
				hideable : false,
				dataIndex : 'nombreFichero'
			}, {
				text : 'Fecha modificaci&oacute;n de estado',
				flex : 3,
	        	xtype: 'datecolumn',
				sortable : false,
				hideable : false,
				dataIndex : 'fechaModEstado',
		        format: 'Y-m-d H:i:s'

			} ]			
	  },
	  listeners:{
      	beforeclose: function(window, opts){
      		Ext.getCmp(gridId).unmask();
      	},
      	afterrender: function(window, opts){
      		Ext.getCmp(gridId).mask();
      	}
      }
	  }).show();
}