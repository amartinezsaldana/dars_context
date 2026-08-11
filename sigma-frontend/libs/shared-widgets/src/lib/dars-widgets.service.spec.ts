import { TestBed } from '@angular/core/testing';

import { DarsWidgetsService } from './dars-widgets.service';

describe('DarsWidgetsService', () => {
  let service: DarsWidgetsService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DarsWidgetsService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
