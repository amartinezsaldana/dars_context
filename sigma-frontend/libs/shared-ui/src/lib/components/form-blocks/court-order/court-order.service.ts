import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { 
    ProvinciasResponse, 
    LocalidadesResponse, 
    JuzgadosResponse, 
    ProcedimientosResponse, 
    OperadorasResponse, 
    MonitorizacionesResponse 
} from '@shared-types';

import { 
  ProvinciasService,
  LocalidadesService, 
  JuzgadosService, 
  ProcedimientosService, 
  OperadorasService, 
  MonitorizacionesService 
} from '@shared-services';


@Injectable({
  providedIn: 'root'
})
export class MandamientoJudicialService {
  constructor(
    private readonly provinciasService: ProvinciasService,
    private readonly localidadesService: LocalidadesService,
    private readonly juzgadosService: JuzgadosService,
    private readonly procedimientosService: ProcedimientosService,
    private readonly operadorasService: OperadorasService,
    private readonly monitorizacionesService: MonitorizacionesService,
  ) {}

  getProvincias(): Observable<ProvinciasResponse> {
    return this.provinciasService.getProvincias();
  }

  getLocalidades(): Observable<LocalidadesResponse> {
    return this.localidadesService.getLocalidades();
  }

  getJuzgados(): Observable<JuzgadosResponse> {
    return this.juzgadosService.getJuzgados();
  }

  getProcedimientos(): Observable<ProcedimientosResponse> {
    return this.procedimientosService.getProcedimientos();
  }

  getOperadoras(): Observable<OperadorasResponse> {
    return this.operadorasService.getOperadoras();
  }

  getMonitorizaciones(): Observable<MonitorizacionesResponse> {
    return this.monitorizacionesService.getMonitorizaciones();
  }
}
  