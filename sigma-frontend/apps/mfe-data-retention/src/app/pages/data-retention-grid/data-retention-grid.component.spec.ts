import { ComponentFixture, TestBed } from '@angular/core/testing';
import { DataRetentionGridComponent } from './data-retention-grid.component';

describe('DataRetentionGridComponent', () => {
  let component: DataRetentionGridComponent;
  let fixture: ComponentFixture<DataRetentionGridComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DataRetentionGridComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(DataRetentionGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
