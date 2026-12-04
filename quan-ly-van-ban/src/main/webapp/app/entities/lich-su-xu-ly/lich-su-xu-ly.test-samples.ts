import dayjs from 'dayjs/esm';

import { ILichSuXuLy, NewLichSuXuLy } from './lich-su-xu-ly.model';

export const sampleWithRequiredData: ILichSuXuLy = {
  id: 3265,
  hanhDong: 'PHAT_HANH',
  trangThaiSau: 'CHO_CAP_SO',
  thoiDiem: dayjs('2023-12-07T02:45'),
};

export const sampleWithPartialData: ILichSuXuLy = {
  id: 4758,
  hanhDong: 'VAO_SO',
  trangThaiSau: 'CHO_CAP_SO',
  thoiDiem: dayjs('2023-12-07T18:01'),
};

export const sampleWithFullData: ILichSuXuLy = {
  id: 8040,
  hanhDong: 'PHAT_HANH',
  trangThaiTruoc: 'DA_XU_LY',
  trangThaiSau: 'DU_THAO',
  ghiChu: 'meanwhile delightfully consequently',
  thoiDiem: dayjs('2023-12-07T00:25'),
};

export const sampleWithNewData: NewLichSuXuLy = {
  hanhDong: 'TAO',
  trangThaiSau: 'DA_XU_LY',
  thoiDiem: dayjs('2023-12-07T02:58'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
