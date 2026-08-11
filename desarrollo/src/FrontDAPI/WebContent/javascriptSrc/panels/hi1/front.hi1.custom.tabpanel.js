/**
 * Panel para la visualización de peticiones duplicadas y otros datos en la misma ventana (por ejemplo el pdf del mandamiento).
 */
Ext.define('front.hi1duplicateReq.tabPanel',{
	extend: 'Ext.tab.Panel',
	initComponent: function () {
		var tabpanel = this;
		Ext.apply(tabpanel, {
			
			itemId: 'info.hi1request.TabPanel',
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