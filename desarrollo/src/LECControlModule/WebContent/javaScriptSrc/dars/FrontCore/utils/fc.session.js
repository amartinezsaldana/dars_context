fc.checkSession = function checkSession(){
	Ext.Ajax.request({
		url: 'CheckLiveSession',
		success: function(sessionResponse) {
			try{
				var jsoSession = JSON.parse(sessionResponse.responseText);
				if(jsoSession.success){
					console.info("prueba de sesiones - success - O.K");
				}
			}catch(e){
				console.info("prueba de sesiones - catch - O.K");
				sessionExpWindow();
			}
		}
	});
};