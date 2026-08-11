/*Funciones para la visualizacion de un PDF*/
function reloadPDFPanel(fpId, rutaPDF){
	var pdfPanel = Ext.getCmp(fpId + '_PDF_panel');
	
	resetPDFPanel(pdfPanel);
		
	if(rutaPDF != 'undefined'){
			/*Si se ha encontrado el adjunto, leeremos el fichero y lo mostraremos al usuario.*/
			pdfPanel.add(getPDFIframe(rutaPDF));
	}else{
		pdfPanel.add(createErrorPanel());
	}
	pdfPanel.doLayout();
	pdfPanel.expand();
}
/*Funciones para la visualizacion de un PDF*/
function reloadPDFPanelItemDown(pdfPanel, rutaPDF){
	
	resetPDFPanel(pdfPanel);
		
	if(rutaPDF != 'undefined'){
			/*Si se ha encontrado el adjunto, leeremos el fichero y lo mostraremos al usuario.*/
			pdfPanel.add(getPDFIframe(rutaPDF));
	}else{
		pdfPanel.add(createErrorPanel());
	}
	pdfPanel.doLayout();
	pdfPanel.expand();
}

function getPDFIframe(rutaPDF){

	var component = { 
			id: Ext.id(),
			xtype: 'component',
			anchor: '100%, 100%',
			itemId: 'iframeComp',
			name: 'iframeComp',
			autoEl: {
				tag: 'iframe',
				src: '/FrontDAPI/LoadPDFContent?ruta_PDF='+rutaPDF
			}					
	};
	return component;
}

function resetPDFPanel(pdfPanel){
	//Borramos el PDF anterior
	while(f = pdfPanel.items.first()){
		pdfPanel.remove(f, true);
	}
}