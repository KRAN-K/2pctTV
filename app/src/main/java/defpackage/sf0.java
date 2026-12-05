package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sf0 {
    public final my4 a;

    public sf0(my4 my4Var) {
        this.a = my4Var;
    }

    public final void a() throws ly4 {
        try {
            ((sf0) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(my4.class).newInstance(this.a)).a();
        } catch (Exception e) {
            if (!(e instanceof ly4)) {
                throw new ly4(e);
            }
            int i = ly4.R;
        }
    }
}
