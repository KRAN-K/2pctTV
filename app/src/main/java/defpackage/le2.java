package defpackage;

import android.widget.SeekBar;
import androidx.mediarouter.app.d;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class le2 implements SeekBar.OnSeekBarChangeListener {
    public final s4 a = new s4(this, 19);
    public final /* synthetic */ d b;

    public le2(d dVar) {
        this.b = dVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            tf2 tf2Var = (tf2) seekBar.getTag();
            int i2 = d.g1;
            tf2Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        d dVar = this.b;
        if (dVar.D0 != null) {
            dVar.B0.removeCallbacks(this.a);
        }
        dVar.D0 = (tf2) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.B0.postDelayed(this.a, 500L);
    }
}
