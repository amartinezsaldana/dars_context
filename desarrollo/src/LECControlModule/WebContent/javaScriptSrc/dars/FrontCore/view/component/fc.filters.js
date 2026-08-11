
/**
 * Clase en la que se definen varios filtros genericos
 */


/**
 * Filtro predefinido para las columnas del grid. Solo filtra una vez apretada la tecla Enter.
 */
Ext.define('fc.grid.defaultFilter', {
	extend: 'Ext.grid.filters.filter.String',
	alias: ['widget.fc.grid.defaultFilter'],
	type: 'string',
	emptyText : '',
    itemDefaults: {
        enableKeyEvents : false,
        listeners : {
            specialkey : function (field, e) {
                if (e.getKey() === e.ENTER) {
                    var filter = this.up('gridcolumn').filter;
                    filter.setValue(filter.getValue(field));                   
                }
            }
        }
    }
	
});


//Mapeamos los valores de las propiedades correspondientes
Ext.define('Ext.override.util.Filter', {
	override: 'Ext.util.Filter',
	getState: function() {
		var me = this,
		state = this.callParent(arguments);
		if (me.type) {
			state.type = me.type;			
		}
		if (me.operator){
			state.operator = me.operator;
		}
		return state;
	}
});


/**
 * Override del filtro base para que pueda coger la propiedad type definida
 */
Ext.define('Ext.override.grid.filters.filter.Base', {
	override: 'Ext.grid.filters.filter.Base',
	createFilter: function(config, key) {
		var me = this,
		filter = me.callParent(arguments),
		//cargamos los valores de las propiedades
		type = me.getInitialConfig('type');		
		dbTable = me.getInitialConfig('dbTable');
		 
		filter.dbTable = dbTable;
		filter.type = type;
		return filter;
	}
});


/**
 * Filtro numerico
 */
Ext.define('fc.numFilter', {
	alias: ['widget.fc.numFilter'],
	extend: 'Ext.util.Filter',
	type: 'NUMERIC',
	operator: '=',
});


/**
 * Filtro de valores Boolean
 */
Ext.define('fc.booleanFilter', {
	alias: ['widget.fc.booleanFilter'],
	extend: 'Ext.util.Filter',
	type: 'BOOLEAN',
	operator: '='
});


/**
 * Filtro de cadenas de texto
 */
Ext.define('fc.stringFilter', {
	alias: ['widget.fc.stringFilter'],
	extend: 'Ext.util.Filter',
	type: 'STRING',
	operator: '='
});


/**
 * Filtro de fechas
 */
Ext.define('fc.dateFilter', {
	alias: ['widget.fc.dateFilter'],
	extend: 'Ext.util.Filter',
	type: 'DATE',
	operator: '='
});


/**
 * Filtro de listas
 */
Ext.define('fc.listFilter', {
	alias: ['widget.fc.listFilter'],
	extend: 'Ext.util.Filter',
	type: 'LIST',	
	operator: 'IN',
});


/**
 * Filtro custom de fecha 
 */
Ext.define('Ext.custom.grid.filter.Date', {
	extend: 'Ext.grid.filters.filter.Date',
	alias: 'grid.filter.dbdate'
});
