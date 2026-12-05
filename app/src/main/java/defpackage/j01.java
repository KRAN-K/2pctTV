package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j01 implements h01 {
    public static final qk5 a = new qk5(new j01(), 25);
    public static final Set b = Collections.singleton(e01.d);

    @Override // defpackage.h01
    public final DynamicRangeProfiles a() {
        return null;
    }

    @Override // defpackage.h01
    public final Set b() {
        return b;
    }

    @Override // defpackage.h01
    public final Set c(e01 e01Var) {
        n26.a("DynamicRange is not supported: " + e01Var, e01.d.equals(e01Var));
        return b;
    }
}
