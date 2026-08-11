import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { delay, map, Observable, of } from 'rxjs';
import { PetitionHistory } from '@shared-types';


@Injectable({ 
    providedIn: 'root' 
})
export class PetitionHistoryService {
  constructor(
    private readonly http: HttpClient
  ) {}

//   getPetitionHistory(requestNumber: string): Observable<PetitionHistory[]> {
//     return this.http
//       .post<any>(
//         `https://172.23.5.121/RdhiControlModule/LoadHistoricalFlowState?request_number=${requestNumber}`,
//         {}
//       )
//       .pipe(
//         map((res) => {
//           if (res.success && res.parametros?.length) {
//             const raw = res.parametros.find((p: any) => p.clave === 'historicalJson')?.valor;

//             if (raw) {
//               const jsonString = `[${raw}]`;
//               return JSON.parse(jsonString) as PetitionHistory[];
//             }
//           }
//           return [];
//         })
//       );
//   }

    getPetitionHistory(requestNumber: string): Observable<PetitionHistory[]> {
        const mock: PetitionHistory[] = [
            {
                requestNumber,
                usuario: 'AIadmin41',
                estado: 'Solicitud enviada al Administrador',
                nombreFichero: '',
                fechaModEstado: '20250728153013+0200',
            },
            {
                requestNumber,
                usuario: 'AIadmin41',
                estado: 'Solicitud confirmada',
                nombreFichero: `${requestNumber}_20250728153010_rqmsg.xml`,
                fechaModEstado: '20250819120332+0200',
            }
        ];

        // devolvemos el mock simulando un retardo de red
        return of(mock).pipe(delay(1000));
    }
}
