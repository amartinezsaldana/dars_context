import { Component, Input, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzTableModule } from 'ng-zorro-antd/table';
import { NzCheckboxModule } from 'ng-zorro-antd/checkbox';
import { RequestsCatalogueService } from '@shared-services';
import { RequestCatalogue } from '@shared-types';
import { FormsModule } from '@angular/forms';
import { NzButtonModule } from 'ng-zorro-antd/button';

@Component({
  selector: 'ui-fb-requests-catalogue',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    NzButtonModule,
    NzCardModule,
    NzTableModule,
    NzCheckboxModule
  ],
  templateUrl: './requests-catalogue.component.html',
  styleUrls: ['./requests-catalogue.component.scss'],
})
export class RequestsCatalogueComponent implements OnInit {
  @Input() title: string = 'Catálogo de Peticiones HIA';
  @Input() showTitle: boolean = true;
  dataSet: (RequestCatalogue & { checked?: boolean })[] = [];
  selectedRequests: RequestCatalogue[] = [];

  constructor(private readonly requestsCatalogueServices: RequestsCatalogueService) { }

  ngOnInit(): void {
    this.loadData();
  }

  loadData() {
    this.requestsCatalogueServices.getRequestsCatalogue().subscribe(response => {

      this.dataSet = response.registros.map(r => ({ ...r, checked: false }));
    });
  }

  onSelectChange(item: RequestCatalogue & { checked?: boolean }) {
    if (item.checked) {
      this.selectedRequests.push(item);
    } else {
      this.selectedRequests = this.selectedRequests.filter(r => r.CATALOGUE_REQUEST_ID !== item.CATALOGUE_REQUEST_ID);
    }
  }

  sortByCatalogueRequestShow = (a: RequestCatalogue, b: RequestCatalogue) => 
    a.CATALOGUE_REQUEST_SHOW.localeCompare(b.CATALOGUE_REQUEST_SHOW);

  onAdd() {
    console.log('Seleccionados:', this.selectedRequests);
  }
}
