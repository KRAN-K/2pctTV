package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xg extends ys4 {
    public static final wg d = new wg(0);
    public final /* synthetic */ int a = 3;
    public final Object b;
    public final Object c;

    public xg(jj jjVar, ys4 ys4Var, Class cls) {
        this.b = new b82(jjVar, ys4Var, cls);
        this.c = cls;
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) {
        Date dateB;
        switch (this.a) {
            case 0:
                Class cls = (Class) this.c;
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                jz1Var.a();
                while (jz1Var.G()) {
                    arrayList.add(((ys4) ((b82) this.b).c).read(jz1Var));
                }
                jz1Var.n();
                int size = arrayList.size();
                if (!cls.isPrimitive()) {
                    return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
                }
                Object objNewInstance = Array.newInstance((Class<?>) cls, size);
                for (int i = 0; i < size; i++) {
                    Array.set(objNewInstance, i, arrayList.get(i));
                }
                return objNewInstance;
            case 1:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                Collection collection = (Collection) ((zs2) this.c).i();
                jz1Var.a();
                while (jz1Var.G()) {
                    collection.add(((ys4) ((b82) this.b).c).read(jz1Var));
                }
                jz1Var.n();
                return collection;
            case 2:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ = jz1Var.Z();
                synchronized (((ArrayList) this.b)) {
                    try {
                        ArrayList arrayList2 = (ArrayList) this.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            try {
                                dateB = ((DateFormat) obj).parse(strZ);
                            } catch (ParseException unused) {
                            }
                        }
                        try {
                            dateB = cr1.b(strZ, new ParsePosition(0));
                        } catch (ParseException e) {
                            StringBuilder sbS = t00.s("Failed parsing '", strZ, "' as Date; at path ");
                            sbS.append(jz1Var.E());
                            throw new ry1(sbS.toString(), e);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return ((zp0) this.c).a(dateB);
            default:
                Class cls2 = (Class) this.c;
                Object obj2 = ((at4) this.b).T.read(jz1Var);
                if (obj2 == null || cls2.isInstance(obj2)) {
                    return obj2;
                }
                throw new ry1("Expected a " + cls2.getName() + " but was " + obj2.getClass().getName() + "; at path " + jz1Var.E());
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                DateFormat dateFormat = (DateFormat) ((ArrayList) this.b).get(0);
                if (dateFormat instanceof SimpleDateFormat) {
                    return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
                }
                return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        String str;
        switch (this.a) {
            case 0:
                if (obj == null) {
                    tz1Var.z();
                    return;
                }
                tz1Var.d();
                int length = Array.getLength(obj);
                for (int i = 0; i < length; i++) {
                    ((b82) this.b).write(tz1Var, Array.get(obj, i));
                }
                tz1Var.n();
                return;
            case 1:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    tz1Var.z();
                    return;
                }
                tz1Var.d();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    ((b82) this.b).write(tz1Var, it.next());
                }
                tz1Var.n();
                return;
            case 2:
                Date date = (Date) obj;
                if (date == null) {
                    tz1Var.z();
                    return;
                }
                DateFormat dateFormat = (DateFormat) ((ArrayList) this.b).get(0);
                synchronized (((ArrayList) this.b)) {
                    str = dateFormat.format(date);
                    break;
                }
                tz1Var.T(str);
                return;
            default:
                ((at4) this.b).T.write(tz1Var, obj);
                return;
        }
    }

    public xg(jj jjVar, Type type, ys4 ys4Var, zs2 zs2Var) {
        this.b = new b82(jjVar, ys4Var, type);
        this.c = zs2Var;
    }

    public xg(zp0 zp0Var, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        Objects.requireNonNull(zp0Var);
        this.c = zp0Var;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (zw1.a >= 9) {
            arrayList.add(e26.c(i, i2));
        }
    }

    public xg(at4 at4Var, Class cls) {
        this.b = at4Var;
        this.c = cls;
    }
}
