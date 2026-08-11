package managers.PreAlta.excel;

import java.io.Serializable;

/**
 * Esta clase representa el cuerpo del mensaje para las colas de SFI
 * 
 * excelId: 		id numerico del excel a procesar
 * inputTypeId: 	id numerico del tipo de dato aportado al que esta asociado el excel
 * catalogueId:		id numerico de la peticion del catalogo
 * 
 * @author IYD-FCG
 *
 */

public class ExcelMessage implements Serializable {

		private int excelId;
		private int inputTypeId;
		private int crId;
		
		public ExcelMessage(int excelId, int inputTypeId, int crId) {
			this.excelId = excelId;
			this.inputTypeId = inputTypeId;
			this.crId = crId;
		}

		public int getExcelId() {
			return excelId;
		}

		public void setExcelId(int excelId) {
			this.excelId = excelId;
		}

		public int getInputTypeId() {
			return inputTypeId;
		}

		public void setInputTypeId(int inputTypeId) {
			this.inputTypeId = inputTypeId;
		}

		public int getCrId() {
			return crId;
		}

		public void setCrId(int crId) {
			this.crId = crId;
		}

}
