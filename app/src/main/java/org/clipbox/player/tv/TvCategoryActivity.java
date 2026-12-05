package org.clipbox.player.tv;

import android.os.Bundle;
import defpackage.bx;
import defpackage.c24;
import defpackage.c60;
import defpackage.di5;
import defpackage.dm3;
import defpackage.e60;
import defpackage.f74;
import defpackage.gm4;
import defpackage.ic0;
import defpackage.j21;
import defpackage.kc0;
import defpackage.km4;
import defpackage.lc4;
import defpackage.lo4;
import defpackage.me4;
import defpackage.mm4;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.sj0;
import defpackage.tk0;
import defpackage.v66;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvCategoryActivity extends lo4 {
    public static final /* synthetic */ int q1 = 0;
    public final f74 k1 = di5.e(new km4(this, 0));
    public final f74 l1 = di5.e(new km4(this, 3));
    public final f74 m1 = di5.e(new km4(this, 1));
    public final f74 n1 = di5.e(new km4(this, 2));
    public final f74 o1 = di5.e(new km4(this, 4));
    public String p1;

    @Override // defpackage.lo4
    public final boolean B() {
        return K() && c24.J(c24.p0(this.C0).toString());
    }

    @Override // defpackage.lo4
    public final boolean D() {
        return K();
    }

    @Override // defpackage.lo4
    public final String F() {
        String string = getString(R.string.tv_empty_category);
        xv1.e(string, "getString(...)");
        return string;
    }

    @Override // defpackage.lo4
    public final List I0() {
        return j21.R;
    }

    @Override // defpackage.lo4
    public final boolean J0() {
        return N0() || O0() != null;
    }

    @Override // defpackage.lo4
    public final boolean K() {
        me4 me4Var = me4.a;
        return me4.s(M0().b, M0().a) != null;
    }

    @Override // defpackage.lo4
    public final boolean L0() {
        String str;
        if (!N0() && !xv1.a(M0().a, "userlist")) {
            if (K()) {
                me4 me4Var = me4.a;
                String str2 = M0().a;
                int i = M0().b;
                xv1.f(str2, "kind");
                lc4 lc4VarS = me4.s(i, str2);
                if (lc4VarS == null || (str = lc4VarS.b) == null || !c24.w(str, "_date.", false)) {
                }
            }
            return false;
        }
        return true;
    }

    public final gm4 M0() {
        return (gm4) this.k1.getValue();
    }

    public final boolean N0() {
        return ((Boolean) this.m1.getValue()).booleanValue();
    }

    public final qw2 O0() {
        return (qw2) this.n1.getValue();
    }

    public final qw2 P0() {
        qw2 qw2VarO0 = O0();
        if (qw2VarO0 != null) {
            qw2 qw2Var = (qw2) qw2VarO0.R;
            qw2 qw2Var2 = (qw2) qw2VarO0.S;
            bx bxVar = this.L0;
            boolean z = bxVar.a;
            if (z && !bxVar.b) {
                return qw2Var;
            }
            if (bxVar.b && !z) {
                return qw2Var2;
            }
        }
        return null;
    }

    @Override // defpackage.lo4
    public final boolean Z() {
        return K();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
    
        if (r0 == r9) goto L97;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e0(int r13, java.lang.String r14, defpackage.qj0 r15) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.tv.TvCategoryActivity.e0(int, java.lang.String, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:77:0x012c A[LOOP:1: B:76:0x012a->B:77:0x012c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.Collection] */
    @Override // defpackage.lo4
    public final Object f0(qj0 qj0Var) {
        mm4 mm4Var;
        int i;
        int i2;
        Throwable th;
        TvCategoryActivity tvCategoryActivity;
        Object objA;
        ?? r8;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        String str;
        if (qj0Var instanceof mm4) {
            mm4Var = (mm4) qj0Var;
            int i3 = mm4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mm4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                mm4Var = new mm4(this, (sj0) qj0Var);
            }
        } else {
            mm4Var = new mm4(this, (sj0) qj0Var);
        }
        Object obj = mm4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = mm4Var.V;
        int i5 = 0;
        Object obj2 = j21.R;
        if (i4 == 0) {
            o56.d(obj);
            if (!K()) {
                return obj2;
            }
            i = (O0() == null || P0() != null) ? 0 : 1;
            qw2 qw2VarP0 = P0();
            if (qw2VarP0 == null) {
                qw2 qw2VarO0 = O0();
                if (qw2VarO0 == null || (qw2VarP0 = (qw2) qw2VarO0.R) == null || i == 0) {
                    qw2VarP0 = null;
                }
                if (qw2VarP0 == null) {
                    qw2VarP0 = new qw2(M0().a, new Integer(M0().b));
                }
            }
            String str2 = (String) qw2VarP0.R;
            int iIntValue = ((Number) qw2VarP0.S).intValue();
            this.p1 = i != 0 ? null : str2;
            ?? r9 = O0() == null ? (List) this.l1.getValue() : obj2;
            if (r9.isEmpty()) {
                try {
                    e60 e60Var = e60.a;
                    mm4Var.R = this;
                    mm4Var.S = i;
                    mm4Var.V = 1;
                    Object objC = e60Var.c(iIntValue, mm4Var, this, str2);
                    if (objC == tk0Var) {
                        return tk0Var;
                    }
                    i2 = i;
                    obj = objC;
                    tvCategoryActivity = this;
                } catch (Throwable th2) {
                    i2 = i;
                    th = th2;
                    tvCategoryActivity = this;
                    objA = o56.a(th);
                }
            } else {
                tvCategoryActivity = this;
                r8 = r9;
            }
            List listP = v66.p(new qw2(tvCategoryActivity.getString(R.string.browse_all_genres), null));
            arrayList = new ArrayList();
            for (Object obj3 : r8) {
                c60 c60Var = (c60) obj3;
                str = c60Var.c;
                if (str == null && !c24.J(str)) {
                    if (i != 0) {
                        me4 me4Var = me4.a;
                        String str3 = c60Var.c;
                        xv1.c(str3);
                        if (me4.F0(str3) != null) {
                        }
                    }
                    arrayList.add(obj3);
                }
            }
            arrayList2 = new ArrayList(kc0.B(arrayList, 10));
            size = arrayList.size();
            while (i5 < size) {
                Object obj4 = arrayList.get(i5);
                i5++;
                c60 c60Var2 = (c60) obj4;
                arrayList2.add(new qw2(c60Var2.b, c60Var2.c));
            }
            return ic0.i0(arrayList2, listP);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2 = mm4Var.S;
        tvCategoryActivity = mm4Var.R;
        try {
            o56.d(obj);
        } catch (Throwable th3) {
            th = th3;
            objA = o56.a(th);
        }
        objA = (List) obj;
        if (!(objA instanceof dm3)) {
            obj2 = objA;
        }
        i = i2;
        r8 = (List) obj2;
        List listP2 = v66.p(new qw2(tvCategoryActivity.getString(R.string.browse_all_genres), null));
        arrayList = new ArrayList();
        while (r2.hasNext()) {
            c60 c60Var3 = (c60) obj3;
            str = c60Var3.c;
            if (str == null) {
            }
        }
        arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        size = arrayList.size();
        while (i5 < size) {
            Object obj5 = arrayList.get(i5);
            i5++;
            c60 c60Var4 = (c60) obj5;
            arrayList2.add(new qw2(c60Var4.b, c60Var4.c));
        }
        return ic0.i0(arrayList2, listP2);
    }

    @Override // defpackage.lo4
    public final boolean i0() {
        if (((String) this.o1.getValue()) == null) {
            return N0() || xv1.a(M0().a, "userlist") || xv1.a(M0().a, "recommended") || O0() != null;
        }
        return false;
    }

    @Override // defpackage.lo4
    public final String j0() {
        return null;
    }

    @Override // defpackage.lo4, defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        f74 f74Var = this.o1;
        String str = (String) f74Var.getValue();
        if (str != null) {
            this.L0 = new bx(str.equals("movies"), str.equals("tv"));
        }
        if (((String) f74Var.getValue()) == null && O0() != null) {
            me4 me4Var = me4.a;
            if (me4.l(M0().b, M0().a) == null) {
                this.L0 = me4.X(M0().a) ? new bx(false, true) : new bx(true, false);
            }
        }
        super.onCreate(bundle);
    }

    @Override // defpackage.lo4
    public final String q0() {
        String stringExtra = getIntent().getStringExtra("tv_category_title");
        return stringExtra == null ? "" : stringExtra;
    }
}
