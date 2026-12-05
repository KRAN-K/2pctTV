package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface f20 extends zf3 {
    public static final pl a = new pl("camerax.core.camera.useCaseConfigFactory", aw4.class, null);
    public static final pl b = new pl("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class, null);
    public static final pl c = new pl("camerax.core.camera.SessionProcessor", rt3.class, null);
    public static final pl d = new pl("camerax.core.camera.isPostviewSupported", Boolean.class, null);
    public static final pl e = new pl("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class, null);

    default void y() {
        if (b(c, null) != null) {
            throw new ClassCastException();
        }
    }
}
