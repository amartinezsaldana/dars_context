import { Injectable } from '@angular/core';
import { NzModalRef, NzModalService } from 'ng-zorro-antd/modal';
import { DataRetention } from '@shared-types';
import { PetitionHistoricComponent } from '@shared-ui';
import { DataRetentionViewComponent } from '../pages/data-retention-view/data-retention-view.component';
import { DataRetentionCreateComponent } from '../pages/data-retention-create/data-retention-create.component';
import { DataRetentionEditComponent } from '../pages/data-retention-edit/data-retention-edit.component';

@Injectable({ providedIn: 'root' })
export class DataRetentionHelperService {

  constructor(

  ) {}

  applyFilter(allData: DataRetention[], status: string): DataRetention[] {
    if (status === 'all') {
      return [...allData];
    }
    return allData.filter(row => {
      switch (status) {
        case 'draft':     return row.RDHI_STATE === 1;
        case 'closed':    return row.RDHI_STATE === 2;
        case 'pending':   return row.RDHI_STATE === 3 || row.RDHI_STATE === 4;  
        case 'processed': return row.RDHI_STATE === 5;
        case 'rejected':  return row.RDHI_STATE === 6;
        case 'active':    return row.RDHI_STATE === 7;
        default: return true;
      }
    });
  }
  openDetail(modal: NzModalService, row: DataRetention) {
    modal.create({
      nzTitle: '<b>Detalle de la petición ' + row.REQUEST_NUMBER + '</b>',
      nzContent: DataRetentionViewComponent,
      nzData: {
        dataRetention: row,
      },
      nzWidth: '60vw',
      nzFooter: [
        {
          label: 'Cancelar',
          type: 'default',
          onClick: () => modal.closeAll(),
        },
        {
          label: 'Aceptar',
          type: 'primary',
          danger: false,
        },
      ],
      nzCentered: true,
      nzDraggable: true,
      nzBodyStyle: { maxHeight: '80vh', height: 'auto', overflow: 'auto', padding: '0' },
    });
  }
  openHistoric(modal: NzModalService, row: DataRetention): void {
    modal.create({
      nzTitle: '<b>Histórico de la petición ' + row.REQUEST_NUMBER + '</b>',
      nzContent: PetitionHistoricComponent,
      nzData: {},
      nzWidth: '60vw',
      nzCentered: true,
      nzDraggable: true,
      nzFooter: null,
      nzBodyStyle: { maxHeight: '80vh', overflow: 'auto', padding: '0' }
    });
  }

  openCreate(modal: NzModalService): void {
    modal.create({
      nzTitle: 'Nueva Solicitud de Conservación de Datos',
      nzContent: DataRetentionCreateComponent,
      nzData: { showHeader: false, showFooter: true },
      nzFooter: [
        { label: 'Validar datos', type: 'primary' },
        { label: 'Enviar solicitudes', type: 'primary' },
        { label: 'Cancelar', type: 'default', onClick: () => modal.closeAll() }
      ],
      nzWidth: '60%',
      nzCentered: true,
      nzDraggable: true,
      nzBodyStyle: { maxHeight: '80vh', overflow: 'auto', padding: '0' }
    });
  }

  openEdit(modal: NzModalService, row: DataRetention): void {
    let modalRef: NzModalRef;
    modalRef = modal.create({
      nzTitle: '<b>Detalle de la petición ' + row.REQUEST_NUMBER + '</b>',
      nzContent: DataRetentionEditComponent,
      nzData: { dataRetention: row, isEditable: false },
      nzWidth: '60vw',
      nzFooter: [
        { 
          label: 'Nueva incidencia', 
          type: 'default', 
          onClick: () => {
            modalRef.afterClose.subscribe(() => this.openNewIncident(modal, row));
            modalRef.close(); // cerrar este modal
          }
        },
        { label: 'Confirmar petición', type: 'primary' },
        { label: 'Rechazar petición', type: 'primary' }
      ],
      nzCentered: true,
      nzDraggable: true,
      nzBodyStyle: { maxHeight: '70vh', height: '70vh', overflow: 'auto', padding: '0' }
    });
  }

  // Nuevo método para abrir el modal de incidencias
  openNewIncident(modal: NzModalService, row: DataRetention) {
    modal.closeAll(); // cerramos el modal actual

    // import dinámico del MFE de incidencias
    import('incidents-management/Routes')
      .then(m => m.getRemoteComponents())
      .then(remote => {
        modal.create({
          nzTitle: `Nueva incidencia ${row.REQUEST_NUMBER}`,
          nzContent: remote.IncidentsEditComponent,
          nzData: { dataRetention: row, isEditable: false,   footerButtons: [
      { label: 'Cancelar', type: 'default', onClick: () => modal.closeAll() },
      { label: 'Guardar', type: 'primary' }
    ] },
          nzWidth: '60%',
          nzFooter: [
            { label: 'Crear incidencia', type: 'primary' },
            { label: 'Cancelar', type: 'default' }
          ],
          nzCentered: true,
          nzDraggable: true,
          nzBodyStyle: { maxHeight: '70vh', height: '70vh', overflow: 'auto', padding: '0' }
        });
      });
  }
}
