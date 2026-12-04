import dayjs from 'dayjs/esm';

import { IVanBan, NewVanBan } from './van-ban.model';

export const sampleWithRequiredData: IVanBan = {
  id: 22718,
  trichYeu: 'coincide scenario',
  loai: 'DEN',
  trangThai: 'CHO_CAP_SO',
  ngayTao: dayjs('2023-12-07T15:38'),
};

export const sampleWithPartialData: IVanBan = {
  id: 31226,
  trichYeu: 'thankfully nicely statue',
  soKyHieu: 'reflate',
  soVaoSo: 12521,
  loai: 'DI',
  trangThai: 'CHO_CAP_SO',
  coQuanGui: 'suffocate',
  ngayPhatHanh: dayjs('2023-12-07'),
  hanXuLy: dayjs('2023-12-07'),
  ngayTao: dayjs('2023-12-07T05:31'),
};

export const sampleWithFullData: IVanBan = {
  id: 24427,
  trichYeu: 'why while',
  soKyHieu: 'angrily indeed',
  soVaoSo: 30885,
  soDi: 24615,
  loai: 'DEN',
  trangThai: 'CHO_CAP_SO',
  coQuanGui: 'reschedule happy-go-lucky starboard',
  noiNhan: 'oh resort',
  ngayDen: dayjs('2023-12-07'),
  ngayPhatHanh: dayjs('2023-12-07'),
  hanXuLy: dayjs('2023-12-07'),
  ngayTao: dayjs('2023-12-07T21:17'),
};

export const sampleWithNewData: NewVanBan = {
  trichYeu: 'liberalize',
  loai: 'DEN',
  trangThai: 'DA_PHAT_HANH',
  ngayTao: dayjs('2023-12-07T06:11'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
