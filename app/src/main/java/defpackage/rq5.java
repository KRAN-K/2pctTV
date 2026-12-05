package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rq5 extends ar5 {
    public final hk5 f;
    public final dk5 g;
    public final i65 h;
    public boolean i;

    public rq5(Context context) {
        super("com.google.android.gms.ads.adshield.internal.IAdShieldClient", 3);
        this.i = false;
        gk5.m(context, false);
        hk5 hk5Var = new hk5(context, 0);
        this.f = hk5Var;
        i65 i65Var = new i65();
        i65Var.a = "googleads.g.doubleclick.net";
        i65Var.b = "/pagead/ads";
        i65Var.c = new String[]{".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
        i65Var.d = hk5Var;
        this.h = i65Var;
        gk5.m(context, true);
        this.g = new dk5(context);
    }

    public final ft2 B0(zq1 zq1Var, zq1 zq1Var2, boolean z) {
        Uri uriG;
        try {
            Uri uri = (Uri) ft2.C0(zq1Var);
            Context context = (Context) ft2.C0(zq1Var2);
            i65 i65Var = this.h;
            if (z) {
                hk5 hk5Var = (hk5) i65Var.d;
                char[] cArr = ym5.a;
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    throw new IllegalStateException("The caller must not be called from the UI thread.");
                }
                uriG = i65.g(uri, hk5Var.f(context, null, 1, null, null, null));
            } else {
                i65Var.getClass();
                try {
                    uriG = i65.g(uri, ((hk5) i65Var.d).f(context, uri.getQueryParameter("ai"), 3, null, null, null));
                } catch (UnsupportedOperationException unused) {
                    throw new lk5("Provided Uri is not in a valid state");
                }
            }
            return new ft2(uriG);
        } catch (lk5 unused2) {
            return null;
        }
    }

    @Override // defpackage.er5
    public final String zze(zq1 zq1Var, String str) {
        return this.f.f((Context) ft2.C0(zq1Var), str, 3, null, null, null);
    }

    @Override // defpackage.er5
    public final String zzg(zq1 zq1Var, byte[] bArr) {
        byte[] bArrB;
        Context context = (Context) ft2.C0(zq1Var);
        hk5 hk5Var = this.f;
        hk5Var.getClass();
        char[] cArr = ym5.a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("The caller must not be called from the UI thread.");
        }
        String strF = hk5Var.f(context, null, 1, null, null, bArr);
        dk5 dk5Var = this.g;
        if (dk5Var == null || !this.i) {
            return strF;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("The caller must not be called from the UI thread.");
        }
        String strF2 = dk5Var.f(context, null, 1, null, null, bArr);
        boolean z = vh5.a;
        xd5 xd5VarM = ce5.m();
        try {
            byte[] bytes = strF.length() < 3 ? strF.getBytes("ISO-8859-1") : gi5.e(strF, true);
            ua5 ua5VarI = va5.i(0, bytes, bytes.length);
            if (xd5VarM.T) {
                xd5VarM.h();
                xd5VarM.T = false;
            }
            ce5.n((ce5) xd5VarM.S, ua5VarI);
            byte[] bytes2 = strF2.length() < 3 ? strF2.getBytes("ISO-8859-1") : gi5.e(strF2, true);
            ua5 ua5VarI2 = va5.i(0, bytes2, bytes2.length);
            if (xd5VarM.T) {
                xd5VarM.h();
                xd5VarM.T = false;
            }
            ce5.o((ce5) xd5VarM.S, ua5VarI2);
            bArrB = ((ce5) xd5VarM.e()).b();
        } catch (UnsupportedEncodingException | GeneralSecurityException unused) {
            bArrB = null;
        }
        String strEncodeToString = bArrB != null ? Base64.encodeToString(bArrB, 11) : Integer.toString(7);
        this.i = false;
        return strEncodeToString;
    }

    @Override // defpackage.er5
    public final String zzk(zq1 zq1Var, zq1 zq1Var2, zq1 zq1Var3) {
        return this.f.f((Context) ft2.C0(zq1Var), null, 2, (View) ft2.C0(zq1Var2), (Activity) ft2.C0(zq1Var3), null);
    }

    @Override // defpackage.er5
    public final void zzl(zq1 zq1Var) {
        Long l;
        MotionEvent motionEvent = (MotionEvent) ft2.C0(zq1Var);
        hk5 hk5Var = (hk5) this.h.d;
        synchronized (hk5Var) {
            try {
                if (hk5Var.q) {
                    hk5Var.g = 0L;
                    hk5Var.c = 0L;
                    hk5Var.d = 0L;
                    hk5Var.e = 0L;
                    hk5Var.f = 0L;
                    hk5Var.h = 0L;
                    hk5Var.i = 0L;
                    if (hk5Var.b.size() > 0) {
                        Iterator it = hk5Var.b.iterator();
                        while (it.hasNext()) {
                            ((MotionEvent) it.next()).recycle();
                        }
                        hk5Var.b.clear();
                    } else {
                        MotionEvent motionEvent2 = hk5Var.a;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                    }
                    hk5Var.a = null;
                    hk5Var.q = false;
                }
                int action = motionEvent.getAction();
                if (action == 0) {
                    hk5Var.j = 0.0d;
                    hk5Var.k = motionEvent.getRawX();
                    hk5Var.l = motionEvent.getRawY();
                } else if (action == 1 || action == 2) {
                    double rawX = motionEvent.getRawX();
                    double rawY = motionEvent.getRawY();
                    double d = rawX - hk5Var.k;
                    double d2 = rawY - hk5Var.l;
                    hk5Var.j += Math.sqrt((d2 * d2) + (d * d));
                    hk5Var.k = rawX;
                    hk5Var.l = rawY;
                }
                int action2 = motionEvent.getAction();
                if (action2 != 0) {
                    try {
                        if (action2 == 1) {
                            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                            hk5Var.a = motionEventObtain;
                            hk5Var.b.add(motionEventObtain);
                            if (hk5Var.b.size() > 6) {
                                ((MotionEvent) hk5Var.b.remove()).recycle();
                            }
                            hk5Var.e++;
                            hk5Var.g = hk5Var.a(new Throwable().getStackTrace());
                        } else if (action2 == 2) {
                            hk5Var.d += (long) (motionEvent.getHistorySize() + 1);
                            wm5 wm5VarE = hk5Var.e(motionEvent);
                            Long l2 = wm5VarE.e;
                            if (l2 != null && wm5VarE.h != null) {
                                hk5Var.h = l2.longValue() + wm5VarE.h.longValue() + hk5Var.h;
                            }
                            if (hk5Var.s != null && (l = wm5VarE.f) != null && wm5VarE.i != null) {
                                hk5Var.i = l.longValue() + wm5VarE.i.longValue() + hk5Var.i;
                            }
                        } else if (action2 == 3) {
                            hk5Var.f++;
                        }
                    } catch (zl5 unused) {
                    }
                } else {
                    hk5Var.m = motionEvent.getX();
                    hk5Var.n = motionEvent.getY();
                    hk5Var.o = motionEvent.getRawX();
                    hk5Var.p = motionEvent.getRawY();
                    hk5Var.c++;
                }
                hk5Var.r = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
