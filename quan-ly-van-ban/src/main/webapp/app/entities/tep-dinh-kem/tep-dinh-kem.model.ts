import { IVanBan } from 'app/entities/van-ban/van-ban.model';

export interface ITepDinhKem {
  id: number;
  tenTep?: string | null;
  duongDan?: string | null;
  vanBan?: Pick<IVanBan, 'id' | 'trichYeu'> | null;
}

export type NewTepDinhKem = Omit<ITepDinhKem, 'id'> & { id: null };
