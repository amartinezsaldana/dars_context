/**
 * Copyright 2013 Ministerio de Industria, Energía y Turismo
 *
 * Este fichero es parte de "Componentes de Firma XAdES 1.1.7".
 *
 * Licencia con arreglo a la EUPL, Versión 1.1 o –en cuanto sean aprobadas por la Comisión Europea– versiones posteriores de la EUPL (la Licencia);
 * Solo podrá usarse esta obra si se respeta la Licencia.
 *
 * Puede obtenerse una copia de la Licencia en:
 *
 * http://joinup.ec.europa.eu/software/page/eupl/licence-eupl
 *
 * Salvo cuando lo exija la legislación aplicable o se acuerde por escrito, el programa distribuido con arreglo a la Licencia se distribuye «TAL CUAL»,
 * SIN GARANTÍAS NI CONDICIONES DE NINGÚN TIPO, ni expresas ni implícitas.
 * Véase la Licencia en el idioma concreto que rige los permisos y limitaciones que establece la Licencia.
 */
package es.mityc.firmaJava;

import static org.junit.Assert.assertTrue;
import junit.framework.JUnit4TestAdapter;

import org.junit.Test;

/**
 * <p>Batería de test para validar policies.</p>
 * <p>Se validan las siguientes policies:
 * <ul>
 *   <li>Factura Electrónica v3.0</li>
 * </ul></p>
 */
public class TestValidaPolicy extends ValidationBase {

	/** Factura electrónica de tipo Facturae v3.0 válida. */
	private static final String RES_FACTURAE_30 = "/FacturaE/factura_ejemplo_32v2.xsig";

	/**
	 * <p>Comprueba que una factura v3.0 es validad correctamente.</p>
	 */
	@Test public final void validaFacturaE30() {			
		assertTrue("Firma de FacturaE v3.0 no validada", validateStream(loadRes(RES_FACTURAE_30), null, null));
	}

	/**
	 * <p>Suite para lanzar los tests de factuirae 3.0.</p>
	 * @return Suite de facturae 3.0
	 */
	public static junit.framework.Test suite() {
		return new JUnit4TestAdapter(TestValidaPolicy.class);
	}

}
