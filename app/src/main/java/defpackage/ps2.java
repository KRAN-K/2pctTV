package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ps2 implements Handler.Callback, ServiceConnection {
    public final Context R;
    public final Handler S;
    public final HashMap T = new HashMap();
    public HashSet U = new HashSet();

    public ps2(Context context) {
        this.R = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.S = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(os2 os2Var) {
        boolean z;
        ArrayDeque arrayDeque = os2Var.d;
        ComponentName componentName = os2Var.a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
            arrayDeque.size();
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (os2Var.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.R;
            boolean zBindService = context.bindService(component, this, 33);
            os2Var.b = zBindService;
            if (zBindService) {
                os2Var.e = 0;
            } else {
                Objects.toString(componentName);
                context.unbindService(this);
            }
            z = os2Var.b;
        }
        if (!z || os2Var.c == null) {
            b(os2Var);
            return;
        }
        while (true) {
            ms2 ms2Var = (ms2) arrayDeque.peek();
            if (ms2Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    ms2Var.toString();
                }
                ms2Var.a(os2Var.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Objects.toString(componentName);
                }
            } catch (RemoteException unused2) {
                Objects.toString(componentName);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(os2Var);
    }

    public final void b(os2 os2Var) {
        ComponentName componentName = os2Var.a;
        ArrayDeque arrayDeque = os2Var.d;
        Handler handler = this.S;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = os2Var.e;
        int i2 = i + 1;
        os2Var.e = i2;
        if (i2 <= 6) {
            Log.isLoggable("NotifManCompat", 3);
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << i) * 1000);
        } else {
            arrayDeque.size();
            Objects.toString(componentName);
            arrayDeque.clear();
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        yq1 yq1Var = null;
        if (i == 0) {
            ms2 ms2Var = (ms2) message.obj;
            String string = Settings.Secure.getString(this.R.getContentResolver(), "enabled_notification_listeners");
            synchronized (qs2.c) {
                if (string != null) {
                    try {
                        if (!string.equals(qs2.d)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            qs2.e = hashSet2;
                            qs2.d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = qs2.e;
            }
            if (!hashSet.equals(this.U)) {
                this.U = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.R.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            componentName.toString();
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet3) {
                    if (!this.T.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(componentName2);
                        }
                        this.T.put(componentName2, new os2(componentName2));
                    }
                }
                Iterator it = this.T.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(entry.getKey());
                        }
                        os2 os2Var = (os2) entry.getValue();
                        if (os2Var.b) {
                            this.R.unbindService(this);
                            os2Var.b = false;
                        }
                        os2Var.c = null;
                        it.remove();
                    }
                }
            }
            for (os2 os2Var2 : this.T.values()) {
                os2Var2.d.add(ms2Var);
                a(os2Var2);
            }
        } else if (i == 1) {
            ns2 ns2Var = (ns2) message.obj;
            ComponentName componentName3 = ns2Var.a;
            IBinder iBinder = ns2Var.b;
            os2 os2Var3 = (os2) this.T.get(componentName3);
            if (os2Var3 != null) {
                int i2 = xq1.e;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(yq1.c);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof yq1)) {
                        wq1 wq1Var = new wq1();
                        wq1Var.e = iBinder;
                        yq1Var = wq1Var;
                    } else {
                        yq1Var = (yq1) iInterfaceQueryLocalInterface;
                    }
                }
                os2Var3.c = yq1Var;
                os2Var3.e = 0;
                a(os2Var3);
                return true;
            }
        } else if (i == 2) {
            os2 os2Var4 = (os2) this.T.get((ComponentName) message.obj);
            if (os2Var4 != null) {
                if (os2Var4.b) {
                    this.R.unbindService(this);
                    os2Var4.b = false;
                }
                os2Var4.c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            os2 os2Var5 = (os2) this.T.get((ComponentName) message.obj);
            if (os2Var5 != null) {
                a(os2Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.S.obtainMessage(1, new ns2(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.S.obtainMessage(2, componentName).sendToTarget();
    }
}
