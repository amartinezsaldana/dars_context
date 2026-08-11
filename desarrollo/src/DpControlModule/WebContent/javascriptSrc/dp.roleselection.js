
/*************************************************************/
Ext.define('dp.superComboLocal',{
	extend: 'Ext.form.ComboBox',
    queryMode: 'local', //Utilizamos queryMode local para que funcione la carga del store fuera del combobox ("If you are going to handle the store loading outside of the combobox then your combobox needs to use local mode not remote").
    selectOnFocus:true,
    forceSelection:true,
    anchor:'100%',
    allowBlank:true,
    listConfig: {
        loadingText: "Cargando...",
        loadMask: false
    }, 
    labelAlign: 'top',
    //Funcion para filtrar la lista
    //queryString => texto introducido en el campo
    doQuery: function(queryString) 
    {
        this.expand(); //expande el combo
        this.store.clearFilter(false); //limpia el filtro de busqueda. Parametro false para limpiar cargando de nuevo los valores (se lanza el evento datachanged)
        //se comprueba la longitud de la cadena, para filtrar cuando haya mas de dos caracteres, simula minChars
        if (queryString.length >= 2) 
        {
        	//se filtra displayField con la expresion regular creada con el texto introducido
        	//al crear new RegExp se pasa el parametro i para que sea ignoreCase y se crea una expresion regular con el texto introducido
        	this.store.filter(this.displayField, new RegExp(Ext.String.escapeRegex(queryString), 'i'));
        }
    },
    beforeBlur: function(){
        var value = this.getRawValue();
        if(value == ''){
            this.lastSelection = [];
        }
        this.doQueryTask.cancel();
        this.assertValue();
    },
    listeners: {
	  focus: function(combo) {
		//Comprobamos que el combo sean editables y no sean de solo lectura para desplegarlo
		if(!combo.readOnly && combo.editable ){
			combo.expand();
		}		
	  }, 
	  blur: function(combo) {
    	combo.store.clearFilter();
      }    
	}
});

/***************** Combo de roles de usuario *****************/
Ext.define('dp.roles.combo',{
	extend: 'dp.superComboLocal',
	hiddenName:'ROLE_NAME',
	valueField:'ROLE_NAME',
    displayField: 'ROLE_NAME'
});

/***************** Ventana de seleccion de rol de usuario *****************/
Ext.define('role.selection.window', {
	extend:'Ext.window.Window',
	initComponent: function () {
		var roleWind = this;
		var dinamicId = Ext.id();
		Ext.apply(roleWind, {
		    title: 'Selecci&oacute;n de rol de usuario',
		    width: '35%',
		    maxWidth: '250px',
		    closeAction:'destroy',
		    layout: 'fit',
		    region: 'center',
		    draggable:false,
		    resizable: false,
		    border: false,
		    bodyBorder: false,
		    closable: false,		    
		    items:[
		           Ext.create('Ext.form.Panel',{
		        	   bodyStyle  : 'padding: 10px 10px 10px 10px;',
		        	   id: dinamicId+'_rolSelectForm',
		        	   layout: {
	    	        		  align: 'center',
	    	        		  pack: 'center',
	    	        		  type: 'vbox'
	    	        	  },
		        	   items:[
		        	          Ext.create('dp.roles.combo',{
		        	        	  id: dinamicId+'_comboRoles',
		        	        	  fieldLabel: 'Roles:',
		        	        	  labelAlign: 'right',		        	        	  
		        	        	  width: '85%',		        	        	  
		        	        	  emptyText: 'Seleccione el rol de acceso...',
		        	        	  /*cargamos el estore con la lista de roles recuperadas del AD*/
		        	        	  store: roleWind.attributes.roleList,
		        	        	  allowBlank: false,
		        	        	  listeners:{
									change: function(combo, newValue, oldValue){
										var button = Ext.getCmp(dinamicId+'_btnRol');
										var formValid = Ext.getCmp(dinamicId+'_rolSelectForm').isValid();
										button.setDisabled(!formValid);
									}
		        	        	  }
		        	          })
		        	          ,
		        	          Ext.create('Ext.Button',{
    	        	        	 id: dinamicId +'_btnRol',    	        	        	 
    	        	        	 text: '<b>Confirmar</b>',
    	        	        	 disabled: true,
    	        	        	 listeners: {
    	        	        		 click: function(){
    	        	        			 var rol = Ext.getCmp(dinamicId+'_comboRoles').getValue();
    	        	        			 DoLogin(rol);
    	        	        			 roleWind.close();
    	        	        		 }
    	        	        	 }
		        	          })
		        	          ]
		           })
		           ]		           
		});
		roleWind.callParent(arguments);
	}
});