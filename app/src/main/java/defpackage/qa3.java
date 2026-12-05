package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qa3 {
    public static final Object a;

    static {
        qw2 qw2Var = new qw2(bi3.a(String.class), w14.a);
        qw2 qw2Var2 = new qw2(bi3.a(Character.TYPE), q80.a);
        qw2 qw2Var3 = new qw2(bi3.a(char[].class), i80.c);
        qw2 qw2Var4 = new qw2(bi3.a(Double.TYPE), ix0.a);
        qw2 qw2Var5 = new qw2(bi3.a(double[].class), ex0.c);
        qw2 qw2Var6 = new qw2(bi3.a(Float.TYPE), hb1.a);
        qw2 qw2Var7 = new qw2(bi3.a(float[].class), gb1.c);
        qw2 qw2Var8 = new qw2(bi3.a(Long.TYPE), g72.a);
        qw2 qw2Var9 = new qw2(bi3.a(long[].class), c72.c);
        qw2 qw2Var10 = new qw2(bi3.a(au4.class), eu4.a);
        qw2 qw2Var11 = new qw2(bi3.a(bu4.class), du4.c);
        qw2 qw2Var12 = new qw2(bi3.a(Integer.TYPE), nv1.a);
        qw2 qw2Var13 = new qw2(bi3.a(int[].class), iv1.c);
        qw2 qw2Var14 = new qw2(bi3.a(vt4.class), zt4.a);
        qw2 qw2Var15 = new qw2(bi3.a(wt4.class), yt4.c);
        qw2 qw2Var16 = new qw2(bi3.a(Short.TYPE), mv3.a);
        qw2 qw2Var17 = new qw2(bi3.a(short[].class), lv3.c);
        qw2 qw2Var18 = new qw2(bi3.a(fu4.class), ju4.a);
        qw2 qw2Var19 = new qw2(bi3.a(gu4.class), iu4.c);
        qw2 qw2Var20 = new qw2(bi3.a(Byte.TYPE), ry.a);
        qw2 qw2Var21 = new qw2(bi3.a(byte[].class), jy.c);
        qw2 qw2Var22 = new qw2(bi3.a(qt4.class), ut4.a);
        qw2 qw2Var23 = new qw2(bi3.a(rt4.class), tt4.c);
        qw2 qw2Var24 = new qw2(bi3.a(Boolean.TYPE), vu.a);
        qw2 qw2Var25 = new qw2(bi3.a(boolean[].class), uu.c);
        qw2 qw2Var26 = new qw2(bi3.a(pu4.class), ru4.b);
        qw2 qw2Var27 = new qw2(bi3.a(Void.class), br2.a);
        xa0 xa0VarA = bi3.a(qz0.class);
        int i = qz0.U;
        a = q82.e(qw2Var, qw2Var2, qw2Var3, qw2Var4, qw2Var5, qw2Var6, qw2Var7, qw2Var8, qw2Var9, qw2Var10, qw2Var11, qw2Var12, qw2Var13, qw2Var14, qw2Var15, qw2Var16, qw2Var17, qw2Var18, qw2Var19, qw2Var20, qw2Var21, qw2Var22, qw2Var23, qw2Var24, qw2Var25, qw2Var26, qw2Var27, new qw2(xa0VarA, sz0.a));
    }

    public static final String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? p66.e(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        xv1.e(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }
}
