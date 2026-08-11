Ext.ns('dp');

/*Panel donde se crearan todos los iframes*/
dp.framedpanel = Ext.create('Ext.panel.Panel', {
	id:'frames',
	layout:'card',
	region: 'center',
	autoScroll: false,
	cls: 'inicio',
	items: []
});

/*Panel donde se crearan todas las pestaNas*/
dp.tabpanel = new Ext.tab.Panel({
	id: 'tabs',
	border:false,
	deferredRender:false,
	activeItem: 0,
	region:'north',
	margins: '-1 -1 -1 -1',
	layout: 'fit',
	hideHeaders: true,
	enableTabScroll:true,
	items:[{
		/*este panel tendra una pestaNa oculta que se activara cuando tengamos el resto de pestaNas cerradas*/
		id:'inicio',
		closable:false,
		layout:'fit',
		title: 'Inicio',
		iconCls:'house',
		hidden:true,
		listeners:{
			beforerender:function(el, layout, eOpts){
				var p0 = Ext.create('Ext.panel.Panel', { 
					id:'inicio',
					itemId: 'inicio', 
					region:'center',
					layout: 'fit',
					cls: 'inicio'
				});


				dp.framedpanel.add(p0);
			}
		}
	}],	
	listeners:{
		/* Cuando cambiemos de pestaNa deberemos navegar entre los distintos Iframes 
		 * y enviarle mensajes a los Iframes para que estos abran lo que nos interesa*/
		beforetabchange:function( tabPanel, newCard, oldCard, eOpts ){
			/* Obtenemos los datos de la sesion actual */
			Ext.Ajax.request({
				url: 'CheckLiveSession',
				success: function(sessionResponse) {
					var jsoSession;
					try{
						jsoSession = JSON.parse(sessionResponse.responseText);
					
					//Si hay sesion en la regleta procedemos con el flujo normal
					if(jsoSession.success){
						//Reiniciamos el timer de sesion
						dp.initialiceSessionTimer();
						
						/*Si no estamos abriendo la pestaNa por defecto*/
						if(newCard.id != "inicio"){

							var frameObj="";

							/*Comprobamos si el Iframe ya esta abierto*/
							var isOpen = false;
							var frames = dp.framedpanel.query('[attributes]');
							Ext.each(frames, function (item, index, allItems) {
								if(item.attributes && item.attributes.URL_Iframe && item.attributes.URL_Iframe == newCard.attributes.URL_Iframe){
									isOpen = true;
									frameObj = item;
								}
							});
							/*Si no esta abierto lo abrimos*/
							if(!isOpen){
								frameObj = Ext.create('Ext.panel.Panel', { 
									id:'frame'+newCard.id,
									itemId: 'frame'+newCard.id, 
									region:'center',
									layout: 'fit',
									attributes:{
										URL_Iframe: newCard.attributes.URL_Iframe
									},
									items: [
									        { 
									        	xtype: 'component',
									        	autoEl: {
									        		tag: 'iframe',
									        		style: 'height: 100%; width: 100%; border: none;',
									        		src: newCard.attributes.URL_Iframe
									        	},
									        	listeners: {
									        		/*Quitamos la mascara una vez detectamos que el iframe ha cargado, esto no es exacto en caso de tener que cargar mucho contenido JS*/
									        		load: {
									        			element: 'el',
									        			fn: function () {
									        				this.parent().unmask();

									        			}
									        		},
									        		/*Ponemos mascara mientras carga*/
									        		render: function () {
									        			this.up('panel').body.mask('Loading...');
									        		}
									        	}
									        }
									        ]
								});
								dp.framedpanel.add(frameObj);
							}else{
								/*Si ya estaba abierto le enviamos un mensaje de que debe modificar su contenido*/
								dp.fnSendMsgToIframe(dp.fnGetIframePanelId(frameObj),newCard.attributes.URL_Iframe,"open",newCard.attributes.MSG_Iframe);
							}
							/*Convertimos este iframe en el activo*/
							dp.framedpanel.getLayout().setActiveItem(frameObj.id);

						}else{
							/*Si es la pestana por defecto ponemos el frame por defecto como activo*/
							dp.framedpanel.getLayout().setActiveItem('inicio');
						}

					}
					else{
						sessionExpWindow();
					}
				/*Si se produce un error al parsear la respuesta es debido a que el realm a incluido en
				la response la pagina de login.*/	
				}catch(exception){
					sessionExpWindow();
				}
				},
				failure: function(response, opts) {
					dpSessionExpired();
				}
			});
		}

	}
});


/*Contenedor de los iframes y pestaNas*/
dp.mainpanel = new Ext.container.Container({
	id: 'main',
	//plain: true,  //remove the header border
	layout:'border',
	split:false,
	border:false,
	deferredRender:false,
	activeItem: 0,
	region:'center',
	//margins: '2 3 3 0',
	margins: '-1 -1 -1 -1',
	//autoScroll:true,
	items:[dp.tabpanel,dp.framedpanel]
});