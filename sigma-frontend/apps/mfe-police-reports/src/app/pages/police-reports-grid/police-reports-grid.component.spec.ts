import { ComponentFixture, TestBed } from '@angular/core/testing';
import { PoliceReportsGridComponent } from './police-reports-grid.component';

describe('policeReportsGridComponent', () => {
  let component: PoliceReportsGridComponent;
  let fixture: ComponentFixture<PoliceReportsGridComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PoliceReportsGridComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(PoliceReportsGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
