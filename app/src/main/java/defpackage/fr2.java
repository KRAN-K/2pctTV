package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fr2 {
    public final Bundle a;
    public IconCompat b;
    public final qj3[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final CharSequence g;
    public final PendingIntent h;

    public fr2(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        this(i != 0 ? IconCompat.d(null, "", i) : null, charSequence, pendingIntent, new Bundle(), null, null, true, true);
    }

    public final IconCompat a() {
        int i;
        if (this.b == null && (i = this.f) != 0) {
            this.b = IconCompat.d(null, "", i);
        }
        return this.b;
    }

    public fr2(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, qj3[] qj3VarArr, qj3[] qj3VarArr2, boolean z, boolean z2) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int i = iconCompat.a;
            if ((i == -1 ? dr1.c(iconCompat.b) : i) == 2) {
                this.f = iconCompat.e();
            }
        }
        this.g = mr2.b(charSequence);
        this.h = pendingIntent;
        this.a = bundle == null ? new Bundle() : bundle;
        this.c = qj3VarArr;
        this.d = z;
        this.e = z2;
    }
}
