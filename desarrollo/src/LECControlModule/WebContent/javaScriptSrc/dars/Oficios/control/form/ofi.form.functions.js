/**
 * Clase para la definicion e implementacion de las funciones relativas a oficios judiciales 
 */

/**
 * Funcion para crear una nueva diligencia previa en BBDD
 * @returns
 */
function createDiligencia(record){
	
	console.log(record);
	return new Ext.Promise(function(resolve, reject) {
		 Ext.Ajax.request({
	            url: 'CreateDiligencia',
	            method: 'POST',
	            params: {
	            	court_id: record.data.LC002_COURT_ID,
	            	procedure_type_id:  record.data.LC002_PROC_TYPE_PK_ID,
	            	procedure_number:  record.data.LC002_PROC_NUMBER ,
	            	ad_hnode_id:  record.data.LC003_AD_H_NODE_ID ,
	            	diligencia_type_id:  record.data.LC001_LC024_ID ,
	            },
	            success: function(response) {
	                var json = doJSON(response.responseText);

	                if (json.success) {
	                	let lc001Id = json.parametros[0].valor;
	                	resolve(lc001Id);
	                } else {
	                    var errorMsg = 'Se ha producido un error al insertar una nueva diligencia';
	                    reject(errorMsg);
	                }
	            },
	            failure: function() {
	                reject('Se ha producido un error en la llamada al servlet CreateDiligenciaServlet');
	            },
	        });
	});
}

/**
 * Funcion para crear un nuevo oficio en BBDD
 * @returns
 */
function createOficio(record){
	console.log("record del oficio:" +record);
	return new Ext.Promise(function(resolve, reject) {
		 Ext.Ajax.request({
	            url: 'CreateOficio',
	            method: 'POST',
	            params: {
	            		document_date: record.data.LC002_DOCUMENT_DATE_STR,
	            		csp_id: record.data.LC002_CSP_ID,
	            		diligencia_id: record.data.LC002_LC001_ID,
	            		court_id: record.data.LC002_COURT_ID,
	            		procedure_number: record.data.LC002_PROC_NUMBER,
	            		procedure_type: record.data.LC002_PROC_TYPE_PK_ID,
	            		ad_hNode_id: record.data.LC003_AD_H_NODE_ID,
	            		lea_id: record.data.LC002_LEA_ID,
	            		request_type: ofi.requestTypes.lecrim
	            },
	            success: function(response) {
	                var json = doJSON(response.responseText);

	                if (json.success) {
	                	let lc002Id =  json.parametros[0].valor;
	                	resolve(lc002Id);
	                } else {
	                    var errorMsg = 'Se ha producido un error al insertar un nuevo oficio';
	                    reject(errorMsg);
	                }
	            },
	            failure: function() {
	                reject('Se ha producido un error en la llamada al servlet CreateOficioServlet');
	            },
	        });
	});
}

/**
 * Funcion que devuelve el panel de peticiones del Oficio
 * 
 * @param windowId
 * @param warrantPkId
 * @param panelId
 * @param gridItemId
 * @returns
 */
function getRequestsPanel(oficioId){

	requestsPanel = {
		xtype: 'tabpanel',
		region: 'center',
		layout: 'fit',
		items: [
				/* Grid de peticiones de Lecrim */
				{
					xtype: 'lec.grid.requests',
					itemId: 'lec.grid.requests',
					title: 'Lecrim',
					store: Ext.create('ofi.store.lecRequests',{
						filters: [{
							property: 'LC002_ID',
							operator: '=',
							value: oficioId,
							dbTable: 'V001_LECRIM_REQUESTS',
							type: 'NUMERIC'
						}]
					})
				}
				/* Se pueden agregar mas grids de peticiones */
			]
	};

	return requestsPanel;
}