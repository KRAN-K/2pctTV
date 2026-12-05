package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q61 extends ez2 {
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public final int a0;
    public final String b0;
    public final int c0;
    public final mc1 d0;
    public final int e0;
    public final aj2 f0;
    public final boolean g0;

    static {
        int i = lw4.a;
        h0 = Integer.toString(1001, 36);
        i0 = Integer.toString(1002, 36);
        j0 = Integer.toString(1003, 36);
        k0 = Integer.toString(1004, 36);
        l0 = Integer.toString(1005, 36);
        m0 = Integer.toString(1006, 36);
    }

    public q61(int i, int i2, Exception exc) {
        this(i, exc, i2, null, -1, null, 4, false);
    }

    public final q61 b(aj2 aj2Var) {
        String message = getMessage();
        int i = lw4.a;
        return new q61(message, getCause(), this.R, this.a0, this.b0, this.c0, this.d0, this.e0, aj2Var, this.S, this.g0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q61(String str, Throwable th, int i, int i2, String str2, int i3, mc1 mc1Var, int i4, aj2 aj2Var, long j, boolean z) {
        super(str, th, i, j);
        Bundle bundle = Bundle.EMPTY;
        r26.c(!z || i2 == 1);
        r26.c(th != null || i2 == 3);
        this.a0 = i2;
        this.b0 = str2;
        this.c0 = i3;
        this.d0 = mc1Var;
        this.e0 = i4;
        this.f0 = aj2Var;
        this.g0 = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q61(int i, Throwable th, int i2, String str, int i3, mc1 mc1Var, int i4, boolean z) {
        String str2;
        int i5;
        mc1 mc1Var2;
        String string;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            mc1Var2 = mc1Var;
            string = "Source error";
        } else if (i != 1) {
            if (i != 3) {
                string = "Unexpected runtime error";
            } else {
                string = "Remote error";
            }
            str2 = str;
            i5 = i3;
            mc1Var2 = mc1Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            mc1Var2 = mc1Var;
            sb.append(mc1Var2);
            sb.append(", format_supported=");
            sb.append(lw4.v(i4));
            string = sb.toString();
        }
        this(TextUtils.isEmpty(null) ? string : t00.p(string, ": null"), th, i2, i, str2, i5, mc1Var2, i4, null, SystemClock.elapsedRealtime(), z);
    }
}
