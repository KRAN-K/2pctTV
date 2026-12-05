package defpackage;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ae4 extends v54 implements rf1 {
    public String R;
    public String S;
    public Object T;
    public Serializable U;
    public Object V;
    public Object W;
    public String X;
    public int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ boolean d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae4(int i, qj0 qj0Var, String str, boolean z) {
        super(2, qj0Var);
        this.b0 = str;
        this.c0 = i;
        this.d0 = z;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    /* JADX WARN: Code duplicated, block: B:54:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object d(sk0 sk0Var, String str, sj0 sj0Var) throws UnsupportedEncodingException {
        yd4 yd4Var;
        Object objA;
        String str2;
        List list;
        ArrayList arrayList;
        TmdbMovie tmdbMovie;
        if (sj0Var instanceof yd4) {
            yd4Var = (yd4) sj0Var;
            int i = yd4Var.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                yd4Var.U = i - Integer.MIN_VALUE;
            } else {
                yd4Var = new yd4(sj0Var);
            }
        } else {
            yd4Var = new yd4(sj0Var);
        }
        yd4 yd4Var2 = yd4Var;
        Object objH = yd4Var2.T;
        tk0 tk0Var = tk0.R;
        int i2 = yd4Var2.U;
        try {
            if (i2 == 0) {
                o56.d(objH);
                String strEncode = URLEncoder.encode(str, "UTF-8");
                me4 me4Var = me4.a;
                String strP = cd2.p("&query=", strEncode, "&page=1");
                yd4Var2.R = sk0Var;
                yd4Var2.S = str;
                yd4Var2.U = 1;
                objH = me4.H(me4Var, "/search/multi", strP, null, 0, yd4Var2, 12);
                if (objH != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 == 1) {
                str = (String) yd4Var2.S;
                o56.d(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) yd4Var2.S;
                str2 = (String) yd4Var2.R;
                o56.d(objH);
            }
            arrayList = new ArrayList();
            for (Object obj : list) {
                tmdbMovie = (TmdbMovie) obj;
                me4 me4Var2 = me4.a;
                if (me4.w0(tmdbMovie.getMediaType(), tmdbMovie.getId(), true)) {
                    arrayList.add(obj);
                }
            }
            return ic0.o0(d76.a(new hp(str2, 8), new hp(str2, 9)), arrayList);
            fc4 fc4Var = fc4.a;
            objA = fc4.a(str);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        tw1 tw1Var = (tw1) objH;
        String lowerCase = c24.p0(str).toString().toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        if (objA instanceof dm3) {
            objA = "";
        }
        String str3 = (String) objA;
        me4 me4Var3 = me4.a;
        List listL0 = me4.l0(tw1Var, null);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listL0) {
            TmdbMovie tmdbMovie2 = (TmdbMovie) obj2;
            if (jc0.v("movie", "tv").contains(tmdbMovie2.getMediaType()) && tmdbMovie2.getPosterPath() != null && me4.R(tmdbMovie2, 0, 4) && me4.d(tmdbMovie2, str3)) {
                arrayList2.add(obj2);
            }
        }
        me4 me4Var4 = me4.a;
        yd4Var2.R = lowerCase;
        yd4Var2.S = arrayList2;
        yd4Var2.U = 2;
        if (me4.a(arrayList2, yd4Var2) != tk0Var) {
            str2 = lowerCase;
            list = arrayList2;
            arrayList = new ArrayList();
            while (r12.hasNext()) {
                tmdbMovie = (TmdbMovie) obj;
                me4 me4Var5 = me4.a;
                if (me4.w0(tmdbMovie.getMediaType(), tmdbMovie.getId(), true)) {
                    arrayList.add(obj);
                }
            }
            return ic0.o0(d76.a(new hp(str2, 8), new hp(str2, 9)), arrayList);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(LinkedHashSet linkedHashSet, int i, sk0 sk0Var, String str, List list, sj0 sj0Var) throws UnsupportedEncodingException {
        zd4 zd4Var;
        if (sj0Var instanceof zd4) {
            zd4Var = (zd4) sj0Var;
            int i2 = zd4Var.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zd4Var.T = i2 - Integer.MIN_VALUE;
            } else {
                zd4Var = new zd4(sj0Var);
            }
        } else {
            zd4Var = new zd4(sj0Var);
        }
        Object objD = zd4Var.S;
        tk0 tk0Var = tk0.R;
        int i3 = zd4Var.T;
        if (i3 == 0) {
            o56.d(objD);
            if (!c24.J(str) && linkedHashSet.size() < i) {
                if (list == null) {
                    zd4Var.R = linkedHashSet;
                    zd4Var.T = 1;
                    objD = d(sk0Var, str, zd4Var);
                    if (objD == tk0Var) {
                        return tk0Var;
                    }
                }
                for (TmdbMovie tmdbMovie : list) {
                    if (!c24.J(tmdbMovie.getTitle())) {
                        linkedHashSet.add(tmdbMovie.getTitle());
                    }
                }
            }
            return pu4.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        linkedHashSet = zd4Var.R;
        o56.d(objD);
        list = (List) objD;
        while (r5.hasNext()) {
            if (!c24.J(tmdbMovie.getTitle())) {
                linkedHashSet.add(tmdbMovie.getTitle());
            }
        }
        return pu4.a;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        ae4 ae4Var = new ae4(this.c0, qj0Var, this.b0, this.d0);
        ae4Var.a0 = obj;
        return ae4Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((ae4) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x031d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0332  */
    /* JADX WARN: Code duplicated, block: B:110:0x034a  */
    /* JADX WARN: Code duplicated, block: B:120:0x036e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0380  */
    /* JADX WARN: Code duplicated, block: B:129:0x039f  */
    /* JADX WARN: Code duplicated, block: B:134:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:143:0x0357 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x03c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0393 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x037a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x03af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0289 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x020e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x01da  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:54:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0205  */
    /* JADX WARN: Code duplicated, block: B:63:0x022a  */
    /* JADX WARN: Code duplicated, block: B:67:0x023f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0258  */
    /* JADX WARN: Code duplicated, block: B:73:0x026a  */
    /* JADX WARN: Code duplicated, block: B:75:0x027c  */
    /* JADX WARN: Code duplicated, block: B:82:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:86:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:89:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0302 A[PHI: r0 r2 r3 r13 r14 r16
  0x0302: PHI (r0v46 java.util.LinkedHashSet) = (r0v43 java.util.LinkedHashSet), (r0v43 java.util.LinkedHashSet), (r0v47 java.util.LinkedHashSet) binds: [B:88:0x02db, B:90:0x02e1, B:95:0x02fe] A[DONT_GENERATE, DONT_INLINE]
  0x0302: PHI (r2v31 sk0) = (r2v27 sk0), (r2v27 sk0), (r2v34 sk0) binds: [B:88:0x02db, B:90:0x02e1, B:95:0x02fe] A[DONT_GENERATE, DONT_INLINE]
  0x0302: PHI (r3v31 java.lang.String) = (r3v27 java.lang.String), (r3v27 java.lang.String), (r3v39 java.lang.String) binds: [B:88:0x02db, B:90:0x02e1, B:95:0x02fe] A[DONT_GENERATE, DONT_INLINE]
  0x0302: PHI (r13v17 java.lang.String) = (r13v15 java.lang.String), (r13v15 java.lang.String), (r13v18 java.lang.String) binds: [B:88:0x02db, B:90:0x02e1, B:95:0x02fe] A[DONT_GENERATE, DONT_INLINE]
  0x0302: PHI (r14v27 java.lang.String) = (r14v25 java.lang.String), (r14v25 java.lang.String), (r14v28 java.lang.String) binds: [B:88:0x02db, B:90:0x02e1, B:95:0x02fe] A[DONT_GENERATE, DONT_INLINE]
  0x0302: PHI (r16v10 int) = (r16v8 int), (r16v8 int), (r16v11 int) binds: [B:88:0x02db, B:90:0x02e1, B:95:0x02fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x0308  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0181, code lost:
    
        if (r0 == r6) goto L109;
     */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object, java.util.Map] */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 996
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
