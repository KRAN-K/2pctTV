package com.google.ads.interactivemedia.v3.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzadj extends zzadn {
    private static final Class zza = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    private zzadj() {
        super(null);
    }

    private static List zzf(Object obj, long j, int i) {
        List listZzd;
        List list = (List) zzafu.zzf(obj, j);
        if (list.isEmpty()) {
            if (list instanceof zzadh) {
                listZzd = new zzadg(i);
            } else {
                listZzd = ((list instanceof zzaeh) && (list instanceof zzacw)) ? ((zzacw) list).zzd(i) : new ArrayList(i);
            }
            zzafu.zzs(obj, j, listZzd);
            return listZzd;
        }
        if (zza.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            zzafu.zzs(obj, j, arrayList);
            return arrayList;
        }
        if (list instanceof zzafp) {
            zzadg zzadgVar = new zzadg(list.size() + i);
            zzadgVar.addAll(zzadgVar.size(), (zzafp) list);
            zzafu.zzs(obj, j, zzadgVar);
            return zzadgVar;
        }
        if ((list instanceof zzaeh) && (list instanceof zzacw)) {
            zzacw zzacwVar = (zzacw) list;
            if (!zzacwVar.zzc()) {
                zzacw zzacwVarZzd = zzacwVar.zzd(list.size() + i);
                zzafu.zzs(obj, j, zzacwVarZzd);
                return zzacwVarZzd;
            }
        }
        return list;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadn
    public final List zza(Object obj, long j) {
        return zzf(obj, j, 10);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadn
    public final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzafu.zzf(obj, j);
        if (list instanceof zzadh) {
            objUnmodifiableList = ((zzadh) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzaeh) && (list instanceof zzacw)) {
                zzacw zzacwVar = (zzacw) list;
                if (zzacwVar.zzc()) {
                    zzacwVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzafu.zzs(obj, j, objUnmodifiableList);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadn
    public final void zzc(Object obj, Object obj2, long j) {
        List list = (List) zzafu.zzf(obj2, j);
        List listZzf = zzf(obj, j, list.size());
        int size = listZzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listZzf.addAll(list);
        }
        if (size > 0) {
            list = listZzf;
        }
        zzafu.zzs(obj, j, list);
    }

    public /* synthetic */ zzadj(zzadi zzadiVar) {
        super(null);
    }
}
