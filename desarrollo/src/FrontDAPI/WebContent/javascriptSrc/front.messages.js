/**
 * Definicion de la clase 'front.messages.js', 
 * clase que contendra definicion de todos los messageBox 
 */

//TODO pendiente revisar y hacer pruebas para afinar la nueva ventana de mensajes de la aplicacion.
//Ext.define('front.customFloatMessage', {
//    extend: 'Ext.window.MessageBox',
//    		draggable: false,
//    		alwaysOnTop : true,
//    		modal: false,
//    		parent: '',
//    		setParent: function(comp){
//    			this.parent = comp;
//    		},
//		    generate: function(title, msg, buttonType, renderTo, icon) {
//		    	//Mostramos la ventana con los parametros indicados.
//		    	var box = this;
//		    	box.show({
//		    		title: title,
//		    		msg: msg,
//		    		buttons: buttonType,
//		    		fn: function(){
//		    			box.close();
//		    		},
//		    		renderTo: renderTo,
//		    		closable: false,
//		    		modal: false,
//		    		alwaysOnTop : true,
//		    		icon: icon		    		
//		    	});	
//		    	var component = Ext.ComponentQuery.query('component[id/="'+renderTo+'"]')[0];
//		    	box.setParent(component);
//		    	component.mask();
//		    }
//			,close: function(){
//				this.parent.unmask();
//			}
//});

/* Mensaje de error */
Ext.define('front.errorMessage', {
    extend: 'Ext.window.MessageBox',
    /**
     * Shows the dialog.
     */
    show: function(title,msg) {
        var dialog = Ext.create('Ext.window.MessageBox');

        dialog.show({
            title: title,
            msg: msg,
            buttons: Ext.Msg.OK,
            closable: false,
            icon: Ext.MessageBox.ERROR
        });
    }
});

/* Mensaje de informacion */
Ext.define('front.infoMessage', {
    extend: 'Ext.window.MessageBox',
    /**
     * Shows the dialog.
     */
    show: function(title,msg) {
        var dialog = Ext.create('Ext.window.MessageBox');

        dialog.show({
            title: title,
            msg: msg,
            buttons: Ext.Msg.OK,
            closable: false,
            icon: Ext.MessageBox.INFO
        });
    }
});

/* Mensaje de  */
Ext.define('front.questionMessage', {
    extend: 'Ext.window.MessageBox',
    /**
     * Shows the dialog.
     */
    show: function(title,msg) {
        var dialog = Ext.create('Ext.window.MessageBox');

        dialog.show({
            title: title,
            msg: msg,
            buttons: Ext.Msg.OK,
            closable: false,
            icon: Ext.MessageBox.QUESTION
        });
    }
});

/* Mensaje de advertencia */
Ext.define('front.warningMessage', {
    extend: 'Ext.window.MessageBox',
    /**
     * Shows the dialog.
     */
    show: function(title,msg) {
        var dialog = Ext.create('Ext.window.MessageBox');

        dialog.show({
            title: title,
            msg: msg,
            buttons: Ext.Msg.OK,
            closable: false,
            icon: Ext.MessageBox.WARNING
        });
    }
});


/*Definicion de la ventana base para los mensajes de informacion. Cuando no hay ventanas de por medio*/
Ext.define('front.customMessageWindow',{	
	extend:'Ext.window.Window', 
	initComponent: function () {

		var msgWindow = this;
		Ext.apply(msgWindow, {	
			title: msgWindow.attributes.title,
			renderTo: msgWindow.attributes.compId,
			region: 'center',
			buttonAlign: 'center',
			closable: false,	
			modal: false,
			draggable: false,
			closeAction: 'destroy',
			resizable: false,
			cls: 'max-win-width',
			minWidth: '250px',
			minHeight : '50px',
			shrinkWrap : 2,
			shrinkWrapDock : true,
			columnWidth : '100%',
			layout:{
				type: 'table',
				columns: 2,
				tableAttrs: {
					style: {
						width: '100%',
						height : '40px',
						minHeight : '50px'			
					}
				}
			},
			items:[{
				id: msgWindow.id+'_iconImage' ,
				xtype: 'image',
				src: 'images/icon-'+msgWindow.attributes.windType+'.png',
				margin: '10,5,10,5',
				colspan: 1
			},

//			{
//			id: msgWindow.id+'_messageField',
//			xtype: 'panel',
//			html:[msgWindow.attributes.value],
//			colspan: 1
			{	

				xtype: 'label',
				width: '100%',
				id: msgWindow.id+'_messageField',
				html: [msgWindow.attributes.value],
			}
			//flex: 1
			//}
			],
			buttons: [
			          Ext.create('front.button', {
			        	  id: msgWindow.id+'_acceptButton',
			        	  text: 'Aceptar', 
			        	  scale: 'small',
			        	  cls: 'mybtnsml',
			        	  /*La funcion a ejecutar por el boton la obtendremos como un 
			                	 attributo añadido durante la creacion de la ventana.*/
			        	  handler : msgWindow.attributes.buttFunc
			          })  
			          ],
			          listeners:{
			        	  beforeclose: function(thisWind, opts){						        		
			        		  Ext.getCmp(msgWindow.attributes.compId).unmask();
			        	  },
			        	  afterrender: function(thisWind, opts){
			        		  Ext.getCmp(msgWindow.attributes.compId).mask();
			        	  }
			          }
		});
		msgWindow.callParent(arguments);
	}
});

/*Definicion de la ventana base para los mensajes de informacion en el que interactuan mas de una ventana encima de la otra*/
/*Ejemplo: Cuando tenemos un grid, y abrimos una ventana para añadir Informacion Adicional. Aqui, tenemos que cerrar la ventana de Informacion Adicional
 * y desenmascarar el grid. Si hay alguna duda, preguntar a INES*/
/**TICKET 	0002930: Problemas con el contenido de las ventanas de información al usuario. (Firefox)**/
/**Para no modificar todas las ventanas de la aplicacion, aplicamos la correccion que ya esta hecha para el 'customMessageWindow'**/
Ext.define('front.customMessageWindow2',{	
	extend:'Ext.window.Window', 
	initComponent: function () {
		var msgWindow = this;
		Ext.apply(msgWindow, {	
			title: msgWindow.attributes.title,
			renderTo: msgWindow.attributes.compId,
			region: 'center',
			buttonAlign: 'center',
			closable: false,	
			modal: false,
			draggable: false,
			closeAction: 'destroy',
			resizable: false,
			cls: 'max-win-width',
			minWidth: '250px',
			minHeight : '50px',
			shrinkWrap : 2,
			shrinkWrapDock : true,
			columnWidth : '100%',
			layout:{
				type: 'table',
				columns: 2,
				tableAttrs: {
					style: {
						width: '100%',
						height : '40px',
						minHeight : '50px'			
					}
				}
			},
			items:[{
				id: msgWindow.id+'_iconImage' ,
				xtype: 'image',
				src: 'images/icon-'+msgWindow.attributes.windType+'.png',
				margin: '10,5,10,5',
				colspan: 1
			},

//			{
//			id: msgWindow.id+'_messageField',
//			xtype: 'panel',
//			html:[msgWindow.attributes.value],
//			colspan: 1
			{	

				xtype: 'label',
				width: '100%',
				id: msgWindow.id+'_messageField',
				html: [msgWindow.attributes.value],
			}
			//flex: 1
			//}
			],
			buttons: [
			          Ext.create('front.button', {
			        	  id: msgWindow.id+'_acceptButton',
			        	  text: 'Aceptar', 
			        	  scale: 'small',
			        	  cls: 'mybtnsml',
			        	  /*La funcion a ejecutar por el boton la obtendremos como un 
			                	 attributo añadido durante la creacion de la ventana.*/
			        	  handler : msgWindow.attributes.buttFunc
			          })  
			          ],
			          listeners:{
			        	  beforeclose: function(thisWind, opts){						        		
			        		  Ext.getCmp(msgWindow.attributes.compId).unmask();
			        	  },
			        	  afterrender: function(thisWind, opts){
			        		  Ext.getCmp(msgWindow.attributes.compId).mask();
			        	  }
			          }
		});
		msgWindow.callParent(arguments);
//		var msgWindow = this;
//		Ext.apply(msgWindow, {	
//			title: msgWindow.attributes.title,
//			renderTo: msgWindow.attributes.windowId,
//			region: 'center',
//			buttonAlign: 'center',
//			closable: false,	
//			modal: false,
//			draggable: false,
//			closeAction: 'destroy',
//			anchor:'100%',
//			resizable: false,
//			cls: 'max-win-width',
//			shrinkWrap : true,
//			shrinkWrapDock : true,
//			listeners:{
//				beforeclose: function(thisWind, opts){						        		
//					Ext.getCmp(msgWindow.attributes.compId).unmask();
//				},
//				afterrender: function(thisWind, opts){
//					Ext.getCmp(msgWindow.attributes.compId).mask();
//				}
//			},
//			items:[
//			       Ext.create('Ext.panel.Panel',{
//			    	   id:msgWindow.id+'_contentPanel',
//			    	   xtype: 'layout-table',
//			    	   width: '100%',				    	   
//			    	   height: '100%',
//			    	   padding: '0,0,20,0',
//			    	   layout:{
//			    		   type: 'table',
//			    		   columns: 2,
//			    		   tableAttrs: {
//			    			   style: {
//			    				   width: '100%',
//			    				   height: '100%'
//			    			   }
//			    		   }
//			    	   }, 
//			    	   items:[{
//			    		   id: msgWindow.id+'_iconImage' ,
//			    		   xtype: 'image',
//			    		   src: 'images/icon-'+msgWindow.attributes.windType+'.png',
//			    		   padding: '10,5,15,5'
//			    	   },
//			    	   {	
//			    		   id: msgWindow.id+'_messageField',
//			    		   xtype: 'panel',
//			    		   anchor: '100%',
//			    		   html:[msgWindow.attributes.value],
//			    		   margin: '15,10,15,10',
//			    		   cls: 'front-text-label-msg-window'
//			    	   }]
//			       })
//			       ],
//			       buttons: [
//			                 Ext.create('front.button', {
//			                	 id: msgWindow.id+'_acceptButton',
//			                	 text: 'Aceptar', 
//			                	 scale: 'small',
//			                	 cls: 'mybtnsml',
//			                	 /*La funcion a ejecutar por el boton la obtendremos como un 
//			                	 attributo añadido durante la creacion de la ventana.*/
//			                	 handler : msgWindow.attributes.buttFunc
//			                 })  
//			                 ]
//
//		});
//		msgWindow.callParent(arguments);
	}
});


/** Funcion para generar una ventana de informacion al usuario a partir de los parámetros pasados.*/
/** Parametros de la funcion:																	  */
/** --------------------------------------------------------------------------------------------- */
/** title: titulo que mostraremos en la ventana													  */
/** msg: será el valor del mensaje que mostramos, el contenido.									  */
/** compId: id del componente sobre el que renderizaremos la ventana.							  */
/** windowsType: tipo de la ventana a crear, cuyas valores estan definidos como constantes en	  */
/** indexDpIntegration y que se usara para definir el icono a mostrar según el tipo de ventana.	  */
function createWindowInfo(title, msg, compId, windowsType){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		button.up('window').close();
	};

	var messageWindow = Ext.create('front.customMessageWindow',{
		id: id+'_'+compId+'_'+windowsType+'_msgWindow',
		attributes:{
			title: title,
			value: msg,
			compId: compId,
			windType: windowsType,
			buttFunc: buttonFunction 
		}
	});

	return messageWindow;
}

/**
 * Funcion para crear y mostrar una ventana con un mensaje, que variará en funcion de los parametros recibidos.
 * @param title
 * @param msg
 * @param compId
 * @param windowsType
 * @returns
 */
function createMsgWindow(title, msg, compId, windowsType){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		button.up('window').close();
	};
	var messageWindow = Ext.create('front.customMessageWindow',{
		id: id+'_'+compId+'_'+windowsType+'_msgWindow',
		attributes:{
			title: title,
			value: msg,
			compId: compId,
			windType: windowsType,
			buttFunc: buttonFunction 
		}
	});
	messageWindow.show();
}

/**
 * Funcion para abrir una ventana sobra otra intermedia, que se cerrará tras pulsar el boton aceptar
 * @param title
 * @param msg
 * @param compId
 * @param windowsType
 */
function createMsgWindowOnWindow(title, msg, compId, windowsType, parentId){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		button.up('window').close();
		//Cerramos si existe un componente
		if(Ext.getCmp(parentId)!= null && typeof Ext.getCmp(parentId)!= undefined){
			Ext.getCmp(parentId).close();
		}
	};
	var messageWindow = Ext.create('front.customMessageWindow',{
		id: id+'_'+compId+'_'+windowsType+'_msgWindow',
		attributes:{
			title: title,
			value: msg,
			compId: compId,
			windType: windowsType,
			buttFunc: buttonFunction 
		}
	});
	messageWindow.show();
}

/** winId: Id de la ventana de la preAlta que se debe cerrar	  */
/** gridId: Id del grid de la preAlta que se debe actualizar	  */
function createWindowInfoWithPreAltas(title, msg, compId, windowsType, gridId, winId){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		if (typeof(winId) != 'undefined' || winId != '')
		{
			//Cerramos la ventana y actualizamos el grid de la prealta
			var url = (window.location != window.parent.location) ? document.referrer
					: document.location;
	
			var myJSONMsg = {};
	
			myJSONMsg.action = "closeWindow";
			myJSONMsg.msg = "closeWindow";
			myJSONMsg.origin = window.location.href;
			myJSONMsg.winId = winId;
			myJSONMsg.gridId = gridId;
	
			parent.postMessage(JSON.stringify(myJSONMsg), url);
		}
		
		Ext.getCmp(id+'_'+compId+'_'+windowsType+'_msgWindow').close();	
	};

	var messageWindow = Ext.create('front.customMessageWindow',{
		id: id+'_'+compId+'_'+windowsType+'_msgWindow',
		attributes:{
			title: title,
			value: msg,
			compId: compId,
			windType: windowsType,
			buttFunc: buttonFunction 
		}
	});

	return messageWindow;
}

/**Funcion para generar una ventana de info sobre una ventana, de forma que sea el componente a enmascarar.*/
function createWindowInfoOnWindow(title, msg, winId, windowsType, gridId){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		Ext.getCmp(id+'_'+winId+'_'+windowsType+'_msgWindow').close();
		Ext.getCmp(winId).close();
		Ext.getCmp(gridId).store.load();
		
	};

	var messageWindow = Ext.create('front.customMessageWindow',{
		id: id+'_'+winId+'_'+windowsType+'_msgWindow',
		attributes:{
			title: title,
			value: msg,
			compId: winId,
			windType: windowsType,
			buttFunc: buttonFunction 
		}
	});

	return messageWindow;
}

/**Funcion para crear una ventana sobre el grid que recargue el contenido del mismo al cerrarla.*/
function createWindowInfoOnGrid(title, msg, gridId, windowsType){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{   		 
		Ext.getCmp(id+'_'+gridId+'_'+windowsType+'_msgWindow').close();
		reloadGridByCompId(gridId);
	};
	
	var messageWindowOnGrid = Ext.create('front.customMessageWindow',{
		id: id+'_'+gridId+'_'+windowsType+'_msgWindow',
		attributes:{
			title: title,
			value: msg,
			compId: gridId,
			windType: windowsType,
			buttFunc: buttonFunction
		}
	});

	return messageWindowOnGrid;
}

