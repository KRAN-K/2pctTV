package defpackage;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ek6 extends ThreadLocal {
    public final /* synthetic */ pq2 a;

    public ek6(pq2 pq2Var) {
        this.a = pq2Var;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        pq2 pq2Var = this.a;
        try {
            Mac mac = (Mac) zj6.f.a((String) pq2Var.T);
            mac.init((SecretKeySpec) pq2Var.U);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
