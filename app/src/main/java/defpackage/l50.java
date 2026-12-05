package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.clipbox.player.cast.CastOptionsProvider;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l50 {
    public static final a72 l = new a72("CastContext", null);
    public static final Object m = new Object();
    public static volatile l50 n;
    public final Context a;
    public final de5 b;
    public final ot3 c;
    public final za5 d;
    public final w50 e;
    public final n95 f;
    public final sc5 g;
    public final yf5 h;
    public final List i;
    public final th5 j;
    public final vd5 k;

    public l50(Context context, w50 w50Var, List list, zg5 zg5Var, n95 n95Var) {
        ue5 ue5Var;
        tf5 tf5Var;
        LinkProperties linkProperties;
        this.a = context;
        this.e = w50Var;
        this.f = n95Var;
        this.i = list;
        this.h = new yf5(context);
        this.j = zg5Var.j;
        if (TextUtils.isEmpty(w50Var.R)) {
            this.k = null;
        } else {
            this.k = new vd5(context, w50Var, zg5Var);
        }
        HashMap map = new HashMap();
        vd5 vd5Var = this.k;
        if (vd5Var != null) {
            map.put(vd5Var.b, vd5Var.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                vd5 vd5Var2 = (vd5) it.next();
                k26.i(vd5Var2, "Additional SessionProvider must not be null.");
                String str = vd5Var2.b;
                k26.e(str, "Category for SessionProvider must not be null or empty string.");
                k26.a("SessionProvider for category " + str + " already added", !map.containsKey(str));
                map.put(str, vd5Var2.c);
            }
        }
        w50Var.g0 = new x06(1);
        try {
            de5 de5VarA = jd5.a(context, w50Var, zg5Var, map);
            this.b = de5VarA;
            try {
                td5 td5Var = (td5) de5VarA;
                Parcel parcelB0 = td5Var.B0(6, td5Var.A0());
                IBinder strongBinder = parcelB0.readStrongBinder();
                if (strongBinder == null) {
                    ue5Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    ue5Var = iInterfaceQueryLocalInterface instanceof ue5 ? (ue5) iInterfaceQueryLocalInterface : new ue5(strongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", 2);
                }
                parcelB0.recycle();
                this.d = new za5(ue5Var);
                try {
                    td5 td5Var2 = (td5) de5VarA;
                    Parcel parcelB1 = td5Var2.B0(5, td5Var2.A0());
                    IBinder strongBinder2 = parcelB1.readStrongBinder();
                    if (strongBinder2 == null) {
                        tf5Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        tf5Var = iInterfaceQueryLocalInterface2 instanceof tf5 ? (tf5) iInterfaceQueryLocalInterface2 : new tf5(strongBinder2, "com.google.android.gms.cast.framework.ISessionManager", 2);
                    }
                    parcelB1.recycle();
                    ot3 ot3Var = new ot3(tf5Var, context);
                    this.c = ot3Var;
                    k26.e("PrecacheManager", "The log tag cannot be null or empty.");
                    TextUtils.isEmpty(null);
                    th5 th5Var = this.j;
                    if (th5Var != null) {
                        th5Var.f = ot3Var;
                        ui3 ui3Var = th5Var.c;
                        k26.h(ui3Var);
                        ui3Var.post(new jh5(th5Var, 1));
                    }
                    ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(3);
                    il5 il5Var = new il5(context, executorServiceNewFixedThreadPool instanceof qd6 ? (qd6) executorServiceNewFixedThreadPool : executorServiceNewFixedThreadPool instanceof ScheduledExecutorService ? new be6((ScheduledExecutorService) executorServiceNewFixedThreadPool) : new sd6(executorServiceNewFixedThreadPool));
                    k26.e("BaseNetUtils", "The log tag cannot be null or empty.");
                    TextUtils.isEmpty(null);
                    ConnectivityManager connectivityManager = il5Var.c;
                    il5.j.a("Start monitoring connectivity changes", new Object[0]);
                    if (!il5Var.f && connectivityManager != null && yf3.a(il5Var.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            il5Var.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), il5Var.b);
                        il5Var.f = true;
                    }
                    sc5 sc5Var = new sc5();
                    this.g = sc5Var;
                    try {
                        td5 td5Var3 = (td5) de5VarA;
                        Parcel parcelA0 = td5Var3.A0();
                        bj5.d(parcelA0, sc5Var);
                        td5Var3.C0(3, parcelA0);
                        sc5Var.g.add(this.h.a);
                        if (!Collections.unmodifiableList(w50Var.c0).isEmpty()) {
                            l.d("Setting Route Discovery for appIds: ".concat(String.valueOf(Collections.unmodifiableList(this.e.c0))), new Object[0]);
                            yf5 yf5Var = this.h;
                            List listUnmodifiableList = Collections.unmodifiableList(this.e.c0);
                            yf5Var.getClass();
                            yf5.f.a(t00.o("SetRouteDiscovery for ", listUnmodifiableList.size(), " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = listUnmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(pi5.b((String) it2.next()));
                            }
                            yf5.f.a("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(yf5Var.c.keySet())), new Object[0]);
                            HashMap map2 = new HashMap();
                            synchronized (yf5Var.c) {
                                try {
                                    for (String str2 : linkedHashSet) {
                                        sf5 sf5Var = (sf5) yf5Var.c.get(pi5.b(str2));
                                        if (sf5Var != null) {
                                            map2.put(str2, sf5Var);
                                        }
                                    }
                                    yf5Var.c.clear();
                                    yf5Var.c.putAll(map2);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            yf5.f.a("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(yf5Var.c.keySet())), new Object[0]);
                            synchronized (yf5Var.d) {
                                yf5Var.d.clear();
                                yf5Var.d.addAll(linkedHashSet);
                            }
                            yf5Var.m();
                        }
                        g94 g94VarD = n95Var.d(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"});
                        yb4 yb4Var = new yb4(this, 8);
                        pi6 pi6Var = (pi6) g94VarD;
                        pi6Var.getClass();
                        jw1 jw1Var = j94.a;
                        pi6Var.f(jw1Var, yb4Var);
                        cv cvVarA = h94.a();
                        cvVarA.d = new in5(n95Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, 1);
                        cvVarA.e = new g91[]{u06.d};
                        cvVarA.c = false;
                        cvVarA.b = 8427;
                        g94 g94VarDoRead = n95Var.doRead(cvVarA.a());
                        f34 f34Var = new f34(this, 15);
                        pi6 pi6Var2 = (pi6) g94VarDoRead;
                        pi6Var2.getClass();
                        pi6Var2.f(jw1Var, f34Var);
                    } catch (RemoteException e) {
                        throw new IllegalStateException("Failed to call addAppVisibilityListener", e);
                    }
                } catch (RemoteException e2) {
                    throw new IllegalStateException("Failed to call getSessionManagerImpl", e2);
                }
            } catch (RemoteException e3) {
                throw new IllegalStateException("Failed to call getDiscoveryManagerImpl", e3);
            }
        } catch (RemoteException e4) {
            throw new IllegalStateException("Failed to call newCastContextImpl", e4);
        }
    }

    public static l50 a(Context context) {
        k26.c();
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    CastOptionsProvider castOptionsProviderB = b(applicationContext);
                    w50 castOptions = castOptionsProviderB.getCastOptions(applicationContext);
                    n95 n95Var = new n95(applicationContext, n95.d, fc.a, di1.c);
                    try {
                        n = new l50(applicationContext, castOptions, castOptionsProviderB.getAdditionalSessionProviders(applicationContext), new zg5(applicationContext, vf2.d(applicationContext), castOptions, n95Var), n95Var);
                    } catch (nm2 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static CastOptionsProvider b(Context context) {
        try {
            n8 n8VarA = b75.a(context);
            try {
                Bundle bundle = n8VarA.R.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle == null) {
                    l.c(new Object[0]);
                }
                String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
                if (string != null) {
                    return (CastOptionsProvider) Class.forName(string).asSubclass(CastOptionsProvider.class).getDeclaredConstructor(null).newInstance(null);
                }
                throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
            } catch (ClassNotFoundException e) {
                e = e;
                throw new IllegalStateException("Failed to initialize CastContext.", e);
            } catch (IllegalAccessException e2) {
                e = e2;
                throw new IllegalStateException("Failed to initialize CastContext.", e);
            } catch (InstantiationException e3) {
                e = e3;
                throw new IllegalStateException("Failed to initialize CastContext.", e);
            } catch (NoSuchMethodException e4) {
                e = e4;
                throw new IllegalStateException("Failed to initialize CastContext.", e);
            } catch (NullPointerException e5) {
                e = e5;
                throw new IllegalStateException("Failed to initialize CastContext.", e);
            } catch (InvocationTargetException e6) {
                e = e6;
                throw new IllegalStateException("Failed to initialize CastContext.", e);
            }
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e7) {
            e = e7;
        }
    }
}
