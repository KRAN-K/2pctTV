package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i01 implements h01 {
    public final DynamicRangeProfiles a;

    public i01(Object obj) {
        this.a = (DynamicRangeProfiles) obj;
    }

    public static Set d(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long jLongValue = l.longValue();
            e01 e01Var = (e01) f01.a.get(l);
            n26.e(e01Var, "Dynamic range profile cannot be converted to a DynamicRange object: " + jLongValue);
            hashSet.add(e01Var);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // defpackage.h01
    public final DynamicRangeProfiles a() {
        return this.a;
    }

    @Override // defpackage.h01
    public final Set b() {
        return d(this.a.getSupportedProfiles());
    }

    @Override // defpackage.h01
    public final Set c(e01 e01Var) {
        Long lA = f01.a(e01Var, this.a);
        n26.a("DynamicRange is not supported: " + e01Var, lA != null);
        return d(this.a.getProfileCaptureRequestConstraints(lA.longValue()));
    }
}
