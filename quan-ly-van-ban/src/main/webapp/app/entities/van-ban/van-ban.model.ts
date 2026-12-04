import dayjs from 'dayjs/esm';

import { LoaiVanBan } from 'app/entities/enumerations/loai-van-ban.model';
import { TrangThaiVanBan } from 'app/entities/enumerations/trang-thai-van-ban.model';
import { IUser } from 'app/entities/user/user.model';

export interface IVanBan {
  id: number;
  trichYeu?: string | null;
  soKyHieu?: string | null;
  soVaoSo?: number | null;
  soDi?: number | null;
  loai?: keyof typeof LoaiVanBan | null;
  trangThai?: keyof typeof TrangThaiVanBan | null;
  coQuanGui?: string | null;
  noiNhan?: string | null;
  ngayDen?: dayjs.Dayjs | null;
  ngayPhatHanh?: dayjs.Dayjs | null;
  hanXuLy?: dayjs.Dayjs | null;
  ngayTao?: dayjs.Dayjs | null;
  nguoiTao?: Pick<IUser, 'id' | 'login'> | null;
  nguoiPhuTrach?: Pick<IUser, 'id' | 'login'> | null;
  vanBanDenDuocTraLoi?: Pick<IVanBan, 'id' | 'trichYeu'> | null;
}

export type NewVanBan = Omit<IVanBan, 'id'> & { id: null };
