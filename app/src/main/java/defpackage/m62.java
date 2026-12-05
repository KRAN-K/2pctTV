package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m62 extends qz implements d02, bf1 {
    public final boolean R;

    public m62(n62 n62Var) {
        super(n62Var, sn0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
        this.R = false;
    }

    @Override // defpackage.qz
    public final wz1 compute() {
        return this.R ? this : super.compute();
    }

    @Override // defpackage.qz
    public final wz1 computeReflected() {
        bi3.a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m62) {
            m62 m62Var = (m62) obj;
            return getOwner().equals(m62Var.getOwner()) && getName().equals(m62Var.getName()) && getSignature().equals(m62Var.getSignature()) && xv1.a(getBoundReceiver(), m62Var.getBoundReceiver());
        }
        if (obj instanceof d02) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.qz
    public final wz1 getReflected() {
        if (this.R) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        wz1 wz1VarCompute = compute();
        if (wz1VarCompute != this) {
            return (d02) wz1VarCompute;
        }
        throw new wk0("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        return this.receiver.getClass().getSimpleName();
    }

    public final String toString() {
        wz1 wz1VarCompute = compute();
        if (wz1VarCompute != this) {
            return wz1VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
