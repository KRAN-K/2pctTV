package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rw1 implements Iterable {
    public final ArrayList R;

    public rw1() {
        this.R = new ArrayList();
    }

    public static sw1 o(int i, String str, Object obj, Exception exc) {
        if ((obj instanceof Map) || (obj instanceof Iterable) || (obj instanceof tw1)) {
            StringBuilder sbH = u95.h("JSONArray[", "] is not a ", str, " (", i);
            sbH.append(obj.getClass());
            sbH.append(").");
            return new sw1(sbH.toString(), exc);
        }
        StringBuilder sbH2 = u95.h("JSONArray[", "] is not a ", str, " (", i);
        sbH2.append(obj.getClass());
        sbH2.append(" : ");
        sbH2.append(obj);
        sbH2.append(").");
        return new sw1(sbH2.toString(), exc);
    }

    public final void d(Collection collection, int i, im0 im0Var) {
        ArrayList arrayList = this.R;
        arrayList.ensureCapacity(collection.size() + arrayList.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            put(tw1.H(it.next(), null, i + 1, im0Var));
        }
    }

    public final rw1 e(int i) {
        Object obj = get(i);
        if (obj instanceof rw1) {
            return (rw1) obj;
        }
        throw o(i, "JSONArray", obj, null);
    }

    public final tw1 f(int i) {
        Object obj = get(i);
        if (obj instanceof tw1) {
            return (tw1) obj;
        }
        throw o(i, "JSONObject", obj, null);
    }

    public final String g(int i) {
        Object obj = get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw o(i, "String", obj, null);
    }

    public final Object get(int i) {
        Object objH = h(i);
        if (objH != null) {
            return objH;
        }
        throw new sw1(t00.o("JSONArray[", i, "] not found."));
    }

    public final int getInt(int i) {
        Object obj = get(i);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        try {
            return Integer.parseInt(obj.toString());
        } catch (Exception e) {
            throw o(i, "int", obj, e);
        }
    }

    public final long getLong(int i) {
        Object obj = get(i);
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        try {
            return Long.parseLong(obj.toString());
        } catch (Exception e) {
            throw o(i, "long", obj, e);
        }
    }

    public final Object h(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    public final int i(int i, int i2) {
        Number numberE;
        Object objH = h(i);
        if (tw1.c.equals(objH)) {
            numberE = null;
        } else if (objH instanceof Number) {
            numberE = (Number) objH;
        } else if (objH instanceof String) {
            try {
                numberE = tw1.E((String) objH);
            } catch (Exception unused) {
                numberE = null;
            }
        } else {
            numberE = null;
        }
        return numberE == null ? i2 : numberE.intValue();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.R.iterator();
    }

    public final tw1 j(int i) {
        Object objH = h(i);
        if (objH instanceof tw1) {
            return (tw1) objH;
        }
        return null;
    }

    public final String k(int i, String str) {
        Object objH = h(i);
        return tw1.c.equals(objH) ? str : objH.toString();
    }

    public final void l(int i, Object obj) {
        if (i < 0) {
            throw new sw1(t00.o("JSONArray[", i, "] not found."));
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            tw1.F(obj);
            arrayList.set(i, obj);
        } else {
            if (i == arrayList.size()) {
                put(obj);
                return;
            }
            arrayList.ensureCapacity(i + 1);
            while (i != arrayList.size()) {
                arrayList.add(tw1.c);
            }
            put(obj);
        }
    }

    public final void m(y62 y62Var, int i) {
        try {
            int size = this.R.size();
            y62Var.write(91);
            int i2 = 0;
            if (size == 1) {
                n(y62Var, i, 0);
            } else if (size != 0) {
                boolean z = false;
                while (i2 < size) {
                    if (z) {
                        y62Var.write(44);
                    }
                    tw1.l(y62Var, i);
                    n(y62Var, i, i2);
                    i2++;
                    z = true;
                }
                tw1.l(y62Var, i);
            }
            y62Var.write(93);
        } catch (IOException e) {
            throw new sw1(e.getMessage(), e);
        }
    }

    public final void n(y62 y62Var, int i, int i2) {
        try {
            tw1.K(y62Var, this.R.get(i2), i);
        } catch (Exception e) {
            throw new sw1(cd2.l(i2, "Unable to write JSONArray value at index: "), e);
        }
    }

    public final void put(Object obj) {
        tw1.F(obj);
        this.R.add(obj);
    }

    public final String toString() {
        try {
            y62 y62Var = new y62(Math.max(this.R.size() * 2, 16));
            m(y62Var, 0);
            return y62Var.S.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public rw1(ww1 ww1Var, im0 im0Var) {
        this();
        boolean z = ww1Var.e == 0;
        if (ww1Var.c() == '[') {
            char c = ww1Var.c();
            if (c == 0) {
                throw ww1Var.f("Expected a ',' or ']'");
            }
            if (c == ',') {
                im0Var.getClass();
            }
            if (c == ']') {
                if (z) {
                    im0Var.getClass();
                    return;
                }
                return;
            }
            ww1Var.a();
            while (true) {
                if (ww1Var.c() == ',') {
                    ww1Var.a();
                    this.R.add(tw1.c);
                } else {
                    ww1Var.a();
                    this.R.add(ww1Var.e());
                }
                char c2 = ww1Var.c();
                if (c2 == 0) {
                    throw ww1Var.f("Expected a ',' or ']'");
                }
                if (c2 != ',') {
                    if (c2 != ']') {
                        throw ww1Var.f("Expected a ',' or ']'");
                    }
                    if (z) {
                        im0Var.getClass();
                        return;
                    }
                    return;
                }
                char c3 = ww1Var.c();
                if (c3 == 0) {
                    throw ww1Var.f("Expected a ',' or ']'");
                }
                if (c3 == ']') {
                    im0Var.getClass();
                    return;
                } else {
                    if (c3 == ',') {
                        im0Var.getClass();
                        return;
                    }
                    ww1Var.a();
                }
            }
        } else {
            throw ww1Var.f("A JSONArray text must start with '['");
        }
    }

    public rw1(String str) {
        im0 im0Var = new im0(16);
        this(new ww1(str, im0Var), im0Var);
    }

    public rw1(Collection collection) {
        this(collection, 0, new im0(16));
    }

    public rw1(Collection collection, int i, im0 im0Var) {
        if (i > 512) {
            throw new sw1("JSONArray has reached recursion depth limit of 512");
        }
        if (collection == null) {
            this.R = new ArrayList();
        } else {
            this.R = new ArrayList(collection.size());
            d(collection, i, im0Var);
        }
    }

    public rw1(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            im0 im0Var = new im0(16);
            ArrayList arrayList = this.R;
            if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                arrayList.ensureCapacity(arrayList.size() + length);
                for (int i = 0; i < length; i++) {
                    put(tw1.H(Array.get(obj, i), null, 1, im0Var));
                }
                return;
            }
            if (obj instanceof rw1) {
                arrayList.addAll(((rw1) obj).R);
                return;
            }
            if (obj instanceof Collection) {
                d((Collection) obj, 0, im0Var);
                return;
            } else {
                if (obj instanceof Iterable) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        put(tw1.G(it.next(), null));
                    }
                    return;
                }
                throw new sw1("JSONArray initial value should be a string or collection or array.");
            }
        }
        throw new sw1("JSONArray initial value should be a string or collection or array.");
    }
}
