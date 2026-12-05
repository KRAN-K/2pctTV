package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class fn0 extends IOException {
    public static final /* synthetic */ int S = 0;
    public final int R;

    public fn0(int i) {
        this.R = i;
    }

    public fn0(int i, Exception exc) {
        super(exc);
        this.R = i;
    }

    public fn0(String str, int i) {
        super(str);
        this.R = i;
    }

    public fn0(String str, Exception exc, int i) {
        super(str, exc);
        this.R = i;
    }
}
