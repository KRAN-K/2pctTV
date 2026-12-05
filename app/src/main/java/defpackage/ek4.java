package defpackage;

import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ek4 {
    public static final dl a;
    public static final ThreadLocal b;
    public static final ArrayList c;

    static {
        dl dlVar = new dl();
        dlVar.r0 = new ArrayList();
        dlVar.u0 = false;
        dlVar.v0 = 0;
        dlVar.s0 = false;
        dlVar.K(new d81(2));
        dlVar.K(new x70());
        dlVar.K(new d81(1));
        a = dlVar;
        b = new ThreadLocal();
        c = new ArrayList();
    }

    public static void a(FrameLayout frameLayout, ak4 ak4Var) {
        ArrayList arrayList = c;
        if (arrayList.contains(frameLayout) || !frameLayout.isLaidOut()) {
            return;
        }
        arrayList.add(frameLayout);
        if (ak4Var == null) {
            ak4Var = a;
        }
        ak4 ak4VarClone = ak4Var.clone();
        ArrayList arrayList2 = (ArrayList) b().getOrDefault(frameLayout, null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((ak4) obj).y(frameLayout);
            }
        }
        ak4VarClone.i(frameLayout, true);
        if (frameLayout.getTag(R.id.transition_current_scene) != null) {
            throw new ClassCastException();
        }
        frameLayout.setTag(R.id.transition_current_scene, null);
        dk4 dk4Var = new dk4();
        dk4Var.R = ak4VarClone;
        dk4Var.S = frameLayout;
        frameLayout.addOnAttachStateChangeListener(dk4Var);
        frameLayout.getViewTreeObserver().addOnPreDrawListener(dk4Var);
    }

    public static tg b() {
        tg tgVar;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (tgVar = (tg) weakReference.get()) != null) {
            return tgVar;
        }
        tg tgVar2 = new tg();
        threadLocal.set(new WeakReference(tgVar2));
        return tgVar2;
    }
}
