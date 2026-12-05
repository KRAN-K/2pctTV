package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mm3 implements InvocationHandler {
    public final Object[] a = new Object[0];
    public final /* synthetic */ Class b;
    public final /* synthetic */ nm3 c;

    public mm3(nm3 nm3Var, Class cls) {
        this.c = nm3Var;
        this.b = cls;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        zp1 zp1VarB;
        zp1 zp1Var;
        Class cls = this.b;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.a;
        }
        Object[] objArr2 = objArr;
        gl0 gl0Var = xy2.b;
        if (gl0Var.y(method)) {
            return gl0Var.w(method, cls, obj, objArr2);
        }
        nm3 nm3Var = this.c;
        while (true) {
            Object objPutIfAbsent = nm3Var.a.get(method);
            if (!(objPutIfAbsent instanceof zp1)) {
                if (objPutIfAbsent == null) {
                    Object obj2 = new Object();
                    synchronized (obj2) {
                        try {
                            objPutIfAbsent = nm3Var.a.putIfAbsent(method, obj2);
                            if (objPutIfAbsent == null) {
                                try {
                                    zp1VarB = zp1.b(nm3Var, cls, method);
                                    nm3Var.a.put(method, zp1VarB);
                                } catch (Throwable th) {
                                    nm3Var.a.remove(method);
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                synchronized (objPutIfAbsent) {
                    try {
                        Object obj3 = nm3Var.a.get(method);
                        if (obj3 != null) {
                            zp1Var = (zp1) obj3;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                break;
            }
            zp1VarB = (zp1) objPutIfAbsent;
            zp1Var = zp1VarB;
        }
        return zp1Var.a(new st2(zp1Var.a, obj, objArr2, zp1Var.b, zp1Var.c), objArr2);
    }
}
