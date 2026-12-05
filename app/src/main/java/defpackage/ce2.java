package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ce2 extends zd {
    public final vf2 W;
    public final xd2 X;
    public jf2 Y;
    public ArrayList Z;
    public TextView a0;
    public TextView b0;
    public RelativeLayout c0;
    public TextView d0;
    public TextView e0;
    public LinearLayout f0;
    public Button g0;
    public ProgressBar h0;
    public ListView i0;
    public ae2 j0;
    public boolean k0;
    public long l0;
    public final sh m0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ce2(Context context) {
        ContextThemeWrapper contextThemeWrapperD = kk5.d(context, false);
        int iJ = kk5.j(contextThemeWrapperD, R.attr.mediaRouteTheme);
        super(contextThemeWrapperD, iJ == 0 ? kk5.h(contextThemeWrapperD) : iJ);
        this.Y = jf2.c;
        this.m0 = new sh(this, 4);
        this.W = vf2.d(getContext());
        this.X = new xd2(this, 1);
    }

    public final void g(List list) {
        this.l0 = SystemClock.uptimeMillis();
        this.Z.clear();
        this.Z.addAll(list);
        this.j0.notifyDataSetChanged();
        sh shVar = this.m0;
        shVar.removeMessages(3);
        shVar.removeMessages(2);
        if (!list.isEmpty()) {
            j(1);
        } else {
            j(0);
            shVar.sendMessageDelayed(shVar.obtainMessage(2), 5000L);
        }
    }

    public final void h() {
        if (this.k0) {
            this.W.getClass();
            ArrayList arrayList = new ArrayList(vf2.f());
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                tf2 tf2Var = (tf2) arrayList.get(i);
                if (tf2Var.d() || !tf2Var.g || !tf2Var.h(this.Y)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, be2.S);
            if (SystemClock.uptimeMillis() - this.l0 >= 300) {
                g(arrayList);
                return;
            }
            sh shVar = this.m0;
            shVar.removeMessages(1);
            shVar.sendMessageAtTime(shVar.obtainMessage(1, arrayList), this.l0 + 300);
        }
    }

    public final void i(jf2 jf2Var) {
        if (jf2Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.Y.equals(jf2Var)) {
            return;
        }
        this.Y = jf2Var;
        if (this.k0) {
            vf2 vf2Var = this.W;
            xd2 xd2Var = this.X;
            vf2Var.i(xd2Var);
            vf2Var.a(jf2Var, xd2Var, 1);
        }
        h();
    }

    public final void j(int i) {
        if (i == 0) {
            setTitle(R.string.mr_chooser_title);
            this.i0.setVisibility(8);
            this.b0.setVisibility(0);
            this.h0.setVisibility(0);
            this.f0.setVisibility(8);
            this.g0.setVisibility(8);
            this.e0.setVisibility(8);
            this.c0.setVisibility(8);
            return;
        }
        if (i == 1) {
            setTitle(R.string.mr_chooser_title);
            this.i0.setVisibility(0);
            this.b0.setVisibility(8);
            this.h0.setVisibility(8);
            this.f0.setVisibility(8);
            this.g0.setVisibility(8);
            this.e0.setVisibility(8);
            this.c0.setVisibility(8);
            return;
        }
        if (i == 2) {
            setTitle(R.string.mr_chooser_title);
            this.i0.setVisibility(8);
            this.b0.setVisibility(8);
            this.h0.setVisibility(0);
            this.f0.setVisibility(8);
            this.g0.setVisibility(8);
            this.e0.setVisibility(4);
            this.c0.setVisibility(0);
            return;
        }
        if (i != 3) {
            return;
        }
        setTitle(R.string.mr_chooser_zero_routes_found_title);
        this.i0.setVisibility(8);
        this.b0.setVisibility(8);
        this.h0.setVisibility(8);
        this.f0.setVisibility(0);
        this.g0.setVisibility(0);
        this.e0.setVisibility(0);
        this.c0.setVisibility(0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.k0 = true;
        this.W.a(this.Y, this.X, 1);
        h();
        sh shVar = this.m0;
        shVar.removeMessages(2);
        shVar.removeMessages(3);
        shVar.removeMessages(1);
        shVar.sendMessageDelayed(shVar.obtainMessage(2), 5000L);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00af  */
    /* JADX WARN: Code duplicated, block: B:51:0x0149  */
    @Override // defpackage.zd, defpackage.af0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String string;
        boolean z;
        super.onCreate(bundle);
        setContentView(R.layout.mr_chooser_dialog);
        this.Z = new ArrayList();
        this.j0 = new ae2(getContext(), this.Z);
        this.a0 = (TextView) findViewById(R.id.mr_chooser_title);
        this.b0 = (TextView) findViewById(R.id.mr_chooser_searching);
        this.c0 = (RelativeLayout) findViewById(R.id.mr_chooser_wifi_warning_container);
        this.d0 = (TextView) findViewById(R.id.mr_chooser_wifi_warning_description);
        this.e0 = (TextView) findViewById(R.id.mr_chooser_wifi_learn_more);
        this.f0 = (LinearLayout) findViewById(R.id.mr_chooser_ok_button_container);
        this.g0 = (Button) findViewById(R.id.mr_chooser_ok_button);
        this.h0 = (ProgressBar) findViewById(R.id.mr_chooser_search_progress_bar);
        Context context = getContext();
        boolean z2 = false;
        if (f96.a == null) {
            if (f96.c(context)) {
                z = false;
            } else {
                PackageManager packageManager = context.getPackageManager();
                if (f96.e == null) {
                    f96.e = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                }
                if (f96.e.booleanValue() || f96.a(context) || f96.d(context)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            f96.a = Boolean.valueOf(z);
        }
        if (f96.a.booleanValue()) {
            string = context.getString(R.string.mr_chooser_wifi_warning_description_phone);
        } else {
            if (f96.c == null) {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                if (Build.VERSION.SDK_INT >= 30 && sensorManager != null && sensorManager.getDefaultSensor(36) != null) {
                    z2 = true;
                }
                f96.c = Boolean.valueOf(z2);
            }
            if (f96.c.booleanValue()) {
                string = context.getString(R.string.mr_chooser_wifi_warning_description_phone);
            } else if (f96.c(context) || f96.b(context.getResources())) {
                string = context.getString(R.string.mr_chooser_wifi_warning_description_tablet);
            } else if (f96.d(context)) {
                string = context.getString(R.string.mr_chooser_wifi_warning_description_tv);
            } else {
                PackageManager packageManager2 = context.getPackageManager();
                if (f96.e == null) {
                    f96.e = Boolean.valueOf(packageManager2.hasSystemFeature("android.hardware.type.watch"));
                }
                if (f96.e.booleanValue()) {
                    string = context.getString(R.string.mr_chooser_wifi_warning_description_watch);
                } else {
                    string = f96.a(context) ? context.getString(R.string.mr_chooser_wifi_warning_description_car) : context.getString(R.string.mr_chooser_wifi_warning_description_unknown);
                }
            }
        }
        this.d0.setText(string);
        this.e0.setMovementMethod(LinkMovementMethod.getInstance());
        this.g0.setOnClickListener(new i(this, 12));
        ListView listView = (ListView) findViewById(R.id.mr_chooser_list);
        this.i0 = listView;
        listView.setAdapter((ListAdapter) this.j0);
        this.i0.setOnItemClickListener(this.j0);
        this.i0.setEmptyView(findViewById(android.R.id.empty));
        getWindow().setLayout(ik5.a(getContext()), -2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.k0 = false;
        this.W.i(this.X);
        sh shVar = this.m0;
        shVar.removeMessages(1);
        shVar.removeMessages(2);
        shVar.removeMessages(3);
        super.onDetachedFromWindow();
    }

    @Override // defpackage.zd, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.a0.setText(charSequence);
    }

    @Override // defpackage.zd, android.app.Dialog
    public final void setTitle(int i) {
        this.a0.setText(i);
    }
}
