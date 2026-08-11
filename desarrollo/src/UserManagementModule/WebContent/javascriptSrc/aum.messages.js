/**
 * Definicion de la clase 'aum.messages.js', 
 * clase que contendra definicion de todos los messageBox 
 * en el proyecto RDHI
 */
/* Mensaje de error */
Ext.define('aum.errorMessage', {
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
Ext.define('aum.infoMessage', {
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
Ext.define('aum.questionMessage', {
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
Ext.define('aum.warningMessage', {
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


/*Definicion de la ventana base para los mensajes de informacion*/
Ext.define('aum.customMessageWindow',{	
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
				beforeclose: function(thisWind, opts){						        		
					Ext.getCmp(msgWindow.attributes.compId).unmask();
				},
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
			    		   id: msgWindow.id+'_iconImage' ,
			    		   xtype: 'image',
			    		   src: 'images/icon-'+msgWindow.attributes.windType+'.png',
			    		   padding: '10,5,15,5'
			    	   },
			    	   {	
			    		   id: msgWindow.id+'_messageField',
			    		   xtype: 'component',
			    		   //xtype: 'label',
			    		   //text: msgWindow.attributes.value,			    		   
			    		   anchor: '100%',
			    		   html:[msgWindow.attributes.value],
			    		   padding: '15,10,15,10'
			    	   }]


			       })
			       ],
			       buttons: [
			                 Ext.create('aum.button', {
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
function createWindowInfoAUM(title, msg, compId, windowsType){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		Ext.getCmp(id+'_'+compId+'_'+windowsType+'_msgWindow').close();
		//Recargamos el arbol de peticiones asignadas.
		var selectedUserName = Ext.getCmp(compId+'_usersHierarchyTreePanel').getSelection()[0].data.nodeId;
		var fieldAssigned = Ext.getCmp(compId+'_assignedReqsTreePanel_targetFilterField');
		loadTreeRequest(Ext.getCmp(compId+'_assignedReqsTreePanel'), 'LoadAssignedRequests', selectedUserName, fieldAssigned ,compId);
		loadTreeRequest(Ext.getCmp(compId+'_assignedReqsWithPermissionsTreePanel'), 'LoadAssignedRequestsWithPermissions', selectedUserName, fieldAssigned ,compId);
		//Recargamos el arbol de peticiones disponibles.
		var fieldAvailable = Ext.getCmp(compId+'_availablesReqsTreePanel_targetFilterField');
		loadTreeRequest(Ext.getCmp(compId+'_availablesReqsTreePanel'), 'LoadRequests', selectedUserName, fieldAvailable ,compId);
		loadTreeRequest(Ext.getCmp(compId+'_availablesWithPermissionsReqsTreePanel'), 'LoadRequestsWithPermissions', selectedUserName, fieldAvailable ,compId);
	};

	var messageWindow = Ext.create('aum.customMessageWindow',{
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
function createWinInfo(title, msg, winId, windowsType){

	id = Ext.id();
	var buttonFunction =  function(button, event)
	{ 
		Ext.getCmp(id+'_'+winId+'_'+windowsType+'_msgWindow').close();		
	};

	var messageWindow = Ext.create('aum.customMessageWindow',{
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



