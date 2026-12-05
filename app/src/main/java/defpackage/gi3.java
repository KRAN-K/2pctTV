package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gi3 {
    public final String a;
    public final Field b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final /* synthetic */ Method f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ ys4 h;
    public final /* synthetic */ jj i;
    public final /* synthetic */ gt4 j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;

    public gi3(String str, Field field, boolean z, boolean z2, Method method, boolean z3, ys4 ys4Var, jj jjVar, gt4 gt4Var, boolean z4, boolean z5) {
        this.f = method;
        this.g = z3;
        this.h = ys4Var;
        this.i = jjVar;
        this.j = gt4Var;
        this.k = z4;
        this.l = z5;
        this.a = str;
        this.b = field;
        this.c = field.getName();
        this.d = z;
        this.e = z2;
    }

    public final void a(tz1 tz1Var, Object obj) throws IllegalAccessException {
        Object objInvoke;
        if (this.d) {
            Method method = this.f;
            if (method != null) {
                try {
                    objInvoke = method.invoke(obj, null);
                } catch (InvocationTargetException e) {
                    throw new ry1(cd2.p("Accessor ", fi3.d(method, false), " threw exception"), e.getCause());
                }
            } else {
                objInvoke = this.b.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            tz1Var.r(this.a);
            boolean z = this.g;
            ys4 b82Var = this.h;
            if (!z) {
                b82Var = new b82(this.i, b82Var, this.j.getType());
            }
            b82Var.write(tz1Var, objInvoke);
        }
    }
}
