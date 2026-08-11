/**
 * Funcion para inicializar las columnas que formaran parte del grid
 */
sgi.getGridColumns = function getColumns(){
	var columnModel =[ 
	                  {
	                	  text: front.multilanguage.sgi.text.grid.column_states[front.language],
	                	  dataIndex: 'STATE_ID',
	                	  sortable: true,
	                	  align: 'center',
	                	  width: '10%',
	                	  //dbTable: 'INCIDENCES',
	                	  filter: {
	                		  type: 'list',
	                		  //Propiedad que usaremos para indicar sobre que tabla aplicar la propiedad del filtrado.
	                		  dbTable: 'INCIDENCES',
	                		  //Con el uso de Spring el valor de los options de los filtros lista debe ser numerico sin comillas.
	                		  options: [ [1,'Editando'], [2,'Abierta'],[3,'Vista por admin'], [4,'Confirmada'] ,[5,'Rechazada'], [6,'Cerrada']]
	                	  },
	                	  renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                	  {
	                		  var status = record.get('STATE_SHOW');
	                		  var statusId = record.get('STATE_ID');
	                		  metadata.tdAttr = 'data-qtip="'+status+'" ';
	                		  metadata.css = 'sgiState_'+statusId;
	                	  }
	                  },
	                  {
	                	  text: "Numero de referencia",
	                	  dataIndex: 'REFERENCE_NUMBER',
	                	  sortable: true,
	                	  align: 'center',
	                	  width: '20%',
	                	  filter: {
	                		  //Propiedad que usaremos para indicar sobre que tabla aplicar la propiedad del filtrado.
	                		  dbTable: 'INCIDENCES',
	                		  type: 'frontFilterString'
//	                		  type: 'string',
//	                		  itemDefaults: {
//	                			  emptyText: ''
//	                		  }
	                	  }
	                  },
	                  {
	                	  text: "Fecha de creaci\u00F3n",
	                	  dataIndex: 'CREATION_DATE',
	                	  xtype: 'datecolumn',
	                	  sortable: true,
	                	  align:'center',
	                	  width: '20%',
	                	  format: 'd/m/Y H:i:s',
	                	  filter: {
	                		  type: 'date',
	                		  dbTable: 'INCIDENCES',
	                		  fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	                	  }
	                  },
	                  {
	                	  text: "Tipo Incidencia",
	                	  dataIndex: 'INC_TYPE_ID',
	                	  sortable: true,
	                	  align: 'center',
	                	  width: '15%',
	                	  filter: {
	                		  type: 'list',
	                		  //Propiedad que usaremos para indicar sobre que tabla aplicar la propiedad del filtrado.
	                		  dbTable: 'INCIDENCES',
	                		  //Con el uso de Spring el valor de los options de los filtros lista debe ser numerico sin comillas.
	                		  options: [ [1,'Incidencia ILC'], [2,'Incidencia CD'], [3,'HARDWARE'] ,[4,'SOFTWARE'], [5,'DARS'], [6, 'Reiteracion ILC'], [7, 'Reiteracion CD'], [8, 'Blackberry'], [9, 'Otras']]
	                	  },
	                	  renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                	  {
	                		  var columnValue = record.get('INC_TYPE_SHOW');
	                		  return columnValue;
	                	  }

	                  },
	                  {
	                	  text: "Creada por usuario:",
	                	  dataIndex: 'CREATION_USER_CODE',
	                	  sortable: true,
	                	  align: 'center',
	                	  width: '20%',
	                	  filter: {
	                		  //type: 'string',
	                		  //Propiedad que usaremos para indicar sobre que tabla aplicar la propiedad del filtrado.
	                		  dbTable: 'INCIDENCES',
	                		  type: 'frontFilterString'
//	                		  itemDefaults: {
//	                			  emptyText: ''
//	                		  }
	                	  }
	                  },
	                  {
	                	  text: "Resumen de la incidencia",
	                	  dataIndex: 'SHORT_DESC',
	                	  sortable: true,
	                	  align: 'center',
	                	  width: '20%',
	                	  filter: {
	                		  //type: 'string',
	                		  //Propiedad que usaremos para indicar sobre que tabla aplicar la propiedad del filtrado.
	                		  dbTable: 'INCIDENCES',
	                		  type: 'frontFilterString'
//	                		  itemDefaults: {
//	                			  emptyText: ''
//	                		  }
	                	  },
	                	  renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                	  {
	                		  metadata.tdAttr = 'data-qtip="'+value+'" ';
	                		  return value;
	                	  }
	                  },
	                  {
	                	  text: "Telefono de contacto",
	                	  dataIndex: 'PHONE_NUMBER',
	                	  sortable: true,
	                	  align: 'center',
	                	  width: '20%',
	                	  filter: {
	                		  //type: 'string',
	                		  //Propiedad que usaremos para indicar sobre que tabla aplicar la propiedad del filtrado.
	                		  dbTable: 'INCIDENCES',
	                		  type: 'frontFilterString'
//	                		  itemDefaults: {
//	                			  emptyText: ''
//	                		  }
	                	  }
	                  }
	                  ];

	return columnModel;
};
