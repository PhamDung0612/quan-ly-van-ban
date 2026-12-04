import { ITepDinhKem, NewTepDinhKem } from './tep-dinh-kem.model';

export const sampleWithRequiredData: ITepDinhKem = {
  id: 9381,
  tenTep: 'unzip',
  duongDan: 'bliss',
};

export const sampleWithPartialData: ITepDinhKem = {
  id: 25834,
  tenTep: 'selfishly foolishly',
  duongDan: 'phooey',
};

export const sampleWithFullData: ITepDinhKem = {
  id: 13361,
  tenTep: 'up because shoulder',
  duongDan: 'beneath through',
};

export const sampleWithNewData: NewTepDinhKem = {
  tenTep: 'yearn repurpose',
  duongDan: 'for however into',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
