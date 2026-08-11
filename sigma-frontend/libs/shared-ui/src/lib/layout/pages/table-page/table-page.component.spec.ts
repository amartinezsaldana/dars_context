import { ComponentFixture, TestBed } from '@angular/core/testing';
import { TablePageLayoutComponent } from './table-page.component';

describe('TablePageComponent', () => {
  let component: TablePageLayoutComponent;
  let fixture: ComponentFixture<TablePageLayoutComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TablePageLayoutComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(TablePageLayoutComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
