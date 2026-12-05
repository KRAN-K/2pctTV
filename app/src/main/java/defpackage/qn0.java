package defpackage;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qn0 extends BaseAdapter {
    public static final int U;
    public final Calendar R;
    public final int S;
    public final int T;

    static {
        U = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public qn0() {
        Calendar calendarC = ew4.c(null);
        this.R = calendarC;
        this.S = calendarC.getMaximum(7);
        this.T = calendarC.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.S;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        int i2 = this.S;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.T;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i2 = i + this.T;
        int i3 = this.S;
        if (i2 > i3) {
            i2 -= i3;
        }
        Calendar calendar = this.R;
        calendar.set(7, i2);
        textView.setText(calendar.getDisplayName(7, U, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public qn0(int i) {
        Calendar calendarC = ew4.c(null);
        this.R = calendarC;
        this.S = calendarC.getMaximum(7);
        this.T = i;
    }
}
