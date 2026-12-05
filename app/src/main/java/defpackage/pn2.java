package defpackage;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pn2 extends RemoteCallbackList {
    public final /* synthetic */ MultiInstanceInvalidationService a;

    public pn2(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        xv1.f((uq1) iInterface, "callback");
        xv1.f(obj, "cookie");
        this.a.S.remove((Integer) obj);
    }
}
