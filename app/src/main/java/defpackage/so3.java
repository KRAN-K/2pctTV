package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class so3 implements vo3 {
    public final t65 a;
    public boolean b;
    public Bundle c;
    public final f74 d;

    public so3(t65 t65Var, o05 o05Var) {
        xv1.f(t65Var, "savedStateRegistry");
        this.a = t65Var;
        this.d = di5.e(new ro3(o05Var, 0));
    }

    @Override // defpackage.vo3
    public final Bundle a() {
        Bundle bundleB = t46.b((qw2[]) Arrays.copyOf(new qw2[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleB.putAll(bundle);
        }
        for (Map.Entry entry : ((to3) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((md1) ((oo3) entry.getValue()).a.W).a();
            if (!bundleA.isEmpty()) {
                xv1.f(str, "key");
                bundleB.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundleB;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle bundleG = this.a.g("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleB = t46.b((qw2[]) Arrays.copyOf(new qw2[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleB.putAll(bundle);
        }
        if (bundleG != null) {
            bundleB.putAll(bundleG);
        }
        this.c = bundleB;
        this.b = true;
    }
}
