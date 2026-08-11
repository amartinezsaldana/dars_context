import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { PrioritiesResponse, IPrioritiesService } from '@shared-types';


@Injectable({
  providedIn: 'root'
})
export class PrioritiesService implements IPrioritiesService {
  constructor(private http: HttpClient) {}

  getPriorities(): Observable<PrioritiesResponse> {
    return this.http.get<PrioritiesResponse>('assets/mocks/priorities.json');
  }
}
