/**
 * Definicion de la clase 'front.tabpanel', tabPanel principal
 */
Ext.define('front.tabpanel', {
	extend: 'Ext.tab.Panel',
	plain: true,  //remove the header border
    activeTab: 0,
    //region:'center',
    //layout: 'border',
	autoScroll:false,
	id: 'frontTabPanel'
});