import { ComponentFixture, TestBed } from '@angular/core/testing';
import { DataRetentionEditComponent } from './data-retention-edit.component';

describe('FormPageComponent', () => {
  let component: DataRetentionEditComponent;
  let fixture: ComponentFixture<DataRetentionEditComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DataRetentionEditComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(DataRetentionEditComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
