package defpackage;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ky1 {
    public abstract ky1 d();

    public boolean e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final ux1 g() {
        if (this instanceof ux1) {
            return (ux1) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public final bz1 h() {
        if (this instanceof bz1) {
            return (bz1) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public final hz1 i() {
        if (this instanceof hz1) {
            return (hz1) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public long j() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number k() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String l() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            tz1 tz1Var = new tz1(stringWriter);
            tz1Var.V = true;
            aj1 aj1Var = et4.z;
            aj1Var.getClass();
            aj1Var.write(tz1Var, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
