package defpackage;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hz1 extends ky1 {
    public final Serializable R;

    public hz1(Boolean bool) {
        Objects.requireNonNull(bool);
        this.R = bool;
    }

    public static boolean m(hz1 hz1Var) {
        Serializable serializable = hz1Var.R;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // defpackage.ky1
    public final boolean e() {
        Serializable serializable = this.R;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(l());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hz1.class != obj.getClass()) {
            return false;
        }
        hz1 hz1Var = (hz1) obj;
        Serializable serializable = hz1Var.R;
        Serializable serializable2 = this.R;
        if (serializable2 == null) {
            return serializable == null;
        }
        if (m(this) && m(hz1Var)) {
            return k().longValue() == hz1Var.k().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        double dDoubleValue = k().doubleValue();
        double dDoubleValue2 = hz1Var.k().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    @Override // defpackage.ky1
    public final double f() {
        return this.R instanceof Number ? k().doubleValue() : Double.parseDouble(l());
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Serializable serializable = this.R;
        if (serializable == null) {
            return 31;
        }
        if (m(this)) {
            jDoubleToLongBits = k().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(k().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @Override // defpackage.ky1
    public final long j() {
        return this.R instanceof Number ? k().longValue() : Long.parseLong(l());
    }

    @Override // defpackage.ky1
    public final Number k() {
        Serializable serializable = this.R;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new w12((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    @Override // defpackage.ky1
    public final String l() {
        Serializable serializable = this.R;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return k().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public hz1(Number number) {
        Objects.requireNonNull(number);
        this.R = number;
    }

    public hz1(String str) {
        Objects.requireNonNull(str);
        this.R = str;
    }

    @Override // defpackage.ky1
    public final ky1 d() {
        return this;
    }
}
