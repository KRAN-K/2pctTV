package org.clipbox.player.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.switchmaterial.SwitchMaterial;
import defpackage.a83;
import defpackage.b83;
import defpackage.c24;
import defpackage.c83;
import defpackage.d83;
import defpackage.d90;
import defpackage.f83;
import defpackage.g62;
import defpackage.n;
import defpackage.p;
import defpackage.pa;
import defpackage.v5;
import defpackage.xv1;
import defpackage.zc;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.PluginsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginsActivity extends zc {
    public static final /* synthetic */ int r0 = 0;
    public LinearLayout q0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, PluginsActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 14));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_plugins);
        View viewFindViewById = findViewById(R.id.pluginsContainer);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (LinearLayout) viewFindViewById;
        pa.a(this);
        ((MaterialToolbar) findViewById(R.id.toolbar)).setNavigationOnClickListener(new d83(this, 0));
        i().a(this, new p(this, 10));
        x();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        x();
    }

    public final View w(int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        LinearLayout linearLayout = this.q0;
        if (linearLayout == null) {
            xv1.q("container");
            throw null;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) linearLayout, false);
        xv1.e(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final void x() {
        LinearLayout linearLayout = this.q0;
        if (linearLayout == null) {
            xv1.q("container");
            throw null;
        }
        linearLayout.removeAllViews();
        int i = R.layout.item_plugin_header;
        TextView textView = (TextView) w(R.layout.item_plugin_header);
        textView.setText(R.string.plugins_section_builtin);
        LinearLayout linearLayout2 = this.q0;
        if (linearLayout2 == null) {
            xv1.q("container");
            throw null;
        }
        linearLayout2.addView(textView);
        int i2 = R.layout.item_plugin_toggle;
        View viewW = w(R.layout.item_plugin_toggle);
        ImageView imageView = (ImageView) viewW.findViewById(R.id.pluginIcon);
        int i3 = R.drawable.ic_extension;
        imageView.setImageResource(R.drawable.ic_extension);
        ((TextView) viewW.findViewById(R.id.pluginTitle)).setText(R.string.plugins_builtin_title);
        ((TextView) viewW.findViewById(R.id.pluginSummary)).setText(R.string.plugins_builtin_summary);
        final SwitchMaterial switchMaterial = (SwitchMaterial) viewW.findViewById(R.id.pluginSwitch);
        SharedPreferences sharedPreferences = getSharedPreferences("clipbox_eng", 0);
        switchMaterial.setChecked(sharedPreferences != null ? sharedPreferences.getBoolean("enabled", true) : true);
        switchMaterial.setOnCheckedChangeListener(new d90(this, 2));
        final int i4 = 0;
        viewW.findViewById(R.id.pluginRow).setOnClickListener(new View.OnClickListener() { // from class: e83
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                SwitchMaterial switchMaterial2 = switchMaterial;
                switch (i5) {
                    case 0:
                        int i6 = PluginsActivity.r0;
                        switchMaterial2.toggle();
                        break;
                    default:
                        int i7 = PluginsActivity.r0;
                        switchMaterial2.toggle();
                        break;
                }
            }
        });
        LinearLayout linearLayout3 = this.q0;
        if (linearLayout3 == null) {
            xv1.q("container");
            throw null;
        }
        linearLayout3.addView(viewW);
        TextView textView2 = (TextView) w(R.layout.item_plugin_header);
        int i5 = R.string.plugins_section_external;
        textView2.setText(R.string.plugins_section_external);
        LinearLayout linearLayout4 = this.q0;
        if (linearLayout4 == null) {
            xv1.q("container");
            throw null;
        }
        linearLayout4.addView(textView2);
        List<a83> listG = c83.g(this);
        if (listG.isEmpty()) {
            String string = getString(R.string.plugins_none);
            xv1.e(string, "getString(...)");
            TextView textView3 = new TextView(this);
            textView3.setTextAppearance(R.style.SettingsRowSummary);
            textView3.setText(string);
            int i6 = (int) (4 * getResources().getDisplayMetrics().density);
            int i7 = i6 * 2;
            textView3.setPadding(i6, i7, i6, i7);
            LinearLayout linearLayout5 = this.q0;
            if (linearLayout5 == null) {
                xv1.q("container");
                throw null;
            }
            linearLayout5.addView(textView3);
        } else {
            for (a83 a83Var : listG) {
                String string2 = a83Var.b;
                String str = a83Var.c;
                if (c24.J(string2)) {
                    string2 = getString(i5);
                    xv1.e(string2, "getString(...)");
                }
                TextView textView4 = (TextView) w(i);
                if (!c24.J(str)) {
                    string2 = getString(R.string.plugins_repo_name_version, string2, str);
                }
                textView4.setText(string2);
                LinearLayout linearLayout6 = this.q0;
                if (linearLayout6 == null) {
                    xv1.q("container");
                    throw null;
                }
                linearLayout6.addView(textView4);
                for (b83 b83Var : a83Var.d) {
                    View viewW2 = w(i2);
                    ((ImageView) viewW2.findViewById(R.id.pluginIcon)).setImageResource(i3);
                    TextView textView5 = (TextView) viewW2.findViewById(R.id.pluginTitle);
                    String str2 = b83Var.b;
                    String str3 = b83Var.c;
                    if (c24.J(str2)) {
                        str2 = b83Var.a;
                    }
                    textView5.setText(str2);
                    TextView textView6 = (TextView) viewW2.findViewById(R.id.pluginSummary);
                    if (c24.J(str3)) {
                        textView6.setVisibility(8);
                    } else {
                        textView6.setVisibility(0);
                        textView6.setText(str3);
                    }
                    final SwitchMaterial switchMaterial2 = (SwitchMaterial) viewW2.findViewById(R.id.pluginSwitch);
                    switchMaterial2.setChecked(b83Var.h);
                    switchMaterial2.setOnCheckedChangeListener(new f83(this, a83Var, b83Var, 0));
                    final int i8 = 1;
                    viewW2.findViewById(R.id.pluginRow).setOnClickListener(new View.OnClickListener() { // from class: e83
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i9 = i8;
                            SwitchMaterial switchMaterial3 = switchMaterial2;
                            switch (i9) {
                                case 0:
                                    int i10 = PluginsActivity.r0;
                                    switchMaterial3.toggle();
                                    break;
                                default:
                                    int i11 = PluginsActivity.r0;
                                    switchMaterial3.toggle();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout7 = this.q0;
                    if (linearLayout7 == null) {
                        xv1.q("container");
                        throw null;
                    }
                    linearLayout7.addView(viewW2);
                    i2 = R.layout.item_plugin_toggle;
                    i3 = R.drawable.ic_extension;
                }
                View viewW3 = w(R.layout.item_plugin_action);
                ((ImageView) viewW3.findViewById(R.id.pluginIcon)).setImageResource(R.drawable.ic_trash);
                ((TextView) viewW3.findViewById(R.id.pluginTitle)).setText(R.string.plugins_remove_repo);
                viewW3.findViewById(R.id.pluginRow).setOnClickListener(new v5(this, a83Var, 12));
                LinearLayout linearLayout8 = this.q0;
                if (linearLayout8 == null) {
                    xv1.q("container");
                    throw null;
                }
                linearLayout8.addView(viewW3);
                i = R.layout.item_plugin_header;
                i2 = R.layout.item_plugin_toggle;
                i5 = R.string.plugins_section_external;
                i3 = R.drawable.ic_extension;
            }
        }
        View viewW4 = w(R.layout.item_plugin_action);
        ((ImageView) viewW4.findViewById(R.id.pluginIcon)).setImageResource(R.drawable.ic_plus);
        ((TextView) viewW4.findViewById(R.id.pluginTitle)).setText(R.string.plugins_add_repo);
        viewW4.findViewById(R.id.pluginRow).setOnClickListener(new d83(this, 1));
        LinearLayout linearLayout9 = this.q0;
        if (linearLayout9 == null) {
            xv1.q("container");
            throw null;
        }
        linearLayout9.addView(viewW4);
    }
}
