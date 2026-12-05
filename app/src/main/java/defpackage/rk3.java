package defpackage;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.streamflixreborn.streamflix.utils.WebViewResolver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rk3 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ rk3(s42 s42Var, du3 du3Var, jh jhVar) {
        this.R = 9;
        this.U = s42Var;
        this.S = du3Var;
        this.T = jhVar;
    }

    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01f4  */
    @Override // java.lang.Runnable
    public final void run() {
        d7 d7Var;
        View view;
        View view2 = null;
        int i = 0;
        switch (this.R) {
            case 0:
                if2 if2Var = (if2) this.S;
                i00 i00Var = (i00) this.T;
                s42 s42Var = (s42) this.U;
                if2Var.getClass();
                Objects.toString(i00Var);
                if2Var.c.remove(s42Var);
                return;
            case 1:
                xs3 xs3Var = (xs3) this.S;
                ut1 ut1Var = (ut1) this.T;
                qb4 qb4Var = (qb4) this.U;
                ng ngVar = xs3Var.S;
                u1 u1Var = ngVar.S;
                if (u1Var == null) {
                    u1Var = new u1(0, ngVar);
                    ngVar.S = u1Var;
                }
                Iterator it = u1Var.iterator();
                while (true) {
                    h1 h1Var = (h1) it;
                    if (!h1Var.hasNext()) {
                        ws3 ws3Var = xs3Var.X;
                        if (ws3Var != null && (d7Var = (d7) ut1Var.get(ws3Var.U)) != null) {
                            xs3Var.X.V = d7Var;
                        }
                        xs3Var.Y = ut1Var;
                        xs3Var.refreshSourceInfo(new vs3(qb4Var, ut1Var));
                        return;
                    }
                    ws3 ws3Var2 = (ws3) h1Var.next();
                    d7 d7Var2 = (d7) ut1Var.get(ws3Var2.U);
                    if (d7Var2 != null) {
                        ws3Var2.V = d7Var2;
                    }
                }
                break;
            case 2:
                SettingsActivity settingsActivity = (SettingsActivity) this.S;
                View view3 = (View) this.T;
                View view4 = (View) this.U;
                int i2 = SettingsActivity.z0;
                r5 r5Var = settingsActivity.s0;
                if (r5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                r5Var.k0.scrollTo(0, view3 == null ? settingsActivity.x0 : 0);
                settingsActivity.K();
                if (c96.c(settingsActivity)) {
                    View view5 = settingsActivity.w0;
                    if (view3 != null) {
                        view5 = null;
                    }
                    if (view5 != null && view5.isShown()) {
                        view5.setFocusableInTouchMode(true);
                        view5.requestFocus();
                        return;
                    }
                    ArrayList<View> arrayList = new ArrayList<>();
                    view4.addFocusables(arrayList, 130, 0);
                    int size = arrayList.size();
                    while (i < size) {
                        View view6 = arrayList.get(i);
                        i++;
                        if (view6.isShown()) {
                            view2 = view6;
                            view = view2;
                            if (view != null) {
                                view.setFocusableInTouchMode(true);
                                view.requestFocus();
                                return;
                            }
                            return;
                        }
                    }
                    view = view2;
                    if (view != null) {
                        view.setFocusableInTouchMode(true);
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((ah2) this.S).C((k54) this.T, (Map.Entry) this.U);
                return;
            case 4:
                u54 u54Var = (u54) this.S;
                r54 r54Var = (r54) this.T;
                w40 w40Var = (w40) this.U;
                t54 t54Var = u54Var.f;
                t54Var.a();
                if (t54Var.X) {
                    t54Var.X = false;
                    r54Var.c();
                    r54Var.i.a(null);
                    return;
                }
                t54Var.S = r54Var;
                t54Var.U = w40Var;
                Size size2 = r54Var.b;
                t54Var.R = size2;
                t54Var.W = false;
                if (t54Var.b()) {
                    return;
                }
                ej5.a("SurfaceViewImpl");
                t54Var.Y.e.getHolder().setFixedSize(size2.getWidth(), size2.getHeight());
                return;
            case 5:
                TvDetailActivity tvDetailActivity = (TvDetailActivity) this.S;
                View view7 = (View) this.T;
                View view8 = (View) this.U;
                int i3 = TvDetailActivity.Y0;
                xv1.f(tvDetailActivity, "this$0");
                xv1.f(view7, "$view");
                tvDetailActivity.F(view7, view8);
                return;
            case 6:
                Bitmap bitmap = (Bitmap) this.S;
                Bitmap bitmap2 = (Bitmap) this.T;
                Bitmap bitmap3 = (Bitmap) this.U;
                if (ao4.f != bitmap) {
                    return;
                }
                ao4.f = null;
                if (bitmap2 == null) {
                    return;
                }
                ao4.c = bitmap;
                ao4.k = bitmap;
                ao4.b = bitmap2;
                ao4.i = bitmap3;
                ao4.j = bitmap;
                Iterator it2 = ao4.d.iterator();
                while (it2.hasNext()) {
                    ((bf1) it2.next()).invoke();
                }
                return;
            case 7:
                PlayerActivity playerActivity = (PlayerActivity) this.S;
                View view9 = (View) this.T;
                ViewGroup viewGroup = (ViewGroup) this.U;
                View currentFocus = playerActivity.getCurrentFocus();
                while (currentFocus != null) {
                    if (currentFocus == view9) {
                        return;
                    }
                    Object parent = currentFocus.getParent();
                    currentFocus = parent instanceof View ? (View) parent : null;
                }
                if (view9.getParent() == viewGroup) {
                    view9.requestFocus();
                    return;
                }
                return;
            case 8:
                us4 us4Var = (us4) this.S;
                hm4 hm4Var = (hm4) this.T;
                Bitmap bitmap4 = (Bitmap) this.U;
                xv1.f(us4Var, "$h");
                xv1.f(hm4Var, "$t");
                ImageView imageView = us4Var.b;
                if (!xv1.a(imageView.getTag(), hm4Var.b) || bitmap4 == null) {
                    return;
                }
                imageView.setImageBitmap(bitmap4);
                return;
            case 9:
                s42 s42Var2 = (s42) this.U;
                du3 du3Var = (du3) this.S;
                try {
                    try {
                        du3Var.m(((jh) this.T).apply(dc6.c(s42Var2)));
                        return;
                    } catch (Throwable th) {
                        du3Var.k(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    du3Var.k(e);
                    return;
                } catch (CancellationException unused) {
                    du3Var.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    du3Var.k(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    du3Var.k(e);
                    return;
                }
            case 10:
                du3 du3Var2 = (du3) this.S;
                mz0 mz0Var = (mz0) this.T;
                tt3 tt3Var = (tt3) this.U;
                try {
                    if (du3Var2.R instanceof d0) {
                        return;
                    }
                    mz0Var.run();
                    du3Var2.l(tt3Var);
                    return;
                } catch (Throwable th2) {
                    du3Var2.k(th2);
                    return;
                }
            case 11:
                h93 h93Var = (h93) this.S;
                mc1 mc1Var = (mc1) this.T;
                ko0 ko0Var = (ko0) this.U;
                d71 d71Var = (d71) h93Var.T;
                int i4 = lw4.a;
                g71 g71Var = d71Var.R;
                g71Var.G0 = mc1Var;
                ap0 ap0Var = g71Var.j0;
                u9 u9VarP = ap0Var.p();
                ap0Var.q(u9VarP, 1017, new xo0(u9VarP, mc1Var, ko0Var, i));
                return;
            default:
                WebViewResolver.showVisibleChallenge$lambda$16$lambda$14((WebViewResolver) this.S, (String) this.T, (Map) this.U);
                return;
        }
    }

    public /* synthetic */ rk3(Object obj, Object obj2, Object obj3, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }
}
