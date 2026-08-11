import { ComponentFixture, TestBed } from '@angular/core/testing';
import { RequestsCatalogueComponent } from './requests-catalogue.component';

describe('RequestsCatalogueComponent', () => {
  let component: RequestsCatalogueComponent;
  let fixture: ComponentFixture<RequestsCatalogueComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RequestsCatalogueComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(RequestsCatalogueComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
