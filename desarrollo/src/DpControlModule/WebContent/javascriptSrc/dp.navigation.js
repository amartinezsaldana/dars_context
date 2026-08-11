Ext.ns('dp');

/*Panel para la gestion del usuario conectado*/
dp.panelUsuario = new Ext.form.FormPanel({
	//el:'usuarioConectado',
	//id:'usuarioConectado',
	title:'Conexi&oacute;n',
	bodyStyle  : 'padding: 10px 10px 10px 10px;',
	split:false,
	border:false,
	tools:[{
		id:'gear',
		qtip: 'Configuraci&oacute;n',
		callback: function() { 
			changePassword();
		}
	}],
	collapsible: true,
	collapsedTitle: true,
	height:150,
	labelWidth: 40,
	buttonAlign:'center',
	region:'south',
	layout:'fit',
	items:[
	       Ext.create('Ext.panel.Panel',{
	    	   id:'zonaUsuario',
	    	   xtype: 'layout-table',
	    	   width: '100%',
	    	   height: '100%',
	    	   layout:{
	    		   type: 'table',
	    		   columns: 2,
	    		   tableAttrs: {
	    			   style: {
	    				   width: '100%',
	    				   height: '100%'
	    			   }
	    		   }
	    	   },
	    	   items:[
	    	          Ext.create('Ext.form.Label',{
	    	        	  text: 'Usuario ',
	    	        	  style: 'font-weight:bold;'
	    	          }),
	    	          Ext.create('Ext.form.Label',{
	    	        	  id:'labelUserActual',
	    	        	  text: ' '
	    	          }),
	    	          Ext.create('Ext.form.Label',{
	    	        	  text: 'Rol ',
	    	        	  style: 'font-weight:bold;'
	    	          }),
	    	          Ext.create('Ext.form.Label',{
	    	        	  id:'labelUserRolActual',
	    	        	  text: ' '
	    	          }),
	    	          {
	    	        	  layout: {
	    	        		  align: 'center',
	    	        		  pack: 'center',
	    	        		  type: 'vbox'
	    	        	  },
	    	        	  colspan: 2,
	    	        	  items:[
	    	        	         //Botón de cerrar sesión
	    	        	         Ext.create('Ext.Button',{
	    	        	        	 id:'btnSalir',
	    	        	        	 buttonAlign: 'center',
	    	        	        	 text: '&#160;&#160; <b>Cerrar sesi&oacute;n</b> &#160;&#160;',
	    	        	        	 listeners: {
	    	        	        		 click: function(){
	    	        	        			 dpLogOut(false);
	    	        	        		 }
	    	        	        	 }
	    	        	         })    	        	         
	    	        	         ]
	    	          }
	    	          ]
	       })
	       ]
});

/*Funcion que aNadira todos los elementos al acordeon*/
var dpInitialElementsLoad=function() {
	Ext.Ajax.request({
		url: 'LoadMainMenu',
		success: function(response) {
			var jsaElements= JSON.parse(response.responseText);
			for (var i = 0; i < jsaElements.length; i++) {
				dp.panelTop.add({
					title: jsaElements[i].title,
					xtype: 'treepanel',
					rootVisible: false,
					items:null,
					attributes:{
						logoutUrl: jsaElements[i].logoutUrl,
					},
					//iconCls: jsaElements[i].iconCls,
					listeners:{
						/*Antes de renderizar el elemento deberemos aNadirle todos los hijos que se van a mostrar en el menu*/
						beforerender:function(el, layout, eOpts){
							if(jsaElements[i].autoShow){
								el.expand();
							}else{
								el.collapse();
							}

							Ext.Ajax.request({
								url :'LoadMenuElementChilds',
								method: 'POST',
								params:{
									dataUrl:  jsaElements[i].dataUrl,
									userRol: jsaElements[i].userRol
								},
								success: function(response)
								{
									if(response.responseText != "[]"){
										var jsobj = JSON.parse(response.responseText);
										el.getRootNode().appendChild(jsobj);
									}else{
										dp.panelTop.remove(el.id);
									}
								},
								failure: function(response, opts) {
									Ext.create('dp.errorMessage').show('ERROR', 'No se han podido a&ntilde;adir los hijos a '+el.title);
								}
							});
						},
						/*Al hacer clic en un elemento que contenga URL_Iframe, se debera abrir una pestaNa en el elemento dp.tabPanel*/
						itemclick: function(tp, nodo, item, index, e, eOpts){
							/* Obtenemos los datos de la sesion actual */
							Ext.Ajax.request({
								url: 'CheckLiveSession',
								success: function(sessionResponse) {
									try{
										var	jsoSession = JSON.parse(sessionResponse.responseText);

										if(jsoSession.success){
											//Reiniciamos el timer de sesion
											dp.initialiceSessionTimer();

											var idTab = nodo.data.tipo_elemento.toString().replace(/ /g,"_")+"_"+nodo.data.nombre.toString().replace(/ /g,"_")+"_"+nodo.data.MSG_Iframe.toString().replace(/ /g,"_");
											/*Solo abrimos la pestaNa en caso de tener URL_Iframe*/
											if(nodo.data.URL_Iframe != ""){

												var isOpen = !(!dp.tabpanel.getComponent(idTab));
												/*Si no tenemos esta pestana abierta*/
												if (!isOpen)
												{	     
													/*Si lo indica la propiedad contraer, contraemos el menu de la izquierda*/
													if( nodo.data.Contraer ){
														Ext.getCmp('navigation').collapse();
													}
													//Anadimos el nombre del usuario en la llamada, que es lo que se va a usar en la sesion
													var urlIframe = (nodo.data.URL_Iframe.indexOf("?")!=-1) ? nodo.data.URL_Iframe+"&uname="+jsoSession.user_nombre+"&urol="+jsoSession.rol_nombre :  nodo.data.URL_Iframe+"?uname="+jsoSession.user_nombre+"&urol="+jsoSession.rol_nombre;
													/*creamos la pestaña*/
													dp.tabpanel.add({
														id : idTab,
														title: nodo.data.nombre,
														iconCls: nodo.data.iconCls,
														closable: true,
														attributes:{
															URL_Submenu: nodo.data.URL_Submenu,
															URL_Iframe: urlIframe,
															MSG_Iframe: nodo.data.MSG_Iframe
														},
														listeners:{
															/*Cuando se cierre la pestaNa deberemos indicar al iframe que debe cerrar dicho card*/
															close: function(panel, eOpts){

																/*obtenemos el numero de tabs con la misma URL*/
																var numTabsSameIframe = 0;
																var tabs = dp.tabpanel.query('[attributes]');
																Ext.each(tabs, function (item, index, allItems) {
																	if(item.attributes && item.attributes.URL_Iframe && item.attributes.URL_Iframe == panel.attributes.URL_Iframe){
																		numTabsSameIframe++;
																	}
																});

																/*obtenemos el iframe que contiene la url de iframe que vamos a cerrar*/
																var frameObj="";
																var frames = dp.framedpanel.query('[attributes]');
																Ext.each(frames, function (item, index, allItems) {
																	if(item.attributes && item.attributes.URL_Iframe && item.attributes.URL_Iframe == panel.attributes.URL_Iframe){
																		frameObj = item;
																	}
																});
																if(frameObj!=""){
																	/* Si el numero de pestaNas abiertas es mayor a 1 quiere decir que tenemos otras pestaNas relacionadas
																	 * con este iframe y debemos enviarle un mensaje que indique que elemento debe cerrar*/
																	if(numTabsSameIframe>1){
																		dp.fnSendMsgToIframe(dp.fnGetIframePanelId(frameObj),nodo.data.URL_Iframe,"close",nodo.data.MSG_Iframe);
																	}
																	/*Si el numero de pestaNas es igual a 1 cerrarmos el iframe*/
																	if(numTabsSameIframe == 1){
																		Ext.getCmp('frames').remove(Ext.getCmp('frames').down('#'+frameObj.id));
																	}
																}
															}
														}

													});


												}
												/*Siempre hacemos focus sobre la pestaña que acabamos de crear*/
												dp.tabpanel.setActiveTab(dp.tabpanel.getComponent(idTab));
											}
										}else{
											sessionExpWindow();
										}
									}catch(exception){
										sessionExpWindow();
									}
								},
								failure: function(response, opts) {
									sessionExpWindow();
								}
							});
						},
						beforeitemexpand: function(nodo,eOpts){
							if(nodo.data && nodo.data.URL_Submenu && nodo.data.URL_Submenu !=  "" && !nodo.hasChildNodes()){
								Ext.Ajax.request({
									url :'LoadMenuElementChilds',
									method: 'POST',
									params:{
										dataUrl:  nodo.data.URL_Submenu
									},
									success: function(response)
									{
										var jsobj = JSON.parse(response.responseText);
										nodo.appendChild(jsobj);
										nodo.expand();
									},
									failure: function(response, opts) {
										Ext.create('dp.errorMessage').show('ERROR', 'No se han podido a&ntilde;adir los hijos a '+nodo.title);
									}
								});
								return false;

							}
						}
					}
				});
			}
		},
		failure: function(response, opts) {
			Ext.create('dp.errorMessage').show('ERROR', 'No se ha podido generar el menu');
		}
	});
};

/*Panel que contendra todos los elementos configurables de la aplicacion con el estilo acordeon*/
dp.panelTop = new Ext.Panel ({
	id:'panelTop',
	region:'center',
	layout:'accordion'
});

/*Panel que contendra los elementos y la gestion del usuario conectado*/
dp.navigation = new Ext.panel.Panel({
	title:NombreApp+' '+VersionApp,
	header:{
		title:NombreApp+' '+VersionApp,
		titleAlign: 'center',
		style:{
			backgroundImage : 'url( ./images/branding/AF_COLUMNA.png)',
			backgroundSize: '20%',
			backgroundRepeat: 'no-repeat',
			backgroundPosition: 'bottom left'
		}
	},
	region: 'west',
	id:'navigation',
	split:false,
	//border:false,
	width: 250,
	minSize: 250,
	maxSize: 400,
	margins:'2 0 3 3',
	border:true,
	style:{
		borderStyle: 'solid'
	},
	collapsible: true,
	collapsedTitle: true,
	layout:'border',
	tools:[{
		id:'help',
		handler: function(event, toolEl, panelHeader) {
			openHelpWindow();
		}
	}],
	layoutConfig:{
		animate:true
	},
	//items:app.Menu
	items:[dp.panelTop]
});


/**
 * Funcion para abrir la ventana de informacion de la aplicacion
 */
function openHelpWindow(){
	var EUlogo = Ext.create('Ext.Img', {
		autoEl: 'div',
		src: 'images/EU_Logo_FSI.png',
		width: 359,
		height: 288,
	});

	var darsLogo =  Ext.create('Ext.Img', {
		autoEl: 'div',
		src: 'images/darsIco.png',
		width: 80,
		height: 45
	});

	dataWindow = Ext.create('Ext.window.Window', {
		title: "Acerca del producto: ",
		maximizable: false,
		layout: {
			type: 'vbox',
			align: 'center',
			pack: 'center'
		},
		modal: true,
		resizable: false,
		draggable: false,
		fixed: false,
		monitorResize: true,
		items: [
		        {
		        	margin: '5 0 5 0',
		        	xtype: 'label',	        
		        	html: '<b> Desarrollado por: </b>'
		        },
		        darsLogo,
		        {
		        	margin: '5 0 0 0',
		        	xtype: 'label',
		        	html: '<b> Build version: '+ BuildVersionApp + '</b>'
		        },
		        EUlogo
		        ]
	});
	dataWindow.show();
}