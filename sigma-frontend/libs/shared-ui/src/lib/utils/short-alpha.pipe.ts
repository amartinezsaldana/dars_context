
/**
 * Sorts an array of objects by the given property in alphabetical order
 *
 * @param array The array of objects to sort
 * @param field The property name to sort by
 * @returns The sorted array
 */

import { Pipe, PipeTransform } from '@angular/core';

@Pipe({ 
  name: 'sortAlpha', 
  standalone: true
})


export class SortAlphaPipe implements PipeTransform {
  transform<T>(array: T[], field?: keyof T): T[] {
    if (!array) return [];

    return [...array].sort((a, b) => {
      // Si hay field → ordenar por esa propiedad
      if (field) {
        const aVal = String(a?.[field] ?? '');
        const bVal = String(b?.[field] ?? '');
        return aVal.localeCompare(bVal);
      }

      // Si NO hay field → asumir que son strings/números
      return String(a ?? '').localeCompare(String(b ?? ''));
    });
  }
}

