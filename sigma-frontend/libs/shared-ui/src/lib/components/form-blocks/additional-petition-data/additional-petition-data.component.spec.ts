import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AdditionalPetitionDataComponent } from './additional-petition-data.component';

describe('AdditionalPetitionDataComponent', () => {
  let component: AdditionalPetitionDataComponent;
  let fixture: ComponentFixture<AdditionalPetitionDataComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdditionalPetitionDataComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdditionalPetitionDataComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
