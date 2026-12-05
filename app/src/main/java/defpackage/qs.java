package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.widget.SeekBar;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.slider.Slider;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qs extends r71 {
    public final Slider q;
    public final Rect r;

    public qs(Slider slider) {
        super(slider);
        this.r = new Rect();
        this.q = slider;
    }

    @Override // defpackage.r71
    public final int n(float f, float f2) {
        int i = 0;
        while (true) {
            Slider slider = this.q;
            if (i >= slider.getValues().size()) {
                return -1;
            }
            Rect rect = this.r;
            slider.v(i, rect);
            if (rect.contains((int) f, (int) f2)) {
                return i;
            }
            i++;
        }
    }

    @Override // defpackage.r71
    public final void o(ArrayList arrayList) {
        for (int i = 0; i < this.q.getValues().size(); i++) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    @Override // defpackage.r71
    public final boolean s(int i, int i2, Bundle bundle) {
        Slider slider = this.q;
        if (!slider.isEnabled()) {
            return false;
        }
        if (i2 != 4096 && i2 != 8192) {
            if (i2 != 16908349 || bundle == null || !bundle.containsKey(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_PROGRESS_VALUE) || !slider.t(bundle.getFloat(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_PROGRESS_VALUE), i)) {
                return false;
            }
            slider.w();
            slider.postInvalidate();
            p(i);
            return true;
        }
        float fRound = slider.Q0;
        if (fRound == 0.0f) {
            fRound = 1.0f;
        }
        float f = (slider.M0 - slider.L0) / fRound;
        float f2 = 20;
        if (f > f2) {
            fRound *= Math.round(f / f2);
        }
        if (i2 == 8192) {
            fRound = -fRound;
        }
        if (slider.l()) {
            fRound = -fRound;
        }
        if (!slider.t(zj5.a(slider.getValues().get(i).floatValue() + fRound, slider.getValueFrom(), slider.getValueTo()), i)) {
            return false;
        }
        slider.w();
        slider.postInvalidate();
        p(i);
        return true;
    }

    @Override // defpackage.r71
    public final void u(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        String string;
        accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
        Slider slider = this.q;
        List<Float> values = slider.getValues();
        float fFloatValue = values.get(i).floatValue();
        float valueFrom = slider.getValueFrom();
        float valueTo = slider.getValueTo();
        if (slider.isEnabled()) {
            if (fFloatValue > valueFrom) {
                accessibilityNodeInfoCompat.addAction(8192);
            }
            if (fFloatValue < valueTo) {
                accessibilityNodeInfoCompat.addAction(4096);
            }
        }
        accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(1, valueFrom, valueTo, fFloatValue));
        accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
        StringBuilder sb = new StringBuilder();
        if (slider.getContentDescription() != null) {
            sb.append(slider.getContentDescription());
            sb.append(",");
        }
        String strG = slider.g(fFloatValue);
        String string2 = slider.getContext().getString(R.string.material_slider_value);
        if (values.size() > 1) {
            if (i == slider.getValues().size() - 1) {
                string = slider.getContext().getString(R.string.material_slider_range_end);
            } else {
                string = i == 0 ? slider.getContext().getString(R.string.material_slider_range_start) : "";
            }
            string2 = string;
        }
        Locale locale = Locale.US;
        sb.append(string2 + ", " + strG);
        accessibilityNodeInfoCompat.setContentDescription(sb.toString());
        Rect rect = this.r;
        slider.v(i, rect);
        accessibilityNodeInfoCompat.setBoundsInParent(rect);
    }
}
