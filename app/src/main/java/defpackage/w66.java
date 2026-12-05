package defpackage;

import java.nio.ByteBuffer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class w66 {
    public static Stream c(final e51 e51Var, final c11 c11Var) {
        e51Var.c();
        c11Var.getClass();
        return u06.b(c11Var, c11.class).filter(new Predicate() { // from class: t41
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return e51Var.b(c11Var, (c11) obj);
            }
        });
    }

    public zk2 a(cl2 cl2Var) {
        ByteBuffer byteBuffer = cl2Var.V;
        byteBuffer.getClass();
        r26.c(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(cl2Var, byteBuffer);
    }

    public abstract zk2 b(cl2 cl2Var, ByteBuffer byteBuffer);
}
