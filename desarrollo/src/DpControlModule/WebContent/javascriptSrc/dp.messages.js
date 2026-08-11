Ext.ns('dp');

function dpToastMsg(msg){
	Ext.toast({
        html: msg,
        closable: false,
        align: 't',
        slideInDuration: 400,
        minWidth: 400
    });
}

/**
 * Definicion de la clase 'dp.messages.js', 
 * clase que contendra definicion de todos los messageBox 
 * en el proyecto DP
 */

/* Mensaje de error */
Ext.define('dp.errorMessage', {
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
Ext.define('dp.infoMessage', {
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
Ext.define('dp.questionMessage', {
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
Ext.define('dp.warningMessage', {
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


/* Ventana de informacion de sesion expirada */
Ext.define('dp.customWindow',{
	extend: 'Ext.window.Window',
	initComponent: function () {
		var window = this;
		Ext.apply(window, {
			renderTo: Ext.getBody(),
			region: 'center',
			buttonAlign: 'center',
			closable: false,	
			modal: false,
			draggable: false,
			closeAction: 'destroy',
			width: '30%',
			height: '150px',
			resizable: false,
			cls: 'dp-max-win-width',
			 layout: {
       		  align: 'center',
       		  pack: 'center',
       		  type: 'vbox'
			 },
			items:[
			       Ext.create('Ext.panel.Panel',{
			    	   anchor:'100%',
			    	   width: '100%',
			    	   padding: '15,10,15,10',
			    	   layout: {
	    	        		  align: 'center',
	    	        		  pack: 'center',
	    	        		  type: 'vbox'
	    	        	  },
			    	   items:[
			    	   {	
			    		   width: '70%',
			    		   xtype: 'label',
			    		   html: window.attributes.msg_text,
			    		   cls: 'dp-text-label-msg-window'
			    	   }
			    	   ]
			       })
			       ],
			       buttons: [
			                 Ext.create('Ext.button.Button', {
			                	 text: 'Aceptar', 
			                	 scale: 'small',
			                	 cls: 'mybtnsml',
			                	 handler : function(){
			                		 dpSessionExpired();
			                	 } 
			                 })  
			                 ]
		});
		window.callParent(arguments);
	}
});