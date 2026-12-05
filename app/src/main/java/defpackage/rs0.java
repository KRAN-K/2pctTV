package defpackage;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rs0 implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ ws0 a;

    public rs0(ws0 ws0Var) {
        this.a = ws0Var;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        ov2 ov2Var = ws0.j;
        this.a.f();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        ov2 ov2Var = ws0.j;
        this.a.f();
    }
}
