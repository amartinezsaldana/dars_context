export function genericSortFn(key: string) {
  return (a: any, b: any) => {
    const valA = a[key];
    const valB = b[key];
    if (valA == null) return 1;
    if (valB == null) return -1;
    return String(valA).localeCompare(String(valB));
  };
}
