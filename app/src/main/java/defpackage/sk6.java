package defpackage;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sk6 extends kk6 {
    public final Serializable R;

    public sk6(Boolean bool) {
        this.R = bool;
    }

    public static boolean h(sk6 sk6Var) {
        Serializable serializable = sk6Var.R;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // defpackage.kk6
    public final int d() {
        return this.R instanceof Number ? g().intValue() : Integer.parseInt(e());
    }

    @Override // defpackage.kk6
    public final String e() {
        Serializable serializable = this.R;
        if (serializable instanceof Number) {
            return g().toString();
        }
        return serializable instanceof Boolean ? ((Boolean) serializable).toString() : (String) serializable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sk6.class != obj.getClass()) {
            return false;
        }
        sk6 sk6Var = (sk6) obj;
        Serializable serializable = sk6Var.R;
        if (h(this) && h(sk6Var)) {
            return g().longValue() == sk6Var.g().longValue();
        }
        Serializable serializable2 = this.R;
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        double dDoubleValue = g().doubleValue();
        double dDoubleValue2 = sk6Var.g().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public final Number g() {
        Serializable serializable = this.R;
        return serializable instanceof String ? new tk6((String) serializable) : (Number) serializable;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        if (h(this)) {
            jDoubleToLongBits = g().longValue();
        } else {
            Serializable serializable = this.R;
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(g().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public sk6(String str) {
        str.getClass();
        this.R = str;
    }

    public sk6(tk6 tk6Var) {
        this.R = tk6Var;
    }
}
