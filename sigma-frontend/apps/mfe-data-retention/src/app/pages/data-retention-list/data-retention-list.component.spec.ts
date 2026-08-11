import { ComponentFixture, TestBed } from '@angular/core/testing';
import { DataRetentionPageComponent } from './data-retention-page.component';

describe('DataRetentionPageComponent', () => {
  let component: DataRetentionPageComponent;
  let fixture: ComponentFixture<DataRetentionPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DataRetentionPageComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(DataRetentionPageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
