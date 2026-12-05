package defpackage;

import android.R;
import android.content.res.TypedArray;
import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.mediarouter.app.e;
import androidx.mediarouter.app.f;
import androidx.mediarouter.app.g;
import com.google.android.material.internal.NavigationMenuItemView;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w3 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ w3(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message messageObtain;
        Message message;
        Message message2;
        Message message3;
        int iMax;
        ef2 ef2Var;
        ef2 ef2Var2;
        ef2 ef2Var3;
        switch (this.R) {
            case 0:
                ((o4) this.S).a();
                return;
            case 1:
                i9 i9Var = (i9) this.S;
                if (view == i9Var.i && (message3 = i9Var.k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view != i9Var.l || (message2 = i9Var.n) == null) {
                    messageObtain = (view != i9Var.o || (message = i9Var.q) == null) ? null : Message.obtain(message);
                } else {
                    messageObtain = Message.obtain(message2);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                i9Var.F.obtainMessage(1, i9Var.b).sendToTarget();
                return;
            case 2:
                fv fvVar = (fv) this.S;
                if (fvVar.a0 && fvVar.isShowing()) {
                    if (!fvVar.c0) {
                        TypedArray typedArrayObtainStyledAttributes = fvVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        fvVar.b0 = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        fvVar.c0 = true;
                    }
                    if (fvVar.b0) {
                        fvVar.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                u92 u92Var = (u92) this.S;
                int i = u92Var.P0;
                if (i == 2) {
                    u92Var.K(1);
                    return;
                } else {
                    if (i == 1) {
                        u92Var.K(2);
                        return;
                    }
                    return;
                }
            case 4:
                ((we2) this.S).dismiss();
                return;
            case 5:
                e eVar = (e) this.S;
                df2 df2Var = eVar.d;
                if (df2Var.n0 != null) {
                    df2Var.i0.removeMessages(2);
                }
                df2Var.n0 = eVar.a;
                boolean zIsActivated = view.isActivated();
                boolean z = !zIsActivated;
                if (zIsActivated) {
                    Integer num = (Integer) df2Var.o0.get(eVar.a.c);
                    iMax = num == null ? 1 : Math.max(1, num.intValue());
                } else {
                    iMax = 0;
                }
                eVar.b(z);
                eVar.c.setProgress(iMax);
                eVar.a.j(iMax);
                df2Var.i0.sendEmptyMessageDelayed(2, 500L);
                return;
            case 6:
                ze2 ze2Var = (ze2) this.S;
                vf2 vf2Var = ze2Var.g.j.W;
                tf2 tf2Var = ze2Var.f;
                vf2Var.getClass();
                if (tf2Var == null) {
                    throw new NullPointerException("route must not be null");
                }
                vf2.b();
                qf2 qf2VarC = vf2.c();
                if (!(qf2VarC.u instanceof ff2)) {
                    throw new IllegalStateException("There is no currently selected dynamic group route.");
                }
                qd1 qd1VarB = qf2VarC.t.b(tf2Var);
                if (qd1VarB != null && (ef2Var = (ef2) qd1VarB.S) != null && ef2Var.e) {
                    ((ff2) qf2VarC.u).o(Collections.singletonList(tf2Var.b));
                }
                ze2Var.b.setVisibility(4);
                ze2Var.c.setVisibility(0);
                return;
            case 7:
                g gVar = (g) this.S;
                cf2 cf2Var = gVar.n;
                boolean zC = gVar.c(gVar.a);
                boolean z2 = !zC;
                boolean zE = gVar.a.e();
                if (zC) {
                    vf2 vf2Var2 = cf2Var.j.W;
                    tf2 tf2Var2 = gVar.a;
                    vf2Var2.getClass();
                    if (tf2Var2 == null) {
                        throw new NullPointerException("route must not be null");
                    }
                    vf2.b();
                    qf2 qf2VarC2 = vf2.c();
                    if (!(qf2VarC2.u instanceof ff2)) {
                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                    }
                    qd1 qd1VarB2 = qf2VarC2.t.b(tf2Var2);
                    if (!Collections.unmodifiableList(qf2VarC2.t.u).contains(tf2Var2) || qd1VarB2 == null || ((ef2Var2 = (ef2) qd1VarB2.S) != null && !ef2Var2.c)) {
                        tf2Var2.toString();
                    } else if (Collections.unmodifiableList(qf2VarC2.t.u).size() > 1) {
                        ((ff2) qf2VarC2.u).n(tf2Var2.b);
                    }
                } else {
                    vf2 vf2Var3 = cf2Var.j.W;
                    tf2 tf2Var3 = gVar.a;
                    vf2Var3.getClass();
                    if (tf2Var3 == null) {
                        throw new NullPointerException("route must not be null");
                    }
                    vf2.b();
                    qf2 qf2VarC3 = vf2.c();
                    if (!(qf2VarC3.u instanceof ff2)) {
                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                    }
                    qd1 qd1VarB3 = qf2VarC3.t.b(tf2Var3);
                    if (Collections.unmodifiableList(qf2VarC3.t.u).contains(tf2Var3) || qd1VarB3 == null || (ef2Var3 = (ef2) qd1VarB3.S) == null || !ef2Var3.d) {
                        tf2Var3.toString();
                    } else {
                        ((ff2) qf2VarC3.u).m(tf2Var3.b);
                    }
                }
                gVar.d(z2, !zE);
                if (zE) {
                    List listUnmodifiableList = Collections.unmodifiableList(cf2Var.j.Z.u);
                    for (tf2 tf2Var4 : Collections.unmodifiableList(gVar.a.u)) {
                        if (listUnmodifiableList.contains(tf2Var4) != z2) {
                            e eVar2 = (e) cf2Var.j.m0.get(tf2Var4.c);
                            if (eVar2 instanceof g) {
                                ((g) eVar2).d(z2, true);
                            }
                        }
                    }
                }
                df2 df2Var2 = cf2Var.j;
                tf2 tf2Var5 = gVar.a;
                List listUnmodifiableList2 = Collections.unmodifiableList(df2Var2.Z.u);
                int iMax2 = Math.max(1, listUnmodifiableList2.size());
                if (tf2Var5.e()) {
                    Iterator it = Collections.unmodifiableList(tf2Var5.u).iterator();
                    while (it.hasNext()) {
                        if (listUnmodifiableList2.contains((tf2) it.next()) != z2) {
                            iMax2 += !zC ? 1 : -1;
                        }
                    }
                } else {
                    iMax2 += zC ? -1 : 1;
                }
                boolean z3 = df2Var2.J0 && Collections.unmodifiableList(df2Var2.Z.u).size() > 1;
                boolean z4 = df2Var2.J0 && iMax2 >= 2;
                if (z3 != z4) {
                    androidx.recyclerview.widget.g gVarI = df2Var2.j0.I(0);
                    if (gVarI instanceof f) {
                        f fVar = (f) gVarI;
                        cf2Var.a(z4 ? fVar.f : 0, fVar.itemView);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
                qp2 qp2Var = (qp2) this.S;
                ip2 ip2Var = qp2Var.V;
                boolean z5 = true;
                if (ip2Var != null) {
                    ip2Var.c = true;
                }
                dk2 itemData = navigationMenuItemView.getItemData();
                boolean zQ = qp2Var.T.q(itemData, qp2Var, 0);
                if (itemData != null && itemData.isCheckable() && zQ) {
                    qp2Var.V.b(itemData);
                } else {
                    z5 = false;
                }
                ip2 ip2Var2 = qp2Var.V;
                if (ip2Var2 != null) {
                    ip2Var2.c = false;
                }
                if (z5) {
                    qp2Var.j();
                    return;
                }
                return;
            default:
                ei4 ei4Var = ((Toolbar) this.S).G0;
                dk2 dk2Var = ei4Var == null ? null : ei4Var.S;
                if (dk2Var != null) {
                    dk2Var.collapseActionView();
                    return;
                }
                return;
        }
    }
}
