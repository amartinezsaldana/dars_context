/*Definimos un panel sobre el que visualizaremos el PDF del adjunto del mandamiento.*/
Ext.define('front.panel.PDF', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var pdfPanel = this;
		Ext.apply(pdfPanel, {
			title: 'Visualizacion del PDF de Mandamiento',
			collapseMode: 'header',
			collapsible: true,
			layout: 'fit',
			listeners:{
				beforerender: function(panel, opts){
					
					//Si no se le pasa parametro no se visualiza el PDF.
					if(pdfPanel.attributes.warrant_id != null){
						Ext.Ajax.request({
							url : '/FrontDAPI/CheckPDFContentFile',
							method: 'POST',
							params: 
							{ 
								warrant_id: pdfPanel.attributes.warrant_id
	
							},
							success: function (result,request){  
								var json = doJSON(result.responseText);
								if(json.success){
									/*Si se ha encontrado el adjunto, leeremos el fichero y lo mostraremos al usuario.*/
									var rutaPDF = getParametro(json.parametros, "rutaPDF").valor;  
									panel.add(getPDFIframe(rutaPDF));
									
								}else{
									panel.add(createErrorPanel());
								}
							},
							failure: function (result, request){
								panel.add(createErrorPanel());
							}
						});			        		
					}else{
						this.collapse();
					}
				}
			}
		});
		pdfPanel.callParent(arguments);
	}		
});