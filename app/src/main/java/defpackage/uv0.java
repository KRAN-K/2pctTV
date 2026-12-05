package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uv0 {
    public static final uv0 b = new uv0(0);
    public static final uv0 c = new uv0(1);
    public static final uv0 d = new uv0(2);
    public final /* synthetic */ int a;

    public /* synthetic */ uv0(int i) {
        this.a = i;
    }

    public final boolean a(int i) {
        switch (this.a) {
            case 0:
                return false;
            case 1:
                return (i == 3 || i == 5) ? false : true;
            default:
                return i == 2;
        }
    }
}
