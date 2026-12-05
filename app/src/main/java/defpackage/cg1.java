package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cg1 extends qz implements bg1, zz1 {
    private final int arity;
    private final int flags;

    public cg1(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // defpackage.qz
    public wz1 computeReflected() {
        bi3.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cg1) {
            cg1 cg1Var = (cg1) obj;
            return getName().equals(cg1Var.getName()) && getSignature().equals(cg1Var.getSignature()) && this.flags == cg1Var.flags && this.arity == cg1Var.arity && xv1.a(getBoundReceiver(), cg1Var.getBoundReceiver()) && xv1.a(getOwner(), cg1Var.getOwner());
        }
        if (obj instanceof zz1) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.bg1
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.zz1
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.zz1
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.zz1
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.zz1
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.zz1
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        wz1 wz1VarCompute = compute();
        if (wz1VarCompute != this) {
            return wz1VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // defpackage.qz
    public zz1 getReflected() {
        wz1 wz1VarCompute = compute();
        if (wz1VarCompute != this) {
            return (zz1) wz1VarCompute;
        }
        throw new wk0("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
