/**
 * Clase que contendrá las funciones del formulario de lecrim
 */

/**
 * Método para crear una nueva peticon en BBDD
 * @param ofiRecord
 * @param reqRecord
 * @returns
 */
function createRequest(reqRecord){

	//console.log('creamos una nueva peticion');
	return new Ext.Promise(function(resolve, reject) {
		//Codificamos el objeto data de cada uno de los records
		var jsonReqData = Ext.JSON.encode(reqRecord.data);
		Ext.Ajax.request({
			url: 'CreateLecRequest',
			method: 'POST',
			params: {
				reqData: jsonReqData
			},
			success: function(response) {
				var json = doJSON(response.responseText);
				
				if (json.success) {
					let lc003Id =  json.parametros[0].valor;
					//console.log('success');
					resolve(lc003Id);
				} else {
					var errorMsg = 'Se ha producido un error al insertar una nueva peticion para el oficio: '+reqRecord.data.LC002_ID;
					//console.log('failure');
					reject(errorMsg);
				}
			},
			failure: function() {
				//console.log('error llamada creacion peticion');
				reject('Se ha producido un error en la llamada al servlet CreateLecRequestServlet para el oficio:'+ reqRecord.data.LC002_ID);
			},
		})
	});
}


/**
 * Funcion para generar los ficheros de la peticion pasada como parametro.
 * @param lc003Id
 * @returns
 */
function generateLecReqFile(lc003Id){
	//console.log('generamos el xml de la peticion: '+lc003Id);
	return new Ext.Promise(function(resolve, reject) {
		Ext.Ajax.request({
			url: 'GenerateLecFile',
			method: 'POST',
			params: {
				LEC_REQ_ID: lc003Id
			},
			success: function(response) {
				var json = doJSON(response.responseText);
				if (json.success) {
					//console.log('success confirmacion');
					resolve("Fichero generado OK");
				} else {
					var errorMsg = 'Se ha producido un error generar la peticion: '+lc003Id ;
					//console.log('failure');
					reject(errorMsg);
				}
			},
			failure: function() {
				//console.log('error llamada creacion peticion');
				reject('Se ha producido un error en la llamada al servlet GenerateLecFile error generar la peticion: '+lc003Id );
			}
		})
	});
	
}
/**
 * Funcion para iterar sobre una lista de peticiones y crearlas en el sistema
 * @param ofiRecord
 * @param reqRecordList
 * @returns
 */
function iterateCreateLecReqList(ofiRecord, reqRecordList, index, auxGeneratedLecList){

	return new Ext.Promise(function(resolve, reject) {
		//console.log('iteracion de peticion');
		let reqRecord = reqRecordList[index];
		//Añadimos el id del mandamiento al record de la peticion
		reqRecord.set('LC002_ID', ofiRecord.data.LC002_ID);
		//Llamamos a la funcion para crear una peticion
		createRequest(reqRecord).then(
				function(lc003Id){
					//Añadimos el ID de la peticion generada a la lista de peticiones generadas
					auxGeneratedLecList.push(lc003Id);
					var indexInc = index+1;
					if(reqRecordList.length > indexInc){
						//console.log('iteramos de nuevo las peticiones restantes');
						resolve(iterateCreateLecReqList(ofiRecord, reqRecordList, indexInc, auxGeneratedLecList));
					}else{
						//console.log('salimos del buclo de iteracion OK');
						//Salimos del bucle
						resolve(auxGeneratedLecList);
					}
				},
				function(error){
					//console.log('error al generar el fichero de la peticion');
					reject();
				}
		);
	});
}


/**
 * Funcion para iterar la lisa de peticiones a confirmar
 * @param generateLecReqList
 * @returns
 */
function iterateGenerateLecRequest(generateLecReqList){
	
	//console.log('iteramos la confirmacion de peticiones');
	return new Ext.Promise(function(resolve, reject) {
		let lc003Id = generateLecReqList.shift();
		//Llamamos a la funcion para crear una peticion
		generateLecReqFile(lc003Id).then(
				function(/*param*/){
					if(generateLecReqList.length > 0){
						//console.log('iteramos la confirmacion para las peticiones restantes');
						resolve(iterateGenerateLecRequest(generateLecReqList));
					}else{
						//console.log('salimos del buclo de iteracion de confirmacion');
						resolve();
					}
				},
				function(error){
					//console.log('error al generar el fichero de la peticion');
					reject('Error al confirmar las peticiones');
				}
		)
	});
}


/**
 * Funcion para iterar la lista de csps para los que hayq ue crear oficios y peticiones. 
 * @param cspList
 * @param record
 * @param reqRecordList
 * @returns
 */
//function iterateCspList(cspList, record, reqRecordList){
function iterateCspList(cspList, record, reqRecordList){

	return new Ext.Promise(function(resolve, reject) {
		//Procesamos la lista para recuperar un cspId existente
		let cspRecord = cspList.shift();
		record.set('LC002_CSP_ID', cspRecord.data.CSP_ID);
		//console.log('iteramos csp: ' +cspRecord.data.CSP_ID);
		createDiligencia(record).then(
				function (diligenciaId){
					record.set("LC002_LC001_ID", diligenciaId);
					createOficio(record).then(
							function(lc002Id){
								//console.log('oficio creado correctamente: '+lc002Id);
								record.set('LC002_ID', lc002Id);
								/**
								 * Iteramos la lista de peticiones del grid para crearlos en el sistema para el oficio actual.
								 */
								var auxGeneratedLecList = [];
								iterateCreateLecReqList(record, reqRecordList, /*index*/ 0, auxGeneratedLecList ).then(
										function(auxGeneratedLecList){
											generatePdfOficio(record.get('LC002_ID')).then(
													//RESOLVE
													function(){
														iterateGenerateLecRequest(auxGeneratedLecList).then(
																function(){
																	if(cspList.length > 0){
																		resolve(iterateCspList(cspList, record, reqRecordList));
																	}else{
																		resolve('fin de la generacion');
																	}
																},
																function(errorMsg){
																	reject('Error al confirmar la lista de peticiones');
																}
														);
													},
													//REJECT
													function(){
														reject('Error al crear el PDF del Oficio');
													}
											);
											/**
											 * Iteramos la confirmacion de las peticiones del oficio
											 */
											//TODO distinguir los permisos de usuario a la hora de confirmar
										},
										function(error){
											//console.log('Error al confirmar las peticiones');
											reject();
										}
								);
							},
							function(errorMsg){
								//console.log('error al crear un nuevo oficio');
								reject('error al crear un nuevo oficio');
							}
					);
				},
				function (errorMsg){
					//console.log('Se ha producido un error al crear un oficio');
					reject('Se ha producido un error al crear un oficio');
				}
		)
	});
};

/**
 * 
 * @param record -> record con los datos necesarios para la creacion de la diligencia y el oficio
 * @param requestRecordList -> lista de records con los datos necesarios para la creacion de peticiones, 
 * cada record de la lista se corresponde con una peticion a crear
 * @returns
 */
function submitFormCreation(cspList, record, reqRecordList){

	//console.log('lista de peticiones a crear:  ' +reqRecordList);

	return new Ext.Promise(function(resolve, reject) {
		iterateCspList(cspList, record, reqRecordList).then(
				function(){
					resolve();
				},function(errorMsg){
					reject('error al iterar csps');
				}
		)
	});
}

/**
 * Funcion para mostrar el formulario correspondiente segun el tipo de dato aportado
 * @param incTypeId
 */
lec.form.configureFormFieldByInputType = function configureFormFieldByInputType(form, inputTypeId){
	//Recuperamos el fieldSet que tenemos que modificar.
	const fieldSet = form.down('component[itemId/="fieldset.data"]');
	//var fieldSet = form.down('component[itemId/="lec.fieldset.reqData"]');
	const comp = form.down('component[itemId/="field.dummy"]');
	//recuperamos el index del componente dummy para insertar el panel en el index correspondiente
	var index = fieldSet.items.indexOf(comp);

	//Comprobamos si existe un panel previo
	var oldForm = form.down('component[itemId/="container.inputField_"]');
	if(oldForm != null && typeof oldForm != 'undefined'){
		fieldSet.remove(oldForm, true);
		fieldSet.updateLayout();
	}
	//Creamos el panel en unfcion del tipo de incidencia
	var itemPanel = Ext.create('lec.container.inputField_'+inputTypeId,{});

	fieldSet.insert(index+1, itemPanel);
	fieldSet.updateLayout();
};

