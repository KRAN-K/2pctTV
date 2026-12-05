package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class mx4 {
    public final tg a;
    public final tg b;
    public final tg c;

    public mx4(tg tgVar, tg tgVar2, tg tgVar3) {
        this.a = tgVar;
        this.b = tgVar2;
        this.c = tgVar3;
    }

    public abstract nx4 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        tg tgVar = this.c;
        Class cls2 = (Class) tgVar.getOrDefault(name, null);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cd2.q(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        tgVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        tg tgVar = this.a;
        Method method = (Method) tgVar.getOrDefault(str, null);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, mx4.class.getClassLoader()).getDeclaredMethod("read", mx4.class);
        tgVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        tg tgVar = this.b;
        Method method = (Method) tgVar.getOrDefault(name, null);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, mx4.class);
        tgVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((nx4) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((nx4) this).e.readParcelable(nx4.class.getClassLoader());
    }

    public final ox4 h() {
        String string = ((nx4) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (ox4) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((nx4) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((nx4) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(ox4 ox4Var) {
        if (ox4Var == null) {
            ((nx4) this).e.writeString(null);
            return;
        }
        try {
            ((nx4) this).e.writeString(b(ox4Var.getClass()).getName());
            nx4 nx4VarA = a();
            try {
                d(ox4Var.getClass()).invoke(null, ox4Var, nx4VarA);
                Parcel parcel = nx4VarA.e;
                int i = nx4VarA.i;
                if (i >= 0) {
                    int i2 = nx4VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(ox4Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
