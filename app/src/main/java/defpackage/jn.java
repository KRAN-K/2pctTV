package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jn {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(jn.class, "notCompletedCount$volatile");
    public final at0[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public jn(at0[] at0VarArr) {
        this.a = at0VarArr;
        this.notCompletedCount$volatile = at0VarArr.length;
    }
}
