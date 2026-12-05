package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zo3 implements xj0 {
    public static final zo3 R = new zo3();
    public static final tj2 S;

    static {
        Pattern pattern = tj2.d;
        S = ok5.a("text/plain; charset=UTF-8");
    }

    @Override // defpackage.xj0
    public final Object convert(Object obj) {
        return im0.n(String.valueOf(obj), S);
    }
}
