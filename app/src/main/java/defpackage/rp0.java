package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rp0 extends nz {
    public final Executor a;

    public rp0(Executor executor) {
        this.a = executor;
    }

    @Override // defpackage.nz
    public final oz a(Type type, Annotation[] annotationArr) {
        if (k06.e(type) != mz.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new k65(6, k06.d(0, (ParameterizedType) type), k06.i(annotationArr, rw3.class) ? null : this.a, false);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
