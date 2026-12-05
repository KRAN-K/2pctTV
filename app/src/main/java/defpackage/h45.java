package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h45 implements u71 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final xb4 b;
    public final gl0 d;
    public final boolean e;
    public w71 f;
    public int h;
    public final jx2 c = new jx2();
    public byte[] g = new byte[1024];

    public h45(String str, xb4 xb4Var, gl0 gl0Var, boolean z) {
        this.a = str;
        this.b = xb4Var;
        this.d = gl0Var;
        this.e = z;
    }

    public final dj4 a(long j2) {
        dj4 dj4VarZ = this.f.z(0, 3);
        lc1 lc1Var = new lc1();
        lc1Var.l = nl2.n("text/vtt");
        lc1Var.d = this.a;
        lc1Var.q = j2;
        cd2.x(lc1Var, dj4VarZ);
        this.f.r();
        return dj4VarZ;
    }

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        String strH;
        this.f.getClass();
        int length = (int) v71Var.getLength();
        int i2 = this.h;
        byte[] bArr = this.g;
        int i3 = -1;
        if (i2 == bArr.length) {
            this.g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.g;
        int i4 = this.h;
        int i5 = v71Var.read(bArr2, i4, bArr2.length - i4);
        if (i5 != -1) {
            int i6 = this.h + i5;
            this.h = i6;
            if (length == -1 || i6 != length) {
                return 0;
            }
        }
        jx2 jx2Var = new jx2(this.g);
        i45.d(jx2Var);
        String strH2 = jx2Var.h(v80.c);
        long j2 = 0;
        long jC = 0;
        while (true) {
            int i7 = i3;
            Matcher matcher = null;
            if (TextUtils.isEmpty(strH2)) {
                while (true) {
                    String strH3 = jx2Var.h(v80.c);
                    if (strH3 == null) {
                        break;
                    }
                    if (i45.a.matcher(strH3).matches()) {
                        do {
                            strH = jx2Var.h(v80.c);
                            if (strH == null) {
                                break;
                            }
                        } while (!strH.isEmpty());
                    } else {
                        Matcher matcher2 = g45.a.matcher(strH3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    a(0L);
                    return i7;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jC2 = i45.c(strGroup);
                long jB = this.b.b(((((j2 + jC2) - jC) * 90000) / 1000000) % 8589934592L);
                dj4 dj4VarA = a(jB - jC2);
                byte[] bArr3 = this.g;
                int i8 = this.h;
                jx2 jx2Var2 = this.c;
                jx2Var2.E(i8, bArr3);
                dj4VarA.b(jx2Var2, this.h, 0);
                dj4VarA.a(jB, 1, this.h, 0, null);
                return i7;
            }
            if (strH2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = i.matcher(strH2);
                if (!matcher3.find()) {
                    throw nx2.a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strH2));
                }
                Matcher matcher4 = j.matcher(strH2);
                if (!matcher4.find()) {
                    throw nx2.a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strH2));
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = i45.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                j2 = (Long.parseLong(strGroup3) * 1000000) / 90000;
            }
            strH2 = jx2Var.h(v80.c);
            i3 = i7;
        }
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        mq0 mq0Var = (mq0) v71Var;
        mq0Var.j(this.g, 0, 6, false);
        byte[] bArr = this.g;
        jx2 jx2Var = this.c;
        jx2Var.E(6, bArr);
        if (i45.a(jx2Var)) {
            return true;
        }
        mq0Var.j(this.g, 6, 3, false);
        jx2Var.E(9, this.g);
        return i45.a(jx2Var);
    }

    @Override // defpackage.u71
    public final void g(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.f = this.e ? new ah2(w71Var, this.d) : w71Var;
        w71Var.A(new cn(-9223372036854775807L));
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
