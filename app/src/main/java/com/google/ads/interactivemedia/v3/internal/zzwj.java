package com.google.ads.interactivemedia.v3.internal;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzwj extends AbstractMap implements Serializable {
    private static final Comparator zze = new zzwc();
    zzwi zza;
    int zzb;
    int zzc;
    final zzwi zzd;
    private final Comparator zzf;
    private final boolean zzg;
    private zzwe zzh;
    private zzwg zzi;

    public zzwj() {
        this(zze, true);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0080 A[SYNTHETIC] */
    private final void zzf(zzwi zzwiVar, boolean z) {
        while (zzwiVar != null) {
            zzwi zzwiVar2 = zzwiVar.zzb;
            zzwi zzwiVar3 = zzwiVar.zzc;
            boolean z2 = false;
            int i = zzwiVar2 != null ? zzwiVar2.zzi : 0;
            int i2 = zzwiVar3 != null ? zzwiVar3.zzi : 0;
            int i3 = i - i2;
            boolean z3 = true;
            if (i3 == -2) {
                zzwi zzwiVar4 = zzwiVar3.zzb;
                zzwi zzwiVar5 = zzwiVar3.zzc;
                int i4 = (zzwiVar4 != null ? zzwiVar4.zzi : 0) - (zzwiVar5 != null ? zzwiVar5.zzi : 0);
                if (i4 != -1) {
                    if (i4 == 0) {
                        if (!z) {
                        }
                        if (z3) {
                            return;
                        }
                    } else {
                        z3 = z;
                    }
                    zzi(zzwiVar3);
                    zzh(zzwiVar);
                    if (z3) {
                        return;
                    }
                } else {
                    z2 = z;
                }
                zzh(zzwiVar);
                z3 = z2;
                if (z3) {
                    return;
                }
            } else if (i3 == 2) {
                zzwi zzwiVar6 = zzwiVar2.zzb;
                zzwi zzwiVar7 = zzwiVar2.zzc;
                int i5 = (zzwiVar6 != null ? zzwiVar6.zzi : 0) - (zzwiVar7 != null ? zzwiVar7.zzi : 0);
                if (i5 != 1) {
                    if (i5 == 0) {
                        if (!z) {
                        }
                        if (z3) {
                            return;
                        }
                    } else {
                        z3 = z;
                    }
                    zzh(zzwiVar2);
                    zzi(zzwiVar);
                    if (z3) {
                        return;
                    }
                } else {
                    z2 = z;
                }
                zzi(zzwiVar);
                z3 = z2;
                if (z3) {
                    return;
                }
            } else if (i3 == 0) {
                zzwiVar.zzi = i + 1;
                if (z) {
                    return;
                }
            } else {
                zzwiVar.zzi = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            zzwiVar = zzwiVar.zza;
        }
    }

    private final void zzg(zzwi zzwiVar, zzwi zzwiVar2) {
        zzwi zzwiVar3 = zzwiVar.zza;
        zzwiVar.zza = null;
        if (zzwiVar2 != null) {
            zzwiVar2.zza = zzwiVar3;
        }
        if (zzwiVar3 == null) {
            this.zza = zzwiVar2;
        } else if (zzwiVar3.zzb == zzwiVar) {
            zzwiVar3.zzb = zzwiVar2;
        } else {
            zzwiVar3.zzc = zzwiVar2;
        }
    }

    private final void zzh(zzwi zzwiVar) {
        zzwi zzwiVar2 = zzwiVar.zzb;
        zzwi zzwiVar3 = zzwiVar.zzc;
        zzwi zzwiVar4 = zzwiVar3.zzb;
        zzwi zzwiVar5 = zzwiVar3.zzc;
        zzwiVar.zzc = zzwiVar4;
        if (zzwiVar4 != null) {
            zzwiVar4.zza = zzwiVar;
        }
        zzg(zzwiVar, zzwiVar3);
        zzwiVar3.zzb = zzwiVar;
        zzwiVar.zza = zzwiVar3;
        int iMax = Math.max(zzwiVar2 != null ? zzwiVar2.zzi : 0, zzwiVar4 != null ? zzwiVar4.zzi : 0) + 1;
        zzwiVar.zzi = iMax;
        zzwiVar3.zzi = Math.max(iMax, zzwiVar5 != null ? zzwiVar5.zzi : 0) + 1;
    }

    private final void zzi(zzwi zzwiVar) {
        zzwi zzwiVar2 = zzwiVar.zzb;
        zzwi zzwiVar3 = zzwiVar.zzc;
        zzwi zzwiVar4 = zzwiVar2.zzb;
        zzwi zzwiVar5 = zzwiVar2.zzc;
        zzwiVar.zzb = zzwiVar5;
        if (zzwiVar5 != null) {
            zzwiVar5.zza = zzwiVar;
        }
        zzg(zzwiVar, zzwiVar2);
        zzwiVar2.zzc = zzwiVar;
        zzwiVar.zza = zzwiVar2;
        int iMax = Math.max(zzwiVar3 != null ? zzwiVar3.zzi : 0, zzwiVar5 != null ? zzwiVar5.zzi : 0) + 1;
        zzwiVar.zzi = iMax;
        zzwiVar2.zzi = Math.max(iMax, zzwiVar4 != null ? zzwiVar4.zzi : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.zza = null;
        this.zzb = 0;
        this.zzc++;
        zzwi zzwiVar = this.zzd;
        zzwiVar.zze = zzwiVar;
        zzwiVar.zzd = zzwiVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return zzc(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zzwe zzweVar = this.zzh;
        if (zzweVar != null) {
            return zzweVar;
        }
        zzwe zzweVar2 = new zzwe(this);
        this.zzh = zzweVar2;
        return zzweVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        zzwi zzwiVarZzc = zzc(obj);
        if (zzwiVarZzc != null) {
            return zzwiVarZzc.zzh;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        zzwg zzwgVar = this.zzi;
        if (zzwgVar != null) {
            return zzwgVar;
        }
        zzwg zzwgVar2 = new zzwg(this);
        this.zzi = zzwgVar2;
        return zzwgVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.zzg) {
            throw new NullPointerException("value == null");
        }
        zzwi zzwiVarZza = zza(obj, true);
        Object obj3 = zzwiVarZza.zzh;
        zzwiVarZza.zzh = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        zzwi zzwiVarZzd = zzd(obj);
        if (zzwiVarZzd != null) {
            return zzwiVarZzd.zzh;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzb;
    }

    public final zzwi zza(Object obj, boolean z) {
        int iCompareTo;
        zzwi zzwiVar;
        Comparator comparator = this.zzf;
        zzwi zzwiVar2 = this.zza;
        if (zzwiVar2 != null) {
            Comparable comparable = comparator == zze ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(zzwiVar2.zzf) : comparator.compare(obj, zzwiVar2.zzf);
                if (iCompareTo == 0) {
                    return zzwiVar2;
                }
                zzwi zzwiVar3 = iCompareTo < 0 ? zzwiVar2.zzb : zzwiVar2.zzc;
                if (zzwiVar3 == null) {
                    break;
                }
                zzwiVar2 = zzwiVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i = iCompareTo;
        if (!z) {
            return null;
        }
        zzwi zzwiVar4 = this.zzd;
        if (zzwiVar2 != null) {
            zzwi zzwiVar5 = zzwiVar2;
            zzwiVar = new zzwi(this.zzg, zzwiVar5, obj, zzwiVar4, zzwiVar4.zze);
            if (i < 0) {
                zzwiVar5.zzb = zzwiVar;
            } else {
                zzwiVar5.zzc = zzwiVar;
            }
            zzf(zzwiVar5, true);
        } else {
            if (comparator == zze && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            zzwiVar = new zzwi(this.zzg, null, obj, zzwiVar4, zzwiVar4.zze);
            this.zza = zzwiVar;
        }
        this.zzb++;
        this.zzc++;
        return zzwiVar;
    }

    public final zzwi zzb(Map.Entry entry) {
        zzwi zzwiVarZzc = zzc(entry.getKey());
        if (zzwiVarZzc == null || !Objects.equals(zzwiVarZzc.zzh, entry.getValue())) {
            return null;
        }
        return zzwiVarZzc;
    }

    public final zzwi zzc(Object obj) {
        if (obj != null) {
            try {
                return zza(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final zzwi zzd(Object obj) {
        zzwi zzwiVarZzc = zzc(obj);
        if (zzwiVarZzc != null) {
            zze(zzwiVarZzc, true);
        }
        return zzwiVarZzc;
    }

    public final void zze(zzwi zzwiVar, boolean z) {
        zzwi zzwiVar2;
        zzwi zzwiVar3;
        int i;
        if (z) {
            zzwi zzwiVar4 = zzwiVar.zze;
            zzwiVar4.zzd = zzwiVar.zzd;
            zzwiVar.zzd.zze = zzwiVar4;
        }
        zzwi zzwiVar5 = zzwiVar.zzb;
        zzwi zzwiVar6 = zzwiVar.zzc;
        zzwi zzwiVar7 = zzwiVar.zza;
        int i2 = 0;
        if (zzwiVar5 == null || zzwiVar6 == null) {
            if (zzwiVar5 != null) {
                zzg(zzwiVar, zzwiVar5);
                zzwiVar.zzb = null;
            } else if (zzwiVar6 != null) {
                zzg(zzwiVar, zzwiVar6);
                zzwiVar.zzc = null;
            } else {
                zzg(zzwiVar, null);
            }
            zzf(zzwiVar7, false);
            this.zzb--;
            this.zzc++;
            return;
        }
        if (zzwiVar5.zzi > zzwiVar6.zzi) {
            do {
                zzwiVar3 = zzwiVar5;
                zzwiVar5 = zzwiVar5.zzc;
            } while (zzwiVar5 != null);
        } else {
            do {
                zzwiVar2 = zzwiVar6;
                zzwiVar6 = zzwiVar6.zzb;
            } while (zzwiVar6 != null);
            zzwiVar3 = zzwiVar2;
        }
        zze(zzwiVar3, false);
        zzwi zzwiVar8 = zzwiVar.zzb;
        if (zzwiVar8 != null) {
            i = zzwiVar8.zzi;
            zzwiVar3.zzb = zzwiVar8;
            zzwiVar8.zza = zzwiVar3;
            zzwiVar.zzb = null;
        } else {
            i = 0;
        }
        zzwi zzwiVar9 = zzwiVar.zzc;
        if (zzwiVar9 != null) {
            i2 = zzwiVar9.zzi;
            zzwiVar3.zzc = zzwiVar9;
            zzwiVar9.zza = zzwiVar3;
            zzwiVar.zzc = null;
        }
        zzwiVar3.zzi = Math.max(i, i2) + 1;
        zzg(zzwiVar, zzwiVar3);
    }

    public zzwj(Comparator comparator, boolean z) {
        this.zzb = 0;
        this.zzc = 0;
        this.zzf = comparator;
        this.zzg = z;
        this.zzd = new zzwi(z);
    }

    public zzwj(boolean z) {
        this(zze, false);
    }
}
