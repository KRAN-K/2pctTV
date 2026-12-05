package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.KeyEvent;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Set;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class td extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ td(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        KeyEvent keyEvent;
        int i = 3;
        int i2 = 2;
        switch (this.a) {
            case 0:
                ((ud) this.b).h();
                return;
            case 1:
                if (isInitialStickyBroadcast()) {
                    return;
                }
                jj jjVar = (jj) this.b;
                jjVar.h(fj.c(context, intent, (ui) jjVar.k, (kj) jjVar.j));
                return;
            case 2:
                xv1.f(context, "context");
                xv1.f(intent, "intent");
                ot otVar = (ot) this.b;
                switch (otVar.g) {
                    case 0:
                        String action = intent.getAction();
                        if (action == null) {
                            return;
                        }
                        z62 z62VarD = z62.d();
                        String str = pt.a;
                        z62VarD.getClass();
                        switch (action) {
                            case "android.intent.action.ACTION_POWER_DISCONNECTED":
                                otVar.b(Boolean.FALSE);
                                return;
                            case "android.os.action.DISCHARGING":
                                otVar.b(Boolean.FALSE);
                                return;
                            case "android.os.action.CHARGING":
                                otVar.b(Boolean.TRUE);
                                return;
                            case "android.intent.action.ACTION_POWER_CONNECTED":
                                otVar.b(Boolean.TRUE);
                                return;
                            default:
                                return;
                        }
                    case 1:
                        if (intent.getAction() == null) {
                            return;
                        }
                        z62 z62VarD2 = z62.d();
                        String str2 = qt.a;
                        intent.getAction();
                        z62VarD2.getClass();
                        String action2 = intent.getAction();
                        if (action2 != null) {
                            int iHashCode = action2.hashCode();
                            if (iHashCode == -1980154005) {
                                if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                    otVar.b(Boolean.TRUE);
                                    return;
                                }
                                return;
                            } else {
                                if (iHashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                    otVar.b(Boolean.FALSE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    default:
                        if (intent.getAction() == null) {
                            return;
                        }
                        z62 z62VarD3 = z62.d();
                        int i3 = p04.a;
                        intent.getAction();
                        z62VarD3.getClass();
                        String action3 = intent.getAction();
                        if (action3 != null) {
                            int iHashCode2 = action3.hashCode();
                            if (iHashCode2 == -1181163412) {
                                if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                    otVar.b(Boolean.FALSE);
                                    return;
                                }
                                return;
                            } else {
                                if (iHashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                    otVar.b(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                }
            case 3:
                ClipBoxApplication clipBoxApplication = (ClipBoxApplication) this.b;
                ClipBoxApplication clipBoxApplication2 = ClipBoxApplication.Z;
                Thread thread = new Thread(new uf(clipBoxApplication, i2));
                thread.setDaemon(true);
                thread.start();
                return;
            case 4:
                sp0 sp0Var = (sp0) this.b;
                boolean z2 = sp0Var.T;
                sp0Var.T = sp0.k(context);
                if (z2 != ((sp0) this.b).T) {
                    Log.isLoggable("ConnectivityMonitor", 3);
                    sp0 sp0Var2 = (sp0) this.b;
                    boolean z3 = sp0Var2.T;
                    sp5 sp5Var = sp0Var2.S;
                    if (!z3) {
                        sp5Var.getClass();
                        return;
                    }
                    synchronized (((nk3) sp5Var.S)) {
                        ea eaVar = (ea) sp5Var.R;
                        ArrayList arrayListD = jw4.d((Set) eaVar.T);
                        int size = arrayListD.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayListD.get(i4);
                            i4++;
                            aw3 aw3Var = (aw3) ((ek3) obj);
                            if (!aw3Var.e()) {
                                synchronized (aw3Var.b) {
                                    z = aw3Var.w == 6;
                                    break;
                                }
                                if (!z) {
                                    aw3Var.c();
                                    if (eaVar.S) {
                                        ((ArrayList) eaVar.U).add(aw3Var);
                                    } else {
                                        aw3Var.a();
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                if (lw4.a(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
                    Uri data = intent.getData();
                    if (lw4.a(data, data) && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                        ((sb2) ((uh2) this.b).l.b.S).a.dispatchMediaButtonEvent(keyEvent);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                pq2 pq2Var = (pq2) this.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    i = 0;
                } else {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            i = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i = 4;
                                        break;
                                    case 13:
                                        i = 5;
                                        break;
                                    case 16:
                                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                                    default:
                                        i = 6;
                                        break;
                                    case 18:
                                        i = 2;
                                        break;
                                    case 20:
                                        if (lw4.a >= 29) {
                                            i = 0;
                                        } else {
                                            i = 9;
                                        }
                                        break;
                                }
                            } else if (type == 1) {
                                i = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i = 4;
                                        break;
                                    case 13:
                                        i = 5;
                                        break;
                                    case 16:
                                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                                    default:
                                        i = 6;
                                        break;
                                    case 18:
                                        i = 2;
                                        break;
                                    case 20:
                                        if (lw4.a >= 29) {
                                            i = 0;
                                        } else {
                                            i = 9;
                                        }
                                        break;
                                }
                            } else if (type != 6) {
                                i = type != 9 ? 8 : 7;
                            } else {
                                i = 5;
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (lw4.a < 31 || i != 5) {
                    pq2.b(i, pq2Var);
                    return;
                }
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    telephonyManager.getClass();
                    oq2 oq2Var = new oq2(pq2Var);
                    telephonyManager.registerTelephonyCallback(context.getMainExecutor(), oq2Var);
                    telephonyManager.unregisterTelephonyCallback(oq2Var);
                    return;
                } catch (RuntimeException unused2) {
                    pq2.b(5, pq2Var);
                    return;
                }
            case 7:
                ((pr0) this.b).e();
                return;
            default:
                ((nn5) this.b).c();
                return;
        }
    }
}
