function canSendComentToAdmin(moduleId){
	return (((moduleId == front.auditVariables.ILC_MODULE)&&(ad.actionVariables.ILCEnviarComentarioAdmin))
			||((moduleId == front.auditVariables.CD_MODULE || moduleId == front.auditVariables.PREALTA_MODULE)&&(ad.actionVariables.CDEnviarComentarioAdmin)));
}

function canSeeAdminContent(moduleId){
	return (((moduleId == front.auditVariables.ILC_MODULE)&&(ad.actionVariables.ILCVerComentarioAdmin))
			||((moduleId == front.auditVariables.CD_MODULE || moduleId == front.auditVariables.PREALTA_MODULE)&&(ad.actionVariables.CDVerComentarioAdmin)));
}

function canSendComentToCsp(moduleId){
	return (((moduleId == front.auditVariables.ILC_MODULE)&&(ad.actionVariables.ILCEnviarComentarioCsp))
			||((moduleId == front.auditVariables.CD_MODULE || moduleId == front.auditVariables.PREALTA_MODULE)&&(ad.actionVariables.CDEnviarComentarioCsp)));
}