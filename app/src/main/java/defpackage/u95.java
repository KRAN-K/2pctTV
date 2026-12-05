package defpackage;

import com.google.ads.interactivemedia.v3.internal.zzabw;
import com.google.android.gms.internal.mlkit_translate.zzbo;
import com.google.android.gms.internal.mlkit_translate.zzbs;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class u95 {
    public static int a(int i, int i2, int i3) {
        return zzabw.zzw(i) + i2 + i3;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return ab5.j(i) + i2 + i3 + i4;
    }

    public static j91 c(int i, h93 h93Var) {
        zzbo zzboVar = new zzbo();
        zzboVar.zza(i);
        zzbs zzbsVarZzb = zzboVar.zzb();
        if (((HashMap) h93Var.T) == null) {
            h93Var.T = new HashMap();
        }
        ((HashMap) h93Var.T).put(zzbsVarZzb.annotationType(), zzbsVarZzb);
        return new j91((String) h93Var.S, ((HashMap) h93Var.T) == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap((HashMap) h93Var.T)));
    }

    public static zzbs d(int i) {
        zzbo zzboVar = new zzbo();
        zzboVar.zza(i);
        return zzboVar.zzb();
    }

    public static zzbs e(zzbs zzbsVar, HashMap map, zzbs zzbsVar2, HashMap map2, int i) {
        map.put(zzbsVar.annotationType(), zzbsVar2);
        Collections.unmodifiableMap(new HashMap(map2));
        zzbo zzboVar = new zzbo();
        zzboVar.zza(i);
        return zzboVar.zzb();
    }

    public static String f(Class cls, String str) {
        return str.concat(String.valueOf(cls.getCanonicalName()));
    }

    public static String g(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder h(String str, String str2, String str3, String str4, int i) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static HashMap i(Class cls, wf5 wf5Var) {
        HashMap map = new HashMap();
        map.put(cls, wf5Var);
        return map;
    }

    public static wf5 j(HashMap map, int i) {
        Collections.unmodifiableMap(new HashMap(map));
        return new wf5(i);
    }

    public static void k(zzbs zzbsVar, HashMap map, zzbs zzbsVar2, HashMap map2) {
        map.put(zzbsVar.annotationType(), zzbsVar2);
        Collections.unmodifiableMap(new HashMap(map2));
    }

    public static void l(HashMap map) {
        Collections.unmodifiableMap(new HashMap(map));
    }

    public static int m(int i, int i2, int i3) {
        return ab5.j(i) + i2 + i3;
    }

    public static int n(int i, int i2, int i3, int i4) {
        return ek5.q(i) + i2 + i3 + i4;
    }

    public static int o(int i, int i2, int i3) {
        return (ab5.A(i) * i2) + i3;
    }

    public static int p(int i, int i2, int i3) {
        return ek5.q(i) + i2 + i3;
    }

    public static int q(int i, int i2, int i3) {
        return (ek5.q(i) * i2) + i3;
    }

    public static int r(int i, int i2, int i3) {
        return hf6.r(i) + i2 + i3;
    }
}
