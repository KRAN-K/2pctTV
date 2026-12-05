package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class g32 extends Service implements d32 {
    public final ah2 R;

    public g32() {
        ah2 ah2Var = new ah2();
        ah2Var.R = new f32(this);
        ah2Var.S = new Handler(Looper.getMainLooper());
        this.R = ah2Var;
    }

    @Override // defpackage.d32
    public final f32 e() {
        return (f32) this.R.R;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        xv1.f(intent, "intent");
        ah2 ah2Var = this.R;
        ah2Var.getClass();
        ah2Var.O(q22.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        ah2 ah2Var = this.R;
        ah2Var.getClass();
        ah2Var.O(q22.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        ah2 ah2Var = this.R;
        ah2Var.getClass();
        ah2Var.O(q22.ON_STOP);
        ah2Var.O(q22.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        ah2 ah2Var = this.R;
        ah2Var.getClass();
        ah2Var.O(q22.ON_START);
        super.onStart(intent, i);
    }
}
