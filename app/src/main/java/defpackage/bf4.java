package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class bf4 extends zh implements Cloneable {
    public String T;

    @Override // defpackage.zh
    public String toString() {
        return this.T;
    }

    @Override // defpackage.zh
    public final void v() {
        this.T = null;
    }

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final bf4 clone() {
        try {
            return (bf4) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
