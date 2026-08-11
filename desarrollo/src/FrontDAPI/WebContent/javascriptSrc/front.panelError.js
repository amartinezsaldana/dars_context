
Ext.define('panel.Error', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var errorPanel = this;
		Ext.apply(errorPanel, {			
			padding: '0,0,20,0',
			margin: '0, 0, 0, 260',
			layout:{
				type: 'table',
				columns: 2,
				tableAttrs: {
					style: {
						width: '100%',
						height: '100%'
					}
				}
			}, 
			items:[{
				xtype: 'image',
				src: 'images/icon-error.png',
				padding: '10,5,15,5'
			},
			{	
				xtype: 'panel',
				anchor: '100%',
				html:['Se ha producido un error al cargar el mandamiento.'],
				padding: '15,10,15,10'
			}]
		});
		errorPanel.callParent(arguments);
	}		
});


function createErrorPanel(){ 
	errorPanel = Ext.create('panel.Error',{});					   

	return errorPanel;	
}	