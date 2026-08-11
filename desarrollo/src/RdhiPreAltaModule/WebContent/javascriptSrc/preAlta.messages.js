/**
 * Definicion de la clase 'rdhi.messages.js', 
 * clase que contendra definicion de todos los messageBox 
 * en el proyecto RDHI
 */

/* Mensaje de error */
Ext.define('rdhi.errorMessage', {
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
Ext.define('rdhi.infoMessage', {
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
Ext.define('rdhi.questionMessage', {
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
Ext.define('rdhi.warningMessage', {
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

/* Mensaje de progreso */
Ext.define('rdhi.progressNotification', {
	extend: 'Ext.window.Window',
	hideMode: 'offsets',
	show: function() {
		Ext.create('Ext.window.MessageBox').show({
			title: 'Procesando petici&oacute;n',
			msg: 'Se esta procesando la petici&oacute;n de guardado...',
			icon: Ext.window.MessageBox.INFO,
			hideMode: 'offsets',
			closable: false
		});
	}
});

/*Definicion de la ventana base para los mensajes de informacion. Boton de ACEPTAR y CANCELAR*/
Ext.define('rdhi.customMessageWindow',{	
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
			anchor:'100%',
			resizable: false,
			cls: 'max-win-width',			
			listeners:{
				afterrender: function(thisWind, opts){
					Ext.getCmp(msgWindow.attributes.compId).mask();
				}
			},
			items:[
			       Ext.create('Ext.panel.Panel',{
			    	   id:msgWindow.id+'_contentPanel',
			    	   xtype: 'layout-table',
			    	   width: '100%',				    	   
			    	   height: '100%',
			    	   padding: '0,0,15,0',
			    	   layout:{
			    		   type: 'table',
			    		   columns: 2,
			    		   tableAttrs: {
			    			   style: {
			    				   width: '100%',
			    				   height: '100%'
			    			   }
			    		   }
			    	   }, 
			    	   items:[{
			    		   id: msgWindow.id+'_iconImage' ,
			    		   xtype: 'image',
			    		   src: 'images/icon-'+msgWindow.attributes.windType+'.png',
			    		   padding: '10,5,15,5'
			    	   },
			    	   {	
			    		   id: msgWindow.id+'_messageField',
			    		   xtype: 'panel',
			    		   anchor: '100%',
			    		   html:[msgWindow.attributes.value],
			    		   padding: '15,10,15,10'
			    	   }]
			       })
			       ],
			       buttons: [
			                 Ext.create('front.button', {
			                	 id: msgWindow.id+'_acceptButton',
			                	 text: 'Aceptar', 
			                	 scale: 'small',
			                	 cls: 'mybtnsml',
			                	 handler : function(){
			                		 Ext.getCmp(msgWindow.attributes.compId).unmask();
				                		//Cerramos la ventana
			                		 	msgWindow.close();
			                	 }
			                 })			                 
			         ]

		});
		msgWindow.callParent(arguments);
	}
});


/*Definicion de la ventana base para los mensajes de informacion. Boton de ACEPTAR*/
Ext.define('rdhi.customMessageWindow2',{	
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
			anchor:'100%',
			resizable: false,
			cls: 'max-win-width',			
			listeners:{
				afterrender: function(thisWind, opts){
					Ext.getCmp(msgWindow.attributes.compId).mask();
				}
			},
			items:[
			       Ext.create('Ext.panel.Panel',{
			    	   id:msgWindow.id+'_contentPanel',
			    	   xtype: 'layout-table',
			    	   width: '100%',				    	   
			    	   height: '100%',
			    	   padding: '0,0,15,0',
			    	   layout:{
			    		   type: 'table',
			    		   columns: 2,
			    		   tableAttrs: {
			    			   style: {
			    				   width: '100%',
			    				   height: '100%'
			    			   }
			    		   }
			    	   }, 
			    	   items:[{
			    		   id: msgWindow.id+'_iconImage' ,
			    		   xtype: 'image',
			    		   src: 'images/icon-'+msgWindow.attributes.windType+'.png',
			    		   padding: '10,5,15,5'
			    	   },
			    	   {	
			    		   id: msgWindow.id+'_messageField',
			    		   xtype: 'panel',
			    		   anchor: '100%',
			    		   html:[msgWindow.attributes.value],
			    		   padding: '15,10,15,10'
			    	   }]
			       })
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
			         ]

		});
		msgWindow.callParent(arguments);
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
		Ext.getCmp(id+'_'+compId+'_'+windowsType+'_msgWindow').close();	
	};

	var messageWindow = Ext.create('rdhi.customMessageWindow',{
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
 * Ventana de informacion solo con boton de ACEPTAR
 * @param title
 * @param msg
 * @param compId
 * @param windowsType
 * @returns
 */
function createWindowInfo2(title, msg, compId, windowsType){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		Ext.getCmp(id+'_'+compId+'_'+windowsType+'_msgWindow').close();	
	};

	var messageWindow = Ext.create('rdhi.customMessageWindow2',{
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

	var messageWindow = Ext.create('rdhi.customMessageWindow',{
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

	var messageWindow = Ext.create('rdhi.customMessageWindow',{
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
	
	var messageWindowOnGrid = Ext.create('rdhi.customMessageWindow',{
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