package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cl3 implements h02 {
    public static final u00 j = new u00(50);
    public final b96 b;
    public final h02 c;
    public final h02 d;
    public final int e;
    public final int f;
    public final Class g;
    public final lv2 h;
    public final rj4 i;

    public cl3(b96 b96Var, h02 h02Var, h02 h02Var2, int i, int i2, rj4 rj4Var, Class cls, lv2 lv2Var) {
        this.b = b96Var;
        this.c = h02Var;
        this.d = h02Var2;
        this.e = i;
        this.f = i2;
        this.i = rj4Var;
        this.g = cls;
        this.h = lv2Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.h02
    public final void b(MessageDigest messageDigest) {
        Object objG;
        b96 b96Var = this.b;
        synchronized (b96Var) {
            o72 o72Var = (o72) b96Var.d;
            j83 j83VarE1 = (j83) ((ArrayDeque) o72Var.S).poll();
            if (j83VarE1 == null) {
                j83VarE1 = o72Var.e1();
            }
            n72 n72Var = (n72) j83VarE1;
            n72Var.b = 8;
            n72Var.c = byte[].class;
            objG = b96Var.g(n72Var, byte[].class);
        }
        byte[] bArr = (byte[]) objG;
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        rj4 rj4Var = this.i;
        if (rj4Var != null) {
            rj4Var.b(messageDigest);
        }
        this.h.b(messageDigest);
        u00 u00Var = j;
        Class cls = this.g;
        byte[] bytes = (byte[]) u00Var.a(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(h02.a);
            u00Var.f(cls, bytes);
        }
        messageDigest.update(bytes);
        this.b.i(bArr);
    }

    @Override // defpackage.h02
    public final boolean equals(Object obj) {
        if (obj instanceof cl3) {
            cl3 cl3Var = (cl3) obj;
            if (this.f == cl3Var.f && this.e == cl3Var.e && jw4.a(this.i, cl3Var.i) && this.g.equals(cl3Var.g) && this.c.equals(cl3Var.c) && this.d.equals(cl3Var.d) && this.h.equals(cl3Var.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.h02
    public final int hashCode() {
        int iHashCode = ((((this.d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.e) * 31) + this.f;
        rj4 rj4Var = this.i;
        if (rj4Var != null) {
            iHashCode = (iHashCode * 31) + rj4Var.hashCode();
        }
        return this.h.b.hashCode() + ((this.g.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
