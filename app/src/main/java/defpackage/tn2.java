package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tn2 implements m44, Serializable {
    public final int R;

    public tn2() {
        cu3.c(2, "expectedValuesPerKey");
        this.R = 2;
    }

    @Override // defpackage.m44
    public final Object get() {
        return new ArrayList(this.R);
    }
}
