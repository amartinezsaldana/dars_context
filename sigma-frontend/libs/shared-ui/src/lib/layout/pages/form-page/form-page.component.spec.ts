import { ComponentFixture, TestBed } from '@angular/core/testing';
import { FormPageLayoutComponent } from './form-page.component';

describe('FormPageLayoutComponent', () => {
  let component: FormPageLayoutComponent;
  let fixture: ComponentFixture<FormPageLayoutComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FormPageLayoutComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(FormPageLayoutComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
