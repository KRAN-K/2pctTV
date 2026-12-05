package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.Surface;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.Executor;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ea implements zs1, x71, eg1 {
    public final /* synthetic */ int R;
    public boolean S;
    public Object T;
    public Object U;

    public ea(int i) {
        this.R = i;
        switch (i) {
            case 5:
                break;
            case 9:
                this.T = Collections.newSetFromMap(new WeakHashMap());
                this.U = new ArrayList();
                break;
            case 10:
                this.U = new Object();
                break;
            default:
                this.T = new nq0();
                this.S = true;
                this.U = new gl0(3);
                break;
        }
    }

    public static boolean a(e01 e01Var, e01 e01Var2) {
        boolean zB = e01Var2.b();
        int i = e01Var2.a;
        n26.f("Fully specified range is not actually fully specified.", zB);
        int i2 = e01Var.a;
        if (i2 == 2 && i == 1) {
            return false;
        }
        if (i2 != 2 && i2 != 0 && i2 != i) {
            return false;
        }
        int i3 = e01Var.b;
        return i3 == 0 || i3 == e01Var2.b;
    }

    public static boolean e(e01 e01Var, e01 e01Var2, HashSet hashSet) {
        if (hashSet.contains(e01Var2)) {
            return a(e01Var, e01Var2);
        }
        e01Var.toString();
        e01Var2.toString();
        ej5.a("DynamicRangeResolver");
        return false;
    }

    public static String f(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    public static e01 l(e01 e01Var, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (e01Var.a == 1) {
            return null;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            e01 e01Var2 = (e01) it.next();
            n26.e(e01Var2, "Fully specified DynamicRange cannot be null.");
            int i = e01Var2.a;
            n26.f("Fully specified DynamicRange must have fully defined encoding.", e01Var2.b());
            if (i != 1 && e(e01Var, e01Var2, hashSet)) {
                return e01Var2;
            }
        }
        return null;
    }

    public static void r(HashSet hashSet, e01 e01Var, qk5 qk5Var) {
        n26.f("Cannot update already-empty constraints.", !hashSet.isEmpty());
        Set setC = ((h01) qk5Var.S).c(e01Var);
        if (setC.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet.retainAll(setC);
        if (hashSet.isEmpty()) {
            throw new IllegalArgumentException("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + e01Var + "\nConstraints:\n  " + TextUtils.join("\n  ", setC) + "\nExisting constraints:\n  " + TextUtils.join("\n  ", hashSet2));
        }
    }

    @Override // defpackage.zs1
    public void E(final ys1 ys1Var, final Executor executor) {
        synchronized (this.U) {
            this.S = false;
            ((ImageReader) this.T).setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: da
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    ea eaVar = this.a;
                    Executor executor2 = executor;
                    ys1 ys1Var2 = ys1Var;
                    synchronized (eaVar.U) {
                        try {
                            if (!eaVar.S) {
                                executor2.execute(new g(eaVar, ys1Var2, 6));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, s72.c());
        }
    }

    @Override // defpackage.zs1
    public int M() {
        int maxImages;
        synchronized (this.U) {
            maxImages = ((ImageReader) this.T).getMaxImages();
        }
        return maxImages;
    }

    @Override // defpackage.zs1
    public ws1 P() {
        Image imageAcquireNextImage;
        synchronized (this.U) {
            try {
                imageAcquireNextImage = ((ImageReader) this.T).acquireNextImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new ca(imageAcquireNextImage);
        }
    }

    @Override // defpackage.eg1
    public void b(Throwable th) {
        switch (this.R) {
            case 6:
                ih2 ih2Var = (ih2) this.U;
                if (th instanceof UnsupportedOperationException) {
                    qi5.h("UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    qi5.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                lw4.H(ih2Var.s);
                if (this.S) {
                    ih2Var.n((gg2) this.T);
                }
                break;
        }
    }

    @Override // defpackage.x71
    public u71[] c() {
        return q(((nq0) this.T).c());
    }

    @Override // defpackage.zs1
    public void close() {
        synchronized (this.U) {
            ((ImageReader) this.T).close();
        }
    }

    @Override // defpackage.x71
    public void d(boolean z) {
        this.S = z;
        nq0 nq0Var = (nq0) this.T;
        synchronized (nq0Var) {
            nq0Var.S = z;
        }
    }

    @Override // defpackage.x71
    public u71[] g(Uri uri, Map map) {
        xv1.f(uri, "uri");
        xv1.f(map, "responseHeaders");
        return q(((nq0) this.T).g(uri, map));
    }

    @Override // defpackage.zs1
    public int getHeight() {
        int height;
        synchronized (this.U) {
            height = ((ImageReader) this.T).getHeight();
        }
        return height;
    }

    @Override // defpackage.zs1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.U) {
            surface = ((ImageReader) this.T).getSurface();
        }
        return surface;
    }

    @Override // defpackage.zs1
    public int getWidth() {
        int width;
        synchronized (this.U) {
            width = ((ImageReader) this.T).getWidth();
        }
        return width;
    }

    @Override // defpackage.zs1
    public ws1 h() {
        Image imageAcquireLatestImage;
        synchronized (this.U) {
            try {
                imageAcquireLatestImage = ((ImageReader) this.T).acquireLatestImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new ca(imageAcquireLatestImage);
        }
    }

    @Override // defpackage.zs1
    public int i() {
        int imageFormat;
        synchronized (this.U) {
            imageFormat = ((ImageReader) this.T).getImageFormat();
        }
        return imageFormat;
    }

    @Override // defpackage.x71
    public void j(gl0 gl0Var) {
        this.U = gl0Var;
        nq0 nq0Var = (nq0) this.T;
        synchronized (nq0Var) {
            nq0Var.T = gl0Var;
        }
    }

    public boolean k(ek3 ek3Var) {
        boolean z = true;
        if (ek3Var == null) {
            return true;
        }
        boolean zRemove = ((Set) this.T).remove(ek3Var);
        if (!((ArrayList) this.U).remove(ek3Var) && !zRemove) {
            z = false;
        }
        if (z) {
            ((aw3) ek3Var).c();
        }
        return z;
    }

    public zs2 m(gt4 gt4Var) {
        zs2 ee0Var;
        String str;
        zs2 ka6Var;
        zs2 mv5Var;
        Type type = gt4Var.getType();
        Class<Object> rawType = gt4Var.getRawType();
        Map map = (Map) this.T;
        if (map.get(type) != null) {
            throw new ClassCastException();
        }
        if (map.get(rawType) != null) {
            throw new ClassCastException();
        }
        zs2 mv5Var2 = null;
        if (EnumSet.class.isAssignableFrom(rawType)) {
            ee0Var = new hn3(type, 21);
        } else {
            ee0Var = rawType == EnumMap.class ? new ee0(type) : null;
        }
        if (ee0Var != null) {
            return ee0Var;
        }
        v46.a((List) this.U);
        if (Modifier.isAbstract(rawType.getModifiers())) {
            ka6Var = null;
        } else {
            try {
                Constructor<Object> declaredConstructor = rawType.getDeclaredConstructor(null);
                y46 y46Var = fi3.a;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e) {
                    str = "Failed making constructor '" + fi3.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
                }
                ka6Var = str != null ? new ka6(str, 2) : new hn3(declaredConstructor, 22);
            } catch (NoSuchMethodException unused) {
                ka6Var = null;
            }
        }
        if (ka6Var != null) {
            return ka6Var;
        }
        if (Collection.class.isAssignableFrom(rawType)) {
            if (SortedSet.class.isAssignableFrom(rawType)) {
                mv5Var2 = new rv5(26);
            } else {
                int i = 27;
                if (Set.class.isAssignableFrom(rawType)) {
                    mv5Var2 = new jv5(i);
                } else {
                    mv5Var2 = Queue.class.isAssignableFrom(rawType) ? new mv5(i) : new rv5(i);
                }
            }
        } else if (Map.class.isAssignableFrom(rawType)) {
            int i2 = 28;
            if (ConcurrentNavigableMap.class.isAssignableFrom(rawType)) {
                mv5Var = new jv5(i2);
            } else if (ConcurrentMap.class.isAssignableFrom(rawType)) {
                mv5Var = new mv5(i2);
            } else if (SortedMap.class.isAssignableFrom(rawType)) {
                mv5Var = new rv5(i2);
            } else {
                int i3 = 29;
                mv5Var = (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(gt4.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new mv5(i3) : new jv5(i3);
            }
            mv5Var2 = mv5Var;
        }
        if (mv5Var2 != null) {
            return mv5Var2;
        }
        String strF = f(rawType);
        if (strF != null) {
            return new ka6(strF, 1);
        }
        if (this.S) {
            return new hn3(rawType, 20);
        }
        return new yz5("Unable to create instance of " + rawType + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.", 1);
    }

    @Override // defpackage.zs1
    public void n() {
        synchronized (this.U) {
            this.S = true;
            ((ImageReader) this.T).setOnImageAvailableListener(null, null);
        }
    }

    @Override // defpackage.eg1
    public void onSuccess(Object obj) {
        switch (this.R) {
            case 6:
                ih2 ih2Var = (ih2) this.U;
                gg2 gg2Var = (gg2) this.T;
                boolean z = this.S;
                k06.n(ih2Var.s, (hg2) obj);
                lw4.H(ih2Var.s);
                if (z) {
                    ih2Var.n(gg2Var);
                }
                break;
            default:
                final hg2 hg2Var = (hg2) obj;
                ih2 ih2Var2 = ((uh2) this.U).h;
                Handler handler = ih2Var2.l;
                final gg2 gg2Var2 = (gg2) this.T;
                final boolean z2 = this.S;
                lw4.U(handler, new mz0(ih2Var2, gg2Var2, new Runnable() { // from class: ph2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ih2 ih2Var3 = ((uh2) this.R.U).h;
                        l73 l73Var = ih2Var3.s;
                        k06.n(l73Var, hg2Var);
                        int iE = l73Var.e();
                        if (iE == 1) {
                            if (l73Var.q0(2)) {
                                l73Var.a();
                            }
                        } else if (iE == 4 && l73Var.q0(4)) {
                            l73Var.F();
                        }
                        boolean z3 = z2;
                        if (z3 && l73Var.q0(1)) {
                            l73Var.f();
                        }
                        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                        for (int i : new int[]{31, 2}) {
                            r26.g(!false);
                            sparseBooleanArray.append(i, true);
                        }
                        if (z3) {
                            r26.g(!false);
                            sparseBooleanArray.append(1, true);
                        }
                        r26.g(!false);
                        ih2Var3.n(gg2Var2);
                    }
                }));
                break;
        }
    }

    public void p() {
        zi ziVar = (zi) this.U;
        Context context = (Context) this.T;
        if (this.S) {
            context.unregisterReceiver(ziVar);
            this.S = false;
        }
    }

    public u71[] q(u71[] u71VarArr) {
        int length = u71VarArr.length;
        u71[] u71VarArr2 = new u71[length];
        for (int i = 0; i < length; i++) {
            u71VarArr2[i] = u71VarArr[i].b() instanceof ja2 ? new rb0((gl0) this.U, this.S ? 0 : 2) : u71VarArr[i];
        }
        return u71VarArr2;
    }

    public void s(t96 t96Var) {
        synchronized (this.U) {
            try {
                if (((ArrayDeque) this.T) == null) {
                    this.T = new ArrayDeque();
                }
                ((ArrayDeque) this.T).add(t96Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t(g94 g94Var) {
        t96 t96Var;
        synchronized (this.U) {
            if (((ArrayDeque) this.T) != null && !this.S) {
                this.S = true;
                while (true) {
                    synchronized (this.U) {
                        try {
                            t96Var = (t96) ((ArrayDeque) this.T).poll();
                            if (t96Var == null) {
                                this.S = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    t96Var.a(g94Var);
                }
            }
        }
    }

    public String toString() {
        switch (this.R) {
            case 3:
                return ((Map) this.T).toString();
            case 9:
                StringBuilder sb = new StringBuilder();
                sb.append(super.toString());
                sb.append("{numRequests=");
                sb.append(((Set) this.T).size());
                sb.append(", isPaused=");
                return t00.q("}", sb, this.S);
            default:
                return super.toString();
        }
    }

    public ea(PlayerActivity playerActivity, Handler handler, d71 d71Var) {
        this.R = 1;
        this.T = playerActivity.getApplicationContext();
        this.U = new zi(this, handler, d71Var);
    }

    public ea(ImageReader imageReader) {
        this.R = 0;
        this.U = new Object();
        this.S = true;
        this.T = imageReader;
    }

    public ea(Map map, boolean z, List list) {
        this.R = 3;
        this.T = map;
        this.S = z;
        this.U = list;
    }

    public ea(Executor executor) {
        this.R = 8;
        rk1 rk1Var = tu0.a;
        if (tu0.a.h(LowMemoryQuirk.class) != null) {
            this.T = new ds3(executor);
        } else {
            this.T = executor;
        }
        this.U = rk1Var;
        this.S = rk1Var.g(IncorrectJpegMetadataQuirk.class);
    }

    private final void o(Throwable th) {
    }

    public ea(e20 e20Var) {
        this.R = 4;
        this.T = e20Var;
        this.U = qk5.u(e20Var);
        int[] iArr = (int[]) e20Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z = false;
        if (iArr != null) {
            for (int i : iArr) {
                if (i == 18) {
                    z = true;
                    break;
                }
            }
        }
        this.S = z;
    }

    public ea(uh2 uh2Var, gg2 gg2Var, boolean z) {
        this.R = 7;
        this.U = uh2Var;
        this.T = gg2Var;
        this.S = z;
    }

    public ea(ih2 ih2Var, gg2 gg2Var, boolean z, oz2 oz2Var) {
        this.R = 6;
        this.U = ih2Var;
        this.T = gg2Var;
        this.S = z;
    }
}
