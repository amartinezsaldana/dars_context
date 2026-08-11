import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { delay, Observable, of } from 'rxjs';
import { DataRetention, DataRetentionResponse, IDataRetentionService } from '@shared-types';

@Injectable({
  providedIn: 'root'
})
export class DataRetentionService implements IDataRetentionService {
  constructor(private readonly http: HttpClient) {}

  getDataRetentions(): Observable<DataRetentionResponse> {
    // Cambia esta URL según tu endpoint real o mock
    return this.http.get<DataRetentionResponse>('assets/mocks/data-retention.json');
  }

  getDataRetentionDetail(id: string): Observable<DataRetention> {
    // Simulación de datos que devolvería el backend
    const mock: DataRetention = {
      REQUEST_NUMBER: "DGPA3_DGS_R1A01_000001_25",
      NIV: "A/12345/25",
      PRIORITY_DESC: "Normal",
      IN_FIELD_TYPE_SHOW: "Teléfono Fijo",
      PROCEDURE_NUMBER: "20109/2025",
      CATALOGUE_REQUEST_SHOW: "1A01 Titular por bucle telefónico y rango de fechas",
      REQUEST_STATUS_ID: "", // en el raw está vacío
      WARRANT_DOCUMENT_DATE: "20250806020000+0200",
      START_HOUR: "20240902000000+0200",
      END_HOUR: "20241002235900+0200",
      IS_DELETED: 0,
      CSP_SHOW: "DIGI MOVIL",
      WARRANT_PK_ID: 17542,
      DILIG_PREV_ID: 3079,
      END_DATE: "20241002235900+0200",
      RD_HEADER_ID: "0.1",
      ADDITIONAL_ATTACHMENT_ID: 408,
      SUBGRUPO: "",
      ESPECIALIDAD: "",
      PRIORITY_ID: 1,
      WARRANT_ROOT_ID: 0,
      DATA_HEADER_ID: 70254,
      REQUEST_STATUS_NAME: "",
      CSP_HOST_ALIAS: "TME",
      DOWNLOAD_STATUS_SHOW: "No existen archivos para descargar",
      COD_GRUPO: "OU=Grupo2,OU=AI,OU=RootCNP,DC=dars,DC=es",
      IN_FIELD_TYPE_ID: 1,
      CSP_ALIAS: "DGS",
      REQ_RSP_DATA_TYPE_ID: 1,
      FLOW_STATE_SHOW: "Borrador",
      REJECTION_CAUSE: "",
      CREATION_DATE: "20250901133137+0200",
      WARRANT_CREATION_DATE: "20250901133137+0200",
      QTIP: "<b>Numero:</b> 123456789",
      FLOW_STATE_ID: 0,
      MODIFICATION_DATE: "",
      ORGANIZACION: "",
      SENT_REQUEST_PK_ID: 70235,
      CR_ID: 1,
      DOWNLOAD_STATUS_ID: 1,
      GRUPO: "Grupo2",
      COMMENTS: "documento",
      COMMENTS_TO_ADMIN: "",
      CSP_SILC_ID: -1,
      WARRANT_ID_XML: "DGPA3_25_0000067",
      BEFORE_REQUEST_ID: "DGPA3_DGS_S1A01_000001_25",
      SENT_REQUEST_ID: 8192,
      ORIGINAL_WARRANT_DATE: "",
      CSP_ID: 29,
      DELIVERY_POINT_HIB: "",
      DELIVERY_POINT_HIA: "",
      READABLE_COD_GRUPO: "Grupo2",
      REQUEST_STATUS_SHOW: "",
      WARRANT_ATTACHMENT_ID: 17700,
      FILENAME: "",
      RDHI_STATE: 3,
      CSP_STANDARD: 0,
      IN_FIELD_TYPE_VALUE: "Bucle Telefónico",
      EQUIPO: "Grupo2",
      EDITING_USER_NAME: "",
      START_DATE: "20240902000000+0200",
      USER_NAME: "AIadmin41",
      NUM_REF_INTERNA: "DGPA3_25_0000067",
      UNIDAD: "Grupo2",
      INPUT_FIELD_VALUE: "123456789",
      CR_PREALTA: "Titular",
      HI_STATE_SHOW: "Enviado al Administrador",
      INPUT_FIELD_ID: 72434,
      FILEPATH: "",
      INCIDENCE_COUNT: 0
    };
    return of(mock).pipe(delay(500));
  }
}
