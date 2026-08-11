import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PetitionReportComponent } from './peticion-report.component';

describe('PetitionReportComponent', () => {
  let component: PetitionReportComponent;
  let fixture: ComponentFixture<PetitionReportComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PetitionReportComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(PetitionReportComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
