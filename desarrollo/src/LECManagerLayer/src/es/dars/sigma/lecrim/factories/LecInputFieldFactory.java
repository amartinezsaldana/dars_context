package es.dars.sigma.lecrim.factories;

import es.dars.sigma.lecrim.interfaces.RequestConstraintsInterface;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC01Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC02Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC03Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC04Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC05Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC06Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC07Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC08Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC09Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC10Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC11Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC12Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC13Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC14Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC15Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC16Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC17Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC18Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC19Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC20Impl;

public class LecInputFieldFactory {

	// TODO REVISAR IMPLEMENTACIÖN DE CONSTRAINTS
	// ->
	// https://stackoverflow.com/questions/18235877/factory-pattern-dynamic-approach
	// ->
	// https://stackoverflow.com/questions/33466847/make-factory-method-more-dynamic
	// public Map<String, Class<? extends RequestConstraintsInterface>> classMap =
	// new HashMap<String, Class<? extends RequestConstraintsInterface>>();

	/**
	 * Método que devuelve la implementacion de la interfaz
	 * ResponseFileTypeInterface a partir de la extensión del fichero recibido
	 * 
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public RequestConstraintsInterface getImpl(int lecCatalogId) throws Exception {

		// classMap.get(lecCatalogId).newInstance();

		RequestConstraintsInterface reqConstraintIface = null;
		switch (lecCatalogId) {
		case 1:
			reqConstraintIface = new LecConstraintsLC01Impl();
			break;
		case 2:
			reqConstraintIface = new LecConstraintsLC02Impl();
			break;
		case 3:
			reqConstraintIface = new LecConstraintsLC03Impl();
			break;
		case 4:
			reqConstraintIface = new LecConstraintsLC04Impl();
			break;
		case 5:
			reqConstraintIface = new LecConstraintsLC05Impl();
			break;
		case 6:
			reqConstraintIface = new LecConstraintsLC06Impl();
			break;
		case 7:
			reqConstraintIface = new LecConstraintsLC07Impl();
			break;
		case 8:
			reqConstraintIface = new LecConstraintsLC08Impl();
			break;
		case 9:
			reqConstraintIface = new LecConstraintsLC09Impl();
			break;
		case 10:
			reqConstraintIface = new LecConstraintsLC10Impl();
			break;
		case 11:
			reqConstraintIface = new LecConstraintsLC11Impl();
			break;
		case 12:
			reqConstraintIface = new LecConstraintsLC12Impl();
			break;
		case 13:
			reqConstraintIface = new LecConstraintsLC13Impl();
			break;
		case 14:
			reqConstraintIface = new LecConstraintsLC14Impl();
			break;
		case 15:
			reqConstraintIface = new LecConstraintsLC15Impl();
			break;
		case 16:
			reqConstraintIface = new LecConstraintsLC16Impl();
			break;
		case 17:
			reqConstraintIface = new LecConstraintsLC17Impl();
			break;
		case 18:
			reqConstraintIface = new LecConstraintsLC18Impl();
			break;
		case 19:
			reqConstraintIface = new LecConstraintsLC19Impl();
			break;
		case 20:
			reqConstraintIface = new LecConstraintsLC20Impl();
			break;
		default:
			throw new Exception("Error al cargar la interfaz de request constraint, el inputFieldId no es válido");
		}
		return reqConstraintIface;
	}
}
