package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uh2 extends mg2 {
    public static final int r;
    public final r74 g;
    public final ih2 h;
    public final ci2 i;
    public final fw0 j;
    public final sh k;
    public final zg2 l;
    public final td m;
    public final ComponentName n;
    public volatile long o;
    public fw0 p;
    public int q;

    static {
        r = lw4.a >= 31 ? 33554432 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00de  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0110  */
    /* JADX WARN: Code duplicated, block: B:41:0x0113  */
    public uh2(ih2 ih2Var, Uri uri, Handler handler) {
        ComponentName componentName;
        ComponentName componentNameW;
        Intent intent;
        PendingIntent broadcast;
        zg2 zg2Var;
        int i;
        td tdVar;
        IntentFilter intentFilter;
        super(0);
        this.h = ih2Var;
        PlayerActivity playerActivity = ih2Var.f;
        this.i = ci2.a(playerActivity);
        fw0 fw0Var = new fw0();
        fw0Var.V = this;
        fw0Var.S = bd2.J;
        fw0Var.T = "";
        fw0Var.R = -9223372036854775807L;
        this.j = fw0Var;
        r74 r74Var = new r74(ih2Var);
        this.g = r74Var;
        this.o = 300000L;
        this.k = new sh(ih2Var.l.getLooper(), r74Var);
        PackageManager packageManager = playerActivity.getPackageManager();
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent2.setPackage(playerActivity.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        boolean z = true;
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            if (!listQueryBroadcastReceivers.isEmpty()) {
                throw new IllegalStateException("Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + listQueryBroadcastReceivers.size());
            }
            componentName = null;
        }
        this.n = componentName;
        if (componentName == null || lw4.a < 31) {
            componentNameW = W(playerActivity, "androidx.media3.session.MediaLibraryService");
            componentNameW = componentNameW == null ? W(playerActivity, "androidx.media3.session.MediaSessionService") : componentNameW;
            if (componentNameW == null || componentNameW.equals(componentName)) {
            }
            intent = new Intent("android.intent.action.MEDIA_BUTTON", uri);
            if (componentNameW == null) {
                tdVar = new td(this, 5);
                this.m = tdVar;
                intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                intentFilter.addDataScheme(uri.getScheme());
                if (lw4.a < 33) {
                    playerActivity.registerReceiver(tdVar, intentFilter);
                } else {
                    playerActivity.registerReceiver(tdVar, intentFilter, 4);
                }
                intent.setPackage(playerActivity.getPackageName());
                broadcast = PendingIntent.getBroadcast(playerActivity, 0, intent, r);
                componentNameW = new ComponentName(playerActivity, (Class<?>) PlayerActivity.class);
            } else {
                intent.setComponent(componentNameW);
                if (z) {
                    broadcast = PendingIntent.getBroadcast(playerActivity, 0, intent, r);
                } else if (lw4.a >= 26) {
                    broadcast = PendingIntent.getForegroundService(playerActivity, 0, intent, r);
                } else {
                    broadcast = PendingIntent.getService(playerActivity, 0, intent, r);
                }
                this.m = null;
            }
            String strJoin = TextUtils.join(".", new String[]{"androidx.media3.session.id", ih2Var.i});
            ComponentName componentName2 = componentNameW;
            i = lw4.a;
            componentName2 = i >= 31 ? null : componentName2;
            PendingIntent pendingIntent = i < 31 ? broadcast : null;
            ih2Var.j.a.getClass();
            zg2Var = new zg2(playerActivity, strJoin, componentName2, pendingIntent, new Bundle(Bundle.EMPTY));
            this.l = zg2Var;
            if (i >= 31 && componentName != null) {
                rh2.a(zg2Var, componentName);
            }
            zg2Var.a.e(this, handler);
        }
        componentNameW = componentName;
        z = false;
        intent = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (componentNameW == null) {
            tdVar = new td(this, 5);
            this.m = tdVar;
            intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            intentFilter.addDataScheme(uri.getScheme());
            if (lw4.a < 33) {
                playerActivity.registerReceiver(tdVar, intentFilter);
            } else {
                playerActivity.registerReceiver(tdVar, intentFilter, 4);
            }
            intent.setPackage(playerActivity.getPackageName());
            broadcast = PendingIntent.getBroadcast(playerActivity, 0, intent, r);
            componentNameW = new ComponentName(playerActivity, (Class<?>) PlayerActivity.class);
        } else {
            intent.setComponent(componentNameW);
            if (z) {
                broadcast = PendingIntent.getBroadcast(playerActivity, 0, intent, r);
            } else if (lw4.a >= 26) {
                broadcast = PendingIntent.getForegroundService(playerActivity, 0, intent, r);
            } else {
                broadcast = PendingIntent.getService(playerActivity, 0, intent, r);
            }
            this.m = null;
        }
        String strJoin2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", ih2Var.i});
        ComponentName componentName3 = componentNameW;
        i = lw4.a;
        if (i >= 31) {
        }
        if (i < 31) {
        }
        ih2Var.j.a.getClass();
        zg2Var = new zg2(playerActivity, strJoin2, componentName3, pendingIntent, new Bundle(Bundle.EMPTY));
        this.l = zg2Var;
        if (i >= 31) {
            rh2.a(zg2Var, componentName);
        }
        zg2Var.a.e(this, handler);
    }

    public static void Q(zg2 zg2Var, ed2 ed2Var) {
        og2 og2Var = zg2Var.a;
        og2Var.i = ed2Var;
        MediaSession mediaSession = og2Var.a;
        MediaMetadata mediaMetadata = ed2Var.S;
        if (mediaMetadata == null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                ed2Var.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                MediaMetadata mediaMetadata2 = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(parcelObtain);
                ed2Var.S = mediaMetadata2;
                parcelObtain.recycle();
                mediaMetadata = mediaMetadata2;
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public static void R(uh2 uh2Var, l73 l73Var) {
        int i = l73Var.q0(20) ? 4 : 0;
        if (uh2Var.q != i) {
            uh2Var.q = i;
            uh2Var.l.a.a.setFlags(i | 3);
        }
    }

    public static void S(zg2 zg2Var, ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            zg2Var.getClass();
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                wg2 wg2Var = (wg2) obj;
                if (wg2Var == null) {
                    throw new IllegalArgumentException("queue shouldn't have null items");
                }
                long j = wg2Var.S;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", cd2.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        og2 og2Var = zg2Var.a;
        MediaSession mediaSession = og2Var.a;
        og2Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            wg2 wg2Var2 = (wg2) obj2;
            MediaSession.QueueItem queueItemA = wg2Var2.T;
            if (queueItemA == null) {
                queueItemA = ug2.a(wg2Var2.R.d(), wg2Var2.S);
                wg2Var2.T = queueItemA;
            }
            queueItemA.getClass();
            arrayList2.add(queueItemA);
        }
        mediaSession.setQueue(arrayList2);
    }

    public static tc2 T(String str, Uri uri, String str2, Bundle bundle) {
        hc2 hc2Var = new hc2();
        qt1 qt1Var = st1.S;
        dj3 dj3Var = dj3.V;
        List list = Collections.EMPTY_LIST;
        dj3 dj3Var2 = dj3.V;
        mc2 mc2Var = new mc2();
        pc2 pc2Var = pc2.d;
        if (str == null) {
            str = "";
        }
        String str3 = str;
        ah2 ah2Var = new ah2();
        ah2Var.R = uri;
        ah2Var.S = str2;
        ah2Var.T = bundle;
        return new tc2(str3, new jc2(hc2Var), null, new nc2(mc2Var), bd2.J, new pc2(ah2Var));
    }

    public static ComponentName W(PlayerActivity playerActivity, String str) {
        PackageManager packageManager = playerActivity.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(playerActivity.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // defpackage.mg2
    public final void B(float f) {
        if (f <= 0.0f) {
            return;
        }
        U(13, new xt0(this, f), this.l.a.c(), true);
    }

    @Override // defpackage.mg2
    public final void C(vf3 vf3Var) {
        D(vf3Var);
    }

    @Override // defpackage.mg2
    public final void D(vf3 vf3Var) {
        tf3 tf3VarC = h22.c(vf3Var);
        if (tf3VarC != null) {
            V(null, 40010, new kh2(this, tf3VarC), this.l.a.c());
            return;
        }
        qi5.g("Ignoring invalid RatingCompat " + vf3Var);
    }

    @Override // defpackage.mg2
    public final void E(int i) {
        U(15, new mh2(this, i, 0), this.l.a.c(), true);
    }

    @Override // defpackage.mg2
    public final void F(int i) {
        U(14, new mh2(this, i, 1), this.l.a.c(), true);
    }

    @Override // defpackage.mg2
    public final void G() {
        boolean zQ0 = this.h.s.q0(9);
        zg2 zg2Var = this.l;
        if (zQ0) {
            U(9, new kh2(this, 8), zg2Var.a.c(), true);
        } else {
            U(8, new kh2(this, 9), zg2Var.a.c(), true);
        }
    }

    @Override // defpackage.mg2
    public final void J() {
        boolean zQ0 = this.h.s.q0(7);
        zg2 zg2Var = this.l;
        if (zQ0) {
            U(7, new kh2(this, 1), zg2Var.a.c(), true);
        } else {
            U(6, new kh2(this, 2), zg2Var.a.c(), true);
        }
    }

    @Override // defpackage.mg2
    public final void M(long j) {
        if (j < 0) {
            return;
        }
        U(10, new jh2(this, j, 0), this.l.a.c(), true);
    }

    @Override // defpackage.mg2
    public final void N() {
        U(3, new kh2(this, 6), this.l.a.c(), true);
    }

    public final void U(final int i, final th2 th2Var, final ai2 ai2Var, final boolean z) {
        ih2 ih2Var = this.h;
        if (ih2Var.h()) {
            return;
        }
        if (ai2Var != null) {
            lw4.U(ih2Var.l, new Runnable() { // from class: oh2
                @Override // java.lang.Runnable
                public final void run() {
                    th2 th2Var2 = th2Var;
                    uh2 uh2Var = this.R;
                    ih2 ih2Var2 = uh2Var.h;
                    if (ih2Var2.h()) {
                        return;
                    }
                    boolean zIsActive = uh2Var.l.a.a.isActive();
                    int i2 = i;
                    ai2 ai2Var2 = ai2Var;
                    if (!zIsActive) {
                        StringBuilder sbL = sc0.l(i2, "Ignore incoming player command before initialization. command=", ", pid=");
                        sbL.append(ai2Var2.a.b);
                        qi5.g(sbL.toString());
                        return;
                    }
                    gg2 gg2VarY = uh2Var.Y(ai2Var2);
                    if (!uh2Var.g.b0(gg2VarY, i2)) {
                        if (i2 != 1 || ih2Var2.s.s()) {
                            return;
                        }
                        qi5.g("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                        return;
                    }
                    hl0 hl0Var = ih2Var2.e;
                    ih2Var2.q(gg2VarY);
                    hl0Var.getClass();
                    try {
                        th2Var2.a(gg2VarY);
                    } catch (RemoteException e) {
                        qi5.h("Exception in " + gg2VarY, e);
                    }
                    if (z) {
                        new SparseBooleanArray().append(i2, true);
                        ih2Var2.n(gg2VarY);
                    }
                }
            });
            return;
        }
        qi5.c("RemoteUserInfo is null, ignoring command=" + i);
    }

    public final void V(bt3 bt3Var, int i, th2 th2Var, ai2 ai2Var) {
        if (ai2Var != null) {
            lw4.U(this.h.l, new j03(this, bt3Var, i, ai2Var, th2Var));
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object objValueOf = bt3Var;
        if (bt3Var == null) {
            objValueOf = Integer.valueOf(i);
        }
        sb.append(objValueOf);
        qi5.c(sb.toString());
    }

    public final void X(final tc2 tc2Var, final boolean z) {
        U(31, new th2() { // from class: nh2
            @Override // defpackage.th2
            public final void a(gg2 gg2Var) {
                uh2 uh2Var = this.R;
                du3 du3VarO = uh2Var.h.o(gg2Var, st1.q(tc2Var), -1, -9223372036854775807L);
                du3VarO.a(new kg1(du3VarO, new ea(uh2Var, gg2Var, z), 0), qv0.R);
            }
        }, this.l.a.c(), false);
    }

    public final gg2 Y(ai2 ai2Var) {
        gg2 gg2VarR = this.g.R(ai2Var);
        if (gg2VarR == null) {
            sh2 sh2Var = new sh2(ai2Var);
            ci2 ci2Var = this.i;
            if (ai2Var == null) {
                ci2Var.getClass();
                throw new IllegalArgumentException("userInfo should not be null");
            }
            gg2 gg2Var = new gg2(ai2Var, 0, 0, ci2Var.a.a(ai2Var.a), sh2Var, Bundle.EMPTY);
            eg2 eg2VarK = this.h.k(gg2Var);
            this.g.n(ai2Var, gg2Var, eg2VarK.a, eg2VarK.b);
            gg2VarR = gg2Var;
        }
        sh shVar = this.k;
        long j = this.o;
        shVar.removeMessages(1001, gg2VarR);
        shVar.sendMessageDelayed(shVar.obtainMessage(1001, gg2VarR), j);
        return gg2VarR;
    }

    public final void Z(l73 l73Var) {
        lw4.U(this.h.l, new lh2(this, l73Var, 1));
    }

    @Override // defpackage.mg2
    public final void c(dc2 dc2Var) {
        if (dc2Var != null) {
            U(20, new b71(this, dc2Var, -1), this.l.a.c(), false);
        }
    }

    @Override // defpackage.mg2
    public final void d(dc2 dc2Var, int i) {
        if (dc2Var != null) {
            if (i == -1 || i >= 0) {
                U(20, new b71(this, dc2Var, i), this.l.a.c(), false);
            }
        }
    }

    @Override // defpackage.mg2
    public final void e(String str, Bundle bundle, ResultReceiver resultReceiver) {
        r26.h(str);
        if (!TextUtils.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN", str) || resultReceiver == null) {
            bt3 bt3Var = new bt3(str, Bundle.EMPTY);
            V(bt3Var, 0, new w40(this, bt3Var, bundle, resultReceiver), this.l.a.c());
            return;
        }
        vt3 vt3Var = this.h.j;
        vt3Var.getClass();
        String str2 = vt3.b;
        Bundle bundle2 = new Bundle();
        wt3 wt3Var = vt3Var.a;
        if (wt3Var != null) {
            bundle2.putInt(str2, 0);
        } else {
            bundle2.putInt(str2, 1);
        }
        String str3 = vt3.c;
        wt3Var.getClass();
        Bundle bundle3 = new Bundle();
        bundle3.putInt(wt3.d, wt3Var.a);
        bundle3.putInt(wt3.e, 0);
        bundle3.putInt(wt3.f, 1004000300);
        bundle3.putString(wt3.g, wt3Var.b);
        bundle3.putString(wt3.h, "");
        bundle3.putBinder(wt3.j, wt3Var.c);
        bundle3.putParcelable(wt3.i, null);
        bundle3.putBundle(wt3.k, Bundle.EMPTY);
        bundle3.putInt(wt3.l, 4);
        bundle2.putBundle(str3, bundle3);
        resultReceiver.send(0, bundle2);
    }

    @Override // defpackage.mg2
    public final void g(String str, Bundle bundle) {
        bt3 bt3Var = new bt3(str, Bundle.EMPTY);
        V(bt3Var, 0, new p00(this, bt3Var, bundle), this.l.a.c());
    }

    @Override // defpackage.mg2
    public final void h() {
        U(12, new kh2(this, 4), this.l.a.c(), true);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.mg2
    public final boolean i(Intent intent) {
        boolean z;
        ai2 ai2VarC = this.l.a.c();
        ai2VarC.getClass();
        gg2 gg2Var = new gg2(ai2VarC, 0, 0, false, null, Bundle.EMPTY);
        ih2 ih2Var = this.h;
        uh2 uh2Var = ih2Var.h;
        PlayerActivity playerActivity = ih2Var.f;
        eh2 eh2Var = ih2Var.d;
        Bundle extras = intent.getExtras();
        q7 q7Var = null;
        KeyEvent keyEvent = (extras == null || !extras.containsKey("android.intent.extra.KEY_EVENT")) ? null : (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), playerActivity.getPackageName())) && keyEvent != null && keyEvent.getAction() == 0)) {
            ih2Var.s();
            ih2Var.e.getClass();
            int keyCode = keyEvent.getKeyCode();
            boolean z2 = lw4.a >= 21 && dh2.a(playerActivity);
            if (keyCode == 79 || keyCode == 85) {
                if (z2 || keyEvent.getRepeatCount() != 0) {
                    q7 q7Var2 = eh2Var.a;
                    if (q7Var2 != null) {
                        eh2Var.removeCallbacks(q7Var2);
                        q7 q7Var3 = eh2Var.a;
                        eh2Var.a = null;
                        q7Var = q7Var3;
                    }
                    if (q7Var != null) {
                        lw4.U(eh2Var, q7Var);
                    }
                } else {
                    q7 q7Var4 = eh2Var.a;
                    if (q7Var4 == null) {
                        q7 q7Var5 = new q7(eh2Var, gg2Var, keyEvent, 19);
                        eh2Var.a = q7Var5;
                        eh2Var.postDelayed(q7Var5, ViewConfiguration.getDoubleTapTimeout());
                        return true;
                    }
                    if (q7Var4 != null) {
                        eh2Var.removeCallbacks(q7Var4);
                        eh2Var.a = null;
                    }
                    z = true;
                }
                if (!ih2Var.w) {
                    return ih2Var.a(keyEvent, z);
                }
                if (keyCode == 85 && z) {
                    uh2Var.G();
                    return true;
                }
            } else {
                q7 q7Var6 = eh2Var.a;
                if (q7Var6 != null) {
                    eh2Var.removeCallbacks(q7Var6);
                    q7 q7Var7 = eh2Var.a;
                    eh2Var.a = null;
                    q7Var = q7Var7;
                }
                if (q7Var != null) {
                    lw4.U(eh2Var, q7Var);
                }
            }
            z = false;
            if (!ih2Var.w) {
                return ih2Var.a(keyEvent, z);
            }
            if (keyCode == 85) {
                uh2Var.G();
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mg2
    public final void j() {
        U(1, new kh2(this, 11), this.l.a.c(), true);
    }

    @Override // defpackage.mg2
    public final void m() {
        U(1, new kh2(this, 10), this.l.a.c(), false);
    }

    @Override // defpackage.mg2
    public final void p(String str, Bundle bundle) {
        X(T(str, null, null, bundle), true);
    }

    @Override // defpackage.mg2
    public final void q(String str, Bundle bundle) {
        X(T(null, null, str, bundle), true);
    }

    @Override // defpackage.mg2
    public final void r(Uri uri, Bundle bundle) {
        X(T(null, uri, null, bundle), true);
    }

    @Override // defpackage.mg2
    public final void s() {
        U(2, new kh2(this, 5), this.l.a.c(), true);
    }

    @Override // defpackage.mg2
    public final void t(String str, Bundle bundle) {
        X(T(str, null, null, bundle), false);
    }

    @Override // defpackage.mg2
    public final void u(String str, Bundle bundle) {
        X(T(null, null, str, bundle), false);
    }

    @Override // defpackage.mg2
    public final void v(Uri uri, Bundle bundle) {
        X(T(null, uri, null, bundle), false);
    }

    @Override // defpackage.mg2
    public final void w(dc2 dc2Var) {
        if (dc2Var == null) {
            return;
        }
        U(20, new p00(this, dc2Var, 14), this.l.a.c(), true);
    }

    @Override // defpackage.mg2
    public final void x() {
        U(11, new kh2(this, 3), this.l.a.c(), true);
    }

    @Override // defpackage.mg2
    public final void y(long j) {
        U(5, new jh2(this, j, 1), this.l.a.c(), true);
    }
}
