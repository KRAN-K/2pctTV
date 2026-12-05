package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xc implements vo3 {
    public final /* synthetic */ int a;
    public final Object b;

    public xc(t65 t65Var) {
        this.a = 1;
        this.b = new LinkedHashSet();
        t65Var.p("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.vo3
    public final Bundle a() {
        switch (this.a) {
            case 0:
                Bundle bundle = new Bundle();
                ((zc) this.b).l().getClass();
                return bundle;
            default:
                Bundle bundleB = t46.b((qw2[]) Arrays.copyOf(new qw2[0], 0));
                List listW0 = ic0.w0((LinkedHashSet) this.b);
                bundleB.putStringArrayList("classes_to_restore", listW0 instanceof ArrayList ? (ArrayList) listW0 : new ArrayList<>(listW0));
                return bundleB;
        }
    }

    public xc(zc zcVar) {
        this.a = 0;
        this.b = zcVar;
    }
}
