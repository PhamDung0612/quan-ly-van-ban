import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { ITepDinhKem } from '../tep-dinh-kem.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../tep-dinh-kem.test-samples';

import { TepDinhKemService } from './tep-dinh-kem.service';

const requireRestSample: ITepDinhKem = {
  ...sampleWithRequiredData,
};

describe('TepDinhKem Service', () => {
  let service: TepDinhKemService;
  let httpMock: HttpTestingController;
  let expectedResult: ITepDinhKem | ITepDinhKem[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(TepDinhKemService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a TepDinhKem', () => {
      const tepDinhKem = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(tepDinhKem).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a TepDinhKem', () => {
      const tepDinhKem = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(tepDinhKem).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a TepDinhKem', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of TepDinhKem', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a TepDinhKem', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addTepDinhKemToCollectionIfMissing', () => {
      it('should add a TepDinhKem to an empty array', () => {
        const tepDinhKem: ITepDinhKem = sampleWithRequiredData;
        expectedResult = service.addTepDinhKemToCollectionIfMissing([], tepDinhKem);
        expect(expectedResult).toEqual([tepDinhKem]);
      });

      it('should not add a TepDinhKem to an array that contains it', () => {
        const tepDinhKem: ITepDinhKem = sampleWithRequiredData;
        const tepDinhKemCollection: ITepDinhKem[] = [
          {
            ...tepDinhKem,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addTepDinhKemToCollectionIfMissing(tepDinhKemCollection, tepDinhKem);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a TepDinhKem to an array that doesn't contain it", () => {
        const tepDinhKem: ITepDinhKem = sampleWithRequiredData;
        const tepDinhKemCollection: ITepDinhKem[] = [sampleWithPartialData];
        expectedResult = service.addTepDinhKemToCollectionIfMissing(tepDinhKemCollection, tepDinhKem);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(tepDinhKem);
      });

      it('should add only unique TepDinhKem to an array', () => {
        const tepDinhKemArray: ITepDinhKem[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const tepDinhKemCollection: ITepDinhKem[] = [sampleWithRequiredData];
        expectedResult = service.addTepDinhKemToCollectionIfMissing(tepDinhKemCollection, ...tepDinhKemArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const tepDinhKem: ITepDinhKem = sampleWithRequiredData;
        const tepDinhKem2: ITepDinhKem = sampleWithPartialData;
        expectedResult = service.addTepDinhKemToCollectionIfMissing([], tepDinhKem, tepDinhKem2);
        expect(expectedResult).toEqual([tepDinhKem, tepDinhKem2]);
      });

      it('should accept null and undefined values', () => {
        const tepDinhKem: ITepDinhKem = sampleWithRequiredData;
        expectedResult = service.addTepDinhKemToCollectionIfMissing([], null, tepDinhKem, undefined);
        expect(expectedResult).toEqual([tepDinhKem]);
      });

      it('should return initial array if no TepDinhKem is added', () => {
        const tepDinhKemCollection: ITepDinhKem[] = [sampleWithRequiredData];
        expectedResult = service.addTepDinhKemToCollectionIfMissing(tepDinhKemCollection, undefined, null);
        expect(expectedResult).toEqual(tepDinhKemCollection);
      });
    });

    describe('compareTepDinhKem', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareTepDinhKem(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 4448 };
        const entity2 = null;

        const compareResult1 = service.compareTepDinhKem(entity1, entity2);
        const compareResult2 = service.compareTepDinhKem(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 4448 };
        const entity2 = { id: 13673 };

        const compareResult1 = service.compareTepDinhKem(entity1, entity2);
        const compareResult2 = service.compareTepDinhKem(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 4448 };
        const entity2 = { id: 4448 };

        const compareResult1 = service.compareTepDinhKem(entity1, entity2);
        const compareResult2 = service.compareTepDinhKem(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
