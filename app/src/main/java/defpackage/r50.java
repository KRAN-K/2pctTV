package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r50 extends sj0 {
    public vw0 R;
    public /* synthetic */ Object S;
    public int T;

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.S = obj;
        this.T |= Integer.MIN_VALUE;
        ConcurrentHashMap concurrentHashMap = u50.a;
        return u50.c(null, null, this);
    }
}
