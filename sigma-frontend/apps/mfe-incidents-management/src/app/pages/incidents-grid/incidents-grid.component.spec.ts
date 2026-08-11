import { ComponentFixture, TestBed } from '@angular/core/testing';
import { IncidentsGridComponent } from './incidents-grid.component';

describe('IncidentsGridComponent', () => {
  let component: IncidentsGridComponent;
  let fixture: ComponentFixture<IncidentsGridComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [IncidentsGridComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(IncidentsGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
