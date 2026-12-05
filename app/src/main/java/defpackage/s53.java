package defpackage;

import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.leanback.widget.VerticalGridView;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s53 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ Integer S;
    public final /* synthetic */ int T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ wh3 V;
    public final /* synthetic */ LinearLayout W;
    public final /* synthetic */ VerticalGridView X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ NestedScrollView a0;
    public final /* synthetic */ TextView b0;
    public final /* synthetic */ LinearLayout c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ fq4 e0;
    public final /* synthetic */ float f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s53(Integer num, int i, PlayerActivity playerActivity, wh3 wh3Var, LinearLayout linearLayout, VerticalGridView verticalGridView, int i2, int i3, NestedScrollView nestedScrollView, TextView textView, LinearLayout linearLayout2, boolean z, fq4 fq4Var, float f, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = num;
        this.T = i;
        this.U = playerActivity;
        this.V = wh3Var;
        this.W = linearLayout;
        this.X = verticalGridView;
        this.Y = i2;
        this.Z = i3;
        this.a0 = nestedScrollView;
        this.b0 = textView;
        this.c0 = linearLayout2;
        this.d0 = z;
        this.e0 = fq4Var;
        this.f0 = f;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new s53(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((s53) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i;
        Object objG0;
        tk0 tk0Var = tk0.R;
        int i2 = this.R;
        wh3 wh3Var = this.V;
        PlayerActivity playerActivity = this.U;
        int i3 = this.T;
        try {
            if (i2 == 0) {
                o56.d(obj);
                me4 me4Var = me4.a;
                int iIntValue = this.S.intValue();
                this.R = 1;
                objG0 = me4Var.G0(iIntValue, i3, this);
                if (objG0 == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                objG0 = obj;
            }
            List list = (List) objG0;
            v01.v(playerActivity, list);
            if (wh3Var.R == i3) {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        i = i3;
                                                        try {
                                                            PlayerActivity.d0(this.W, playerActivity, this.X, wh3Var, this.Y, this.Z, this.a0, this.b0, this.c0, this.S, this.d0, this.e0, this.f0, list);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            Log.e("PlayerActivity", "episode list failed", th);
                                                            if (wh3Var.R == i) {
                                                                PlayerActivity.L4(this.b0, this.a0, this.X, playerActivity.getString(R.string.episode_picker_empty));
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        i = i3;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i = i3;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                i = i3;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            i = i3;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        i = i3;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    i = i3;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                i = i3;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            i = i3;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        i = i3;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    i = i3;
                }
            }
        } catch (Throwable th12) {
            th = th12;
            i = i3;
        }
        return pu4.a;
    }
}
