package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class le5 implements ob5 {
    public static final le5 b = new le5(0);
    public static final le5 c = new le5(1);
    public static final le5 d = new le5(2);
    public static final le5 e = new le5(3);
    public static final le5 f = new le5(4);
    public static final le5 g = new le5(5);
    public static final le5 h = new le5(6);
    public static final le5 i = new le5(7);
    public final /* synthetic */ int a;

    public /* synthetic */ le5(int i2) {
        this.a = i2;
    }

    @Override // defpackage.ob5
    public final boolean zza(int i2) {
        switch (this.a) {
            case 0:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5;
            case 1:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 1000;
            case 2:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 3:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 4:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 5:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case 6:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        return true;
                    default:
                        return false;
                }
            default:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
        }
    }
}
