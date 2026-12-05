package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f21 implements yt1 {
    public final boolean R;

    public f21(boolean z) {
        this.R = z;
    }

    @Override // defpackage.yt1
    public final boolean a() {
        return this.R;
    }

    @Override // defpackage.yt1
    public final tq2 d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.R ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
