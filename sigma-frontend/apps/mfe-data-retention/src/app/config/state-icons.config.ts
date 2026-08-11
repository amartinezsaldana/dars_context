import { IconProp } from '@fortawesome/fontawesome-svg-core';

export const STATE_ICONS: Record<string, Record<number, { icon: IconProp; class: string }>> = {
  RDHI_STATE: {
    1: { icon: 'user', class: 'sg-state__success' },
    2: { icon: 'check-circle', class: 'sg-state__success' },
    3: { icon: 'user-gear', class: 'sg-state__success' },
    4: { icon: 'user-check', class: 'sg-state__info' },
    5: { icon: 'check', class: 'sg-state__success' },
    6: { icon: 'warning', class: 'sg-state__error' },
    7: { icon: 'share', class: 'sg-state__success' },
  },
  FLOW_STATE_ID: {
    0: { icon: 'pencil', class: 'sg-state__warning' },
    1: { icon: 'share', class: 'sg-state__success' },
    2: { icon: 'download', class: 'sg-state__success' },
    3: { icon: 'circle-xmark', class: 'sg-state__success' },
    4: { icon: 'circle-question', class: 'sg-state__success' },
    5: { icon: 'lock', class: 'sg-state__default' },
    6: { icon: 'file-circle-check', class: 'sg-state__success' },
    7: { icon: 'file-circle-xmark', class: 'sg-state__success' },
    8: { icon: 'file-circle-plus', class: 'sg-state__success' },
    9: { icon: 'file-circle-minus', class: 'sg-state__success' },
    10: { icon: 'file-circle-exclamation', class: 'sg-state__success' },
    11: { icon: 'file-download', class: 'sg-state__success' },
    12: { icon: 'file-export', class: 'sg-state__default' },
  },
  DOWNLOAD_STATUS_ID: {
    1: { icon: 'minus', class: 'sg-state__default' },
    2: { icon: 'download', class: 'sg-state__error' },
    3: { icon: 'file-exclamation', class: 'sg-state__success' },
    4: { icon: 'file', class: 'sg-state__success' },
  },
};
