package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zh {
    public final /* synthetic */ int R;
    public int S;

    public static String b(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static int t(int i) {
        return (i >> 24) & 255;
    }

    public static void w(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    public void a(int i) {
        this.S = i | this.S;
    }

    public boolean c(int i) {
        return (this.S & i) == i;
    }

    public abstract int e();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int l();

    public boolean n() {
        return this.S == 4;
    }

    public boolean o() {
        return this.S == 1;
    }

    public boolean p() {
        return this.S == 7;
    }

    public boolean r() {
        return this.S == 3;
    }

    public boolean s() {
        return this.S == 2;
    }

    public String toString() {
        switch (this.R) {
            case 0:
                return b(this.S);
            default:
                return super.toString();
        }
    }

    public abstract void v();

    public /* synthetic */ zh(int i, int i2) {
        this.R = i2;
        this.S = i;
    }
}
