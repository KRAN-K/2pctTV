package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.on2;
import defpackage.pn2;
import defpackage.xv1;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int R;
    public final LinkedHashMap S = new LinkedHashMap();
    public final pn2 T = new pn2(this);
    public final on2 U = new on2(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        xv1.f(intent, "intent");
        return this.U;
    }
}
