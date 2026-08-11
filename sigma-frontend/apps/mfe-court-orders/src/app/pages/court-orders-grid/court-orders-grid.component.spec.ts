import { ComponentFixture, TestBed } from '@angular/core/testing';
import { CourtOrdersGridComponent } from './court-orders-grid.component';

describe('CourtOrdersGridComponent', () => {
  let component: CourtOrdersGridComponent;
  let fixture: ComponentFixture<CourtOrdersGridComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CourtOrdersGridComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(CourtOrdersGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
