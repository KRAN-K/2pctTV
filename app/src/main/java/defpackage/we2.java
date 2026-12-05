package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class we2 extends zd {
    public final vf2 W;
    public final xd2 X;
    public final Context Y;
    public jf2 Z;
    public ArrayList a0;
    public ve2 b0;
    public RecyclerView c0;
    public boolean d0;
    public tf2 e0;
    public final long f0;
    public long g0;
    public final sh h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public we2(Context context) {
        ContextThemeWrapper contextThemeWrapperD = kk5.d(context, false);
        int iJ = kk5.j(contextThemeWrapperD, R.attr.mediaRouteTheme);
        super(contextThemeWrapperD, iJ == 0 ? kk5.h(contextThemeWrapperD) : iJ);
        this.Z = jf2.c;
        this.h0 = new sh(this, 5);
        Context context2 = getContext();
        this.W = vf2.d(context2);
        this.X = new xd2(this, 3);
        this.Y = context2;
        this.f0 = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void g() {
        if (this.e0 == null && this.d0) {
            this.W.getClass();
            ArrayList arrayList = new ArrayList(vf2.f());
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                tf2 tf2Var = (tf2) arrayList.get(i);
                if (tf2Var.d() || !tf2Var.g || !tf2Var.h(this.Z)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, be2.T);
            long jUptimeMillis = SystemClock.uptimeMillis() - this.g0;
            long j = this.f0;
            if (jUptimeMillis < j) {
                sh shVar = this.h0;
                shVar.removeMessages(1);
                shVar.sendMessageAtTime(shVar.obtainMessage(1, arrayList), this.g0 + j);
            } else {
                this.g0 = SystemClock.uptimeMillis();
                this.a0.clear();
                this.a0.addAll(arrayList);
                this.b0.a();
            }
        }
    }

    public final void h(jf2 jf2Var) {
        if (jf2Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.Z.equals(jf2Var)) {
            return;
        }
        this.Z = jf2Var;
        if (this.d0) {
            vf2 vf2Var = this.W;
            xd2 xd2Var = this.X;
            vf2Var.i(xd2Var);
            vf2Var.a(jf2Var, xd2Var, 1);
        }
        g();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d0 = true;
        this.W.a(this.Z, this.X, 1);
        g();
    }

    @Override // defpackage.zd, defpackage.af0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.Y;
        decorView.setBackgroundColor(hj0.a(context, kk5.k(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.a0 = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new w3(this, 4));
        this.b0 = new ve2(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.c0 = recyclerView;
        recyclerView.setAdapter(this.b0);
        this.c0.setLayoutManager(new LinearLayoutManager(1));
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : ik5.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d0 = false;
        this.W.i(this.X);
        this.h0.removeMessages(1);
    }
}
