package defpackage;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.c;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t92 extends fh3 {
    public final /* synthetic */ c a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ u92 c;

    public t92(u92 u92Var, c cVar, MaterialButton materialButton) {
        this.c = u92Var;
        this.a = cVar;
        this.b = materialButton;
    }

    @Override // defpackage.fh3
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    @Override // defpackage.fh3
    public final void b(int i, RecyclerView recyclerView, int i2) {
        kz kzVar = this.a.a;
        u92 u92Var = this.c;
        int iC1 = i < 0 ? ((LinearLayoutManager) u92Var.S0.getLayoutManager()).c1() : ((LinearLayoutManager) u92Var.S0.getLayoutManager()).d1();
        Calendar calendarA = ew4.a(kzVar.R.R);
        calendarA.add(2, iC1);
        u92Var.O0 = new om2(calendarA);
        Calendar calendarA2 = ew4.a(kzVar.R.R);
        calendarA2.add(2, iC1);
        calendarA2.set(5, 1);
        Calendar calendarA3 = ew4.a(calendarA2);
        calendarA3.get(2);
        calendarA3.get(1);
        calendarA3.getMaximum(7);
        calendarA3.getActualMaximum(5);
        calendarA3.getTimeInMillis();
        long timeInMillis = calendarA3.getTimeInMillis();
        Locale locale = Locale.getDefault();
        AtomicReference atomicReference = ew4.a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        this.b.setText(instanceForSkeleton.format(new Date(timeInMillis)));
    }
}
