import dayjs from 'dayjs/esm';

import { HanhDongXuLy } from 'app/entities/enumerations/hanh-dong-xu-ly.model';
import { TrangThaiVanBan } from 'app/entities/enumerations/trang-thai-van-ban.model';
import { IUser } from 'app/entities/user/user.model';
import { IVanBan } from 'app/entities/van-ban/van-ban.model';

export interface ILichSuXuLy {
  id: number;
  hanhDong?: keyof typeof HanhDongXuLy | null;
  trangThaiTruoc?: keyof typeof TrangThaiVanBan | null;
  trangThaiSau?: keyof typeof TrangThaiVanBan | null;
  ghiChu?: string | null;
  thoiDiem?: dayjs.Dayjs | null;
  vanBan?: Pick<IVanBan, 'id' | 'trichYeu'> | null;
  nguoiThucHien?: Pick<IUser, 'id' | 'login'> | null;
}

export type NewLichSuXuLy = Omit<ILichSuXuLy, 'id'> & { id: null };
