package es.dars.sigma.generic.factories;

import es.dars.sigma.generic.implement.IlcStandardFileImp;
import es.dars.sigma.generic.implement.LecStandardFileImp;
import es.dars.sigma.generic.implement.IlcVirtualFileImp;
import es.dars.sigma.generic.interfaces.ControlFileInterface;
import utilities.constants.FcConstants;

public class ControlFileFactory {

	public static final int LECRIM_XML = FcConstants.GEN_XML_LECRIM;
	public static final int ILC_XML = FcConstants.GEN_XML_ILC;
	public static final int ILC_PDF = FcConstants.GEN_PDF_ILC;
	
	public ControlFileInterface getMgr(int interfaceType) {
		switch(interfaceType) {
			case LECRIM_XML: {
				return new LecStandardFileImp();
			}
			case ILC_XML: {
				return new IlcStandardFileImp();
			}
			case ILC_PDF: {
				return new IlcVirtualFileImp();
			}
			default: {
				return null;
			}
		}
	}
}
