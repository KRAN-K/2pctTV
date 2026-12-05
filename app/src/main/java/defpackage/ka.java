package defpackage;

import android.content.Context;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Range;
import android.util.SparseBooleanArray;
import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ka implements t75, pk2, lj3 {
    public boolean R;
    public Object S;

    public /* synthetic */ ka(Object obj) {
        this.S = obj;
    }

    public static ka j(Context context) {
        bv5 yu5Var;
        try {
            try {
                try {
                    IBinder iBinderA = n01.b(context, n01.b, "com.google.android.gms.ads.dynamite").a("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderA == null) {
                        yu5Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        yu5Var = iInterfaceQueryLocalInterface instanceof bv5 ? (bv5) iInterfaceQueryLocalInterface : new yu5(iBinderA, "com.google.android.gms.gass.internal.clearcut.IGassClearcut", 3);
                    }
                    yu5Var.j0(new ft2(context));
                    return new ka(yu5Var);
                } catch (Exception e) {
                    throw new ku5(e);
                }
            } catch (RemoteException | NullPointerException | SecurityException | ku5 unused) {
                return new ka((bv5) new dv5("com.google.android.gms.gass.internal.clearcut.IGassClearcut", 3));
            }
        } catch (Exception e2) {
            throw new ku5(e2);
        }
    }

    @Override // defpackage.pk2
    public boolean F(zj2 zj2Var) {
        ((ji4) this.S).b.onMenuOpened(108, zj2Var);
        return true;
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        mi5 mi5Var = (mi5) this.S;
        boolean z = this.R;
        mi5Var.getClass();
        md5 md5Var = (md5) ((nj6) obj).getService();
        double d = mi5Var.l;
        boolean z2 = mi5Var.m;
        Parcel parcelA0 = md5Var.A0();
        int i = bj5.a;
        parcelA0.writeInt(z ? 1 : 0);
        parcelA0.writeDouble(d);
        parcelA0.writeInt(z2 ? 1 : 0);
        md5Var.D0(8, parcelA0);
        ((i94) obj2).b(null);
    }

    public void b(int i) {
        r26.g(!this.R);
        ((SparseBooleanArray) this.S).append(i, true);
    }

    @Override // defpackage.t75
    public float c() {
        return ((Float) ((Range) this.S).getUpper()).floatValue();
    }

    @Override // defpackage.pk2
    public void d(zj2 zj2Var, boolean z) {
        k4 k4Var;
        ji4 ji4Var = (ji4) this.S;
        if (this.R) {
            return;
        }
        this.R = true;
        ActionMenuView actionMenuView = ji4Var.a.a.R;
        if (actionMenuView != null && (k4Var = actionMenuView.n0) != null) {
            k4Var.f();
            f4 f4Var = k4Var.l0;
            if (f4Var != null && f4Var.b()) {
                f4Var.i.dismiss();
            }
        }
        ji4Var.b.onPanelClosed(108, zj2Var);
        this.R = false;
    }

    public db1 e() {
        r26.g(!this.R);
        this.R = true;
        return new db1((SparseBooleanArray) this.S);
    }

    public boolean f() {
        return this.R;
    }

    @Override // defpackage.t75
    public float g() {
        return ((Float) ((Range) this.S).getLower()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    public boolean h(CharSequence charSequence, int i) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            throw new IllegalArgumentException();
        }
        oi1 oi1Var = (oi1) this.S;
        if (oi1Var == null) {
            return f();
        }
        oi1Var.getClass();
        char c = 0;
        c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            ka kaVar = w94.a;
            if (directionality == 0) {
                c = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        c = 2;
                        continue;
                }
            }
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return f();
        }
        return false;
    }

    public synchronized void i(al3 al3Var, boolean z) {
        try {
            if (this.R || z) {
                ((Handler) this.S).obtainMessage(1, al3Var).sendToTarget();
            } else {
                this.R = true;
                al3Var.b();
                this.R = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.t75
    public void l(g10 g10Var) {
        g10Var.b(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(1.0f));
        if (!this.R || Build.VERSION.SDK_INT < 34) {
            return;
        }
        g10Var.b(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1);
    }

    public /* synthetic */ ka(Object obj, boolean z) {
        this.S = obj;
        this.R = z;
    }

    public ka(bv5 bv5Var) {
        this.S = bv5Var;
        this.R = true;
    }

    public ka(int i) {
        switch (i) {
            case 5:
                this.S = new Handler(Looper.getMainLooper(), new xs(1));
                break;
            default:
                this.S = new SparseBooleanArray();
                break;
        }
    }

    public ka(oi1 oi1Var, boolean z) {
        this(oi1Var);
        this.R = z;
    }

    public ka(boolean z, String str) {
        this.R = z;
        this.S = str;
    }

    @Override // defpackage.t75
    public void o() {
    }

    @Override // defpackage.t75
    public void a(TotalCaptureResult totalCaptureResult) {
    }
}
