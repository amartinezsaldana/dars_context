
import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzGridModule } from 'ng-zorro-antd/grid';
import { NzLayoutModule } from 'ng-zorro-antd/layout';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzRibbonComponent } from 'ng-zorro-antd/badge';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'shell-home',
  standalone: true,
  imports: [CommonModule, NzCardModule, NzGridModule, NzLayoutModule, NzIconModule, NzButtonModule, NzRibbonComponent, RouterModule],
  templateUrl: './home.component.html',
  styleUrl: './home.component.scss'
})
export class HomePageComponent {
  newsList = [
    { 
      title: 'Nueva funcionalidad en la app', 
      date: new Date('2025-09-01'),
      description: 'Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.'},
    { title: 'Actualización de seguridad', date: new Date('2025-09-05'),
      description: 'Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, eaque ipsa quae ab illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo. Nemo enim ipsam voluptatem quia voluptas sit aspernatur aut odit aut fugit, sed quia consequuntur magni dolores eos qui ratione voluptatem sequi nesciunt. Neque porro quisquam est, qui dolorem ipsum quia dolor sit amet, consectetur, adipisci velit, sed quia non numquam eius modi tempora incidunt ut labore et dolore magnam aliquam quaerat voluptatem.',
     },
         { 
      title: 'Nueva funcionalidad en la app', 
      date: new Date('2025-09-01'),
      description: 'Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.'},
    { title: 'Actualización de seguridad', date: new Date('2025-09-05'),
      description: 'Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, eaque ipsa quae ab illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo. Nemo enim ipsam voluptatem quia voluptas sit aspernatur aut odit aut fugit, sed quia consequuntur magni dolores eos qui ratione voluptatem sequi nesciunt. Neque porro quisquam est, qui dolorem ipsum quia dolor sit amet, consectetur, adipisci velit, sed quia non numquam eius modi tempora incidunt ut labore et dolore magnam aliquam quaerat voluptatem.',
     },
  ];

  notifications = [
    { message: 'Se ha creado una Nueva Solicitud de Conservación de Datos', date: new Date(), link: '/data-retention/create' },
    { message: 'Nueva incidencia en Salvaguardas DG_827384789/25', date: new Date(), link: '/safeguards/incident/DG_827384789/25' },
    { message: 'Tienes 3 tareas pendientes', date: new Date() },
    { message: 'Se ha actualizado tu perfil', date: new Date() },
    { message: 'Se ha creado una Nueva Solicitud de Conservación de Datos', date: new Date(Date.now() - 1000 * 60 * 5), link: '/data-retention/create' }, // hace 5 min
    { message: 'Nueva incidencia en Salvaguardas DG_827384789/25', date: new Date(Date.now() - 1000 * 60 * 60), link: '/safeguards/incident/DG_827384789/25' }, // hace 1h
    { message: 'Informe de oficios policiales disponible', date: new Date(Date.now() - 1000 * 60 * 60 * 2), link: '/police-reports/OF_20250901' }, // hace 2h
    { message: 'Se ha cerrado la incidencia DG_827384789/25', date: new Date(Date.now() - 1000 * 60 * 60 * 3) }, // hace 3h
    { message: 'Nueva solicitud de intervención aprobada', date: new Date(), link: '/interventions/view/12345' },
    { message: 'Informe de oficios policiales disponible', date: new Date(), link: '/police-reports/OF_20250901' },
    { message: 'Se ha cerrado la incidencia DG_827384789/25', date: new Date() },
    { message: 'Recordatorio: debes validar la solicitud de conservación', date: new Date(), link: '/data-retention/pending' },
    { message: 'Nuevo comentario en tu intervención', date: new Date(), link: '/interventions/comments/6789' },
    { message: 'Tienes 2 documentos pendientes de firma', date: new Date() },
    { message: 'Se ha generado el informe de salvaguardas DG_827384789/25', date: new Date(), link: '/safeguards/report/DG_827384789/25' },
    { message: 'Se ha recibido una nueva notificación de mandamiento judicial', date: new Date(), link: '/court-orders/mandamiento/20250901' },
    { message: 'Tu perfil ha sido actualizado correctamente', date: new Date() },
    { message: 'Nueva incidencia registrada en la intervención INT_98234', date: new Date(), link: '/interventions/incident/INT_98234' },
  ];

}
