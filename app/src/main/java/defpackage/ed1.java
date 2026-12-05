package defpackage;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ed1 implements ComponentCallbacks, View.OnCreateContextMenuListener, d32, o05, ek1, wo3 {
    public static final Object K0 = new Object();
    public boolean A0;
    public String B0;
    public f32 D0;
    public ge1 E0;
    public sp5 G0;
    public int H0;
    public final ArrayList I0;
    public final bd1 J0;
    public Bundle S;
    public SparseArray T;
    public Bundle U;
    public Bundle W;
    public ed1 X;
    public int Z;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public ud1 i0;
    public gd1 j0;
    public ed1 l0;
    public int m0;
    public int n0;
    public String o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean t0;
    public ViewGroup u0;
    public View v0;
    public boolean w0;
    public dd1 y0;
    public boolean z0;
    public int R = -1;
    public String V = UUID.randomUUID().toString();
    public String Y = null;
    public Boolean a0 = null;
    public vd1 k0 = new vd1();
    public final boolean s0 = true;
    public boolean x0 = true;
    public r22 C0 = r22.V;
    public final bo2 F0 = new bo2();

    public ed1() {
        new AtomicInteger();
        this.I0 = new ArrayList();
        this.J0 = new bd1(this);
        k();
    }

    public void A() {
        this.t0 = true;
    }

    public void B(Bundle bundle) {
        this.t0 = true;
    }

    public void C(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.k0.L();
        this.g0 = true;
        this.E0 = new ge1(this, b());
        View viewT = t(layoutInflater, viewGroup);
        this.v0 = viewT;
        if (viewT == null) {
            if (this.E0.T != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.E0 = null;
            return;
        }
        this.E0.f();
        View view = this.v0;
        ge1 ge1Var = this.E0;
        xv1.f(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, ge1Var);
        View view2 = this.v0;
        ge1 ge1Var2 = this.E0;
        xv1.f(view2, "<this>");
        view2.setTag(R.id.view_tree_view_model_store_owner, ge1Var2);
        View view3 = this.v0;
        ge1 ge1Var3 = this.E0;
        xv1.f(view3, "<this>");
        view3.setTag(R.id.view_tree_saved_state_registry_owner, ge1Var3);
        this.F0.h(this.E0);
    }

    public final zc D() {
        gd1 gd1Var = this.j0;
        zc zcVar = gd1Var == null ? null : gd1Var.R;
        if (zcVar != null) {
            return zcVar;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Bundle E() {
        Bundle bundle = this.W;
        if (bundle != null) {
            return bundle;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    public final Context F() {
        Context contextH = h();
        if (contextH != null) {
            return contextH;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View G() {
        View view = this.v0;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void H(int i, int i2, int i3, int i4) {
        if (this.y0 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        f().b = i;
        f().c = i2;
        f().d = i3;
        f().e = i4;
    }

    public final void I(Bundle bundle) {
        ud1 ud1Var = this.i0;
        if (ud1Var != null && (ud1Var.F || ud1Var.G)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.W = bundle;
    }

    @Override // defpackage.ek1
    public final ao2 a() {
        Application application;
        Context applicationContext = F().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && ud1.F(3)) {
            Objects.toString(F().getApplicationContext());
        }
        ao2 ao2Var = new ao2(0);
        LinkedHashMap linkedHashMap = ao2Var.a;
        if (application != null) {
            linkedHashMap.put(l05.V, application);
        }
        linkedHashMap.put(xj5.a, this);
        linkedHashMap.put(xj5.b, this);
        Bundle bundle = this.W;
        if (bundle != null) {
            linkedHashMap.put(xj5.c, bundle);
        }
        return ao2Var;
    }

    @Override // defpackage.o05
    public final n05 b() {
        if (this.i0 == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        int i = i();
        r22 r22Var = r22.R;
        if (i == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.i0.M.d;
        n05 n05Var = (n05) map.get(this.V);
        if (n05Var != null) {
            return n05Var;
        }
        n05 n05Var2 = new n05();
        map.put(this.V, n05Var2);
        return n05Var2;
    }

    @Override // defpackage.wo3
    public final t65 c() {
        return (t65) this.G0.S;
    }

    public ac6 d() {
        return new cd1(this);
    }

    @Override // defpackage.d32
    public final f32 e() {
        return this.D0;
    }

    public final dd1 f() {
        if (this.y0 == null) {
            dd1 dd1Var = new dd1();
            Object obj = K0;
            dd1Var.g = obj;
            dd1Var.h = obj;
            dd1Var.i = obj;
            dd1Var.j = 1.0f;
            dd1Var.k = null;
            this.y0 = dd1Var;
        }
        return this.y0;
    }

    public final ud1 g() {
        if (this.j0 != null) {
            return this.k0;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final Context h() {
        gd1 gd1Var = this.j0;
        if (gd1Var == null) {
            return null;
        }
        return gd1Var.S;
    }

    public final int i() {
        r22 r22Var = this.C0;
        return (r22Var == r22.S || this.l0 == null) ? r22Var.ordinal() : Math.min(r22Var.ordinal(), this.l0.i());
    }

    public final ud1 j() {
        ud1 ud1Var = this.i0;
        if (ud1Var != null) {
            return ud1Var;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final void k() {
        this.D0 = new f32(this);
        this.G0 = new sp5(new kc2(this, new ro3(this, 1)));
        ArrayList arrayList = this.I0;
        bd1 bd1Var = this.J0;
        if (arrayList.contains(bd1Var)) {
            return;
        }
        if (this.R < 0) {
            arrayList.add(bd1Var);
            return;
        }
        ed1 ed1Var = bd1Var.a;
        ((kc2) ed1Var.G0.R).a();
        xj5.b(ed1Var);
    }

    public final void l() {
        k();
        this.B0 = this.V;
        this.V = UUID.randomUUID().toString();
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = false;
        this.h0 = 0;
        this.i0 = null;
        this.k0 = new vd1();
        this.j0 = null;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = null;
        this.p0 = false;
        this.q0 = false;
    }

    public final boolean m() {
        return this.j0 != null && this.b0;
    }

    public final boolean n() {
        if (this.p0) {
            return true;
        }
        ud1 ud1Var = this.i0;
        if (ud1Var != null) {
            ed1 ed1Var = this.l0;
            ud1Var.getClass();
            if (ed1Var == null ? false : ed1Var.n()) {
                return true;
            }
        }
        return false;
    }

    public final boolean o() {
        return this.h0 > 0;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.t0 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        D().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.t0 = true;
    }

    public void p() {
        this.t0 = true;
    }

    public void q(int i, int i2, Intent intent) {
        if (ud1.F(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    public void r(Context context) {
        this.t0 = true;
        gd1 gd1Var = this.j0;
        if ((gd1Var == null ? null : gd1Var.R) != null) {
            this.t0 = true;
        }
    }

    public void s(Bundle bundle) {
        Parcelable parcelable;
        this.t0 = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.k0.R(parcelable);
            this.k0.j();
        }
        vd1 vd1Var = this.k0;
        if (vd1Var.t >= 1) {
            return;
        }
        vd1Var.j();
    }

    public View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = this.H0;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.V);
        if (this.m0 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.m0));
        }
        if (this.o0 != null) {
            sb.append(" tag=");
            sb.append(this.o0);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u() {
        this.t0 = true;
    }

    public void v() {
        this.t0 = true;
    }

    public void w() {
        this.t0 = true;
    }

    public LayoutInflater x(Bundle bundle) {
        gd1 gd1Var = this.j0;
        if (gd1Var == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        zc zcVar = gd1Var.V;
        LayoutInflater layoutInflaterCloneInContext = zcVar.getLayoutInflater().cloneInContext(zcVar);
        layoutInflaterCloneInContext.setFactory2(this.k0.f);
        return layoutInflaterCloneInContext;
    }

    public void z() {
        this.t0 = true;
    }

    public void y(Bundle bundle) {
    }
}
