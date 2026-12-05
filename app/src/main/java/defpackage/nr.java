package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nr implements qj0, uk0, Serializable {
    private final qj0<Object> completion;

    public nr(qj0 qj0Var) {
        this.completion = qj0Var;
    }

    public qj0<pu4> create(qj0<?> qj0Var) {
        xv1.f(qj0Var, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.uk0
    public uk0 getCallerFrame() {
        qj0<Object> qj0Var = this.completion;
        if (qj0Var instanceof uk0) {
            return (uk0) qj0Var;
        }
        return null;
    }

    public final qj0<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        rn0 rn0Var = (rn0) getClass().getAnnotation(rn0.class);
        String str = null;
        if (rn0Var == null) {
            return null;
        }
        int iV = rn0Var.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? rn0Var.l()[iIntValue] : -1;
        ah2 ah2Var = vi5.T;
        ah2 ah2Var2 = vi5.S;
        if (ah2Var == null) {
            try {
                ah2 ah2Var3 = new ah2(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                vi5.T = ah2Var3;
                ah2Var = ah2Var3;
            } catch (Exception unused2) {
                vi5.T = ah2Var2;
                ah2Var = ah2Var2;
            }
        }
        if (ah2Var != ah2Var2) {
            Method method = (Method) ah2Var.R;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = (Method) ah2Var.S;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = (Method) ah2Var.T;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = rn0Var.c();
        } else {
            strC = str + '/' + rn0Var.c();
        }
        return new StackTraceElement(strC, rn0Var.m(), rn0Var.f(), i);
    }

    public abstract Object invokeSuspend(Object obj);

    @Override // defpackage.qj0
    public final void resumeWith(Object obj) {
        qj0<Object> qj0Var = this;
        while (true) {
            nr nrVar = (nr) qj0Var;
            qj0<Object> qj0Var2 = nrVar.completion;
            xv1.c(qj0Var2);
            try {
                obj = nrVar.invokeSuspend(obj);
                if (obj == tk0.R) {
                    return;
                }
            } catch (Throwable th) {
                obj = o56.a(th);
            }
            nrVar.releaseIntercepted();
            if (!(qj0Var2 instanceof nr)) {
                qj0Var2.resumeWith(obj);
                return;
            }
            qj0Var = qj0Var2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        xv1.f(qj0Var, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
