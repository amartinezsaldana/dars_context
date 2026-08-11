import { ComponentFixture, TestBed } from '@angular/core/testing';
import { SafeguardsGridComponent } from './safeguards-grid.component';

describe('safeguardsGridComponent', () => {
  let component: SafeguardsGridComponent;
  let fixture: ComponentFixture<SafeguardsGridComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SafeguardsGridComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(SafeguardsGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
