//Funciones del Panel: DATOS DE LA PETICION.


function onCspSelectFront(obj,fpId) {

	var service = Ext.getCmp(fpId + '_idComboServices_simpleForm');
	var serviceBlock = Ext.getCmp(fpId + '_idComboServiceBlocks');
	var datoAportado = Ext.getCmp(fpId + '_idComboInputFieldTypes_simpleForm');
	service.getStore().load({
		params: {
			'csp_id': Ext.getCmp(fpId+'_idComboCSPWarrant').getValue()
		}
	});

	//Eliminamos el catalogo de peticiones HIA que teniamos hasta el momento disponible.
	var hiaGrid = Ext.getCmp(fpId+'_HIAgrid');
	if(hiaGrid != 'undefined'){
		hiaGrid.store.removeAll();
	}
	service.enable();
	service.clearValue();
	service.clearInvalid();
	service.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

	serviceBlock.disable();
	serviceBlock.clearValue();
	serviceBlock.clearInvalid();
	serviceBlock.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

	datoAportado.enable();
	datoAportado.clearValue();
	datoAportado.clearInvalid();
	datoAportado.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

	//eliminar el formulario que hubiese
	removeInputFormPetitionsForm(fpId);
}

/*Funcion que carga el combo de servicio del formulario simple*/
function onCspSelectNoServiceBlockFront(obj,fpId){

	var service = Ext.getCmp(fpId+'_idComboServices_simpleForm');
	var inputFieldCombo = Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm');

	service.getStore().load({
		params: {
			'csp_id': Ext.getCmp(fpId+'_idComboCSP_simpleForm').getValue()
		}
	});
	var hiaGrid = Ext.getCmp(fpId+'_HIAgrid');
	hiaGrid.store.removeAll();
	service.enable();
	service.clearValue();
	service.clearInvalid();
	service.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

	inputFieldCombo.disable();
	inputFieldCombo.clearValue();
	inputFieldCombo.clearInvalid();
	inputFieldCombo.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

	//eliminar el formulario que hubiese
	removeInputFormPetitionsForm(fpId);
}
//Metodo que recarga el combo habilitado de los siguientes: Servicio, Bloque del Servicio y Peticion,
//del catalogo filtrando por el dato aportado, la respuesta solicitada y la operadora
//Este metodo es llamado por los combos idComboInputFieldTypes y idComboRequestRspDataTypes en los eventos de modificacion del record seleccionado
function onFilterCatalogueRequestFront(obj,fpId) {

	var service = Ext.getCmp(fpId+'_idComboServices');
	var serviceBlock = Ext.getCmp(fpId+'_idComboServiceBlocks');
	var catalogueRequest = Ext.getCmp(fpId+'_idComboCatalogueRequests');            

	if (!service.isDisabled()){
		service.getStore().load({
			params: {
				'input_field_type_id': Ext.getCmp(fpId+'_idComboInputFieldTypes').getValue(),
				'request_rsp_data_type_id': Ext.getCmp(fpId+'_idComboRequestRspDataTypes').getValue(),
				'csp_id': Ext.getCmp(fpId+'_idComboCSP').getValue()
			}
		});

		service.enable();
		service.clearValue();
		service.clearInvalid();
		service.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

		serviceBlock.disable();
		serviceBlock.clearValue();
		serviceBlock.clearInvalid();
		serviceBlock.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

		catalogueRequest.disable();
		catalogueRequest.clearValue();
		catalogueRequest.clearInvalid();
		catalogueRequest.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

		//eliminar el formulario que hubiese
		removeInputFormPetitionsForm(fpId);
	} 
}

/* Funcion que filtra el combo de catalogRequest en funcion del valor del combo de Servicio y el inputFieldType*/
function onFilterCatalogueRequestNoServiceBlockFront(obj,fpId) {

	var hiaGrid = Ext.getCmp(fpId+'_HIAgrid');
	hiaGrid.store.removeAll();

	hiaGrid.getStore().load({
		params : {
			'service_id' : Ext.getCmp(fpId+'_idComboServices_simpleForm').getValue(),
			'input_field_id' : Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').getValue()
		}
	});

	//Llamamos a la funcion que obtiene el parametro de entrada requerido y modifica el fieldlabel del formulario
	obtainInputFieldFront(obj,fpId);

	//eliminar el formulario que hubiese
	//removeInputFormPetitionsForm(fpId);
}

/* Funcion que filtra el combo de catalogRequest en funcion del valor del combo de Servicio y el inputFieldType
 * Esta funcion se utiliza en el modo EDICION y VISUALIZACION de una peticion, ya que en este panel no tenemos grid*/


//Funcion que obtiene el parametro de entrada requerido y modifica el fieldlabel del formulario
function obtainInputFieldFront(obj,fpId) {

	var paramInputFieldTypeId = obj.getValue();

	//eliminar el formulario que hubiese
	removeInputFormPetitionsForm(fpId);

	//aNadimos el formulario correspondiente al inputFieldType obtenido
	formType = 'front.inputForm_'+paramInputFieldTypeId;
	formToAdd = Ext.create(formType, {
		id: fpId+'_datosPeticion_inputFieldType_'+paramInputFieldTypeId+'_'+front.globalVariables.rdhiRequestId,
		padding: '0 10 0 10',
		attributes:{
			fpId: fpId
		}, layout: {
            type: 'table'
        },
        defaults: {
            // applied to each contained panel
            labelAlign: 'top',
            width: '100%'
        }
	});

	Ext.getCmp(fpId+'_datosPeticion').add(formToAdd);

	/*Anadimos el formulario que contiene los combos de fechas y horas salvo para los tipos 21 y 22*/
	if(paramInputFieldTypeId != 21 && paramInputFieldTypeId != 22){
		formDate = Ext.create('front.dateForm', {
			id: fpId+'_datosPeticion_dateForm'+'_inputForm_'+paramInputFieldTypeId,
			padding: '0 10 10 10',
			attributes:{
				fpId: fpId
			}, layout: {
                type: 'table'
            },
            defaults: {
                // applied to each contained panel
                labelAlign: 'top',
                width: '100%'
            }
		});
		Ext.getCmp(fpId +'_datosPeticion').add(formDate);
		//Almacenamos el id de los formularios añadidos para luego poder eliminarlos en el modo edicion del formulario
		Ext.getCmp(fpId + '_warrantPetitionsForm').attributes.formDateId = formDate.id;
	}

	//Almacenamos el id de los formularios añadidos para luego poder eliminarlos en el modo edicion del formulario
	Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formToAddId = formToAdd.id;

	Ext.getCmp(fpId+'_datosPeticion').updateLayout();	
}
//Funcion que elimina el formulario que habia, si estaba definido.
//formToAdd contendra el formulario que se esta mostrando
function removeInputFormPetitionsForm(fpId){
	if(Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formToAddId!=''){
		var inputFormToAddId = Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formToAddId;
		if(Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formDateId!=''){
			var formDateId = Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formDateId;
			Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(formDateId), true);
		}
		Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(inputFormToAddId));
		Ext.getCmp(fpId+'_datosPeticion').updateLayout();
	}else if(Ext.getCmp(fpId).attributes != undefined && Ext.getCmp(fpId).attributes.formToAddId!=''){
		var inputFormToAddId = Ext.getCmp(fpId).attributes.formToAddId;
		if(Ext.getCmp(fpId).attributes.formDateId!=''){
			var formDateId = Ext.getCmp(fpId).attributes.formDateId;
			Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(formDateId), true);
		}
		Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(inputFormToAddId));
		Ext.getCmp(fpId+'_datosPeticion').updateLayout();
	}
}
function onServiceSelectFront(obj,fpId) {

	var serviceBlock = Ext.getCmp(fpId+'_idComboServiceBlocks');
	var catalogueRequest = Ext.getCmp(fpId+'_idComboCatalogueRequests');

	serviceBlock.getStore().load({
		params: {
			'service_id': obj.getValue(),
			'input_field_type_id': Ext.getCmp(fpId+'_idComboInputFieldTypes').getValue(),
			'request_rsp_data_type_id': Ext.getCmp(fpId+'_idComboRequestRspDataTypes').getValue(),
			'csp_id': Ext.getCmp(fpId+'_idComboCSP').getValue()
		}
	});
	serviceBlock.enable();
	serviceBlock.clearValue();
	serviceBlock.clearInvalid();
	serviceBlock.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

	catalogueRequest.disable();
	catalogueRequest.clearValue();
	catalogueRequest.clearInvalid();
	catalogueRequest.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

	//eliminar el formulario que hubiese
	removeInputFormPetitionsForm(fpId);
}

//Funcion que, al seleccionar un valor del Combo de Service Blocks, filtra y habilita el Combo de Catalogue Requests, y los combo/campos siguientes se deshabilitan
//(salvo las fechas, que no es necesario deshabilitarlas ya que su valor no depende de ningun otro combo)
function onServiceBlockSelectFront(obj,fpId) {

	var catalogueRequest = Ext.getCmp(fpId+'_idComboCatalogueRequests');

	catalogueRequest.getStore().load({
		params: {
			'service_id': Ext.getCmp(fpId+'_idComboServices').getValue(),
			'service_block_id': obj.getValue(),
			'input_field_type_id': Ext.getCmp(fpId+'_idComboInputFieldTypes').getValue(),
			'request_rsp_data_type_id': Ext.getCmp(fpId+'_idComboRequestRspDataTypes').getValue(),
			'csp_id': Ext.getCmp(fpId+'_idComboCSP').getValue()
		}
	});

	catalogueRequest.enable();
	catalogueRequest.clearValue();
	catalogueRequest.clearInvalid();
	catalogueRequest.store.clearFilter(false); //limpiamos el filtro de busqueda del combo

	//eliminar el formulario que hubiese
	removeInputFormPetitionsForm(fpId);
}

/*Funcion que al seleccionar un valor del combo de Servicios, filtra el combo de InputFieldType para mostrar solo aquellos tipos de datos
 * que se correspondan con el servicio seleccionado (relacionados a traves del catalogRequest)*/
function onServiceSelectNoServiceBlockFront(obj,fpId) {

	var inputFieldCombo = Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm');

	var hiaGrid = Ext.getCmp(fpId+'_HIAgrid');
	hiaGrid.store.removeAll();

	inputFieldCombo.getStore().load({
		params: {
			'service_id': obj.getValue(),
			'csp_id': Ext.getCmp(fpId+'_idComboCSP_simpleForm').getValue()
		}
	});

	inputFieldCombo.enable();
	inputFieldCombo.clearValue();
	inputFieldCombo.clearInvalid();
	inputFieldCombo.store.clearFilter(false);

	//eliminar el formulario que hubiese
	removeInputFormPetitionsForm(fpId);
}

/*Funcion que convierte el valor de la propiedad del fichero de configuracion que controla el formulario 
con los combos correspondientes */
function hiddeComplexForm(propertyParam){
	/*Comentado porque no se va a utilizar de momento el hidden_complex_filtering*/
	/*Propertyparam es la propiedad obtenida de hidden_complex_filtering, del fichero Configuration.properties*/
	/*if(propertyParam =='true'){
		return true;
	}	
	else{
		return false;
	}*/
	return true;
}