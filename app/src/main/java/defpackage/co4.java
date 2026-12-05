package defpackage;

import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class co4 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ lo4 S;

    public /* synthetic */ co4(lo4 lo4Var, int i) {
        this.R = i;
        this.S = lo4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                lo4 lo4Var = this.S;
                String string = lo4Var.getString(R.string.filter_title);
                xv1.e(string, "getString(...)");
                v01.A(lo4Var, string, ex.e(lo4Var), lo4Var.H0.ordinal(), null, null, null, new jo4(lo4Var, 0), 240);
                return;
            case 1:
                lo4 lo4Var2 = this.S;
                if (lo4Var2.g1 == null && lo4Var2.B0.isEmpty() && lo4Var2.A()) {
                    return;
                }
                if (lo4Var2.g1 != null) {
                    lo4Var2.C0();
                    return;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                lo4Var2.g1 = linkedHashSet;
                rq4 rq4Var = lo4Var2.S0;
                if (rq4Var == null) {
                    xv1.q("adapter");
                    throw null;
                }
                rq4Var.c = linkedHashSet;
                rq4Var.notifyDataSetChanged();
                lo4Var2.s0();
                lo4Var2.U().requestFocus();
                return;
            case 2:
                lo4 lo4Var3 = this.S;
                xv1.f(lo4Var3, "this$0");
                lo4Var3.G();
                ImageView imageView = lo4Var3.y0;
                if (imageView != null) {
                    imageView.requestFocus();
                    return;
                }
                return;
            case 3:
                bf1 bf1VarD0 = this.S.d0();
                if (bf1VarD0 != null) {
                    ((hp4) bf1VarD0).invoke();
                    return;
                }
                return;
            case 4:
                lo4 lo4Var4 = this.S;
                xv1.f(lo4Var4, "this$0");
                lo4Var4.L0 = lo4Var4.L0.b();
                lo4Var4.t0();
                lo4Var4.C(lo4Var4.J0(), true);
                return;
            case 5:
                lo4 lo4Var5 = this.S;
                xv1.f(lo4Var5, "this$0");
                lo4Var5.L0 = lo4Var5.L0.c();
                lo4Var5.t0();
                lo4Var5.C(lo4Var5.J0(), true);
                return;
            case 6:
                lo4 lo4Var6 = this.S;
                l46.c(pi5.a(lo4Var6), null, new io4(lo4Var6, null, 0), 3);
                return;
            case 7:
                lo4 lo4Var7 = this.S;
                ArrayList arrayListF = ex.f(lo4Var7);
                int size = arrayListF.size();
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        Object obj = arrayListF.get(i3);
                        i3++;
                        if (!xv1.a(((qw2) obj).S, lo4Var7.I0)) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                int i4 = i2 < 0 ? 0 : i2;
                String string2 = lo4Var7.getString(R.string.browse_year);
                xv1.e(string2, "getString(...)");
                ArrayList arrayList = new ArrayList(kc0.B(arrayListF, 10));
                int size2 = arrayListF.size();
                while (i < size2) {
                    Object obj2 = arrayListF.get(i);
                    i++;
                    arrayList.add((String) ((qw2) obj2).R);
                }
                v01.A(lo4Var7, string2, arrayList, i4, null, null, null, new ho4(i4, lo4Var7, arrayListF, 1), 240);
                return;
            default:
                lo4 lo4Var8 = this.S;
                ArrayList arrayListC = ex.c(lo4Var8);
                int size3 = arrayListC.size();
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    if (i6 < size3) {
                        Object obj3 = arrayListC.get(i6);
                        i6++;
                        if (!xv1.a(((qw2) obj3).S, lo4Var8.J0)) {
                            i5++;
                        }
                    } else {
                        i5 = -1;
                    }
                }
                if (i5 < 0) {
                    i5 = 0;
                }
                String string3 = lo4Var8.getString(R.string.browse_country);
                xv1.e(string3, "getString(...)");
                int i7 = 0;
                ArrayList arrayList2 = new ArrayList(kc0.B(arrayListC, 10));
                int size4 = arrayListC.size();
                while (i7 < size4) {
                    Object obj4 = arrayListC.get(i7);
                    i7++;
                    arrayList2.add((String) ((qw2) obj4).R);
                }
                v01.A(lo4Var8, string3, arrayList2, i5, null, null, null, new ho4(i5, lo4Var8, arrayListC, 0), 240);
                return;
        }
    }
}
