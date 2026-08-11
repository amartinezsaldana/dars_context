/**
 * Definicion de la clase 'rdhi.messages.js', 
 * clase que contendra definicion de todos los messageBox 
 * en el proyecto RDHI
 */

/* Mensaje de error */
Ext.define('hi1.errorMessage', {
    extend: 'Ext.window.MessageBox',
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
Ext.define('hi1.infoMessage', {
    extend: 'Ext.window.MessageBox',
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
Ext.define('hi1.questionMessage', {
    extend: 'Ext.window.MessageBox',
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
Ext.define('hi1.warningMessage', {
    extend: 'Ext.window.MessageBox',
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


/*Definicion de la ventana base para los mensajes de informacion*/
Ext.define('hi1.customMessageWindow',{	
	extend:'Ext.window.Window', 
	initComponent: function () {

		var hi1msgWindow = this;
		Ext.apply(hi1msgWindow, {	
			title: hi1msgWindow.attributes.title,
			renderTo: hi1msgWindow.attributes.compId,
			region: 'center',
			buttonAlign: 'center',
			closable: false,	
			modal: false,
			draggable: false,
			closeAction: 'destroy',
			resizable: false,
			cls: 'max-win-width',			
			listeners:{
				beforeclose: function(thisWind, opts){						        		
					Ext.getCmp(hi1msgWindow.attributes.compId).unmask();
				},
				afterrender: function(thisWind, opts){
					Ext.getCmp(hi1msgWindow.attributes.compId).mask();
				}
			},
			items:[
			       Ext.create('Ext.panel.Panel',{
			    	   id:hi1msgWindow.id+'_contentPanel',
			    	   xtype: 'layout-table',
			    	   width: '100%',				    	   
			    	   height: '100%',
			    	   padding: '0,0,20,0',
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
			    		   id: hi1msgWindow.id+'_iconImage' ,
			    		   xtype: 'image',
			    		   src: 'images/icon-'+hi1msgWindow.attributes.windType+'.png',
			    		   padding: '10,5,15,5'
			    	   },
			    	   {	
			    		   id: hi1msgWindow.id+'_messageField',
			    		   xtype: 'component',
			    		   anchor: '100%',
			    		   html:[hi1msgWindow.attributes.value],
			    		   padding: '15,10,15,10'
			    	   }]


			       })
			       ],
			       buttons: [
			                 Ext.create('front.button', {
			                	 id: hi1msgWindow.id+'_acceptButton',
			                	 text: 'Aceptar', 
			                	 scale: 'small',
			                	 cls: 'mybtnsml',
			                	 /*La funcion a ejecutar por el boton la obtendremos como un 
			                	 attributo añadido durante la creacion de la ventana.*/
			                	 handler : hi1msgWindow.attributes.buttFunc
			                 })  
			                 ]

		});
		hi1msgWindow.callParent(arguments);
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
function hi1CreateWindowInfo(title, msg, compId, windowsType){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		Ext.getCmp(id+'_'+compId+'_'+windowsType+'_hi1msgWindow').close();	
	};

	var messageWindow = Ext.create('hi1.customMessageWindow',{
		id: id+'_'+compId+'_'+windowsType+'_hi1msgWindow',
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
function hi1CreateWindowInfoOnWindow(title, msg, winId, windowsType, gridId){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		Ext.getCmp(id+'_'+winId+'_'+windowsType+'_hi1msgWindow').close();
		Ext.getCmp(winId).close();
		Ext.getCmp(gridId).store.load();
		
	};

	var messageWindow = Ext.create('hi1.customMessageWindow',{
		id: id+'_'+winId+'_'+windowsType+'_hi1msgWindow',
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

/**Funcion utilizada para crear la ventana de informacion sobre el grid, de forma que 
lo recarguemos al pulsar el boton aceptar en una ventan de info*/
function hi1CreateWindowInfoOnGrid(title, msg, gridId, windowsType){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 				                		
		Ext.getCmp(id+'_'+gridId+'_'+windowsType+'_hi1msgWindow').close();//msgWindow.close();		 
		reloadGridByCompId(gridId);
	};
	
	var messageWindowOnGrid = Ext.create('hi1.customMessageWindow',{
		id: id+'_'+gridId+'_'+windowsType+'_hi1msgWindow',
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