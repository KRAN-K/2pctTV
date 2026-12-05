package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentContainerView;
import com.google.ads.interactivemedia.v3.impl.data.zzck;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ce1 {
    public final k65 a;
    public final r74 b;
    public final ed1 c;
    public boolean d = false;
    public int e = -1;

    public ce1(k65 k65Var, r74 r74Var, ed1 ed1Var) {
        this.a = k65Var;
        this.b = r74Var;
        this.c = ed1Var;
    }

    public final void a() {
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        Bundle bundle = ed1Var.S;
        ed1Var.k0.L();
        ed1Var.R = 3;
        ed1Var.t0 = false;
        ed1Var.p();
        if (!ed1Var.t0) {
            throw new k44("Fragment " + ed1Var + " did not call through to super.onActivityCreated()");
        }
        if (ud1.F(3)) {
            ed1Var.toString();
        }
        View view = ed1Var.v0;
        if (view != null) {
            Bundle bundle2 = ed1Var.S;
            SparseArray<Parcelable> sparseArray = ed1Var.T;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                ed1Var.T = null;
            }
            if (ed1Var.v0 != null) {
                ed1Var.E0.U.j(ed1Var.U);
                ed1Var.U = null;
            }
            ed1Var.t0 = false;
            ed1Var.B(bundle2);
            if (!ed1Var.t0) {
                throw new k44("Fragment " + ed1Var + " did not call through to super.onViewStateRestored()");
            }
            if (ed1Var.v0 != null) {
                ed1Var.E0.d(q22.ON_CREATE);
            }
        }
        ed1Var.S = null;
        vd1 vd1Var = ed1Var.k0;
        vd1Var.F = false;
        vd1Var.G = false;
        vd1Var.M.g = false;
        vd1Var.u(4);
        this.a.l(false);
    }

    public final void b() {
        View view;
        View view2;
        ArrayList arrayList = (ArrayList) this.b.S;
        ed1 ed1Var = this.c;
        ViewGroup viewGroup = ed1Var.u0;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(ed1Var);
            for (int i = iIndexOf - 1; i >= 0; i--) {
                ed1 ed1Var2 = (ed1) arrayList.get(i);
                if (ed1Var2.u0 == viewGroup && (view2 = ed1Var2.v0) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                ed1 ed1Var3 = (ed1) arrayList.get(iIndexOf);
                if (ed1Var3.u0 == viewGroup && (view = ed1Var3.v0) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        ed1Var.u0.addView(ed1Var.v0, iIndexOfChild);
    }

    public final void c() {
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        ed1 ed1Var2 = ed1Var.X;
        ce1 ce1Var = null;
        r74 r74Var = this.b;
        if (ed1Var2 != null) {
            ce1 ce1Var2 = (ce1) ((HashMap) r74Var.T).get(ed1Var2.V);
            if (ce1Var2 == null) {
                throw new IllegalStateException("Fragment " + ed1Var + " declared target fragment " + ed1Var.X + " that does not belong to this FragmentManager!");
            }
            ed1Var.Y = ed1Var.X.V;
            ed1Var.X = null;
            ce1Var = ce1Var2;
        } else {
            String str = ed1Var.Y;
            if (str != null && (ce1Var = (ce1) ((HashMap) r74Var.T).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(ed1Var);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(sc0.i(sb, ed1Var.Y, " that does not belong to this FragmentManager!"));
            }
        }
        if (ce1Var != null) {
            ce1Var.k();
        }
        ud1 ud1Var = ed1Var.i0;
        ed1Var.j0 = ud1Var.u;
        ed1Var.l0 = ud1Var.w;
        k65 k65Var = this.a;
        k65Var.r(false);
        ArrayList arrayList = ed1Var.I0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ed1 ed1Var3 = ((bd1) obj).a;
            ((kc2) ed1Var3.G0.R).a();
            xj5.b(ed1Var3);
        }
        arrayList.clear();
        ed1Var.k0.b(ed1Var.j0, ed1Var.d(), ed1Var);
        ed1Var.R = 0;
        ed1Var.t0 = false;
        ed1Var.r(ed1Var.j0.S);
        if (!ed1Var.t0) {
            throw new k44("Fragment " + ed1Var + " did not call through to super.onAttach()");
        }
        Iterator it = ed1Var.i0.n.iterator();
        while (it.hasNext()) {
            ((zd1) it.next()).a();
        }
        vd1 vd1Var = ed1Var.k0;
        vd1Var.F = false;
        vd1Var.G = false;
        vd1Var.M.g = false;
        vd1Var.u(0);
        k65Var.m(false);
    }

    public final int d() {
        yx3 yx3Var;
        ed1 ed1Var = this.c;
        if (ed1Var.i0 == null) {
            return ed1Var.R;
        }
        int iMin = this.e;
        int iOrdinal = ed1Var.C0.ordinal();
        int i = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (ed1Var.d0) {
            if (ed1Var.e0) {
                iMin = Math.max(this.e, 2);
                View view = ed1Var.v0;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.e < 4 ? Math.min(iMin, ed1Var.R) : Math.min(iMin, 1);
            }
        }
        if (!ed1Var.b0) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = ed1Var.u0;
        if (viewGroup != null) {
            es0 es0VarF = es0.f(viewGroup, ed1Var.j().E());
            yx3 yx3VarD = es0VarF.d(ed1Var);
            int i2 = yx3VarD != null ? yx3VarD.b : 0;
            ArrayList arrayList = es0VarF.c;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    yx3Var = null;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                yx3Var = (yx3) obj;
                if (yx3Var.c.equals(ed1Var) && !yx3Var.f) {
                    break;
                }
            }
            i = (yx3Var == null || !(i2 == 0 || i2 == 1)) ? i2 : yx3Var.b;
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (ed1Var.c0) {
            iMin = ed1Var.o() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (ed1Var.w0 && ed1Var.R < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (ud1.F(2)) {
            Objects.toString(ed1Var);
        }
        return iMin;
    }

    public final void e() {
        Parcelable parcelable;
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        if (ed1Var.A0) {
            Bundle bundle = ed1Var.S;
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                ed1Var.k0.R(parcelable);
                ed1Var.k0.j();
            }
            ed1Var.R = 1;
            return;
        }
        k65 k65Var = this.a;
        k65Var.s(false);
        Bundle bundle2 = ed1Var.S;
        ed1Var.k0.L();
        ed1Var.R = 1;
        ed1Var.t0 = false;
        ed1Var.D0.a(new sg3(ed1Var, 3));
        ed1Var.G0.j(bundle2);
        ed1Var.s(bundle2);
        ed1Var.A0 = true;
        if (ed1Var.t0) {
            ed1Var.D0.d(q22.ON_CREATE);
            k65Var.n(false);
        } else {
            throw new k44("Fragment " + ed1Var + " did not call through to super.onCreate()");
        }
    }

    public final void f() {
        String resourceName;
        ed1 ed1Var = this.c;
        if (ed1Var.d0) {
            return;
        }
        if (ud1.F(3)) {
            Objects.toString(ed1Var);
        }
        LayoutInflater layoutInflaterX = ed1Var.x(ed1Var.S);
        ViewGroup viewGroup = ed1Var.u0;
        if (viewGroup == null) {
            int i = ed1Var.n0;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + ed1Var + " for a container view with no id");
                }
                viewGroup = (ViewGroup) ed1Var.i0.v.f(i);
                if (viewGroup == null) {
                    if (!ed1Var.f0) {
                        try {
                            resourceName = ed1Var.F().getResources().getResourceName(ed1Var.n0);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = zzck.UNKNOWN_CONTENT_TYPE;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(ed1Var.n0) + " (" + resourceName + ") for fragment " + ed1Var);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    de1 de1Var = ee1.a;
                    ae1 ae1Var = new ae1(ed1Var, "Attempting to add fragment " + ed1Var + " to container " + viewGroup + " which is not a FragmentContainerView");
                    if (ud1.F(3)) {
                        ae1Var.R.getClass();
                    }
                    ee1.a(ed1Var).getClass();
                }
            }
        }
        ed1Var.u0 = viewGroup;
        ed1Var.C(layoutInflaterX, viewGroup, ed1Var.S);
        View view = ed1Var.v0;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            ed1Var.v0.setTag(R.id.fragment_container_view_tag, ed1Var);
            if (viewGroup != null) {
                b();
            }
            if (ed1Var.p0) {
                ed1Var.v0.setVisibility(8);
            }
            View view2 = ed1Var.v0;
            WeakHashMap weakHashMap = zz4.a;
            if (view2.isAttachedToWindow()) {
                lz4.c(ed1Var.v0);
            } else {
                View view3 = ed1Var.v0;
                view3.addOnAttachStateChangeListener(new i6(view3, 5));
            }
            ed1Var.k0.u(2);
            this.a.y(false);
            int visibility = ed1Var.v0.getVisibility();
            ed1Var.f().j = ed1Var.v0.getAlpha();
            if (ed1Var.u0 != null && visibility == 0) {
                View viewFindFocus = ed1Var.v0.findFocus();
                if (viewFindFocus != null) {
                    ed1Var.f().k = viewFindFocus;
                    if (ud1.F(2)) {
                        viewFindFocus.toString();
                        Objects.toString(ed1Var);
                    }
                }
                ed1Var.v0.setAlpha(0.0f);
            }
        }
        ed1Var.R = 2;
    }

    public final void g() {
        ed1 ed1VarG;
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        boolean zIsChangingConfigurations = true;
        int i = 0;
        boolean z = ed1Var.c0 && !ed1Var.o();
        r74 r74Var = this.b;
        if (z) {
        }
        if (!z) {
            yd1 yd1Var = (yd1) r74Var.V;
            if (!((yd1Var.b.containsKey(ed1Var.V) && yd1Var.e) ? yd1Var.f : true)) {
                String str = ed1Var.Y;
                if (str != null && (ed1VarG = r74Var.G(str)) != null && ed1VarG.r0) {
                    ed1Var.X = ed1VarG;
                }
                ed1Var.R = 0;
                return;
            }
        }
        gd1 gd1Var = ed1Var.j0;
        if (gd1Var != null) {
            zIsChangingConfigurations = ((yd1) r74Var.V).f;
        } else {
            zc zcVar = gd1Var.S;
            if (zcVar != null) {
                zIsChangingConfigurations = true ^ zcVar.isChangingConfigurations();
            }
        }
        if (z || zIsChangingConfigurations) {
            yd1 yd1Var2 = (yd1) r74Var.V;
            yd1Var2.getClass();
            if (ud1.F(3)) {
                Objects.toString(ed1Var);
            }
            yd1Var2.c(ed1Var.V);
        }
        ed1Var.k0.l();
        ed1Var.D0.d(q22.ON_DESTROY);
        ed1Var.R = 0;
        ed1Var.t0 = false;
        ed1Var.A0 = false;
        ed1Var.u();
        if (!ed1Var.t0) {
            throw new k44("Fragment " + ed1Var + " did not call through to super.onDestroy()");
        }
        this.a.o(false);
        ArrayList arrayListN = r74Var.N();
        int size = arrayListN.size();
        while (i < size) {
            Object obj = arrayListN.get(i);
            i++;
            ce1 ce1Var = (ce1) obj;
            if (ce1Var != null) {
                ed1 ed1Var2 = ce1Var.c;
                if (ed1Var.V.equals(ed1Var2.Y)) {
                    ed1Var2.X = ed1Var;
                    ed1Var2.Y = null;
                }
            }
        }
        String str2 = ed1Var.Y;
        if (str2 != null) {
            ed1Var.X = r74Var.G(str2);
        }
        r74Var.f0(this);
    }

    public final void h() {
        View view;
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        ViewGroup viewGroup = ed1Var.u0;
        if (viewGroup != null && (view = ed1Var.v0) != null) {
            viewGroup.removeView(view);
        }
        ed1Var.k0.u(1);
        if (ed1Var.v0 != null) {
            ge1 ge1Var = ed1Var.E0;
            ge1Var.f();
            if (ge1Var.T.d.compareTo(r22.T) >= 0) {
                ed1Var.E0.d(q22.ON_DESTROY);
            }
        }
        ed1Var.R = 1;
        ed1Var.t0 = false;
        ed1Var.v();
        if (!ed1Var.t0) {
            throw new k44("Fragment " + ed1Var + " did not call through to super.onDestroyView()");
        }
        xx3 xx3Var = ((c62) new hn3(ed1Var.b(), c62.c).t(c62.class)).b;
        if (xx3Var.T > 0) {
            throw sc0.d(xx3Var.S[0]);
        }
        ed1Var.g0 = false;
        this.a.z(false);
        ed1Var.u0 = null;
        ed1Var.v0 = null;
        ed1Var.E0 = null;
        ed1Var.F0.h(null);
        ed1Var.e0 = false;
    }

    public final void i() {
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        ed1Var.R = -1;
        ed1Var.t0 = false;
        ed1Var.w();
        if (!ed1Var.t0) {
            throw new k44("Fragment " + ed1Var + " did not call through to super.onDetach()");
        }
        vd1 vd1Var = ed1Var.k0;
        if (!vd1Var.H) {
            vd1Var.l();
            ed1Var.k0 = new vd1();
        }
        this.a.p(false);
        ed1Var.R = -1;
        ed1Var.j0 = null;
        ed1Var.l0 = null;
        ed1Var.i0 = null;
        if (!ed1Var.c0 || ed1Var.o()) {
            yd1 yd1Var = (yd1) this.b.V;
            if (!((yd1Var.b.containsKey(ed1Var.V) && yd1Var.e) ? yd1Var.f : true)) {
                return;
            }
        }
        if (ud1.F(3)) {
            Objects.toString(ed1Var);
        }
        ed1Var.l();
    }

    public final void j() {
        ed1 ed1Var = this.c;
        if (ed1Var.d0 && ed1Var.e0 && !ed1Var.g0) {
            if (ud1.F(3)) {
                Objects.toString(ed1Var);
            }
            ed1Var.C(ed1Var.x(ed1Var.S), null, ed1Var.S);
            View view = ed1Var.v0;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                ed1Var.v0.setTag(R.id.fragment_container_view_tag, ed1Var);
                if (ed1Var.p0) {
                    ed1Var.v0.setVisibility(8);
                }
                ed1Var.k0.u(2);
                this.a.y(false);
                ed1Var.R = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        r74 r74Var = this.b;
        boolean z = this.d;
        ed1 ed1Var = this.c;
        if (z) {
            if (ud1.F(2)) {
                Objects.toString(ed1Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iD = d();
                int i = ed1Var.R;
                if (iD == i) {
                    if (!z2 && i == -1 && ed1Var.c0 && !ed1Var.o()) {
                        if (ud1.F(3)) {
                            Objects.toString(ed1Var);
                        }
                        yd1 yd1Var = (yd1) r74Var.V;
                        yd1Var.getClass();
                        if (ud1.F(3)) {
                            Objects.toString(ed1Var);
                        }
                        yd1Var.c(ed1Var.V);
                        r74Var.f0(this);
                        if (ud1.F(3)) {
                            Objects.toString(ed1Var);
                        }
                        ed1Var.l();
                    }
                    if (ed1Var.z0) {
                        if (ed1Var.v0 != null && (viewGroup = ed1Var.u0) != null) {
                            es0 es0VarF = es0.f(viewGroup, ed1Var.j().E());
                            if (ed1Var.p0) {
                                if (ud1.F(2)) {
                                    Objects.toString(ed1Var);
                                }
                                es0VarF.a(3, 1, this);
                            } else {
                                if (ud1.F(2)) {
                                    Objects.toString(ed1Var);
                                }
                                es0VarF.a(2, 1, this);
                            }
                        }
                        ud1 ud1Var = ed1Var.i0;
                        if (ud1Var != null && ed1Var.b0 && ud1.G(ed1Var)) {
                            ud1Var.E = true;
                        }
                        ed1Var.z0 = false;
                        ed1Var.k0.o();
                    }
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            ed1Var.R = 1;
                            break;
                        case 2:
                            ed1Var.e0 = false;
                            ed1Var.R = 2;
                            break;
                        case 3:
                            if (ud1.F(3)) {
                                Objects.toString(ed1Var);
                            }
                            if (ed1Var.v0 != null && ed1Var.T == null) {
                                o();
                            }
                            if (ed1Var.v0 != null && (viewGroup2 = ed1Var.u0) != null) {
                                es0 es0VarF2 = es0.f(viewGroup2, ed1Var.j().E());
                                if (ud1.F(2)) {
                                    Objects.toString(ed1Var);
                                }
                                es0VarF2.a(1, 3, this);
                            }
                            ed1Var.R = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            ed1Var.R = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (ed1Var.v0 != null && (viewGroup3 = ed1Var.u0) != null) {
                                es0 es0VarF3 = es0.f(viewGroup3, ed1Var.j().E());
                                int iB = cd2.b(ed1Var.v0.getVisibility());
                                if (ud1.F(2)) {
                                    Objects.toString(ed1Var);
                                }
                                es0VarF3.a(iB, 2, this);
                            }
                            ed1Var.R = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            ed1Var.R = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void l() {
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        ed1Var.k0.u(5);
        if (ed1Var.v0 != null) {
            ed1Var.E0.d(q22.ON_PAUSE);
        }
        ed1Var.D0.d(q22.ON_PAUSE);
        ed1Var.R = 6;
        ed1Var.t0 = true;
        this.a.q(false);
    }

    public final void m(ClassLoader classLoader) {
        ed1 ed1Var = this.c;
        Bundle bundle = ed1Var.S;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        ed1Var.T = ed1Var.S.getSparseParcelableArray("android:view_state");
        ed1Var.U = ed1Var.S.getBundle("android:view_registry_state");
        String string = ed1Var.S.getString("android:target_state");
        ed1Var.Y = string;
        if (string != null) {
            ed1Var.Z = ed1Var.S.getInt("android:target_req_state", 0);
        }
        boolean z = ed1Var.S.getBoolean("android:user_visible_hint", true);
        ed1Var.x0 = z;
        if (z) {
            return;
        }
        ed1Var.w0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    public final void n() {
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        dd1 dd1Var = ed1Var.y0;
        View view = dd1Var == null ? null : dd1Var.k;
        if (view != null) {
            if (view == ed1Var.v0) {
                view.requestFocus();
                if (ud1.F(2)) {
                    view.toString();
                    Objects.toString(ed1Var);
                    Objects.toString(ed1Var.v0.findFocus());
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == ed1Var.v0) {
                            view.requestFocus();
                            if (ud1.F(2)) {
                                view.toString();
                                Objects.toString(ed1Var);
                                Objects.toString(ed1Var.v0.findFocus());
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        ed1Var.f().k = null;
        ed1Var.k0.L();
        ed1Var.k0.y(true);
        ed1Var.R = 7;
        ed1Var.t0 = false;
        ed1Var.t0 = true;
        if (!ed1Var.t0) {
            throw new k44("Fragment " + ed1Var + " did not call through to super.onResume()");
        }
        f32 f32Var = ed1Var.D0;
        q22 q22Var = q22.ON_RESUME;
        f32Var.d(q22Var);
        if (ed1Var.v0 != null) {
            ed1Var.E0.T.d(q22Var);
        }
        vd1 vd1Var = ed1Var.k0;
        vd1Var.F = false;
        vd1Var.G = false;
        vd1Var.M.g = false;
        vd1Var.u(7);
        this.a.u(ed1Var, false);
        ed1Var.S = null;
        ed1Var.T = null;
        ed1Var.U = null;
    }

    public final void o() {
        ed1 ed1Var = this.c;
        if (ed1Var.v0 == null) {
            return;
        }
        if (ud1.F(2)) {
            Objects.toString(ed1Var);
            Objects.toString(ed1Var.v0);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ed1Var.v0.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            ed1Var.T = sparseArray;
        }
        Bundle bundle = new Bundle();
        ed1Var.E0.U.k(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        ed1Var.U = bundle;
    }

    public final void p() {
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        ed1Var.k0.L();
        ed1Var.k0.y(true);
        ed1Var.R = 5;
        ed1Var.t0 = false;
        ed1Var.z();
        if (!ed1Var.t0) {
            throw new k44("Fragment " + ed1Var + " did not call through to super.onStart()");
        }
        f32 f32Var = ed1Var.D0;
        q22 q22Var = q22.ON_START;
        f32Var.d(q22Var);
        if (ed1Var.v0 != null) {
            ed1Var.E0.T.d(q22Var);
        }
        vd1 vd1Var = ed1Var.k0;
        vd1Var.F = false;
        vd1Var.G = false;
        vd1Var.M.g = false;
        vd1Var.u(5);
        this.a.w(false);
    }

    public final void q() {
        boolean zF = ud1.F(3);
        ed1 ed1Var = this.c;
        if (zF) {
            Objects.toString(ed1Var);
        }
        vd1 vd1Var = ed1Var.k0;
        vd1Var.G = true;
        vd1Var.M.g = true;
        vd1Var.u(4);
        if (ed1Var.v0 != null) {
            ed1Var.E0.d(q22.ON_STOP);
        }
        ed1Var.D0.d(q22.ON_STOP);
        ed1Var.R = 4;
        ed1Var.t0 = false;
        ed1Var.A();
        if (ed1Var.t0) {
            this.a.x(false);
            return;
        }
        throw new k44("Fragment " + ed1Var + " did not call through to super.onStop()");
    }

    public ce1(k65 k65Var, r74 r74Var, ClassLoader classLoader, od1 od1Var, be1 be1Var) {
        this.a = k65Var;
        this.b = r74Var;
        ed1 ed1VarA = od1Var.a(be1Var.R);
        Bundle bundle = be1Var.a0;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        ed1VarA.I(bundle);
        ed1VarA.V = be1Var.S;
        ed1VarA.d0 = be1Var.T;
        ed1VarA.f0 = true;
        ed1VarA.m0 = be1Var.U;
        ed1VarA.n0 = be1Var.V;
        ed1VarA.o0 = be1Var.W;
        ed1VarA.r0 = be1Var.X;
        ed1VarA.c0 = be1Var.Y;
        ed1VarA.q0 = be1Var.Z;
        ed1VarA.p0 = be1Var.b0;
        ed1VarA.C0 = r22.values()[be1Var.c0];
        Bundle bundle2 = be1Var.d0;
        if (bundle2 != null) {
            ed1VarA.S = bundle2;
        } else {
            ed1VarA.S = new Bundle();
        }
        this.c = ed1VarA;
        if (ud1.F(2)) {
            Objects.toString(ed1VarA);
        }
    }

    public ce1(k65 k65Var, r74 r74Var, ed1 ed1Var, be1 be1Var) {
        this.a = k65Var;
        this.b = r74Var;
        this.c = ed1Var;
        ed1Var.T = null;
        ed1Var.U = null;
        ed1Var.h0 = 0;
        ed1Var.e0 = false;
        ed1Var.b0 = false;
        ed1 ed1Var2 = ed1Var.X;
        ed1Var.Y = ed1Var2 != null ? ed1Var2.V : null;
        ed1Var.X = null;
        Bundle bundle = be1Var.d0;
        if (bundle != null) {
            ed1Var.S = bundle;
        } else {
            ed1Var.S = new Bundle();
        }
    }
}
