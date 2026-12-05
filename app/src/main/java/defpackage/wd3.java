package defpackage;

import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.providers.Provider;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wd3 extends v54 implements rf1 {
    public Object R;
    public Object S;
    public Object T;
    public Integer U;
    public Integer V;
    public Integer W;
    public int X;
    public long Y;
    public boolean Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ String e0;
    public final /* synthetic */ String f0;
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ Map h0;
    public final /* synthetic */ Integer i0;
    public final /* synthetic */ Integer j0;
    public final /* synthetic */ Integer k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd3(boolean z, String str, String str2, String str3, boolean z2, Map map, Integer num, Integer num2, Integer num3, qj0 qj0Var) {
        super(2, qj0Var);
        this.c0 = z;
        this.d0 = str;
        this.e0 = str2;
        this.f0 = str3;
        this.g0 = z2;
        this.h0 = map;
        this.i0 = num;
        this.j0 = num2;
        this.k0 = num3;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        wd3 wd3Var = new wd3(this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, qj0Var);
        wd3Var.b0 = obj;
        return wd3Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((wd3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f4 A[Catch: all -> 0x01e8, TRY_ENTER, TryCatch #6 {all -> 0x01e8, blocks: (B:94:0x01e2, B:100:0x01f4, B:102:0x0203, B:103:0x020d, B:107:0x0218, B:109:0x0227, B:110:0x0231), top: B:194:0x01e0 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0203 A[Catch: all -> 0x01e8, TryCatch #6 {all -> 0x01e8, blocks: (B:94:0x01e2, B:100:0x01f4, B:102:0x0203, B:103:0x020d, B:107:0x0218, B:109:0x0227, B:110:0x0231), top: B:194:0x01e0 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0214 A[Catch: all -> 0x030a, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x030a, blocks: (B:98:0x01ed, B:113:0x0241, B:116:0x024e, B:105:0x0214, B:112:0x0238, B:89:0x01d5), top: B:195:0x01d5 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0218 A[Catch: all -> 0x01e8, TRY_ENTER, TryCatch #6 {all -> 0x01e8, blocks: (B:94:0x01e2, B:100:0x01f4, B:102:0x0203, B:103:0x020d, B:107:0x0218, B:109:0x0227, B:110:0x0231), top: B:194:0x01e0 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0227 A[Catch: all -> 0x01e8, TryCatch #6 {all -> 0x01e8, blocks: (B:94:0x01e2, B:100:0x01f4, B:102:0x0203, B:103:0x020d, B:107:0x0218, B:109:0x0227, B:110:0x0231), top: B:194:0x01e0 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0238 A[Catch: all -> 0x030a, TRY_ENTER, TryCatch #7 {all -> 0x030a, blocks: (B:98:0x01ed, B:113:0x0241, B:116:0x024e, B:105:0x0214, B:112:0x0238, B:89:0x01d5), top: B:195:0x01d5 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x025e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0265 A[Catch: all -> 0x002d, TryCatch #10 {all -> 0x002d, blocks: (B:10:0x0025, B:122:0x0261, B:124:0x0265, B:125:0x026a, B:128:0x0270, B:82:0x01aa), top: B:201:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:125:0x026a A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #10 {all -> 0x002d, blocks: (B:10:0x0025, B:122:0x0261, B:124:0x0265, B:125:0x026a, B:128:0x0270, B:82:0x01aa), top: B:201:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0282  */
    /* JADX WARN: Code duplicated, block: B:140:0x0298 A[Catch: all -> 0x029e, TRY_LEAVE, TryCatch #19 {all -> 0x029e, blocks: (B:132:0x0286, B:138:0x0292, B:140:0x0298), top: B:216:0x0286 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d1 A[Catch: all -> 0x02da, TryCatch #17 {all -> 0x02da, blocks: (B:151:0x02cb, B:153:0x02d1, B:156:0x02dc, B:158:0x02f0, B:159:0x02f9, B:147:0x02a6), top: B:213:0x02a6 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x02dc A[Catch: all -> 0x02da, TryCatch #17 {all -> 0x02da, blocks: (B:151:0x02cb, B:153:0x02d1, B:156:0x02dc, B:158:0x02f0, B:159:0x02f9, B:147:0x02a6), top: B:213:0x02a6 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02f0 A[Catch: all -> 0x02da, TryCatch #17 {all -> 0x02da, blocks: (B:151:0x02cb, B:153:0x02d1, B:156:0x02dc, B:158:0x02f0, B:159:0x02f9, B:147:0x02a6), top: B:213:0x02a6 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0320  */
    /* JADX WARN: Code duplicated, block: B:179:0x0327  */
    /* JADX WARN: Code duplicated, block: B:180:0x032a  */
    /* JADX WARN: Code duplicated, block: B:202:0x028a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01db  */
    /* JADX WARN: Code duplicated, block: B:92:0x01de  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e2 A[Catch: all -> 0x01e8, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x01e8, blocks: (B:94:0x01e2, B:100:0x01f4, B:102:0x0203, B:103:0x020d, B:107:0x0218, B:109:0x0227, B:110:0x0231), top: B:194:0x01e0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ed A[Catch: all -> 0x030a, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x030a, blocks: (B:98:0x01ed, B:113:0x0241, B:116:0x024e, B:105:0x0214, B:112:0x0238, B:89:0x01d5), top: B:195:0x01d5 }] */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0052: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:83), block:B:20:0x0052 */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Provider provider;
        Object obj2;
        Provider provider2;
        Object objA;
        int i;
        Map map;
        Provider provider3;
        long j;
        String str;
        String str2;
        Integer num;
        Integer num2;
        boolean z;
        Provider provider4;
        Integer num3;
        Map map2;
        Object objF;
        long j2;
        boolean z2;
        int i2;
        String str3;
        Map map3;
        Provider provider5;
        String str4;
        long j3;
        Integer num4;
        Integer num5;
        Object obj3;
        Integer num6;
        wd3 wd3Var;
        Object objC;
        Integer num7;
        Integer num8;
        List list;
        List list2;
        int i3;
        long j4;
        Integer num9;
        Object objF2;
        List list3;
        List list4;
        sd3 sd3Var;
        Integer num10;
        Object objA2;
        long j5;
        qw2 qw2Var;
        Calendar released;
        Calendar released2;
        Provider provider6;
        wd3 wd3Var2 = this;
        tk0 tk0Var = tk0.R;
        int i4 = wd3Var2.a0;
        try {
            if (i4 == 0) {
                o56.d(obj);
                i = zd3.g;
                boolean z3 = wd3Var2.c0;
                long j6 = z3 ? 60000L : 20000L;
                long j7 = z3 ? 15000L : 6000L;
                zd3 zd3Var = zd3.a;
                Provider providerD = zd3.d(wd3Var2.d0);
                if (providerD == null) {
                    return null;
                }
                UserPreferences.INSTANCE.setCurrentProvider(providerD);
                String str5 = wd3Var2.e0;
                String str6 = wd3Var2.f0;
                boolean z4 = wd3Var2.g0;
                map = wd3Var2.h0;
                Integer num11 = wd3Var2.i0;
                Integer num12 = wd3Var2.j0;
                Integer num13 = wd3Var2.k0;
                try {
                    try {
                        a7 a7Var = new a7(providerD, 12);
                        wd3Var2.b0 = providerD;
                        wd3Var2.R = str5;
                        wd3Var2.S = str6;
                        wd3Var2.T = map;
                        wd3Var2.U = num11;
                        wd3Var2.V = num12;
                        wd3Var2.W = num13;
                        wd3Var2.X = i;
                        wd3Var2.Y = j6;
                        wd3Var2.Z = z4;
                        wd3Var2.a0 = 1;
                        try {
                            ce0 ce0Var = new ce0();
                            map2 = map;
                            try {
                                provider3 = providerD;
                                try {
                                    j = j6;
                                    qj0 qj0Var = null;
                                    try {
                                        l46.c(zd3.d, null, new pp(ce0Var, a7Var, (qj0) null), 3);
                                        objF = d96.f(j7, new p3(ce0Var, qj0Var, 7), wd3Var2);
                                        tk0Var = tk0Var;
                                        if (objF != tk0Var) {
                                            map = map2;
                                            str = str5;
                                            str2 = str6;
                                            num = num13;
                                            num2 = num12;
                                            z = z4;
                                            j2 = j;
                                            num3 = num11;
                                            i2 = i;
                                            map3 = map;
                                            provider5 = provider3;
                                            long j8 = j2;
                                            z2 = z;
                                            str4 = str2;
                                            str3 = str;
                                            j3 = j8;
                                            num4 = num;
                                            num5 = num3;
                                            zd3 zd3Var2 = zd3.a;
                                            wd3Var2.b0 = provider5;
                                            wd3Var2.R = str4;
                                            wd3Var2.S = num5;
                                            wd3Var2.T = num2;
                                            wd3Var2.U = num4;
                                            obj3 = null;
                                            wd3Var2.V = null;
                                            wd3Var2.W = null;
                                            wd3Var2.X = i2;
                                            wd3Var2.Y = j3;
                                            wd3Var2.Z = z2;
                                            wd3Var2.a0 = 2;
                                            num6 = num2;
                                            wd3Var = wd3Var2;
                                            objC = zd3.c(provider5, str3, str4, z2, map3, num5, num6, wd3Var);
                                            if (objC == tk0Var) {
                                                num7 = num5;
                                                num8 = num6;
                                                if (objC == null) {
                                                    provider5.getName();
                                                    return null;
                                                }
                                                provider5.getName();
                                                if (objC instanceof Movie) {
                                                    ((Movie) objC).getTitle();
                                                    released2 = ((Movie) objC).getReleased();
                                                    if (released2 != null) {
                                                        new Integer(released2.get(1));
                                                    }
                                                    ((Movie) objC).getId();
                                                } else if (objC instanceof TvShow) {
                                                    ((TvShow) objC).getTitle();
                                                    released = ((TvShow) objC).getReleased();
                                                    if (released != null) {
                                                        new Integer(released.get(1));
                                                    }
                                                    ((TvShow) objC).getId();
                                                } else {
                                                    c24.m0(60, objC.toString());
                                                }
                                                zd3 zd3Var3 = zd3.a;
                                                wd3Var.b0 = provider5;
                                                wd3Var.R = num4;
                                                obj3 = null;
                                                wd3Var.S = null;
                                                wd3Var.T = null;
                                                wd3Var.U = null;
                                                wd3Var.X = i2;
                                                wd3Var.Y = j3;
                                                wd3Var.a0 = 3;
                                                wd3Var2 = wd3Var;
                                                objA2 = zd3.a(provider5, objC, str4, z2, num7, num8, wd3Var2);
                                                if (objA2 != tk0Var) {
                                                    num10 = num4;
                                                    provider = provider5;
                                                    j5 = j3;
                                                    qw2Var = (qw2) objA2;
                                                    if (qw2Var == null) {
                                                        provider.getName();
                                                        return null;
                                                    }
                                                    vd3 vd3Var = new vd3(provider, qw2Var, null);
                                                    wd3Var2.b0 = provider;
                                                    wd3Var2.R = num10;
                                                    wd3Var2.X = i2;
                                                    wd3Var2.Y = j5;
                                                    wd3Var2.a0 = 4;
                                                    objF2 = d96.f(j5, vd3Var, wd3Var2);
                                                    if (objF2 != tk0Var) {
                                                        j4 = j5;
                                                        num9 = num10;
                                                        i3 = i2;
                                                        provider2 = provider;
                                                        list3 = (List) objF2;
                                                        if (list3 == null) {
                                                            list3 = j21.R;
                                                        }
                                                        list4 = list3;
                                                        if (list4.isEmpty()) {
                                                            provider2.getName();
                                                            return null;
                                                        }
                                                        obj2 = null;
                                                        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                                                        sd3Var = new sd3(list4, provider2, num9, j4, listSynchronizedList, null);
                                                        list2 = listSynchronizedList;
                                                        wd3Var2.b0 = provider2;
                                                        wd3Var2.R = list4;
                                                        wd3Var2.S = list2;
                                                        wd3Var2.X = i3;
                                                        wd3Var2.a0 = 5;
                                                        if (e86.b(sd3Var, wd3Var2) != tk0Var) {
                                                            list = list4;
                                                            if (list2.isEmpty()) {
                                                                provider2.getName();
                                                                list.size();
                                                                objA = obj2;
                                                            } else {
                                                                provider2.getName();
                                                                list2.size();
                                                                ic0.a0(list2, null, null, null, p93.X, 31);
                                                                if (i3 == zd3.g) {
                                                                    zd3.e.put(provider2.getName(), list2);
                                                                }
                                                                objA = (hd3) ic0.U(list2);
                                                            }
                                                        }
                                                        provider = provider2;
                                                        provider2 = provider;
                                                        objA = o56.a(th);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        tk0Var = tk0Var;
                                        map = map2;
                                        str = str5;
                                        str2 = str6;
                                        num = num13;
                                        num2 = num12;
                                        z = z4;
                                        provider4 = provider3;
                                        num3 = num11;
                                        o56.a(th);
                                        z2 = z;
                                        i2 = i;
                                        str3 = str;
                                        map3 = map;
                                        provider5 = provider4;
                                        str4 = str2;
                                        j3 = j;
                                        num4 = num;
                                        num5 = num3;
                                        zd3 zd3Var4 = zd3.a;
                                        wd3Var2.b0 = provider5;
                                        wd3Var2.R = str4;
                                        wd3Var2.S = num5;
                                        wd3Var2.T = num2;
                                        wd3Var2.U = num4;
                                        obj3 = null;
                                        wd3Var2.V = null;
                                        wd3Var2.W = null;
                                        wd3Var2.X = i2;
                                        wd3Var2.Y = j3;
                                        wd3Var2.Z = z2;
                                        wd3Var2.a0 = 2;
                                        num6 = num2;
                                        wd3Var = wd3Var2;
                                        objC = zd3.c(provider5, str3, str4, z2, map3, num5, num6, wd3Var);
                                        if (objC == tk0Var) {
                                            num7 = num5;
                                            num8 = num6;
                                            if (objC == null) {
                                                provider5.getName();
                                                return null;
                                            }
                                            provider5.getName();
                                            if (objC instanceof Movie) {
                                                ((Movie) objC).getTitle();
                                                released2 = ((Movie) objC).getReleased();
                                                if (released2 != null) {
                                                    new Integer(released2.get(1));
                                                }
                                                ((Movie) objC).getId();
                                            } else if (objC instanceof TvShow) {
                                                ((TvShow) objC).getTitle();
                                                released = ((TvShow) objC).getReleased();
                                                if (released != null) {
                                                    new Integer(released.get(1));
                                                }
                                                ((TvShow) objC).getId();
                                            } else {
                                                c24.m0(60, objC.toString());
                                            }
                                            zd3 zd3Var5 = zd3.a;
                                            wd3Var.b0 = provider5;
                                            wd3Var.R = num4;
                                            obj3 = null;
                                            wd3Var.S = null;
                                            wd3Var.T = null;
                                            wd3Var.U = null;
                                            wd3Var.X = i2;
                                            wd3Var.Y = j3;
                                            wd3Var.a0 = 3;
                                            wd3Var2 = wd3Var;
                                            objA2 = zd3.a(provider5, objC, str4, z2, num7, num8, wd3Var2);
                                            if (objA2 != tk0Var) {
                                                num10 = num4;
                                                provider = provider5;
                                                j5 = j3;
                                                qw2Var = (qw2) objA2;
                                                if (qw2Var == null) {
                                                    provider.getName();
                                                    return null;
                                                }
                                                vd3 vd3Var2 = new vd3(provider, qw2Var, null);
                                                wd3Var2.b0 = provider;
                                                wd3Var2.R = num10;
                                                wd3Var2.X = i2;
                                                wd3Var2.Y = j5;
                                                wd3Var2.a0 = 4;
                                                objF2 = d96.f(j5, vd3Var2, wd3Var2);
                                                if (objF2 != tk0Var) {
                                                    j4 = j5;
                                                    num9 = num10;
                                                    i3 = i2;
                                                    provider2 = provider;
                                                    list3 = (List) objF2;
                                                    if (list3 == null) {
                                                        list3 = j21.R;
                                                    }
                                                    list4 = list3;
                                                    if (list4.isEmpty()) {
                                                        provider2.getName();
                                                        return null;
                                                    }
                                                    obj2 = null;
                                                    List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
                                                    sd3Var = new sd3(list4, provider2, num9, j4, listSynchronizedList2, null);
                                                    list2 = listSynchronizedList2;
                                                    wd3Var2.b0 = provider2;
                                                    wd3Var2.R = list4;
                                                    wd3Var2.S = list2;
                                                    wd3Var2.X = i3;
                                                    wd3Var2.a0 = 5;
                                                    if (e86.b(sd3Var, wd3Var2) != tk0Var) {
                                                        list = list4;
                                                        if (list2.isEmpty()) {
                                                            provider2.getName();
                                                            list.size();
                                                            objA = obj2;
                                                        } else {
                                                            provider2.getName();
                                                            list2.size();
                                                            ic0.a0(list2, null, null, null, p93.X, 31);
                                                            if (i3 == zd3.g) {
                                                                zd3.e.put(provider2.getName(), list2);
                                                            }
                                                            objA = (hd3) ic0.U(list2);
                                                        }
                                                        if (em3.a(objA) != null) {
                                                            provider2.getName();
                                                        }
                                                        if (objA instanceof dm3) {
                                                        }
                                                    }
                                                    provider = provider2;
                                                    provider2 = provider;
                                                    objA = o56.a(th);
                                                    if (em3.a(objA) != null) {
                                                        provider2.getName();
                                                    }
                                                    if (objA instanceof dm3) {
                                                    }
                                                }
                                            }
                                        }
                                        return tk0Var;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = j6;
                                    tk0Var = tk0Var;
                                    map = map2;
                                    str = str5;
                                    str2 = str6;
                                    num = num13;
                                    num2 = num12;
                                    z = z4;
                                    provider4 = provider3;
                                    num3 = num11;
                                    o56.a(th);
                                    z2 = z;
                                    i2 = i;
                                    str3 = str;
                                    map3 = map;
                                    provider5 = provider4;
                                    str4 = str2;
                                    j3 = j;
                                    num4 = num;
                                    num5 = num3;
                                    zd3 zd3Var6 = zd3.a;
                                    wd3Var2.b0 = provider5;
                                    wd3Var2.R = str4;
                                    wd3Var2.S = num5;
                                    wd3Var2.T = num2;
                                    wd3Var2.U = num4;
                                    obj3 = null;
                                    wd3Var2.V = null;
                                    wd3Var2.W = null;
                                    wd3Var2.X = i2;
                                    wd3Var2.Y = j3;
                                    wd3Var2.Z = z2;
                                    wd3Var2.a0 = 2;
                                    num6 = num2;
                                    wd3Var = wd3Var2;
                                    objC = zd3.c(provider5, str3, str4, z2, map3, num5, num6, wd3Var);
                                    if (objC == tk0Var) {
                                        num7 = num5;
                                        num8 = num6;
                                        if (objC == null) {
                                            provider5.getName();
                                            return null;
                                        }
                                        provider5.getName();
                                        if (objC instanceof Movie) {
                                            ((Movie) objC).getTitle();
                                            released2 = ((Movie) objC).getReleased();
                                            if (released2 != null) {
                                                new Integer(released2.get(1));
                                            }
                                            ((Movie) objC).getId();
                                        } else if (objC instanceof TvShow) {
                                            ((TvShow) objC).getTitle();
                                            released = ((TvShow) objC).getReleased();
                                            if (released != null) {
                                                new Integer(released.get(1));
                                            }
                                            ((TvShow) objC).getId();
                                        } else {
                                            c24.m0(60, objC.toString());
                                        }
                                        zd3 zd3Var7 = zd3.a;
                                        wd3Var.b0 = provider5;
                                        wd3Var.R = num4;
                                        obj3 = null;
                                        wd3Var.S = null;
                                        wd3Var.T = null;
                                        wd3Var.U = null;
                                        wd3Var.X = i2;
                                        wd3Var.Y = j3;
                                        wd3Var.a0 = 3;
                                        wd3Var2 = wd3Var;
                                        objA2 = zd3.a(provider5, objC, str4, z2, num7, num8, wd3Var2);
                                        if (objA2 != tk0Var) {
                                            num10 = num4;
                                            provider = provider5;
                                            j5 = j3;
                                            qw2Var = (qw2) objA2;
                                            if (qw2Var == null) {
                                                provider.getName();
                                                return null;
                                            }
                                            vd3 vd3Var3 = new vd3(provider, qw2Var, null);
                                            wd3Var2.b0 = provider;
                                            wd3Var2.R = num10;
                                            wd3Var2.X = i2;
                                            wd3Var2.Y = j5;
                                            wd3Var2.a0 = 4;
                                            objF2 = d96.f(j5, vd3Var3, wd3Var2);
                                            if (objF2 != tk0Var) {
                                                j4 = j5;
                                                num9 = num10;
                                                i3 = i2;
                                                provider2 = provider;
                                                list3 = (List) objF2;
                                                if (list3 == null) {
                                                    list3 = j21.R;
                                                }
                                                list4 = list3;
                                                if (list4.isEmpty()) {
                                                    provider2.getName();
                                                    return null;
                                                }
                                                obj2 = null;
                                                List listSynchronizedList3 = Collections.synchronizedList(new ArrayList());
                                                sd3Var = new sd3(list4, provider2, num9, j4, listSynchronizedList3, null);
                                                list2 = listSynchronizedList3;
                                                wd3Var2.b0 = provider2;
                                                wd3Var2.R = list4;
                                                wd3Var2.S = list2;
                                                wd3Var2.X = i3;
                                                wd3Var2.a0 = 5;
                                                if (e86.b(sd3Var, wd3Var2) != tk0Var) {
                                                    list = list4;
                                                    if (list2.isEmpty()) {
                                                        provider2.getName();
                                                        list.size();
                                                        objA = obj2;
                                                    } else {
                                                        provider2.getName();
                                                        list2.size();
                                                        ic0.a0(list2, null, null, null, p93.X, 31);
                                                        if (i3 == zd3.g) {
                                                            zd3.e.put(provider2.getName(), list2);
                                                        }
                                                        objA = (hd3) ic0.U(list2);
                                                    }
                                                    if (em3.a(objA) != null) {
                                                        provider2.getName();
                                                    }
                                                    if (objA instanceof dm3) {
                                                    }
                                                }
                                                provider = provider2;
                                                provider2 = provider;
                                                objA = o56.a(th);
                                                if (em3.a(objA) != null) {
                                                    provider2.getName();
                                                }
                                                if (objA instanceof dm3) {
                                                }
                                            }
                                        }
                                    }
                                    return tk0Var;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                provider3 = providerD;
                                j = j6;
                                tk0Var = tk0Var;
                                map = map2;
                                str = str5;
                                str2 = str6;
                                num = num13;
                                num2 = num12;
                                z = z4;
                                provider4 = provider3;
                                num3 = num11;
                                o56.a(th);
                                z2 = z;
                                i2 = i;
                                str3 = str;
                                map3 = map;
                                provider5 = provider4;
                                str4 = str2;
                                j3 = j;
                                num4 = num;
                                num5 = num3;
                                zd3 zd3Var8 = zd3.a;
                                wd3Var2.b0 = provider5;
                                wd3Var2.R = str4;
                                wd3Var2.S = num5;
                                wd3Var2.T = num2;
                                wd3Var2.U = num4;
                                obj3 = null;
                                wd3Var2.V = null;
                                wd3Var2.W = null;
                                wd3Var2.X = i2;
                                wd3Var2.Y = j3;
                                wd3Var2.Z = z2;
                                wd3Var2.a0 = 2;
                                num6 = num2;
                                wd3Var = wd3Var2;
                                objC = zd3.c(provider5, str3, str4, z2, map3, num5, num6, wd3Var);
                                if (objC == tk0Var) {
                                    num7 = num5;
                                    num8 = num6;
                                    if (objC == null) {
                                        provider5.getName();
                                        return null;
                                    }
                                    provider5.getName();
                                    if (objC instanceof Movie) {
                                        ((Movie) objC).getTitle();
                                        released2 = ((Movie) objC).getReleased();
                                        if (released2 != null) {
                                            new Integer(released2.get(1));
                                        }
                                        ((Movie) objC).getId();
                                    } else if (objC instanceof TvShow) {
                                        ((TvShow) objC).getTitle();
                                        released = ((TvShow) objC).getReleased();
                                        if (released != null) {
                                            new Integer(released.get(1));
                                        }
                                        ((TvShow) objC).getId();
                                    } else {
                                        c24.m0(60, objC.toString());
                                    }
                                    zd3 zd3Var9 = zd3.a;
                                    wd3Var.b0 = provider5;
                                    wd3Var.R = num4;
                                    obj3 = null;
                                    wd3Var.S = null;
                                    wd3Var.T = null;
                                    wd3Var.U = null;
                                    wd3Var.X = i2;
                                    wd3Var.Y = j3;
                                    wd3Var.a0 = 3;
                                    wd3Var2 = wd3Var;
                                    objA2 = zd3.a(provider5, objC, str4, z2, num7, num8, wd3Var2);
                                    if (objA2 != tk0Var) {
                                        num10 = num4;
                                        provider = provider5;
                                        j5 = j3;
                                        qw2Var = (qw2) objA2;
                                        if (qw2Var == null) {
                                            provider.getName();
                                            return null;
                                        }
                                        vd3 vd3Var4 = new vd3(provider, qw2Var, null);
                                        wd3Var2.b0 = provider;
                                        wd3Var2.R = num10;
                                        wd3Var2.X = i2;
                                        wd3Var2.Y = j5;
                                        wd3Var2.a0 = 4;
                                        objF2 = d96.f(j5, vd3Var4, wd3Var2);
                                        if (objF2 != tk0Var) {
                                            j4 = j5;
                                            num9 = num10;
                                            i3 = i2;
                                            provider2 = provider;
                                            list3 = (List) objF2;
                                            if (list3 == null) {
                                                list3 = j21.R;
                                            }
                                            list4 = list3;
                                            if (list4.isEmpty()) {
                                                provider2.getName();
                                                return null;
                                            }
                                            obj2 = null;
                                            List listSynchronizedList4 = Collections.synchronizedList(new ArrayList());
                                            sd3Var = new sd3(list4, provider2, num9, j4, listSynchronizedList4, null);
                                            list2 = listSynchronizedList4;
                                            wd3Var2.b0 = provider2;
                                            wd3Var2.R = list4;
                                            wd3Var2.S = list2;
                                            wd3Var2.X = i3;
                                            wd3Var2.a0 = 5;
                                            if (e86.b(sd3Var, wd3Var2) != tk0Var) {
                                                list = list4;
                                                if (list2.isEmpty()) {
                                                    provider2.getName();
                                                    list.size();
                                                    objA = obj2;
                                                } else {
                                                    provider2.getName();
                                                    list2.size();
                                                    ic0.a0(list2, null, null, null, p93.X, 31);
                                                    if (i3 == zd3.g) {
                                                        zd3.e.put(provider2.getName(), list2);
                                                    }
                                                    objA = (hd3) ic0.U(list2);
                                                }
                                                if (em3.a(objA) != null) {
                                                    provider2.getName();
                                                }
                                                if (objA instanceof dm3) {
                                                }
                                            }
                                            provider = provider2;
                                            provider2 = provider;
                                            objA = o56.a(th);
                                            if (em3.a(objA) != null) {
                                                provider2.getName();
                                            }
                                            if (objA instanceof dm3) {
                                            }
                                        }
                                    }
                                }
                                return tk0Var;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            map2 = map;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        provider3 = providerD;
                        j = j6;
                        tk0Var = tk0Var;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    provider3 = providerD;
                    j = j6;
                }
                return tk0Var;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    try {
                        if (i4 == 3) {
                            j5 = wd3Var2.Y;
                            int i5 = wd3Var2.X;
                            Integer num14 = (Integer) wd3Var2.R;
                            Provider provider7 = (Provider) wd3Var2.b0;
                            o56.d(obj);
                            num10 = num14;
                            provider = provider7;
                            i2 = i5;
                            objA2 = obj;
                            qw2Var = (qw2) objA2;
                            if (qw2Var == null) {
                                provider.getName();
                                return null;
                            }
                            try {
                                vd3 vd3Var5 = new vd3(provider, qw2Var, null);
                                wd3Var2.b0 = provider;
                                wd3Var2.R = num10;
                                wd3Var2.X = i2;
                                wd3Var2.Y = j5;
                                wd3Var2.a0 = 4;
                                objF2 = d96.f(j5, vd3Var5, wd3Var2);
                                if (objF2 != tk0Var) {
                                    j4 = j5;
                                    num9 = num10;
                                    i3 = i2;
                                    provider2 = provider;
                                    list3 = (List) objF2;
                                    if (list3 == null) {
                                        list3 = j21.R;
                                    }
                                    list4 = list3;
                                    if (list4.isEmpty()) {
                                        provider2.getName();
                                        return null;
                                    }
                                    obj2 = null;
                                    List listSynchronizedList5 = Collections.synchronizedList(new ArrayList());
                                    sd3Var = new sd3(list4, provider2, num9, j4, listSynchronizedList5, null);
                                    list2 = listSynchronizedList5;
                                    wd3Var2.b0 = provider2;
                                    wd3Var2.R = list4;
                                    wd3Var2.S = list2;
                                    wd3Var2.X = i3;
                                    wd3Var2.a0 = 5;
                                    if (e86.b(sd3Var, wd3Var2) != tk0Var) {
                                        list = list4;
                                    }
                                    provider = provider2;
                                    provider2 = provider;
                                    objA = o56.a(th);
                                }
                                return tk0Var;
                            } catch (Throwable th7) {
                                th = th7;
                                obj2 = null;
                            }
                        } else if (i4 == 4) {
                            long j9 = wd3Var2.Y;
                            int i6 = wd3Var2.X;
                            Integer num15 = (Integer) wd3Var2.R;
                            Provider provider8 = (Provider) wd3Var2.b0;
                            o56.d(obj);
                            j4 = j9;
                            i3 = i6;
                            num9 = num15;
                            provider2 = provider8;
                            objF2 = obj;
                            try {
                                list3 = (List) objF2;
                                if (list3 == null) {
                                    try {
                                        list3 = j21.R;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        provider = provider2;
                                        obj2 = null;
                                        provider2 = provider;
                                        objA = o56.a(th);
                                    }
                                }
                                list4 = list3;
                                if (list4.isEmpty()) {
                                    provider2.getName();
                                    return null;
                                }
                                obj2 = null;
                                try {
                                    List listSynchronizedList6 = Collections.synchronizedList(new ArrayList());
                                    sd3Var = new sd3(list4, provider2, num9, j4, listSynchronizedList6, null);
                                    list2 = listSynchronizedList6;
                                    wd3Var2.b0 = provider2;
                                    wd3Var2.R = list4;
                                    wd3Var2.S = list2;
                                    wd3Var2.X = i3;
                                    wd3Var2.a0 = 5;
                                    if (e86.b(sd3Var, wd3Var2) != tk0Var) {
                                        list = list4;
                                    }
                                    return tk0Var;
                                } catch (Throwable th9) {
                                    th = th9;
                                    provider = provider2;
                                    provider2 = provider;
                                    objA = o56.a(th);
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                obj2 = null;
                            }
                            provider = provider2;
                            provider2 = provider;
                            objA = o56.a(th);
                        } else {
                            if (i4 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i3 = wd3Var2.X;
                            list2 = (List) wd3Var2.S;
                            list = (List) wd3Var2.R;
                            Provider provider9 = (Provider) wd3Var2.b0;
                            o56.d(obj);
                            provider2 = provider9;
                            obj2 = null;
                        }
                        if (list2.isEmpty()) {
                            provider2.getName();
                            list.size();
                            objA = obj2;
                        } else {
                            provider2.getName();
                            list2.size();
                            ic0.a0(list2, null, null, null, p93.X, 31);
                            if (i3 == zd3.g) {
                                zd3.e.put(provider2.getName(), list2);
                            }
                            objA = (hd3) ic0.U(list2);
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        provider = provider6;
                    }
                } else {
                    boolean z5 = wd3Var2.Z;
                    long j10 = wd3Var2.Y;
                    int i7 = wd3Var2.X;
                    Integer num16 = wd3Var2.U;
                    Integer num17 = (Integer) wd3Var2.T;
                    Integer num18 = (Integer) wd3Var2.S;
                    String str7 = (String) wd3Var2.R;
                    Provider provider10 = (Provider) wd3Var2.b0;
                    try {
                        o56.d(obj);
                        z2 = z5;
                        num4 = num16;
                        num8 = num17;
                        num7 = num18;
                        j3 = j10;
                        i2 = i7;
                        str4 = str7;
                        provider5 = provider10;
                        objC = obj;
                        wd3Var = wd3Var2;
                        try {
                            if (objC == null) {
                                provider5.getName();
                                return null;
                            }
                            provider5.getName();
                            if (objC instanceof Movie) {
                                ((Movie) objC).getTitle();
                                released2 = ((Movie) objC).getReleased();
                                if (released2 != null) {
                                    new Integer(released2.get(1));
                                }
                                ((Movie) objC).getId();
                            } else if (objC instanceof TvShow) {
                                ((TvShow) objC).getTitle();
                                released = ((TvShow) objC).getReleased();
                                if (released != null) {
                                    new Integer(released.get(1));
                                }
                                ((TvShow) objC).getId();
                            } else {
                                c24.m0(60, objC.toString());
                            }
                            zd3 zd3Var10 = zd3.a;
                            wd3Var.b0 = provider5;
                            wd3Var.R = num4;
                            obj3 = null;
                            try {
                                wd3Var.S = null;
                                wd3Var.T = null;
                                wd3Var.U = null;
                                wd3Var.X = i2;
                                wd3Var.Y = j3;
                                wd3Var.a0 = 3;
                                wd3Var2 = wd3Var;
                                objA2 = zd3.a(provider5, objC, str4, z2, num7, num8, wd3Var2);
                                if (objA2 != tk0Var) {
                                    num10 = num4;
                                    provider = provider5;
                                    j5 = j3;
                                    qw2Var = (qw2) objA2;
                                    if (qw2Var == null) {
                                        provider.getName();
                                        return null;
                                    }
                                    vd3 vd3Var6 = new vd3(provider, qw2Var, null);
                                    wd3Var2.b0 = provider;
                                    wd3Var2.R = num10;
                                    wd3Var2.X = i2;
                                    wd3Var2.Y = j5;
                                    wd3Var2.a0 = 4;
                                    objF2 = d96.f(j5, vd3Var6, wd3Var2);
                                    if (objF2 != tk0Var) {
                                        j4 = j5;
                                        num9 = num10;
                                        i3 = i2;
                                        provider2 = provider;
                                        list3 = (List) objF2;
                                        if (list3 == null) {
                                            list3 = j21.R;
                                        }
                                        list4 = list3;
                                        if (list4.isEmpty()) {
                                            provider2.getName();
                                            return null;
                                        }
                                        obj2 = null;
                                        List listSynchronizedList7 = Collections.synchronizedList(new ArrayList());
                                        sd3Var = new sd3(list4, provider2, num9, j4, listSynchronizedList7, null);
                                        list2 = listSynchronizedList7;
                                        wd3Var2.b0 = provider2;
                                        wd3Var2.R = list4;
                                        wd3Var2.S = list2;
                                        wd3Var2.X = i3;
                                        wd3Var2.a0 = 5;
                                        if (e86.b(sd3Var, wd3Var2) != tk0Var) {
                                            list = list4;
                                            if (list2.isEmpty()) {
                                                provider2.getName();
                                                list.size();
                                                objA = obj2;
                                            } else {
                                                provider2.getName();
                                                list2.size();
                                                ic0.a0(list2, null, null, null, p93.X, 31);
                                                if (i3 == zd3.g) {
                                                    zd3.e.put(provider2.getName(), list2);
                                                }
                                                objA = (hd3) ic0.U(list2);
                                            }
                                        }
                                        provider = provider2;
                                        provider2 = provider;
                                        objA = o56.a(th);
                                    }
                                }
                                return tk0Var;
                            } catch (Throwable th12) {
                                th = th12;
                                obj2 = obj3;
                                provider = provider5;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            provider = provider5;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        provider = provider10;
                    }
                }
                obj2 = null;
                provider2 = provider;
                objA = o56.a(th);
            } else {
                z = wd3Var2.Z;
                j2 = wd3Var2.Y;
                i = wd3Var2.X;
                num = wd3Var2.W;
                num2 = wd3Var2.V;
                num3 = wd3Var2.U;
                Map map4 = (Map) wd3Var2.T;
                String str8 = (String) wd3Var2.S;
                String str9 = (String) wd3Var2.R;
                Provider provider11 = (Provider) wd3Var2.b0;
                try {
                    try {
                        o56.d(obj);
                        objF = obj;
                        map = map4;
                        str2 = str8;
                        str = str9;
                        provider3 = provider11;
                        try {
                            i2 = i;
                            map3 = map;
                            provider5 = provider3;
                            long j11 = j2;
                            z2 = z;
                            str4 = str2;
                            str3 = str;
                            j3 = j11;
                        } catch (Throwable th15) {
                            th = th15;
                            j = j2;
                            provider4 = provider3;
                            o56.a(th);
                            z2 = z;
                            i2 = i;
                            str3 = str;
                            map3 = map;
                            provider5 = provider4;
                            str4 = str2;
                            j3 = j;
                        }
                    } catch (Throwable th16) {
                        th = th16;
                        j = j2;
                        map = map4;
                        str2 = str8;
                        str = str9;
                        provider4 = provider11;
                        o56.a(th);
                        z2 = z;
                        i2 = i;
                        str3 = str;
                        map3 = map;
                        provider5 = provider4;
                        str4 = str2;
                        j3 = j;
                        num4 = num;
                        num5 = num3;
                        zd3 zd3Var11 = zd3.a;
                        wd3Var2.b0 = provider5;
                        wd3Var2.R = str4;
                        wd3Var2.S = num5;
                        wd3Var2.T = num2;
                        wd3Var2.U = num4;
                        obj3 = null;
                        wd3Var2.V = null;
                        wd3Var2.W = null;
                        wd3Var2.X = i2;
                        wd3Var2.Y = j3;
                        wd3Var2.Z = z2;
                        wd3Var2.a0 = 2;
                        num6 = num2;
                        wd3Var = wd3Var2;
                        try {
                            objC = zd3.c(provider5, str3, str4, z2, map3, num5, num6, wd3Var);
                            if (objC == tk0Var) {
                                num7 = num5;
                                num8 = num6;
                                if (objC == null) {
                                    provider5.getName();
                                    return null;
                                }
                                provider5.getName();
                                if (objC instanceof Movie) {
                                    ((Movie) objC).getTitle();
                                    released2 = ((Movie) objC).getReleased();
                                    if (released2 != null) {
                                        new Integer(released2.get(1));
                                    }
                                    ((Movie) objC).getId();
                                } else if (objC instanceof TvShow) {
                                    ((TvShow) objC).getTitle();
                                    released = ((TvShow) objC).getReleased();
                                    if (released != null) {
                                        new Integer(released.get(1));
                                    }
                                    ((TvShow) objC).getId();
                                } else {
                                    c24.m0(60, objC.toString());
                                }
                                zd3 zd3Var12 = zd3.a;
                                wd3Var.b0 = provider5;
                                wd3Var.R = num4;
                                obj3 = null;
                                wd3Var.S = null;
                                wd3Var.T = null;
                                wd3Var.U = null;
                                wd3Var.X = i2;
                                wd3Var.Y = j3;
                                wd3Var.a0 = 3;
                                wd3Var2 = wd3Var;
                                objA2 = zd3.a(provider5, objC, str4, z2, num7, num8, wd3Var2);
                                if (objA2 != tk0Var) {
                                    num10 = num4;
                                    provider = provider5;
                                    j5 = j3;
                                    qw2Var = (qw2) objA2;
                                    if (qw2Var == null) {
                                        provider.getName();
                                        return null;
                                    }
                                    vd3 vd3Var7 = new vd3(provider, qw2Var, null);
                                    wd3Var2.b0 = provider;
                                    wd3Var2.R = num10;
                                    wd3Var2.X = i2;
                                    wd3Var2.Y = j5;
                                    wd3Var2.a0 = 4;
                                    objF2 = d96.f(j5, vd3Var7, wd3Var2);
                                    if (objF2 != tk0Var) {
                                        j4 = j5;
                                        num9 = num10;
                                        i3 = i2;
                                        provider2 = provider;
                                        list3 = (List) objF2;
                                        if (list3 == null) {
                                            list3 = j21.R;
                                        }
                                        list4 = list3;
                                        if (list4.isEmpty()) {
                                            provider2.getName();
                                            return null;
                                        }
                                        obj2 = null;
                                        List listSynchronizedList8 = Collections.synchronizedList(new ArrayList());
                                        sd3Var = new sd3(list4, provider2, num9, j4, listSynchronizedList8, null);
                                        list2 = listSynchronizedList8;
                                        wd3Var2.b0 = provider2;
                                        wd3Var2.R = list4;
                                        wd3Var2.S = list2;
                                        wd3Var2.X = i3;
                                        wd3Var2.a0 = 5;
                                        if (e86.b(sd3Var, wd3Var2) != tk0Var) {
                                            list = list4;
                                            if (list2.isEmpty()) {
                                                provider2.getName();
                                                list.size();
                                                objA = obj2;
                                            } else {
                                                provider2.getName();
                                                list2.size();
                                                ic0.a0(list2, null, null, null, p93.X, 31);
                                                if (i3 == zd3.g) {
                                                    zd3.e.put(provider2.getName(), list2);
                                                }
                                                objA = (hd3) ic0.U(list2);
                                            }
                                            if (em3.a(objA) != null) {
                                                provider2.getName();
                                            }
                                            return objA instanceof dm3 ? obj2 : objA;
                                        }
                                        provider = provider2;
                                        provider2 = provider;
                                        objA = o56.a(th);
                                        if (em3.a(objA) != null) {
                                            provider2.getName();
                                        }
                                        if (objA instanceof dm3) {
                                        }
                                    }
                                }
                            }
                            return tk0Var;
                        } catch (Throwable th17) {
                            th = th17;
                            obj2 = null;
                            provider = provider5;
                        }
                    }
                    zd3 zd3Var13 = zd3.a;
                    wd3Var2.b0 = provider5;
                    wd3Var2.R = str4;
                    wd3Var2.S = num5;
                    wd3Var2.T = num2;
                    wd3Var2.U = num4;
                    obj3 = null;
                    try {
                        wd3Var2.V = null;
                        wd3Var2.W = null;
                        wd3Var2.X = i2;
                        wd3Var2.Y = j3;
                        wd3Var2.Z = z2;
                        wd3Var2.a0 = 2;
                        num6 = num2;
                        wd3Var = wd3Var2;
                        objC = zd3.c(provider5, str3, str4, z2, map3, num5, num6, wd3Var);
                        if (objC == tk0Var) {
                            num7 = num5;
                            num8 = num6;
                            if (objC == null) {
                                provider5.getName();
                                return null;
                            }
                            provider5.getName();
                            if (objC instanceof Movie) {
                                ((Movie) objC).getTitle();
                                released2 = ((Movie) objC).getReleased();
                                if (released2 != null) {
                                    new Integer(released2.get(1));
                                }
                                ((Movie) objC).getId();
                            } else if (objC instanceof TvShow) {
                                ((TvShow) objC).getTitle();
                                released = ((TvShow) objC).getReleased();
                                if (released != null) {
                                    new Integer(released.get(1));
                                }
                                ((TvShow) objC).getId();
                            } else {
                                c24.m0(60, objC.toString());
                            }
                            zd3 zd3Var14 = zd3.a;
                            wd3Var.b0 = provider5;
                            wd3Var.R = num4;
                            obj3 = null;
                            wd3Var.S = null;
                            wd3Var.T = null;
                            wd3Var.U = null;
                            wd3Var.X = i2;
                            wd3Var.Y = j3;
                            wd3Var.a0 = 3;
                            wd3Var2 = wd3Var;
                            objA2 = zd3.a(provider5, objC, str4, z2, num7, num8, wd3Var2);
                            if (objA2 != tk0Var) {
                                num10 = num4;
                                provider = provider5;
                                j5 = j3;
                                qw2Var = (qw2) objA2;
                                if (qw2Var == null) {
                                    provider.getName();
                                    return null;
                                }
                                vd3 vd3Var8 = new vd3(provider, qw2Var, null);
                                wd3Var2.b0 = provider;
                                wd3Var2.R = num10;
                                wd3Var2.X = i2;
                                wd3Var2.Y = j5;
                                wd3Var2.a0 = 4;
                                objF2 = d96.f(j5, vd3Var8, wd3Var2);
                                if (objF2 != tk0Var) {
                                    j4 = j5;
                                    num9 = num10;
                                    i3 = i2;
                                    provider2 = provider;
                                    list3 = (List) objF2;
                                    if (list3 == null) {
                                        list3 = j21.R;
                                    }
                                    list4 = list3;
                                    if (list4.isEmpty()) {
                                        provider2.getName();
                                        return null;
                                    }
                                    obj2 = null;
                                    List listSynchronizedList9 = Collections.synchronizedList(new ArrayList());
                                    sd3Var = new sd3(list4, provider2, num9, j4, listSynchronizedList9, null);
                                    list2 = listSynchronizedList9;
                                    wd3Var2.b0 = provider2;
                                    wd3Var2.R = list4;
                                    wd3Var2.S = list2;
                                    wd3Var2.X = i3;
                                    wd3Var2.a0 = 5;
                                    if (e86.b(sd3Var, wd3Var2) != tk0Var) {
                                        list = list4;
                                        if (list2.isEmpty()) {
                                            provider2.getName();
                                            list.size();
                                            objA = obj2;
                                        } else {
                                            provider2.getName();
                                            list2.size();
                                            ic0.a0(list2, null, null, null, p93.X, 31);
                                            if (i3 == zd3.g) {
                                                zd3.e.put(provider2.getName(), list2);
                                            }
                                            objA = (hd3) ic0.U(list2);
                                        }
                                    }
                                    provider = provider2;
                                    provider2 = provider;
                                    objA = o56.a(th);
                                }
                            }
                        }
                        return tk0Var;
                    } catch (Throwable th18) {
                        th = th18;
                        obj2 = obj3;
                        provider = provider5;
                        provider2 = provider;
                        objA = o56.a(th);
                        if (em3.a(objA) != null) {
                            provider2.getName();
                        }
                        if (objA instanceof dm3) {
                        }
                    }
                } catch (Throwable th19) {
                    th = th19;
                    obj2 = null;
                    provider = provider5;
                }
                num4 = num;
                num5 = num3;
            }
        } catch (Throwable th20) {
            th = th20;
        }
        if (em3.a(objA) != null) {
            provider2.getName();
        }
        if (objA instanceof dm3) {
        }
    }
}
