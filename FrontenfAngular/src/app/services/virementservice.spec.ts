import { TestBed } from '@angular/core/testing';

import { Virementservice } from './virementservice';

describe('Virementservice', () => {
  let service: Virementservice;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Virementservice);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
