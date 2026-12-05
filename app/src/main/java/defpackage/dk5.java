package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dk5 extends gk5 {
    public static final /* synthetic */ int D = 0;
    public AdvertisingIdClient.Info C;

    @Override // defpackage.gk5
    public final sb6 b(Context context, View view, Activity activity) {
        return null;
    }

    @Override // defpackage.gk5
    public final sb6 d(Context context, View view, Activity activity) {
        return null;
    }

    @Override // defpackage.gk5
    public final ArrayList h(sm5 sm5Var, Context context, sb6 sb6Var, ov5 ov5Var) {
        ArrayList arrayList = new ArrayList();
        if (sm5Var.b == null) {
            return arrayList;
        }
        arrayList.add(new lo5(sm5Var, "ysEnh8zkgcN8WwINs5FP7vGybZW2TtVSX36HO6emvdUrcCkVbC9hrF5Pe5ZSZx3i", "3LpdW89cIASEFv5WvS5ZDEWsiVGQitP33SL3WZgJ6zE=", sb6Var, sm5Var.a(), 24));
        return arrayList;
    }

    @Override // defpackage.gk5
    public final void i(sm5 sm5Var, Context context, sb6 sb6Var, ov5 ov5Var) {
        if (!sm5Var.m) {
            gk5.n(h(sm5Var, context, sb6Var, ov5Var));
            return;
        }
        AdvertisingIdClient.Info info = this.C;
        if (info != null) {
            String id = info.getId();
            if (!TextUtils.isEmpty(id)) {
                sb6Var.m(ym5.b(id));
                if (sb6Var.T) {
                    sb6Var.h();
                    sb6Var.T = false;
                }
                uc5.b0((uc5) sb6Var.S);
                boolean zIsLimitAdTrackingEnabled = this.C.isLimitAdTrackingEnabled();
                if (sb6Var.T) {
                    sb6Var.h();
                    sb6Var.T = false;
                }
                uc5.S((uc5) sb6Var.S, zIsLimitAdTrackingEnabled);
            }
            this.C = null;
        }
    }
}
