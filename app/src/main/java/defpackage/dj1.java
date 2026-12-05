package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dj1 extends wj0 {
    public final jj a;

    public dj1(jj jjVar) {
        this.a = jjVar;
    }

    public static dj1 a() {
        return new dj1(new jj());
    }

    @Override // defpackage.wj0
    public final xj0 requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, nm3 nm3Var) {
        gt4 gt4Var = gt4.get(type);
        jj jjVar = this.a;
        return new ej1(jjVar, jjVar.f(gt4Var));
    }

    @Override // defpackage.wj0
    public final xj0 responseBodyConverter(Type type, Annotation[] annotationArr, nm3 nm3Var) {
        gt4 gt4Var = gt4.get(type);
        jj jjVar = this.a;
        return new b11(jjVar, jjVar.f(gt4Var));
    }
}
