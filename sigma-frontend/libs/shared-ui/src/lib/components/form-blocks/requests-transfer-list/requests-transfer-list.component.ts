import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzTransferModule, TransferChange } from 'ng-zorro-antd/transfer';
import { RequestsCatalogueService } from '@shared-services';
import { NzButtonModule } from 'ng-zorro-antd/button';


@Component({
  selector: 'ui-fb-requests-transfer-list',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    NzButtonModule,
    NzCardModule,
    NzTransferModule
  ],
  templateUrl: './requests-transfer-list.component.html',
  styleUrls: ['./requests-transfer-list.component.scss'],
})
export class RequestsTransferListComponent implements OnInit {
  dataSource: any[] = [];
  selectedKeys: string[] = [];
  title: string = 'Catálogo de Peticiones HIA';
  showTitle: boolean = true;

  constructor(private readonly requestsCatalogueService: RequestsCatalogueService) {}

  ngOnInit(): void {
    this.loadData();
  }

  loadData() {
    this.requestsCatalogueService.getRequestsCatalogue().subscribe(response => {
      // Transformamos los datos al formato que NzTransfer espera
      this.dataSource = response.registros.map(r => ({
        key: r.CATALOGUE_REQUEST_ID.toString(),
        title: r.CATALOGUE_REQUEST_SHOW,
        direction: 'left'
      }));
    });
  }

  handleChange(event: TransferChange): void {
    // selectedKeys son los keys de la lista de la derecha
    this.selectedKeys = [...this.selectedKeys, event.to];
  }
}
