package defpackage;

import com.google.mlkit.common.sdkinternal.ModelType;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class od6 {
    public final e36 a;
    public final boolean b;
    public final boolean c;
    public final ModelType d;
    public final p36 e;
    public final int f;

    public od6(e36 e36Var, boolean z, boolean z2, ModelType modelType, p36 p36Var, int i) {
        this.a = e36Var;
        this.b = z;
        this.c = z2;
        this.d = modelType;
        this.e = p36Var;
        this.f = i;
    }

    public static md6 a() {
        md6 md6Var = new md6();
        md6Var.b = false;
        byte b = (byte) (md6Var.g | 1);
        md6Var.c = false;
        byte b2 = (byte) (b | 2);
        md6Var.g = b2;
        ModelType modelType = ModelType.UNKNOWN;
        if (modelType == null) {
            throw new NullPointerException("Null modelType");
        }
        md6Var.d = modelType;
        md6Var.a = e36.NO_ERROR;
        md6Var.e = p36.UNKNOWN_STATUS;
        md6Var.f = 0;
        md6Var.g = (byte) (b2 | 4);
        return md6Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof od6)) {
            return false;
        }
        od6 od6Var = (od6) obj;
        return this.a.equals(od6Var.a) && this.b == od6Var.b && this.c == od6Var.c && this.d.equals(od6Var.d) && this.e.equals(od6Var.e) && this.f == od6Var.f;
    }

    public final int hashCode() {
        return ((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ 2483) * 1000003) ^ (true != this.b ? 1237 : 1231)) * 1000003) ^ (true != this.c ? 1237 : 1231)) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f;
    }

    public final String toString() {
        String string = this.a.toString();
        String string2 = this.d.toString();
        String string3 = this.e.toString();
        StringBuilder sbS = t00.s("RemoteModelLoggingOptions{errorCode=", string, ", tfliteSchemaVersion=NA, shouldLogRoughDownloadTime=");
        sbS.append(this.b);
        sbS.append(", shouldLogExactDownloadTime=");
        sbS.append(this.c);
        sbS.append(", modelType=");
        sbS.append(string2);
        sbS.append(", downloadStatus=");
        sbS.append(string3);
        sbS.append(", failureStatusCode=");
        return sc0.h(sbS, this.f, "}");
    }
}
