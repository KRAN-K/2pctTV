package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.ads.interactivemedia.v3.impl.data.zzck;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jh1 implements Handler.Callback {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ jh1(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.R) {
            case 0:
                kh1 kh1Var = (kh1) this.S;
                int i = message.what;
                if (i == 1) {
                    kh1Var.b((hh1) message.obj);
                    return true;
                }
                if (i == 2) {
                    kh1Var.d.k((hh1) message.obj);
                }
                return false;
            case 1:
                if (message.what != 0) {
                    return false;
                }
                r74 r74Var = (r74) this.S;
                dx3 dx3Var = (dx3) message.obj;
                synchronized (r74Var.S) {
                    if (((dx3) r74Var.U) == dx3Var || ((dx3) r74Var.V) == dx3Var) {
                        r74Var.B(dx3Var, 2);
                    }
                    break;
                }
                return true;
            default:
                int i2 = message.what;
                if (i2 != 0) {
                    if (i2 != 1) {
                        return false;
                    }
                    synchronized (((wd6) this.S).d) {
                        try {
                            r56 r56Var = (r56) message.obj;
                            o76 o76Var = (o76) ((wd6) this.S).d.get(r56Var);
                            if (o76Var != null && o76Var.S == 3) {
                                Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(r56Var)), new Exception());
                                ComponentName componentName = o76Var.W;
                                if (componentName == null) {
                                    r56Var.getClass();
                                    componentName = null;
                                }
                                if (componentName == null) {
                                    String str = r56Var.b;
                                    k26.h(str);
                                    componentName = new ComponentName(str, zzck.UNKNOWN_CONTENT_TYPE);
                                }
                                o76Var.onServiceDisconnected(componentName);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                } else {
                    synchronized (((wd6) this.S).d) {
                        try {
                            r56 r56Var2 = (r56) message.obj;
                            o76 o76Var2 = (o76) ((wd6) this.S).d.get(r56Var2);
                            if (o76Var2 != null && o76Var2.R.isEmpty()) {
                                if (o76Var2.T) {
                                    o76Var2.X.f.removeMessages(1, o76Var2.V);
                                    wd6 wd6Var = o76Var2.X;
                                    wd6Var.g.b(wd6Var.e, o76Var2);
                                    o76Var2.T = false;
                                    o76Var2.S = 2;
                                }
                                ((wd6) this.S).d.remove(r56Var2);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return true;
        }
    }
}
