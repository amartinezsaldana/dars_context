Ext.ns('dp');

/*Funcion para obtener el id de un panel que contiene un iframe*/
dp.fnGetIframePanelId = function(iframePanel){
	return iframePanel.items.items[0].id;
};

/*funcion para enviar mensajes a un hijo. Estos mensajes contendran un 
 * json con la accion a realizar (Ej.: open, close) y un texto 
 * sobre a que aplicar la accion*/
dp.fnSendMsgToIframe = function(iframe_id,url,action,msg){
	/*El mensaje no se debe enviar en caso de ser vacio*/
	if(msg!= ''){
		var myJSONMsg = {};
	
		myJSONMsg.action=action;
		myJSONMsg.msg=msg;
		
		/*console.log("mensaje enviado a "+ iframe_id + ", contenido del mensaje: "+ JSON.stringify(myJSONMsg) +", url: " + url);*/
		
		document.getElementById(iframe_id).contentWindow.postMessage(JSON.stringify(myJSONMsg),url);
	}
};

//Permite establecer un breakpoint para depurar el codigo de los jsp al salir de aqui
function debugBreakpoint(){
	var debug = true;
}

function sessionExpWindow(){
	
	this.dpViewport.mask();
	var title = 'DWMS INFO';
	var msg = 'Su sesi&oacute;n ha expirado, es necesario hacer login de nuevo en la aplicaci&oacute;n';
	var window = Ext.create('dp.customWindow',{	
		title: title,
		attributes:{
			msg_text: msg
		}
	});
	window.show();
	
}

/*Funcion para limpiar los datos de usuarios que persisten en BBDD como el Editing-user*/
function cleanData(userName){
	Ext.Ajax.request({
		url: 'CleanDataBeforeExit',
		method: 'POST',
		params:{
			user_name: userName
		},success: function(response, result){
		},failure: function(response, result){
		}
	});
}

/*Funcion para inicializar el task*/
dp.initialiceSessionTimer = function(){
	//Inicializamos el task y el contador:
	dp.globalVariables.sessionTimer = 0;
	dp.task.delay(dp.globalVariables.delay);
	
};

function changePassword() {
	
	Ext.create('Ext.window.Window', {
	    title: 'Cambiar contrase&ntilde;a',
	    width: 400,
	    layout: 'fit',
	    plain: true,
	    resizable:false,
        modal:true,
        draggable: false,
        autoScroll: true,
        maximizable:false,
        plain: true,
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
	        	        	xtype: 'textfield',
	        	        	id: '_now_password',
	        	        	name: 'ACTUAL_PASSWORD',
	        	        	labelSeparator: "",
	        	        	inputType: 'password',
	        	        	//vtype: 'nowPass',
	        	        	vtype: 'password2',
	        	        	colspan: 1,
	        	        	passTextField: 'text_pass_id',
	        	        	fieldLabel: '<b>Contrase&ntilde;a Actual</b>',
	        	        	allowBlank: false,
	        	        	listeners: {
	    	            		change: function() {
	    	            			var newPass = Ext.getCmp('_new_password');
	    	            			var confPass = Ext.getCmp('_confirm_password');
	    	            			if (this.isValid() && newPass.getValue()!='' && confPass.getValue()!='' && newPass.isValid() && confPass.isValid()){
	    	            				Ext.getCmp("_save_button").setDisabled(false);
	    	            			}else{
	    	            				Ext.getCmp("_save_button").setDisabled(true);
	    	            			}
	    	            		}
	    	            	}
	        	        	
	        	        }, 
	    	            {
							xtype:'textfield',
							id: '_new_password',
	    	            	name: 'NEW_PASSWORD',
	    	            	labelSeparator: "",
	        	        	inputType: 'password',
	        	        	vtype: 'password2',
	        	        	passTextField: 'text_pass_id',
	        	        	colspan: 1,
	    	            	fieldLabel: '<b>Nueva Contrase&ntilde;a</b>',
	    	            	allowBlank: false,
	    	            	listeners: {
	    	            		change: function() {
	    	            			Ext.getCmp('_confirm_password').validate();
	    	            			var nowPass = Ext.getCmp('_now_password');
	    	    		    		var confPass = Ext.getCmp('_confirm_password');
	    	            			if (this.isValid() && nowPass.getValue()!='' && confPass.getValue()!='' && confPass.isValid() && nowPass.isValid()){
	    	    	    				Ext.getCmp("_save_button").setDisabled(false);
	    	    	    			}else{
	    	    	    				Ext.getCmp("_save_button").setDisabled(true);
	    	    	    			}
	    	            		}
	    	            	}
	    	            },
	    	            {
							xtype:'textfield',
							id: '_confirm_password',
	    	            	name: 'CONFIRM_PASSWORD',
	    	            	labelSeparator: "",
	        	        	inputType: 'password',
	        	        	colspan: 1,
	        	        	vtype: 'password',
	        	        	initialPassField: '_new_password',
	        	        	passTextField: 'text_pass_id',
	    	            	fieldLabel: '<b>Confirmar Contrase&ntilde;a</b>',
	    	            	allowBlank: false,
	    	            	listeners: {
	    	            		change: function() {
	    	            			var newPass = Ext.getCmp('_new_password');
	    	        	        	var nowPass = Ext.getCmp('_now_password');
	    	        	        	if (this.isValid() && nowPass.getValue()!='' && newPass.getValue()!='' && newPass.isValid() && nowPass.isValid()){
	    	        	        		Ext.getCmp("_save_button").setDisabled(false);
	    	        	            }else{
	    	        	        		Ext.getCmp("_save_button").setDisabled(true);
	    	        	            }
	    	            		}
	    	            	}
	    	            },
	    	            Ext.create('Ext.panel.Panel',{
	 			    	   anchor:'100%',
				    	   width: '100%',
				    	   padding: '2%',
				    	   layout: {
		    	        		  align: 'left',
		    	        		  //pack: 'center',
		    	        		  type: 'vbox'
		    	        	  },
				    	   items:[
				    	   {	
				    		   width: '95%',
				    		   id: 'text_pass_id',
				    		   xtype: 'label',
				    		   hidden: true,
				    		   text: '',
				    		   cls: 'dp-text-label-msg-window'
				    	   }
				    	   ]
				       })
	    	            
	    	    ],
	    	    buttons: [
	    	              {
			    	        text: 'Guardar',
	        	        	id: '_save_button',
			    	        disabled: true,
			    	        handler: function() {
			    	           //Accion de cambiar contrase�a			    	   
			    	        	var newPass = Ext.getCmp('_new_password');
			    	        	var nowPass = Ext.getCmp('_now_password');
			    	        	var confPass = Ext.getCmp('_confirm_password');
			    	        	if (nowPass.getValue()!='' && newPass.getValue()!='' && confPass.getValue()!=''){
			    	        		
			    	        		if(newPass.isValid() && confPass.isValid() && nowPass.isValid()){
			    	        			
			    	        			Ext.Ajax.request({
											url: 'CheckPassword',
											method: 'POST',
											params:{
												pass: nowPass.getValue()
											},
											success: function(response, result){
												
												var jsobj = JSON.parse(response.responseText);
												if (jsobj.success){
													/*Mostramos una ventana de aviso para que el usuario confirme si desea borrar la peticion*/
													Ext.Msg.show({
														title:'Confirmaci&oacute;n',
														message: 'Al cambiar la contrase&ntilde;a, el sistema le redirigir&aacute; a la ventana de LOGIN inicial. </br> &iquest; Desea continuar con el proceso ?',
														buttons: Ext.Msg.YESNO,
														icon: Ext.Msg.WARNING,
														closable: false,
														closeAction: 'destroy',
														draggable: false,
														constrain: true,
														renderTo: 'inicio',
														fn: function(button) {
															if (button === 'yes') {            			        	
																Ext.Ajax.request({
																	url: 'ChangeOwnPassword',
																	method: 'POST',
																	params:{
																		newPass: newPass.getValue()
																	},
																	success: function(response, result){
																		/*Auditamos las acciones de los permisos*/
//																		Ext.Ajax.request({
//																			 url : '/DpControlModule/GetServerTime',
//																			 method: 'POST',
//																			 success: function (result,request){
//																				 var json = doJSON(result.responseText);
//																				 if (json.success){
//																					/*Como los permisos se dan de forma transparente al usuario, solo tendremos en primer momento las acciones dar permisos 
//																					 * para peticion CD y eliminar permisos de peticion CD*/
																					 var userName = Ext.getCmp('labelUserActual').text;
																					 auditUserManagement(48, userName, userName, "Cambio password", dp.globalVariables.codGrupo);
																					 dpLogOut(false);
//																				 }
//																			 }
//																		});
																		
																	},
																	failure: function(response, result){}
																});
															} 
														}
													});
																								
												} else {
													//La contrase�a actual no es la correcta
													Ext.getCmp('text_pass_id').setText('La contrase&ntilde;a actual no es correcta', false);
													Ext.getCmp('text_pass_id').setHidden(false);
												}
											},
											failure: function(response, result){
												Ext.getCmp('text_pass_id').setText('Alg&uacute;n campo est&aacute; vac&iacute;o ', false);
												Ext.getCmp('text_pass_id').setHidden(false);
											}
										});
			    	        			
			    	        		} else {
			    	        			Ext.getCmp('text_pass_id').setText('Alg&uacute;n campo es incorrecto ', false);
				    	        		Ext.getCmp('text_pass_id').setHidden(false);
			    	        		}
			    	        		
				    	        		
			    	        	} else {
			    	        		Ext.getCmp('text_pass_id').setText('Alg&uacute;n campo est&aacute; vac&iacute;o ', false);
			    	        		Ext.getCmp('text_pass_id').setHidden(false);
			    	        	}
			    	        }
	    	              }
	    	        ]
	    	})
	    ]
	}).show();
	
}


/*****VALIDADOR DE CONTRASE�AS*****/
Ext.apply(Ext.form.field.VTypes, {
	//Validador de contrase�a de la contrase�a actual
	nowPass : function (val, field) {
		if (val.length < 6){
			Ext.getCmp(field.passTextField).setHidden(false);
	    	Ext.getCmp(field.passTextField).setText('La longitud debe ser mayor de 6 car&aacute;cteres. ', false);
			return false;
		} else {
			Ext.getCmp(field.passTextField).setHidden(true);
			return true;
		}
	},
	//Validador de contrase�a de confirmacion
	password : function(val, field) {
	    if (field.initialPassField) {
	        var pwd = Ext.getCmp(field.initialPassField);
	        if (val == pwd.getValue()) {
	        	Ext.getCmp(field.passTextField).setHidden(true);
	        	return true;
	        } else {
	        	Ext.getCmp(field.passTextField).setHidden(false);
		    	Ext.getCmp(field.passTextField).setText('El &uacute;ltimo campo debe ser el mismo que el anterior ', false);
				return false;
	        }
	    }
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
		    if (val.search(/[!@#\$%\^&\*\.\,\-]/) > -1) {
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
					Ext.getCmp(field.passTextField).setText('La contrase&ntilde;a debe tener una longitud m&iacute;nima de 6 car&aacute;cteres y adem&aacute;s, debe cumplir al menos 3 de las siguientes condiciones: <br> 1. Contener una min&uacute;scula. <br> 2. Contener una may&uacute;scula. <br> 3. Contener un car&aacute;cter especial (!@#$%^&*.,-). <br> 4. Contener un d&iacute;gito', false);
					return false;
		    	} else {
		    		Ext.getCmp(field.passTextField).setHidden(false);
					Ext.getCmp(field.passTextField).setText('La contrase&ntilde;a debe tener una longitud m&iacute;nima de 6 car&aacute;cteres y adem&aacute;s, debe cumplir al menos 3 de las siguientes condiciones: <br> 1. Contener una min&uacute;scula. <br> 2. Contener una may&uacute;scula. <br> 3. Contener un car&aacute;cter especial (!@#$%^&*.,-). <br> 4. Contener un d&iacute;gito', false);
					return false;
		    	}		    	
			} else {
				if (val.length < 6){
					Ext.getCmp(field.passTextField).setHidden(false);
					Ext.getCmp(field.passTextField).setText('La contrase&ntilde;a debe tener una longitud m&iacute;nima de 6 car&aacute;cteres y adem&aacute;s, debe cumplir al menos 3 de las siguientes condiciones: <br> 1. Contener una min&uacute;scula. <br> 2. Contener una may&uacute;scula. <br> 3. Contener un car&aacute;cter especial (!@#$%^&*.,-). <br> 4. Contener un d&iacute;gito', false);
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

