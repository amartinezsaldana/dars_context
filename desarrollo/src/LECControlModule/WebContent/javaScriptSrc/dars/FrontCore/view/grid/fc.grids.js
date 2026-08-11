/**
 * Clase que contendra las definiciones de los grids base de la aplicacion 
 */
Ext.define('fc.grid.abstract',{
	extend: 'Ext.grid.Panel',
	minHeight: 120,
	anchor: '100% 100%',
	collapsible: false,
	loadMask: true,
	autoScroll: true,
	autoLoad: true,
	border: true,
	scrollable: true,
	reserveScrollbar: true,
	loadingText: 'Cargando datos',
	emptyText: 'No se han encontrado datos',
	viewConfig: {
		enableTextSelection: true,
		markDirty: false,
		hideMode : 'display',
		minHeight: 100,
	},
//	constructor: function(config){		
//		Ext.apply(this, config);
//		this.initConfig(config);
//		this.callParent(config);
//	},
})