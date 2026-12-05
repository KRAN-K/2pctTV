package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c85 extends dc {
    public final /* synthetic */ int a;

    public /* synthetic */ c85(int i) {
        this.a = i;
    }

    @Override // defpackage.dc
    public hc buildClient(Context context, Looper looper, mb0 mb0Var, Object obj, sg0 sg0Var, nu2 nu2Var) {
        switch (this.a) {
            case 2:
                return new p95(context, looper, mb0Var, (r94) obj, sg0Var, nu2Var);
            case 3:
                return new t95(context, looper, 308, mb0Var, sg0Var, nu2Var);
            case 8:
                return new al5(context, looper, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, mb0Var, sg0Var, nu2Var);
            default:
                return super.buildClient(context, looper, mb0Var, obj, sg0Var, nu2Var);
        }
    }

    @Override // defpackage.dc
    public hc buildClient(Context context, Looper looper, mb0 mb0Var, Object obj, hi1 hi1Var, ii1 ii1Var) {
        switch (this.a) {
            case 0:
                mb0Var.getClass();
                Integer num = mb0Var.g;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new rv3(context, looper, mb0Var, bundle, hi1Var, ii1Var);
            case 1:
                throw sc0.d(obj);
            case 2:
            case 3:
            default:
                return super.buildClient(context, looper, mb0Var, obj, hi1Var, ii1Var);
            case 4:
                f50 f50Var = (f50) obj;
                k26.i(f50Var, "Setting the API options is required.");
                return new nj6(context, looper, mb0Var, f50Var.b, 0, f50Var.d, f50Var.e, hi1Var, ii1Var);
            case 5:
                f50 f50Var2 = (f50) obj;
                k26.i(f50Var2, "Setting the API options is required.");
                return new ni6(context, looper, mb0Var, f50Var2.b, 0, f50Var2.c, f50Var2.d, hi1Var, ii1Var);
            case 6:
                return new gu5(context, looper, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, mb0Var, hi1Var, ii1Var);
            case 7:
                return new q56(context, looper, 161, mb0Var, hi1Var, ii1Var);
        }
    }
}
