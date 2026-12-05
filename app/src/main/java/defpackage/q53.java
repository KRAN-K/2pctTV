package defpackage;

import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.leanback.widget.VerticalGridView;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q53 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ Integer S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ wh3 U;
    public final /* synthetic */ LinearLayout V;
    public final /* synthetic */ int W;
    public final /* synthetic */ float X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ yh3 Z;
    public final /* synthetic */ TextView a0;
    public final /* synthetic */ NestedScrollView b0;
    public final /* synthetic */ VerticalGridView c0;
    public final /* synthetic */ LinearLayout d0;
    public final /* synthetic */ int e0;
    public final /* synthetic */ fq4 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q53(Integer num, PlayerActivity playerActivity, wh3 wh3Var, LinearLayout linearLayout, int i, float f, boolean z, yh3 yh3Var, TextView textView, NestedScrollView nestedScrollView, VerticalGridView verticalGridView, LinearLayout linearLayout2, int i2, fq4 fq4Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = num;
        this.T = playerActivity;
        this.U = wh3Var;
        this.V = linearLayout;
        this.W = i;
        this.X = f;
        this.Y = z;
        this.Z = yh3Var;
        this.a0 = textView;
        this.b0 = nestedScrollView;
        this.c0 = verticalGridView;
        this.d0 = linearLayout2;
        this.e0 = i2;
        this.f0 = fq4Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new q53(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((q53) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objZ;
        Integer seasons;
        fq4 fq4Var = this.f0;
        TextView textView = this.a0;
        yh3 yh3Var = this.Z;
        wh3 wh3Var = this.U;
        LinearLayout linearLayout = this.V;
        PlayerActivity playerActivity = this.T;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        Integer num = this.S;
        try {
            if (i == 0) {
                o56.d(obj);
                me4 me4Var = me4.a;
                int iIntValue = num.intValue();
                this.R = 1;
                objZ = me4.z(iIntValue, "tv", this);
                if (objZ == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                objZ = obj;
            }
            TmdbDetail tmdbDetail = (TmdbDetail) objZ;
            int iIntValue2 = (tmdbDetail == null || (seasons = tmdbDetail.getSeasons()) == null) ? 0 : seasons.intValue();
            if (iIntValue2 > 0 && !playerActivity.isFinishing() && !playerActivity.isDestroyed()) {
                playerActivity.Q1 = iIntValue2;
                int i2 = this.W;
                PlayerActivity.I4(this.X, i2, this.e0, iIntValue2, wh3Var, yh3Var, fq4Var, linearLayout, this.d0, textView, this.b0, this.c0, num, playerActivity, this.Y);
                PlayerActivity.J4(this.X, this.W, this.e0, wh3Var.R, wh3Var, yh3Var, fq4Var, linearLayout, this.d0, textView, this.b0, this.c0, num, playerActivity, this.Y);
            }
        } catch (Throwable th) {
            Log.e("PlayerActivity", "season count failed", th);
        }
        return pu4.a;
    }
}
