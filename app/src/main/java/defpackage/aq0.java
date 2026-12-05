package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class aq0 extends Handler {
    public final /* synthetic */ int a = 0;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq0(cq0 cq0Var, Looper looper) {
        super(looper);
        this.c = cq0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object objN;
        switch (this.a) {
            case 0:
                bq0 bq0Var = (bq0) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        objN = ((cq0) this.c).k.n((o61) bq0Var.c);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        cq0 cq0Var = (cq0) this.c;
                        objN = cq0Var.k.l(cq0Var.l, (n61) bq0Var.c);
                    }
                } catch (ec2 e) {
                    bq0 bq0Var2 = (bq0) message.obj;
                    if (bq0Var2.b) {
                        int i2 = bq0Var2.d + 1;
                        bq0Var2.d = i2;
                        if (i2 <= ((cq0) this.c).i.m(3)) {
                            SystemClock.elapsedRealtime();
                            SystemClock.elapsedRealtime();
                            long j = ((cq0) this.c).i.j(new jf4(e.getCause() instanceof IOException ? (IOException) e.getCause() : new am0(e.getCause()), bq0Var2.d, 7));
                            if (j != -9223372036854775807L) {
                                synchronized (this) {
                                    try {
                                        if (!this.b) {
                                            sendMessageDelayed(Message.obtain(message), j);
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }
                    }
                    objN = e;
                } catch (Exception e2) {
                    qi5.h("Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    objN = e2;
                }
                q52 q52Var = ((cq0) this.c).i;
                long j2 = bq0Var.a;
                q52Var.getClass();
                synchronized (this) {
                    try {
                        if (!this.b) {
                            ((cq0) this.c).n.obtainMessage(message.what, Pair.create(bq0Var.c, objN)).sendToTarget();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                ke2 ke2Var = (ke2) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            ah2.H(message.getData());
                            return;
                        case 2:
                            ke2Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            ke2Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            ah2.H((Bundle) message.obj);
                            return;
                        case 8:
                            ke2Var.d();
                            return;
                        case 9:
                            ((Integer) message.obj).getClass();
                            return;
                        case 10:
                        default:
                            return;
                        case 11:
                            ((Boolean) message.obj).getClass();
                            return;
                        case 12:
                            ((Integer) message.obj).getClass();
                            return;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq0(ke2 ke2Var, Looper looper) {
        super(looper);
        this.c = ke2Var;
        this.b = false;
    }
}
