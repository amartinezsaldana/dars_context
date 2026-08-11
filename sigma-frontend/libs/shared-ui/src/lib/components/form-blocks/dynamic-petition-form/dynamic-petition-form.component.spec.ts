import {  ComponentFixture, TestBed, waitForAsync } from '@angular/core/testing';

import { DynamicPetitionFormComponent } from './dynamic-petition-form.component';

describe('DynamicPetitionFormComponent', () => {
  let component: DynamicPetitionFormComponent;
  let fixture: ComponentFixture<DynamicPetitionFormComponent>;

  beforeEach(waitForAsync(() => {
    TestBed.configureTestingModule({
      declarations: [ DynamicPetitionFormComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DynamicPetitionFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});