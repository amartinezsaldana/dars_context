import { ComponentFixture, TestBed } from '@angular/core/testing';
import { IncidentsCreateComponent } from './incidents-create.component';

describe('IncidentsCreateComponent', () => {
  let component: IncidentsCreateComponent;
  let fixture: ComponentFixture<IncidentsCreateComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [IncidentsCreateComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(IncidentsCreateComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
