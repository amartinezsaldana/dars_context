// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InputFieldCoordinatesBean {

	private int INPUT_FIELD_COORD_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String LATITUDE;
	private String LONGITUDE;
	private String MAP_DATUM;
	private String AZIMUTH;

	public InputFieldCoordinatesBean() {
	}

	public InputFieldCoordinatesBean(int INPUT_FIELD_COORD_ID,
			int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldCoordinatesBean(int INPUT_FIELD_COORD_ID,
			int INPUT_FIELD_TYPE_ID, String LATITUDE, String LONGITUDE,
			String MAP_DATUM, String AZIMUTH) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.LATITUDE = LATITUDE;
		this.LONGITUDE = LONGITUDE;
		this.MAP_DATUM = MAP_DATUM;
		this.AZIMUTH = AZIMUTH;
	}

	public int getINPUT_FIELD_COORD_ID() {
		return INPUT_FIELD_COORD_ID;

	}

	public void setINPUT_FIELD_COORD_ID(int INPUT_FIELD_COORD_ID) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getLATITUDE() {
		return Utiles.esNulo(LATITUDE);

	}

	public void setLATITUDE(String LATITUDE) {
		this.LATITUDE = LATITUDE;
	}

	public String getLONGITUDE() {
		return Utiles.esNulo(LONGITUDE);

	}

	public void setLONGITUDE(String LONGITUDE) {
		this.LONGITUDE = LONGITUDE;
	}

	public String getMAP_DATUM() {
		return Utiles.esNulo(MAP_DATUM);

	}

	public void setMAP_DATUM(String MAP_DATUM) {
		this.MAP_DATUM = MAP_DATUM;
	}

	public String getAZIMUTH() {
		return Utiles.esNulo(AZIMUTH);

	}

	public void setAZIMUTH(String AZIMUTH) {
		this.AZIMUTH = AZIMUTH;
	}

	public boolean compare(InputFieldCoordinatesBean Object) throws Exception {
		if (this.getINPUT_FIELD_COORD_ID() != Object.getINPUT_FIELD_COORD_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getLATITUDE().equals(Object.getLATITUDE())) {
			return false;
		}
		if (!this.getLONGITUDE().equals(Object.getLONGITUDE())) {
			return false;
		}
		if (!this.getMAP_DATUM().equals(Object.getMAP_DATUM())) {
			return false;
		}
		if (!this.getAZIMUTH().equals(Object.getAZIMUTH())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INPUT_FIELD_COORD_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_COORD_ID" + Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			LATITUDE = Utiles.getParameter(req,
					"LATITUDE" + Utiles.esNulo(sufix));
			LONGITUDE = Utiles.getParameter(req,
					"LONGITUDE" + Utiles.esNulo(sufix));
			MAP_DATUM = Utiles.getParameter(req,
					"MAP_DATUM" + Utiles.esNulo(sufix));
			AZIMUTH = Utiles
					.getParameter(req, "AZIMUTH" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
