import { ComponentFixture, TestBed } from '@angular/core/testing';
import { DataRetentionViewComponent } from './report-page.component';

describe.skip('ReportPageComponent', () => {
  let component: DataRetentionViewComponent;
  let fixture: ComponentFixture<DataRetentionViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DataRetentionViewComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(DataRetentionViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
