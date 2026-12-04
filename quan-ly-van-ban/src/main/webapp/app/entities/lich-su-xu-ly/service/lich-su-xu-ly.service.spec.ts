import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { ILichSuXuLy } from '../lich-su-xu-ly.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../lich-su-xu-ly.test-samples';

import { LichSuXuLyService, RestLichSuXuLy } from './lich-su-xu-ly.service';

const requireRestSample: RestLichSuXuLy = {
  ...sampleWithRequiredData,
  thoiDiem: sampleWithRequiredData.thoiDiem?.toJSON(),
};

describe('LichSuXuLy Service', () => {
  let service: LichSuXuLyService;
  let httpMock: HttpTestingController;
  let expectedResult: ILichSuXuLy | ILichSuXuLy[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(LichSuXuLyService);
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

    it('should create a LichSuXuLy', () => {
      const lichSuXuLy = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(lichSuXuLy).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a LichSuXuLy', () => {
      const lichSuXuLy = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(lichSuXuLy).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a LichSuXuLy', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of LichSuXuLy', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a LichSuXuLy', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addLichSuXuLyToCollectionIfMissing', () => {
      it('should add a LichSuXuLy to an empty array', () => {
        const lichSuXuLy: ILichSuXuLy = sampleWithRequiredData;
        expectedResult = service.addLichSuXuLyToCollectionIfMissing([], lichSuXuLy);
        expect(expectedResult).toEqual([lichSuXuLy]);
      });

      it('should not add a LichSuXuLy to an array that contains it', () => {
        const lichSuXuLy: ILichSuXuLy = sampleWithRequiredData;
        const lichSuXuLyCollection: ILichSuXuLy[] = [
          {
            ...lichSuXuLy,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addLichSuXuLyToCollectionIfMissing(lichSuXuLyCollection, lichSuXuLy);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a LichSuXuLy to an array that doesn't contain it", () => {
        const lichSuXuLy: ILichSuXuLy = sampleWithRequiredData;
        const lichSuXuLyCollection: ILichSuXuLy[] = [sampleWithPartialData];
        expectedResult = service.addLichSuXuLyToCollectionIfMissing(lichSuXuLyCollection, lichSuXuLy);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(lichSuXuLy);
      });

      it('should add only unique LichSuXuLy to an array', () => {
        const lichSuXuLyArray: ILichSuXuLy[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const lichSuXuLyCollection: ILichSuXuLy[] = [sampleWithRequiredData];
        expectedResult = service.addLichSuXuLyToCollectionIfMissing(lichSuXuLyCollection, ...lichSuXuLyArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const lichSuXuLy: ILichSuXuLy = sampleWithRequiredData;
        const lichSuXuLy2: ILichSuXuLy = sampleWithPartialData;
        expectedResult = service.addLichSuXuLyToCollectionIfMissing([], lichSuXuLy, lichSuXuLy2);
        expect(expectedResult).toEqual([lichSuXuLy, lichSuXuLy2]);
      });

      it('should accept null and undefined values', () => {
        const lichSuXuLy: ILichSuXuLy = sampleWithRequiredData;
        expectedResult = service.addLichSuXuLyToCollectionIfMissing([], null, lichSuXuLy, undefined);
        expect(expectedResult).toEqual([lichSuXuLy]);
      });

      it('should return initial array if no LichSuXuLy is added', () => {
        const lichSuXuLyCollection: ILichSuXuLy[] = [sampleWithRequiredData];
        expectedResult = service.addLichSuXuLyToCollectionIfMissing(lichSuXuLyCollection, undefined, null);
        expect(expectedResult).toEqual(lichSuXuLyCollection);
      });
    });

    describe('compareLichSuXuLy', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareLichSuXuLy(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 2862 };
        const entity2 = null;

        const compareResult1 = service.compareLichSuXuLy(entity1, entity2);
        const compareResult2 = service.compareLichSuXuLy(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 2862 };
        const entity2 = { id: 9643 };

        const compareResult1 = service.compareLichSuXuLy(entity1, entity2);
        const compareResult2 = service.compareLichSuXuLy(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 2862 };
        const entity2 = { id: 2862 };

        const compareResult1 = service.compareLichSuXuLy(entity1, entity2);
        const compareResult2 = service.compareLichSuXuLy(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
