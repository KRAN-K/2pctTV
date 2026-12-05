package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseBooleanArray;
import android.view.View;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qh2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    public /* synthetic */ qh2(int i, PlayerActivity playerActivity, th3 th3Var, String str) {
        this.R = 1;
        this.S = i;
        this.T = playerActivity;
        this.U = th3Var;
        this.V = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        int i = 1;
        switch (this.R) {
            case 0:
                ne1 ne1Var = (ne1) this.T;
                int i2 = this.S;
                List list = (List) this.U;
                gg2 gg2Var = (gg2) this.V;
                ih2 ih2Var = ((uh2) ne1Var.U).h;
                if (i2 == -1) {
                    ih2Var.s.A0(list);
                } else {
                    ih2Var.s.d0(i2, list);
                }
                new SparseBooleanArray().append(20, true);
                ih2Var.n(gg2Var);
                return;
            case 1:
                int i3 = this.S;
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                th3 th3Var = (th3) this.U;
                String str = (String) this.V;
                if (i3 != playerActivity.o4 || th3Var.R || playerActivity.p2) {
                    return;
                }
                playerActivity.m1();
                String lowerCase = str.toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
                playerActivity.D5(lowerCase.concat("-error"));
                return;
            case 2:
                yr4 yr4Var = (yr4) this.T;
                as asVar = (as) this.U;
                int i4 = this.S;
                View view = (View) this.V;
                xv1.f(yr4Var, "this$0");
                xv1.f(asVar, "$g");
                xv1.f(view, "$target");
                if (yr4Var.d == asVar) {
                    asVar.setSelectedPosition(i4);
                    view.requestFocus();
                    return;
                }
                return;
            case 3:
                Context context = (Context) this.T;
                hm4 hm4Var = (hm4) this.U;
                int i5 = this.S;
                us4 us4Var = (us4) this.V;
                xv1.f(us4Var, "$h");
                fh0 fh0Var = vs4.c;
                xv1.c(context);
                String strA = ua6.a(hm4Var.b);
                fh0 fh0Var2 = vs4.c;
                fh0Var2.getClass();
                xv1.f(strA, "k");
                ConcurrentHashMap concurrentHashMap = fh0Var2.a;
                Optional optional = (Optional) concurrentHashMap.get(strA);
                Object obj = null;
                Bitmap bitmap = optional != null ? (Bitmap) optional.orElse(null) : null;
                if (bitmap == null) {
                    if (!concurrentHashMap.containsKey(strA)) {
                        Resources resources = context.getResources();
                        int identifier = resources.getIdentifier(strA, "drawable", context.getPackageName());
                        if (identifier != 0) {
                            try {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeResource(resources, identifier, options);
                                int i6 = i5 * 2;
                                if (i6 < 1) {
                                    i6 = 1;
                                }
                                while (true) {
                                    int i7 = i * 2;
                                    if (options.outWidth / i7 < i6) {
                                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                                        options2.inSampleSize = i;
                                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                        objA = BitmapFactory.decodeResource(resources, identifier, options2);
                                    } else {
                                        i = i7;
                                    }
                                    obj = (Bitmap) (objA instanceof dm3 ? null : objA);
                                }
                            } catch (Throwable th) {
                                objA = o56.a(th);
                            }
                        }
                        Optional optionalOfNullable = Optional.ofNullable(obj);
                        xv1.e(optionalOfNullable, "ofNullable(...)");
                        concurrentHashMap.put(strA, optionalOfNullable);
                    }
                    break;
                } else {
                    obj = bitmap;
                }
                us4Var.b.post(new rk3(us4Var, hm4Var, obj, 8));
                return;
            default:
                nv4 nv4Var = (nv4) this.T;
                wm wmVar = (wm) this.U;
                int i8 = this.S;
                Runnable runnable = (Runnable) this.V;
                a74 a74Var = nv4Var.f;
                try {
                    try {
                        p51 p51Var = nv4Var.c;
                        Objects.requireNonNull(p51Var);
                        ((bo3) a74Var).q(new li2(p51Var, 22));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) nv4Var.a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ((bo3) a74Var).q(new b71(nv4Var, wmVar, i8));
                        } else {
                            nv4Var.a(wmVar, i8);
                        }
                        break;
                    } catch (y64 unused) {
                        nv4Var.d.R(wmVar, i8 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ qh2(ne1 ne1Var, int i, List list, gg2 gg2Var) {
        this.R = 0;
        this.T = ne1Var;
        this.S = i;
        this.U = list;
        this.V = gg2Var;
    }

    public /* synthetic */ qh2(Object obj, Object obj2, int i, Object obj3, int i2) {
        this.R = i2;
        this.T = obj;
        this.U = obj2;
        this.S = i;
        this.V = obj3;
    }
}
