package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class hi3 extends ys4 {
    public final LinkedHashMap a;

    public hi3(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    public abstract Object a();

    public abstract Object b(Object obj);

    public abstract void c(Object obj, jz1 jz1Var, gi3 gi3Var);

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) throws IOException {
        if (jz1Var.b0() == kz1.Z) {
            jz1Var.X();
            return null;
        }
        Object objA = a();
        try {
            jz1Var.d();
            while (jz1Var.G()) {
                gi3 gi3Var = (gi3) this.a.get(jz1Var.V());
                if (gi3Var == null || !gi3Var.e) {
                    jz1Var.h0();
                } else {
                    c(objA, jz1Var, gi3Var);
                }
            }
            jz1Var.q();
            return b(objA);
        } catch (IllegalAccessException e) {
            y46 y46Var = fi3.a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalStateException e2) {
            throw new ry1(e2);
        }
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        if (obj == null) {
            tz1Var.z();
            return;
        }
        tz1Var.f();
        try {
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((gi3) it.next()).a(tz1Var, obj);
            }
            tz1Var.q();
        } catch (IllegalAccessException e) {
            y46 y46Var = fi3.a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }
}
