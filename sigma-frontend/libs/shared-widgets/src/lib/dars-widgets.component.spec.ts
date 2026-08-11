import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DarsWidgetsComponent } from '../dars-widgets.component';

describe('DarsWidgetsComponent', () => {
  let component: DarsWidgetsComponent;
  let fixture: ComponentFixture<DarsWidgetsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DarsWidgetsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(DarsWidgetsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
