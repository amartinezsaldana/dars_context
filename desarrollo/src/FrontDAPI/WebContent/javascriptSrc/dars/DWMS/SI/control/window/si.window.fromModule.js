function openSgiWindowOnModule(component, incTypeId, itemId){
	
	var sgiForm = Ext.create('sgi.mainForm',{
		id: Ext.id()+'_from_dwmsModule_',
		itemId: 'dwms.sgi.form.inc'
	});
	
	if(incTypeId != null && typeof incTypeId != 'undefined'){
		sgiForm.setIncTypeParam(incTypeId);
	}
	sgiForm.setFormMode('create');
	sgiForm.setItemToLoadId(itemId);

	var window = Ext.create('Ext.window.Window', {
		layout: 'fit',
		resizable: false,
		draggable: false,
		renderTo: component.id,
		monitorResize : true,
		closeAction: 'destroy',
		maximized : true,
		alwaysOnTop : true,
		items:[
		       sgiForm
		       ]
	});
	window.show();
}