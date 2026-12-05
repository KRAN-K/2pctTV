package defpackage;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e90 extends v86 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e90(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.v86
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                y94 y94Var = (y94) this.b;
                y94Var.e = true;
                x94 x94Var = (x94) y94Var.f.get();
                if (x94Var != null) {
                    x94Var.a();
                }
                break;
        }
    }

    @Override // defpackage.v86
    public final void b(Typeface typeface, boolean z) {
        switch (this.a) {
            case 0:
                Chip chip = (Chip) this.b;
                h90 h90Var = chip.V;
                chip.setText(h90Var.u1 ? h90Var.w0 : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    y94 y94Var = (y94) this.b;
                    y94Var.e = true;
                    x94 x94Var = (x94) y94Var.f.get();
                    if (x94Var != null) {
                        x94Var.a();
                    }
                    break;
                }
                break;
        }
    }

    private final void d(int i) {
    }
}
