package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class tr {
    public static final int CONNECT_STATE_CONNECTED = 4;
    public static final int CONNECT_STATE_DISCONNECTED = 1;
    public static final int CONNECT_STATE_DISCONNECTING = 5;
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final String KEY_PENDING_INTENT = "pendingIntent";
    private volatile String zzA;
    private yg0 zzB;
    private boolean zzC;
    private volatile gz5 zzD;
    mh6 zza;
    final Handler zzb;
    protected rr zzc;
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final bi1 zzn;
    private final gi1 zzo;
    private final Object zzp;
    private final Object zzq;
    private iq1 zzr;
    private IInterface zzs;
    private final ArrayList zzt;
    private jn5 zzu;
    private int zzv;
    private final pr zzw;
    private final qr zzx;
    private final int zzy;
    private final String zzz;
    private static final g91[] zze = new g91[0];
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};

    /* JADX WARN: Illegal instructions before constructor call */
    public tr(Context context, Looper looper, pr prVar, qr qrVar) {
        wd6 wd6VarA = bi1.a(context);
        gi1 gi1Var = gi1.b;
        k26.h(prVar);
        k26.h(qrVar);
        this(context, looper, wd6VarA, gi1Var, 116, prVar, qrVar, null);
    }

    public static void zzj(tr trVar, gz5 gz5Var) {
        trVar.zzD = gz5Var;
        if (trVar.usesClientTelemetry()) {
            eh0 eh0Var = gz5Var.U;
            hn3 hn3VarU = hn3.u();
            in3 in3Var = eh0Var == null ? null : eh0Var.R;
            synchronized (hn3VarU) {
                try {
                    if (in3Var == null) {
                        hn3VarU.S = hn3.U;
                        return;
                    }
                    in3 in3Var2 = (in3) hn3VarU.S;
                    if (in3Var2 == null || in3Var2.R < in3Var.R) {
                        hn3VarU.S = in3Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ void zzk(tr trVar, int i) {
        int i2;
        int i3;
        synchronized (trVar.zzp) {
            i2 = trVar.zzv;
        }
        if (i2 == 3) {
            trVar.zzC = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = trVar.zzb;
        handler.sendMessage(handler.obtainMessage(i3, trVar.zzd.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean zzn(tr trVar, int i, int i2, IInterface iInterface) {
        synchronized (trVar.zzp) {
            try {
                if (trVar.zzv != i) {
                    return false;
                }
                trVar.a(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean zzo(tr trVar) {
        if (trVar.zzC || TextUtils.isEmpty(trVar.getServiceDescriptor()) || TextUtils.isEmpty(trVar.getLocalStartServiceAction())) {
            return false;
        }
        try {
            Class.forName(trVar.getServiceDescriptor());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final void a(int i, IInterface iInterface) {
        mh6 mh6Var;
        if ((i == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.zzp) {
            try {
                this.zzv = i;
                this.zzs = iInterface;
                if (i == 1) {
                    jn5 jn5Var = this.zzu;
                    if (jn5Var != null) {
                        bi1 bi1Var = this.zzn;
                        String str = this.zza.a;
                        k26.h(str);
                        String str2 = this.zza.b;
                        zze();
                        bi1Var.b(str, str2, jn5Var, this.zza.c);
                        this.zzu = null;
                    }
                } else if (i == 2 || i == 3) {
                    jn5 jn5Var2 = this.zzu;
                    if (jn5Var2 != null && (mh6Var = this.zza) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + mh6Var.a + " on " + mh6Var.b);
                        bi1 bi1Var2 = this.zzn;
                        String str3 = this.zza.a;
                        k26.h(str3);
                        String str4 = this.zza.b;
                        zze();
                        bi1Var2.b(str3, str4, jn5Var2, this.zza.c);
                        this.zzd.incrementAndGet();
                    }
                    jn5 jn5Var3 = new jn5(this, this.zzd.get());
                    this.zzu = jn5Var3;
                    mh6 mh6Var2 = (this.zzv != 3 || getLocalStartServiceAction() == null) ? new mh6(getStartServicePackage(), getStartServiceAction(), getUseDynamicLookup()) : new mh6(getContext().getPackageName(), getLocalStartServiceAction(), false);
                    this.zza = mh6Var2;
                    if (mh6Var2.c && getMinApkVersion() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.a)));
                    }
                    bi1 bi1Var3 = this.zzn;
                    String str5 = this.zza.a;
                    k26.h(str5);
                    if (!bi1Var3.c(new r56(str5, this.zza.b, this.zza.c), jn5Var3, zze(), getBindServiceExecutor())) {
                        String str6 = this.zza.a;
                        zzl(16, null, this.zzd.get());
                    }
                } else if (i == 4) {
                    k26.h(iInterface);
                    onConnectedLocked(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void checkAvailabilityAndConnect() {
        int iC = this.zzo.c(this.zzl, getMinApkVersion());
        if (iC == 0) {
            connect(new m35(this, 10));
        } else {
            a(1, null);
            triggerNotAvailable(new m35(this, 10), iC, null);
        }
    }

    public final void checkConnected() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void connect(rr rrVar) {
        k26.i(rrVar, "Connection progress callbacks cannot be null.");
        this.zzc = rrVar;
        a(2, null);
    }

    public abstract IInterface createServiceInterface(IBinder iBinder);

    public void disconnect() {
        this.zzd.incrementAndGet();
        synchronized (this.zzt) {
            try {
                int size = this.zzt.size();
                for (int i = 0; i < size; i++) {
                    aa5 aa5Var = (aa5) this.zzt.get(i);
                    synchronized (aa5Var) {
                        aa5Var.a = null;
                    }
                }
                this.zzt.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.zzq) {
            this.zzr = null;
        }
        a(1, null);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        IInterface iInterface;
        iq1 iq1Var;
        synchronized (this.zzp) {
            i = this.zzv;
            iInterface = this.zzs;
        }
        synchronized (this.zzq) {
            iq1Var = this.zzr;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i == 4) {
            printWriter.print("CONNECTED");
        } else if (i != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) getServiceDescriptor()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (iq1Var == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(((ib5) iq1Var).asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzh > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.zzh;
            printWriterAppend.println(j + " " + simpleDateFormat.format(new Date(j)));
        }
        if (this.zzg > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i2 = this.zzf;
            if (i2 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i2 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i2 != 3) {
                printWriter.append((CharSequence) String.valueOf(i2));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.zzg;
            printWriterAppend2.println(j2 + " " + simpleDateFormat.format(new Date(j2)));
        }
        if (this.zzj > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) a76.b(this.zzi));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j3 = this.zzj;
            printWriterAppend3.println(j3 + " " + simpleDateFormat.format(new Date(j3)));
        }
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public Account getAccount() {
        return null;
    }

    public g91[] getApiFeatures() {
        return zze;
    }

    public final g91[] getAvailableFeatures() {
        gz5 gz5Var = this.zzD;
        if (gz5Var == null) {
            return null;
        }
        return gz5Var.S;
    }

    public Executor getBindServiceExecutor() {
        return null;
    }

    public Bundle getConnectionHint() {
        return null;
    }

    public final Context getContext() {
        return this.zzl;
    }

    public String getEndpointPackageName() {
        mh6 mh6Var;
        if (!isConnected() || (mh6Var = this.zza) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return mh6Var.b;
    }

    public int getGCoreServiceId() {
        return this.zzy;
    }

    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    public final Looper getLooper() {
        return this.zzm;
    }

    public int getMinApkVersion() {
        return gi1.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void getRemoteService(gq1 gq1Var, Set<Scope> set) {
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        String str = this.zzA;
        int i = gi1.a;
        Scope[] scopeArr = ch1.f0;
        Bundle bundle = new Bundle();
        int i2 = this.zzy;
        g91[] g91VarArr = ch1.g0;
        ch1 ch1Var = new ch1(6, i2, i, null, null, scopeArr, bundle, null, g91VarArr, g91VarArr, true, 0, false, str);
        ch1Var.U = this.zzl.getPackageName();
        ch1Var.X = getServiceRequestExtraArgs;
        if (set != null) {
            ch1Var.W = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            Account account = getAccount();
            if (account == null) {
                account = new Account(DEFAULT_ACCOUNT, "com.google");
            }
            ch1Var.Y = account;
            if (gq1Var != 0) {
                ch1Var.V = ((b85) gq1Var).f;
            }
        } else if (requiresAccount()) {
            ch1Var.Y = getAccount();
        }
        ch1Var.Z = zze;
        ch1Var.a0 = getApiFeatures();
        if (usesClientTelemetry()) {
            ch1Var.d0 = true;
        }
        try {
            try {
                synchronized (this.zzq) {
                    try {
                        iq1 iq1Var = this.zzr;
                        if (iq1Var != null) {
                            ((ib5) iq1Var).m0(new xk5(this, this.zzd.get()), ch1Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                onPostInitHandler(8, null, null, this.zzd.get());
            }
        } catch (DeadObjectException unused2) {
            triggerConnectionSuspended(3);
        } catch (SecurityException e) {
            throw e;
        }
    }

    public Set<Scope> getScopes() {
        return Collections.EMPTY_SET;
    }

    public final IInterface getService() throws DeadObjectException {
        IInterface iInterface;
        synchronized (this.zzp) {
            try {
                if (this.zzv == 5) {
                    throw new DeadObjectException();
                }
                checkConnected();
                iInterface = this.zzs;
                k26.i(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public IBinder getServiceBrokerBinder() {
        synchronized (this.zzq) {
            try {
                iq1 iq1Var = this.zzr;
                if (iq1Var == null) {
                    return null;
                }
                return ((ib5) iq1Var).asBinder();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract String getServiceDescriptor();

    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public abstract String getStartServiceAction();

    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public eh0 getTelemetryConfiguration() {
        gz5 gz5Var = this.zzD;
        if (gz5Var == null) {
            return null;
        }
        return gz5Var.U;
    }

    public boolean getUseDynamicLookup() {
        return getMinApkVersion() >= 211700000;
    }

    public boolean hasConnectionInfo() {
        return this.zzD != null;
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.zzp) {
            z = this.zzv == 4;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.zzp) {
            int i = this.zzv;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public void onConnectedLocked(IInterface iInterface) {
        this.zzh = System.currentTimeMillis();
    }

    public void onConnectionFailed(yg0 yg0Var) {
        this.zzi = yg0Var.S;
        this.zzj = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int i) {
        this.zzf = i;
        this.zzg = System.currentTimeMillis();
    }

    public void onPostInitHandler(int i, IBinder iBinder, Bundle bundle, int i2) {
        this.zzb.sendMessage(this.zzb.obtainMessage(1, i2, -1, new qp5(this, i, iBinder, bundle)));
    }

    public void onUserSignOut(sr srVar) {
        j85 j85Var = (j85) srVar;
        ((k85) j85Var.S).q.d0.post(new ii4(j85Var, 5));
    }

    public boolean providesSignIn() {
        return false;
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionTag(String str) {
        this.zzA = str;
    }

    public void triggerConnectionSuspended(int i) {
        this.zzb.sendMessage(this.zzb.obtainMessage(6, this.zzd.get(), i));
    }

    public void triggerNotAvailable(rr rrVar, int i, PendingIntent pendingIntent) {
        k26.i(rrVar, "Connection progress callbacks cannot be null.");
        this.zzc = rrVar;
        this.zzb.sendMessage(this.zzb.obtainMessage(3, this.zzd.get(), i, pendingIntent));
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    public final String zze() {
        String str = this.zzz;
        return str == null ? this.zzl.getClass().getName() : str;
    }

    public final void zzl(int i, Bundle bundle, int i2) {
        this.zzb.sendMessage(this.zzb.obtainMessage(7, i2, -1, new es5(this, i)));
    }

    public tr(Context context, Looper looper, wd6 wd6Var, gi1 gi1Var, int i, pr prVar, qr qrVar, String str) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzB = null;
        this.zzC = false;
        this.zzD = null;
        this.zzd = new AtomicInteger(0);
        k26.i(context, "Context must not be null");
        this.zzl = context;
        k26.i(looper, "Looper must not be null");
        this.zzm = looper;
        k26.i(wd6Var, "Supervisor must not be null");
        this.zzn = wd6Var;
        k26.i(gi1Var, "API availability must not be null");
        this.zzo = gi1Var;
        this.zzb = new gg5(this, looper);
        this.zzy = i;
        this.zzw = prVar;
        this.zzx = qrVar;
        this.zzz = str;
    }

    public void disconnect(String str) {
        this.zzk = str;
        disconnect();
    }
}
