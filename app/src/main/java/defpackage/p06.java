package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class p06 {
    public static final g91 a;
    public static final g91[] b;

    static {
        g91 g91Var = new g91(7L, "moduleinstall");
        a = g91Var;
        b = new g91[]{g91Var};
    }

    public static int a(j70 j70Var, int i, int i2, int i3) {
        r26.c(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        dr2.a(dr2.a(i4, i5), 1 << i3);
        if (j70Var.b() < i) {
            return -1;
        }
        int i6 = j70Var.i(i);
        if (i6 == i4) {
            if (j70Var.b() < i2) {
                return -1;
            }
            int i7 = j70Var.i(i2);
            i6 += i7;
            if (i7 == i5) {
                if (j70Var.b() < i3) {
                    return -1;
                }
                return j70Var.i(i3) + i6;
            }
        }
        return i6;
    }

    public static void b(j70 j70Var) {
        j70Var.t(3);
        j70Var.t(8);
        boolean zH = j70Var.h();
        boolean zH2 = j70Var.h();
        if (zH) {
            j70Var.t(5);
        }
        if (zH2) {
            j70Var.t(6);
        }
    }

    public static void c(j70 j70Var) {
        int i;
        int i2 = j70Var.i(2);
        if (i2 == 0) {
            j70Var.t(6);
            return;
        }
        int iA = a(j70Var, 5, 8, 16) + 1;
        if (i2 == 1) {
            j70Var.t(iA * 7);
            return;
        }
        if (i2 == 2) {
            boolean zH = j70Var.h();
            int i3 = zH ? 1 : 5;
            int i4 = zH ? 7 : 5;
            int i5 = zH ? 8 : 6;
            int i6 = 0;
            while (i6 < iA) {
                if (j70Var.h()) {
                    j70Var.t(7);
                    i = 0;
                } else {
                    if (j70Var.i(2) == 3 && j70Var.i(i4) * i3 != 0) {
                        j70Var.s();
                    }
                    i = j70Var.i(i5) * i3;
                    if (i != 0 && i != 180) {
                        j70Var.s();
                    }
                    j70Var.s();
                }
                if (i != 0 && i != 180 && j70Var.h()) {
                    i6++;
                }
                i6++;
            }
        }
    }

    public static String d(we6 we6Var) {
        StringBuilder sb = new StringBuilder(we6Var.f());
        for (int i = 0; i < we6Var.f(); i++) {
            byte bD = we6Var.d(i);
            if (bD == 34) {
                sb.append("\\\"");
            } else if (bD == 39) {
                sb.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb.append('\\');
                            sb.append((char) (((bD >>> 6) & 3) + 48));
                            sb.append((char) (((bD >>> 3) & 7) + 48));
                            sb.append((char) ((bD & 7) + 48));
                        } else {
                            sb.append((char) bD);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
