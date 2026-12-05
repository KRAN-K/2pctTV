package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kl5 {
    public static final kl5 S;
    public static final kl5 T;
    public static final kl5[] U;
    public static final /* synthetic */ kl5[] V;
    public final int R;

    /* JADX INFO: Fake field, exist only in values array */
    kl5 EF0;

    static {
        om5 om5Var = om5.V;
        kl5 kl5Var = new kl5("DOUBLE", 0, 0, 1, om5Var);
        om5 om5Var2 = om5.U;
        kl5 kl5Var2 = new kl5("FLOAT", 1, 1, 1, om5Var2);
        om5 om5Var3 = om5.T;
        kl5 kl5Var3 = new kl5("INT64", 2, 2, 1, om5Var3);
        kl5 kl5Var4 = new kl5("UINT64", 3, 3, 1, om5Var3);
        om5 om5Var4 = om5.S;
        kl5 kl5Var5 = new kl5("INT32", 4, 4, 1, om5Var4);
        kl5 kl5Var6 = new kl5("FIXED64", 5, 5, 1, om5Var3);
        kl5 kl5Var7 = new kl5("FIXED32", 6, 6, 1, om5Var4);
        om5 om5Var5 = om5.W;
        kl5 kl5Var8 = new kl5("BOOL", 7, 7, 1, om5Var5);
        om5 om5Var6 = om5.X;
        kl5 kl5Var9 = new kl5("STRING", 8, 8, 1, om5Var6);
        om5 om5Var7 = om5.a0;
        kl5 kl5Var10 = new kl5("MESSAGE", 9, 9, 1, om5Var7);
        om5 om5Var8 = om5.Y;
        kl5 kl5Var11 = new kl5("BYTES", 10, 10, 1, om5Var8);
        kl5 kl5Var12 = new kl5("UINT32", 11, 11, 1, om5Var4);
        om5 om5Var9 = om5.Z;
        kl5 kl5Var13 = new kl5("ENUM", 12, 12, 1, om5Var9);
        kl5 kl5Var14 = new kl5("SFIXED32", 13, 13, 1, om5Var4);
        kl5 kl5Var15 = new kl5("SFIXED64", 14, 14, 1, om5Var3);
        kl5 kl5Var16 = new kl5("SINT32", 15, 15, 1, om5Var4);
        kl5 kl5Var17 = new kl5("SINT64", 16, 16, 1, om5Var3);
        kl5 kl5Var18 = new kl5("GROUP", 17, 17, 1, om5Var7);
        kl5 kl5Var19 = new kl5("DOUBLE_LIST", 18, 18, 2, om5Var);
        kl5 kl5Var20 = new kl5("FLOAT_LIST", 19, 19, 2, om5Var2);
        kl5 kl5Var21 = new kl5("INT64_LIST", 20, 20, 2, om5Var3);
        kl5 kl5Var22 = new kl5("UINT64_LIST", 21, 21, 2, om5Var3);
        kl5 kl5Var23 = new kl5("INT32_LIST", 22, 22, 2, om5Var4);
        kl5 kl5Var24 = new kl5("FIXED64_LIST", 23, 23, 2, om5Var3);
        kl5 kl5Var25 = new kl5("FIXED32_LIST", 24, 24, 2, om5Var4);
        kl5 kl5Var26 = new kl5("BOOL_LIST", 25, 25, 2, om5Var5);
        kl5 kl5Var27 = new kl5("STRING_LIST", 26, 26, 2, om5Var6);
        kl5 kl5Var28 = new kl5("MESSAGE_LIST", 27, 27, 2, om5Var7);
        kl5 kl5Var29 = new kl5("BYTES_LIST", 28, 28, 2, om5Var8);
        kl5 kl5Var30 = new kl5("UINT32_LIST", 29, 29, 2, om5Var4);
        kl5 kl5Var31 = new kl5("ENUM_LIST", 30, 30, 2, om5Var9);
        kl5 kl5Var32 = new kl5("SFIXED32_LIST", 31, 31, 2, om5Var4);
        kl5 kl5Var33 = new kl5("SFIXED64_LIST", 32, 32, 2, om5Var3);
        kl5 kl5Var34 = new kl5("SINT32_LIST", 33, 33, 2, om5Var4);
        kl5 kl5Var35 = new kl5("SINT64_LIST", 34, 34, 2, om5Var3);
        kl5 kl5Var36 = new kl5("DOUBLE_LIST_PACKED", 35, 35, 3, om5Var);
        S = kl5Var36;
        kl5 kl5Var37 = new kl5("FLOAT_LIST_PACKED", 36, 36, 3, om5Var2);
        kl5 kl5Var38 = new kl5("INT64_LIST_PACKED", 37, 37, 3, om5Var3);
        kl5 kl5Var39 = new kl5("UINT64_LIST_PACKED", 38, 38, 3, om5Var3);
        kl5 kl5Var40 = new kl5("INT32_LIST_PACKED", 39, 39, 3, om5Var4);
        kl5 kl5Var41 = new kl5("FIXED64_LIST_PACKED", 40, 40, 3, om5Var3);
        kl5 kl5Var42 = new kl5("FIXED32_LIST_PACKED", 41, 41, 3, om5Var4);
        kl5 kl5Var43 = new kl5("BOOL_LIST_PACKED", 42, 42, 3, om5Var5);
        kl5 kl5Var44 = new kl5("UINT32_LIST_PACKED", 43, 43, 3, om5Var4);
        kl5 kl5Var45 = new kl5("ENUM_LIST_PACKED", 44, 44, 3, om5Var9);
        kl5 kl5Var46 = new kl5("SFIXED32_LIST_PACKED", 45, 45, 3, om5Var4);
        kl5 kl5Var47 = new kl5("SFIXED64_LIST_PACKED", 46, 46, 3, om5Var3);
        kl5 kl5Var48 = new kl5("SINT32_LIST_PACKED", 47, 47, 3, om5Var4);
        kl5 kl5Var49 = new kl5("SINT64_LIST_PACKED", 48, 48, 3, om5Var3);
        T = kl5Var49;
        V = new kl5[]{kl5Var, kl5Var2, kl5Var3, kl5Var4, kl5Var5, kl5Var6, kl5Var7, kl5Var8, kl5Var9, kl5Var10, kl5Var11, kl5Var12, kl5Var13, kl5Var14, kl5Var15, kl5Var16, kl5Var17, kl5Var18, kl5Var19, kl5Var20, kl5Var21, kl5Var22, kl5Var23, kl5Var24, kl5Var25, kl5Var26, kl5Var27, kl5Var28, kl5Var29, kl5Var30, kl5Var31, kl5Var32, kl5Var33, kl5Var34, kl5Var35, kl5Var36, kl5Var37, kl5Var38, kl5Var39, kl5Var40, kl5Var41, kl5Var42, kl5Var43, kl5Var44, kl5Var45, kl5Var46, kl5Var47, kl5Var48, kl5Var49, new kl5("GROUP_LIST", 49, 49, 2, om5Var7), new kl5("MAP", 50, 50, 4, om5.R)};
        kl5[] kl5VarArrValues = values();
        U = new kl5[kl5VarArrValues.length];
        for (kl5 kl5Var50 : kl5VarArrValues) {
            U[kl5Var50.R] = kl5Var50;
        }
    }

    public kl5(String str, int i, int i2, int i3, om5 om5Var) {
        super(str, i);
        this.R = i2;
        om5 om5Var2 = om5.R;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            om5Var.getClass();
        }
        if (i3 == 1) {
            om5Var.ordinal();
        }
    }

    public static kl5[] values() {
        return (kl5[]) V.clone();
    }
}
