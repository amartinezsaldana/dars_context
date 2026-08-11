import { Directive, EventEmitter, HostListener, Output, Input } from '@angular/core';
import { CdkDropList, CdkDragDrop, moveItemInArray } from '@angular/cdk/drag-drop';
import { TableColumn } from '@shared-types';

@Directive({
  selector: '[appDraggableColumns]',
  standalone: true,
  hostDirectives: [
    {
      directive: CdkDropList,
      inputs: ['cdkDropListData: columns', 'cdkDropListOrientation: orientation'],
      outputs: ['cdkDropListDropped: dropped']
    }
  ]
})
export class DraggableColumnsDirective<T = any> {
  // por si quieres sobreescribir, pero por defecto horizontal para columnas
  @Input() orientation: 'horizontal' | 'vertical' = 'horizontal';

  @Output() columnsChange = new EventEmitter<ReadonlyArray<TableColumn<T>>>();

  constructor(private dropList: CdkDropList<TableColumn<T>>) {}

  @HostListener('dropped', ['$event'])
  onDropped(event: CdkDragDrop<TableColumn<T>[]>) {
    const all = (this.dropList.data ?? []) as unknown as TableColumn<T>[];

    // trabajar con índices de solo visibles para que cuadre con los <th> renderizados
    const visible = all.filter(c => c.visible !== false);

    // si no hay visibles o solo hay una, nada que hacer
    if (visible.length < 2) return;

    const fromCol = visible[event.previousIndex];
    const toCol   = visible[event.currentIndex];

    // seguridad por si algo no cuadra
    if (!fromCol || !toCol) return;

    const fromIndex = all.indexOf(fromCol);
    const toIndex   = all.indexOf(toCol);

    if (fromIndex === -1 || toIndex === -1 || fromIndex === toIndex) return;

    moveItemInArray(all, fromIndex, toIndex);
    this.columnsChange.emit([...all]); // emite copia
  }
}
