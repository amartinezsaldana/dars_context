<!DOCTYPE html>
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title>SFI Task Manager</title>
    <style>
    		#mainTablesDiv{
				width: 500px;
    			margin: 0 auto;
    		}
			
			#buttonDiv{
				width: 250px;
    			margin: 0 auto;
			}
			
			#buttonDiv input{
				margin: 5px;
				padding: 5px;
			}
    		
    		.mainTable{
				margin: 20px;
                text-align:center;
                float: left; 
                border-collapse: collapse;
    		}
    		
    		.hidden{
    			clear: both;
    		}
    		
    	    .mainTable td { 
    	        border: 1px solid black;
                padding: 10px; 
                background-color:none; 
            } 
            
            h2, h3{
            	text-align: center;
            }
            
            #resultDiv{
            	text-align: center;
            }
    </style>
   
   <script type="text/javascript" src="/FrontDAPI/Ext/ext-all.js"></script>
</head>
<body>
	<h2>FUNCIONES DE SFI</h2>
	
	<div id="mainTablesDiv">
	
		<table class="mainTable">
		
			<!-- MODULOS -->
			<caption><h3>Módulos</h3></caption>
			<tr>
				<td>Conservación de Datos</td>
				<td><input type="Radio" name="module" value="CD" checked/></td>
			</tr>
			<tr>
				<td>LECRIM</td>
				<td><input type="Radio" name="module" value="LEC" checked/></td>
			</tr>
			<tr>
				<td>Intervención</td>
				<td><input type="Radio" name="module" value="ILC" checked/></td>
			</tr>
		</table>
		
		<!-- PROCESOS -->
		<table class="mainTable">
			<caption><h3>Procesos</h3></caption>
			<tr>
				<td>Firma</td>
				<td><input type="Radio" name="process" value="sign" checked/></td>
			</tr>
			<tr>
				<td>Envío</td>
				<td><input type="Radio" name="process" value="send"/></td>
			</tr>
			<tr>
				<td>Errores</td>
				<td><input type="Radio" name="process" value="error"/></td>
			</tr>
		</table>
	</div>

	<div class="hidden" />
	
	<div id="buttonDiv">
		<input type="button" id="btnStart" value="Start" onclick="execute('StartSFIServlet')"/>
		<input type="button" id="btnGetState" value="Get State" onclick="execute('GetStateSFIServlet')"/>
		<input type="button" id="btnStop" value="Stop" onclick="execute('StopSFIServlet')"/>
	</div>
	
	</br>
	</br>
	
	<h3>RESULTADO</h3>
	
	</br>
	
	<div id="resultDiv">
	
	</div>
	
	<script type="text/javascript">
	
		function getModule(){
			var moduleRdbs = document.getElementsByName("module");
			
			for(var rdb of moduleRdbs){
				if(rdb.checked){
					return rdb.value;
				}
			}
		}
		
		function getProcess(){
			var processRdbs = document.getElementsByName("process");
			
			for(var rdb of processRdbs){
				if(rdb.checked){
					return rdb.value;
				}
			}
		}
	
	
		function execute(servlet){	
			var keyTask = null;

			if(getProcess() == 'error'){
				keyTask = getProcess();
			}else{
				keyTask = getProcess() + getModule();
			}

			var resultDiv = document.getElementById("resultDiv");
			
			Ext.Ajax.request({
				url : '/SIGMAFileIntegration/'+servlet,
				method: 'POST',
				params:{
					task_key: keyTask
				},
				success: function (result,request) {
					var json = Ext.JSON.decode(result.responseText);
					
					resultDiv.innerHTML = json.estado;
		    	},
			 	failure: function (result,request) {	
			 		resultDiv.innerHTML = "Error de comunicación con el servlet "+servlet;
				}
			});
			
		}
	</script>
</body>
</html>