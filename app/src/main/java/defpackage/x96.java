package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x96 {
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;

    public /* synthetic */ x96(i65 i65Var) {
        this.a = new HashMap((HashMap) i65Var.a);
        this.b = new HashMap((HashMap) i65Var.b);
        this.c = new HashMap((HashMap) i65Var.c);
        this.d = new HashMap((HashMap) i65Var.d);
    }

    public final da6 a(b96 b96Var) {
        ka6 ka6Var;
        k96 k96Var = new k96(b96.class, (ik6) b96Var.d);
        HashMap map = this.b;
        if (!map.containsKey(k96Var)) {
            throw new GeneralSecurityException(cd2.p("No Key Parser for requested key type ", k96Var.toString(), " available"));
        }
        ((z66) map.get(k96Var)).getClass();
        s86 s86Var = va6.a;
        if (!((String) b96Var.c).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
        try {
            yc6 yc6VarO = yc6.o((va5) b96Var.e, bb5.a());
            if (yc6VarO.m() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            hd6 hd6VarP = yc6VarO.p();
            int i = b96Var.b;
            int iM = hd6VarP.m();
            int i2 = i - 2;
            ka6 ka6Var2 = ka6.W;
            if (i2 == 1) {
                ka6Var = ka6.T;
            } else if (i2 == 2) {
                ka6Var = ka6.V;
            } else if (i2 == 3) {
                ka6Var = ka6Var2;
            } else {
                if (i2 != 4) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + q06.d(i));
                }
                ka6Var = ka6.U;
            }
            if (iM < 10 || iM > 16) {
                throw new GeneralSecurityException(cd2.l(iM, "Invalid tag size for AesCmacParameters: "));
            }
            ma6 ma6Var = new ma6(iM, ka6Var);
            ik6 ik6VarA = ik6.a(yc6VarO.q().j());
            Integer num = (Integer) b96Var.f;
            if (ik6VarA.a.length != 32) {
                throw new GeneralSecurityException("Invalid key size");
            }
            ka6 ka6Var3 = ma6Var.g;
            if (ka6Var3 != ka6Var2 && num == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with format with ID requirement");
            }
            if (ka6Var3 == ka6Var2 && num != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with format without ID requirement");
            }
            return new da6(ma6Var);
        } catch (IllegalArgumentException | tb5 unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }
}
