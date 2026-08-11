import { Pipe, PipeTransform } from '@angular/core';

@Pipe({ 
  name: 'customDate',
  standalone: true })

export class CustomDatePipe implements PipeTransform {
  transform(value: string, format: string = 'short'): string | null {
    if (!value) return null;

    const year = value.substring(0, 4);
    const month = value.substring(4, 6);
    const day = value.substring(6, 8);
    const hour = value.substring(8, 10);
    const minute = value.substring(10, 12);
    const second = value.substring(12, 14);
    const offset = value.substring(14); // +0200

    const formattedOffset = offset.slice(0, 3) + ':' + offset.slice(3);
    const iso = `${year}-${month}-${day}T${hour}:${minute}:${second}${formattedOffset}`;

    return new Date(iso).toLocaleString();
  }
}
