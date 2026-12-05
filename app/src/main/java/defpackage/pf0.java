package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Range;
import java.util.ArrayList;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pf0 implements gt2, rr {
    public boolean R;
    public final Object S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;

    public pf0(ki1 ki1Var, hc hcVar, sc scVar) {
        this.W = ki1Var;
        this.U = null;
        this.V = null;
        this.R = false;
        this.S = hcVar;
        this.T = scVar;
    }

    @Override // defpackage.rr
    public void A(yg0 yg0Var) {
        ((ki1) this.W).d0.post(new kg1(13, this, yg0Var, false));
    }

    public np0 a() {
        r26.g(!this.R);
        this.R = true;
        if (((ah2) this.U) == null) {
            this.U = new ah2(new wj[0]);
        }
        if (((h93) this.W) == null) {
            this.W = new h93((PlayerActivity) this.S, 6);
        }
        return new np0(this);
    }

    public void b(ga3 ga3Var) {
        synchronized (this) {
            try {
                if (((ga3) this.U).equals(ga3Var)) {
                    return;
                }
                this.U = ga3Var;
                ga3Var.toString();
                ej5.a("StreamStateObserver");
                ((bo2) this.T).i(ga3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(yg0 yg0Var) {
        k85 k85Var = (k85) ((ki1) this.W).a0.get((sc) this.T);
        if (k85Var != null) {
            k85Var.o(yg0Var);
        }
    }

    @Override // defpackage.gt2
    public void n(Object obj) {
        w20 w20Var = (w20) obj;
        w20 w20Var2 = w20.CLOSING;
        ga3 ga3Var = ga3.R;
        if (w20Var == w20Var2 || w20Var == w20.CLOSED || w20Var == w20.RELEASING || w20Var == w20.RELEASED) {
            b(ga3Var);
            if (this.R) {
                this.R = false;
                gg1 gg1Var = (gg1) this.W;
                if (gg1Var != null) {
                    gg1Var.cancel(false);
                    this.W = null;
                    return;
                }
                return;
            }
            return;
        }
        if ((w20Var == w20.OPENING || w20Var == w20.OPEN || w20Var == w20.PENDING_OPEN) && !this.R) {
            v20 v20Var = (v20) this.S;
            b(ga3Var);
            ArrayList arrayList = new ArrayList();
            s70 s70VarH = di5.h(gg1.b(f56.a(new p00(this, v20Var, arrayList))), new ba3(this), a66.a());
            ba3 ba3Var = new ba3(this);
            s70 s70VarH2 = di5.h(s70VarH, new b11(ba3Var, 5), a66.a());
            this.W = s70VarH2;
            l65 l65Var = new l65(this, arrayList, v20Var, 22, false);
            s70VarH2.a(new lg1(s70VarH2, l65Var, 0), a66.a());
            this.R = true;
        }
    }

    @Override // defpackage.gt2
    public void onError(Throwable th) {
        gg1 gg1Var = (gg1) this.W;
        if (gg1Var != null) {
            gg1Var.cancel(false);
            this.W = null;
        }
        b(ga3.R);
    }

    public pf0(v20 v20Var, bo2 bo2Var, ia3 ia3Var) {
        this.R = false;
        this.S = v20Var;
        this.T = bo2Var;
        this.V = ia3Var;
        synchronized (this) {
            this.U = (ga3) bo2Var.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    public pf0(k00 k00Var, e20 e20Var, ds3 ds3Var) {
        Range range;
        t75 qk5Var;
        this.R = false;
        this.W = new s75(this);
        this.S = k00Var;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                range = (Range) e20Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
            } catch (AssertionError unused) {
                ej5.i("ZoomControl");
                range = null;
            }
            if (range != null) {
                ka kaVar = new ka();
                boolean z = false;
                kaVar.R = false;
                kaVar.S = (Range) e20Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
                if (Build.VERSION.SDK_INT >= 34) {
                    int[] iArr = (int[]) ((CameraCharacteristics) e20Var.b.S).get(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES);
                    if (iArr != null) {
                        for (int i : iArr) {
                            if (i == 1) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
                kaVar.R = z;
                qk5Var = kaVar;
            } else {
                qk5Var = new qk5(e20Var, 18);
            }
        } else {
            qk5Var = new qk5(e20Var, 18);
        }
        this.V = qk5Var;
        v75 v75Var = new v75(qk5Var.c(), qk5Var.g());
        this.T = v75Var;
        v75Var.e();
        this.U = new bo2(new am(v75Var.d(), v75Var.b(), v75Var.c(), v75Var.a()));
        k00Var.i((s75) this.W);
    }

    public pf0(Context context, oy4 oy4Var) {
        this.S = context.getApplicationContext();
        this.T = oy4Var;
        this.W = yb0.a;
    }

    public pf0() {
        this.S = null;
        this.T = fj.c;
        this.V = oi1.X;
    }

    public pf0(PlayerActivity playerActivity) {
        this.S = playerActivity;
        this.T = fj.c;
        this.V = oi1.X;
    }
}
