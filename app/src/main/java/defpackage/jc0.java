package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jc0 extends v66 {
    public static void A() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static mv1 t(Collection collection) {
        xv1.f(collection, "<this>");
        return new mv1(0, collection.size() - 1, 1);
    }

    public static int u(List list) {
        xv1.f(list, "<this>");
        return list.size() - 1;
    }

    public static List v(Object... objArr) {
        xv1.f(objArr, "elements");
        return objArr.length > 0 ? yg.n(objArr) : j21.R;
    }

    public static List w(Object obj) {
        return obj != null ? v66.p(obj) : j21.R;
    }

    public static ArrayList x(Object... objArr) {
        xv1.f(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new jg(objArr, true));
    }

    public static final List y(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : v66.p(list.get(0));
        }
        return j21.R;
    }

    public static void z() {
        throw new ArithmeticException("Count overflow has happened.");
    }
}
