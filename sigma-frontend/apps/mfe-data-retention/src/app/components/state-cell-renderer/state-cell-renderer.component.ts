import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ICellRendererAngularComp } from 'ag-grid-angular';
import { ICellRendererParams } from 'ag-grid-community';
import { IconProp } from '@fortawesome/fontawesome-svg-core';
import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { FontAwesomeIconsModule } from '@shared-ui';
import { NzTooltipDirective, NzToolTipModule } from 'ng-zorro-antd/tooltip';
import { NzIconModule } from 'ng-zorro-antd/icon';

@Component({
  selector: 'data-retention-state-cell-renderer',
  standalone: true,
  imports: [
    CommonModule,
    NzIconModule, 
    NzToolTipModule,
    NzTooltipDirective,
    FontAwesomeModule,
    FontAwesomeIconsModule
  ],
  templateUrl: './state-cell-renderer.component.html',
  styleUrl: './state-cell-renderer.component.scss',
})

export class StateCellRendererComponent implements ICellRendererAngularComp {
  icon!: IconProp;
  cssClass = '';
  tooltip: string | null = null;

  stateIcons: Record<string, Record<number, { icon: string, class: string }>> = {
    RDHI_STATE: {
      1: { icon: 'user', class: 'state__success' },
      2: { icon: 'check-circle', class: 'state__success' },
      3: { icon: 'user-gear', class: 'state__success' },
      4: { icon: 'user-check', class: 'state__info' },
      5: { icon: 'check', class: 'state__success' },
      6: { icon: 'warning', class: 'state__error' },
      7: { icon: 'share', class: 'state__success' },
    },
    FLOW_STATE_ID: {
      0: { icon: 'pencil', class: 'state__warning' },
      1: { icon: 'share', class: 'state__success' },
      2: { icon: 'download', class: 'state__success' },
      3: { icon: 'circle-xmark', class: 'state__success' },
      4: { icon: 'circle-question', class: 'state__success' },
      5: { icon: 'lock', class: 'state__default' },
      6: { icon: 'file-circle-check', class: 'state__success' },
      7: { icon: 'file-circle-xmark', class: 'state__success' },
      8: { icon: 'file-circle-plus', class: 'state__success' },
      9: { icon: 'file-circle-minus', class: 'state__success' },
      10: { icon: 'file-circle-exclamation', class: 'state__success' },
      11: { icon: 'file-download', class: 'state__success' },
      12: { icon: 'file-export', class: 'state__default' },
    },
    DOWNLOAD_STATUS_ID: {
      1: { icon: 'minus', class: 'state__default' },
      2: { icon: 'download', class: 'state__error' },
      3: { icon: 'file-exclamation', class: 'state__success' },
      4: { icon: 'file', class: 'state__success' },
    }
  };

  agInit(params: ICellRendererParams & { context?: any }): void {
    const value = params.value;
    const columnKey = params.colDef?.field!;

    this.icon = this.getStateIcon(columnKey, value);
    this.cssClass = this.getStateClass(columnKey, value);
    this.tooltip = params.data[params.colDef?.tooltipField as string] ?? null;
  }

  refresh(): boolean {
    return false;
  }

  getStateIcon(columnKey: string, value: number): IconProp {
    return this.stateIcons[columnKey]?.[value]?.icon as IconProp;
  }

  getStateClass(columnKey: string, value: number): string {
    return this.stateIcons[columnKey]?.[value]?.class || '';
  }
}
