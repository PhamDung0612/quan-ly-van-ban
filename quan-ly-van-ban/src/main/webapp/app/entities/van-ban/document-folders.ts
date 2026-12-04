import { ParamMap } from '@angular/router';
import { faInbox, faClock, faCircleCheck, faFilePen, faStamp, faPaperPlane, faHashtag } from '@fortawesome/free-solid-svg-icons';
import type { IconDefinition } from '@fortawesome/free-solid-svg-icons';

function folder(label: string, icon: IconDefinition, type: string, status: string, reply = false) {
  const queryParams: Record<string, string> = { 'filter[loai.equals]': type, 'filter[trangThai.equals]': status };
  if (reply) queryParams['filter[vanBanDenDuocTraLoiId.specified]'] = 'true';
  return { label, icon, queryParams };
}

export const documentGroups = [
  {
    label: 'Quản lý văn bản đến',
    type: 'DEN',
    items: [
      folder('VB cần vào sổ', faInbox, 'DEN', 'CHO_VAO_SO'),
      folder('VB đến chờ xử lý', faClock, 'DEN', 'CHO_XU_LY'),
      folder('VB đến đã xử lý', faCircleCheck, 'DEN', 'DA_XU_LY'),
      folder('VB đến dự thảo', faFilePen, 'DI', 'DU_THAO', true),
      folder('VB đến chờ lãnh đạo phê duyệt', faStamp, 'DEN', 'CHO_LANH_DAO_PHE_DUYET'),
    ],
  },
  {
    label: 'Quản lý văn bản đi',
    type: 'DI',
    items: [
      folder('VB đi chờ xử lý', faPaperPlane, 'DI', 'CHO_XU_LY'),
      folder('VB đi chờ cấp số', faHashtag, 'DI', 'CHO_CAP_SO'),
      folder('VB đi đã xử lý', faCircleCheck, 'DI', 'DA_PHAT_HANH'),
      folder('VB đi dự thảo', faFilePen, 'DI', 'DU_THAO'),
      folder('VB đi chờ lãnh đạo phê duyệt', faStamp, 'DI', 'CHO_LANH_DAO_PHE_DUYET'),
    ],
  },
];

export function currentFolder(params: ParamMap) {
  for (const group of documentGroups) {
    const item = group.items.find(entry => Object.entries(entry.queryParams).every(([key, value]) => params.get(key) === value));
    if (item) return { group, item };
  }
  return undefined;
}

export const statusLabels = {
  CHO_VAO_SO: 'Chờ vào sổ',
  CHO_XU_LY: 'Chờ xử lý',
  DA_XU_LY: 'Đã xử lý',
  DU_THAO: 'Dự thảo',
  CHO_LANH_DAO_PHE_DUYET: 'Chờ phê duyệt',
  CHO_CAP_SO: 'Chờ cấp số',
  DA_PHAT_HANH: 'Đã phát hành',
};
