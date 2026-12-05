package defpackage;

import com.google.ads.interactivemedia.v3.impl.data.zzck;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vb0 extends IOException {
    public vb0(int i) {
        super("Illegal clipping: ".concat(i != 0 ? i != 1 ? i != 2 ? zzck.UNKNOWN_CONTENT_TYPE : "start exceeds end" : "not seekable to start" : "invalid period count"));
    }
}
