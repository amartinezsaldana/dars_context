/**
 * Javascript utilizado para sobreescribir componentes de ExtJs cuyo comportamiento queremos adaptar
 * o para correccion de bugs de la libreria.
 */

/*********************************CUSTOM PAGING TOOLBAR *********************************************/
Ext.define('Ext.custom.toolbar.Paging',{
	extend: 'Ext.toolbar.Paging',
	xtype: 'custompagingtoolbar',
	getPagingItems: function() {
		var me = this,
		inputListeners = {
				scope: me,
				blur: me.onPagingBlur
		};

		inputListeners[Ext.supports.SpecialKeyDownRepeat ? 'keydown' : 'keypress'] = me.onPagingKeyDown;

		return [{
			itemId: 'first',
			tooltip: me.firstText,
			overflowText: me.firstText,
			iconCls: Ext.baseCSSPrefix + 'tbar-page-first',
			disabled: true,
			handler: me.moveFirst,
			scope: me
		},{
			itemId: 'prev',
			tooltip: me.prevText,
			overflowText: me.prevText,
			iconCls: Ext.baseCSSPrefix + 'tbar-page-prev',
			disabled: true,
			handler: me.movePrevious,
			scope: me
		},
		me.beforePageText,
		{
			xtype: 'tbtext',
			itemId: 'beforeTextItem'
		},
		{
			xtype: 'tbtext',
			itemId: 'afterTextItem',
			text: Ext.String.format(me.afterPageText, 1)
		},
		{
			itemId: 'next',
			tooltip: me.nextText,
			overflowText: me.nextText,
			iconCls: Ext.baseCSSPrefix + 'tbar-page-next',
			disabled: true,
			handler: me.moveNext,
			scope: me
		},{
			itemId: 'last',
			tooltip: me.lastText,
			overflowText: me.lastText,
			iconCls: Ext.baseCSSPrefix + 'tbar-page-last',
			disabled: true,
			handler: me.moveLast,
			scope: me
		},
		'-',
		{
			itemId: 'refresh',
			tooltip: me.refreshText,
			overflowText: me.refreshText,
			iconCls: Ext.baseCSSPrefix + 'tbar-loading',
			disabled: me.store.isLoading(),
			handler: me.doRefresh,
			scope: me
		}
		,
		{
			xtype: 'numberfield',
			itemId: 'inputItem',
			name: 'inputItem',
			cls: Ext.baseCSSPrefix + 'tbar-page-number',
			allowDecimals: false,
			minValue: 1,
			hideTrigger: true,
			enableKeyEvents: true,
			keyNavEnabled: false,
			selectOnFocus: true,
			submitValue: false,
			// mark it as not a field so the form will not catch it when getting fields 
			isFormField: false,
			width: me.inputItemWidth,
			margin: '-1 2 3 2',
			listeners: inputListeners,
			hidden: true
		}
		];
	},

//	@private 
	onLoad : function(){
		var me = this,
		pageData,
		currPage,
		pageCount,
		afterText,
		count,
		isEmpty,
		item;

		count = me.store.getCount();
		isEmpty = count === 0;
		if (!isEmpty) {
			pageData = me.getPageData();
			currPage = pageData.currentPage;
			pageCount = pageData.pageCount;

			// Check for invalid current page. 
			if (currPage > pageCount) {
				me.store.loadPage(pageCount);
				return;
			}

			afterText = Ext.String.format(me.afterPageText, isNaN(pageCount) ? 1 : pageCount);
		} else {
			currPage = 0;
			pageCount = 0;
			afterText = Ext.String.format(me.afterPageText, 0);
		}

		Ext.suspendLayouts();
		item = me.child('#afterTextItem');
		if (item) {    
			item.setText(afterText);
		}
		item = me.getInputItem();
		if (item) {
			item.setDisabled(isEmpty).setValue(currPage);
			//
			me.child('#beforeTextItem').setText(currPage);
		}
		me.setChildDisabled('#first', currPage === 1 || isEmpty);
		me.setChildDisabled('#prev', currPage === 1 || isEmpty);
		me.setChildDisabled('#next', currPage === pageCount  || isEmpty);
		me.setChildDisabled('#last', currPage === pageCount  || isEmpty);
		me.setChildDisabled('#refresh', false);
		me.updateInfo();
		Ext.resumeLayouts(true);

		if (!me.calledFromRender) {
			me.fireEvent('change', me, pageData);
		}
	},


//	@private 
	readPageFromInput : function(pageData){
		var inputItem = this.getInputItem(),
		pageNum = false,
		v;

		if (inputItem) {
			v = inputItem.getValue();
			pageNum = parseInt(v, 10);
			if (!v || isNaN(pageNum)) {
				inputItem.setValue(pageData.currentPage);
				me.child('#beforeTextItem').setText(pageData.currentPage);
				return false;
			}
		}
		return pageNum;
	},

//	@private 
	onPagingBlur : function(e){
		var inputItem = this.getInputItem(),
		curPage;

		if (inputItem) {
			curPage = this.getPageData().currentPage;
			inputItem.setValue(curPage);
			me.child('#beforeTextItem').setText(curPage);
		}
	}

});

/********************************************CUSTOM BOUNDLIST **********************************************/
/*Hacemos un override del componente BoundList (lista desplegable de los combos) para que usen
 nuestro componente pagingToolbar custom en lugar del de ExtJs */
Ext.define('Ext.custom.view.BoundList',
		{override:'Ext.view.BoundList',
	requires: ['Ext.layout.component.BoundList', 'Ext.custom.toolbar.Paging'],
	createPagingToolbar: function() {
		return Ext.widget('custompagingtoolbar', {
			id: this.id + '-paging-toolbar',
			pageSize: this.pageSize,
			store: this.dataSource,
			border: false,
			ownerCt: this,
			ownerLayout: this.getComponentLayout()
		});
	}
		});



/******************************************* CUSTOM AJAX PROXY ***************************************************/
/* Override sobre el componente filtro de Ext.js para a�adir las propiedades typo y dbTable(propiedades ya definidas o podemos a�adir toda 
 * las propiedadescustom que queramos) al objeto filtro que se pasa en la request de la llamada ajax hacia la parte de backend */
//Override filtro base
Ext.define('Ext.override.grid.filters.filter.Base', {
	override: 'Ext.grid.filters.filter.Base',
	createFilter: function(config, key) {
		var me = this,
		filter = me.callParent(arguments),
		//cargamos los valores de las propiedades
		type = me.getInitialConfig('type');		
		dbTable = me.getInitialConfig('dbTable');
		
		//A�adimos los valores al filtro
		filter.dbTable = dbTable;
		filter.type = type;
		return filter;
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
		if (me.dbTable){
			state.dbTable = me.dbTable;
		}
		return state;
	}
});


/******************************************* CUSTOM DATE PARSE FUNCTION **********************************************/
/*Funcion creada para hacer un override del parseador de fechas de EXTJS que usen el formato
 YmdHisO - para mas info ver ticket 0002858*/
//Ext.Date.parseFunctions['YmdHisO'] = function(date, strict) {
Ext.Date.parseFunctions['YmdHis*'] = function(date, strict) {
	//la fecha recibida SIEMPRE debe tener el formato: - yyyyMMddHHmmssZZZZ
	var year = date.substr(0,4);
	var month = date.substr(4,2);
	var day = date.substr(6,2);
	var hour = date.substr(8,2);
	var min = date.substr(10,2);
	var sec = date.substr(12,2);
	/*Importante: los meses empiezan a contar de 0 a 11, por eso el month-1*/
	var parsedDate = new Date(year, month-1, day, hour, min, sec);
    return parsedDate;
};

/*******************************CUSTOM GRID COLUMN BOOLEAN NUMBER FILTER *******************************************/

/*Creamos un custom boolean number filter para poder utilizar como filtro valores numericos como booleans (0 = false, !0 = true)*/
Ext.define('Ext.custom.dwms.grid.column.filter.Boolean', {
	extend: 'Ext.grid.filters.filter.Boolean',
	alias: 'grid.filter.booleanNumber',
	dbTable: ''
});


/*******************************CUSTOM GRID COLUMN TEXT FILTER *******************************************/

/*Creamos un custom grid column filter, para utilizar como filtro en las columnas de los grid de la aplicaci�n que sean campos de texto
 * este filtro esta configurado de forma que solamente realice la accion de filtrar cuando se pulse la telca INTRO (event.ENTER)*/
Ext.define('Ext.custom.dwms.grid.column.filter.String', {
	extend: 'Ext.grid.filters.filter.String',
	alias: 'grid.filter.frontFilterString',
	//DBtable -> tabla sobre la que realizar el filtrado
	dbTable: '',
	type: 'string',
	fieldType: 'string',
	itemDefaults: {
		emptyText: '',
//		enableKeyEvents : false,
//		listeners : {
//		specialkey : function (field, e) {
//		if (e.getKey() === e.ENTER) {
//		var filterColumn = this.up('gridcolumn').filter;
//		//Asignando el valor del campo al filtro provocamos que el grid se recargue
//		filterColumn.setValue(field.getValue()); 
//		}
//		}
	}
,
onInputKeyUp: function (field, event){
	/**En el evento al pulsar una tecla, llamamos al metodo setValue del filtro*/
//	if (e.getKey() === e.ENTER) {
//	//var filterColumn = this.up('gridcolumn').filter;
//	//var filterColumn = this;
//	//Asignando el valor del campo al filtro provocamos que el grid se recargue
//	filterColumn.setValue(field.getValue()); 
//	}
	//Llamamos a la funcion del filtro para setear el valor
	var filterColumnMenu = this;
	filterColumnMenu.setValue(field.getValue(), event);	
},
/**Override del metodo setValue del filtro para los grids de la aplicacion de tipo 'frontFilterString'*/
setValue: function (value, event) {
	var filterColumnMenu = this;

	if (filterColumnMenu.inputItem) {
		filterColumnMenu.inputItem.setValue(value);
	}
	/**Seteamos el valor en filtro que usamos para cargar el store*/
	filterColumnMenu.filter.setValue(value);
	
	/**Si el evento es pulsar la tecla intro, recargamos el grid */
	if(event.getKey() === event.ENTER){
		if (value && filterColumnMenu.active) {
			filterColumnMenu.updateStoreFilter(filterColumnMenu.filter);
		} else {
			filterColumnMenu.setActive(!!value);
		}
	}
}
});



/**************CUSTOM ROWEXPANDER******************/
/**Definimos un overryde del RowExpander por defecto para ocultar el icono en caso de que no haya resultados.**/
Ext.define('CustomRowExpander', {
	extend: 'Ext.grid.plugin.RowExpander',
	alias: 'plugin.customrowexpander',
	pluginId: 'rowexpander',
	rowBodyTpl: new Ext.XTemplate(), //empty since we want to render inside the body
	expandOnDblClick: false,
	selectRowOnExpand: false,
	expandOnEnter: false,

	closeAllExcept: function(record) {
		//console.log('expander ' + this.id);
		//console.log(record);
		var me = this,
		records = me.getCmp().getStore().getRange(),
		length = records.length;
		var rec;

		for (var i = 0; i < length; i++) {
			rec= records[i];
			if (record !== rec && me.recordsExpanded[rec.internalId]) {
				me.toggleRow(i, rec);
			}
		}
	},
	isCollapsed: function (rowIdx) {
		var me = this,
		rowNode = me.view.getNode(rowIdx),
		row = Ext.fly(rowNode, '_rowExpander');

		return row.hasCls(me.rowCollapsedCls);
	},
	expand: function (rowIdx) {
		
		//console.log(rowIdx);
		if (this.isCollapsed(rowIdx) == true) {
			this.toggleRow(rowIdx, this.grid.getStore().getAt(rowIdx));
			//console.log(this.grid.getStore().getAt(rowIdx));
		}
	},
	collapse: function (rowIdx) {
		if (this.isCollapsed(rowIdx) == false) {
			this.toggleRow(rowIdx, this.grid.getStore().getAt(rowIdx));
		}
	}
});



///// -> https://stackoverflow.com/questions/21788003/how-can-i-get-the-extjs-rowexpander-to-only-show-the-icon-on-certain-rows
//Ext.define('MyApp.plugins.RowExpander', {
//extend: 'Ext.grid.plugin.RowExpander',
//alias: 'plugin.rowexpanderplus',
//getHeaderConfig: function () {
//    var me = this;
//
//    return {
//        width: 24,
//        lockable: false,
//        sortable: false,
//        resizable: false,
//        draggable: false,
//        hideable: false,
//        menuDisabled: true,
//        tdCls: Ext.baseCSSPrefix + 'grid-cell-special',
//        innerCls: Ext.baseCSSPrefix + 'grid-cell-inner-row-expander',
//        renderer: function (value, metadata, record, a, b, store, grid) {
//            if (record.data.notes.length === 0) {
//                return '<div></div>';
//            }
//
//            // Only has to span 2 rows if it is not in a lockable grid.
//            if (!me.grid.ownerLockable) {
//                metadata.tdAttr += ' rowspan="2"';
//            }
//            return '<div class="' + Ext.baseCSSPrefix + 'grid-row-expander" role="presentation"></div>';
//        },
//        processEvent: function (type, view, cell, rowIndex, cellIndex, e, record) {
//            if (type == "mousedown" && e.getTarget('.' + Ext.baseCSSPrefix + 'grid-row-expander')) {
//                me.toggleRow(rowIndex, record);
//                return me.selectRowOnExpand;
//            }
//        }
//    };
//}
//});