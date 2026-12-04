import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import { Observable } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { ITepDinhKem, NewTepDinhKem } from '../tep-dinh-kem.model';

export type PartialUpdateTepDinhKem = Partial<ITepDinhKem> & Pick<ITepDinhKem, 'id'>;

@Service()
export class TepDinhKemsService {
  readonly tepDinhKemsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly tepDinhKemsResource = httpResource<ITepDinhKem[]>(() => {
    const params = this.tepDinhKemsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of tepDinhKem that have been fetched. It is updated when the tepDinhKemsResource emits a new value.
   * In case of error while fetching the tepDinhKems, the signal is set to an empty array.
   */
  readonly tepDinhKems = computed(() => (this.tepDinhKemsResource.hasValue() ? this.tepDinhKemsResource.value() : []));
  protected readonly resourceUrl = `${serverApiUrl}api/tep-dinh-kems`;
}

@Service()
export class TepDinhKemService extends TepDinhKemsService {
  protected readonly http = inject(HttpClient);

  create(tepDinhKem: NewTepDinhKem): Observable<ITepDinhKem> {
    return this.http.post<ITepDinhKem>(this.resourceUrl, tepDinhKem);
  }

  update(tepDinhKem: ITepDinhKem): Observable<ITepDinhKem> {
    return this.http.put<ITepDinhKem>(`${this.resourceUrl}/${encodeURIComponent(this.getTepDinhKemIdentifier(tepDinhKem))}`, tepDinhKem);
  }

  partialUpdate(tepDinhKem: PartialUpdateTepDinhKem): Observable<ITepDinhKem> {
    return this.http.patch<ITepDinhKem>(`${this.resourceUrl}/${encodeURIComponent(this.getTepDinhKemIdentifier(tepDinhKem))}`, tepDinhKem);
  }

  find(id: number): Observable<ITepDinhKem> {
    return this.http.get<ITepDinhKem>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  query(req?: any): Observable<HttpResponse<ITepDinhKem[]>> {
    const options = createRequestOption(req);
    return this.http.get<ITepDinhKem[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getTepDinhKemIdentifier(tepDinhKem: Pick<ITepDinhKem, 'id'>): number {
    return tepDinhKem.id;
  }

  compareTepDinhKem(o1: Pick<ITepDinhKem, 'id'> | null, o2: Pick<ITepDinhKem, 'id'> | null): boolean {
    return o1 && o2 ? this.getTepDinhKemIdentifier(o1) === this.getTepDinhKemIdentifier(o2) : o1 === o2;
  }

  addTepDinhKemToCollectionIfMissing<Type extends Pick<ITepDinhKem, 'id'>>(
    tepDinhKemCollection: Type[],
    ...tepDinhKemsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const tepDinhKems: Type[] = tepDinhKemsToCheck.filter(tepDinhKemItem => tepDinhKemItem !== null && tepDinhKemItem !== undefined);
    if (tepDinhKems.length > 0) {
      const tepDinhKemCollectionIdentifiers = tepDinhKemCollection.map(tepDinhKemItem => this.getTepDinhKemIdentifier(tepDinhKemItem));
      const tepDinhKemsToAdd = tepDinhKems.filter(tepDinhKemItem => {
        const tepDinhKemIdentifier = this.getTepDinhKemIdentifier(tepDinhKemItem);
        if (tepDinhKemCollectionIdentifiers.includes(tepDinhKemIdentifier)) {
          return false;
        }
        tepDinhKemCollectionIdentifiers.push(tepDinhKemIdentifier);
        return true;
      });
      return [...tepDinhKemsToAdd, ...tepDinhKemCollection];
    }
    return tepDinhKemCollection;
  }
}
