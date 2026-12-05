package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pm2 extends BaseAdapter {
    public static final int U = ew4.c(null).getMaximum(4);
    public static final int V = (ew4.c(null).getMaximum(7) + ew4.c(null).getMaximum(5)) - 1;
    public final om2 R;
    public t65 S;
    public final kz T;

    public pm2(om2 om2Var, kz kzVar) {
        this.R = om2Var;
        this.T = kzVar;
        throw null;
    }

    public final int a() {
        int firstDayOfWeek = this.T.V;
        om2 om2Var = this.R;
        Calendar calendar = om2Var.R;
        int i = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i2 = i - firstDayOfWeek;
        return i2 < 0 ? i2 + om2Var.U : i2;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        if (i < a() || i > c()) {
            return null;
        }
        int iA = (i - a()) + 1;
        Calendar calendarA = ew4.a(this.R.R);
        calendarA.set(5, iA);
        return Long.valueOf(calendarA.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.R.V) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return V;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.R.U;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.S == null) {
            this.S = new t65(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i - a();
        if (iA >= 0) {
            om2 om2Var = this.R;
            if (iA >= om2Var.V) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                textView.setTag(om2Var);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(iA + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        if (getItem(i) == null || textView == null) {
            return textView;
        }
        textView.getContext();
        ew4.b().getTimeInMillis();
        throw null;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
