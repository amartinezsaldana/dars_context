import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { TableDataResponse, ITableDataService } from '@shared-types';


@Injectable({
  providedIn: 'root'
})
export class TableDataService implements ITableDataService {
  constructor(private http: HttpClient) {}

  getTableData(): Observable<TableDataResponse> {
    return this.http.get<TableDataResponse>('assets/mocks/tableData.json');
  }
}

