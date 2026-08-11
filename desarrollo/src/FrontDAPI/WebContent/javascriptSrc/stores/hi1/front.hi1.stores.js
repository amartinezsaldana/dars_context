/**
*Store para el grid de hi1 de copia de peticiones
*/
Ext.define('front.store.grid.hi1.copiar', {
	extend: 'Ext.data.Store',
	model: 'front.grid.hi1.copyReqModel',
	itemId: 'hi1StoreGridCopiar',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
    proxy: {
        type: 'ajax',
        url : '/WarrantManagementModule/LoadHi1GridCopy',
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'HI1_REQUEST_PK_ID',
             direction: 'DESC' 
         }
    ],
    autoLoad: true
});