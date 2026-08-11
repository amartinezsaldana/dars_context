/**
 * Clase para la definicion de los combos usados en toda la aplicacion
 */
Ext.define('fc.combo.abstract',{
	extend: 'Ext.form.ComboBox',
	alias: ['widget.fc.combo.abstract'],
	queryMode: 'remote',
	selectOnFocus:true,
	forceSelection:true,
	anchor:'100%',
	autoLoadOnValue: true,
	typeAhead: true,
	minChars: 3,
	allowBlank:true,
	//Configuracion del label comun a todos los combos
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	//
	listConfig: {
		loadingText: "Cargando...",
		loadMask: true
	},
	constructor: function(config){
		Ext.apply(this, config);
		this.initConfig(config);
		this.callParent(arguments);
	},
	/**
	 * Funcion custom para habilitar y deshabilitar el combo junto con las propiedades readOnly y editable
	 */
	setDisableConfig: function(config){
		this.setDisabled(config);
		this.setReadOnly(config);
		this.setEditable(!config);
	},
	/**
	 * Funcion custom para reinicializar un combo al completo sin tener que hacer cada uno de los pasos por separado
	 */
	cleanReset: function(){
		this.reset();
		this.clearValue();
		this.clearInvalid();
		this.store.clearFilter(true);
	},
	checkExpander: function(combo){
		if(!combo.isExpanded && !combo.readOnly && combo.editable ){
			combo.expand();
		}
	},
	listeners: {
		focus: function(combo) {
			//Comprobamos que el combo sean editables y no sean de solo lectura para desplegarlo
			combo.checkExpander(combo);
		},
		//Funcion para corregir el expand del combo en la primera iteracion, además, si el store no ha cargado aun datos, lanzara el load
		render: function(el){
			el.getEl().down('input').on({
				scope: el,
				click: function(){
					let combo = this;
					if(!combo.store.isLoaded()){
						combo.store.load(
								{
									callback: function(){
										combo.checkExpander(combo);
									}
								}
						)
					}else{
						combo.checkExpander(combo);
					}
				},
			});
		}
	}
});

/**
 * Definicion del combo de prioridades
 */
Ext.define( 'fc.combo.priority' ,{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.priority'],
	fieldLabel: 'Prioridad:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione prioridad',
	hiddenName:'PRIORITY_DESC',
	valueField:'PRIORITY_ID',
	displayField: 'PRIORITY_DESC',
	store: Ext.create('fc.store.priorities', {})
});



/**
 * Combo de sistemas de monitorizacion
 */
Ext.define( 'fc.combo.leas' ,{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.leas'],
	fieldLabel: 'Centro de monitorización:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione el Sistema de Monitorizacion',
	//hiddenName:'LEA_ALIAS',
	//valueField:'LEA_ALIAS',
	displayField: 'LEA_DESC',
	hiddenName:'LEA_ID',
	valueField:'LEA_ID',	
	store: Ext.create('fc.store.leas',{})
});

/**
 * Combo de tipos de procedimiento
 */
Ext.define('fc.combo.procTypes',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.procTypes'],
	fieldLabel: 'Tipo de procedimiento:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione el tipo de procedimiento',
	hiddenName:'PROCEDURE_TYPE_DESC',
	valueField:'PROCEDURE_TYPE_ID',
	displayField: 'PROCEDURE_TYPE_SHOW',
	store: Ext.create('fc.store.procTypes',{})
});

/**
 * Combo de ciudades
 */
Ext.define('fc.combo.country',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.country'],
	fieldLabel: 'Pais:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione Pais',
	hiddenName:'COUNTRY_NAME',
	//valueField:'COUNTRY_CODE',
	valueField: 'COUNTRY_ID',
	displayField: 'COUNTRY_NAME',
	store: Ext.create('fc.store.country',{})
});

/**
 * Combo de provincias
 */
Ext.define('fc.combo.provinces',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.provinces'],
	fieldLabel: 'Provincia:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione la provincia',
	hiddenName:'PROVINCE_NAME',
	/*TODO modificar a futuro para usar el province_id cuando se refactorice los servlets de backend de carga de combos.*/
	valueField:'PROVINCE_CODE',
	displayField:'PROVINCE_NAME',
	store: Ext.create('fc.store.provinces',{})
});

/**
 * Combo de ciudades
 */
Ext.define('fc.combo.town',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.town'],
	fieldLabel: 'Ciudad:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione la ciudad',
	hiddenName:'TOWN_SHOW',
	valueField:'TOWN_ID',
	displayField:'TOWN_SHOW',
	store: Ext.create('fc.store.towns',{})
});


Ext.define('fc.combo.court',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.court'],
	fieldLabel: 'Juzgado:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione el juzgado',
	hiddenName:'COURT_DESC',
	valueField:'COURT_ID',
	displayField:'COURT_SHOW',
	store: Ext.create('fc.store.court',{})
});


/**
 * Combo de servicios
 */
Ext.define('fc.combo.services',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.services'],
	fieldLabel: 'Servicio:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione el servicio',
	hiddenName:'SERVICE_VALUE',
	valueField:'SERVICE_ID',
	displayField: 'SERVICE_SHOW',
	store: Ext.create('fc.store.services',{})
});


/**
 * Combo de tipos de diligencias previas
 */
Ext.define('fc.combo.inputTypes',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.inputTypes'],
	fieldLabel: 'Dato Aportado',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione el tipo de dato aportado',
	hiddenName:'IN_FIELD_TYPE_DESC',
	valueField:'IN_FIELD_TYPE_ID',
	displayField: 'IN_FIELD_TYPE_SHOW',
	store: Ext.create('fc.store.inputTypes', {}),
});


/**
 * combo de carga de codigo de grupo
 */
Ext.define('fc.combo.adGroups',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.adGroups'],
	fieldLabel: 'Grupo:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione el grupo',
    hiddenName:'COD_H_NODE_STR',
	valueField:'AD_H_NODE_STR',
    //valueField:'AD_H_NODE_ID',
    displayField: 'COD_H_NODE_STR',
	store: Ext.create('fc.store.adGroups',{})
});


/**
 * Combo de tipos de diligencias previas
 */
Ext.define('fc.combo.diligTypes',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.diligTypes'],
	fieldLabel: 'Tipo de diligencia del oficio:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione el tipo de diligencia',
    hiddenName:'LC024_TYPE_DESC',
	valueField:'LC024_ID',
    displayField: 'LC024_TYPE_DESC',
	store: Ext.create('fc.store.diligTypes',{})
});



////////////////////////////////
/**
 * Definicion del combo de prioridades
 */
Ext.define('fc.combo.cspType',{
	extend: 'fc.combo.abstract',
	//TODO ELIMINAR LA FUNCIONALIDAD LOCAL CUANDO SE CREE UNA TABLAD E TIPOS DE CSPS
	queryMode: 'local',	
	alias: ['widget.fc.combo.cspType'],
	fieldLabel: 'Tipo de Operadora:',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione el tipo de las operadoras para filtrar',
	hiddenName:'CSP_TYPE_DESC',
	valueField:'CSP_TYPE_ID',
	displayField: 'CSP_TYPE_DESC',
	store: Ext.create('fc.store.cspType', {})
});






/********************************************/
/**
 * Definicion del combo de prioridades
 */
Ext.define('fc.combo.catalogue',{
	extend: 'fc.combo.abstract',
	alias: ['widget.fc.combo.catalogue'],
	fieldLabel: '<b>Petici&oacute;n del cat&aacute;logo</b>',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione Petici\u00f3n...',
	hiddenName:'CATALOGUE_REQUEST_VALUE',
	valueField:'CR_ID',
    displayField:'CATALOGUE_REQUEST_SHOW',
	//store: Ext.create('fc.store.courts', {})
});
