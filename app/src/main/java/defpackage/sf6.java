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
public final class sf6 {
    public static final sf6 S;
    public static final sf6 T;
    public static final sf6[] U;
    public static final /* synthetic */ sf6[] V;
    public final int R;

    /* JADX INFO: Fake field, exist only in values array */
    sf6 EF0;

    static {
        ng6 ng6Var = ng6.V;
        sf6 sf6Var = new sf6("DOUBLE", 0, 0, 1, ng6Var);
        ng6 ng6Var2 = ng6.U;
        sf6 sf6Var2 = new sf6("FLOAT", 1, 1, 1, ng6Var2);
        ng6 ng6Var3 = ng6.T;
        sf6 sf6Var3 = new sf6("INT64", 2, 2, 1, ng6Var3);
        sf6 sf6Var4 = new sf6("UINT64", 3, 3, 1, ng6Var3);
        ng6 ng6Var4 = ng6.S;
        sf6 sf6Var5 = new sf6("INT32", 4, 4, 1, ng6Var4);
        sf6 sf6Var6 = new sf6("FIXED64", 5, 5, 1, ng6Var3);
        sf6 sf6Var7 = new sf6("FIXED32", 6, 6, 1, ng6Var4);
        ng6 ng6Var5 = ng6.W;
        sf6 sf6Var8 = new sf6("BOOL", 7, 7, 1, ng6Var5);
        ng6 ng6Var6 = ng6.X;
        sf6 sf6Var9 = new sf6("STRING", 8, 8, 1, ng6Var6);
        ng6 ng6Var7 = ng6.a0;
        sf6 sf6Var10 = new sf6("MESSAGE", 9, 9, 1, ng6Var7);
        ng6 ng6Var8 = ng6.Y;
        sf6 sf6Var11 = new sf6("BYTES", 10, 10, 1, ng6Var8);
        sf6 sf6Var12 = new sf6("UINT32", 11, 11, 1, ng6Var4);
        ng6 ng6Var9 = ng6.Z;
        sf6 sf6Var13 = new sf6("ENUM", 12, 12, 1, ng6Var9);
        sf6 sf6Var14 = new sf6("SFIXED32", 13, 13, 1, ng6Var4);
        sf6 sf6Var15 = new sf6("SFIXED64", 14, 14, 1, ng6Var3);
        sf6 sf6Var16 = new sf6("SINT32", 15, 15, 1, ng6Var4);
        sf6 sf6Var17 = new sf6("SINT64", 16, 16, 1, ng6Var3);
        sf6 sf6Var18 = new sf6("GROUP", 17, 17, 1, ng6Var7);
        sf6 sf6Var19 = new sf6("DOUBLE_LIST", 18, 18, 2, ng6Var);
        sf6 sf6Var20 = new sf6("FLOAT_LIST", 19, 19, 2, ng6Var2);
        sf6 sf6Var21 = new sf6("INT64_LIST", 20, 20, 2, ng6Var3);
        sf6 sf6Var22 = new sf6("UINT64_LIST", 21, 21, 2, ng6Var3);
        sf6 sf6Var23 = new sf6("INT32_LIST", 22, 22, 2, ng6Var4);
        sf6 sf6Var24 = new sf6("FIXED64_LIST", 23, 23, 2, ng6Var3);
        sf6 sf6Var25 = new sf6("FIXED32_LIST", 24, 24, 2, ng6Var4);
        sf6 sf6Var26 = new sf6("BOOL_LIST", 25, 25, 2, ng6Var5);
        sf6 sf6Var27 = new sf6("STRING_LIST", 26, 26, 2, ng6Var6);
        sf6 sf6Var28 = new sf6("MESSAGE_LIST", 27, 27, 2, ng6Var7);
        sf6 sf6Var29 = new sf6("BYTES_LIST", 28, 28, 2, ng6Var8);
        sf6 sf6Var30 = new sf6("UINT32_LIST", 29, 29, 2, ng6Var4);
        sf6 sf6Var31 = new sf6("ENUM_LIST", 30, 30, 2, ng6Var9);
        sf6 sf6Var32 = new sf6("SFIXED32_LIST", 31, 31, 2, ng6Var4);
        sf6 sf6Var33 = new sf6("SFIXED64_LIST", 32, 32, 2, ng6Var3);
        sf6 sf6Var34 = new sf6("SINT32_LIST", 33, 33, 2, ng6Var4);
        sf6 sf6Var35 = new sf6("SINT64_LIST", 34, 34, 2, ng6Var3);
        sf6 sf6Var36 = new sf6("DOUBLE_LIST_PACKED", 35, 35, 3, ng6Var);
        S = sf6Var36;
        sf6 sf6Var37 = new sf6("FLOAT_LIST_PACKED", 36, 36, 3, ng6Var2);
        sf6 sf6Var38 = new sf6("INT64_LIST_PACKED", 37, 37, 3, ng6Var3);
        sf6 sf6Var39 = new sf6("UINT64_LIST_PACKED", 38, 38, 3, ng6Var3);
        sf6 sf6Var40 = new sf6("INT32_LIST_PACKED", 39, 39, 3, ng6Var4);
        sf6 sf6Var41 = new sf6("FIXED64_LIST_PACKED", 40, 40, 3, ng6Var3);
        sf6 sf6Var42 = new sf6("FIXED32_LIST_PACKED", 41, 41, 3, ng6Var4);
        sf6 sf6Var43 = new sf6("BOOL_LIST_PACKED", 42, 42, 3, ng6Var5);
        sf6 sf6Var44 = new sf6("UINT32_LIST_PACKED", 43, 43, 3, ng6Var4);
        sf6 sf6Var45 = new sf6("ENUM_LIST_PACKED", 44, 44, 3, ng6Var9);
        sf6 sf6Var46 = new sf6("SFIXED32_LIST_PACKED", 45, 45, 3, ng6Var4);
        sf6 sf6Var47 = new sf6("SFIXED64_LIST_PACKED", 46, 46, 3, ng6Var3);
        sf6 sf6Var48 = new sf6("SINT32_LIST_PACKED", 47, 47, 3, ng6Var4);
        sf6 sf6Var49 = new sf6("SINT64_LIST_PACKED", 48, 48, 3, ng6Var3);
        T = sf6Var49;
        V = new sf6[]{sf6Var, sf6Var2, sf6Var3, sf6Var4, sf6Var5, sf6Var6, sf6Var7, sf6Var8, sf6Var9, sf6Var10, sf6Var11, sf6Var12, sf6Var13, sf6Var14, sf6Var15, sf6Var16, sf6Var17, sf6Var18, sf6Var19, sf6Var20, sf6Var21, sf6Var22, sf6Var23, sf6Var24, sf6Var25, sf6Var26, sf6Var27, sf6Var28, sf6Var29, sf6Var30, sf6Var31, sf6Var32, sf6Var33, sf6Var34, sf6Var35, sf6Var36, sf6Var37, sf6Var38, sf6Var39, sf6Var40, sf6Var41, sf6Var42, sf6Var43, sf6Var44, sf6Var45, sf6Var46, sf6Var47, sf6Var48, sf6Var49, new sf6("GROUP_LIST", 49, 49, 2, ng6Var7), new sf6("MAP", 50, 50, 4, ng6.R)};
        sf6[] sf6VarArrValues = values();
        U = new sf6[sf6VarArrValues.length];
        for (sf6 sf6Var50 : sf6VarArrValues) {
            U[sf6Var50.R] = sf6Var50;
        }
    }

    public sf6(String str, int i, int i2, int i3, ng6 ng6Var) {
        super(str, i);
        this.R = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            ng6Var.getClass();
        }
        if (i3 == 1) {
            ng6 ng6Var2 = ng6.R;
            ng6Var.ordinal();
        }
    }

    public static sf6[] values() {
        return (sf6[]) V.clone();
    }
}
