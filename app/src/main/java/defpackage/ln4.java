package defpackage;

import androidx.recyclerview.widget.c;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ln4 {
    public final String a;
    public final c b;
    public final int c;
    public final boolean d;
    public int e;

    public ln4(String str, c cVar, int i, int i2, int i3) {
        i = (i3 & 4) != 0 ? R.dimen.tv_rail_height_poster : i;
        boolean z = (i3 & 8) == 0;
        i2 = (i3 & 16) != 0 ? 0 : i2;
        this.a = str;
        this.b = cVar;
        this.c = i;
        this.d = z;
        this.e = i2;
    }
}
