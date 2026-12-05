package defpackage;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.Closeable;
import java.io.IOException;
import java.io.Writer;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tw1 {
    public static final Pattern b = Pattern.compile("-?(?:0|[1-9]\\d*)(?:\\.\\d+)?(?:[eE][+-]?\\d+)?");
    public static final hl0 c = new hl0(16);
    public static final Set d = Collections.unmodifiableSet(new HashSet(Arrays.asList("get", TranslateLanguage.ICELANDIC, "set", "toString", "hashCode", "equals", "clone", "notify", "notifyAll", "wait")));
    public final HashMap a;

    public tw1() {
        this.a = new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    public static Writer B(String str, y62 y62Var) throws IOException {
        if (str == null || str.isEmpty()) {
            y62Var.write("\"\"");
            return y62Var;
        }
        int length = str.length();
        y62Var.write(34);
        int i = 0;
        char c2 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\f') {
                y62Var.write("\\f");
            } else if (cCharAt == '\r') {
                y62Var.write("\\r");
            } else if (cCharAt == '\"') {
                y62Var.write(92);
                y62Var.write(cCharAt);
            } else if (cCharAt == '/') {
                if (c2 == '<') {
                    y62Var.write(92);
                }
                y62Var.write(cCharAt);
            } else if (cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        y62Var.write("\\b");
                        break;
                    case '\t':
                        y62Var.write("\\t");
                        break;
                    case '\n':
                        y62Var.write("\\n");
                        break;
                    default:
                        if (cCharAt >= ' ' && ((cCharAt < 128 || cCharAt >= 160) && (cCharAt < 8192 || cCharAt >= 8448))) {
                            y62Var.write(cCharAt);
                        } else {
                            y62Var.write("\\u");
                            String hexString = Integer.toHexString(cCharAt);
                            y62Var.write("0000", 0, 4 - hexString.length());
                            y62Var.write(hexString);
                        }
                        break;
                }
            } else {
                y62Var.write(92);
                y62Var.write(cCharAt);
            }
            i++;
            c2 = cCharAt;
        }
        y62Var.write(34);
        return y62Var;
    }

    public static String C(String str) {
        if (str == null || str.isEmpty()) {
            return "\"\"";
        }
        y62 y62Var = new y62(str.length() + 2);
        try {
            B(str, y62Var);
            return y62Var.S.toString();
        } catch (IOException unused) {
            return "";
        }
    }

    public static sw1 D(String str) {
        return new sw1("JavaBean object contains recursively defined member variable of key " + C(str));
    }

    public static Number E(String str) {
        char cCharAt = str.charAt(0);
        if ((cCharAt < '0' || cCharAt > '9') && cCharAt != '-') {
            throw new NumberFormatException(cd2.p("val [", str, "] is not a valid number."));
        }
        if (str.indexOf(46) > -1 || str.indexOf(MlKitException.NOT_ENOUGH_SPACE) > -1 || str.indexOf(69) > -1 || "-0".equals(str)) {
            try {
                try {
                    BigDecimal bigDecimal = new BigDecimal(str);
                    return (cCharAt == '-' && BigDecimal.ZERO.compareTo(bigDecimal) == 0) ? Double.valueOf(-0.0d) : bigDecimal;
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(str);
                    if (!dValueOf.isNaN() && !dValueOf.isInfinite()) {
                        return dValueOf;
                    }
                    throw new NumberFormatException("val [" + str + "] is not a valid number.");
                }
            } catch (NumberFormatException unused2) {
                throw new NumberFormatException(cd2.p("val [", str, "] is not a valid number."));
            }
            throw new NumberFormatException(cd2.p("val [", str, "] is not a valid number."));
        }
        if (cCharAt == '0' && str.length() > 1) {
            char cCharAt2 = str.charAt(1);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                throw new NumberFormatException(cd2.p("val [", str, "] is not a valid number."));
            }
        } else if (cCharAt == '-' && str.length() > 2) {
            char cCharAt3 = str.charAt(1);
            char cCharAt4 = str.charAt(2);
            if (cCharAt3 == '0' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                throw new NumberFormatException(cd2.p("val [", str, "] is not a valid number."));
            }
        }
        BigInteger bigInteger = new BigInteger(str);
        if (bigInteger.bitLength() <= 31) {
            return Integer.valueOf(bigInteger.intValue());
        }
        return bigInteger.bitLength() <= 63 ? Long.valueOf(bigInteger.longValue()) : bigInteger;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public static void F(Object obj) {
        Float f;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (number instanceof Double) {
                Double d2 = (Double) number;
                if (!d2.isInfinite() && !d2.isNaN()) {
                    if (number instanceof Float) {
                        return;
                    }
                    f = (Float) number;
                    if (!f.isInfinite() && !f.isNaN()) {
                        return;
                    }
                }
            } else {
                if (number instanceof Float) {
                    return;
                }
                f = (Float) number;
                if (!f.isInfinite()) {
                    return;
                }
            }
            throw new sw1("JSON does not allow non-finite numbers.");
        }
    }

    public static Object G(Object obj, Set set) {
        return H(obj, set, 0, new im0(16));
    }

    public static Object H(Object obj, Set set, int i, im0 im0Var) {
        try {
            hl0 hl0Var = c;
            if (hl0Var.equals(obj)) {
                return hl0Var;
            }
            if ((obj instanceof tw1) || (obj instanceof rw1) || (obj instanceof String) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Boolean) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof BigInteger) || (obj instanceof BigDecimal) || (obj instanceof Enum)) {
                return obj;
            }
            if (obj instanceof Collection) {
                return new rw1((Collection) obj, i, im0Var);
            }
            if (obj.getClass().isArray()) {
                return new rw1(obj);
            }
            if (obj instanceof Map) {
                return new tw1((Map) obj, i, im0Var);
            }
            Package r4 = obj.getClass().getPackage();
            String name = r4 != null ? r4.getName() : "";
            if (!name.startsWith("java.") && !name.startsWith("javax.") && obj.getClass().getClassLoader() != null) {
                if (set != null) {
                    tw1 tw1Var = new tw1();
                    tw1Var.x(obj, set, new im0(16));
                    return tw1Var;
                }
                tw1 tw1Var2 = new tw1();
                tw1Var2.x(obj, Collections.newSetFromMap(new IdentityHashMap()), new im0(16));
                return tw1Var2;
            }
            return obj.toString();
        } catch (sw1 e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void K(y62 y62Var, Object obj, int i) {
        if (obj == null || obj.equals(null)) {
            y62Var.write("null");
            return;
        }
        if (obj instanceof String) {
            B(obj.toString(), y62Var);
            return;
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            F(number);
            String string = number.toString();
            if (string.indexOf(46) > 0 && string.indexOf(MlKitException.NOT_ENOUGH_SPACE) < 0 && string.indexOf(69) < 0) {
                while (string.endsWith("0")) {
                    string = string.substring(0, string.length() - 1);
                }
                if (string.endsWith(".")) {
                    string = string.substring(0, string.length() - 1);
                }
            }
            if (b.matcher(string).matches()) {
                y62Var.write(string);
                return;
            } else {
                B(string, y62Var);
                return;
            }
        }
        if (obj instanceof Boolean) {
            y62Var.write(obj.toString());
            return;
        }
        if (obj instanceof Enum) {
            y62Var.write(C(((Enum) obj).name()));
            return;
        }
        if (obj instanceof tw1) {
            ((tw1) obj).I(y62Var, i);
            return;
        }
        if (obj instanceof rw1) {
            ((rw1) obj).m(y62Var, i);
            return;
        }
        if (obj instanceof Map) {
            new tw1((Map) obj).I(y62Var, i);
            return;
        }
        if (obj instanceof Collection) {
            new rw1((Collection) obj).m(y62Var, i);
        } else if (obj.getClass().isArray()) {
            new rw1(obj).m(y62Var, i);
        } else {
            B(obj.toString(), y62Var);
        }
    }

    public static sw1 L(String str, String str2, Object obj, Exception exc) {
        if ((obj instanceof Map) || (obj instanceof Iterable) || (obj instanceof tw1)) {
            return new sw1("JSONObject[" + C(str) + "] is not a " + str2 + " (" + obj.getClass() + ").", exc);
        }
        return new sw1("JSONObject[" + C(str) + "] is not a " + str2 + " (" + obj.getClass() + " : " + obj + ").", exc);
    }

    public static void a(y62 y62Var, int i, Map.Entry entry, String str) {
        try {
            K(y62Var, entry.getValue(), i);
        } catch (Exception e) {
            throw new sw1(t00.z("Unable to write JSONObject value for key: ", str), e);
        }
    }

    public static Annotation c(Method method) {
        if (method == null) {
            return null;
        }
        if (method.isAnnotationPresent(vw1.class)) {
            return method.getAnnotation(vw1.class);
        }
        Class<?> declaringClass = method.getDeclaringClass();
        if (declaringClass.getSuperclass() == null) {
            return null;
        }
        for (Class<?> cls : declaringClass.getInterfaces()) {
            try {
                return c(cls.getMethod(method.getName(), method.getParameterTypes()));
            } catch (NoSuchMethodException | SecurityException unused) {
            }
        }
        if (Object.class.equals(declaringClass.getSuperclass())) {
            return null;
        }
        try {
            return c(declaringClass.getSuperclass().getMethod(method.getName(), method.getParameterTypes()));
        } catch (NoSuchMethodException | SecurityException unused2) {
            return null;
        }
    }

    public static int d(Method method, Class cls) {
        if (method == null) {
            return -1;
        }
        if (method.isAnnotationPresent(cls)) {
            return 1;
        }
        Class<?> declaringClass = method.getDeclaringClass();
        if (declaringClass.getSuperclass() == null) {
            return -1;
        }
        for (Class<?> cls2 : declaringClass.getInterfaces()) {
            try {
                int iD = d(cls2.getMethod(method.getName(), method.getParameterTypes()), cls);
                if (iD > 0) {
                    return iD + 1;
                }
            } catch (NoSuchMethodException | SecurityException unused) {
            }
        }
        if (Object.class.equals(declaringClass.getSuperclass())) {
            return -1;
        }
        try {
            int iD2 = d(declaringClass.getSuperclass().getMethod(method.getName(), method.getParameterTypes()), cls);
            if (iD2 > 0) {
                return iD2 + 1;
            }
            return -1;
        } catch (NoSuchMethodException | SecurityException unused2) {
            return -1;
        }
    }

    public static final void l(y62 y62Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            y62Var.write(32);
        }
    }

    public final void A(Object obj, String str) {
        if (obj != null) {
            y(obj, str);
        }
    }

    public final void I(y62 y62Var, int i) {
        HashMap map = this.a;
        try {
            int size = map.size();
            y62Var.write(123);
            if (size == 1) {
                Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
                String str = (String) entry.getKey();
                y62Var.write(C(str));
                y62Var.write(58);
                a(y62Var, i, entry, str);
            } else if (size != 0) {
                J(y62Var, i);
            }
            y62Var.write(125);
        } catch (IOException e) {
            throw new sw1(e.getMessage(), e);
        }
    }

    public final void J(y62 y62Var, int i) throws IOException {
        boolean z = false;
        for (Map.Entry entry : this.a.entrySet()) {
            if (z) {
                y62Var.write(44);
            }
            l(y62Var, i);
            String str = (String) entry.getKey();
            y62Var.write(C(str));
            y62Var.write(58);
            a(y62Var, i, entry, str);
            z = true;
        }
        l(y62Var, i);
    }

    public final Object b(String str) {
        if (str == null) {
            throw new sw1("Null key.");
        }
        Object objO = o(str);
        if (objO != null) {
            return objO;
        }
        throw new sw1("JSONObject[" + C(str) + "] not found.");
    }

    public final boolean e(String str) {
        Object objB = b(str);
        if (Boolean.FALSE.equals(objB)) {
            return false;
        }
        boolean z = objB instanceof String;
        if (z && "false".equalsIgnoreCase((String) objB)) {
            return false;
        }
        if (Boolean.TRUE.equals(objB)) {
            return true;
        }
        if (z && "true".equalsIgnoreCase((String) objB)) {
            return true;
        }
        throw L(str, "Boolean", objB, null);
    }

    public final double f(String str) {
        Object objB = b(str);
        if (objB instanceof Number) {
            return ((Number) objB).doubleValue();
        }
        try {
            return Double.parseDouble(objB.toString());
        } catch (Exception e) {
            throw L(str, "double", objB, e);
        }
    }

    public final int g(String str) {
        Object objB = b(str);
        if (objB instanceof Number) {
            return ((Number) objB).intValue();
        }
        try {
            return Integer.parseInt(objB.toString());
        } catch (Exception e) {
            throw L(str, "int", objB, e);
        }
    }

    public final rw1 h(String str) {
        Object objB = b(str);
        if (objB instanceof rw1) {
            return (rw1) objB;
        }
        throw L(str, "JSONArray", objB, null);
    }

    public final tw1 i(String str) {
        Object objB = b(str);
        if (objB instanceof tw1) {
            return (tw1) objB;
        }
        throw L(str, "JSONObject", objB, null);
    }

    public final long j(String str) {
        Object objB = b(str);
        if (objB instanceof Number) {
            return ((Number) objB).longValue();
        }
        try {
            return Long.parseLong(objB.toString());
        } catch (Exception e) {
            throw L(str, "long", objB, e);
        }
    }

    public final String k(String str) {
        Object objB = b(str);
        if (objB instanceof String) {
            return (String) objB;
        }
        throw L(str, "string", objB, null);
    }

    public final boolean m(String str) {
        return c.equals(o(str));
    }

    public final Iterator n() {
        return this.a.keySet().iterator();
    }

    public final Object o(String str) {
        if (str == null) {
            return null;
        }
        return this.a.get(str);
    }

    public final boolean p(String str, boolean z) {
        Object objO = o(str);
        if (c.equals(objO)) {
            return z;
        }
        if (objO instanceof Boolean) {
            return ((Boolean) objO).booleanValue();
        }
        try {
            return e(str);
        } catch (Exception unused) {
            return z;
        }
    }

    public final double q(String str, double d2) {
        Number numberV = v(str);
        return numberV == null ? d2 : numberV.doubleValue();
    }

    public final int r(int i, String str) {
        Number numberV = v(str);
        return numberV == null ? i : numberV.intValue();
    }

    public final rw1 s(String str) {
        Object objO = o(str);
        if (objO instanceof rw1) {
            return (rw1) objO;
        }
        return null;
    }

    public final tw1 t(String str) {
        Object objO = o(str);
        if (objO instanceof tw1) {
            return (tw1) objO;
        }
        return null;
    }

    public final String toString() {
        try {
            y62 y62Var = new y62(Math.max(this.a.size() * 6, 16));
            I(y62Var, 0);
            return y62Var.S.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public final long u(long j, String str) {
        Number numberV = v(str);
        return numberV == null ? j : numberV.longValue();
    }

    public final Number v(String str) {
        Object objO = o(str);
        if (c.equals(objO)) {
            return null;
        }
        if (objO instanceof Number) {
            return (Number) objO;
        }
        try {
            return E(objO.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    public final String w(String str, String str2) {
        Object objO = o(str);
        return c.equals(objO) ? str2 : objO.toString();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    public final void x(Object obj, Set set, im0 im0Var) {
        boolean zBooleanValue;
        String name;
        Class<?> declaringClass;
        int iD;
        Class<?> cls = obj.getClass();
        try {
            zBooleanValue = ((Boolean) Class.class.getMethod("isRecord", null).invoke(cls, null)).booleanValue();
        } catch (NoSuchMethodException | Exception unused) {
            zBooleanValue = false;
        }
        for (Method method : cls.getClassLoader() != null ? cls.getMethods() : cls.getDeclaredMethods()) {
            int modifiers = method.getModifiers();
            if (Modifier.isPublic(modifiers) && !Modifier.isStatic(modifiers) && method.getParameterTypes().length == 0 && !method.isBridge() && method.getReturnType() != Void.TYPE) {
                String name2 = method.getName();
                if (!"getClass".equals(name2) && !"getDeclaringClass".equals(name2)) {
                    int iD2 = d(method, uw1.class);
                    if (iD2 <= 0 || ((iD = d(method, vw1.class)) >= 0 && iD2 > iD)) {
                        vw1 vw1Var = (vw1) c(method);
                        if (vw1Var == null || vw1Var.value() == null || vw1Var.value().isEmpty()) {
                            name = method.getName();
                            if (name.startsWith("get") && name.length() > 3) {
                                name = name.substring(3);
                            } else if (name.startsWith(TranslateLanguage.ICELANDIC) && name.length() > 2) {
                                name = name.substring(2);
                            } else if (!zBooleanValue || name.isEmpty() || !Character.isLowerCase(name.charAt(0)) || d.contains(name) || (declaringClass = method.getDeclaringClass()) == null || declaringClass == Object.class || Enum.class.isAssignableFrom(declaringClass) || Number.class.isAssignableFrom(declaringClass)) {
                                name = null;
                            } else {
                                String name3 = declaringClass.getName();
                                if (name3.startsWith("java.") || name3.startsWith("javax.")) {
                                    name = null;
                                }
                            }
                            if (name.isEmpty() || Character.isLowerCase(name.charAt(0))) {
                                name = null;
                            } else if (name.length() == 1) {
                                name = name.toLowerCase(Locale.ROOT);
                            } else if (!Character.isUpperCase(name.charAt(1))) {
                                name = name.substring(0, 1).toLowerCase(Locale.ROOT) + name.substring(1);
                            }
                        } else {
                            name = vw1Var.value();
                        }
                    } else {
                        name = null;
                    }
                    if (name != null && !name.isEmpty()) {
                        try {
                            Object objInvoke = method.invoke(obj, null);
                            if (objInvoke != null) {
                                if (set.contains(objInvoke)) {
                                    throw D(name);
                                }
                                set.add(objInvoke);
                                F(objInvoke);
                                this.a.put(name, G(objInvoke, set));
                                set.remove(objInvoke);
                                if (objInvoke instanceof Closeable) {
                                    ((Closeable) objInvoke).close();
                                }
                            }
                        } catch (IOException | IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
                            continue;
                        }
                    }
                }
            }
        }
    }

    public final void y(Object obj, String str) {
        if (str == null) {
            throw new NullPointerException("Null key.");
        }
        HashMap map = this.a;
        if (obj == null) {
            map.remove(str);
        } else {
            F(obj);
            map.put(str, obj);
        }
    }

    public final void z(String str, boolean z) {
        y(z ? Boolean.TRUE : Boolean.FALSE, str);
    }

    public tw1(tw1 tw1Var, String... strArr) {
        this.a = new HashMap(strArr.length);
        for (String str : strArr) {
            try {
                Object objO = tw1Var.o(str);
                if (str != null && objO != null) {
                    if (o(str) == null) {
                        y(objO, str);
                    } else {
                        throw new sw1("Duplicate key \"" + str + "\"");
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public tw1(ww1 ww1Var, im0 im0Var) {
        this();
        boolean z = ww1Var.e == 0;
        if (ww1Var.c() != '{') {
            throw ww1Var.f("A JSONObject text must begin with '{'");
        }
        while (true) {
            char c2 = ww1Var.c();
            if (c2 == 0) {
                throw ww1Var.f("A JSONObject text must end with '}'");
            }
            if (c2 == '}') {
                if (z) {
                    im0Var.getClass();
                    return;
                }
                return;
            }
            String string = ww1Var.d(c2).toString();
            if (ww1Var.c() == ':') {
                if (string != null) {
                    if (o(string) == null) {
                        Object objE = ww1Var.e();
                        if (objE != null) {
                            y(objE, string);
                        }
                    } else {
                        im0Var.getClass();
                        throw ww1Var.f("Duplicate key \"" + string + "\"");
                    }
                }
                char c3 = ww1Var.c();
                if (c3 != ',') {
                    if (c3 != ';') {
                        if (c3 != '}') {
                            throw ww1Var.f("Expected a ',' or '}'");
                        }
                        if (z) {
                            im0Var.getClass();
                            return;
                        }
                        return;
                    }
                    im0Var.getClass();
                } else if (ww1Var.c() == '}') {
                    im0Var.getClass();
                    return;
                } else {
                    if (ww1Var.b && !ww1Var.g) {
                        throw ww1Var.f("A JSONObject text must end with '}'");
                    }
                    ww1Var.a();
                }
            } else {
                throw ww1Var.f("Expected a ':' after a key");
            }
        }
    }

    public tw1(Map map) {
        this(map, 0, new im0(16));
    }

    public tw1(Map map, int i, im0 im0Var) {
        if (i > 512) {
            throw new sw1("JSONObject has reached recursion depth limit of 512");
        }
        if (map == null) {
            this.a = new HashMap();
            return;
        }
        this.a = new HashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Object value = entry.getValue();
                if (value != null) {
                    F(value);
                    this.a.put(String.valueOf(entry.getKey()), H(value, null, i + 1, im0Var));
                }
            } else {
                throw new NullPointerException("Null key.");
            }
        }
    }

    public tw1(String str) {
        im0 im0Var = new im0(16);
        this(new ww1(str, im0Var), im0Var);
    }
}
