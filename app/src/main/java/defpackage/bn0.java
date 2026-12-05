package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface bn0 extends um0 {
    void close();

    long e(in0 in0Var);

    void f(pj4 pj4Var);

    Uri getUri();

    default Map o() {
        return Collections.EMPTY_MAP;
    }
}
