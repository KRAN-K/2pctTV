package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w34 extends u02 implements df1 {
    public final /* synthetic */ double R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w34(double d, long j) {
        super(1);
        this.R = d;
        this.S = j;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        y82 y82Var = (y82) obj;
        xv1.f(y82Var, "m");
        b92 b92Var = (b92) y82Var;
        long j = Long.parseLong((String) ((z82) b92Var.a()).get(1));
        long j2 = Long.parseLong((String) ((z82) b92Var.a()).get(2));
        long j3 = Long.parseLong((String) ((z82) b92Var.a()).get(3));
        String str = (String) ((z82) b92Var.a()).get(4);
        String str2 = (String) ((z82) b92Var.a()).get(5);
        int length = str2.length();
        long j4 = Long.parseLong(str2);
        if (length == 2) {
            j4 *= (long) 10;
        }
        long j5 = (j2 * ((long) 60)) + (j * ((long) 3600)) + j3;
        long j6 = 1000;
        long j7 = (long) ((((j5 * j6) + j4) * this.R) + this.S);
        if (j7 < 0) {
            j7 = 0;
        }
        long j8 = 3600000;
        long j9 = j7 / j8;
        long j10 = j7 % j8;
        long j11 = 60000;
        long j12 = j10 / j11;
        long j13 = j10 % j11;
        long j14 = j13 / j6;
        long j15 = j13 % j6;
        return str2.length() == 2 ? String.format(Locale.US, "%02d:%02d:%02d%s%02d", Arrays.copyOf(new Object[]{Long.valueOf(j9), Long.valueOf(j12), Long.valueOf(j14), str, Long.valueOf(j15 / ((long) 10))}, 5)) : String.format(Locale.US, "%02d:%02d:%02d%s%03d", Arrays.copyOf(new Object[]{Long.valueOf(j9), Long.valueOf(j12), Long.valueOf(j14), str, Long.valueOf(j15)}, 5));
    }
}
