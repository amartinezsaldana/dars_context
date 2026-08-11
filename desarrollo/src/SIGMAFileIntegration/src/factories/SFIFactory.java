package factories;

import interfaces.SFIInterface;
import interfaces.implement.SFICdImp;
import interfaces.implement.SFIIlcImp;
import interfaces.implement.SFILecImp;
import utilities.constants.SFIConstants;

public class SFIFactory {

	public static final String CDModule = SFIConstants.CD_MODULE_NAME;
	public static final String LECModule = SFIConstants.LECRIM_MODULE_NAME;
	public static final String ILCModule = SFIConstants.ILC_MODULE_NAME;
	
	public SFIInterface getMgr(String interfaceType) {
		switch(interfaceType) {
			case CDModule: {
				return new SFICdImp();
			}
			case LECModule: {
				return new SFILecImp();
			}
			case ILCModule: {
				return new SFIIlcImp();
			}
			default: {
				return null;
			}
		}
	}
}
