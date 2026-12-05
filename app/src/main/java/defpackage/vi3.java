package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vi3 {
    public final /* synthetic */ wi3 a;

    public vi3(wi3 wi3Var) {
        this.a = wi3Var;
    }

    public final void a(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        wi3 wi3Var = this.a;
        wi3Var.g = string;
        wi3Var.h = bundle.getString("transferableTitle");
    }
}
