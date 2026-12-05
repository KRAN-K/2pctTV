package defpackage;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jz4 extends x72 {
    public final /* synthetic */ int V;

    public jz4(int i, Class cls, int i2, int i3, int i4) {
        this.V = i4;
        this.R = i;
        this.U = cls;
        this.T = i2;
        this.S = i3;
    }

    @Override // defpackage.x72
    public final Object c(View view) {
        switch (this.V) {
            case 0:
                return Boolean.valueOf(sz4.d(view));
            case 1:
                return sz4.b(view);
            case 2:
                return uz4.b(view);
            default:
                return Boolean.valueOf(sz4.c(view));
        }
    }

    @Override // defpackage.x72
    public final void d(View view, Object obj) {
        switch (this.V) {
            case 0:
                sz4.j(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                sz4.h(view, (CharSequence) obj);
                break;
            case 2:
                uz4.e(view, (CharSequence) obj);
                break;
            default:
                sz4.g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // defpackage.x72
    public final boolean g(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.V) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }
}
