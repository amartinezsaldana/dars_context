import { ComponentFixture, TestBed } from '@angular/core/testing';
import { RequestsTransferListComponent } from './requests-transfer-list.component';

describe('RequestsTransferListComponent', () => {
  let component: RequestsTransferListComponent;
  let fixture: ComponentFixture<RequestsTransferListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RequestsTransferListComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(RequestsTransferListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
