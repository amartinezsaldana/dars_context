package messageTypes;

import java.io.Serializable;

/**
 * Esta clase representa el cuerpo del mensaje para las colas de SFI
 * 
 * payloadId: 		id numerico del elemento que se envia (mandamiento, peticion...)
 * moduleId: 		id numerico del modulo que encia el mensaje
 * processType:		id numerico del proceso que indicara en que cola debe publicarse el mensaje (envio, firma...)
 * 
 * @author IYD-AQC
 *
 */

public class SFIMessage implements Serializable {

		private int payloadId;
		private int moduleId;
		private int processType;
		
		
		public SFIMessage(int payloadId, int moduleId, int processType) {
			this.payloadId = payloadId;
			this.moduleId = moduleId;
			this.processType = processType;
		}


		public int getPayloadId() {
			return payloadId;
		}


		public void setPayloadId(int payloadId) {
			this.payloadId = payloadId;
		}


		public int getModuleId() {
			return moduleId;
		}


		public void setModuleId(int moduleId) {
			this.moduleId = moduleId;
		}


		public int getProcessType() {
			return processType;
		}


		public void setProcessType(int processType) {
			this.processType = processType;
		}
		
		
}
