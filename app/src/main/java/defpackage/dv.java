package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dv extends av {
    public final /* synthetic */ fv a;

    public dv(fv fvVar) {
        this.a = fvVar;
    }

    @Override // defpackage.av
    public final void c(int i, View view) {
        if (i == 5) {
            this.a.cancel();
        }
    }

    @Override // defpackage.av
    public final void b(View view) {
    }
}
