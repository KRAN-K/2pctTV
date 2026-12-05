package defpackage;

import androidx.work.impl.WorkDatabase;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class iv3 {
    public final Object a;
    public final Object b;
    public final Serializable c;

    public iv3(Class cls, q16... q16VarArr) {
        this.a = cls;
        HashMap map = new HashMap();
        for (int i = 0; i <= 0; i++) {
            q16 q16Var = q16VarArr[i];
            Class cls2 = q16Var.a;
            if (map.containsKey(cls2)) {
                throw new IllegalArgumentException(u95.f(cls2, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map.put(cls2, q16Var);
        }
        this.c = q16VarArr[0].a;
        this.b = Collections.unmodifiableMap(map);
    }

    public we1 a() {
        ((WorkDatabase) this.a).a();
        return ((AtomicBoolean) this.b).compareAndSet(false, true) ? (we1) ((f74) this.c).getValue() : b();
    }

    public we1 b() {
        String strC = c();
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.getClass();
        workDatabase.a();
        workDatabase.b();
        return workDatabase.h().x().f(strC);
    }

    public abstract String c();

    public void d(we1 we1Var) {
        xv1.f(we1Var, "statement");
        if (we1Var == ((we1) ((f74) this.c).getValue())) {
            ((AtomicBoolean) this.b).set(false);
        }
    }

    public cs e() {
        throw new UnsupportedOperationException("Creating keys is not supported.");
    }

    public abstract int f();

    public abstract qa5 g(va5 va5Var);

    public abstract String h();

    public abstract void i(qa5 qa5Var);

    public int j() {
        return 1;
    }

    public Object k(qa5 qa5Var, Class cls) {
        q16 q16Var = (q16) ((Map) this.b).get(cls);
        if (q16Var != null) {
            return q16Var.a(qa5Var);
        }
        throw new IllegalArgumentException(cd2.p("Requested primitive class ", cls.getCanonicalName(), " not supported."));
    }

    public iv3(WorkDatabase workDatabase) {
        xv1.f(workDatabase, "database");
        this.a = workDatabase;
        this.b = new AtomicBoolean(false);
        this.c = di5.e(new a7(this, 18));
    }
}
