package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ff0 implements gd3 {
    public static final ff0 b = new ff0(0);
    public static final ff0 c = new ff0(1);
    public final /* synthetic */ int a;

    public /* synthetic */ ff0(int i) {
        this.a = i;
    }

    @Override // defpackage.gd3
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            default:
                return null;
        }
    }
}
