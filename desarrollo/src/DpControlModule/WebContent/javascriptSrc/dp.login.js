Ext.ns('dp');

//var dpLoadUserInfo = function(user, rol, codGrupo){
var dpLoadUserInfo = function(user, rol, codGrupo, hNodeId, hNodeCode){
	Ext.getCmp('labelUserActual').setText(user);
	Ext.getCmp('labelUserRolActual').setText(rol);
	dp.globalVariables.codGrupo = codGrupo;

	dp.globalVariables.adHierarchyNodeId= hNodeId; /*Id del grupo del usuario de la tabla AD_HIERARCHY_NODE, estos grupos son todos los grupos y nodos del directorio activo.*/ 
	dp.globalVariables.adHierarchyNodeCode= hNodeCode; /*Cadena del grupo del usuario. OU=....*/
	
	//console.log("codigo de nodo en dplogin: "+dp.globalVariables.adHierarchyNodeCode);
	//console.log("id nodo del AD en dplogin: "+dp.globalVariables.adHierarchyNodeId);
};

var dpClearUserInfo = function(){
	dpLoadUserInfo('','');
};

Ext.define('dp.loginWinForm', {
	extend:'Ext.window.Window',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			id: 'winLogin',
			closeAction:'destroy',
			layout: 'fit',
			region: 'center',
			modal:true,
			border: false,
			closable:false,
			bodyBorder: false,
			resizable: false,
			draggable: false,
			title: 'Login',
			items: [
			        Ext.create('Ext.form.Panel',{	
			        	id: 'dpLoginForm',
			        	atributtes:{
			        		doingLog:false
			        	},
			        	xtype: 'form-login',
			        	anchor: '100%',
			        	labelWidth: 120,
			        	frame:false,
			        	width: 320,
			        	bodyPadding: 10,

			        	defaultType: 'textfield',
			        	
			        	url:'DpLogin',

			        	items: [{
			        		allowBlank: false,
			        		fieldLabel: 'Usuario',
			        		name: 'user',
			        		/*emptyText: 'Usuario'*/
			        		minLength: 1,
			        		listeners: {
			        			specialkey: function (field, e) {
			        	            if (field.getValue() != 'null') {
			        	                if (e.getKey() === e.ENTER) {
			        	                	field.up('form').fnFormLogin();
			        	                }
			        	            }
			        	        }
				        	} 
			        	}, {
			        		allowBlank: false,
			        		fieldLabel: 'Contrase&ntilde;a',
			        		name: 'pass',
			        		/*emptyText: 'Contrase&ntilde;a',*/
			        		inputType: 'password',
			        		minLength: 1,
		        			listeners: {
		        				specialkey: function (field, e) {
		        					if (field.getValue() != 'null') {
		        						if (e.getKey() === e.ENTER) {
		        							field.up('form').fnFormLogin();
		        						}
		        					}
		        				}
		        			} 
			        			
			        	}],
			        	fnFormLogin: function(){
			        		if(!this.atributtes.doingLog){
			        			formLogin = Ext.getCmp('dpLoginForm');
			        			if(formLogin.form.isValid()) {
			        				
			        				this.atributtes.doingLog=true;
			        				formLogin.up('window').mask('Verificando...');
			        				formLogin.form.submit({
			        					failure: function(sender,action){ 
			        						dpToastMsg(action.result.resMsg);
			        						formLogin.atributtes.doingLog=false;
			        						formLogin.up('window').unmask();
			        					},
			        					success: function(sender,action)
			        					{
			        						dpLoadUserInfo(action.result.resMsg.user_nombre,action.result.resMsg.rol_nombre, jsoSession.resMsg.userCodGupo
			        						,action.result.resMsg.user_node_id, action.result.resMsg.user_node_str);

			        						/*Realizamos la carga inicial de los elementos*/
			        						dpInitialElementsLoad();
			        						formLogin.up('window').unmask();
			        						me.destroy();
			        						formLogin.atributtes.doingLog=false;

			        					}
			        				});
			        			}
			        		}
			        	},
			        	buttons: [
		        	          { 
		        	        	  text:'Login',
		        	        	  handler: function(){
		        	        		  this.up('form').fnFormLogin();
		        	        	  }
		        	          }
			        	]
			        	
			        })
			        ],
			        listeners:{
			        	show: function(formWin,eOpts){
			        		formWin.down('field').focus(false, 200);
			        	}
			        }
		});

		me.callParent(arguments);
	}
});

/*Definición de la ventana de aviso de expiración de password para ADMIN*/
Ext.define('pass.expiration.windowadmin',{
	extend:'Ext.window.Window',
	initComponent: function () {
		var expWind = this;
		Ext.apply(expWind, {
		    title: 'Aviso de cambio de contrase&ntilde;a',
		    width: '35%',
		    maxWidth: '250px',
		    closeAction:'destroy',
		    layout: 'fit',
		    modal:true,
		    region: 'center',
		    draggable:false,
		    resizable: false,
		    border: false,
		    bodyBorder: false,
		    closable: false,
		    items: [
		    	Ext.create('Ext.form.Panel',{
		    		bodyStyle  : 'padding: 10px 10px 10px 10px;',
		    		layout: {
    	        		  align: 'center',
    	        		  pack: 'center',
    	        		  type: 'table'
		    		},
		    		items:[
		    			{
		    				xtype: 'label',
		    				text: 'Su contraseña expira en '+expWind.attributes.expTime+' días. \n ¿Desea cambiarla?'
		    			},
//		    			Ext.create('Ext.Button',{   	        	        	 
//		    				text: '<b>Sí</b>',
//		    				colspan: 1,
//		    				listeners: {
//		    					click: function(){
//		    						changePassword();
//		    						expWind.close();
//		    					}
//		    				}
//		    			}),
//		    			Ext.create('Ext.Button',{   	        	        	 
//		    				text: '<b>No</b>',
//		    				colspan: 1,
//		    				listeners: {
//		    					click: function(){
//		    						expWind.close();
//		    					}
//		    				}
//		    			})
		    		],
		    		bbar:[
		    			'->',
        				{    	        	        	 
        					text: '<b>Sí</b>',
        					disabled: false,
        					listeners: {
        						click: function(){
        							changePassword();
        							expWind.close();
        						}
        					},
        					
        				},
		    			{    	        	        	 
	        				text: '<b>No</b>',
	        				disabled: false,
	        				listeners: {
	        					click: function(){
	        						expWind.close();
	   	        	 			}
	        				}
		    			}
		    			]
	    		})	
		    ]	    	
//	        		   {
//	        			 xtype: 'label',
//	        			 text: 'Su contraseña expira en '+expWind.attributes.expTime+' días'
//	        		   },
//        		   ],
//    		bbar:[ '->',{    	        	        	 
//        			text: '<b>Aceptar</b>',
//	   	        	disabled: false,
//	   	        	listeners: {
//   	        	 		click: function(){
//   	        	 			expWind.close();
//   	        	 		}
//	   	        	}
//    		}
//		   	]
		});
		expWind.callParent(arguments);
	}
});

/*Definición de la ventana de aviso de expiración de password para USER*/
Ext.define('pass.expiration.windowuser',{
	extend:'Ext.window.Window',
	initComponent: function () {
		var expWind = this;
		Ext.apply(expWind, {
		    title: 'Aviso de cambio de contrase&ntilde;a',
		    width: '35%',
		    maxWidth: '250px',
		    closeAction:'destroy',
		    layout: 'fit',
		    modal:true,
		    region: 'center',
		    draggable:false,
		    resizable: false,
		    border: false,
		    bodyBorder: false,
		    closable: false,
		    items: [
		    	Ext.create('Ext.form.Panel',{
		    		bodyStyle  : 'padding: 10px 10px 10px 10px;',
		    		layout: {
    	        		  align: 'center',
    	        		  pack: 'center',
    	        		  type: 'table'
		    		},
		    		items:[
		    			{
		    				xtype: 'label',
		    				text: 'Su contraseña expira en '+expWind.attributes.expTime+' días. \n Actualmente no tiene permiso para cambiarla. Contacte con un administrador'
		    			},
//		    			Ext.create('Ext.Button',{   	        	        	 
//		    				text: '<b>Sí</b>',
//		    				colspan: 1,
//		    				listeners: {
//		    					click: function(){
//		    						changePassword();
//		    						expWind.close();
//		    					}
//		    				}
//		    			}),
//		    			Ext.create('Ext.Button',{   	        	        	 
//		    				text: '<b>No</b>',
//		    				colspan: 1,
//		    				listeners: {
//		    					click: function(){
//		    						expWind.close();
//		    					}
//		    				}
//		    			})
		    		],
		    		bbar:[
		    			'->',
        				{    	        	        	 
        					text: '<b>Aceptar</b>',
        					disabled: false,
        					listeners: {
        						click: function(){
        							expWind.close();
        						}
        					},
        					
        				}
		    			]
	    		})	
		    ]	    	
//	        		   {
//	        			 xtype: 'label',
//	        			 text: 'Su contraseña expira en '+expWind.attributes.expTime+' días'
//	        		   },
//        		   ],
//    		bbar:[ '->',{    	        	        	 
//        			text: '<b>Aceptar</b>',
//	   	        	disabled: false,
//	   	        	listeners: {
//   	        	 		click: function(){
//   	        	 			expWind.close();
//   	        	 		}
//	   	        	}
//    		}
//		   	]
		});
		expWind.callParent(arguments);
	}
});

function dpOpenLoginWin(expired){
	if(!Ext.getCmp('winLogin')){
		var win = Ext.create('dp.loginWinForm',{});
		win.show();
		if(expired){
			dpToastMsg("Su sesion ha expirado.");
		}
	}
}


var dpInitialLoginLoad = function(){
	/* Si tenemos la propertie que indica donde preguntar el login */
	if(dp.globalVariables.loginUrl != ""){
		dp.navigation.add(dp.panelUsuario);
		this.dpViewport.mask('Verificando...');
		
		Ext.Ajax.request({
			url: 'LoadUserRoles',
			success: function(sessionResponse) {
				var jsoSession = JSON.parse(sessionResponse.responseText);
				ajaxSucess = jsoSession.success;
				
				if(jsoSession.success){
					/*Si el usuario tiene mas de un rol se mostrara la ventana
					de seleccion de rol*/
					if(jsoSession.resMsg.listaRoles.length > dp.globalVariables.uno){
						var uRolSelectWindow = Ext.create('role.selection.window',{
							attributes:{
								dpViewport: this.dpViewport,
								roleList: jsoSession.resMsg.listaRoles
							}
						});
						uRolSelectWindow.show();
					}
					/*En otro caso usamos el rol recuperado*/
					else{
						var rol = jsoSession.resMsg.listaRoles[0];
						DoLogin(rol);
					}
				}
			},
			failure: function(response, opts) {
				//Redirigimos a la pagina de login
				window.location.assign('index.jsp');
                this.dpViewport.unmask();
			}
		});
		
	}else{
		dpInitialElementsLoad();
	}
};

/*Funcion la regleta con los datos del usuario y el rol especificado*/
function DoLogin(userRole){
	
	Ext.Ajax.request({
		url: 'DpLogin',
		params:{
			user_role: userRole
		},
		success: function(sessionResponse) {
			try{							
				var jsoSession = JSON.parse(sessionResponse.responseText);
				if(jsoSession.success){
					//Comprobamos si la accion CambiarPropioPwd que le pasamos esta a true o false y lo guardamos
					Ext.Ajax.request({
						 url : 'ADActionCheckOwnPwd',
						 method: 'POST',
						 success: function (result,request){
							 var json = doJSON(result.responseText);
							 if (json != undefined && json.success){
								 if (json.adAction == true){
									 ad.actionVariables.AdminUserCambiarPropioPwd = true; 
								 } else {
									 ad.actionVariables.AdminUserCambiarPropioPwd = false;
									 Ext.getCmp('gear').hide();
								 }								 								 
								 
								 dpLoadUserInfo(jsoSession.resMsg.user_nombre,jsoSession.resMsg.rol_nombre, jsoSession.resMsg.cod_grupo
			        			 ,jsoSession.resMsg.user_node_id, jsoSession.resMsg.user_node_str);
								 /*Auditamos el login*/
								 dpAuditAction(dp.audit.actions.authentication, jsoSession.resMsg.user_nombre, jsoSession.resMsg.cod_grupo);
								 
								 /*Realizamos una llamada ajax para cargar el tiempo de expiracion de la pass del usuario*/
								 Ext.Ajax.request({
									 url : 'LoadPassExpirationTime',
									 success: function(sessionResponse) {
										 var jsoSession = JSON.parse(sessionResponse.responseText);
										 ajaxSucess = jsoSession.success;
										 
										 if (jsoSession.success) {
											 /*Conseguimos el valor de días en formato de milisegundos. Pasamos los milisegundos a días*/
											 var dias = parseInt(jsoSession.resMsg.expTime,10);
											 var propDias = parseInt(dp.globalVariables.passwordDays,10);
											 /*Comprobamos si se quiere avisar al usuario o no*/
											 if (propDias > 0) {
												 /*Comprobamos si los dias que le quedan al usuario son menores que la propiedad puesta*/
												 if (dias <= propDias) {
													 /*Comprobamos si el usuario tiene permiso para cambiar su contraseña*/
													 if (ad.actionVariables.AdminUserCambiarPropioPwd == true) {
														 var expWindow = Ext.create('pass.expiration.windowadmin', {
															 attributes:{
																 expTime: jsoSession.resMsg.expTime
															 }
														 });
														 expWindow.show();
													 } else {
														 var expWindow = Ext.create('pass.expiration.windowuser', {
															 attributes:{
																 expTime: jsoSession.resMsg.expTime
															 }
														 });
														 expWindow.show();
													 }
												 }
											 }
										 }
									 }
								 }); 
								 /*Realizamos la carga inicial de los elementos*/
								 dpInitialElementsLoad();	
							 } 
						 },
						 callback: function(response, result){
								/*Limpiamos los datos del usuario que hayan quedado en BBDD como el editingUser.*/
								cleanData(Ext.getCmp('labelUserActual').text);			
						 }
					});
				}
				this.dpViewport.unmask();
			}catch(exception){
				dpSessionExpired();
			}
		},
		failure: function(response, opts) {
			//Redirigimos a la pagina de login
			window.location.assign('index.jsp');
            this.dpViewport.unmask();
		}
//		},callback: function(response, result){
//			/*Limpiamos los datos del usuario que hayan quedado en BBDD como el editingUser.*/
//			cleanData(Ext.getCmp('labelUserActual').text);			
//		}
	});
}

var dpLogOut = function(expired){

	var userName = Ext.getCmp('labelUserActual').text;
	////
	 AuditSystem(dp.audit.actions.disconnect, userName, dp.globalVariables.codGrupo);
	 arrMenuItems = Ext.getCmp('panelTop').managedListeners;
		//comprobamos que el array este definido
		 if(arrMenuItems!=null && arrMenuItems!=undefined){
			 for (var i = 0; i < arrMenuItems.length ; i++){
			 	if(Ext.getCmp(arrMenuItems[i].item.id)!=undefined && Ext.getCmp(arrMenuItems[i].item.id).attributes.logoutUrl != undefined){
			 		//llamamos a los servlets de logout para cerrar todas las sesiones
			 		//0003101: Modificacion en los logouts
			 		Ext.Ajax.request({
 					url: Ext.getCmp(arrMenuItems[i].item.id).attributes.logoutUrl,
 					method: 'POST'
 				});
			 	}
			 }
		 }
		 Ext.Ajax.request({
				url: 'DpLogout',
				method: 'POST',
				success: function(sessionResponse) {
//					var currTabs = dp.tabpanel.query('*[attributes]');
//					Ext.each(currTabs, function (item, index, allItems) {
//						item.close();
//					});
//					dp.panelTop.removeAll(true);
					//Auditamos la accion de logout
					dpClearUserInfo();
				},
				failure: function(response, opts) {
					//Redirigimos a la pagina de login
					window.location.assign('');
				},
				callback: function(response, opts){
					//Redirigimos a la pagina de login
		            window.location.assign('');
				}
			});
	 }
	

function dpSessionExpired(){
		dpLogOut(true);
}