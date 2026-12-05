package defpackage;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class dc extends gc {
    public hc buildClient(Context context, Looper looper, mb0 mb0Var, Object obj, hi1 hi1Var, ii1 ii1Var) {
        return buildClient(context, looper, mb0Var, obj, (sg0) hi1Var, (nu2) ii1Var);
    }

    public hc buildClient(Context context, Looper looper, mb0 mb0Var, Object obj, sg0 sg0Var, nu2 nu2Var) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }
}
