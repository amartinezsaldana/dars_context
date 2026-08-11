/**
 * Definicion del grid de peticiones a enviar en el formulario principal de HI1
 */

Ext.define('front.hi1RequestsGrid', {
		extend: 'Ext.grid.Panel',
	    initComponent: function () {
		var me = this;
		/*Solucion para los problemas de visualizacion de los Qtip*/
		if(Ext.isIE9) {    
		     Ext.override(Ext.layout.container.Auto, {
		        measureContentWidth: function() {
		            var width = this.callParent(arguments);
		            return ++width;
		        }
		    });
		}
		Ext.apply(me, {
			plugins: [ Ext.create('Ext.grid.filters.Filters',{
				pluginId: me.id + 'frontPluginHi1GridRequestsId',
				menuFilterText : 'Filtros'})], //plugin para filtrar
		    collapsible: false,
		    loadMask: true,
		    region: 'center',
			/*Utilizamos la propiedad enableTextSelection, para permitir a los
			usuarios seleccionar texto de las filas del grid*/
			viewConfig: {
			    enableTextSelection: true,
			    markDirty: false
			},
			emptyText: 'No hay datos para mostrar',	
			columns: [
				        { 
					    	text: front.multilanguage.hi1ControlModule.hi1Requestsgrid.tipoPeticion[front.language], 
					    	dataIndex: 'HI1_REQUEST_TYPE_NAME', 
					    	flex: 1,
					    	align: 'center',
					    	sortable: true				   
				        },
				        { 
					    	text: front.multilanguage.hi1ControlModule.hi1Requestsgrid.tipoDatoAportado[front.language], 
					    	dataIndex: 'INTERCEPTION_CRITERIA_DESC', 
					    	flex: 1,
					    	align: 'center',
					    	sortable: true				    	
				        },
				        { 
					    	text: front.multilanguage.hi1ControlModule.hi1Requestsgrid.datoAportado[front.language], 
					    	dataIndex: 'INPUT_FIELD_VALUE', 
					    	flex: 1,
					    	align: 'center',
					    	sortable: true
				        },
				        { 
					    	text: front.multilanguage.hi1ControlModule.hi1Requestsgrid.fechaInicio[front.language], 
					    	dataIndex: 'START_DATE',
					    	id: me.id+'_fromDate_column',
					    	flex: 1,
					    	align: 'center',
					    	sortable: true
				        },
				        { 
				        	text: front.multilanguage.hi1ControlModule.hi1Requestsgrid.horaInicio[front.language], 
				        	dataIndex: 'START_HOUR', 
				        	id: me.id+'_fromHour_column',
				        	flex: 1,
				        	align: 'center',
				        	sortable: true
				        },
				        { 
				        	text: front.multilanguage.hi1ControlModule.hi1Requestsgrid.fechaFinal[front.language], 
				        	dataIndex: 'END_DATE',
				        	id: me.id+'_toDate_column',
				        	flex: 1,
				        	align: 'center',
				        	sortable: true
				        },
				        { 
				        	text: front.multilanguage.hi1ControlModule.hi1Requestsgrid.horaFinal[front.language], 
				        	dataIndex: 'END_HOUR', 
				        	id: me.id+'_toHour_column',
				        	flex: 1,
				        	align: 'center',
				        	sortable: true
				        }
			] 
		});
	me.callParent(arguments);
    }
 });

//Ext.define('gridPeque', {
//	extend: 'Ext.data.Model',
//	fields: [
//{name: 'idR', type: 'int'},
//{name: 'cadena', type: 'string'}
//]});

//Ext.define('RowCmp', {
//    extend: 'Ext.grid.Panel',
//    
//    initComponent: function() {    
//        
//    	this.store = Ext.create('hi1Child.store',{
//            filters: [{
//            	property: 'HI1_ROOT_ID',
//            	operator: '=',
//            	//value: '188032',
//            	anyMatch: true,
//            	dbTable: 'HI1_REQUEST_GRID_VIEW',
//            	type: 'NUMERIC'
//             }]
//        });
//    	
//    	this.store.load();
//    		
//        this.columns = [{
//            header: 'idR',
//            dataIndex: 'idR',
//            flex: 1
//        }, {
//            header: 'cadena',
//            dataIndex: 'cadena'
//        }];
//                
//    	this.callParent();   
//    },
//    
//     //this captures all the view events to prevent them from reaching the outer grid view handlers
//    initEvents: function() {
//        this.callParent();
//
//        var f = function(e) {
//                e.stopEvent();
//            },
//            el = this.getView().getEl();
//
//        Ext.Object.each(el.hasListeners, function(key) {
//            el.on(key, f);
//        });
//    }
//});