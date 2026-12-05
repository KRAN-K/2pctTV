package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class f01 {
    public static final HashMap a;
    public static final HashMap b;

    static {
        e01 e01Var;
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        b = map2;
        e01 e01Var2 = e01.d;
        map.put(1L, e01Var2);
        map2.put(e01Var2, Collections.singletonList(1L));
        map.put(2L, e01.e);
        map2.put((e01) map.get(2L), Collections.singletonList(2L));
        e01 e01Var3 = e01.f;
        map.put(4L, e01Var3);
        map2.put(e01Var3, Collections.singletonList(4L));
        e01 e01Var4 = e01.g;
        map.put(8L, e01Var4);
        map2.put(e01Var4, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = listAsList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            e01Var = e01.h;
            if (!zHasNext) {
                break;
            }
            a.put((Long) it.next(), e01Var);
        }
        b.put(e01Var, listAsList);
        List listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it2 = listAsList2.iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            e01 e01Var5 = e01.i;
            if (!zHasNext2) {
                b.put(e01Var5, listAsList2);
                return;
            } else {
                a.put((Long) it2.next(), e01Var5);
            }
        }
    }

    public static Long a(e01 e01Var, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) b.get(e01Var);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l : list) {
            if (supportedProfiles.contains(l)) {
                return l;
            }
        }
        return null;
    }
}
