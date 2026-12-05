package defpackage;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface us1 extends zf3 {
    public static final pl n = new pl("camerax.core.imageOutput.targetAspectRatio", ah.class, null);
    public static final pl o;
    public static final pl p;
    public static final pl q;
    public static final pl r;
    public static final pl s;
    public static final pl t;
    public static final pl u;
    public static final pl v;
    public static final pl w;

    static {
        Class cls = Integer.TYPE;
        o = new pl("camerax.core.imageOutput.targetRotation", cls, null);
        p = new pl("camerax.core.imageOutput.appTargetRotation", cls, null);
        q = new pl("camerax.core.imageOutput.mirrorMode", cls, null);
        r = new pl("camerax.core.imageOutput.targetResolution", Size.class, null);
        s = new pl("camerax.core.imageOutput.defaultResolution", Size.class, null);
        t = new pl("camerax.core.imageOutput.maxResolution", Size.class, null);
        u = new pl("camerax.core.imageOutput.supportedResolutions", List.class, null);
        v = new pl("camerax.core.imageOutput.resolutionSelector", vk3.class, null);
        w = new pl("camerax.core.imageOutput.customOrderedResolutions", List.class, null);
    }

    static void D(us1 us1Var) {
        boolean zH = us1Var.h(n);
        boolean z = ((Size) us1Var.b(r, null)) != null;
        if (zH && z) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (((vk3) us1Var.b(v, null)) != null) {
            if (zH || z) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int w() {
        return ((Integer) b(o, 0)).intValue();
    }
}
