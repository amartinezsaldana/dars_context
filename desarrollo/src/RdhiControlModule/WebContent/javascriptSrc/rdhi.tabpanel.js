/**
 * Definicion de la clase 'rdhi.tabpanel', tabPanel principal en el proyecto RDHI
 */
Ext.define('rdhi.tabpanel', {
	extend: 'Ext.tab.Panel',
	plain: true,  //remove the header border
    activeTab: 0,
    //region:'center',
    //layout: 'border',
	autoScroll:false,
	id: 'rdhiTabPanel'
});