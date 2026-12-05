package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.LinkedHashSet;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ia3 {
    public boolean a;
    public Object b;
    public Object c;
    public final Object d;

    public ia3(FrameLayout frameLayout, ca3 ca3Var) {
        this.a = false;
        this.c = frameLayout;
        this.d = ca3Var;
    }

    public o65 a() {
        o65 o65VarB = b();
        li0 li0Var = ((q65) this.c).j;
        boolean z = !li0Var.h.isEmpty() || li0Var.d || li0Var.b || li0Var.c;
        q65 q65Var = (q65) this.c;
        if (q65Var.q) {
            if (z) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            if (q65Var.g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed");
            }
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        xv1.e(uuidRandomUUID, "randomUUID()");
        this.b = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        xv1.e(string, "id.toString()");
        q65 q65Var2 = (q65) this.c;
        xv1.f(q65Var2, "other");
        this.c = new q65(string, q65Var2.b, q65Var2.c, q65Var2.d, new mm0(q65Var2.e), new mm0(q65Var2.f), q65Var2.g, q65Var2.h, q65Var2.i, new li0(q65Var2.j), q65Var2.k, q65Var2.l, q65Var2.m, q65Var2.n, q65Var2.o, q65Var2.p, q65Var2.q, q65Var2.r, q65Var2.s, q65Var2.u, q65Var2.v, q65Var2.w, 524288);
        return o65VarB;
    }

    public abstract o65 b();

    public abstract View c();

    public abstract Bitmap d();

    public abstract void e();

    public abstract void f();

    public abstract void g(r54 r54Var, w40 w40Var);

    public void h() {
        FrameLayout frameLayout = (FrameLayout) this.c;
        View viewC = c();
        if (viewC == null || !this.a) {
            return;
        }
        ca3 ca3Var = (ca3) this.d;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        ca3Var.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            size.toString();
            ej5.h("PreviewTransform");
            return;
        }
        if (ca3Var.f()) {
            if (viewC instanceof TextureView) {
                ((TextureView) viewC).setTransform(ca3Var.d());
            } else {
                Display display = viewC.getDisplay();
                boolean z = false;
                boolean z2 = (!ca3Var.g || display == null || display.getRotation() == ca3Var.e) ? false : true;
                boolean z3 = ca3Var.g;
                if (!z3) {
                    if ((!z3 ? ca3Var.c : -o56.c(ca3Var.e)) != 0) {
                        z = true;
                    }
                }
                if (z2 || z) {
                    ej5.b("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFE = ca3Var.e(size, layoutDirection);
            viewC.setPivotX(0.0f);
            viewC.setPivotY(0.0f);
            viewC.setScaleX(rectFE.width() / ca3Var.a.getWidth());
            viewC.setScaleY(rectFE.height() / ca3Var.a.getHeight());
            viewC.setTranslationX(rectFE.left - viewC.getLeft());
            viewC.setTranslationY(rectFE.top - viewC.getTop());
        }
    }

    public abstract s42 i();

    public ia3(Class cls) {
        UUID uuidRandomUUID = UUID.randomUUID();
        xv1.e(uuidRandomUUID, "randomUUID()");
        this.b = uuidRandomUUID;
        String string = ((UUID) this.b).toString();
        xv1.e(string, "id.toString()");
        this.c = new q65(string, 0, cls.getName(), (String) null, (mm0) null, (mm0) null, 0L, 0L, 0L, (li0) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, 8388602);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(q82.c(1));
        yg.B(strArr, linkedHashSet);
        this.d = linkedHashSet;
    }
}
