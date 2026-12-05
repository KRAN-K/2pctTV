package defpackage;

import android.view.View;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b03 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ y50 S;
    public final /* synthetic */ PlayerActivity T;

    public /* synthetic */ b03(int i, y50 y50Var, PlayerActivity playerActivity) {
        this.R = i;
        this.S = y50Var;
        this.T = playerActivity;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object objA;
        Object objA2;
        boolean z;
        double d;
        int i = this.R;
        y50 y50Var = this.S;
        PlayerActivity playerActivity = this.T;
        switch (i) {
            case 0:
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(y50Var, "$session");
                k26.c();
                sj3 sj3Var = y50Var.j;
                if (sj3Var != null) {
                    long jA = playerActivity.B2;
                    if (jA < 0) {
                        jA = sj3Var.a();
                    }
                    long j = jA - ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS;
                    long j2 = j >= 0 ? j : 0L;
                    playerActivity.B2 = j2;
                    sj3Var.s(new cg2(j2));
                    playerActivity.l4(8000L);
                    playerActivity.U1(true);
                    playerActivity.V1(true);
                    break;
                }
                break;
            case 1:
                mi3 mi3Var2 = PlayerActivity.b9;
                xv1.f(y50Var, "$session");
                k26.c();
                sj3 sj3Var2 = y50Var.j;
                if (sj3Var2 != null) {
                    long jG = sj3Var2.g();
                    Long lValueOf = Long.valueOf(jG);
                    if (jG <= 0) {
                        lValueOf = null;
                    }
                    long jLongValue = lValueOf != null ? lValueOf.longValue() : Long.MAX_VALUE;
                    long jA2 = playerActivity.B2;
                    if (jA2 < 0) {
                        jA2 = sj3Var2.a();
                    }
                    long j3 = jA2 + ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS;
                    if (j3 <= jLongValue) {
                        jLongValue = j3;
                    }
                    playerActivity.B2 = jLongValue;
                    sj3Var2.s(new cg2(jLongValue));
                    playerActivity.l4(8000L);
                    playerActivity.U1(false);
                    playerActivity.V1(false);
                    break;
                }
                break;
            default:
                mi3 mi3Var3 = PlayerActivity.b9;
                xv1.f(y50Var, "$session");
                try {
                    k26.c();
                    mi5 mi5Var = y50Var.i;
                    if (mi5Var == null || !mi5Var.g()) {
                        d = 0.0d;
                    } else {
                        mi5Var.d();
                        d = mi5Var.l;
                    }
                    objA = Integer.valueOf((int) (d * 100.0d));
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = 50;
                }
                int iIntValue = ((Number) objA).intValue();
                try {
                    k26.c();
                    mi5 mi5Var2 = y50Var.i;
                    if (mi5Var2 == null || !mi5Var2.g()) {
                        z = false;
                    } else {
                        mi5Var2.d();
                        if (mi5Var2.m) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    objA2 = Boolean.valueOf(z);
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                Object obj = Boolean.FALSE;
                if (objA2 instanceof dm3) {
                    objA2 = obj;
                }
                playerActivity.E4(iIntValue, ((Boolean) objA2).booleanValue(), new i53(0, y50Var, playerActivity), new i53(1, y50Var, playerActivity));
                break;
        }
    }

    public /* synthetic */ b03(y50 y50Var, PlayerActivity playerActivity) {
        this.R = 2;
        this.T = playerActivity;
        this.S = y50Var;
    }
}
