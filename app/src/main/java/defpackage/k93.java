package defpackage;

import android.icu.text.MeasureFormat;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k93 implements Runnable {
    public final /* synthetic */ TextView R;
    public final /* synthetic */ long S;
    public final /* synthetic */ MeasureFormat T;

    public k93(TextView textView, long j, MeasureFormat measureFormat) {
        this.R = textView;
        this.S = j;
        this.T = measureFormat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.R;
        if (textView.isAttachedToWindow()) {
            MeasureFormat measureFormat = this.T;
            long j = this.S;
            textView.setText(o26.c(j, measureFormat));
            if (System.currentTimeMillis() < j) {
                textView.postDelayed(this, 1000L);
            }
        }
    }
}
