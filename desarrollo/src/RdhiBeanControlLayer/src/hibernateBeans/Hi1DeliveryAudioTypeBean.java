// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1DeliveryAudioTypeBean {

	private int HI1_DELIVERY_AUDIO_TYPE_ID;
	private String HI1_DELIVERY_AUDIO_TYPE_SHOW;
	private String HI1_DELIVERY_AUDIO_TYPE_DESC;

	public Hi1DeliveryAudioTypeBean() {
	}

	public Hi1DeliveryAudioTypeBean(int HI1_DELIVERY_AUDIO_TYPE_ID,
			String HI1_DELIVERY_AUDIO_TYPE_SHOW) {
		this.HI1_DELIVERY_AUDIO_TYPE_ID = HI1_DELIVERY_AUDIO_TYPE_ID;
		this.HI1_DELIVERY_AUDIO_TYPE_SHOW = HI1_DELIVERY_AUDIO_TYPE_SHOW;
	}

	public Hi1DeliveryAudioTypeBean(int HI1_DELIVERY_AUDIO_TYPE_ID,
			String HI1_DELIVERY_AUDIO_TYPE_SHOW,
			String HI1_DELIVERY_AUDIO_TYPE_DESC) {
		this.HI1_DELIVERY_AUDIO_TYPE_ID = HI1_DELIVERY_AUDIO_TYPE_ID;
		this.HI1_DELIVERY_AUDIO_TYPE_SHOW = HI1_DELIVERY_AUDIO_TYPE_SHOW;
		this.HI1_DELIVERY_AUDIO_TYPE_DESC = HI1_DELIVERY_AUDIO_TYPE_DESC;
	}

	public int getHI1_DELIVERY_AUDIO_TYPE_ID() {
		return HI1_DELIVERY_AUDIO_TYPE_ID;

	}

	public void setHI1_DELIVERY_AUDIO_TYPE_ID(int HI1_DELIVERY_AUDIO_TYPE_ID) {
		this.HI1_DELIVERY_AUDIO_TYPE_ID = HI1_DELIVERY_AUDIO_TYPE_ID;
	}

	public String getHI1_DELIVERY_AUDIO_TYPE_SHOW() {
		return Utiles.esNulo(HI1_DELIVERY_AUDIO_TYPE_SHOW);

	}

	public void setHI1_DELIVERY_AUDIO_TYPE_SHOW(
			String HI1_DELIVERY_AUDIO_TYPE_SHOW) {
		this.HI1_DELIVERY_AUDIO_TYPE_SHOW = HI1_DELIVERY_AUDIO_TYPE_SHOW;
	}

	public String getHI1_DELIVERY_AUDIO_TYPE_DESC() {
		return Utiles.esNulo(HI1_DELIVERY_AUDIO_TYPE_DESC);

	}

	public void setHI1_DELIVERY_AUDIO_TYPE_DESC(
			String HI1_DELIVERY_AUDIO_TYPE_DESC) {
		this.HI1_DELIVERY_AUDIO_TYPE_DESC = HI1_DELIVERY_AUDIO_TYPE_DESC;
	}

	public boolean compare(Hi1DeliveryAudioTypeBean Object) throws Exception {
		if (this.getHI1_DELIVERY_AUDIO_TYPE_ID() != Object
				.getHI1_DELIVERY_AUDIO_TYPE_ID()) {
			return false;
		}
		if (!this.getHI1_DELIVERY_AUDIO_TYPE_SHOW().equals(
				Object.getHI1_DELIVERY_AUDIO_TYPE_SHOW())) {
			return false;
		}
		if (!this.getHI1_DELIVERY_AUDIO_TYPE_DESC().equals(
				Object.getHI1_DELIVERY_AUDIO_TYPE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HI1_DELIVERY_AUDIO_TYPE_ID = Utiles.getParameterInt(req,
					"HI1_DELIVERY_AUDIO_TYPE_ID" + Utiles.esNulo(sufix), 0);
			HI1_DELIVERY_AUDIO_TYPE_SHOW = Utiles.getParameter(req,
					"HI1_DELIVERY_AUDIO_TYPE_SHOW" + Utiles.esNulo(sufix));
			HI1_DELIVERY_AUDIO_TYPE_DESC = Utiles.getParameter(req,
					"HI1_DELIVERY_AUDIO_TYPE_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
