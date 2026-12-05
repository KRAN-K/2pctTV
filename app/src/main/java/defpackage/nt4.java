package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nt4 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final r74 b;
    public volatile int c = 0;

    public nt4(r74 r74Var, int i) {
        this.b = r74Var;
        this.a = i;
    }

    public final int a(int i) {
        dl2 dl2VarB = b();
        int iA = dl2VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) dl2VarB.U;
        int i2 = iA + dl2VarB.R;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final dl2 b() {
        ThreadLocal threadLocal = d;
        dl2 dl2Var = (dl2) threadLocal.get();
        if (dl2Var == null) {
            dl2Var = new dl2();
            threadLocal.set(dl2Var);
        }
        el2 el2Var = (el2) this.b.S;
        int iA = el2Var.a(6);
        if (iA != 0) {
            int i = iA + el2Var.R;
            int i2 = (this.a * 4) + ((ByteBuffer) el2Var.U).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) el2Var.U).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) el2Var.U;
            dl2Var.U = byteBuffer;
            if (byteBuffer != null) {
                dl2Var.R = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                dl2Var.S = i4;
                dl2Var.T = ((ByteBuffer) dl2Var.U).getShort(i4);
                return dl2Var;
            }
            dl2Var.R = 0;
            dl2Var.S = 0;
            dl2Var.T = 0;
        }
        return dl2Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        dl2 dl2VarB = b();
        int iA = dl2VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) dl2VarB.U).getInt(iA + dl2VarB.R) : 0));
        sb.append(", codepoints:");
        dl2 dl2VarB2 = b();
        int iA2 = dl2VarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + dl2VarB2.R;
            i = ((ByteBuffer) dl2VarB2.U).getInt(((ByteBuffer) dl2VarB2.U).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
