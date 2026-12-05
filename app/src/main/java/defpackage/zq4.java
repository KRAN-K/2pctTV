package defpackage;

import android.util.LruCache;
import android.view.View;
import java.util.Iterator;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvProfileEditActivity;
import org.clipbox.player.tv.TvProfilesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zq4 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ zq4(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object objA;
        Object next;
        switch (this.R) {
            case 0:
                String str = (String) this.S;
                TvProfileEditActivity tvProfileEditActivity = (TvProfileEditActivity) this.T;
                int i = TvProfileEditActivity.F0;
                xv1.f(str, "$code");
                if (!str.equals("photo")) {
                    tvProfileEditActivity.x0 = str;
                    tvProfileEditActivity.y();
                } else {
                    if (tvProfileEditActivity.z0 != null) {
                        LruCache lruCache = ob3.a;
                        if (!ob3.c(tvProfileEditActivity.x0)) {
                            String str2 = "photo-new";
                            if (tvProfileEditActivity.y0 == null) {
                                ic3 ic3Var = ic3.a;
                                Iterator it = ic3.e(tvProfileEditActivity).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        int i2 = ((xb3) next).a;
                                        Integer num = tvProfileEditActivity.w0;
                                        if (num != null && i2 == num.intValue()) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                xb3 xb3Var = (xb3) next;
                                if (xb3Var != null) {
                                    String str3 = xb3Var.c;
                                    String str4 = ob3.c(str3) ? str3 : null;
                                    if (str4 != null) {
                                        str2 = str4;
                                    }
                                }
                            }
                            tvProfileEditActivity.x0 = str2;
                            tvProfileEditActivity.y();
                        }
                    }
                    try {
                        tvProfileEditActivity.A0.a(x16.a());
                        objA = pu4.a;
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    if (em3.a(objA) != null) {
                        df6.o(tvProfileEditActivity, R.string.tv_account_avatar_phone_only, true);
                    }
                }
                break;
            default:
                TvProfilesActivity tvProfilesActivity = (TvProfilesActivity) this.S;
                xb3 xb3Var2 = (xb3) this.T;
                int i3 = TvProfilesActivity.y0;
                int i4 = 2;
                if (tvProfilesActivity.s0) {
                    oi1.p(tvProfilesActivity, null, new ko4(tvProfilesActivity, Integer.valueOf(xb3Var2.a), 5), 2);
                    break;
                } else if (!tvProfilesActivity.u0) {
                    int i5 = xb3Var2.a;
                    ic3 ic3Var2 = ic3.a;
                    if (i5 != ic3.c(tvProfilesActivity)) {
                        oi1.l(tvProfilesActivity, new ko4(tvProfilesActivity, xb3Var2, 6), xb3Var2);
                    } else {
                        cr4 cr4Var = new cr4(tvProfilesActivity, i4);
                        if ((!tvProfilesActivity.t0 && ic3.c) || !ic3.j(tvProfilesActivity, xb3Var2)) {
                            cr4Var.invoke();
                        } else {
                            oi1.l(tvProfilesActivity, new a7(cr4Var, 25), xb3Var2);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
