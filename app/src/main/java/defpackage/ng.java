package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ng extends g1 {
    public final transient int W;

    public ng() {
        super(ud0.a(12));
        cu3.c(3, "expectedValuesPerKey");
        this.W = 3;
    }

    @Override // defpackage.g1
    public final Collection d() {
        return new ArrayList(this.W);
    }
}
