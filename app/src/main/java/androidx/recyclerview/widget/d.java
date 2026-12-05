package androidx.recyclerview.widget;

import android.view.View;
import defpackage.b11;
import defpackage.c90;
import defpackage.kj4;
import defpackage.ru0;
import defpackage.ze1;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public ze1 a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(g gVar) {
        int i = gVar.mFlags;
        if (!gVar.isInvalid() && (i & 4) == 0) {
            gVar.getOldPosition();
            gVar.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(g gVar, g gVar2, ru0 ru0Var, ru0 ru0Var2);

    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    public final void c(g gVar) {
        ze1 ze1Var = this.a;
        if (ze1Var != null) {
            RecyclerView recyclerView = (RecyclerView) ze1Var.S;
            boolean z = true;
            gVar.setIsRecyclable(true);
            if (gVar.mShadowedHolder != null && gVar.mShadowingHolder == null) {
                gVar.mShadowedHolder = null;
            }
            gVar.mShadowingHolder = null;
            if (gVar.shouldBeKeptAsChild()) {
                return;
            }
            View view = gVar.itemView;
            f fVar = recyclerView.T;
            recyclerView.o0();
            kj4 kj4Var = recyclerView.W;
            c90 c90Var = (c90) kj4Var.U;
            b11 b11Var = (b11) kj4Var.T;
            int i = kj4Var.S;
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
                }
                try {
                    kj4Var.S = 2;
                    int iIndexOfChild = ((RecyclerView) b11Var.S).indexOfChild(view);
                    if (iIndexOfChild == -1) {
                        kj4Var.O(view);
                    } else if (c90Var.C(iIndexOfChild)) {
                        c90Var.E(iIndexOfChild);
                        kj4Var.O(view);
                        b11Var.L(iIndexOfChild);
                    } else {
                        kj4Var.S = 0;
                    }
                    kj4Var.S = 0;
                    if (z) {
                        g gVarN = RecyclerView.N(view);
                        fVar.m(gVarN);
                        fVar.j(gVarN);
                        if (RecyclerView.u1) {
                            Objects.toString(view);
                            recyclerView.toString();
                        }
                    }
                    recyclerView.p0(!z);
                    if (z && gVar.isTmpDetached()) {
                        recyclerView.removeDetachedView(gVar.itemView, false);
                        return;
                    }
                } catch (Throwable th) {
                    kj4Var.S = 0;
                    throw th;
                }
            }
            if (((View) kj4Var.W) != view) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
            }
            z = false;
            if (z) {
                g gVarN2 = RecyclerView.N(view);
                fVar.m(gVarN2);
                fVar.j(gVarN2);
                if (RecyclerView.u1) {
                    Objects.toString(view);
                    recyclerView.toString();
                }
            }
            recyclerView.p0(!z);
            if (z) {
            }
        }
    }

    public abstract void d(g gVar);

    public abstract void e();

    public abstract boolean f();
}
