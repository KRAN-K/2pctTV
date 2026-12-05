package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.tv.widget.TvPanel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class la6 {
    public static final void a(WorkDatabase workDatabase, hg0 hg0Var, x55 x55Var) {
        int i;
        xv1.f(workDatabase, "workDatabase");
        xv1.f(hg0Var, "configuration");
        ArrayList arrayListX = jc0.x(x55Var);
        int i2 = 0;
        while (!arrayListX.isEmpty()) {
            List list = ((x55) oc0.I(arrayListX)).e;
            xv1.e(list, "current.work");
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (!((o65) it.next()).b.j.h.isEmpty() && (i = i + 1) < 0) {
                        jc0.z();
                        throw null;
                    }
                }
            }
            i2 += i;
        }
        if (i2 == 0) {
            return;
        }
        r65 r65VarT = workDatabase.t();
        r65VarT.getClass();
        gn3 gn3VarF = gn3.f(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = r65VarT.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(gn3VarF);
        try {
            int i3 = cursorM.moveToFirst() ? cursorM.getInt(0) : 0;
            cursorM.close();
            gn3VarF.k();
            int i4 = hg0Var.c;
            if (i3 + i2 > i4) {
                throw new IllegalArgumentException(sc0.h(sc0.k(i4, i3, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: "), i2, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
            }
        } catch (Throwable th) {
            cursorM.close();
            gn3VarF.k();
            throw th;
        }
    }

    public static final void b(int i, View view) {
        if (view instanceof TvPanel) {
            ((TvPanel) view).setSolidColor(Integer.valueOf(i));
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                xv1.e(childAt, "getChildAt(...)");
                b(i, childAt);
            }
        }
    }
}
