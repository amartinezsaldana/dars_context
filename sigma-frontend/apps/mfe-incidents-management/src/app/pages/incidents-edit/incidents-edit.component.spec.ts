import { ComponentFixture, TestBed } from '@angular/core/testing';
import { IncidentsEditComponent } from './incidents-edit.component';

describe('IncidentsEditComponent', () => {
  let component: IncidentsEditComponent;
  let fixture: ComponentFixture<IncidentsEditComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [IncidentsEditComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(IncidentsEditComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
