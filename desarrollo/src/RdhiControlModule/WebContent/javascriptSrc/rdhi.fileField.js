/**
 * Definicion de la clase 'rdhi.fileField.js', 
 * clase que contendra definicion de todos los botones 
 * en el proyecto RDHI
 */
Ext.define('rdhi.fileField', {
	extend: 'Ext.form.field.File',
	listeners: {
		/* Sobreescribimos la funcionalidad de la tecla TAB en chrome para los fileField debido a un bug encontrado */
		specialkey: function (field, event, eOpts ){
			try{
				if (Ext.browser.is.Chrome) {
					if(event.keyCode ==  event.TAB) {
						if(event.preventDefault) {
							//Evitamos que se ejecute la accion especial de la tecla TAB
							event.preventDefault();    					
							//Con el metodo nextSibling(), recuperamos el siguiente campo segun el orden establecido por los tabIndex.
							var nextfield = field.nextSibling();
							//Si el tipo de campo que encontramos es un splitter, saltaremos al campo siguiente.
							if(nextfield.xtype == 'splitter'){
								//nextfield.focus(true);
								nextfield = nextfield.nextSibling(); 						 
							}    					
							nextfield.focus(true);
						}
					}
				}
			}catch(err){};
		}
	}
});