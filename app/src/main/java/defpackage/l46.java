package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class l46 implements ag1 {
    public static bt0 a(sk0 sk0Var, kk0 kk0Var, rf1 rf1Var, int i) {
        vk0 vk0Var = vk0.S;
        if ((i & 1) != 0) {
            kk0Var = h21.R;
        }
        vk0 vk0Var2 = (i & 2) != 0 ? vk0.R : vk0Var;
        kk0 kk0VarB = a86.b(sk0Var, kk0Var);
        bt0 z12Var = vk0Var2 == vk0Var ? new z12(kk0VarB, rf1Var) : new bt0(kk0VarB, true);
        z12Var.e0(vk0Var2, z12Var, rf1Var);
        return z12Var;
    }

    public static re3 b(Context context, Bundle bundle) {
        boolean z = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrD = d(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] strArrD2 = d(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        ej5.a("QuirkSettingsLoader");
        ej5.a("QuirkSettingsLoader");
        Arrays.toString(strArrD);
        ej5.a("QuirkSettingsLoader");
        Arrays.toString(strArrD2);
        ej5.a("QuirkSettingsLoader");
        return new re3(z, new HashSet(e(strArrD)), new HashSet(e(strArrD2)));
    }

    public static tz3 c(sk0 sk0Var, kk0 kk0Var, rf1 rf1Var, int i) {
        if ((i & 1) != 0) {
            kk0Var = h21.R;
        }
        vk0 vk0Var = vk0.R;
        kk0 kk0VarB = a86.b(sk0Var, kk0Var);
        vk0 vk0Var2 = vk0.R;
        tz3 tz3Var = new tz3(kk0VarB, true);
        tz3Var.e0(vk0Var, tz3Var, rf1Var);
        return tz3Var;
    }

    public static String[] d(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i = bundle.getInt(str, -1);
        if (i == -1) {
            ej5.h("QuirkSettingsLoader");
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i);
        } catch (Resources.NotFoundException unused) {
            ej5.i("QuirkSettingsLoader");
            return new String[0];
        }
    }

    public static HashSet e(String[] strArr) {
        Class<?> cls;
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            try {
                cls = Class.forName(str);
                if (!qe3.class.isAssignableFrom(cls)) {
                    ej5.h("QuirkSettingsLoader");
                    cls = null;
                }
            } catch (ClassNotFoundException unused) {
                ej5.i("QuirkSettingsLoader");
            }
            if (cls != null) {
                hashSet.add(cls);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static Object f(rf1 rf1Var) throws Throwable {
        kk0 kk0Var;
        Thread threadCurrentThread = Thread.currentThread();
        oi1 oi1Var = oi1.W;
        m51 m51VarA = xa4.a();
        boolean zBooleanValue = ((Boolean) m51VarA.q(Boolean.FALSE, jd0.V)).booleanValue();
        if (zBooleanValue) {
            h21 h21Var = h21.R;
            kk0 kk0Var2 = (kk0) (zBooleanValue ? m51VarA.q(h21Var, jd0.U) : m51VarA);
            h21Var.J(kk0Var2);
            kk0Var = kk0Var2;
        } else {
            kk0Var = m51VarA;
        }
        yr0 yr0Var = jw0.a;
        kk0 kk0VarJ = kk0Var;
        if (kk0Var != yr0Var) {
            ik0 ik0VarK = kk0Var.K(oi1Var);
            kk0VarJ = kk0Var;
            if (ik0VarK == null) {
                kk0VarJ = kk0Var.J(yr0Var);
            }
        }
        ou ouVar = new ou(kk0VarJ, threadCurrentThread, m51VarA);
        ouVar.e0(vk0.R, ouVar, rf1Var);
        m51 m51Var = ouVar.V;
        if (m51Var != null) {
            int i = m51.W;
            m51Var.a0(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jB0 = m51Var != null ? m51Var.b0() : Long.MAX_VALUE;
                if (ouVar.i()) {
                    if (m51Var != null) {
                        int i2 = m51.W;
                        m51Var.X(false);
                    }
                    Object objC = ki5.c(ouVar.I());
                    ie0 ie0Var = objC instanceof ie0 ? (ie0) objC : null;
                    if (ie0Var == null) {
                        return objC;
                    }
                    throw ie0Var.a;
                }
                LockSupport.parkNanos(ouVar, jB0);
            } catch (Throwable th) {
                if (m51Var != null) {
                    int i3 = m51.W;
                    m51Var.X(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        ouVar.u(interruptedException);
        throw interruptedException;
    }

    public static final Object g(kk0 kk0Var, rf1 rf1Var, qj0 qj0Var) {
        Object objC;
        kk0 context = qj0Var.getContext();
        kk0 kk0VarJ = !((Boolean) kk0Var.q(Boolean.FALSE, jd0.V)).booleanValue() ? context.J(kk0Var) : a86.a(context, kk0Var, false);
        qw4.b(kk0VarJ);
        if (kk0VarJ == context) {
            qp3 qp3Var = new qp3(qj0Var, kk0VarJ);
            objC = mb6.b(qp3Var, qp3Var, rf1Var);
        } else {
            oi1 oi1Var = oi1.W;
            if (xv1.a(kk0VarJ.K(oi1Var), context.K(oi1Var))) {
                nu4 nu4Var = new nu4(qj0Var, kk0VarJ);
                kk0 kk0Var2 = nu4Var.T;
                Object objD = nk5.d(kk0Var2, null);
                try {
                    Object objB = mb6.b(nu4Var, nu4Var, rf1Var);
                    nk5.c(kk0Var2, objD);
                    objC = objB;
                } catch (Throwable th) {
                    nk5.c(kk0Var2, objD);
                    throw th;
                }
            } else {
                hw0 hw0Var = new hw0(qj0Var, kk0VarJ);
                e66.a(rf1Var, hw0Var, hw0Var);
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = hw0.V;
                do {
                    int i = atomicIntegerFieldUpdater.get(hw0Var);
                    if (i != 0) {
                        if (i != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        objC = ki5.c(hw0Var.I());
                        if (objC instanceof ie0) {
                            throw ((ie0) objC).a;
                        }
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(hw0Var, 0, 1));
                objC = tk0.R;
            }
        }
        tk0 tk0Var = tk0.R;
        return objC;
    }
}
