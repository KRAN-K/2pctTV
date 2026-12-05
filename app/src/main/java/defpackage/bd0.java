package defpackage;

import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bd0 extends u02 implements df1 {
    public final /* synthetic */ wh3 R;
    public final /* synthetic */ TextView S;
    public final /* synthetic */ ArrayList T;
    public final /* synthetic */ int[] U;
    public final /* synthetic */ float V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd0(wh3 wh3Var, TextView textView, ArrayList arrayList, int[] iArr, float f) {
        super(1);
        this.R = wh3Var;
        this.S = textView;
        this.T = arrayList;
        this.U = iArr;
        this.V = f;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        cd0.c(this.V, ((Number) obj).intValue(), this.R, this.S, this.T, this.U);
        return pu4.a;
    }
}
