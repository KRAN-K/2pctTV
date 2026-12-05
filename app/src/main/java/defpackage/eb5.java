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
public final class eb5 {
    public static final eb5 S;
    public static final eb5 T;
    public static final eb5[] U;
    public static final /* synthetic */ eb5[] V;
    public final int R;

    /* JADX INFO: Fake field, exist only in values array */
    eb5 EF0;

    static {
        ub5 ub5Var = ub5.V;
        eb5 eb5Var = new eb5("DOUBLE", 0, 0, 1, ub5Var);
        ub5 ub5Var2 = ub5.U;
        eb5 eb5Var2 = new eb5("FLOAT", 1, 1, 1, ub5Var2);
        ub5 ub5Var3 = ub5.T;
        eb5 eb5Var3 = new eb5("INT64", 2, 2, 1, ub5Var3);
        eb5 eb5Var4 = new eb5("UINT64", 3, 3, 1, ub5Var3);
        ub5 ub5Var4 = ub5.S;
        eb5 eb5Var5 = new eb5("INT32", 4, 4, 1, ub5Var4);
        eb5 eb5Var6 = new eb5("FIXED64", 5, 5, 1, ub5Var3);
        eb5 eb5Var7 = new eb5("FIXED32", 6, 6, 1, ub5Var4);
        ub5 ub5Var5 = ub5.W;
        eb5 eb5Var8 = new eb5("BOOL", 7, 7, 1, ub5Var5);
        ub5 ub5Var6 = ub5.X;
        eb5 eb5Var9 = new eb5("STRING", 8, 8, 1, ub5Var6);
        ub5 ub5Var7 = ub5.a0;
        eb5 eb5Var10 = new eb5("MESSAGE", 9, 9, 1, ub5Var7);
        ub5 ub5Var8 = ub5.Y;
        eb5 eb5Var11 = new eb5("BYTES", 10, 10, 1, ub5Var8);
        eb5 eb5Var12 = new eb5("UINT32", 11, 11, 1, ub5Var4);
        ub5 ub5Var9 = ub5.Z;
        eb5 eb5Var13 = new eb5("ENUM", 12, 12, 1, ub5Var9);
        eb5 eb5Var14 = new eb5("SFIXED32", 13, 13, 1, ub5Var4);
        eb5 eb5Var15 = new eb5("SFIXED64", 14, 14, 1, ub5Var3);
        eb5 eb5Var16 = new eb5("SINT32", 15, 15, 1, ub5Var4);
        eb5 eb5Var17 = new eb5("SINT64", 16, 16, 1, ub5Var3);
        eb5 eb5Var18 = new eb5("GROUP", 17, 17, 1, ub5Var7);
        eb5 eb5Var19 = new eb5("DOUBLE_LIST", 18, 18, 2, ub5Var);
        eb5 eb5Var20 = new eb5("FLOAT_LIST", 19, 19, 2, ub5Var2);
        eb5 eb5Var21 = new eb5("INT64_LIST", 20, 20, 2, ub5Var3);
        eb5 eb5Var22 = new eb5("UINT64_LIST", 21, 21, 2, ub5Var3);
        eb5 eb5Var23 = new eb5("INT32_LIST", 22, 22, 2, ub5Var4);
        eb5 eb5Var24 = new eb5("FIXED64_LIST", 23, 23, 2, ub5Var3);
        eb5 eb5Var25 = new eb5("FIXED32_LIST", 24, 24, 2, ub5Var4);
        eb5 eb5Var26 = new eb5("BOOL_LIST", 25, 25, 2, ub5Var5);
        eb5 eb5Var27 = new eb5("STRING_LIST", 26, 26, 2, ub5Var6);
        eb5 eb5Var28 = new eb5("MESSAGE_LIST", 27, 27, 2, ub5Var7);
        eb5 eb5Var29 = new eb5("BYTES_LIST", 28, 28, 2, ub5Var8);
        eb5 eb5Var30 = new eb5("UINT32_LIST", 29, 29, 2, ub5Var4);
        eb5 eb5Var31 = new eb5("ENUM_LIST", 30, 30, 2, ub5Var9);
        eb5 eb5Var32 = new eb5("SFIXED32_LIST", 31, 31, 2, ub5Var4);
        eb5 eb5Var33 = new eb5("SFIXED64_LIST", 32, 32, 2, ub5Var3);
        eb5 eb5Var34 = new eb5("SINT32_LIST", 33, 33, 2, ub5Var4);
        eb5 eb5Var35 = new eb5("SINT64_LIST", 34, 34, 2, ub5Var3);
        eb5 eb5Var36 = new eb5("DOUBLE_LIST_PACKED", 35, 35, 3, ub5Var);
        S = eb5Var36;
        eb5 eb5Var37 = new eb5("FLOAT_LIST_PACKED", 36, 36, 3, ub5Var2);
        eb5 eb5Var38 = new eb5("INT64_LIST_PACKED", 37, 37, 3, ub5Var3);
        eb5 eb5Var39 = new eb5("UINT64_LIST_PACKED", 38, 38, 3, ub5Var3);
        eb5 eb5Var40 = new eb5("INT32_LIST_PACKED", 39, 39, 3, ub5Var4);
        eb5 eb5Var41 = new eb5("FIXED64_LIST_PACKED", 40, 40, 3, ub5Var3);
        eb5 eb5Var42 = new eb5("FIXED32_LIST_PACKED", 41, 41, 3, ub5Var4);
        eb5 eb5Var43 = new eb5("BOOL_LIST_PACKED", 42, 42, 3, ub5Var5);
        eb5 eb5Var44 = new eb5("UINT32_LIST_PACKED", 43, 43, 3, ub5Var4);
        eb5 eb5Var45 = new eb5("ENUM_LIST_PACKED", 44, 44, 3, ub5Var9);
        eb5 eb5Var46 = new eb5("SFIXED32_LIST_PACKED", 45, 45, 3, ub5Var4);
        eb5 eb5Var47 = new eb5("SFIXED64_LIST_PACKED", 46, 46, 3, ub5Var3);
        eb5 eb5Var48 = new eb5("SINT32_LIST_PACKED", 47, 47, 3, ub5Var4);
        eb5 eb5Var49 = new eb5("SINT64_LIST_PACKED", 48, 48, 3, ub5Var3);
        T = eb5Var49;
        V = new eb5[]{eb5Var, eb5Var2, eb5Var3, eb5Var4, eb5Var5, eb5Var6, eb5Var7, eb5Var8, eb5Var9, eb5Var10, eb5Var11, eb5Var12, eb5Var13, eb5Var14, eb5Var15, eb5Var16, eb5Var17, eb5Var18, eb5Var19, eb5Var20, eb5Var21, eb5Var22, eb5Var23, eb5Var24, eb5Var25, eb5Var26, eb5Var27, eb5Var28, eb5Var29, eb5Var30, eb5Var31, eb5Var32, eb5Var33, eb5Var34, eb5Var35, eb5Var36, eb5Var37, eb5Var38, eb5Var39, eb5Var40, eb5Var41, eb5Var42, eb5Var43, eb5Var44, eb5Var45, eb5Var46, eb5Var47, eb5Var48, eb5Var49, new eb5("GROUP_LIST", 49, 49, 2, ub5Var7), new eb5("MAP", 50, 50, 4, ub5.R)};
        eb5[] eb5VarArrValues = values();
        U = new eb5[eb5VarArrValues.length];
        for (eb5 eb5Var50 : eb5VarArrValues) {
            U[eb5Var50.R] = eb5Var50;
        }
    }

    public eb5(String str, int i, int i2, int i3, ub5 ub5Var) {
        super(str, i);
        this.R = i2;
        ub5 ub5Var2 = ub5.R;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            ub5Var.getClass();
        }
        if (i3 == 1) {
            ub5Var.ordinal();
        }
    }

    public static eb5[] values() {
        return (eb5[]) V.clone();
    }
}
