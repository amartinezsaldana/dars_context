/* Definicion del panel sobre el que visualizaremos el PDF del adjunto del Oficio */
Ext.define('ofi.panel.PDF', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var pdfPanel = this;
		
		Ext.apply(pdfPanel, {
			title: 'Visualizaci&oacute;n del PDF del Oficio',
			collapseMode: 'header',
			collapsible: true,
			layout: 'fit',
			listeners:{
				beforerender: function(panel, opts){
					
					if(pdfPanel.attributes.oficio_id != null){
						checkPDFContent(pdfPanel.attributes.oficio_id).then(
								//RESOLVE
								function(rutaPDF){
									panel.add(getPDFIframe(rutaPDF));
								},
								//REJECT
								function(){
									panel.add(createErrorPanel());
								}
						);
					}else{
						this.collapse();
					}
				}
			}
		});
		pdfPanel.callParent(arguments);
	}		
});



/* Definicion del panel de error mostrado al fallar la carga del PDF del Oficio */
Ext.define('ofi.panel.errorPanel', {
	extend: 'Ext.Panel',
	alias: ['widget.ofi.panel.errorPanel'],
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
				html:['Se ha producido un error al cargar el Oficio.'],
				padding: '15,10,15,10'
			}]
		});
		errorPanel.callParent(arguments);
	}		
});


function createErrorPanel(){ 
	errorPanel = {
		xtype: 'ofi.panel.errorPanel',
		itemId: 'ofi.panel.errorPanel'
	};					   

	return errorPanel;	
}	