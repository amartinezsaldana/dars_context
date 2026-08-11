import { ComponentFixture, TestBed } from '@angular/core/testing';
import { InterventionsGridComponent } from './interventions-grid.component';

describe('interventionsGridComponent', () => {
  let component: InterventionsGridComponent;
  let fixture: ComponentFixture<InterventionsGridComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [InterventionsGridComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(InterventionsGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
