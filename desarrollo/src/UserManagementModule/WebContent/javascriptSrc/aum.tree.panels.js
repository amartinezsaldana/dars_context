Ext.define('assignedReqsTreePanel', {
	extend: 'Ext.tree.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			id: me.attributes.fpId+'_assignedReqsTreePanel',
			xtype: 'check-tree',
			anchor:'100% 100%',
			items:null,
			rootVisible: false,
			width: 250,
			//definimos el nodo root
			root: {expanded: false, text: "Solicitudes Asignadas", "data": [], Level: aum.globalVariables.levelRoot, nodeId: 0},
			listeners:{
				beforeitemexpand: function(nodo, eOpts){					
					 //cargamos los hijos si no tiene ya
					 if(!nodo.hasChildNodes() && !nodo.isRoot()){
						 //guardamos el icono original
						 var orgIcon = nodo.data.iconCls;
						 //le ponemos icono de carga al nodo
						 nodo.set('iconCls', 'loadingIcon');
						 me.up('panel').up('panel').mask('Cargando datos...');
				    		 Ext.Ajax.request({
				    			 //anadimos selecteduserId = 0 pro defecto pq nunca seleccionaremos un usuario desde aqui
				    			 url: 'LoadAssignedRequests',
				    			 method: 'POST',
				    			 params:{
				    				level:nodo.data.Level,
				    				nodeId:nodo.data.nodeId,
				    				nodeName:nodo.data.text,
				    				selectedUserName: Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data.nodeId,
				    				filterParam: Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel_targetFilterField').getValue()
				    			 },
				    			 success: function(response)
				    			 {
				    				 //anadimos los hijos al nodo root
				    				 var jsobj = JSON.parse(response.responseText);
				    				 nodo.appendChild(jsobj);
				
				    				 //ponemos el icono original del nodo
				    				 nodo.set('iconCls', orgIcon);
				    			 },
				    			 failure: function(result,request)
				    			 {
				    				//ponemos el icono original del nodo
				    				 nodo.set('iconCls', orgIcon);
				    				 				    				 
				    				 var title = 'ERROR';
				    				 var msgError = 'No se ha podido cargar la informaci&oacute;n de las peticiones disponibles';
		 							 var windError = createWinInfo(title, msgError ,  me.attributes.fpId , aum.globalVariables.ERROR);
		 							 windError.show();
		 							 
									 Ext.Ajax.request({
										url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadRequests',
									    method: 'POST'
									 });  
									 return;
				    			 },
				    			 callback: function(){
				    				 me.up('panel').up('panel').unmask();
				    			 }
				    		 });
					 }
				 }
			}
		});
		me.callParent(arguments);
	}
});

Ext.define('assignedReqsWithPermissionsTreePanel', {
	extend: 'Ext.tree.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			id: me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel',
			xtype: 'check-tree',
			anchor:'100% 100%',
			items:null,
			rootVisible: false,
			width: 250,
			//definimos el nodo root
			root: {expanded: false, text: "Solicitudes Asignadas", "data": [], Level: aum.globalVariables.levelRoot, nodeId: 0},
			listeners:{
				beforeitemexpand: function(nodo, eOpts){					
					 //cargamos los hijos si no tiene ya
					 if(!nodo.hasChildNodes() && !nodo.isRoot()){
						 //guardamos el icono original
						 var orgIcon = nodo.data.iconCls;
						 //le ponemos icono de carga al nodo
						 nodo.set('iconCls', 'loadingIcon');
						 me.up('panel').up('panel').mask('Cargando datos...');
				    		 Ext.Ajax.request({
				    			 //anadimos selecteduserId = 0 pro defecto pq nunca seleccionaremos un usuario desde aqui
				    			 url: 'LoadAssignedRequestsWithPermissions',
				    			 method: 'POST',
				    			 params:{
				    				level:nodo.data.Level,
				    				nodeId:nodo.data.nodeId,
				    				nodeName:nodo.data.text,
				    				selectedUserName: Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data.nodeId,
				    				filterParam: Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel_targetFilterField').getValue()
				    			 },
				    			 success: function(response)
				    			 {
				    				 //anadimos los hijos al nodo root
				    				 var jsobj = JSON.parse(response.responseText);
				    				 nodo.appendChild(jsobj);
				
				    				 //ponemos el icono original del nodo
				    				 nodo.set('iconCls', orgIcon);
				    			 },
				    			 failure: function(result,request)
				    			 {
				    				//ponemos el icono original del nodo
				    				 nodo.set('iconCls', orgIcon);
				    				 				    				 
				    				 var title = 'ERROR';
				    				 var msgError = 'No se ha podido cargar la informaci&oacute;n de las peticiones disponibles';
		 							 var windError = createWinInfo(title, msgError ,  me.attributes.fpId , aum.globalVariables.ERROR);
		 							 windError.show();
		 							 
									 Ext.Ajax.request({
										url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadRequests',
									    method: 'POST'
									 });  
									 return;
				    			 },
				    			 callback: function(){
				    				 me.up('panel').up('panel').unmask();
				    			 }
				    		 });
					 }
				 }
			}
		});
		me.callParent(arguments);
	}
});

Ext.define('availablesReqsTreePanel', {
	extend: 'Ext.tree.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			//id: 'usersReqPermissionsCheckedTreeId',
			id: me.attributes.fpId+'_availablesReqsTreePanel',
			xtype: 'check-tree',
			anchor:'100% 100%',
			//autoScroll: true,
			items:null,
			rootVisible: false,
			width: 250,
			//definimos el nodo root
			root: {expanded: false, text: "Solicitudes Disponibles", "data": [], Level: aum.globalVariables.levelRoot, nodeId: 0},
			listeners:{
				beforeitemexpand: function(nodo, eOpts){
					
					 //cargamos los hijos si no tiene ya
					 if(!nodo.hasChildNodes() && !nodo.isRoot()){
						 //guardamos el icono original
						 var orgIcon = nodo.data.iconCls;
						 //le ponemos icono de carga al nodo
						 nodo.set('iconCls', 'loadingIcon');
						 me.up('panel').up('panel').mask('Cargando datos...');
				    		 Ext.Ajax.request({
				    			 url: 'LoadRequests',
				    			 method: 'POST',
				    			 params:{
				    				level:nodo.data.Level,
				    				nodeId:nodo.data.nodeId,
				    				nodeName:nodo.data.text,
				    				selectedUserId: Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data.nodeId,
				    				filterParam: Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel_targetFilterField').getValue()
				    			 },
				    			 success: function(response)
				    			 {
				    				 //anadimos los hijos al nodo root
				    				 var jsobj = JSON.parse(response.responseText);
				    				 nodo.appendChild(jsobj);
				
				    				 //ponemos el icono original del nodo
				    				 nodo.set('iconCls', orgIcon);
				    			 },
				    			 failure: function(result,request)
				    			 {
				    				//ponemos el icono original del nodo
				    				 nodo.set('iconCls', orgIcon);
				    				 				    				 
				    				 var title = 'ERROR';
				    				 var msgError = 'No se ha podido cargar la informaci&oacute;n de las peticiones disponibles';
		 							 var windError = createWinInfo(title, msgError ,  me.attributes.fpId, aum.globalVariables.ERROR);
		 							 windError.show();
		 							 
									 Ext.Ajax.request({
										url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadRequests',
									    method: 'POST'
									 });  
									 return;
				    			 },
				    			 callback: function(){
				    				 me.up('panel').up('panel').unmask();
				    			 }
				    		 });
					 }
				 }
			}		
		});
		me.callParent(arguments);
	}
});

Ext.define('availablesWithPermissionsReqsTreePanel', {
	extend: 'Ext.tree.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			//id: 'usersReqPermissionsCheckedTreeId',
			id: me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel',
			xtype: 'check-tree',
			anchor:'100% 100%',
			//autoScroll: true,
			items:null,
			rootVisible: false,
			width: 250,
			//definimos el nodo root
			root: {expanded: false, text: "Solicitudes Disponibles", "data": [], Level: aum.globalVariables.levelRoot, nodeId: 0},
			listeners:{
				beforeitemexpand: function(nodo, eOpts){
					
					 //cargamos los hijos si no tiene ya
					 if(!nodo.hasChildNodes() && !nodo.isRoot()){
						 //guardamos el icono original
						 var orgIcon = nodo.data.iconCls;
						 //le ponemos icono de carga al nodo
						 nodo.set('iconCls', 'loadingIcon');
						 me.up('panel').up('panel').mask('Cargando datos...');
				    		 Ext.Ajax.request({
				    			 url: 'LoadRequestsWithPermissions',
				    			 method: 'POST',
				    			 params:{
				    				level:nodo.data.Level,
				    				nodeId:nodo.data.nodeId,
				    				nodeName:nodo.data.text,
				    				selectedUserId: Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel').getSelection()[0].data.nodeId,
				    				filterParam: Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel_targetFilterField').getValue()
				    			 },
				    			 success: function(response)
				    			 {
				    				 //anadimos los hijos al nodo root
				    				 var jsobj = JSON.parse(response.responseText);
				    				 nodo.appendChild(jsobj);
				
				    				 //ponemos el icono original del nodo
				    				 nodo.set('iconCls', orgIcon);
				    			 },
				    			 failure: function(result,request)
				    			 {
				    				//ponemos el icono original del nodo
				    				 nodo.set('iconCls', orgIcon);
				    				 				    				 
				    				 var title = 'ERROR';
				    				 var msgError = 'No se ha podido cargar la informaci&oacute;n de las peticiones disponibles';
		 							 var windError = createWinInfo(title, msgError ,  me.attributes.fpId, aum.globalVariables.ERROR);
		 							 windError.show();
		 							 
									 Ext.Ajax.request({
										url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadRequests',
									    method: 'POST'
									 });  
									 return;
				    			 },
				    			 callback: function(){
				    				 me.up('panel').up('panel').unmask();
				    			 }
				    		 });
					 }
				 }
			}			
		});
		me.callParent(arguments);
	}
});

/* TreePanel en el que se mostrara la jerarquia de usuarios */
Ext.define('usersHierarchyTreePanel', {
	extend: 'Ext.tree.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			id: me.attributes.fpId+'_usersHierarchyTreePanel',
			anchor:'100% 100%',
			items:null,
			rootVisible: false,
			width: 400,
			//definimos el nodo root
			root: {expanded: true, text: "Jerarquia de Usuarios", "data": [], Level: aum.globalVariables.levelRoot, nodeId: 0},
			listeners:{
				beforerender: function () {	            
					Ext.getDoc().on('contextmenu', function(ev) {
	                    ev.preventDefault();
					});
				},
				afterrender: function (treeUsers, eOpts){
					me.up('panel').up('panel').mask('Cargando datos...');
					Ext.Ajax.request({
		    			 url: 'LoadUsersHierarchy',
		    			 params:{
		    				level:aum.globalVariables.levelRoot,
		    				nodeId:0
		    			 },
		    			 method: 'POST',
		    			 success: function(response)
		    			 {
		    				 //anadimos los hijos al nodo root
		    				 var jsobj = JSON.parse(response.responseText);
		    				 treeUsers.getRootNode().appendChild(jsobj);
		    			 },
		    			 failure: function(result,request)
		    			 {		    				 
		    				 var title = 'ERROR';
		    				 var msgError = 'No se ha podido cargar la informaci&oacute;n de los usuarios';
		    				 var windError = createWinInfo(title, msgError ,  me.attributes.fpId, aum.globalVariables.ERROR);
		    				 windError.show();
			 				 	
							 Ext.Ajax.request({
								url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadUsersHierarchy',
							    method: 'POST'
							 });  
							 return;
		    			 },
		    			 callback: function(){
		    				 me.up('panel').up('panel').unmask();
		    			 }
		    		 });
				},
				beforeitemexpand: function(nodo, eOpts){
					 //cargamos los hijos si no tiene ya
					 if(!nodo.hasChildNodes()){
						 //guardamos el icono original
						 var orgIcon = nodo.data.iconCls;
						 //le ponemos icono de carga al nodo
						 nodo.set('iconCls', 'loadingIcon');
						 me.up('panel').up('panel').mask('Cargando datos...');
			    		 Ext.Ajax.request({
			    			 url: 'LoadUsersHierarchy',
			    			 params:{
			    				level:nodo.data.Level,
			    				nodeId:nodo.data.nodeId,
			    				nodeName:nodo.data.text,
			    				filterParam: Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel_targetFilterField').getValue()
			    			 },
			    			 method: 'POST',
			    			 success: function(response)
			    			 {
			    				 //anadimos los hijos al nodo root
			    				 var jsobj = JSON.parse(response.responseText);
			    				 nodo.appendChild(jsobj);
			
			    				 //ponemos el icono original del nodo
			    				 nodo.set('iconCls', orgIcon);
			    			 },
			    			 failure: function(result,request)
			    			 {
			    				//ponemos el icono original del nodo
			    				 nodo.set('iconCls', orgIcon);
			    				  				
			    				 var title = 'ERROR';
			    				 var msgError = 'No se ha podido cargar la informaci&oacute;n de los usuarios';
			    				 var windError = createWinInfo(title, msgError ,  me.attributes.fpId, aum.globalVariables.ERROR);
			    				 windError.show();
				 				 	
								 Ext.Ajax.request({
									url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadUsersHierarchy',
								    method: 'POST'
								 });  
								 return;
			    			 },
			    			 callback: function(){
			    				 me.up('panel').up('panel').unmask();
			    			 }
			    		 });
					 }
				 },
				beforeitemclick: function (panel, record, item, index, e, eOpts){
					//Boton izquierdo o boton central
					if(e.button == 0 || e.button == 1){
						 //Cargamos el arbol de peticiones solo al hacer click sobre un usuario
						 if (record.data.Level == aum.globalVariables.levelUser){
							 loadAvailablesRequestsTree(Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel').getRootNode(), record.data.nodeId, me.attributes.fpId, Ext.getCmp(me.up('panel').attributes.fpId+'_availablesReqsTreePanel_targetFilterField').getValue(), 'LoadRequests');
							 loadAvailablesRequestsTree(Ext.getCmp(me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel').getRootNode(), record.data.nodeId, me.attributes.fpId, Ext.getCmp(me.up('panel').attributes.fpId+'_availablesReqsTreePanel_targetFilterField').getValue(), 'LoadRequestsWithPermissions');
							 loadAssignedRequestsTree(Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel').getRootNode(), record.data.nodeId, me.attributes.fpId, Ext.getCmp(me.up('panel').attributes.fpId+'_assignedReqsTreePanel_targetFilterField').getValue(), 'LoadAssignedRequests');
							 loadAssignedRequestsWithPermissionsTree(Ext.getCmp(me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel').getRootNode(), record.data.nodeId, me.attributes.fpId, Ext.getCmp(me.up('panel').attributes.fpId+'_assignedReqsTreePanel_targetFilterField').getValue(), 'LoadAssignedRequestsWithPermissions');
						 }
						 else{
							 //Borramos los arboles de peticiones
							 Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel').getRootNode().removeAll();
							 Ext.getCmp(me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel').getRootNode().removeAll();
							 Ext.getCmp(me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel').getRootNode().removeAll();
							 Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel').getRootNode().removeAll();
						 }
					}
				 },
				 itemcontextmenu: function(tree, record, item, index, e, eOpts ) {
					//Solo podemos editar el grupo de los usuarios, no de los grupos
					if (aum.globalVariables.levelUser == record.data.Level && ad.actionVariables.AdminUserCambiarPwd){
				          var menu_grid = new Ext.menu.Menu({ 
				        	items: [
				                { 
				                	text: 'Cambiar contrase&ntilde;a', 
				                	handler: function() {
				                		Ext.create('Ext.window.Window', {
				                			id: me.id + '_changePwdWin',
				                		    title: 'Cambiar contrase&ntilde;a',
				                		    width: '30%',
				                		    layout: 'fit',
				                		    resizable:false,
				                	        modal:true,
						         		    draggable:false,
				                	        autoScroll: true,
				                	        maximizable:false,
				                		    items: [  // Let's put an empty grid in just to illustrate fit layout
				                		    	Ext.create('Ext.form.Panel', {
				                		    	    bodyPadding: '10%',
				                		    	    // Fields will be arranged vertically, stretched to full width
				                		    	    defaults: {
				                			    	    width: '100%',
				                			    	    labelAlign: 'top'
				                		    	    },
				                		    	    autoScroll: true,
				                		    	    items: [            			                							
				                		    	            {
				                								xtype:'textfield',
				                								id: me.id+'_new_password',
				                		    	            	name: 'NEW_PASSWORD',
				                		    	            	labelSeparator: "",
				                		        	        	inputType: 'password',
				                		        	        	vtype: 'password2',
				                		        	        	passTextField: me.id + 'text_pass_id',
				                		    	            	fieldLabel: '<b>Nueva Contrase&ntilde;a</b>',
				                		    	            	allowBlank: false,
				                		    	            	listeners: {
				                		    	            		change: function() {
				                		    	            			Ext.getCmp(me.id + '_confirm_password').validate();

				                		    	            			var confPass = Ext.getCmp(me.id + '_confirm_password');
				                		    	    		    		
				                		    	            			if (this.getValue()!='' && confPass.getValue()!='' && this.isValid() && confPass.isValid()){
				                		    	    	    				Ext.getCmp(me.id+ "_save_button").setDisabled(false);
				                		    	    	    			}else{
				                		    	    	    				Ext.getCmp(me.id+ "_save_button").setDisabled(true);
				                		    	    	    			}
				                		    	            		}
				                		    	            	}
				                		    	            },
				                		    	            {
				                								xtype:'textfield',
				                								id: me.id+'_confirm_password',
				                		    	            	name: 'CONFIRM_PASSWORD',
				                		    	            	labelSeparator: "",
				                		        	        	inputType: 'password',
				                		        	        	vtype: 'password',
				                		        	        	initialPassField: me.id+'_new_password',
				                		        	        	passTextField: me.id + 'text_pass_id',
				                		    	            	fieldLabel: '<b>Confirmar Contrase&ntilde;a</b>',
				                		    	            	allowBlank: false,
				                		    	            	listeners: {
					                		    	            	change: function() {
					                	    	            			var newPass = Ext.getCmp(me.id+ '_new_password');
					                	    	        	        	if (this.isValid() && newPass.getValue()!='' && newPass.isValid()){
					                	    	        	        		Ext.getCmp(me.id+ "_save_button").setDisabled(false);
					                	    	        	            }else{
					                	    	        	        		Ext.getCmp(me.id+ "_save_button").setDisabled(true);
					                	    	        	            }
					                	    	            		}
				                		    	            	}
				                		    	            },
				                		    	            //Campo de texto para mostrar mensaje de error
				                		    	            Ext.create('Ext.panel.Panel',{
				                			 			    	   anchor:'100%',
				                						    	   width: '100%',
				                						    	   padding: '2%',
				                						    	   layout: {
				                				    	        		  align: 'left',
				                				    	        		  pack: 'center',
				                				    	        		  type: 'vbox'
				                				    	        	  },
				                						    	   items:[
				                						    	   {	
				                						    		   width: '95%',
				                						    		   id: me.id+'text_pass_id',
				                						    		   xtype: 'label',
				                						    		   hidden: true,
				                						    		   text: 'Contrase�a incorrecta',
				                						    		   cls: 'dp-text-label-msg-window'
				                						    	   }
				                						    	   ]
				                						       })
				                		    	    ],
				                		    	    buttons: [
				                		    	              {
				                				    	        text: 'Guardar',
				                				    	        id: me.id+'_save_button',
				                				    	        disabled: true,
				                				    	        handler: function() {
				                				    	           //Accion de cambiar contrase�a			    	   
				                				    	        	var newPass = Ext.getCmp(me.id + '_new_password').getValue();
				                				    	        	var confPass = Ext.getCmp(me.id + '_confirm_password').getValue();
				                				    	        	if (newPass == confPass && newPass!='' && confPass!=''){
				                				    	        		
				                				    	        		/*Mostramos una ventana de aviso para que el usuario confirme si desea borrar la peticion*/
				                										Ext.Msg.show({
				                											title:'Confirmaci&oacute;n',
				                											message: '&iquest; Est&aacute; seguro que desea cambiar la contrase&ntilde;a ?',
				                											buttons: Ext.Msg.YESNO,
				                											icon: Ext.Msg.WARNING,
				                											closable: false,
				                											closeAction: 'destroy',
				                											draggable: false,
				                											constrain: true,
				                											renderTo: 'inicio',
				                											fn: function(button) {
				                												if (button === 'yes') {            			        	
				                													changePwd(record.data.text, newPass, me.attributes.fpId, me.id + '_changePwdWin');	                												
				                												} 
				                											}
				                										});
				                				    	        	} else {
				                				    	        		Ext.getCmp(me.id + 'text_pass_id').setHidden(false);
				                				    	        	}
				                				    	        }
				                		    	              }
				                		    	        ]
				                		    	})
				                		    ]
				                		}).show();
				                	}
				                }
				            ]
				          });
				          var position = e.getXY();
				          //e.stopEvent();
				          menu_grid.showAt(position);
					}
			       }
			 },
			 dockedItems: [{
				xtype: 'toolbar',
				dock: 'bottom',
				items: [
					{
						xtype:'textfield',
						id: me.attributes.fpId+'_usersHierarchyTreePanel_targetFilterField',
						triggerClass:'find',
						//width:120,
						emptyText:'Filtro...',
						//labelWidth: '30%',
						enableKeyEvents: true,
						listeners:{
							keydown: function(field,e){
								if(e.keyCode === Ext.EventObject.ENTER){
									//Borramos los arboles de peticiones
									 Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel').getRootNode().removeAll();
									 Ext.getCmp(me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel').getRootNode().removeAll();
									 Ext.getCmp(me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel').getRootNode().removeAll();
									 Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel').getRootNode().removeAll();
									loadTreeRequest(me,'LoadUsersHierarchy', 0, field ,me.attributes.fpId);
								}
							}
						}
				},
				{
						xtype: 'button',
						iconCls:'findIcon',
						id:me.attributes.fpId+'_usersHierarchyTreePanel_findFilterTarget',
						tooltip:'Filtrar',
						listeners :{
							click: function()
							{								
								//Borramos los arboles de peticiones
								 Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel').getRootNode().removeAll();
								 Ext.getCmp(me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel').getRootNode().removeAll();
								 Ext.getCmp(me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel').getRootNode().removeAll();
								 Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel').getRootNode().removeAll();
								var field = Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel_targetFilterField');
								loadTreeRequest(me,'LoadUsersHierarchy', 0, field ,me.attributes.fpId);
							}
						}
				},
				{
					xtype: 'button',
					iconCls:'refreshIcon',
		           id:me.attributes.fpId+'_usersHierarchyTreePanel_Refresh',
		           tooltip: 'Actualizar',
		           handler: function () {
		        	 //Borramos los arboles de peticiones
						 Ext.getCmp(me.attributes.fpId+'_availablesReqsTreePanel').getRootNode().removeAll();
						 Ext.getCmp(me.attributes.fpId+'_availablesWithPermissionsReqsTreePanel').getRootNode().removeAll();
						 Ext.getCmp(me.attributes.fpId+'_assignedReqsWithPermissionsTreePanel').getRootNode().removeAll();
						 Ext.getCmp(me.attributes.fpId+'_assignedReqsTreePanel').getRootNode().removeAll();
		        	   var field = Ext.getCmp(me.attributes.fpId+'_usersHierarchyTreePanel_targetFilterField');
						loadTreeRequest(me,'LoadUsersHierarchy', 0, field ,me.attributes.fpId);
		           }
		       }
				]}
			]
		});
		me.callParent(arguments);
	}
});

function changePwd(userName, newPass, fpId, winId){
	
	Ext.Ajax.request({
		url: 'ChangePassword',
		method: 'POST',
		params:{
			userName: userName,
			newPass: newPass
		},
		success: function(response, result){
			var jsobj = JSON.parse(response.responseText);
			if (jsobj.success){
				/*Auditamos las acciones de los permisos*/
//				Ext.Ajax.request({
//					 url : '/DpControlModule/GetServerTime',
//					 method: 'POST',
//					 success: function (result,request){
//						 var json = doJSON(result.responseText);
//						 if (json.success){
//							/*Como los permisos se dan de forma transparente al usuario, solo tendremos en primer momento las acciones dar permisos 
//							 * para peticion CD y eliminar permisos de peticion CD*/
							 front.AuditUserManagement(48, aum.globalVariables.codUser, userName, "Cambio password", aum.globalVariables.codGrupo);							
//						 }
//					 }
//				});
				//Cerramos la ventana
				Ext.getCmp(winId).close();
				//Mostramos mensaje de info
				var title = 'INFO';
				var msg = 'Se ha cambiado la contrase&ntilde;a correctamente. ';
				var winInfo = createWinInfo(title, msg, fpId, 'info');
				winInfo.show();
				
			} else {

				//Mostramos mensaje de info
				var title = 'ERROR';
				var msg = 'Ha habido un error al cambiar la contrase&ntilde;a. ';
				var winError = createWinInfo(title, msg, fpId, 'error');
				winError.show();
			}
		},
		failure: function(response, result){
			var title = 'ERROR';
			var msg = 'Ha habido un error al cambiar la contrase&ntilde;a. ';
			var winError = createWinInfo(title, msg, fpId, 'error');
			winError.show();
		}
	});
}


/*****VALIDADOR DE CONTRASE�AS*****/
Ext.apply(Ext.form.field.VTypes, {
	password : function(val, field) {
		 if (field.initialPassField) {
		        var pwd = Ext.getCmp(field.initialPassField);
		        if (val == pwd.getValue()) {
		        	return true;
		        } else {
		        	Ext.getCmp(field.passTextField).setHidden(false);
			    	Ext.getCmp(field.passTextField).setText('El &uacute;ltimo campo debe ser el mismo que el anterior ', false);
					return false;
		        }
		    }
	    return true;
	},
	//Validado de contrase�a de caracteres, digitos, minusculas y mayusculas
	password2: function (val, field) {
		var cont = 0;	
		if (val.length != 0){
		    if (val.search(/[A-Z]/) > -1) {
		    	cont++;
		    }
		    if (val.search(/[a-z]/) > -1) {
		    	cont++;
		    }
		    if (val.search(/[0-9]/) > -1) {
		    	cont++;
		    }
		    if (val.search(/[!@#\$%\^&\*\.\,-]/) > -1) {
		    	cont++;
		    }
		  	//Caracteres no permitidos en las contrase�as
		    //if (val.includes("/") || val.includes("\\")){
		    if (val.indexOf("/") >=0 || val.indexOf("\\") >=0){
		    	cont = 0;
		    }
		    if (cont < 3) {
		    	if (val.length < 6){
					Ext.getCmp(field.passTextField).setHidden(false);
					Ext.getCmp(field.passTextField).setText('La contrase&ntilde;a debe tener una longitud m&iacute;nima de 6 car&aacute;cteres y adem&aacute;s, debe cumplir al menos 3 de las siguientes condiciones: <br> 1. Contener una min&uacute;scula. <br> 2. Contener una may&uacute;scula. <br> 3. Contener un car&aacute;cter especial. <br> 4. Contener un d&iacute;gito', false);
					return false;
		    	} else {
		    		Ext.getCmp(field.passTextField).setHidden(false);
					Ext.getCmp(field.passTextField).setText('La contrase&ntilde;a debe tener una longitud m&iacute;nima de 6 car&aacute;cteres y adem&aacute;s, debe cumplir al menos 3 de las siguientes condiciones: <br> 1. Contener una min&uacute;scula. <br> 2. Contener una may&uacute;scula. <br> 3. Contener un car&aacute;cter especial. <br> 4. Contener un d&iacute;gito', false);
					return false;
		    	}		    	
			} else {
				if (val.length < 6){
					Ext.getCmp(field.passTextField).setHidden(false);
					Ext.getCmp(field.passTextField).setText('La contrase&ntilde;a debe tener una longitud m&iacute;nima de 6 car&aacute;cteres y adem&aacute;s, debe cumplir al menos 3 de las siguientes condiciones: <br> 1. Contener una min&uacute;scula. <br> 2. Contener una may&uacute;scula. <br> 3. Contener un car&aacute;cter especial. <br> 4. Contener un d&iacute;gito', false);
					return false;
		    	} else {
		    		Ext.getCmp(field.passTextField).setHidden(true);
					return true;
		    	}
				
			}
		    
		} 	 
	},
	password2Text: 'La contrase&ntilde;a debe contener al menos 3 de las siguientes condiciones.',
	//passwordText: 'La contrase&ntilde;a debe ser igual que en el campo anterior. '
	//1. Una min�scula. 2. Una mayuscula. 3. Un car�cter especial. 4.Un d�gito	
	
});