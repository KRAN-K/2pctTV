package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zx1 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final wa0 g;

    public zx1(boolean z, boolean z2, String str, boolean z3, String str2, boolean z4, wa0 wa0Var) {
        xv1.f(str, "prettyPrintIndent");
        xv1.f(str2, "classDiscriminator");
        xv1.f(wa0Var, "classDiscriminatorMode");
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = z3;
        this.e = str2;
        this.f = z4;
        this.g = wa0Var;
    }

    public final String toString() {
        return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=" + this.a + ", isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=" + this.b + ", prettyPrintIndent='" + this.c + "', coerceInputValues=" + this.d + ", useArrayPolymorphism=false, classDiscriminator='" + this.e + "', allowSpecialFloatingPointValues=false, useAlternativeNames=" + this.f + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, classDiscriminatorMode=" + this.g + ')';
    }
}
