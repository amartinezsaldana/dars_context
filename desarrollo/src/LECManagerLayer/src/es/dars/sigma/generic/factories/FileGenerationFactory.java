package es.dars.sigma.generic.factories;

import es.dars.sigma.generic.implement.IlcFileGenerationImp;
import es.dars.sigma.generic.interfaces.FileGenerationInterface;
import es.dars.sigma.lecrim.interfaces.implement.LecFileGenerationImp;
import utilities.constants.FcConstants;
import utilities.constants.SFIConstants;

public class FileGenerationFactory {

	public static final String LECModule = SFIConstants.LECRIM_MODULE_NAME;
	public static final String ILCModule = SFIConstants.ILC_MODULE_NAME;
	
	public FileGenerationInterface getMgr(String interfaceType) {
		switch(interfaceType) {
			case LECModule: {
				return new LecFileGenerationImp();
			}
			case ILCModule: {
				return new IlcFileGenerationImp();
			}
			default: {
				return null;
			}
		}
	}
}
