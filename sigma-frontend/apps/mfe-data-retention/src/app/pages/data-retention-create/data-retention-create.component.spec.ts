import { ComponentFixture, TestBed } from '@angular/core/testing';
import { DataRetentionCreateComponent } from './data-retention-create.component';

describe('FormPageComponent', () => {
  let component: DataRetentionCreateComponent;
  let fixture: ComponentFixture<DataRetentionCreateComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DataRetentionCreateComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(DataRetentionCreateComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
