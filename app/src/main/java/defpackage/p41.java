package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v1 p41, still in use, count: 1, list:
  (r2v1 p41) from 0x002a: FILLED_NEW_ARRAY (r1v1 p41), (r0v0 p41), (r3v2 p41), (r2v1 p41) A[WRAPPED] (LINE:43) elemType: p41
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p41 {
    L(1),
    M(0),
    /* JADX INFO: Fake field, exist only in values array */
    Q(3),
    /* JADX INFO: Fake field, exist only in values array */
    H(2);

    public static final p41[] U;
    public final int R;

    static {
        p41 p41Var = L;
        p41 p41Var2 = M;
        U = new p41[]{p41Var2, p41Var, p41Var, p41Var};
    }

    public p41(int i) {
        super(str, i);
        this.R = i;
    }

    public static p41 valueOf(String str) {
        return (p41) Enum.valueOf(p41.class, str);
    }

    public static p41[] values() {
        return (p41[]) V.clone();
    }
}
