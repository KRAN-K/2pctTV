package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zp1 {
    public final mk3 a;
    public final lz b;
    public final xj0 c;

    public zp1(mk3 mk3Var, lz lzVar, xj0 xj0Var) {
        this.a = mk3Var;
        this.b = lzVar;
        this.c = xj0Var;
    }

    /* JADX WARN: Code duplicated, block: B:389:0x0941 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:390:0x0943  */
    /* JADX WARN: Code duplicated, block: B:591:0x095d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x0945 A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static zp1 b(nm3 nm3Var, Class cls, Method method) {
        Type genericReturnType;
        boolean z;
        boolean z2;
        Type typeD;
        l16 l16Var;
        int i;
        Annotation[][] annotationArr;
        int i2;
        int i3;
        String str;
        int i4;
        Method method2;
        Annotation[] annotationArr2;
        l16 dx2Var;
        uw2 uw2Var;
        ww2 ww2Var;
        l16 bx2Var;
        Method method3 = method;
        lk3 lk3Var = new lk3(nm3Var, cls, method3);
        Annotation[] annotationArr3 = lk3Var.d;
        int length = annotationArr3.length;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            String str2 = "HEAD";
            boolean z3 = true;
            l16 l16Var2 = null;
            if (i6 >= length) {
                if (lk3Var.o == null) {
                    throw k06.j(method3, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!lk3Var.p) {
                    if (lk3Var.r) {
                        throw k06.j(method3, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (lk3Var.q) {
                        throw k06.j(method3, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr4 = lk3Var.e;
                int length2 = annotationArr4.length;
                lk3Var.w = new l16[length2];
                int i7 = length2 - 1;
                int i8 = 0;
                while (i8 < length2) {
                    l16[] l16VarArr = lk3Var.w;
                    Type type = lk3Var.f[i8];
                    Annotation[] annotationArr5 = annotationArr4[i8];
                    int i9 = i8 == i7 ? 1 : i5;
                    if (annotationArr5 != null) {
                        int length3 = annotationArr5.length;
                        int i10 = i5;
                        l16Var = l16Var2;
                        while (i10 < length3) {
                            Annotation annotation = annotationArr5[i10];
                            l16[] l16VarArr2 = l16VarArr;
                            int i11 = length3;
                            if (annotation instanceof qv4) {
                                lk3Var.c(i8, type);
                                if (lk3Var.n) {
                                    throw k06.k(method3, i8, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (lk3Var.j) {
                                    throw k06.k(method3, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (lk3Var.k) {
                                    throw k06.k(method3, i8, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (lk3Var.l) {
                                    throw k06.k(method3, i8, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (lk3Var.m) {
                                    throw k06.k(method3, i8, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (lk3Var.s != null) {
                                    throw k06.k(method3, i8, "@Url cannot be used with @%s URL", lk3Var.o);
                                }
                                lk3Var.n = true;
                                if (type != cq1.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw k06.k(method3, i8, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                dx2Var = new yw2(method3, i8, 1);
                                str = str2;
                                annotationArr = annotationArr4;
                                i2 = length2;
                                i3 = i7;
                                i = i10;
                                type = type;
                                annotationArr2 = annotationArr5;
                            } else {
                                boolean z4 = annotation instanceof tx2;
                                nm3 nm3Var2 = lk3Var.a;
                                if (z4) {
                                    lk3Var.c(i8, type);
                                    if (lk3Var.k) {
                                        throw k06.k(method3, i8, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (lk3Var.l) {
                                        throw k06.k(method3, i8, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (lk3Var.m) {
                                        throw k06.k(method3, i8, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (lk3Var.n) {
                                        throw k06.k(method3, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (lk3Var.s == null) {
                                        throw k06.k(method3, i8, "@Path can only be used with relative url on @%s", lk3Var.o);
                                    }
                                    lk3Var.j = true;
                                    tx2 tx2Var = (tx2) annotation;
                                    String strValue = tx2Var.value();
                                    if (!lk3.z.matcher(strValue).matches()) {
                                        throw k06.k(method3, i8, "@Path parameter name must match %s. Found: %s", lk3.y.pattern(), strValue);
                                    }
                                    if (!lk3Var.v.contains(strValue)) {
                                        throw k06.k(method3, i8, "URL \"%s\" does not contain \"{%s}\".", lk3Var.s, strValue);
                                    }
                                    int i12 = i8;
                                    i = i10;
                                    method2 = method3;
                                    str = str2;
                                    i2 = length2;
                                    i3 = i7;
                                    dx2Var = new ax2(lk3Var.c, i12, strValue, nm3Var2.e(type, annotationArr5), tx2Var.encoded());
                                    type = type;
                                    annotationArr2 = annotationArr5;
                                    i4 = i12;
                                    annotationArr = annotationArr4;
                                } else {
                                    i = i10;
                                    annotationArr = annotationArr4;
                                    if (annotation instanceof me3) {
                                        lk3Var.c(i8, type);
                                        me3 me3Var = (me3) annotation;
                                        String strValue2 = me3Var.value();
                                        boolean zEncoded = me3Var.encoded();
                                        i2 = length2;
                                        Class clsE = k06.e(type);
                                        i3 = i7;
                                        lk3Var.k = true;
                                        if (Iterable.class.isAssignableFrom(clsE)) {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw k06.k(method3, i8, clsE.getSimpleName() + " must include generic type (e.g., " + clsE.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            dx2Var = new uw2(new ww2(strValue2, nm3Var2.e(k06.d(0, (ParameterizedType) type), annotationArr5), zEncoded, 2), 0);
                                        } else if (clsE.isArray()) {
                                            dx2Var = new uw2(new ww2(strValue2, nm3Var2.e(lk3.a(clsE.getComponentType()), annotationArr5), zEncoded, 2), 1);
                                        } else {
                                            bx2Var = new ww2(strValue2, nm3Var2.e(type, annotationArr5), zEncoded, 2);
                                            dx2Var = bx2Var;
                                            str = str2;
                                            i4 = i8;
                                            annotationArr2 = annotationArr5;
                                            method2 = method3;
                                        }
                                        str = str2;
                                        i4 = i8;
                                        annotationArr2 = annotationArr5;
                                        method2 = method3;
                                    } else {
                                        i2 = length2;
                                        i3 = i7;
                                        if (annotation instanceof oe3) {
                                            lk3Var.c(i8, type);
                                            boolean zEncoded2 = ((oe3) annotation).encoded();
                                            Class clsE2 = k06.e(type);
                                            lk3Var.l = true;
                                            if (Iterable.class.isAssignableFrom(clsE2)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw k06.k(method3, i8, clsE2.getSimpleName() + " must include generic type (e.g., " + clsE2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                dx2Var = new uw2(new bx2(nm3Var2.e(k06.d(0, (ParameterizedType) type), annotationArr5), zEncoded2), 0);
                                            } else if (clsE2.isArray()) {
                                                dx2Var = new uw2(new bx2(nm3Var2.e(lk3.a(clsE2.getComponentType()), annotationArr5), zEncoded2), 1);
                                            } else {
                                                bx2Var = new bx2(nm3Var2.e(type, annotationArr5), zEncoded2);
                                                dx2Var = bx2Var;
                                                str = str2;
                                                i4 = i8;
                                                annotationArr2 = annotationArr5;
                                                method2 = method3;
                                            }
                                            str = str2;
                                            i4 = i8;
                                            annotationArr2 = annotationArr5;
                                            method2 = method3;
                                        } else if (annotation instanceof ne3) {
                                            lk3Var.c(i8, type);
                                            Class clsE3 = k06.e(type);
                                            lk3Var.m = true;
                                            if (!Map.class.isAssignableFrom(clsE3)) {
                                                throw k06.k(method, i8, "@QueryMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeF = k06.f(type, clsE3);
                                            if (!(typeF instanceof ParameterizedType)) {
                                                throw k06.k(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType = (ParameterizedType) typeF;
                                            Type typeD2 = k06.d(0, parameterizedType);
                                            if (String.class != typeD2) {
                                                throw k06.k(method, i8, "@QueryMap keys must be of type String: " + typeD2, new Object[0]);
                                            }
                                            Type type2 = type;
                                            method3 = method;
                                            dx2Var = new xw2(method3, i8, nm3Var2.e(k06.d(1, parameterizedType), annotationArr5), ((ne3) annotation).encoded(), 2);
                                            i4 = i8;
                                            type = type2;
                                            str = str2;
                                            annotationArr2 = annotationArr5;
                                            method2 = method3;
                                        } else {
                                            type = type;
                                            str = str2;
                                            i4 = i8;
                                            method2 = method;
                                            if (annotation instanceof mk1) {
                                                lk3Var.c(i4, type);
                                                mk1 mk1Var = (mk1) annotation;
                                                String strValue3 = mk1Var.value();
                                                Class clsE4 = k06.e(type);
                                                if (Iterable.class.isAssignableFrom(clsE4)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw k06.k(method2, i4, clsE4.getSimpleName() + " must include generic type (e.g., " + clsE4.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    dx2Var = new uw2(new ww2(strValue3, nm3Var2.e(k06.d(0, (ParameterizedType) type), annotationArr5), mk1Var.allowUnsafeNonAsciiValues(), 1), 0);
                                                } else if (clsE4.isArray()) {
                                                    dx2Var = new uw2(new ww2(strValue3, nm3Var2.e(lk3.a(clsE4.getComponentType()), annotationArr5), mk1Var.allowUnsafeNonAsciiValues(), 1), 1);
                                                } else {
                                                    ww2Var = new ww2(strValue3, nm3Var2.e(type, annotationArr5), mk1Var.allowUnsafeNonAsciiValues(), 1);
                                                    annotationArr2 = annotationArr5;
                                                    dx2Var = ww2Var;
                                                }
                                                annotationArr2 = annotationArr5;
                                            } else if (!(annotation instanceof pk1)) {
                                                annotationArr2 = annotationArr5;
                                                if (annotation instanceof i91) {
                                                    lk3Var.c(i4, type);
                                                    if (!lk3Var.q) {
                                                        throw k06.k(method2, i4, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                    }
                                                    i91 i91Var = (i91) annotation;
                                                    String strValue4 = i91Var.value();
                                                    boolean zEncoded3 = i91Var.encoded();
                                                    lk3Var.g = true;
                                                    Class clsE5 = k06.e(type);
                                                    if (Iterable.class.isAssignableFrom(clsE5)) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw k06.k(method2, i4, clsE5.getSimpleName() + " must include generic type (e.g., " + clsE5.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        dx2Var = new uw2(new ww2(strValue4, nm3Var2.e(k06.d(0, (ParameterizedType) type), annotationArr2), zEncoded3, 0), 0);
                                                    } else if (clsE5.isArray()) {
                                                        dx2Var = new uw2(new ww2(strValue4, nm3Var2.e(lk3.a(clsE5.getComponentType()), annotationArr2), zEncoded3, 0), 1);
                                                    } else {
                                                        ww2Var = new ww2(strValue4, nm3Var2.e(type, annotationArr2), zEncoded3, 0);
                                                        dx2Var = ww2Var;
                                                    }
                                                } else if (annotation instanceof k91) {
                                                    lk3Var.c(i4, type);
                                                    if (!lk3Var.q) {
                                                        throw k06.k(method2, i4, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                    }
                                                    Class clsE6 = k06.e(type);
                                                    if (!Map.class.isAssignableFrom(clsE6)) {
                                                        throw k06.k(method2, i4, "@FieldMap parameter type must be Map.", new Object[0]);
                                                    }
                                                    Type typeF2 = k06.f(type, clsE6);
                                                    if (!(typeF2 instanceof ParameterizedType)) {
                                                        throw k06.k(method2, i4, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType2 = (ParameterizedType) typeF2;
                                                    Type typeD3 = k06.d(0, parameterizedType2);
                                                    if (String.class != typeD3) {
                                                        throw k06.k(method2, i4, "@FieldMap keys must be of type String: " + typeD3, new Object[0]);
                                                    }
                                                    xj0 xj0VarE = nm3Var2.e(k06.d(1, parameterizedType2), annotationArr2);
                                                    lk3Var.g = true;
                                                    i8 = i4;
                                                    method3 = method;
                                                    dx2Var = new xw2(method3, i8, xj0VarE, ((k91) annotation).encoded(), 0);
                                                } else if (annotation instanceof qx2) {
                                                    lk3Var.c(i4, type);
                                                    if (!lk3Var.r) {
                                                        throw k06.k(method2, i4, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                    }
                                                    qx2 qx2Var = (qx2) annotation;
                                                    lk3Var.h = true;
                                                    String strValue5 = qx2Var.value();
                                                    Class clsE7 = k06.e(type);
                                                    if (strValue5.isEmpty()) {
                                                        boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsE7);
                                                        cx2 cx2Var = cx2.a;
                                                        if (zIsAssignableFrom) {
                                                            if (!(type instanceof ParameterizedType)) {
                                                                throw k06.k(method2, i4, clsE7.getSimpleName() + " must include generic type (e.g., " + clsE7.getSimpleName() + "<String>)", new Object[0]);
                                                            }
                                                            if (!wn2.class.isAssignableFrom(k06.e(k06.d(0, (ParameterizedType) type)))) {
                                                                throw k06.k(method2, i4, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                            }
                                                            dx2Var = new uw2(cx2Var, 0);
                                                        } else if (clsE7.isArray()) {
                                                            if (!wn2.class.isAssignableFrom(clsE7.getComponentType())) {
                                                                throw k06.k(method2, i4, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                            }
                                                            dx2Var = new uw2(cx2Var, 1);
                                                        } else {
                                                            if (!wn2.class.isAssignableFrom(clsE7)) {
                                                                throw k06.k(method2, i4, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                            }
                                                            dx2Var = cx2Var;
                                                        }
                                                    } else {
                                                        sk1 sk1VarG = zc6.g("Content-Disposition", cd2.p("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", qx2Var.encoding());
                                                        if (Iterable.class.isAssignableFrom(clsE7)) {
                                                            if (!(type instanceof ParameterizedType)) {
                                                                throw k06.k(method2, i4, clsE7.getSimpleName() + " must include generic type (e.g., " + clsE7.getSimpleName() + "<String>)", new Object[0]);
                                                            }
                                                            Type typeD4 = k06.d(0, (ParameterizedType) type);
                                                            if (wn2.class.isAssignableFrom(k06.e(typeD4))) {
                                                                throw k06.k(method2, i4, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                            }
                                                            uw2Var = new uw2(new zw2(method2, i4, sk1VarG, nm3Var2.c(typeD4, annotationArr2, annotationArr3)), 0);
                                                        } else if (clsE7.isArray()) {
                                                            Class clsA = lk3.a(clsE7.getComponentType());
                                                            if (wn2.class.isAssignableFrom(clsA)) {
                                                                throw k06.k(method2, i4, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                            }
                                                            uw2Var = new uw2(new zw2(method2, i4, sk1VarG, nm3Var2.c(clsA, annotationArr2, annotationArr3)), 1);
                                                        } else {
                                                            if (wn2.class.isAssignableFrom(clsE7)) {
                                                                throw k06.k(method2, i4, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                            }
                                                            dx2Var = new zw2(method2, i4, sk1VarG, nm3Var2.c(type, annotationArr2, annotationArr3));
                                                        }
                                                        dx2Var = uw2Var;
                                                    }
                                                } else if (annotation instanceof rx2) {
                                                    lk3Var.c(i4, type);
                                                    if (!lk3Var.r) {
                                                        throw k06.k(method2, i4, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                    }
                                                    lk3Var.h = true;
                                                    Class clsE8 = k06.e(type);
                                                    if (!Map.class.isAssignableFrom(clsE8)) {
                                                        throw k06.k(method2, i4, "@PartMap parameter type must be Map.", new Object[0]);
                                                    }
                                                    Type typeF3 = k06.f(type, clsE8);
                                                    if (!(typeF3 instanceof ParameterizedType)) {
                                                        throw k06.k(method2, i4, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType3 = (ParameterizedType) typeF3;
                                                    Type typeD5 = k06.d(0, parameterizedType3);
                                                    if (String.class != typeD5) {
                                                        throw k06.k(method2, i4, "@PartMap keys must be of type String: " + typeD5, new Object[0]);
                                                    }
                                                    Type typeD6 = k06.d(1, parameterizedType3);
                                                    if (wn2.class.isAssignableFrom(k06.e(typeD6))) {
                                                        throw k06.k(method2, i4, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                    }
                                                    dx2Var = new zw2(method2, i4, nm3Var2.c(typeD6, annotationArr2, annotationArr3), ((rx2) annotation).encoding());
                                                } else if (annotation instanceof su) {
                                                    lk3Var.c(i4, type);
                                                    if (lk3Var.q || lk3Var.r) {
                                                        throw k06.k(method2, i4, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                    }
                                                    if (lk3Var.i) {
                                                        throw k06.k(method2, i4, "Multiple @Body method annotations found.", new Object[0]);
                                                    }
                                                    try {
                                                        xj0 xj0VarC = nm3Var2.c(type, annotationArr2, annotationArr3);
                                                        lk3Var.i = true;
                                                        dx2Var = new vw2(method2, i4, xj0VarC);
                                                    } catch (RuntimeException e) {
                                                        throw k06.l(method2, e, i4, "Unable to create @Body converter for %s", type);
                                                    }
                                                } else if (annotation instanceof v84) {
                                                    lk3Var.c(i4, type);
                                                    Class clsE9 = k06.e(type);
                                                    for (int i13 = i4 - 1; i13 >= 0; i13--) {
                                                        l16 l16Var3 = lk3Var.w[i13];
                                                        if ((l16Var3 instanceof dx2) && ((dx2) l16Var3).a.equals(clsE9)) {
                                                            throw k06.k(method2, i4, "@Tag type " + clsE9.getName() + " is duplicate of " + xy2.b.t(method2, i13) + " and would always overwrite its value.", new Object[0]);
                                                        }
                                                    }
                                                    dx2Var = new dx2(clsE9);
                                                } else {
                                                    dx2Var = null;
                                                }
                                            } else if (type == sk1.class) {
                                                dx2Var = new yw2(method2, i4, 0);
                                                annotationArr2 = annotationArr5;
                                            } else {
                                                lk3Var.c(i4, type);
                                                Class clsE10 = k06.e(type);
                                                if (!Map.class.isAssignableFrom(clsE10)) {
                                                    throw k06.k(method2, i4, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                                                }
                                                Type typeF4 = k06.f(type, clsE10);
                                                if (!(typeF4 instanceof ParameterizedType)) {
                                                    throw k06.k(method2, i4, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType4 = (ParameterizedType) typeF4;
                                                Type typeD7 = k06.d(0, parameterizedType4);
                                                if (String.class != typeD7) {
                                                    throw k06.k(method2, i4, "@HeaderMap keys must be of type String: " + typeD7, new Object[0]);
                                                }
                                                i8 = i4;
                                                annotationArr2 = annotationArr5;
                                                method3 = method;
                                                dx2Var = new xw2(method3, i8, nm3Var2.e(k06.d(1, parameterizedType4), annotationArr5), ((pk1) annotation).allowUnsafeNonAsciiValues(), 1);
                                            }
                                        }
                                    }
                                }
                                if (dx2Var != null) {
                                    if (l16Var == null) {
                                        throw k06.k(method2, i4, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                    }
                                    l16Var = dx2Var;
                                }
                                i10 = i + 1;
                                method3 = method2;
                                i8 = i4;
                                annotationArr5 = annotationArr2;
                                type = type;
                                length2 = i2;
                                annotationArr4 = annotationArr;
                                i7 = i3;
                                str2 = str;
                                l16VarArr = l16VarArr2;
                                length3 = i11;
                            }
                            i4 = i8;
                            method2 = method3;
                            if (dx2Var != null) {
                                if (l16Var == null) {
                                    throw k06.k(method2, i4, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                l16Var = dx2Var;
                            }
                            i10 = i + 1;
                            method3 = method2;
                            i8 = i4;
                            annotationArr5 = annotationArr2;
                            type = type;
                            length2 = i2;
                            annotationArr4 = annotationArr;
                            i7 = i3;
                            str2 = str;
                            l16VarArr = l16VarArr2;
                            length3 = i11;
                        }
                    } else {
                        l16Var = null;
                    }
                    l16[] l16VarArr3 = l16VarArr;
                    String str3 = str2;
                    Annotation[][] annotationArr6 = annotationArr4;
                    int i14 = length2;
                    int i15 = i7;
                    Type type3 = type;
                    int i16 = i8;
                    Method method4 = method3;
                    if (l16Var == null) {
                        if (i9 != 0) {
                            try {
                                if (k06.e(type3) == qj0.class) {
                                    lk3Var.x = true;
                                    l16Var = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw k06.k(method4, i16, "No Retrofit annotation found.", new Object[0]);
                    }
                    l16VarArr3[i16] = l16Var;
                    method3 = method4;
                    length2 = i14;
                    annotationArr4 = annotationArr6;
                    i7 = i15;
                    str2 = str3;
                    i5 = 0;
                    l16Var2 = null;
                    i8 = i16 + 1;
                }
                Method method5 = method3;
                String str4 = str2;
                if (lk3Var.s == null && !lk3Var.n) {
                    throw k06.j(method5, null, "Missing either @%s URL or @Url parameter.", lk3Var.o);
                }
                boolean z5 = lk3Var.q;
                if (!z5 && !lk3Var.r && !lk3Var.p && lk3Var.i) {
                    throw k06.j(method5, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z5 && !lk3Var.g) {
                    throw k06.j(method5, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (lk3Var.r && !lk3Var.h) {
                    throw k06.j(method5, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                mk3 mk3Var = new mk3(lk3Var);
                Type genericReturnType2 = method5.getGenericReturnType();
                if (k06.g(genericReturnType2)) {
                    throw k06.j(method5, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw k06.j(method5, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method5.getAnnotations();
                boolean z6 = mk3Var.l;
                if (z6) {
                    Type[] genericParameterTypes = method5.getGenericParameterTypes();
                    Type type4 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (type4 instanceof WildcardType) {
                        type4 = ((WildcardType) type4).getLowerBounds()[0];
                    }
                    if (k06.e(type4) == tl3.class && (type4 instanceof ParameterizedType)) {
                        typeD = k06.d(0, (ParameterizedType) type4);
                        z = true;
                        z2 = false;
                    } else {
                        if (k06.e(type4) == mz.class) {
                            throw k06.j(method5, null, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", k06.d(0, (ParameterizedType) type4));
                        }
                        z2 = k06.b && type4 == pu4.class;
                        typeD = type4;
                        z = false;
                    }
                    genericReturnType = new nw4(null, mz.class, typeD);
                    if (!k06.i(annotations, rw3.class)) {
                        Annotation[] annotationArr7 = new Annotation[annotations.length + 1];
                        annotationArr7[0] = sw3.a;
                        System.arraycopy(annotations, 0, annotationArr7, 1, annotations.length);
                        annotations = annotationArr7;
                    }
                } else {
                    genericReturnType = method5.getGenericReturnType();
                    z = false;
                    z2 = false;
                }
                try {
                    oz ozVarA = nm3Var.a(genericReturnType, annotations);
                    Type typeE = ozVarA.e();
                    if (typeE == ul3.class) {
                        throw k06.j(method5, null, "'" + k06.e(typeE).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeE == tl3.class) {
                        throw k06.j(method5, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (mk3Var.d.equals(str4) && !Void.class.equals(typeE) && (!k06.b || typeE != pu4.class)) {
                        throw k06.j(method5, null, "HEAD method must use Void or Unit as response type.", new Object[0]);
                    }
                    try {
                        xj0 xj0VarD = nm3Var.d(typeE, method5.getAnnotations());
                        lz lzVar = nm3Var.b;
                        if (z6) {
                            return z ? new xp1(mk3Var, lzVar, xj0VarD, ozVarA, 1) : new yp1(mk3Var, lzVar, xj0VarD, ozVarA, z2);
                        }
                        return new xp1(mk3Var, lzVar, xj0VarD, ozVarA, 0);
                    } catch (RuntimeException e2) {
                        throw k06.j(method5, e2, "Unable to create converter for %s", typeE);
                    }
                } catch (RuntimeException e3) {
                    throw k06.j(method5, e3, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr3[i6];
            if (annotation2 instanceof vl0) {
                lk3Var.b("DELETE", ((vl0) annotation2).value(), false);
            } else if (annotation2 instanceof mg1) {
                lk3Var.b("GET", ((mg1) annotation2).value(), false);
            } else if (annotation2 instanceof sj1) {
                lk3Var.b("HEAD", ((sj1) annotation2).value(), false);
            } else if (annotation2 instanceof dw2) {
                lk3Var.b("PATCH", ((dw2) annotation2).value(), true);
            } else if (annotation2 instanceof ew2) {
                lk3Var.b("POST", ((ew2) annotation2).value(), true);
            } else if (annotation2 instanceof fw2) {
                lk3Var.b("PUT", ((fw2) annotation2).value(), true);
            } else if (annotation2 instanceof xs2) {
                lk3Var.b("OPTIONS", ((xs2) annotation2).value(), false);
            } else if (annotation2 instanceof tj1) {
                tj1 tj1Var = (tj1) annotation2;
                lk3Var.b(tj1Var.method(), tj1Var.path(), tj1Var.hasBody());
            } else if (annotation2 instanceof tk1) {
                tk1 tk1Var = (tk1) annotation2;
                String[] strArrValue = tk1Var.value();
                if (strArrValue.length == 0) {
                    throw k06.j(method3, null, "@Headers annotation is empty.", new Object[0]);
                }
                boolean zAllowUnsafeNonAsciiValues = tk1Var.allowUnsafeNonAsciiValues();
                rk1 rk1Var = new rk1();
                int length4 = strArrValue.length;
                int i17 = 0;
                while (i17 < length4) {
                    String str5 = strArrValue[i17];
                    int iIndexOf = str5.indexOf(58);
                    boolean z7 = z3;
                    if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str5.length() - 1) {
                        throw k06.j(method3, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str5);
                    }
                    String strSubstring = str5.substring(0, iIndexOf);
                    String strTrim = str5.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        try {
                            Pattern pattern = tj2.d;
                            lk3Var.u = ok5.a(strTrim);
                        } catch (IllegalArgumentException e4) {
                            throw k06.j(method3, e4, "Malformed content type: %s", strTrim);
                        }
                    } else if (zAllowUnsafeNonAsciiValues) {
                        rk1Var.d(strSubstring, strTrim);
                    } else {
                        rk1Var.a(strSubstring, strTrim);
                    }
                    i17++;
                    z3 = z7;
                }
                lk3Var.t = rk1Var.e();
            } else if (annotation2 instanceof vn2) {
                if (lk3Var.q) {
                    throw k06.j(method3, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                lk3Var.r = true;
            } else if (!(annotation2 instanceof kc1)) {
                continue;
            } else {
                if (lk3Var.r) {
                    throw k06.j(method3, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                lk3Var.q = true;
            }
            i6++;
        }
    }

    public abstract Object a(st2 st2Var, Object[] objArr);
}
