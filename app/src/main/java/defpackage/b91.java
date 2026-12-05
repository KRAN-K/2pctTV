package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b91 extends go3 {
    public final HashMap V = new HashMap();

    @Override // defpackage.go3
    public final do3 d(Object obj) {
        return (do3) this.V.get(obj);
    }

    @Override // defpackage.go3
    public final Object e(Object obj) {
        Object objE = super.e(obj);
        this.V.remove(obj);
        return objE;
    }
}
