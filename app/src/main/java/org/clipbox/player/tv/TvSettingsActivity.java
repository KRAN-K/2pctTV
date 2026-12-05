package org.clipbox.player.tv;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.leanback.widget.VerticalGridView;
import defpackage.ao4;
import defpackage.as4;
import defpackage.bf1;
import defpackage.c96;
import defpackage.cd2;
import defpackage.cs4;
import defpackage.d76;
import defpackage.ds4;
import defpackage.ea6;
import defpackage.eo0;
import defpackage.es4;
import defpackage.f74;
import defpackage.fs4;
import defpackage.g62;
import defpackage.go4;
import defpackage.gs4;
import defpackage.hs4;
import defpackage.ic0;
import defpackage.ic4;
import defpackage.j73;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.ls4;
import defpackage.mj3;
import defpackage.ms4;
import defpackage.nj3;
import defpackage.ns4;
import defpackage.os4;
import defpackage.p;
import defpackage.pl4;
import defpackage.qw2;
import defpackage.r04;
import defpackage.v01;
import defpackage.v66;
import defpackage.ws4;
import defpackage.x64;
import defpackage.xn4;
import defpackage.xo2;
import defpackage.xv1;
import defpackage.z5;
import defpackage.zc;
import defpackage.zc6;
import defpackage.zr4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.widget.TvNavBar;
import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvSettingsActivity extends zc {
    public static Integer H0 = null;
    public static cs4 I0 = null;
    public static int J0 = -1;
    public final List A0;
    public final List B0;
    public final List C0;
    public pl4 D0;
    public cs4 E0;
    public int F0;
    public int G0;
    public VerticalGridView q0;
    public TvNavBar r0;
    public xo2 t0;
    public int u0;
    public long v0;
    public final List x0;
    public final List y0;
    public final List z0;
    public final ArrayList s0 = new ArrayList();
    public final List w0 = jc0.v(0, 2160, 1440, 1080, 720, 480);

    public TvSettingsActivity() {
        qw2 qw2Var = new qw2(Float.valueOf(0.75f), Integer.valueOf(R.string.settings_size_small));
        Float fValueOf = Float.valueOf(1.0f);
        qw2 qw2Var2 = new qw2(fValueOf, Integer.valueOf(R.string.settings_size_normal));
        Float fValueOf2 = Float.valueOf(1.4f);
        this.x0 = jc0.v(qw2Var, qw2Var2, new qw2(fValueOf2, Integer.valueOf(R.string.settings_size_large)), new qw2(Float.valueOf(1.8f), Integer.valueOf(R.string.settings_size_huge)));
        this.y0 = jc0.v(new qw2(-1, Integer.valueOf(R.string.color_white)), new qw2(-45715, Integer.valueOf(R.string.color_red)), new qw2(-11930, Integer.valueOf(R.string.color_yellow)), new qw2(-11688961, Integer.valueOf(R.string.color_blue)), new qw2(-12723068, Integer.valueOf(R.string.color_green)), new qw2(-5011201, Integer.valueOf(R.string.color_purple)));
        Float fValueOf3 = Float.valueOf(0.85f);
        qw2 qw2Var3 = new qw2(fValueOf3, Integer.valueOf(R.string.tv_poster_small));
        qw2 qw2Var4 = new qw2(fValueOf, Integer.valueOf(R.string.tv_poster_medium));
        Float fValueOf4 = Float.valueOf(1.2f);
        this.z0 = jc0.v(qw2Var3, qw2Var4, new qw2(fValueOf4, Integer.valueOf(R.string.tv_poster_large)), new qw2(fValueOf2, Integer.valueOf(R.string.tv_poster_xlarge)));
        this.A0 = jc0.v(new qw2(Float.valueOf(0.78f), Integer.valueOf(R.string.tv_ui_scale_tiny)), new qw2(fValueOf3, Integer.valueOf(R.string.tv_ui_scale_smaller)), new qw2(Float.valueOf(0.92f), Integer.valueOf(R.string.tv_ui_scale_small)), new qw2(fValueOf, Integer.valueOf(R.string.tv_ui_scale_normal)), new qw2(Float.valueOf(1.1f), Integer.valueOf(R.string.tv_ui_scale_large)), new qw2(fValueOf4, Integer.valueOf(R.string.tv_ui_scale_larger)));
        this.B0 = jc0.v(new qw2(Float.valueOf(0.0f), Integer.valueOf(R.string.tv_blur_off)), new qw2(Float.valueOf(0.45f), Integer.valueOf(R.string.tv_blur_soft)), new qw2(Float.valueOf(0.87f), Integer.valueOf(R.string.tv_blur_normal)), new qw2(Float.valueOf(1.25f), Integer.valueOf(R.string.tv_blur_strong)), new qw2(Float.valueOf(1.7f), Integer.valueOf(R.string.tv_blur_stronger)));
        this.C0 = jc0.v(new qw2(-1, Integer.valueOf(R.string.subtitle_color_white)), new qw2(Integer.valueOf(Color.parseColor("#FFEB3B")), Integer.valueOf(R.string.subtitle_color_yellow)), new qw2(Integer.valueOf(Color.parseColor("#00E5FF")), Integer.valueOf(R.string.subtitle_color_cyan)), new qw2(Integer.valueOf(Color.parseColor("#69F0AE")), Integer.valueOf(R.string.subtitle_color_green)));
        this.E0 = cs4.R;
        this.F0 = -1;
        this.G0 = -1;
    }

    public static int A(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1640863024) {
            return !str.equals("midnight") ? R.string.tv_backdrop_art : R.string.tv_backdrop_midnight;
        }
        if (iHashCode != -891172202) {
            return (iHashCode == 105560318 && str.equals("ocean")) ? R.string.tv_backdrop_ocean : R.string.tv_backdrop_art;
        }
        return !str.equals("sunset") ? R.string.tv_backdrop_art : R.string.tv_backdrop_sunset;
    }

    public static float E(Object obj, Float f) {
        if (obj instanceof Float) {
            return Math.abs(((Number) obj).floatValue() - f.floatValue());
        }
        return xv1.a(obj, f) ? 0.0f : 1.0f;
    }

    public static final void w(TvSettingsActivity tvSettingsActivity, String str, bf1 bf1Var) {
        v01.A(tvSettingsActivity, str, jc0.v(tvSettingsActivity.getString(android.R.string.cancel), tvSettingsActivity.getString(android.R.string.ok)), -1, null, null, null, new z5(bf1Var, tvSettingsActivity), 240);
    }

    public static final String x(TvSettingsActivity tvSettingsActivity, List list, Float f) {
        Object obj;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                float fE = E(((qw2) next).R, f);
                do {
                    Object next2 = it.next();
                    float fE2 = E(((qw2) next2).R, f);
                    if (Float.compare(fE, fE2) > 0) {
                        next = next2;
                        fE = fE2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        qw2 qw2Var = (qw2) obj;
        String string = tvSettingsActivity.getString(qw2Var != null ? ((Number) qw2Var.S).intValue() : R.string.settings_size_normal);
        xv1.e(string, "getString(...)");
        return string;
    }

    public static final void y(TvSettingsActivity tvSettingsActivity, cs4 cs4Var) {
        int selectedPosition;
        if (tvSettingsActivity.E0 == cs4.R) {
            int i = tvSettingsActivity.G0;
            Integer numValueOf = Integer.valueOf(i);
            if (i < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                selectedPosition = numValueOf.intValue();
            } else {
                VerticalGridView verticalGridView = tvSettingsActivity.q0;
                if (verticalGridView == null) {
                    xv1.q("list");
                    throw null;
                }
                selectedPosition = verticalGridView.getSelectedPosition();
            }
            tvSettingsActivity.F0 = selectedPosition;
        }
        tvSettingsActivity.E0 = cs4Var;
        tvSettingsActivity.I();
        tvSettingsActivity.B();
        xo2 xo2Var = tvSettingsActivity.t0;
        if (xo2Var == null) {
            xv1.q("adapter");
            throw null;
        }
        xo2Var.notifyDataSetChanged();
        tvSettingsActivity.D(1);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b A[PHI: r1
  0x001b: PHI (r1v2 java.lang.Integer) = (r1v1 java.lang.Integer), (r1v3 java.lang.Integer) binds: [B:6:0x000b, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void z(TvSettingsActivity tvSettingsActivity) {
        Integer num;
        int i = tvSettingsActivity.G0;
        Integer numValueOf = Integer.valueOf(i);
        if (i < 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            VerticalGridView verticalGridView = tvSettingsActivity.q0;
            if (verticalGridView == null) {
                xv1.q("list");
                throw null;
            }
            int selectedPosition = verticalGridView.getSelectedPosition();
            numValueOf = Integer.valueOf(selectedPosition);
            num = selectedPosition >= 0 ? numValueOf : null;
        }
        H0 = num;
        I0 = tvSettingsActivity.E0;
        J0 = tvSettingsActivity.F0;
        tvSettingsActivity.recreate();
    }

    public final void B() {
        String string;
        ArrayList arrayList = this.s0;
        arrayList.clear();
        nj3 nj3VarD = mj3.d(this);
        int iOrdinal = this.E0.ordinal();
        int i = 10;
        int i2 = 9;
        int i3 = 8;
        int i4 = 7;
        int i5 = 5;
        int i6 = 3;
        int i7 = 2;
        if (iOrdinal == 0) {
            String string2 = getString(R.string.settings_section_account);
            xv1.e(string2, "getString(...)");
            arrayList.add(new es4(string2));
            String string3 = getString(R.string.settings_account);
            xv1.e(string3, "getString(...)");
            int i8 = 13;
            arrayList.add(new ds4(string3, "", R.drawable.ic_account, new ls4(this, i4), new ls4(this, i8)));
            if (nj3VarD.P) {
                String string4 = getString(R.string.settings_section_vpn);
                xv1.e(string4, "getString(...)");
                arrayList.add(new es4(string4));
                f74 f74Var = VpnActivity.u0;
                arrayList.add(new ds4("ZoogVPN", zc6.h(this, zc6.i(this)), R.drawable.ic_shield, ic4.g0, new ms4(this, i8)));
            }
            String string5 = getString(R.string.settings_title);
            xv1.e(string5, "getString(...)");
            arrayList.add(new es4(string5));
            String string6 = getString(R.string.settings_section_general);
            arrayList.add(new ds4(string6, cd2.s(string6, "getString(...)", this, R.string.settings_cat_general_summary, "getString(...)"), R.drawable.ic_tune, ic4.l0, new ms4(this, 23)));
            String string7 = getString(R.string.settings_section_interface);
            arrayList.add(new ds4(string7, cd2.s(string7, "getString(...)", this, R.string.settings_cat_interface_summary, "getString(...)"), R.drawable.ic_display_settings, ic4.m0, new ms4(this, 24)));
            String string8 = getString(R.string.settings_section_player);
            arrayList.add(new ds4(string8, cd2.s(string8, "getString(...)", this, R.string.settings_cat_player_summary, "getString(...)"), R.drawable.ic_play_circle, ic4.Z, new ls4(this, 0)));
            String string9 = getString(R.string.settings_section_subtitles);
            arrayList.add(new ds4(string9, cd2.s(string9, "getString(...)", this, R.string.settings_cat_subtitles_summary, "getString(...)"), R.drawable.ic_subtitles, ic4.a0, new ls4(this, 1)));
            String string10 = getString(R.string.settings_section_reset);
            arrayList.add(new ds4(string10, cd2.s(string10, "getString(...)", this, R.string.settings_cat_reset_summary, "getString(...)"), R.drawable.ic_history, ic4.b0, new ls4(this, i7)));
            String string11 = getString(R.string.settings_section_parental);
            xv1.e(string11, "getString(...)");
            arrayList.add(new es4(string11));
            String string12 = getString(R.string.settings_parental);
            xv1.e(string12, "getString(...)");
            arrayList.add(new ds4(string12, "", R.drawable.ic_shield, new ls4(this, i6), new ls4(this, i5)));
            if (nj3VarD.O) {
                String string13 = getString(R.string.settings_section_support);
                xv1.e(string13, "getString(...)");
                arrayList.add(new es4(string13));
                String string14 = getString(R.string.nav_support);
                arrayList.add(new ds4(string14, cd2.s(string14, "getString(...)", this, R.string.settings_support_summary, "getString(...)"), R.drawable.ic_support, ic4.c0, new ls4(this, 6)));
            }
            String string15 = getString(R.string.attr_section_community);
            xv1.e(string15, "getString(...)");
            arrayList.add(new es4(string15));
            arrayList.add(gs4.a);
            String string16 = getString(R.string.settings_section_advanced);
            xv1.e(string16, "getString(...)");
            arrayList.add(new es4(string16));
            String string17 = getString(R.string.settings_about);
            xv1.e(string17, "getString(...)");
            arrayList.add(new ds4(string17, "", R.drawable.ic_info, ic4.d0, new ls4(this, i3)));
            String string18 = getString(R.string.bug_report_title);
            xv1.e(string18, "getString(...)");
            arrayList.add(new ds4(string18, "", R.drawable.ic_bug_report, ic4.e0, new ls4(this, i2)));
            String string19 = getString(R.string.update_check_button);
            xv1.e(string19, "getString(...)");
            arrayList.add(new ds4(string19, "", R.drawable.ic_update, ic4.f0, new ls4(this, i)));
            String string20 = getString(R.string.settings_app_version);
            xv1.e(string20, "getString(...)");
            String string21 = getString(R.string.about_version_fmt, "1.6.3.2", 1632);
            xv1.e(string21, "getString(...)");
            arrayList.add(new fs4(string20, string21, R.drawable.ic_tag));
            String string22 = getString(R.string.tv_decoder_ceiling);
            xv1.e(string22, "getString(...)");
            int iB = eo0.b();
            Integer numValueOf = Integer.valueOf(iB);
            if (iB <= 0) {
                numValueOf = null;
            }
            if (numValueOf == null || (string = getString(R.string.tv_decoder_height_fmt, Integer.valueOf(numValueOf.intValue()))) == null) {
                string = getString(R.string.tv_decoder_unknown);
            }
            xv1.c(string);
            arrayList.add(new fs4(string22, string, R.drawable.ic_display_settings));
            return;
        }
        if (iOrdinal == 1) {
            String string23 = getString(R.string.settings_group_display);
            xv1.e(string23, "getString(...)");
            arrayList.add(new es4(string23));
            String string24 = getString(R.string.settings_language);
            xv1.e(string24, "getString(...)");
            arrayList.add(new ds4(string24, "", R.drawable.ic_translate, new ls4(this, 11), new ls4(this, 12)));
            String string25 = getString(R.string.settings_group_content);
            xv1.e(string25, "getString(...)");
            arrayList.add(new es4(string25));
            String string26 = getString(R.string.settings_show_adult);
            xv1.e(string26, "getString(...)");
            arrayList.add(new hs4("show_adult", string26, "", R.drawable.ic_explicit, true));
            String string27 = getString(R.string.settings_group_data);
            xv1.e(string27, "getString(...)");
            arrayList.add(new es4(string27));
            String string28 = getString(R.string.settings_wifi_only);
            xv1.e(string28, "getString(...)");
            arrayList.add(new hs4("wifi_only", string28, "", R.drawable.ic_wifi, false));
            String string29 = getString(R.string.settings_data_saver);
            arrayList.add(new hs4("data_saver", string29, cd2.s(string29, "getString(...)", this, R.string.settings_data_saver_summary, "getString(...)"), R.drawable.ic_data_saver, false));
            String string30 = getString(R.string.settings_notifications);
            xv1.e(string30, "getString(...)");
            arrayList.add(new es4(string30));
            String string31 = getString(R.string.settings_notifications);
            xv1.e(string31, "getString(...)");
            arrayList.add(new hs4("notifications_enabled", string31, "", R.drawable.ic_notification, true));
            return;
        }
        int i9 = 22;
        int i10 = 19;
        int i11 = 17;
        if (iOrdinal == 2) {
            String string32 = getString(R.string.settings_section_interface);
            xv1.e(string32, "getString(...)");
            arrayList.add(new es4(string32));
            if ((c96.b(this) ? v66.p(ws4.R) : jc0.v(ws4.R, ws4.S)).size() > 1) {
                String string33 = getString(R.string.settings_interface);
                arrayList.add(new ds4(string33, cd2.s(string33, "getString(...)", this, R.string.settings_interface_summary, "getString(...)"), R.drawable.ic_display_settings, new ls4(this, 14), new ls4(this, 15)));
            }
            String string34 = getString(R.string.tv_ui_scale_title);
            arrayList.add(new ds4(string34, cd2.s(string34, "getString(...)", this, R.string.tv_ui_scale_summary, "getString(...)"), R.drawable.ic_format_size, new ls4(this, 16), new ls4(this, i11)));
            String string35 = getString(R.string.tv_nav_position_title);
            arrayList.add(new ds4(string35, cd2.s(string35, "getString(...)", this, R.string.tv_nav_position_summary, "getString(...)"), R.drawable.ic_menu, new ls4(this, 18), new ls4(this, i10)));
            String string36 = getString(R.string.settings_tv_poster_size);
            arrayList.add(new ds4(string36, cd2.s(string36, "getString(...)", this, R.string.tv_poster_size_summary, "getString(...)"), R.drawable.ic_aspect_ratio, new ls4(this, 20), new ls4(this, 21)));
            String string37 = getString(R.string.tv_card_style_title);
            arrayList.add(new ds4(string37, cd2.s(string37, "getString(...)", this, R.string.tv_card_style_summary, "getString(...)"), R.drawable.ic_aspect_ratio, new ls4(this, i9), new ls4(this, 23)));
            String string38 = getString(R.string.tv_focus_color_title);
            arrayList.add(new ds4(string38, cd2.s(string38, "getString(...)", this, R.string.tv_focus_color_summary, "getString(...)"), R.drawable.ic_palette, new ls4(this, 24), new ls4(this, 25)));
            String string39 = getString(R.string.tv_backdrop_title);
            arrayList.add(new ds4(string39, cd2.s(string39, "getString(...)", this, R.string.tv_backdrop_summary, "getString(...)"), R.drawable.ic_photo_size, new ls4(this, 26), new ls4(this, 27)));
            String string40 = getString(R.string.tv_blur_title);
            arrayList.add(new ds4(string40, cd2.s(string40, "getString(...)", this, R.string.tv_blur_summary, "getString(...)"), R.drawable.ic_palette, new ls4(this, 28), new ls4(this, 29)));
            String string41 = getString(R.string.settings_show_poster_meta);
            arrayList.add(new hs4("show_poster_meta", string41, cd2.s(string41, "getString(...)", this, R.string.settings_show_poster_meta_summary, "getString(...)"), R.drawable.ic_photo_size, true));
            String string42 = getString(R.string.tv_hero_rotate_title);
            arrayList.add(new hs4("tv_hero_rotate", string42, cd2.s(string42, "getString(...)", this, R.string.tv_hero_rotate_summary, "getString(...)"), R.drawable.ic_restart, false));
            return;
        }
        int i12 = 4;
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                if (iOrdinal != 5) {
                    return;
                }
                String string43 = getString(R.string.settings_section_reset);
                xv1.e(string43, "getString(...)");
                arrayList.add(new es4(string43));
                String string44 = getString(R.string.settings_clear_resume);
                xv1.e(string44, "getString(...)");
                arrayList.add(new ds4(string44, "", R.drawable.ic_trash, ic4.i0, new ms4(this, i11)));
                String string45 = getString(R.string.settings_reset_tips);
                xv1.e(string45, "getString(...)");
                arrayList.add(new ds4(string45, "", R.drawable.ic_trash, ic4.j0, new ms4(this, i10)));
                String string46 = getString(R.string.settings_reset_app);
                arrayList.add(new ds4(string46, cd2.s(string46, "getString(...)", this, R.string.settings_reset_app_summary, "getString(...)"), R.drawable.ic_trash, ic4.k0, new ms4(this, i9)));
                return;
            }
            String string47 = getString(R.string.settings_group_sub_auto);
            xv1.e(string47, "getString(...)");
            arrayList.add(new es4(string47));
            String string48 = getString(R.string.settings_auto_enable_subs);
            xv1.e(string48, "getString(...)");
            arrayList.add(new hs4("auto_enable_subtitles", string48, "", R.drawable.ic_subtitles, true));
            String string49 = getString(R.string.settings_pref_sub_lang);
            xv1.e(string49, "getString(...)");
            arrayList.add(new ds4(string49, "", R.drawable.ic_translate, new ms4(this, i4), new ms4(this, i3)));
            String string50 = getString(R.string.settings_subtitle_auto_sync);
            xv1.e(string50, "getString(...)");
            String string51 = getString(d76.c(this) ? R.string.settings_subtitle_auto_sync_summary : R.string.settings_subtitle_auto_sync_summary_light);
            xv1.e(string51, "getString(...)");
            arrayList.add(new hs4("subtitle_auto_sync", string50, string51, R.drawable.ic_stopwatch, true));
            String string52 = getString(R.string.settings_group_sub_look);
            xv1.e(string52, "getString(...)");
            arrayList.add(new es4(string52));
            String string53 = getString(R.string.settings_subtitle_size);
            xv1.e(string53, "getString(...)");
            arrayList.add(new ds4(string53, "", R.drawable.ic_format_size, new ms4(this, i2), new ms4(this, i)));
            String string54 = getString(R.string.settings_subtitle_color);
            xv1.e(string54, "getString(...)");
            arrayList.add(new ds4(string54, "", R.drawable.ic_palette, new ms4(this, 11), new ms4(this, 12)));
            String string55 = getString(R.string.settings_subtitle_bg);
            xv1.e(string55, "getString(...)");
            arrayList.add(new hs4("subtitle_bg", string55, "", R.drawable.ic_format_paint, false));
            String string56 = getString(R.string.settings_subtitle_position);
            xv1.e(string56, "getString(...)");
            arrayList.add(new ds4(string56, "", R.drawable.ic_height, new ms4(this, 14), new ms4(this, 15)));
            return;
        }
        String string57 = getString(R.string.settings_group_picture_sound);
        xv1.e(string57, "getString(...)");
        arrayList.add(new es4(string57));
        String string58 = getString(R.string.settings_resolution);
        xv1.e(string58, "getString(...)");
        arrayList.add(new ds4(string58, "", R.drawable.ic_quality, new ms4(this, 0), new ms4(this, 1)));
        String string59 = getString(R.string.settings_audio_normalize);
        arrayList.add(new hs4("audio_normalize", string59, cd2.s(string59, "getString(...)", this, R.string.settings_audio_normalize_summary, "getString(...)"), R.drawable.ic_audio, false));
        String string60 = getString(R.string.settings_auto_own_language);
        arrayList.add(new hs4("auto_own_language", string60, cd2.s(string60, "getString(...)", this, R.string.settings_auto_own_language_summary, "getString(...)"), R.drawable.ic_translate, false));
        String string61 = getString(R.string.settings_dolby_passthrough);
        arrayList.add(new hs4("dolby_passthrough", string61, cd2.s(string61, "getString(...)", this, R.string.settings_dolby_passthrough_summary, "getString(...)"), R.drawable.ic_audio, false));
        String string62 = getString(R.string.settings_group_sources);
        xv1.e(string62, "getString(...)");
        arrayList.add(new es4(string62));
        String string63 = getString(R.string.settings_fast_load);
        arrayList.add(new hs4("fast_load", string63, cd2.s(string63, "getString(...)", this, R.string.settings_fast_load_summary, "getString(...)"), R.drawable.ic_bolt, true));
        String string64 = getString(R.string.settings_pre_search);
        arrayList.add(new hs4("pre_search", string64, cd2.s(string64, "getString(...)", this, R.string.settings_pre_search_summary, "getString(...)"), R.drawable.ic_search, true));
        String string65 = getString(R.string.settings_preferred_server);
        xv1.e(string65, "getString(...)");
        arrayList.add(new ds4(string65, "", R.drawable.ic_signal, new ms4(this, i7), new ms4(this, i6)));
        String string66 = getString(R.string.settings_autoplay);
        arrayList.add(new hs4("autoplay_next", string66, cd2.s(string66, "getString(...)", this, R.string.settings_autoplay_summary, "getString(...)"), R.drawable.ic_playlist_play, true));
        String string67 = getString(R.string.settings_static_sources);
        xv1.e(string67, "getString(...)");
        arrayList.add(new hs4("static_sources", string67, "", R.drawable.ic_cloud, false));
        String string68 = getString(R.string.settings_plugins);
        arrayList.add(new ds4(string68, cd2.s(string68, "getString(...)", this, R.string.settings_plugins_summary, "getString(...)"), R.drawable.ic_extension, ic4.h0, new ms4(this, i12)));
        String string69 = getString(R.string.settings_group_episodes);
        xv1.e(string69, "getString(...)");
        arrayList.add(new es4(string69));
        String string70 = getString(R.string.settings_next_episode);
        arrayList.add(new hs4("autoplay_next_episode", string70, cd2.s(string70, "getString(...)", this, R.string.settings_next_episode_summary, "getString(...)"), R.drawable.ic_skip_next, true));
        String string71 = getString(R.string.settings_skip_credits);
        xv1.e(string71, "getString(...)");
        arrayList.add(new ds4(string71, "", R.drawable.ic_stopwatch, new ms4(this, i5), new ms4(this, 6)));
        String string72 = getString(R.string.settings_still_watching);
        arrayList.add(new hs4("still_watching_check", string72, cd2.s(string72, "getString(...)", this, R.string.settings_still_watching_summary, "getString(...)"), R.drawable.ic_visibility, true));
        String string73 = getString(R.string.settings_resume);
        arrayList.add(new hs4("resume_playback", string73, cd2.s(string73, "getString(...)", this, R.string.settings_resume_summary, "getString(...)"), R.drawable.ic_clock, true));
        String string74 = getString(R.string.settings_auto_resume);
        arrayList.add(new hs4("auto_resume", string74, cd2.s(string74, "getString(...)", this, R.string.settings_auto_resume_summary, "getString(...)"), R.drawable.ic_history, true));
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 26 && getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            String string75 = getString(R.string.settings_group_controls);
            xv1.e(string75, "getString(...)");
            arrayList.add(new es4(string75));
        }
        if (i13 < 26 || !getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            return;
        }
        String string76 = getString(R.string.settings_auto_pip);
        xv1.e(string76, "getString(...)");
        arrayList.add(new hs4("auto_pip", string76, "", R.drawable.ic_pip, true));
    }

    public final boolean C() {
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView != null) {
            return verticalGridView.post(new zr4(this, 1));
        }
        xv1.q("list");
        throw null;
    }

    public final void D(int i) {
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView.setSelectedPosition(i);
        VerticalGridView verticalGridView2 = this.q0;
        if (verticalGridView2 != null) {
            verticalGridView2.post(new as4(i, 1, this));
        } else {
            xv1.q("list");
            throw null;
        }
    }

    public final ArrayList F() {
        List listP = v66.p(new qw2(null, getString(R.string.settings_preferred_server_auto)));
        List listD = r04.d(this);
        ArrayList arrayList = new ArrayList(kc0.B(listD, 10));
        int i = 0;
        for (Object obj : listD) {
            int i2 = i + 1;
            if (i < 0) {
                jc0.A();
                throw null;
            }
            arrayList.add(new qw2((String) obj, getString(R.string.server_name_fmt, Integer.valueOf(i2))));
            i = i2;
        }
        return ic0.i0(arrayList, listP);
    }

    public final void G() {
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("list");
            throw null;
        }
        int selectedPosition = verticalGridView.getSelectedPosition();
        boolean z = xn4.a;
        View currentFocus = getCurrentFocus();
        VerticalGridView verticalGridView2 = this.q0;
        if (verticalGridView2 == null) {
            xv1.q("list");
            throw null;
        }
        boolean zO = xn4.o(currentFocus, verticalGridView2);
        B();
        xo2 xo2Var = this.t0;
        if (xo2Var == null) {
            xv1.q("adapter");
            throw null;
        }
        xo2Var.notifyDataSetChanged();
        if (selectedPosition < 0 || selectedPosition >= this.s0.size()) {
            return;
        }
        VerticalGridView verticalGridView3 = this.q0;
        if (verticalGridView3 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView3.setSelectedPosition(selectedPosition);
        if (zO) {
            VerticalGridView verticalGridView4 = this.q0;
            if (verticalGridView4 != null) {
                verticalGridView4.post(new as4(selectedPosition, 0, this));
            } else {
                xv1.q("list");
                throw null;
            }
        }
    }

    public final String H(int i) {
        String string;
        if (i == 0) {
            string = getString(R.string.settings_resolution_auto);
        } else if (i == 1440) {
            string = "1440p";
        } else if (i != 2160) {
            string = i + "p";
        } else {
            string = "4K";
        }
        xv1.c(string);
        return string;
    }

    public final void I() {
        String string;
        TextView textView = (TextView) findViewById(R.id.tvSettingsTitle);
        if (textView == null) {
            return;
        }
        int iOrdinal = this.E0.ordinal();
        if (iOrdinal == 0) {
            string = getString(R.string.settings_title);
            xv1.e(string, "getString(...)");
        } else if (iOrdinal == 1) {
            string = getString(R.string.settings_section_general);
            xv1.e(string, "getString(...)");
        } else if (iOrdinal == 2) {
            string = getString(R.string.settings_section_interface);
            xv1.e(string, "getString(...)");
        } else if (iOrdinal == 3) {
            string = getString(R.string.settings_section_player);
            xv1.e(string, "getString(...)");
        } else if (iOrdinal == 4) {
            string = getString(R.string.settings_section_subtitles);
            xv1.e(string, "getString(...)");
        } else {
            if (iOrdinal != 5) {
                throw new ke0();
            }
            string = getString(R.string.settings_section_reset);
            xv1.e(string, "getString(...)");
        }
        textView.setText(string);
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new go4(1, this, TvSettingsActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 6));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        xv1.f(keyEvent, "event");
        if (keyEvent.getAction() == 0) {
            boolean z = xn4.a;
            View currentFocus = getCurrentFocus();
            TvNavBar tvNavBar = this.r0;
            if (tvNavBar == null) {
                xv1.q("nav");
                throw null;
            }
            boolean zO = xn4.o(currentFocus, tvNavBar);
            TvNavBar tvNavBar2 = this.r0;
            if (tvNavBar2 == null) {
                xv1.q("nav");
                throw null;
            }
            if (tvNavBar2.h(keyEvent, getCurrentFocus(), new ns4(this, 0), new ms4(this, 25)).ordinal() != 1) {
                int keyCode = keyEvent.getKeyCode();
                int i = 19;
                if (keyCode != 19) {
                    if (keyCode == 20 && zO) {
                        return C();
                    }
                } else if (!zO) {
                    VerticalGridView verticalGridView = this.q0;
                    if (verticalGridView == null) {
                        xv1.q("list");
                        throw null;
                    }
                    if (verticalGridView.getSelectedPosition() <= 1) {
                        TvNavBar tvNavBar3 = this.r0;
                        if (tvNavBar3 == null) {
                            xv1.q("nav");
                            throw null;
                        }
                        if (!tvNavBar3.s0 && !tvNavBar3.f()) {
                            tvNavBar3.post(new j73(tvNavBar3, i));
                            return true;
                        }
                    }
                }
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int iIntValue;
        super.onCreate(bundle);
        int i = 1;
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        } else {
            getWindow().setFlags(512, 512);
        }
        setContentView(R.layout.tv_activity_settings);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        View viewFindViewById = findViewById(R.id.tvSettingsList);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (VerticalGridView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvNav);
        xv1.e(viewFindViewById2, "findViewById(...)");
        TvNavBar tvNavBar = (TvNavBar) viewFindViewById2;
        this.r0 = tvNavBar;
        View viewFindViewById3 = findViewById(R.id.tvSettingsTitle);
        xv1.e(viewFindViewById3, "findViewById(...)");
        tvNavBar.j((TextView) viewFindViewById3);
        TvNavBar tvNavBar2 = this.r0;
        if (tvNavBar2 == null) {
            xv1.q("nav");
            throw null;
        }
        View viewFindViewById4 = findViewById(R.id.tvSettingsTitle);
        Object parent = viewFindViewById4 != null ? viewFindViewById4.getParent() : null;
        tvNavBar2.g(parent instanceof View ? (View) parent : null);
        ImageView imageView = (ImageView) findViewById(R.id.tvBackdrop);
        ao4 ao4Var = ao4.a;
        Bitmap bitmapE = ao4.e();
        if (bitmapE != null) {
            imageView.setImageBitmap(bitmapE);
        }
        pl4 pl4Var = new pl4(imageView, 7);
        ao4.a(pl4Var);
        this.D0 = pl4Var;
        TvNavBar tvNavBar3 = this.r0;
        if (tvNavBar3 == null) {
            xv1.q("nav");
            throw null;
        }
        tvNavBar3.l(ea6.a(), "settings", null, new ns4(this, i));
        xo2 xo2Var = new xo2(this, 4);
        this.t0 = xo2Var;
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView.setAdapter(xo2Var);
        VerticalGridView verticalGridView2 = this.q0;
        if (verticalGridView2 == null) {
            xv1.q("list");
            throw null;
        }
        int i2 = 0;
        verticalGridView2.setFocusable(false);
        VerticalGridView verticalGridView3 = this.q0;
        if (verticalGridView3 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView3.setFocusableInTouchMode(false);
        VerticalGridView verticalGridView4 = this.q0;
        if (verticalGridView4 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView4.setDescendantFocusability(262144);
        VerticalGridView verticalGridView5 = this.q0;
        if (verticalGridView5 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView5.setWindowAlignment(3);
        VerticalGridView verticalGridView6 = this.q0;
        if (verticalGridView6 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView6.setWindowAlignmentOffsetPercent(25.0f);
        VerticalGridView verticalGridView7 = this.q0;
        if (verticalGridView7 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView7.setItemAlignmentOffsetPercent(0.0f);
        VerticalGridView verticalGridView8 = this.q0;
        if (verticalGridView8 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView8.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.tv_safe_vertical));
        VerticalGridView verticalGridView9 = this.q0;
        if (verticalGridView9 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView9.j(new os4());
        cs4 cs4Var = I0;
        if (cs4Var == null) {
            cs4Var = null;
        }
        if (cs4Var != null) {
            this.E0 = cs4Var;
            this.F0 = J0;
        }
        I0 = null;
        I();
        G();
        Integer num = H0;
        if (num == null || (iIntValue = num.intValue()) < 0 || iIntValue >= this.s0.size()) {
            num = null;
        }
        H0 = null;
        if (num != null) {
            D(num.intValue());
        } else {
            VerticalGridView verticalGridView10 = this.q0;
            if (verticalGridView10 == null) {
                xv1.q("list");
                throw null;
            }
            verticalGridView10.post(new zr4(this, i2));
        }
        i().a(this, new p(this, 23));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        pl4 pl4Var = this.D0;
        if (pl4Var != null) {
            ao4 ao4Var = ao4.a;
            ao4.i(pl4Var);
        }
        this.D0 = null;
        super.onDestroy();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        super.onPause();
        x64 x64Var = x64.a;
        x64.r(this);
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        TvNavBar tvNavBar = this.r0;
        if (tvNavBar != null) {
            if (tvNavBar == null) {
                xv1.q("nav");
                throw null;
            }
            tvNavBar.i();
        }
        G();
    }
}
