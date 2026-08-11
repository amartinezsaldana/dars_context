/****************** COMBO REMOTE ********************************************************/
Ext.define('front.superComboRemote',{
	extend: 'Ext.form.ComboBox',
    queryMode: 'remote',
    selectOnFocus:true,
    forceSelection:true,
    anchor:'100%',
    typeAhead: true,
    minChars: 2,
    labelAlign: 'top',
    allowBlank:true,
    listConfig: {
        loadingText: "Cargando...",
        loadMask: true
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
		/*Cada vez que hagamos focus en un combo, comprobaremos en la regleta si la sesion esta expirada*/
		var url = (window.location != window.parent.location) ? document.referrer : document.location;
		var myJSONMsg = {};	
		myJSONMsg.status = "refreshSession";
		myJSONMsg.origin = window.location.href;
		parent.postMessage(JSON.stringify(myJSONMsg), url);

	  }, 
	  blur: function(combo) {
    	combo.store.clearFilter();
      }    
	}
});

/****************** COMBO LOCAL ********************************************************/
Ext.define('front.superComboLocal',{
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