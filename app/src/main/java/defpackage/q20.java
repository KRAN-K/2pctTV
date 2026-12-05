package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q20 extends CameraDevice.StateCallback {
    public final /* synthetic */ int a;
    public final Object b;

    public q20(jl2 jl2Var) {
        this.a = 1;
        this.b = jl2Var;
    }

    public void a() {
        ArrayList arrayListL;
        synchronized (((jl2) this.b).b) {
            arrayListL = ((jl2) this.b).l();
            ((LinkedHashSet) ((jl2) this.b).e).clear();
            ((LinkedHashSet) ((jl2) this.b).c).clear();
            ((LinkedHashSet) ((jl2) this.b).d).clear();
        }
        int size = arrayListL.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListL.get(i);
            i++;
            e74 e74Var = (e74) obj;
            synchronized (e74Var.a) {
                try {
                    List list = e74Var.k;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((zs0) it.next()).b();
                        }
                        e74Var.k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            e74Var.u.d();
        }
    }

    public void b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (((jl2) this.b).b) {
            linkedHashSet.addAll((LinkedHashSet) ((jl2) this.b).e);
            linkedHashSet.addAll((LinkedHashSet) ((jl2) this.b).c);
        }
        ((ds3) ((jl2) this.b).a).execute(new d3(linkedHashSet, 18));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((CameraDevice.StateCallback) obj).onClosed(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((CameraDevice.StateCallback) obj).onDisconnected(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((CameraDevice.StateCallback) obj).onError(cameraDevice, i);
                }
                return;
            default:
                b();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                synchronized (((jl2) this.b).b) {
                    linkedHashSet.addAll((LinkedHashSet) ((jl2) this.b).e);
                    linkedHashSet.addAll((LinkedHashSet) ((jl2) this.b).c);
                    break;
                }
                ((ds3) ((jl2) this.b).a).execute(new oj(linkedHashSet, i, 2));
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((CameraDevice.StateCallback) obj).onOpened(cameraDevice);
                }
                break;
        }
    }

    public q20(ArrayList arrayList) {
        this.a = 0;
        this.b = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) obj;
            if (!(stateCallback instanceof r20)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }

    private final void c(CameraDevice cameraDevice) {
    }
}
