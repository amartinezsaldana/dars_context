import { ComponentFixture, TestBed } from '@angular/core/testing';
import { PortabilityGridComponent } from './portability-grid.component';

describe('PortabilityGridComponent', () => {
  let component: PortabilityGridComponent;
  let fixture: ComponentFixture<PortabilityGridComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PortabilityGridComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(PortabilityGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
