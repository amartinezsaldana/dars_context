Ext.define('assignedReqsPanel', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			//TreePanel
			items:[
				Ext.create('assignedReqsTreePanel', {
					attributes:{
						fpId: me.attributes.fpId
					}
				})
			]
		});
		me.callParent(arguments);
	}
});

Ext.define('assignedReqsWithPermissionsPanel', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			//TreePanel
			items:[
				Ext.create('assignedReqsWithPermissionsTreePanel', {
					attributes:{
						fpId: me.attributes.fpId
					}
				})
			]
		});
		me.callParent(arguments);
	}
});

Ext.define('aumPanelAssigned', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			//usersHierarchyPanel+requestsPanel
			layout: 'border',
			items:[
				Ext.create('assignedReqsTreePanel', {
					region:'north', 
					title: 'Permisos del usuario seleccionado',
					layout:'fit',
					autoScroll: true,
					border:false,
					collapsible:false,
					height: '70%',
					attributes:{
						fpId: me.attributes.fpId
					}
				}),
				Ext.create('assignedReqsWithPermissionsPanel', {
					region:'south',
					layout:'fit',
					autoScroll: true,
					title: 'Permisos especiales del usuario seleccionado',
					border:false,
					collapsible:false,
					height: '30%',
					attributes:{
						fpId: me.attributes.fpId
					}
				})
		    ],
			dockedItems: [{
				xtype: 'toolbar',
				dock: 'bottom',
				items:[
				       { 
				    	   xtype: 'button', 
				    	   text: 'Eliminar',
				    	   id: me.attributes.fpId+'_removePermissionButton',
				    	   //disabled: true,
				    	//handler: onCheckedNodesClick
				    	   hidden: !ad.actionVariables.AdminUserEliminarPermisos,
				    	   handler: function(){
				    		   var t = Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel');
				    		   var selectedRequest = t.getView().getChecked();
				    		   t = Ext.getCmp(me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel');
				    		   var selectedRequestsWithPerm = t.getView().getChecked();
				    		   //var records = selectedRequest.concat(selectedRequestsWithPerm);
				    		   //console.log(records.length());
				    		   if(selectedRequest.length > 0 || selectedRequestsWithPerm.length > 0){
				    			   deleteRequestsPermissions(selectedRequest, selectedRequestsWithPerm, Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data.nodeId, me.attributes.fpId);
				    		   }else{
				    			   var title = 'WARNING';
				    			   var msgWarning = 'Es necesario seleccionar al menos una peticion para eliminar.';
				    			   var windWarning = createWinInfo(title, msgWarning ,  me.attributes.fpId, aum.globalVariables.WARNING);
				    			   windWarning.show();
				    		   }
				    	   }
				       },
				       {
							xtype:'textfield',
							id:me.attributes.fpId+'_assignedReqsTreePanel_targetFilterField',
							triggerClass:'find',
							//width:120,
							emptyText:'Filtro...',
							//labelWidth: '30%',
							enableKeyEvents: true,
							listeners:{
								keydown: function(field,e){
									if(e.keyCode === Ext.EventObject.ENTER){
										if (typeof(Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0]) != 'undefined'){
											var selectedNode = Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data;
											var selectedUserId = 0;
											if (selectedNode.Level == aum.globalVariables.levelUser){
												selectedUserName = selectedNode.nodeId;
												loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel') ,'LoadAssignedRequests', selectedUserName, field ,me.attributes.fpId);
												loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel') ,'LoadAssignedRequestsWithPermissions', selectedUserName, field ,me.attributes.fpId);
											}
											else{
												var title = 'INFO';
							    				var msgInfo = 'Debe seleccionar un usuario para obtener la informaci&oacute;n de las peticiones asignadas';
					 							var windInfo = createWinInfo(title, msgInfo ,  me.attributes.fpId, aum.globalVariables.INFO);
					 							windInfo.show();
											}
										}
									}
								}
							}
					},
					{
							xtype: 'button',
							iconCls:'findIcon',
							id:me.attributes.fpId+'_assignedReqsTreePanel_findFilterTarget',
							tooltip:'Filtrar',
							listeners :{
								click: function()
								{
									if (typeof(Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0]) != 'undefined'){
										var selectedNode = Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data;
										var selectedUserId = 0;
										if (selectedNode.Level == aum.globalVariables.levelUser){
											selectedUserName = selectedNode.nodeId;
											var field = Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel_targetFilterField');
											loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel') ,'LoadAssignedRequests', selectedUserName, field ,me.attributes.fpId);
											loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel') ,'LoadAssignedRequestsWithPermissions', selectedUserName, field ,me.attributes.fpId);
										}
										else{
											var title = 'INFO';
						    				var msgInfo = 'Debe seleccionar un usuario para obtener la informaci&oacute;n de las peticiones asignadas';
				 							var windInfo = createWinInfo(title, msgInfo ,  me.attributes.fpId, aum.globalVariables.INFO);
				 							windInfo.show();
										}
									}
									//Ext.getCmp('menu').actualizarArbol();
								}
							}
					},
					{
						xtype: 'button',
						iconCls:'refreshIcon',
			           id:me.attributes.fpId+'_assignedReqsTreePanel_Refresh',
			           tooltip: 'Actualizar',
			           handler: function () {
			        	   if (typeof(Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0]) != 'undefined'){
			        		   var selectedNode = Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data;
								var selectedUserId = 0;
								if (selectedNode.Level == aum.globalVariables.levelUser){
									selectedUserName = selectedNode.nodeId;
									var field = Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel_targetFilterField');
									loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel') ,'LoadAssignedRequests', selectedUserName, field ,me.attributes.fpId);
									loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel') ,'LoadAssignedRequestsWithPermissions', selectedUserName, field ,me.attributes.fpId);
								}
								else{
									var title = 'INFO';
				    				var msgInfo = 'Debe seleccionar un usuario para obtener la informaci&oacute;n de las peticiones asignadas';
		 							var windInfo = createWinInfo(title, msgInfo ,  me.attributes.fpId, aum.globalVariables.INFO);
		 							windInfo.show();
								}
			        	   }
			           }
			       }
			       ]
  			}]
		});
		me.callParent(arguments);
	}
});

Ext.define('availablesReqsPanel', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			//TreePanel
			items:[
				Ext.create('availablesReqsTreePanel', {
					attributes:{
						fpId: me.attributes.fpId
					}
				})
			]
		});
		me.callParent(arguments);
	}
});

Ext.define('availablesWithPermissionsReqsPanel', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			//TreePanel
			items:[
				Ext.create('availablesWithPermissionsReqsTreePanel', {
					attributes:{
						fpId: me.attributes.fpId
					}
				})
			]
		});
		me.callParent(arguments);
	}
});

Ext.define('aumPanelAvailables', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			//usersHierarchyPanel+requestsPanel
			layout: 'border',
			items:[
				Ext.create('availablesReqsPanel', {
					region:'north', 
					title: 'Peticiones del usuario conectado',
					layout:'fit',
					autoScroll: true,
					border:false,
					collapsible:false,
					height: '70%',
					attributes:{
						fpId: me.attributes.fpId
					}
				}),
				Ext.create('availablesWithPermissionsReqsPanel', {
					region:'south',
					layout:'fit',
					autoScroll: true,
					title: 'Peticiones especiales del usuario conectado',
					border:false,
					collapsible:false,
					height: '30%',
					attributes:{
						fpId: me.attributes.fpId
					}
				})
		    ],
			dockedItems: [{
				xtype: 'toolbar',
				dock: 'bottom',
				items:[
			         { 
			        	 xtype: 'button',
			        	 id: me.attributes.fpId+'_addPermissionButton',
			        	 text: 'A&ntilde;adir',
			        	 hidden: !ad.actionVariables.AdminUserAnadirPermisos,
		        		 handler: function(){
		        			 if (typeof(Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0]) != 'undefined'){
		        				 var selectedNode = Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data;		        				 
		        				 if (selectedNode.Level == aum.globalVariables.levelUser){	
		        					 var t = Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel');
		        					 var selectedRequest = t.getView().getChecked();
		        					 t = Ext.getCmp(me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel');
						    		 var selectedRequestsWithPerm = t.getView().getChecked();
						    		 //var records = selectedRequest.concat(selectedRequestsWithPerm);
		        					 if(selectedRequest.length > 0 || selectedRequestsWithPerm.length > 0){
		        						 addRequestsPermissions(selectedRequest, selectedRequestsWithPerm, Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data.nodeId, me.attributes.fpId);
		        					 }else{
		        						 var title = 'WARNING';
		        						 var msgWarning = 'Es necesario seleccionar al menos una peticion para asignar permisos.';
		        						 var windWarning = createWinInfo(title, msgWarning ,  me.attributes.fpId, aum.globalVariables.WARNING);
		        						 windWarning.show();
		        					 }
		        				 }else{
		        					 var title = 'INFO';
		        					 var msgInfo = 'Debe seleccionar un usuario para poder asignarle permisos de las peticiones asignadas';
		        					 var windInfo = createWinInfo(title, msgInfo ,  me.attributes.fpId, aum.globalVariables.INFO);
		        					 windInfo.show();
		        				 }
		        			 }
				    	   }
			         },
			         {
							xtype:'textfield',
							id:me.attributes.fpId+'_availablesReqsTreePanel_targetFilterField',
							triggerClass:'find',
							//width:120,
							emptyText:'Filtro...',
							//labelWidth: '30%',
							enableKeyEvents: true,
							listeners:{
								keydown: function(field,e){
									if(e.keyCode === Ext.EventObject.ENTER){
										if (typeof(Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0]) != 'undefined'){
											var selectedNode = Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data;
											var selectedUserId = 0;
											if (selectedNode.Level == aum.globalVariables.levelUser){
												selectedUserName = selectedNode.nodeId;
												loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel'), 'LoadRequests', selectedUserName, field ,me.attributes.fpId);
												loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel'), 'LoadRequestsWithPermissions', selectedUserName, field ,me.attributes.fpId);
											}
										}
									}
								}
							}
					},
					{
							xtype: 'button',
							iconCls:'findIcon',
							id:me.attributes.fpId+'_availablesReqsTreePanel_findFilterTarget',
							tooltip:'Filtrar',
							listeners :{
								click: function()
								{
									if (typeof(Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0]) != 'undefined'){
										var selectedNode = Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data;
										var selectedUserId = 0;
										if (selectedNode.Level == aum.globalVariables.levelUser){
											selectedUserName = selectedNode.nodeId;
											var field = Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel_targetFilterField');
											loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel'), 'LoadRequests', selectedUserName, field ,me.attributes.fpId);
											loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel'), 'LoadRequestsWithPermissions', selectedUserName, field ,me.attributes.fpId);
										}
									}
								}
							}
					},
					{
						xtype: 'button',
						iconCls:'refreshIcon',
			           id:me.attributes.fpId+'_availablesReqsTreePanel_Refresh',
			           tooltip: 'Actualizar',
			           handler: function () {
			        	   if (typeof(Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0]) != 'undefined'){
			        		   var selectedNode = Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data;
								var selectedUserId = 0;
								if (selectedNode.Level == aum.globalVariables.levelUser){
									selectedUserName = selectedNode.nodeId;
									var field = Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel_targetFilterField');
									loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel'), 'LoadRequests', selectedUserName, field ,me.attributes.fpId);
									loadTreeRequest(Ext.getCmp(me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel'), 'LoadRequestsWithPermissions', selectedUserName, field ,me.attributes.fpId);
								}
			        	   }
			           }
			       }
		        ]
			}]
		});
		me.callParent(arguments);
	}
});

/* panel que contendra el arbol y el componente para administrar los permisos sobre las solicitudes */
Ext.define('usersHierarchyPanel', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			items:[
			    //TreePanel
				Ext.create('usersHierarchyTreePanel', {
					attributes:{
						fpId: me.attributes.fpId
					}
				})
			],
			listeners: {
				beforerender: function () {	            
	                 Ext.getBody().on("contextmenu", Ext.emptyFn,
	                    null, {preventDefault: true});
				}
			}
		});
		me.callParent(arguments);
	}
});

Ext.define('aumMainPanel', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			//usersHierarchyPanel+requestsPanel
			layout: 'border',
			items:[
				Ext.create('usersHierarchyPanel', {
					region:'west',
					layout:'fit',
					autoScroll: false,
					title: 'Jerarquia de usuario conectado',
					border:true,
					collapsible:false,
					width: '30%',
					attributes:{
						fpId: me.id
					}
				}),
				Ext.create('aumPanelAvailables', {
					region:'center', 
					//title: 'Solicitudes Disponibles',
					layout:'fit',
					autoScroll: false,
					border:true,
					collapsible:false,
					width: '35%',
					attributes:{
						fpId: me.id
					}
				}),
			    Ext.create('aumPanelAssigned', {		    	   
		    	   region:'east', 
		    	   //title: 'Solicitudes Asignadas',
		    	   layout:'fit',
		    	   autoScroll: false,
		    	   border:true,
		    	   collapsible:false,
		    	   width: '35%',
		    	   attributes:{
		    		   fpId: me.id
		    	   }
		       })
		    ],
			listeners: {
				beforerender: function () {	            
					Ext.getDoc().on('contextmenu', function(ev) {
	                    ev.preventDefault();
					});
				}
			}
		});
		me.callParent(arguments);
	}
});


function getMainPanelId(){
	return 'aumMainPanelId';
}

function getMainPanel(){
	aumMainPanel = Ext.create('aumMainPanel', {
		/* Se aNade Ext.id() para que el main form panel siempre tenga un id dinamico.
		 * Esta funcion nos devolvera una secuencia de numeros que siempre será distinta en cada ejecucion.
		 * Esto nos resolvera el ticket 0002194*/
		id: Ext.id()+'_'+getMainPanelId(),
		attributes:{
			fpId: id
		}
	});
	return aumMainPanel;
}
