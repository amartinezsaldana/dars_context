import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { DataTypeResponse, IDataTypeService } from '@shared-types';


@Injectable({
  providedIn: 'root'
})
export class DataTypesService implements IDataTypeService {
  constructor(private readonly http: HttpClient) {}

  // getDataTypes(): Observable<DataTypeResponse> {
  //   return this.http.get<DataTypeResponse>('assets/mocks/dataTypes_phone.json');
  // }
  getDataTypes(serviceTypeId: number): Observable<DataTypeResponse> {
    const mockMap: Record<number, string> = {
      1: 'assets/mocks/dataTypes-phone.json',
      2: 'assets/mocks/dataTypes-network.json',
      3: 'assets/mocks/dataTypes-email.json',
      9: 'assets/mocks/dataTypes-other.json'
    };

    const mockFile = mockMap[serviceTypeId] ?? 'assets/mocks/dataTypes-phone.json';
    return this.http.get<DataTypeResponse>(mockFile);
  }
}
