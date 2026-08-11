/**
 * Funcion que comprueba si se pueden añadir peticiones de intervención a un mandamiento
 * @param cspId
 * @param procNumber
 * @returns
 */
function checkValidatorConditions(cspId, procNumber){
	var resCsp =  front.globalVariables.restrictedCsp.split(",");
	
	if(front.globalVariables.numericProcedureNumber == 'true' && resCsp.includes(String(cspId)) && front.regExp.contains_letters.test(procNumber)){
		return false;
	}
	
	return true;
}