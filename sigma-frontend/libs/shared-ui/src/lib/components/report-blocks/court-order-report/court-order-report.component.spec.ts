import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CourtOrderReportComponent } from './mandamiento-judicial-report.component';

describe('CourtOrderReportComponent', () => {
  let component: CourtOrderReportComponent;
  let fixture: ComponentFixture<CourtOrderReportComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CourtOrderReportComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CourtOrderReportComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
