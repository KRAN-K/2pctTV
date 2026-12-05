package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q13 extends v54 implements rf1 {
    public Object R;
    public df1 S;
    public List T;
    public List U;
    public Object V;
    public long W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ PlayerActivity Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ List e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q13(PlayerActivity playerActivity, String str, String str2, boolean z, String str3, List list, qj0 qj0Var) {
        super(2, qj0Var);
        this.Z = playerActivity;
        this.a0 = str;
        this.b0 = str2;
        this.c0 = z;
        this.d0 = str3;
        this.e0 = list;
    }

    public static final qw2 d(boolean z, d14 d14Var, List list, List list2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            qw2 qw2Var = (qw2) obj;
            if (z) {
                b14 b14Var = (b14) qw2Var.S;
                int size = list.size();
                d14Var.getClass();
                if (b14Var != null && b14Var.b >= 2.0d) {
                    int i = b14Var.c;
                    if (i * 10 >= size * 6 && i >= 2 && Math.abs(b14Var.a) < 28000) {
                        arrayList.add(obj);
                    }
                }
            } else {
                b14 b14Var2 = (b14) qw2Var.S;
                d14Var.getClass();
                if (b14Var2 != null && b14Var2.b >= 1.3d && b14Var2.c >= 2 && Math.abs(b14Var2.a) < 28000) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size2 = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            qw2 qw2Var2 = (qw2) obj2;
            Object obj3 = qw2Var2.R;
            Object obj4 = qw2Var2.S;
            xv1.c(obj4);
            arrayList2.add(new qw2(obj3, obj4));
        }
        Object next = null;
        if (arrayList2.isEmpty()) {
            return null;
        }
        Iterator it = arrayList2.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        long jAbs = Math.abs(((b14) ((qw2) it.next()).S).a);
        while (it.hasNext()) {
            long jAbs2 = Math.abs(((b14) ((qw2) it.next()).S).a);
            if (jAbs > jAbs2) {
                jAbs = jAbs2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj5 = arrayList2.get(i2);
            i2++;
            if (Math.abs(((b14) ((qw2) obj5).S).a) <= ((long) 500) + jAbs) {
                arrayList3.add(obj5);
            }
        }
        Iterator it2 = arrayList3.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                double d = ((b14) ((qw2) next).S).b;
                do {
                    Object next2 = it2.next();
                    double d2 = ((b14) ((qw2) next2).S).b;
                    if (Double.compare(d, d2) < 0) {
                        next = next2;
                        d = d2;
                    }
                } while (it2.hasNext());
            }
        }
        return (qw2) next;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        q13 q13Var = new q13(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, qj0Var);
        q13Var.Y = obj;
        return q13Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((q13) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:102:0x0300  */
    /* JADX WARN: Code duplicated, block: B:106:0x0310 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0327 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0331  */
    /* JADX WARN: Code duplicated, block: B:112:0x0337 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x033c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0352 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0375  */
    /* JADX WARN: Code duplicated, block: B:124:0x0385 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x042b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0489  */
    /* JADX WARN: Code duplicated, block: B:197:0x0264 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0359 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x01e7 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0206 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0210  */
    /* JADX WARN: Code duplicated, block: B:61:0x0216 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0219  */
    /* JADX WARN: Code duplicated, block: B:65:0x022e A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x027f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0282  */
    /* JADX WARN: Code duplicated, block: B:92:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:96:0x02be  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c6 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:14:0x003d, B:160:0x0430, B:162:0x043e, B:164:0x0444, B:167:0x044d, B:169:0x0451, B:171:0x045b, B:172:0x046a, B:174:0x0474, B:176:0x047a, B:180:0x048a, B:182:0x0490, B:184:0x0496, B:21:0x006b, B:103:0x0304, B:104:0x030a, B:106:0x0310, B:108:0x0327, B:110:0x0333, B:112:0x0337, B:115:0x033f, B:117:0x0352, B:119:0x035e, B:122:0x037b, B:124:0x0385, B:126:0x038b, B:129:0x0394, B:131:0x0398, B:133:0x039c, B:139:0x03ad, B:143:0x03c2, B:145:0x03c8, B:152:0x03e0, B:156:0x0401, B:90:0x02a3, B:93:0x02a9, B:97:0x02c0, B:99:0x02c6, B:89:0x029e, B:29:0x00f0, B:52:0x01da, B:53:0x01e1, B:55:0x01e7, B:57:0x0206, B:59:0x0212, B:61:0x0216, B:63:0x021b, B:65:0x022e, B:67:0x023e, B:69:0x024a, B:71:0x025a, B:32:0x0117, B:43:0x017e, B:45:0x0185, B:48:0x0199, B:35:0x012f, B:39:0x014a), top: B:199:0x0025 }] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        d14 d14Var;
        List list;
        Object objG;
        sk0 sk0Var;
        df1 df1Var;
        long duration;
        List list2;
        String str;
        long j;
        String str2;
        String str3;
        Object objG2;
        sk0 sk0Var2;
        List list3;
        df1 df1Var2;
        List list4;
        Iterator it;
        long j2;
        ConcurrentHashMap concurrentHashMap;
        tk0 tk0Var;
        qw2 qw2VarD;
        df1 df1Var3;
        long j3;
        d14 d14Var2;
        sk0 sk0Var3;
        List list5;
        Object objInvoke;
        df1 df1Var4;
        List list6;
        d14 d14Var3;
        List list7;
        b14 b14Var;
        double d;
        Object objA;
        df1 df1Var5;
        List list8;
        d14 d14Var4;
        List list9;
        List list10;
        tk0 tk0Var2;
        Object objG3;
        List list11;
        d14 d14Var5;
        List list12;
        String str4;
        Object objG4;
        tk0 tk0Var3;
        k13 k13Var;
        b14 b14Var2;
        Iterator it2;
        b14 b14Var3;
        double d2;
        boolean z;
        PlayerActivity playerActivity = this.Z;
        double d3 = playerActivity.C6;
        long j4 = playerActivity.B6;
        ConcurrentHashMap concurrentHashMap2 = playerActivity.n6;
        tk0 tk0Var4 = tk0.R;
        int i = this.X;
        String str5 = this.b0;
        List list13 = this.e0;
        boolean z2 = this.c0;
        j21 j21Var = j21.R;
        String str6 = this.a0;
        pu4 pu4Var = pu4.a;
        try {
            if (i == 0) {
                o56.d(obj);
                sk0 sk0Var4 = (sk0) this.Y;
                d14Var = d14.a;
                int i2 = playerActivity.q6;
                uc4 uc4Var = new uc4(1, 20);
                List list14 = (List) concurrentHashMap2.get(str6);
                List list15 = list14 == null ? j21Var : list14;
                mk0 mk0VarD = d14.d();
                q3 q3Var = new q3(this.d0, list15, this.a0, uc4Var, i2, (qj0) null);
                list = list15;
                this.Y = sk0Var4;
                this.R = d14Var;
                this.S = uc4Var;
                this.T = list;
                this.X = 1;
                objG = l46.g(mk0VarD, q3Var, this);
                if (objG != tk0Var4) {
                    sk0Var = sk0Var4;
                    df1Var = uc4Var;
                }
                return tk0Var4;
            }
            if (i == 1) {
                list = this.T;
                df1 df1Var6 = this.S;
                d14Var = (d14) this.R;
                sk0 sk0Var5 = (sk0) this.Y;
                o56.d(obj);
                sk0Var = sk0Var5;
                df1Var = df1Var6;
                objG = obj;
            } else {
                if (i == 2) {
                    long j5 = this.W;
                    List list16 = this.T;
                    df1Var2 = this.S;
                    d14Var = (d14) this.R;
                    sk0 sk0Var6 = (sk0) this.Y;
                    o56.d(obj);
                    str5 = str5;
                    list3 = list16;
                    str = "subtitle_auto_sync";
                    j = j4;
                    list2 = list13;
                    duration = j5;
                    str2 = "%.2f";
                    str3 = str6;
                    sk0Var2 = sk0Var6;
                    objG2 = obj;
                    list4 = (List) objG2;
                    it = list4.iterator();
                    while (it.hasNext()) {
                        Iterator it3 = it;
                        qw2 qw2Var = (qw2) it.next();
                        ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                        k13 k13Var2 = (k13) qw2Var.R;
                        b14Var = (b14) qw2Var.S;
                        tk0 tk0Var5 = tk0Var4;
                        c24.m0(60, k13Var2.c);
                        if (b14Var != null) {
                            new Long(b14Var.a);
                        }
                        Locale locale = Locale.US;
                        if (b14Var != null) {
                            d = b14Var.b;
                        } else {
                            d = 0.0d;
                        }
                        String.format(locale, str2, Arrays.copyOf(new Object[]{new Double(d)}, 1));
                        if (b14Var != null) {
                            new Integer(b14Var.c);
                        }
                        it = it3;
                        concurrentHashMap2 = concurrentHashMap3;
                        tk0Var4 = tk0Var5;
                        duration = duration;
                    }
                    j2 = duration;
                    concurrentHashMap = concurrentHashMap2;
                    tk0Var = tk0Var4;
                    qw2VarD = d(z2, d14Var, list2, list4);
                    if (qw2VarD != null || Math.abs(((b14) qw2VarD.S).a) > 1000) {
                        df1Var3 = (df1) playerActivity.o6.remove(str3);
                        if (df1Var3 != null) {
                            try {
                                this.Y = sk0Var2;
                                this.R = d14Var;
                                this.S = df1Var2;
                                this.T = list3;
                                this.U = list4;
                                this.V = qw2VarD;
                                j3 = j2;
                                try {
                                    this.W = j3;
                                    this.X = 3;
                                    objInvoke = df1Var3.invoke(this);
                                    tk0Var = tk0Var;
                                    if (objInvoke == tk0Var) {
                                        return tk0Var;
                                    }
                                    d14Var2 = d14Var;
                                    sk0Var3 = sk0Var2;
                                    list5 = list4;
                                    objA = (List) objInvoke;
                                    List list17 = list5;
                                    d14 d14Var6 = d14Var2;
                                    if (objA instanceof dm3) {
                                        objA = j21Var;
                                    }
                                    list7 = (List) objA;
                                    d14Var3 = d14Var6;
                                    df1Var4 = df1Var2;
                                    list6 = list17;
                                    sk0Var2 = sk0Var3;
                                } catch (Throwable th) {
                                    th = th;
                                    d14Var2 = d14Var;
                                    sk0Var3 = sk0Var2;
                                    list5 = list4;
                                    objA = o56.a(th);
                                    List list18 = list5;
                                    d14 d14Var7 = d14Var2;
                                    if (objA instanceof dm3) {
                                        objA = j21Var;
                                    }
                                    list7 = (List) objA;
                                    d14Var3 = d14Var7;
                                    df1Var4 = df1Var2;
                                    list6 = list18;
                                    sk0Var2 = sk0Var3;
                                    if (list7 == null) {
                                        list7 = j21Var;
                                    }
                                    if (list7.isEmpty()) {
                                        d14Var = d14Var3;
                                        tk0Var = tk0Var;
                                        df1Var5 = df1Var4;
                                    } else {
                                        List list19 = this.e0;
                                        this.Y = sk0Var2;
                                        this.R = d14Var3;
                                        this.S = df1Var4;
                                        this.T = list3;
                                        this.U = list6;
                                        this.V = list7;
                                        this.X = 4;
                                        d14Var3.getClass();
                                        list8 = list6;
                                        df1Var5 = df1Var4;
                                        List list20 = list7;
                                        d14Var4 = d14Var3;
                                        list9 = list3;
                                        list10 = list20;
                                        long j6 = j3;
                                        tk0Var2 = tk0Var;
                                        objG3 = l46.g(d14.d(), new p13(list10, playerActivity, j6, d14Var4, list19, (qj0) null), this);
                                        if (objG3 == tk0Var2) {
                                            return tk0Var2;
                                        }
                                        list11 = list9;
                                        d14Var5 = d14Var4;
                                        list12 = list8;
                                        List list21 = (List) objG3;
                                        it2 = list21.iterator();
                                        while (it2.hasNext()) {
                                            qw2 qw2Var2 = (qw2) it2.next();
                                            k13 k13Var3 = (k13) qw2Var2.R;
                                            b14Var3 = (b14) qw2Var2.S;
                                            c24.m0(55, k13Var3.c);
                                            if (b14Var3 != null) {
                                                new Long(b14Var3.a);
                                            }
                                            Locale locale2 = Locale.US;
                                            if (b14Var3 != null) {
                                                d2 = b14Var3.b;
                                            } else {
                                                d2 = 0.0d;
                                            }
                                            Iterator it4 = it2;
                                            String.format(locale2, str2, Arrays.copyOf(new Object[]{new Double(d2)}, 1));
                                            if (b14Var3 != null) {
                                                new Integer(b14Var3.c);
                                            }
                                            it2 = it4;
                                            tk0Var2 = tk0Var2;
                                        }
                                        tk0Var = tk0Var2;
                                        concurrentHashMap.put(str3, ic0.i0(list10, list11));
                                        qw2VarD = d(z2, d14Var5, list2, ic0.i0(list21, list12));
                                        d14Var = d14Var5;
                                    }
                                    df1Var2 = df1Var5;
                                    str5 = str5;
                                    if (xv1.a(playerActivity.r6, str5)) {
                                    }
                                    playerActivity.x6 = false;
                                    return pu4Var;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j3 = j2;
                            }
                        } else {
                            tk0Var = tk0Var;
                            j3 = j2;
                            df1Var4 = df1Var2;
                            list6 = list4;
                            d14Var3 = d14Var;
                            list7 = null;
                        }
                        if (list7 == null) {
                            list7 = j21Var;
                        }
                        if (list7.isEmpty()) {
                            List list110 = this.e0;
                            this.Y = sk0Var2;
                            this.R = d14Var3;
                            this.S = df1Var4;
                            this.T = list3;
                            this.U = list6;
                            this.V = list7;
                            this.X = 4;
                            d14Var3.getClass();
                            list8 = list6;
                            df1Var5 = df1Var4;
                            List list22 = list7;
                            d14Var4 = d14Var3;
                            list9 = list3;
                            list10 = list22;
                            long j7 = j3;
                            tk0Var2 = tk0Var;
                            objG3 = l46.g(d14.d(), new p13(list10, playerActivity, j7, d14Var4, list110, (qj0) null), this);
                            if (objG3 == tk0Var2) {
                                return tk0Var2;
                            }
                            list11 = list9;
                            d14Var5 = d14Var4;
                            list12 = list8;
                            List list23 = (List) objG3;
                            it2 = list23.iterator();
                            while (it2.hasNext()) {
                                qw2 qw2Var3 = (qw2) it2.next();
                                k13 k13Var4 = (k13) qw2Var3.R;
                                b14Var3 = (b14) qw2Var3.S;
                                c24.m0(55, k13Var4.c);
                                if (b14Var3 != null) {
                                    new Long(b14Var3.a);
                                }
                                Locale locale3 = Locale.US;
                                if (b14Var3 != null) {
                                    d2 = b14Var3.b;
                                } else {
                                    d2 = 0.0d;
                                }
                                Iterator it5 = it2;
                                String.format(locale3, str2, Arrays.copyOf(new Object[]{new Double(d2)}, 1));
                                if (b14Var3 != null) {
                                    new Integer(b14Var3.c);
                                }
                                it2 = it5;
                                tk0Var2 = tk0Var2;
                            }
                            tk0Var = tk0Var2;
                            concurrentHashMap.put(str3, ic0.i0(list10, list11));
                            qw2VarD = d(z2, d14Var5, list2, ic0.i0(list23, list12));
                            d14Var = d14Var5;
                        } else {
                            d14Var = d14Var3;
                            tk0Var = tk0Var;
                            df1Var5 = df1Var4;
                        }
                        df1Var2 = df1Var5;
                    }
                    str5 = str5;
                    if (xv1.a(playerActivity.r6, str5)) {
                    }
                    playerActivity.x6 = false;
                    return pu4Var;
                }
                if (i == 3) {
                    long j8 = this.W;
                    qw2 qw2Var4 = (qw2) this.V;
                    list5 = this.U;
                    List list24 = this.T;
                    df1Var2 = this.S;
                    d14Var2 = (d14) this.R;
                    sk0Var3 = (sk0) this.Y;
                    try {
                        o56.d(obj);
                        list2 = list13;
                        qw2VarD = qw2Var4;
                        str = "subtitle_auto_sync";
                        j = j4;
                        objInvoke = obj;
                        str5 = str5;
                        z2 = z2;
                        concurrentHashMap = concurrentHashMap2;
                        tk0Var = tk0Var4;
                        list3 = list24;
                        j3 = j8;
                        str2 = "%.2f";
                        str3 = str6;
                        try {
                            objA = (List) objInvoke;
                        } catch (Throwable th3) {
                            th = th3;
                            objA = o56.a(th);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        list2 = list13;
                        qw2VarD = qw2Var4;
                        str = "subtitle_auto_sync";
                        j = j4;
                        str5 = str5;
                        z2 = z2;
                        concurrentHashMap = concurrentHashMap2;
                        tk0Var = tk0Var4;
                        list3 = list24;
                        j3 = j8;
                        str2 = "%.2f";
                        str3 = str6;
                        objA = o56.a(th);
                        List list111 = list5;
                        d14 d14Var8 = d14Var2;
                        if (objA instanceof dm3) {
                            objA = j21Var;
                        }
                        list7 = (List) objA;
                        d14Var3 = d14Var8;
                        df1Var4 = df1Var2;
                        list6 = list111;
                        sk0Var2 = sk0Var3;
                        if (list7 == null) {
                            list7 = j21Var;
                        }
                        if (list7.isEmpty()) {
                            List list112 = this.e0;
                            this.Y = sk0Var2;
                            this.R = d14Var3;
                            this.S = df1Var4;
                            this.T = list3;
                            this.U = list6;
                            this.V = list7;
                            this.X = 4;
                            d14Var3.getClass();
                            list8 = list6;
                            df1Var5 = df1Var4;
                            List list25 = list7;
                            d14Var4 = d14Var3;
                            list9 = list3;
                            list10 = list25;
                            long j9 = j3;
                            tk0Var2 = tk0Var;
                            objG3 = l46.g(d14.d(), new p13(list10, playerActivity, j9, d14Var4, list112, (qj0) null), this);
                            if (objG3 == tk0Var2) {
                                return tk0Var2;
                            }
                            list11 = list9;
                            d14Var5 = d14Var4;
                            list12 = list8;
                            List list26 = (List) objG3;
                            it2 = list26.iterator();
                            while (it2.hasNext()) {
                                qw2 qw2Var5 = (qw2) it2.next();
                                k13 k13Var5 = (k13) qw2Var5.R;
                                b14Var3 = (b14) qw2Var5.S;
                                c24.m0(55, k13Var5.c);
                                if (b14Var3 != null) {
                                    new Long(b14Var3.a);
                                }
                                Locale locale4 = Locale.US;
                                if (b14Var3 != null) {
                                    d2 = b14Var3.b;
                                } else {
                                    d2 = 0.0d;
                                }
                                Iterator it6 = it2;
                                String.format(locale4, str2, Arrays.copyOf(new Object[]{new Double(d2)}, 1));
                                if (b14Var3 != null) {
                                    new Integer(b14Var3.c);
                                }
                                it2 = it6;
                                tk0Var2 = tk0Var2;
                            }
                            tk0Var = tk0Var2;
                            concurrentHashMap.put(str3, ic0.i0(list10, list11));
                            qw2VarD = d(z2, d14Var5, list2, ic0.i0(list26, list12));
                            d14Var = d14Var5;
                        } else {
                            d14Var = d14Var3;
                            tk0Var = tk0Var;
                            df1Var5 = df1Var4;
                        }
                        df1Var2 = df1Var5;
                        str5 = str5;
                        if (xv1.a(playerActivity.r6, str5)) {
                        }
                        playerActivity.x6 = false;
                        return pu4Var;
                    }
                    List list113 = list5;
                    d14 d14Var9 = d14Var2;
                    if (objA instanceof dm3) {
                        objA = j21Var;
                    }
                    list7 = (List) objA;
                    d14Var3 = d14Var9;
                    df1Var4 = df1Var2;
                    list6 = list113;
                    sk0Var2 = sk0Var3;
                    if (list7 == null) {
                        list7 = j21Var;
                    }
                    if (list7.isEmpty()) {
                        List list114 = this.e0;
                        this.Y = sk0Var2;
                        this.R = d14Var3;
                        this.S = df1Var4;
                        this.T = list3;
                        this.U = list6;
                        this.V = list7;
                        this.X = 4;
                        d14Var3.getClass();
                        list8 = list6;
                        df1Var5 = df1Var4;
                        List list27 = list7;
                        d14Var4 = d14Var3;
                        list9 = list3;
                        list10 = list27;
                        long j10 = j3;
                        tk0Var2 = tk0Var;
                        objG3 = l46.g(d14.d(), new p13(list10, playerActivity, j10, d14Var4, list114, (qj0) null), this);
                        if (objG3 == tk0Var2) {
                            return tk0Var2;
                        }
                        list11 = list9;
                        d14Var5 = d14Var4;
                        list12 = list8;
                        List list28 = (List) objG3;
                        it2 = list28.iterator();
                        while (it2.hasNext()) {
                            qw2 qw2Var6 = (qw2) it2.next();
                            k13 k13Var6 = (k13) qw2Var6.R;
                            b14Var3 = (b14) qw2Var6.S;
                            c24.m0(55, k13Var6.c);
                            if (b14Var3 != null) {
                                new Long(b14Var3.a);
                            }
                            Locale locale5 = Locale.US;
                            if (b14Var3 != null) {
                                d2 = b14Var3.b;
                            } else {
                                d2 = 0.0d;
                            }
                            Iterator it7 = it2;
                            String.format(locale5, str2, Arrays.copyOf(new Object[]{new Double(d2)}, 1));
                            if (b14Var3 != null) {
                                new Integer(b14Var3.c);
                            }
                            it2 = it7;
                            tk0Var2 = tk0Var2;
                        }
                        tk0Var = tk0Var2;
                        concurrentHashMap.put(str3, ic0.i0(list10, list11));
                        qw2VarD = d(z2, d14Var5, list2, ic0.i0(list28, list12));
                        d14Var = d14Var5;
                    } else {
                        d14Var = d14Var3;
                        tk0Var = tk0Var;
                        df1Var5 = df1Var4;
                    }
                    df1Var2 = df1Var5;
                    str5 = str5;
                    if (xv1.a(playerActivity.r6, str5)) {
                    }
                    playerActivity.x6 = false;
                    return pu4Var;
                }
                if (i == 4) {
                    List list29 = (List) this.V;
                    list12 = this.U;
                    List list30 = this.T;
                    df1 df1Var7 = this.S;
                    d14 d14Var10 = (d14) this.R;
                    o56.d(obj);
                    str5 = str5;
                    df1Var5 = df1Var7;
                    j = j4;
                    concurrentHashMap = concurrentHashMap2;
                    tk0Var2 = tk0Var4;
                    list10 = list29;
                    d14Var5 = d14Var10;
                    str = "subtitle_auto_sync";
                    list2 = list13;
                    z2 = z2;
                    str3 = str6;
                    list11 = list30;
                    objG3 = obj;
                    str2 = "%.2f";
                    List list210 = (List) objG3;
                    it2 = list210.iterator();
                    while (it2.hasNext()) {
                        qw2 qw2Var7 = (qw2) it2.next();
                        k13 k13Var7 = (k13) qw2Var7.R;
                        b14Var3 = (b14) qw2Var7.S;
                        c24.m0(55, k13Var7.c);
                        if (b14Var3 != null) {
                            new Long(b14Var3.a);
                        }
                        Locale locale6 = Locale.US;
                        if (b14Var3 != null) {
                            d2 = b14Var3.b;
                        } else {
                            d2 = 0.0d;
                        }
                        Iterator it8 = it2;
                        String.format(locale6, str2, Arrays.copyOf(new Object[]{new Double(d2)}, 1));
                        if (b14Var3 != null) {
                            new Integer(b14Var3.c);
                        }
                        it2 = it8;
                        tk0Var2 = tk0Var2;
                    }
                    tk0Var = tk0Var2;
                    concurrentHashMap.put(str3, ic0.i0(list10, list11));
                    qw2VarD = d(z2, d14Var5, list2, ic0.i0(list210, list12));
                    d14Var = d14Var5;
                    df1Var2 = df1Var5;
                    str5 = str5;
                    if (xv1.a(playerActivity.r6, str5) || playerActivity.isFinishing() || playerActivity.isDestroyed()) {
                        playerActivity.x6 = false;
                        return pu4Var;
                    }
                    if (playerActivity.T5 || playerActivity.C8 || !xv1.a(playerActivity.G7, str3)) {
                        playerActivity.x6 = false;
                        return pu4Var;
                    }
                    if (qw2VarD == null) {
                        playerActivity.x6 = false;
                        return pu4Var;
                    }
                    k13 k13Var8 = (k13) qw2VarD.R;
                    b14 b14Var4 = (b14) qw2VarD.S;
                    boolean z3 = Math.abs(b14Var4.a) < j;
                    if (b14Var4.b >= d3) {
                        j93 j93Var = j93.a;
                        str4 = str;
                        boolean z4 = j93.v(playerActivity).getBoolean(str4, true);
                        if (z3 && !z4) {
                            c24.m0(50, k13Var8.c);
                            String.format(Locale.US, str2, Arrays.copyOf(new Object[]{new Double(b14Var4.b)}, 1));
                            playerActivity.x6 = false;
                            return pu4Var;
                        }
                        playerActivity.v6 = true;
                        playerActivity.w6 = str3;
                        d14Var.getClass();
                        mk0 mk0VarD2 = d14.d();
                        zm zmVar = new zm(df1Var2, k13Var8, null, 7);
                        this.Y = k13Var8;
                        this.R = b14Var4;
                        this.S = null;
                        this.T = null;
                        this.U = null;
                        this.V = null;
                        this.X = 5;
                        objG4 = l46.g(mk0VarD2, zmVar, this);
                        tk0Var3 = tk0Var;
                        if (objG4 == tk0Var3) {
                            return tk0Var3;
                        }
                        k13Var = k13Var8;
                        b14Var2 = b14Var4;
                    } else {
                        str4 = str;
                    }
                    if (z3) {
                    }
                    playerActivity.v6 = true;
                    playerActivity.w6 = str3;
                    d14Var.getClass();
                    mk0 mk0VarD3 = d14.d();
                    zm zmVar2 = new zm(df1Var2, k13Var8, null, 7);
                    this.Y = k13Var8;
                    this.R = b14Var4;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.V = null;
                    this.X = 5;
                    objG4 = l46.g(mk0VarD3, zmVar2, this);
                    tk0Var3 = tk0Var;
                    if (objG4 == tk0Var3) {
                        return tk0Var3;
                    }
                    k13Var = k13Var8;
                    b14Var2 = b14Var4;
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    b14Var2 = (b14) this.R;
                    k13Var = (k13) this.Y;
                    o56.d(obj);
                    str4 = "subtitle_auto_sync";
                    str2 = "%.2f";
                    j = j4;
                    objG4 = obj;
                }
            }
            int iIntValue = ((Number) objG4).intValue();
            if (!xv1.a(playerActivity.r6, str5) || playerActivity.isFinishing() || playerActivity.isDestroyed()) {
                playerActivity.x6 = false;
                return pu4Var;
            }
            if (iIntValue != playerActivity.q6 && !xv1.a(k13Var.c, "on screen")) {
                c24.m0(70, k13Var.c);
                playerActivity.B0(k13Var.a);
                playerActivity.N1 = true;
            }
            if (Math.abs(b14Var2.a) < j || b14Var2.b < d3) {
                z = false;
            } else {
                j93 j93Var2 = j93.a;
                if (j93.v(playerActivity).getBoolean(str4, true)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            playerActivity.J7 = 1.0d;
            playerActivity.I7 = z ? -b14Var2.a : 0L;
            playerActivity.u5();
            playerActivity.r5();
            playerActivity.Q3();
            playerActivity.A8 = false;
            playerActivity.g8 = true;
            playerActivity.O7 = true;
            String.format(Locale.US, str2, Arrays.copyOf(new Object[]{new Double(b14Var2.b)}, 1));
            mi3 mi3Var = PlayerActivity.b9;
            playerActivity.x6 = false;
            return pu4Var;
            List list31 = (List) objG;
            g71 g71Var = playerActivity.t0;
            duration = g71Var != null ? g71Var.getDuration() : 0L;
            List list32 = this.e0;
            this.Y = sk0Var;
            this.R = d14Var;
            this.S = df1Var;
            this.T = list;
            this.W = duration;
            List list33 = list;
            this.X = 2;
            d14Var.getClass();
            list2 = list13;
            str = "subtitle_auto_sync";
            j = j4;
            df1 df1Var8 = df1Var;
            sk0 sk0Var7 = sk0Var;
            str2 = "%.2f";
            str3 = str6;
            objG2 = l46.g(d14.d(), new p13(list31, playerActivity, duration, d14Var, list32, (qj0) null), this);
            if (objG2 == tk0Var4) {
                return tk0Var4;
            }
            sk0Var2 = sk0Var7;
            list3 = list33;
            df1Var2 = df1Var8;
            list4 = (List) objG2;
            it = list4.iterator();
            while (it.hasNext()) {
                Iterator it9 = it;
                qw2 qw2Var8 = (qw2) it.next();
                ConcurrentHashMap concurrentHashMap4 = concurrentHashMap2;
                k13 k13Var9 = (k13) qw2Var8.R;
                b14Var = (b14) qw2Var8.S;
                tk0 tk0Var6 = tk0Var4;
                c24.m0(60, k13Var9.c);
                if (b14Var != null) {
                    new Long(b14Var.a);
                }
                Locale locale7 = Locale.US;
                if (b14Var != null) {
                    d = b14Var.b;
                } else {
                    d = 0.0d;
                }
                String.format(locale7, str2, Arrays.copyOf(new Object[]{new Double(d)}, 1));
                if (b14Var != null) {
                    new Integer(b14Var.c);
                }
                it = it9;
                concurrentHashMap2 = concurrentHashMap4;
                tk0Var4 = tk0Var6;
                duration = duration;
            }
            j2 = duration;
            concurrentHashMap = concurrentHashMap2;
            tk0Var = tk0Var4;
            qw2VarD = d(z2, d14Var, list2, list4);
            if (qw2VarD != null) {
            }
            df1Var3 = (df1) playerActivity.o6.remove(str3);
            if (df1Var3 != null) {
                this.Y = sk0Var2;
                this.R = d14Var;
                this.S = df1Var2;
                this.T = list3;
                this.U = list4;
                this.V = qw2VarD;
                j3 = j2;
                this.W = j3;
                this.X = 3;
                objInvoke = df1Var3.invoke(this);
                tk0Var = tk0Var;
                if (objInvoke == tk0Var) {
                    return tk0Var;
                }
                d14Var2 = d14Var;
                sk0Var3 = sk0Var2;
                list5 = list4;
                objA = (List) objInvoke;
                List list115 = list5;
                d14 d14Var11 = d14Var2;
                if (objA instanceof dm3) {
                    objA = j21Var;
                }
                list7 = (List) objA;
                d14Var3 = d14Var11;
                df1Var4 = df1Var2;
                list6 = list115;
                sk0Var2 = sk0Var3;
            } else {
                tk0Var = tk0Var;
                j3 = j2;
                df1Var4 = df1Var2;
                list6 = list4;
                d14Var3 = d14Var;
                list7 = null;
            }
            if (list7 == null) {
                list7 = j21Var;
            }
            if (list7.isEmpty()) {
                List list116 = this.e0;
                this.Y = sk0Var2;
                this.R = d14Var3;
                this.S = df1Var4;
                this.T = list3;
                this.U = list6;
                this.V = list7;
                this.X = 4;
                d14Var3.getClass();
                list8 = list6;
                df1Var5 = df1Var4;
                List list211 = list7;
                d14Var4 = d14Var3;
                list9 = list3;
                list10 = list211;
                long j11 = j3;
                tk0Var2 = tk0Var;
                objG3 = l46.g(d14.d(), new p13(list10, playerActivity, j11, d14Var4, list116, (qj0) null), this);
                if (objG3 == tk0Var2) {
                    return tk0Var2;
                }
                list11 = list9;
                d14Var5 = d14Var4;
                list12 = list8;
                List list212 = (List) objG3;
                it2 = list212.iterator();
                while (it2.hasNext()) {
                    qw2 qw2Var9 = (qw2) it2.next();
                    k13 k13Var10 = (k13) qw2Var9.R;
                    b14Var3 = (b14) qw2Var9.S;
                    c24.m0(55, k13Var10.c);
                    if (b14Var3 != null) {
                        new Long(b14Var3.a);
                    }
                    Locale locale8 = Locale.US;
                    if (b14Var3 != null) {
                        d2 = b14Var3.b;
                    } else {
                        d2 = 0.0d;
                    }
                    Iterator it10 = it2;
                    String.format(locale8, str2, Arrays.copyOf(new Object[]{new Double(d2)}, 1));
                    if (b14Var3 != null) {
                        new Integer(b14Var3.c);
                    }
                    it2 = it10;
                    tk0Var2 = tk0Var2;
                }
                tk0Var = tk0Var2;
                concurrentHashMap.put(str3, ic0.i0(list10, list11));
                qw2VarD = d(z2, d14Var5, list2, ic0.i0(list212, list12));
                d14Var = d14Var5;
            } else {
                d14Var = d14Var3;
                tk0Var = tk0Var;
                df1Var5 = df1Var4;
            }
            df1Var2 = df1Var5;
            str5 = str5;
            if (xv1.a(playerActivity.r6, str5)) {
            }
            playerActivity.x6 = false;
            return pu4Var;
        } catch (Throwable th5) {
            playerActivity.x6 = false;
            throw th5;
        }
    }
}
