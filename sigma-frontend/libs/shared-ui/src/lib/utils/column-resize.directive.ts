import {
  Directive,
  ElementRef,
  OnDestroy,
  OnInit,
  Renderer2,
  NgZone,
  Input,
} from '@angular/core';
import { Subject, fromEvent, takeUntil } from 'rxjs';

@Directive({
  standalone: true,
  selector: '[appColumnResize]',
})
export class ColumnResizeDirective implements OnInit, OnDestroy {
  @Input() resizableTable: HTMLElement | null = null;
  @Input() sticky = false;
  @Input() minWidth = 50;

  private isResizing = false;
  private startX!: number;
  private startWidth!: number;
  private readonly column: HTMLElement;
  private table: HTMLElement | null = null;
  private resizer!: HTMLElement;
  private readonly destroy$ = new Subject<void>();

  constructor(
    private readonly el: ElementRef,
    private readonly renderer: Renderer2,
    private readonly zone: NgZone
  ) {
    this.column = this.el.nativeElement;
  }

  ngOnInit() {
    // Detecta si la columna es sticky
    if (this.sticky) return; // ignorar resizer

    Promise.resolve().then(() => {
      this.table = this.resizableTable || this.findParentTable(this.column);
      
      if (!this.table) {
        console.error('Parent table not found for column:', this.column);
        return;
      }
      
      this.createResizer();
      this.initializeResizeListener();
    });
  }


  private createResizer() {
    this.resizer = this.renderer.createElement('div');
    this.renderer.addClass(this.resizer, 'column-resizer');
    this.renderer.setStyle(this.resizer, 'position', 'absolute');
    this.renderer.setStyle(this.resizer, 'right', '0');
    this.renderer.setStyle(this.resizer, 'top', '0');
    this.renderer.setStyle(this.resizer, 'height', '100%');
    this.renderer.setStyle(this.resizer, 'width', '5px');
    this.renderer.setStyle(this.resizer, 'cursor', 'col-resize');
    this.renderer.appendChild(this.column, this.resizer);
  }

  private initializeResizeListener() {
    this.zone.runOutsideAngular(() => {
      fromEvent(this.resizer, 'mousedown')
        .pipe(takeUntil(this.destroy$))
        .subscribe((e: Event) => this.onMouseDown(e as MouseEvent));

      fromEvent(document, 'mousemove')
        .pipe(takeUntil(this.destroy$))
        .subscribe((e: Event) => this.onMouseMove(e as MouseEvent));

      fromEvent(document, 'mouseup')
        .pipe(takeUntil(this.destroy$))
        .subscribe(() => this.onMouseUp());
    });
  }

  private onMouseDown(e: MouseEvent) {
    e.preventDefault();
    this.isResizing = true;
    this.startX = e.pageX;
    this.startWidth = this.column.offsetWidth;
    this.renderer.addClass(this.column, 'resizing');
    if (this.table) {
      this.renderer.addClass(this.table, 'resizing');
    }
  }

  private onMouseMove(e: MouseEvent) {
    if (!this.isResizing) return;

    // Calcular el nuevo ancho
    let width = this.startWidth + (e.pageX - this.startX);
    
    // Aplicar el ancho mínimo
    width = Math.max(width, this.minWidth);

    // aplicar al <th>
    this.renderer.setStyle(this.column, 'width', `${width}px`);

    if (this.table) {
      // índice de la columna dentro del thead
      const index = Array.from(this.column.parentElement!.children).indexOf(this.column);

      // actualizar col en el thead
      const headCols = this.table.querySelectorAll('col');
      if (headCols && headCols[index]) {
        this.renderer.setStyle(headCols[index], 'width', `${width}px`);
      }

      // buscar el "otro" table del body
      const bodyTable = this.table
        .closest('.ant-table-container')
        ?.querySelector('.ant-table-body table');

      if (bodyTable) {
        const bodyCols = bodyTable.querySelectorAll('col');
        if (bodyCols && bodyCols[index]) {
          this.renderer.setStyle(bodyCols[index], 'width', `${width}px`);
        }
      }
    }
  }

  private onMouseUp() {
    if (!this.isResizing) return;
    this.isResizing = false;
    this.renderer.removeClass(this.column, 'resizing');
    if (this.table) {
      this.renderer.removeClass(this.table, 'resizing');
    }
  }

  private findParentTable(element: HTMLElement): HTMLElement | null {
    // Primero intentamos encontrar el contenedor de la tabla
    const tableContainer = element.closest('.ant-table-container');
    
    if (tableContainer) {
      // Si encontramos el contenedor, buscamos la tabla del header
      const headerTable = tableContainer.querySelector('.ant-table-header table');
      if (headerTable) {
        return headerTable as HTMLElement;
      }
    }

    // Si no encontramos la estructura de ng-zorro, buscamos una tabla normal
    let current: HTMLElement | null = element;
    while (current) {
      if (current.tagName === 'TABLE') {
        return current;
      }
      current = current.parentElement;
    }
    
    return null;
  }

  ngOnDestroy() {
    this.destroy$.next();
    this.destroy$.complete();
  }
}
