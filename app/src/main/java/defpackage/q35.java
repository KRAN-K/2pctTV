package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q35 extends pc {
    @Override // defpackage.qc
    public final boolean b() {
        if (!super.b() || !bd6.d("MULTI_PROCESS")) {
            return false;
        }
        int i = o35.a;
        if (r35.c.b()) {
            return s35.a.getStatics().isMultiProcessEnabled();
        }
        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }
}
