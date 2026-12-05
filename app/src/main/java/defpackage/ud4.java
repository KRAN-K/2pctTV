package defpackage;

import android.view.View;
import androidx.leanback.widget.VerticalGridView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ud4 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud4(int i, qj0 qj0Var, df1 df1Var, String str, boolean z) {
        super(2, qj0Var);
        this.W = i;
        this.V = z;
        this.U = str;
        this.X = df1Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                ud4 ud4Var = new ud4(this.W, qj0Var, (df1) this.X, this.U, this.V);
                ud4Var.T = obj;
                return ud4Var;
            default:
                ud4 ud4Var2 = new ud4((lo4) this.X, this.U, this.V, this.W, qj0Var);
                ud4Var2.T = obj;
                return ud4Var2;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((ud4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:162:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:166:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:169:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:171:0x02d8 A[LOOP:3: B:167:0x02c8->B:171:0x02d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0326  */
    /* JADX WARN: Code duplicated, block: B:194:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0147  */
    /* JADX WARN: Instruction removed from duplicated block: B:177:0x0326, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [sk0] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        at0 at0VarA;
        Object objB;
        List list;
        List list2;
        Object objL;
        ArrayList arrayList;
        int i;
        Map mapK;
        ArrayList arrayList2;
        ArrayList arrayList3;
        TmdbMovie tmdbMovie;
        int i2;
        Object objA;
        ?? r3;
        Integer num;
        String strC0;
        VerticalGridView verticalGridViewU;
        View viewE;
        View currentFocus;
        Object objE0;
        Object obj2 = "call to 'resume' before 'invoke' with coroutine";
        boolean zO = true;
        int i3 = 2;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 == 1) {
                        at0VarA = (at0) this.T;
                        o56.d(obj);
                        objB = obj;
                    } else {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list = (List) this.T;
                        o56.d(obj);
                        objL = obj;
                    }
                    list2 = (List) objL;
                    if (list2 == null) {
                        list2 = j21.R;
                    }
                    if (list2.isEmpty()) {
                        return list;
                    }
                    arrayList = new ArrayList(kc0.B(list2, 10));
                    i = 0;
                    for (Object obj3 : list2) {
                        i2 = i + 1;
                        if (i >= 0) {
                            jc0.A();
                            throw null;
                        }
                        qw2 qw2Var = (qw2) obj3;
                        TmdbMovie tmdbMovie2 = (TmdbMovie) qw2Var.R;
                        arrayList.add(new qw2(cd2.m(tmdbMovie2.getId(), tmdbMovie2.getMediaType(), ":"), new Long((((long) ((Number) qw2Var.S).intValue()) * ((long) 100)) + ((long) i))));
                        i = i2;
                    }
                    mapK = q82.k(arrayList);
                    arrayList2 = new ArrayList();
                    arrayList3 = new ArrayList();
                    for (Object obj4 : list) {
                        tmdbMovie = (TmdbMovie) obj4;
                        if (mapK.containsKey(tmdbMovie.getMediaType() + ":" + tmdbMovie.getId())) {
                            arrayList2.add(obj4);
                        } else {
                            arrayList3.add(obj4);
                        }
                    }
                    return ic0.i0(arrayList3, ic0.o0(new dx(mapK, 16), arrayList2));
                }
                o56.d(obj);
                at0VarA = (this.W != 1 || this.V) ? null : l46.a((sk0) this.T, null, new eu0(this.U, (qj0) null, 5), 3);
                me4 me4Var = me4.a;
                String str = this.U;
                int i5 = this.W;
                boolean z = this.V;
                df1 df1Var = (df1) this.X;
                this.T = at0VarA;
                this.S = 1;
                objB = e86.b(new wd4(i5, null, df1Var, str, z), this);
                if (objB == tk0Var) {
                    return tk0Var;
                }
                List list3 = (List) objB;
                if (at0VarA != null) {
                    this.T = list3;
                    this.S = 2;
                    objL = at0VarA.L(this);
                    if (objL == tk0Var) {
                        return tk0Var;
                    }
                    list = list3;
                    list2 = (List) objL;
                } else {
                    list = list3;
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = j21.R;
                }
                if (list2.isEmpty()) {
                    return list;
                }
                arrayList = new ArrayList(kc0.B(list2, 10));
                i = 0;
                while (r2.hasNext()) {
                    i2 = i + 1;
                    if (i >= 0) {
                        jc0.A();
                        throw null;
                    }
                    qw2 qw2Var2 = (qw2) obj3;
                    TmdbMovie tmdbMovie3 = (TmdbMovie) qw2Var2.R;
                    arrayList.add(new qw2(cd2.m(tmdbMovie3.getId(), tmdbMovie3.getMediaType(), ":"), new Long((((long) ((Number) qw2Var2.S).intValue()) * ((long) 100)) + ((long) i))));
                    i = i2;
                }
                mapK = q82.k(arrayList);
                arrayList2 = new ArrayList();
                arrayList3 = new ArrayList();
                while (r0.hasNext()) {
                    tmdbMovie = (TmdbMovie) obj4;
                    if (mapK.containsKey(tmdbMovie.getMediaType() + ":" + tmdbMovie.getId())) {
                        arrayList2.add(obj4);
                    } else {
                        arrayList3.add(obj4);
                    }
                }
                return ic0.i0(arrayList3, ic0.o0(new dx(mapK, 16), arrayList2));
            default:
                int i6 = this.W;
                String str2 = this.U;
                boolean z2 = this.V;
                pu4 pu4Var = pu4.a;
                lo4 lo4Var = (lo4) this.X;
                ArrayList arrayList4 = lo4Var.B0;
                ArrayList arrayList5 = lo4Var.A0;
                tk0 tk0Var2 = tk0.R;
                int i7 = this.S;
                try {
                    if (i7 == 0) {
                        o56.d(obj);
                        Object obj5 = (sk0) this.T;
                        this.T = obj5;
                        this.S = 1;
                        objE0 = lo4Var.e0(i6, str2, this);
                        obj2 = obj5;
                        if (objE0 == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i7 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj6 = (sk0) this.T;
                        o56.d(obj);
                        objE0 = obj;
                        obj2 = obj6;
                    }
                    objA = (List) objE0;
                    r3 = obj2;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                    r3 = obj2;
                }
                if (!e86.c(r3)) {
                    return pu4Var;
                }
                Object obj7 = j21.R;
                boolean z3 = objA instanceof dm3;
                if (z3) {
                    objA = obj7;
                }
                List list4 = (List) objA;
                if (lo4Var.isFinishing() || lo4Var.isDestroyed() || !xv1.a(str2, lo4Var.U0)) {
                    return pu4Var;
                }
                lo4Var.e1 = z3 || (z2 && list4.isEmpty() && me4.p0(me4.a));
                if (list4.isEmpty()) {
                    lo4Var.a1 = true;
                    num = null;
                } else {
                    int size = arrayList5.size();
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj8 = arrayList4.get(i8);
                        i8++;
                        hashSet.add(lo4.c0((TmdbMovie) obj8));
                    }
                    num = null;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj9 : list4) {
                        if (hashSet.add(lo4.c0((TmdbMovie) obj9))) {
                            arrayList6.add(obj9);
                        }
                    }
                    arrayList4.addAll(arrayList6);
                    lo4Var.Z0 = i6 + 1;
                    if (arrayList6.isEmpty()) {
                        lo4Var.a1 = true;
                    } else if (lo4Var.w()) {
                        arrayList5.addAll(arrayList6);
                        rq4 rq4Var = lo4Var.S0;
                        if (rq4Var == null) {
                            xv1.q("adapter");
                            throw null;
                        }
                        rq4Var.notifyItemRangeInserted(size, arrayList6.size());
                    } else {
                        View currentFocus2 = lo4Var.getCurrentFocus();
                        boolean z4 = ((currentFocus2 == null || (viewE = (verticalGridViewU = lo4Var.U()).E(currentFocus2)) == null) ? null : verticalGridViewU.M(viewE)) != null;
                        TmdbMovie tmdbMovie4 = (TmdbMovie) ic0.W(lo4Var.T(), arrayList5);
                        if (tmdbMovie4 == null) {
                            strC0 = null;
                        } else {
                            if (!z4) {
                                tmdbMovie4 = null;
                            }
                            if (tmdbMovie4 != null) {
                                strC0 = lo4.c0(tmdbMovie4);
                            } else {
                                strC0 = null;
                            }
                        }
                        lo4Var.x();
                        int i9 = -1;
                        if (strC0 != null) {
                            int size3 = arrayList5.size();
                            int i10 = 0;
                            int i11 = 0;
                            while (i11 < size3) {
                                Object obj10 = arrayList5.get(i11);
                                i11++;
                                if (xv1.a(lo4.c0((TmdbMovie) obj10), strC0)) {
                                    i9 = i10;
                                } else {
                                    i10++;
                                }
                            }
                        }
                        if (i9 >= 0) {
                            lo4Var.N(i9);
                        }
                    }
                    lo4Var.J();
                }
                lo4Var.B0();
                if (z2 && lo4Var.e1 && !lo4Var.isFinishing() && !lo4Var.isDestroyed() && !wg0.b(lo4Var, new fo4(lo4Var, 3))) {
                    String string = lo4Var.getString(R.string.detail_failed_load);
                    xv1.e(string, "getString(...)");
                    String string2 = lo4Var.getString(R.string.retry);
                    xv1.e(string2, "getString(...)");
                    df6.r(lo4Var, string, null, null, string2, new fo4(lo4Var, 2), lo4Var.getString(R.string.dismiss), null, null, null, null, 3980);
                }
                Integer num2 = lo4Var.h1;
                if (!z2) {
                    num2 = num;
                }
                if (num2 != null) {
                    lo4Var.h1 = num;
                    if (arrayList5.isEmpty()) {
                        lo4Var.R();
                        return pu4Var;
                    }
                    lo4Var.N(q46.d(num2.intValue(), 0, arrayList5.size() - 1));
                    return pu4Var;
                }
                if (z2 && lo4Var.c1) {
                    lo4Var.c1 = false;
                    return pu4Var;
                }
                if (!z2) {
                    return pu4Var;
                }
                if (lo4Var.i1 && (currentFocus = lo4Var.getCurrentFocus()) != null) {
                    boolean z5 = xn4.a;
                    zO = xn4.o(currentFocus, lo4Var.W());
                }
                if (!zO) {
                    return pu4Var;
                }
                if (arrayList5.isEmpty()) {
                    lo4Var.R();
                    return pu4Var;
                }
                lo4Var.U().post(new bo4(lo4Var, i3));
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud4(lo4 lo4Var, String str, boolean z, int i, qj0 qj0Var) {
        super(2, qj0Var);
        this.X = lo4Var;
        this.U = str;
        this.V = z;
        this.W = i;
    }
}
