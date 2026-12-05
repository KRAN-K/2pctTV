package defpackage;

import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class va2 extends go0 {
    public final int R;

    public va2(IllegalStateException illegalStateException, wa2 wa2Var) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        String diagnosticInfo = null;
        sb.append(wa2Var == null ? null : wa2Var.a);
        super(sb.toString(), illegalStateException);
        int i = lw4.a;
        if (i >= 21 && (illegalStateException instanceof MediaCodec.CodecException)) {
            diagnosticInfo = ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.R = i >= 23 ? illegalStateException instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0 : lw4.u(diagnosticInfo);
    }
}
