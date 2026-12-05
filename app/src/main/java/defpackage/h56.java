package defpackage;

import android.graphics.Typeface;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Handler;
import android.os.Looper;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class h56 {
    public static void a(CaptureRequest.Builder builder, mv2 mv2Var) {
        m35 m35VarM = hn3.s(mv2Var).m();
        for (pl plVar : m35VarM.c()) {
            CaptureRequest.Key key = (CaptureRequest.Key) plVar.c;
            try {
                builder.set(key, m35VarM.e(plVar));
            } catch (IllegalArgumentException unused) {
                ej5.b("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static void b(CaptureRequest.Builder builder, int i, lx2 lx2Var) {
        Map mapUnmodifiableMap;
        if (i == 3 && lx2Var.a) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            mapUnmodifiableMap = Collections.unmodifiableMap(map);
        } else {
            if (i != 4) {
                lx2Var.getClass();
            } else if (lx2Var.b) {
                HashMap map2 = new HashMap();
                map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
                mapUnmodifiableMap = Collections.unmodifiableMap(map2);
            }
            mapUnmodifiableMap = Collections.EMPTY_MAP;
        }
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    public static CaptureRequest c(n40 n40Var, CameraDevice cameraDevice, HashMap map, boolean z, lx2 lx2Var) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        ArrayList arrayList = n40Var.a;
        mv2 mv2Var = n40Var.b;
        int i = n40Var.c;
        TreeMap treeMap = mv2Var.R;
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) map.get((zs0) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList2.add(surface);
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        s10 s10Var = n40Var.g;
        if (i == 5 && s10Var != null && (s10Var.f() instanceof TotalCaptureResult)) {
            ej5.a("Camera2CaptureRequestBuilder");
            builderCreateCaptureRequest = cameraDevice.createReprocessCaptureRequest((TotalCaptureResult) s10Var.f());
        } else {
            ej5.a("Camera2CaptureRequestBuilder");
            if (i == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i);
            }
        }
        b(builderCreateCaptureRequest, i, lx2Var);
        pl plVar = n40.j;
        Object objE = nm.f;
        try {
            objE = mv2Var.e(plVar);
        } catch (IllegalArgumentException unused) {
        }
        Range range = (Range) objE;
        Objects.requireNonNull(range);
        Object objE2 = nm.f;
        if (!range.equals(objE2)) {
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
            try {
                objE2 = mv2Var.e(n40.j);
            } catch (IllegalArgumentException unused2) {
            }
            Range range2 = (Range) objE2;
            Objects.requireNonNull(range2);
            builderCreateCaptureRequest.set(key, range2);
        }
        int i2 = 0;
        if (n40Var.a() == 1 || n40Var.b() == 1) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
        } else if (n40Var.a() == 2) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        } else if (n40Var.b() == 2) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
        }
        pl plVar2 = n40.h;
        if (treeMap.containsKey(plVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) mv2Var.e(plVar2));
        }
        pl plVar3 = n40.i;
        if (treeMap.containsKey(plVar3)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) mv2Var.e(plVar3)).byteValue()));
        }
        a(builderCreateCaptureRequest, mv2Var);
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            builderCreateCaptureRequest.addTarget((Surface) obj);
        }
        builderCreateCaptureRequest.setTag(n40Var.f);
        return builderCreateCaptureRequest.build();
    }

    public static CaptureRequest d(n40 n40Var, CameraDevice cameraDevice, lx2 lx2Var) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        int i = n40Var.c;
        ej5.a("Camera2CaptureRequestBuilder");
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i);
        b(builderCreateCaptureRequest, i, lx2Var);
        a(builderCreateCaptureRequest, n40Var.b);
        return builderCreateCaptureRequest.build();
    }

    public void e(int i) {
        new Handler(Looper.getMainLooper()).post(new oj(this, i, 5));
    }

    public abstract void f(int i);

    public abstract void g(Typeface typeface);
}
