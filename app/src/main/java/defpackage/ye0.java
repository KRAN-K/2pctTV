package defpackage;

import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ye0 extends xe0 implements o05, ek1, wo3 {
    public static final /* synthetic */ int j0 = 0;
    public final fj0 S = new fj0(0);
    public final ah2 T;
    public final sp5 U;
    public n05 V;
    public final ue0 W;
    public final f74 X;
    public final AtomicInteger Y;
    public final ve0 Z;
    public final CopyOnWriteArrayList a0;
    public final CopyOnWriteArrayList b0;
    public final CopyOnWriteArrayList c0;
    public final CopyOnWriteArrayList d0;
    public final CopyOnWriteArrayList e0;
    public final CopyOnWriteArrayList f0;
    public boolean g0;
    public boolean h0;
    public final f74 i0;

    public ye0() {
        zc zcVar = (zc) this;
        this.T = new ah2(new ne0(zcVar, 0));
        kc2 kc2Var = new kc2(this, new ro3(this, 1));
        sp5 sp5Var = new sp5(kc2Var);
        this.U = sp5Var;
        this.W = new ue0(zcVar);
        this.X = di5.e(new we0(zcVar, 2));
        this.Y = new AtomicInteger();
        this.Z = new ve0(zcVar);
        this.a0 = new CopyOnWriteArrayList();
        this.b0 = new CopyOnWriteArrayList();
        this.c0 = new CopyOnWriteArrayList();
        this.d0 = new CopyOnWriteArrayList();
        this.e0 = new CopyOnWriteArrayList();
        this.f0 = new CopyOnWriteArrayList();
        f32 f32Var = this.R;
        if (f32Var == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        f32Var.a(new oe0(zcVar, 0));
        int i = 1;
        this.R.a(new oe0(zcVar, i));
        this.R.a(new sg3(zcVar, i));
        kc2Var.a();
        xj5.b(this);
        ((t65) sp5Var.S).p("android:support:activity-result", new pe0(zcVar, 0));
        int i2 = 0;
        h(new qe0(zcVar, i2));
        di5.e(new we0(zcVar, i2));
        this.i0 = di5.e(new we0(zcVar, 3));
    }

    @Override // defpackage.ek1
    public final ao2 a() {
        ao2 ao2Var = new ao2(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = ao2Var.a;
        if (application != null) {
            Application application2 = getApplication();
            xv1.e(application2, "application");
            linkedHashMap.put(l05.V, application2);
        }
        linkedHashMap.put(xj5.a, this);
        linkedHashMap.put(xj5.b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(xj5.c, extras);
        }
        return ao2Var;
    }

    @Override // defpackage.o05
    public final n05 b() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.V == null) {
            te0 te0Var = (te0) getLastNonConfigurationInstance();
            if (te0Var != null) {
                this.V = te0Var.a;
            }
            if (this.V == null) {
                this.V = new n05();
            }
        }
        n05 n05Var = this.V;
        xv1.c(n05Var);
        return n05Var;
    }

    @Override // defpackage.wo3
    public final t65 c() {
        return (t65) this.U.S;
    }

    @Override // defpackage.d32
    public final f32 e() {
        return this.R;
    }

    public final void g(si0 si0Var) {
        xv1.f(si0Var, "listener");
        this.a0.add(si0Var);
    }

    public final void h(pu2 pu2Var) {
        fj0 fj0Var = this.S;
        fj0Var.getClass();
        ye0 ye0Var = (ye0) fj0Var.T;
        if (ye0Var != null) {
            pu2Var.a(ye0Var);
        }
        ((CopyOnWriteArraySet) fj0Var.S).add(pu2Var);
    }

    public final hu2 i() {
        return (hu2) this.i0.getValue();
    }

    public final void j() {
        View decorView = getWindow().getDecorView();
        xv1.e(decorView, "window.decorView");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        xv1.e(decorView2, "window.decorView");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        xv1.e(decorView3, "window.decorView");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        xv1.e(decorView4, "window.decorView");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        xv1.e(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final q5 k(final i5 i5Var, final j5 j5Var) {
        final ve0 ve0Var = this.Z;
        xv1.f(ve0Var, "registry");
        final String str = "activity_rq#" + this.Y.getAndIncrement();
        LinkedHashMap linkedHashMap = ve0Var.c;
        xv1.f(str, "key");
        f32 f32Var = this.R;
        if (f32Var.d.compareTo(r22.U) >= 0) {
            throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + f32Var.d + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        ve0Var.d(str);
        p5 p5Var = (p5) linkedHashMap.get(str);
        if (p5Var == null) {
            p5Var = new p5(f32Var);
        }
        z22 z22Var = new z22() { // from class: n5
            @Override // defpackage.z22
            public final void d(d32 d32Var, q22 q22Var) {
                ve0 ve0Var2 = ve0Var;
                xv1.f(ve0Var2, "this$0");
                Bundle bundle = ve0Var2.g;
                LinkedHashMap linkedHashMap2 = ve0Var2.e;
                LinkedHashMap linkedHashMap3 = ve0Var2.f;
                q22 q22Var2 = q22.ON_START;
                String str2 = str;
                if (q22Var2 != q22Var) {
                    if (q22.ON_STOP == q22Var) {
                        linkedHashMap2.remove(str2);
                        return;
                    } else {
                        if (q22.ON_DESTROY == q22Var) {
                            ve0Var2.e(str2);
                            return;
                        }
                        return;
                    }
                }
                i5 i5Var2 = i5Var;
                j5 j5Var2 = j5Var;
                linkedHashMap2.put(str2, new o5(i5Var2, j5Var2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    i5Var2.l(obj);
                }
                h5 h5Var = (h5) q46.f(str2, bundle);
                if (h5Var != null) {
                    bundle.remove(str2);
                    i5Var2.l(j5Var2.a(h5Var.S, h5Var.R));
                }
            }
        };
        p5Var.a.a(z22Var);
        p5Var.b.add(z22Var);
        linkedHashMap.put(str, p5Var);
        return new q5(ve0Var, str, j5Var, 0);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.Z.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        i().d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        xv1.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            ((si0) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.xe0, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.U.j(bundle);
        fj0 fj0Var = this.S;
        fj0Var.getClass();
        fj0Var.T = this;
        Iterator it = ((CopyOnWriteArraySet) fj0Var.S).iterator();
        while (it.hasNext()) {
            ((pu2) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = yj3.S;
        wj3.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        xv1.f(menu, "menu");
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.T.S).iterator();
        while (it.hasNext()) {
            ((nd1) it.next()).a.k();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        xv1.f(menuItem, "item");
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.T.S).iterator();
            while (it.hasNext()) {
                if (((nd1) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.g0) {
            return;
        }
        Iterator it = this.d0.iterator();
        while (it.hasNext()) {
            ((si0) it.next()).accept(new sn2(z));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        xv1.f(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.c0.iterator();
        while (it.hasNext()) {
            ((si0) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        xv1.f(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.T.S).iterator();
        while (it.hasNext()) {
            ((nd1) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.h0) {
            return;
        }
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((si0) it.next()).accept(new oy2(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        xv1.f(menu, "menu");
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.T.S).iterator();
        while (it.hasNext()) {
            ((nd1) it.next()).a.t();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        xv1.f(strArr, "permissions");
        xv1.f(iArr, "grantResults");
        if (this.Z.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        te0 te0Var;
        n05 n05Var = this.V;
        if (n05Var == null && (te0Var = (te0) getLastNonConfigurationInstance()) != null) {
            n05Var = te0Var.a;
        }
        if (n05Var == null) {
            return null;
        }
        te0 te0Var2 = new te0();
        te0Var2.a = n05Var;
        return te0Var2;
    }

    @Override // defpackage.xe0, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        xv1.f(bundle, "outState");
        f32 f32Var = this.R;
        if (f32Var != null) {
            r22 r22Var = r22.R;
            f32Var.g();
        }
        super.onSaveInstanceState(bundle);
        this.U.k(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.b0.iterator();
        while (it.hasNext()) {
            ((si0) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f0.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (j96.a()) {
                Trace.beginSection(j96.d("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            af1 af1Var = (af1) this.X.getValue();
            synchronized (af1Var.b) {
                try {
                    af1Var.c = true;
                    ArrayList arrayList = af1Var.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((bf1) obj).invoke();
                    }
                    af1Var.d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        j();
        View decorView = getWindow().getDecorView();
        xv1.e(decorView, "window.decorView");
        ue0 ue0Var = this.W;
        ue0Var.getClass();
        if (!ue0Var.T) {
            ue0Var.T = true;
            decorView.getViewTreeObserver().addOnDrawListener(ue0Var);
        }
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        xv1.f(intent, "intent");
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        xv1.f(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        xv1.f(intent, "intent");
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        xv1.f(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        xv1.f(configuration, "newConfig");
        this.g0 = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.g0 = false;
            Iterator it = this.d0.iterator();
            while (it.hasNext()) {
                ((si0) it.next()).accept(new sn2(z));
            }
        } catch (Throwable th) {
            this.g0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        xv1.f(configuration, "newConfig");
        this.h0 = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.h0 = false;
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((si0) it.next()).accept(new oy2(z));
            }
        } catch (Throwable th) {
            this.h0 = false;
            throw th;
        }
    }
}
