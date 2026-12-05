package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class af0 extends Dialog implements d32, wo3 {
    public f32 R;
    public final sp5 S;
    public final hu2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af0(Context context, int i) {
        super(context, i);
        xv1.f(context, "context");
        this.S = new sp5(new kc2(this, new ro3(this, 1)));
        this.T = new hu2(new d3(this, 24));
    }

    public static void a(af0 af0Var) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        xv1.f(view, "view");
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        xv1.c(window);
        View decorView = window.getDecorView();
        xv1.e(decorView, "window!!.decorView");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        xv1.c(window2);
        View decorView2 = window2.getDecorView();
        xv1.e(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        xv1.c(window3);
        View decorView3 = window3.getDecorView();
        xv1.e(decorView3, "window!!.decorView");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // defpackage.wo3
    public final t65 c() {
        return (t65) this.S.S;
    }

    @Override // defpackage.d32
    public final f32 e() {
        f32 f32Var = this.R;
        if (f32Var != null) {
            return f32Var;
        }
        f32 f32Var2 = new f32(this);
        this.R = f32Var2;
        return f32Var2;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.T.d();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            xv1.e(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            hu2 hu2Var = this.T;
            hu2Var.getClass();
            hu2Var.e = onBackInvokedDispatcher;
            hu2Var.e(hu2Var.g);
        }
        this.S.j(bundle);
        f32 f32Var = this.R;
        if (f32Var == null) {
            f32Var = new f32(this);
            this.R = f32Var;
        }
        f32Var.d(q22.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        xv1.e(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.S.k(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        f32 f32Var = this.R;
        if (f32Var == null) {
            f32Var = new f32(this);
            this.R = f32Var;
        }
        f32Var.d(q22.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        f32 f32Var = this.R;
        if (f32Var == null) {
            f32Var = new f32(this);
            this.R = f32Var;
        }
        f32Var.d(q22.ON_DESTROY);
        this.R = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        b();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        xv1.f(view, "view");
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        xv1.f(view, "view");
        b();
        super.setContentView(view, layoutParams);
    }
}
