function showHistorical(fpId,json,requestNumber,gridId){
	
	  //JSON con la informacion de historico en String
	  var rawJSON = getParametro(json.parametros, "historicalJson").valor;
	  
	  //Creamos un array de objetos para ser visualizado en un grid.
	  var historicalArray = eval('([' + rawJSON + '])');

	  var usersStore = new Ext.data.JsonStore({
		  fields: [ 'estado', 'usuario', 'nombreFichero','fechaModEstado','requestNumber' ],
		  model: rdhi.historicalFlowState,
		  data: historicalArray,
		  proxy:{
		    type:'memory',
		    reader:{
		    	 type: 'json'
		        }
		    }
		});
	  
	  //Ventana de historico
	  Ext.create('Ext.window.Window', {
		id: gridId + '_formHistoricoPeticion',
		title : 'Hist&oacute;rico de la petici&oacute;n: ' + requestNumber,
		width : (rdhi.globalVariables.windowsWidth * 7) / 8,
		maxHeight: (rdhi.globalVariables.windowsHeight * 2) / 3,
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
				text : 'Nombre fichero generado',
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