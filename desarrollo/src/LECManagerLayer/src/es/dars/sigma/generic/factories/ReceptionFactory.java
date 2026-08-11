/**
 * 
 */
package es.dars.sigma.generic.factories;

import es.dars.sigma.generic.interfaces.ReceptionInterface;
import es.dars.sigma.lecrim.interfaces.implement.LecReceptionImpl;
import es.dars.sigma.lecrim.interfaces.implement.LecReceptionOmvImpl;

/**
 * @author fernando.carnero
 *
 */
public class ReceptionFactory {

	/*public static final String ReceptionLec = "ReceptionLec";
	public static final String ReceptionLecOmv = "ReceptionLecOmv";*/

	public static final String ReceptionLec = "lecrim";
	public static final String ReceptionLecOmv = "lecrimOmv";
	
	public ReceptionInterface getMgr(String interfaceType) {
		switch(interfaceType) {
		case ReceptionLec: {
			return new LecReceptionImpl();
		}
		case ReceptionLecOmv:{
			return new LecReceptionOmvImpl();
		}
		default: {
			return null;
		}
		}
	}
}
