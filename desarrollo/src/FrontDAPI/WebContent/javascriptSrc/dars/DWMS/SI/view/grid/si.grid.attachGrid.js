
/*Definicion del Grid de ficheros adjuntos de los datos de las incidencias*/
Ext.define('front.sgi.attachGrid',{
	extend: 'Ext.grid.Panel',
	alias: 'widget.customGridAttach',
	initComponent: function() {
		var attachGrid = this;
		Ext.apply(attachGrid, {
			itemId: 'sgi.form.inc.grid.data.attachment',
			anchor: '100%, 100%',
			hideHeaders: true,
			store: Ext.create('front.sgi.attachGridStore', {}),
			collapsible: false,
			loadMask: true,
			maxHeight: 250,
			autoScroll : true,
			scroll: 'vertical',
			reserveScrollbar : true,
			buttonAlign : 'center',
			margin: '10px',
			viewConfig: {
				enableTextSelection: true
			},
			columns: [
			          { 
			        	  text: 'Nombre fichero', 
			        	  dataIndex: 'ATTACH_FILE_NAME',
			        	  sortable: true,
			        	  align: 'center',
			        	  flex: 5
			          },
			          { 
			        	  text: 'Tipo fichero', 
			        	  dataIndex: 'ATTACH_EXTENSION',
			        	  sortable: true,
			        	  align: 'center',
			        	  flex: 3,
			        	  renderer: function(value, metadata, record, rowIndex, colIndex, store)
			        	  {	        		 
			        		  //Nos quedamos con el ultimo elemento del array
			        		  var fileName = record.get('ATTACH_FILE_NAME');
			        		  var arrayData = fileName.split('.');
			        		  var extension = arrayData[arrayData.length-1];
			        		  
			        		  metadata.css = 'attach_icon_'+extension;
			        		  metadata.tdAttr = 'data-qtip=" fichero '+extension+'" ';
			        		  //return extension; 
			        	  }
			          },
			          {
			        	  xtype:'actioncolumn',
			        	  flex: 0.5,
			        	  itemId: 'sgi.form.inc.delete.file.button',
			        	  items: [{
			        		  icon: 'images/delete-ico.png',
			        		  tooltip: 'Eliminar',
			        		  handler: function(grid, rowIndex, colIndex) {
			        			  deleteAttachment(grid, rowIndex);
			        		  }
			        	  }]
			          },
			          {
			        	  xtype:'actioncolumn',
			        	  flex: 0.5,
			        	  itemId: 'sgi.form.inc.download.file.button',
			        	  items: [{
			        		  icon: 'images/download-ico.png',
			        		  tooltip: 'Descargar',
			        		  handler: function(grid, rowIndex, colIndex) {
			        			  var record = grid.getStore().getAt(rowIndex);
			        			  downloadAttachment(record.get('ATTACH_PK_ID'));
			        		  }
			        	  }]
			          }
			          ]
			,
			dockedItems: [{
				xtype: 'toolbar',
				dock: 'top',
				items: [
				        Ext.create('Ext.form.Panel', {
				        	itemId: 'sgi.subForm.attach',
				        	items: [				        	        
				        	        /*Incluimos un formulario para simular la subida del fichero.*/ 
				        	        Ext.create('front.fileField', {
				        	        	itemId:'sgi.form.inc.add.file.button',
				        	        	name: 'SGI_ATTACH_FILE',
				        	        	hideMode : 'offsets',
				        	        	buttonOnly: true,
				        	        	buttonText: front.multilanguage.sgi.incidenceForm.fields.updloadAttach_button[front.language],
				        	        	labelWidth: '25%',
				        	        	anchor: '100%',
				        	        	fieldLabel: '<b>'+front.multilanguage.sgi.incidenceForm.fields.updloadAttach_label[front.language]+'</b>',
				        	        	listeners: {
				        	        		change: function(fld, value) {				        	        			                    		 
				        	        			fld.setRawValue(getFileNameValue(value));
				        	        			var dummyform = attachGrid.down('component[itemId/="sgi.subForm.attach"]');
				        	        			var grid = attachGrid;
				        	        			var incForm = dummyform.up('component[itemId="sgi.form.inc"]');

				        	        			/* Comprobamos si la longitud del fichero es valida. */
				        	        			if(IsValidFileSize(fld, front.globalVariables.maxFileSize)){
				        	        				updloadAttachmentToGrid(dummyform, grid);
				        	        			}else{
				        	        				 var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
						        					 var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_maxLength_error[front.language];
						        					 createMsgWindow(title, msgError ,incForm.id, front.windowsType.error);
				        	        			}
				        	        		}
				        	        	}
				        	        })
				        	        ]
				        })
				        ]
			}]
		});
		attachGrid.callParent([arguments]);	
	}
});