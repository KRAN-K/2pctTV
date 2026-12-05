package defpackage;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b6 implements ComponentCallbacks {
    public final /* synthetic */ s R;

    public b6(s sVar) {
        this.R = sVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xv1.f(configuration, "newConfig");
        this.R.invoke();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
