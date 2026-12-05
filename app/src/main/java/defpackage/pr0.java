package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Handler;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pr0 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public pr0(Context context, qf2 qf2Var) {
        this.f = new ArrayList();
        this.g = new td(this, 7);
        this.h = new s4(this, 21);
        this.b = context;
        this.c = qf2Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }

    public zi2 a(int i) {
        HashMap map = (HashMap) this.d;
        zi2 zi2Var = (zi2) map.get(Integer.valueOf(i));
        if (zi2Var != null) {
            return zi2Var;
        }
        zi2 zi2Var2 = (zi2) b(i).get();
        vy0 vy0Var = (vy0) this.g;
        if (vy0Var != null) {
            zi2Var2.setDrmSessionManagerProvider(vy0Var);
        }
        q52 q52Var = (q52) this.h;
        if (q52Var != null) {
            zi2Var2.setLoadErrorHandlingPolicy(q52Var);
        }
        zi2Var2.setSubtitleParserFactory((gl0) this.f);
        zi2Var2.experimentalParseSubtitlesDuringExtraction(this.a);
        map.put(Integer.valueOf(i), zi2Var2);
        return zi2Var2;
    }

    public m44 b(int i) {
        m44 m44Var;
        m44 or0Var;
        HashMap map = (HashMap) this.c;
        m44 m44Var2 = (m44) map.get(Integer.valueOf(i));
        if (m44Var2 != null) {
            return m44Var2;
        }
        final an0 an0Var = (an0) this.e;
        an0Var.getClass();
        final int i2 = 0;
        if (i != 0) {
            final int i3 = 1;
            if (i != 1) {
                final int i4 = 2;
                if (i != 2) {
                    final int i5 = 3;
                    if (i == 3) {
                        or0Var = new or0(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(zi2.class), i2);
                    } else {
                        if (i != 4) {
                            throw new IllegalArgumentException(cd2.l(i, "Unrecognized contentType: "));
                        }
                        m44Var = new m44() { // from class: nr0
                            @Override // defpackage.m44
                            public final Object get() {
                                switch (i5) {
                                    case 0:
                                        return rr0.a((Class) this, an0Var);
                                    case 1:
                                        return rr0.a((Class) this, an0Var);
                                    case 2:
                                        return rr0.a((Class) this, an0Var);
                                    default:
                                        return new uc3(an0Var, (x71) ((pr0) this).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class clsAsSubclass = HlsMediaSource$Factory.class.asSubclass(zi2.class);
                    or0Var = new m44() { // from class: nr0
                        @Override // defpackage.m44
                        public final Object get() {
                            switch (i4) {
                                case 0:
                                    return rr0.a((Class) clsAsSubclass, an0Var);
                                case 1:
                                    return rr0.a((Class) clsAsSubclass, an0Var);
                                case 2:
                                    return rr0.a((Class) clsAsSubclass, an0Var);
                                default:
                                    return new uc3(an0Var, (x71) ((pr0) clsAsSubclass).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration genericDeclarationAsSubclass = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(zi2.class);
                or0Var = new m44() { // from class: nr0
                    @Override // defpackage.m44
                    public final Object get() {
                        switch (i3) {
                            case 0:
                                return rr0.a((Class) genericDeclarationAsSubclass, an0Var);
                            case 1:
                                return rr0.a((Class) genericDeclarationAsSubclass, an0Var);
                            case 2:
                                return rr0.a((Class) genericDeclarationAsSubclass, an0Var);
                            default:
                                return new uc3(an0Var, (x71) ((pr0) genericDeclarationAsSubclass).b);
                        }
                    }
                };
            }
            m44Var = or0Var;
        } else {
            final Class clsAsSubclass2 = DashMediaSource$Factory.class.asSubclass(zi2.class);
            m44Var = new m44() { // from class: nr0
                @Override // defpackage.m44
                public final Object get() {
                    switch (i2) {
                        case 0:
                            return rr0.a((Class) clsAsSubclass2, an0Var);
                        case 1:
                            return rr0.a((Class) clsAsSubclass2, an0Var);
                        case 2:
                            return rr0.a((Class) clsAsSubclass2, an0Var);
                        default:
                            return new uc3(an0Var, (x71) ((pr0) clsAsSubclass2).b);
                    }
                }
            };
        }
        map.put(Integer.valueOf(i), m44Var);
        return m44Var;
    }

    public FileInputStream c(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null) {
                return null;
            }
            message.contains("compressed");
            return null;
        }
    }

    public void d(int i, Serializable serializable) {
        ((Executor) this.b).execute(new k7(this, i, serializable, 8));
    }

    public void e() {
        int i;
        qf2 qf2Var = (qf2) this.c;
        PackageManager packageManager = (PackageManager) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        if (this.a) {
            ArrayList arrayList2 = new ArrayList();
            if (Build.VERSION.SDK_INT >= 30) {
                Intent intent = new Intent("android.media.MediaRoute2ProviderService");
                ArrayList arrayList3 = new ArrayList();
                Iterator<ResolveInfo> it = packageManager.queryIntentServices(intent, 0).iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next().serviceInfo);
                }
                arrayList2 = arrayList3;
            }
            Iterator<ResolveInfo> it2 = packageManager.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0).iterator();
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (!it2.hasNext()) {
                    break;
                }
                ServiceInfo serviceInfo = it2.next().serviceInfo;
                if (serviceInfo != null) {
                    if ((vf2.c == null ? false : vf2.c().f()) && !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                Object obj = arrayList2.get(i3);
                                i3++;
                                ServiceInfo serviceInfo2 = (ServiceInfo) obj;
                                if (!serviceInfo.packageName.equals(serviceInfo2.packageName) || !serviceInfo.name.equals(serviceInfo2.name)) {
                                }
                            }
                        }
                    }
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            i4 = -1;
                            break;
                        }
                        ComponentName componentName = ((yi3) arrayList.get(i4)).Z;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 < 0) {
                        yi3 yi3Var = new yi3((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        yi3Var.g0 = new li2(this, yi3Var);
                        if (!yi3Var.c0) {
                            yi3Var.c0 = true;
                            yi3Var.m();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, yi3Var);
                        qf2Var.a(yi3Var, false);
                    } else if (i4 >= i2) {
                        yi3 yi3Var2 = (yi3) arrayList.get(i4);
                        if (!yi3Var2.c0) {
                            yi3Var2.c0 = true;
                            yi3Var2.m();
                        }
                        if (yi3Var2.e0 == null) {
                            if (!yi3Var2.c0 || (yi3Var2.V == null && yi3Var2.b0.isEmpty())) {
                                z = false;
                            }
                            if (z) {
                                yi3Var2.l();
                                yi3Var2.i();
                            }
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    yi3 yi3Var3 = (yi3) arrayList.get(size3);
                    qf2Var.i(yi3Var3);
                    arrayList.remove(yi3Var3);
                    yi3Var3.g0 = null;
                    if (yi3Var3.c0) {
                        yi3Var3.c0 = false;
                        yi3Var3.m();
                    }
                }
            }
        }
    }

    public pr0(AssetManager assetManager, Executor executor, mb3 mb3Var, String str, File file) {
        byte[] bArr;
        this.a = false;
        this.b = executor;
        this.c = mb3Var;
        this.f = str;
        this.e = file;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            bArr = qj5.R;
        } else {
            switch (i) {
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                    bArr = qj5.V;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    bArr = qj5.U;
                    break;
                case 27:
                    bArr = qj5.T;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = qj5.S;
                    break;
                default:
                    bArr = null;
                    break;
            }
        }
        this.d = bArr;
    }

    public pr0(x71 x71Var, gl0 gl0Var) {
        this.b = x71Var;
        this.f = gl0Var;
        this.c = new HashMap();
        this.d = new HashMap();
        this.a = true;
    }
}
