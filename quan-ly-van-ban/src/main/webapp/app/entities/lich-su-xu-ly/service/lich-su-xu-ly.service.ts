import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { ILichSuXuLy, NewLichSuXuLy } from '../lich-su-xu-ly.model';

export type PartialUpdateLichSuXuLy = Partial<ILichSuXuLy> & Pick<ILichSuXuLy, 'id'>;

type RestOf<T extends ILichSuXuLy | NewLichSuXuLy> = Omit<T, 'thoiDiem'> & {
  thoiDiem?: string | null;
};

export type RestLichSuXuLy = RestOf<ILichSuXuLy>;

export type NewRestLichSuXuLy = RestOf<NewLichSuXuLy>;

export type PartialUpdateRestLichSuXuLy = RestOf<PartialUpdateLichSuXuLy>;

@Service()
export class LichSuXuLiesService {
  readonly lichSuXuLiesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly lichSuXuLiesResource = httpResource<RestLichSuXuLy[]>(() => {
    const params = this.lichSuXuLiesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of lichSuXuLy that have been fetched. It is updated when the lichSuXuLiesResource emits a new value.
   * In case of error while fetching the lichSuXuLies, the signal is set to an empty array.
   */
  readonly lichSuXuLies = computed(() =>
    (this.lichSuXuLiesResource.hasValue() ? this.lichSuXuLiesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/lich-su-xu-lies`;

  protected convertValueFromServer(restLichSuXuLy: RestLichSuXuLy): ILichSuXuLy {
    return {
      ...restLichSuXuLy,
      thoiDiem: restLichSuXuLy.thoiDiem ? dayjs(restLichSuXuLy.thoiDiem) : undefined,
    };
  }
}

@Service()
export class LichSuXuLyService extends LichSuXuLiesService {
  protected readonly http = inject(HttpClient);

  create(lichSuXuLy: NewLichSuXuLy): Observable<ILichSuXuLy> {
    const copy = this.convertValueFromClient(lichSuXuLy);
    return this.http.post<RestLichSuXuLy>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(lichSuXuLy: ILichSuXuLy): Observable<ILichSuXuLy> {
    const copy = this.convertValueFromClient(lichSuXuLy);
    return this.http
      .put<RestLichSuXuLy>(`${this.resourceUrl}/${encodeURIComponent(this.getLichSuXuLyIdentifier(lichSuXuLy))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(lichSuXuLy: PartialUpdateLichSuXuLy): Observable<ILichSuXuLy> {
    const copy = this.convertValueFromClient(lichSuXuLy);
    return this.http
      .patch<RestLichSuXuLy>(`${this.resourceUrl}/${encodeURIComponent(this.getLichSuXuLyIdentifier(lichSuXuLy))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<ILichSuXuLy> {
    return this.http
      .get<RestLichSuXuLy>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<ILichSuXuLy[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestLichSuXuLy[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getLichSuXuLyIdentifier(lichSuXuLy: Pick<ILichSuXuLy, 'id'>): number {
    return lichSuXuLy.id;
  }

  compareLichSuXuLy(o1: Pick<ILichSuXuLy, 'id'> | null, o2: Pick<ILichSuXuLy, 'id'> | null): boolean {
    return o1 && o2 ? this.getLichSuXuLyIdentifier(o1) === this.getLichSuXuLyIdentifier(o2) : o1 === o2;
  }

  addLichSuXuLyToCollectionIfMissing<Type extends Pick<ILichSuXuLy, 'id'>>(
    lichSuXuLyCollection: Type[],
    ...lichSuXuLiesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const lichSuXuLies: Type[] = lichSuXuLiesToCheck.filter(lichSuXuLyItem => lichSuXuLyItem !== null && lichSuXuLyItem !== undefined);
    if (lichSuXuLies.length > 0) {
      const lichSuXuLyCollectionIdentifiers = lichSuXuLyCollection.map(lichSuXuLyItem => this.getLichSuXuLyIdentifier(lichSuXuLyItem));
      const lichSuXuLiesToAdd = lichSuXuLies.filter(lichSuXuLyItem => {
        const lichSuXuLyIdentifier = this.getLichSuXuLyIdentifier(lichSuXuLyItem);
        if (lichSuXuLyCollectionIdentifiers.includes(lichSuXuLyIdentifier)) {
          return false;
        }
        lichSuXuLyCollectionIdentifiers.push(lichSuXuLyIdentifier);
        return true;
      });
      return [...lichSuXuLiesToAdd, ...lichSuXuLyCollection];
    }
    return lichSuXuLyCollection;
  }

  protected convertValueFromClient<T extends ILichSuXuLy | NewLichSuXuLy | PartialUpdateLichSuXuLy>(lichSuXuLy: T): RestOf<T> {
    return {
      ...lichSuXuLy,
      thoiDiem: lichSuXuLy.thoiDiem?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestLichSuXuLy): ILichSuXuLy {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestLichSuXuLy[]): ILichSuXuLy[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
