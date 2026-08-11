import { ComponentFixture, TestBed } from '@angular/core/testing';
import { StateCellRendererComponent } from './state-cell-renderer.component';

describe('StateCellRendererComponent', () => {
  let component: StateCellRendererComponent;
  let fixture: ComponentFixture<StateCellRendererComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [StateCellRendererComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(StateCellRendererComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
