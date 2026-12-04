import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { TepDinhKemService } from '../service/tep-dinh-kem.service';
import { ITepDinhKem } from '../tep-dinh-kem.model';

const tepDinhKemResolve = (route: ActivatedRouteSnapshot): Observable<null | ITepDinhKem> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(TepDinhKemService);
    return service.find(id).pipe(
      catchError((error: HttpErrorResponse) => {
        if (error.status === 404) {
          router.navigate(['404']);
        } else {
          router.navigate(['error']);
        }
        return EMPTY;
      }),
    );
  }

  return of(null);
};

export default tepDinhKemResolve;
