package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uy1 implements e02 {
    public static final pa3 a;

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    static {
        na3 na3Var = na3.j;
        if (c24.J("kotlinx.serialization.json.JsonLiteral")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Iterator it = qa3.a.keySet().iterator();
        while (it.hasNext()) {
            String strB = ((xa0) ((xz1) it.next())).b();
            xv1.c(strB);
            String strA = qa3.a(strB);
            if ("kotlinx.serialization.json.JsonLiteral".equalsIgnoreCase("kotlin." + strA) || "kotlinx.serialization.json.JsonLiteral".equalsIgnoreCase(strA)) {
                throw new IllegalArgumentException(d24.e("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exist " + qa3.a(strA) + "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
        a = new pa3("kotlinx.serialization.json.JsonLiteral", na3Var);
    }
}
