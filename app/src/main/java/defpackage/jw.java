package defpackage;

import android.view.View;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jw implements Comparator {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    public /* synthetic */ jw(int i, int i2) {
        this.R = i2;
        this.S = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                View view = (View) obj;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int width = (view.getWidth() / 2) + iArr[0];
                int i = this.S;
                Integer numValueOf = Integer.valueOf(Math.abs(width - i));
                View view2 = (View) obj2;
                int[] iArr2 = new int[2];
                view2.getLocationOnScreen(iArr2);
                return d76.b(numValueOf, Integer.valueOf(Math.abs(((view2.getWidth() / 2) + iArr2[0]) - i)));
            default:
                int iP = z81.p((w02) obj2);
                int i2 = this.S;
                return d76.b(Integer.valueOf(Math.min(iP, i2)), Integer.valueOf(Math.min(z81.p((w02) obj), i2)));
        }
    }
}
