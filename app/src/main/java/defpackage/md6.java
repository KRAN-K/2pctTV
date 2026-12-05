package defpackage;

import com.google.mlkit.common.sdkinternal.ModelType;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class md6 {
    public e36 a;
    public boolean b;
    public boolean c;
    public ModelType d;
    public p36 e;
    public int f;
    public byte g;

    public final od6 a() {
        e36 e36Var;
        ModelType modelType;
        p36 p36Var;
        if (this.g == 7 && (e36Var = this.a) != null && (modelType = this.d) != null && (p36Var = this.e) != null) {
            return new od6(e36Var, this.b, this.c, modelType, p36Var, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" errorCode");
        }
        if ((this.g & 1) == 0) {
            sb.append(" shouldLogRoughDownloadTime");
        }
        if ((this.g & 2) == 0) {
            sb.append(" shouldLogExactDownloadTime");
        }
        if (this.d == null) {
            sb.append(" modelType");
        }
        if (this.e == null) {
            sb.append(" downloadStatus");
        }
        if ((this.g & 4) == 0) {
            sb.append(" failureStatusCode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
