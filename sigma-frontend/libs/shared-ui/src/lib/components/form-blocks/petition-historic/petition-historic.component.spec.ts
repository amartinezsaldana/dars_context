import { ComponentFixture, TestBed } from '@angular/core/testing';
import { PetitionHistoricComponent } from './petition-historic.component';

describe('PetitionHistoricComponent', () => {
  let component: PetitionHistoricComponent;
  let fixture: ComponentFixture<PetitionHistoricComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PetitionHistoricComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(PetitionHistoricComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
