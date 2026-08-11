/*Tab panel custom del que extenderan otros tabPanel con configuraciones propias */
Ext.define('front.custom.tabPanel', {
	extend: 'Ext.tab.Panel',
	initComponent: function () {
		var customtabpanel = this;
		Ext.apply(customtabpanel, {
			deferredRender:false,
			activeItem: 0,
			layout: 'fit',
			hideHeaders: true,
			enableTabScroll:true,
			resizable: true,
        	titleCollapse : false,
		});
		customtabpanel.callParent(arguments);
	}
});



/**
 * Panel para la visualización de peticiones duplicadas y otros datos en la misma ventana (por ejemplo el pdf del mandamiento).
 */
Ext.define('front.duplicateReq.tabPanel',{
	extend: 'Ext.tab.Panel',
	initComponent: function () {
		var tabpanel = this;
		Ext.apply(tabpanel, {
			
			itemId: 'info.request.TabPanel',
			region: 'south',
			deferredRender:false,
			activeItem: 0,
			layout: 'fit',
			hideHeaders: true,
			enableTabScroll:true,
			resizable: true,
        	resizeHandles:'n',
        	collapsible: true,
        	height: '30%',
        	headerPosition : 'right',
        	titleCollapse : false,
        	floatable :false,
        	cls: 'dmws-tab-panel'
		});
		tabpanel.callParent(arguments);
	}
});