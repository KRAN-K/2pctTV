package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAboutActivity;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvSettingsActivity;
import org.clipbox.player.ui.SupportActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ls4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvSettingsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ls4(TvSettingsActivity tvSettingsActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvSettingsActivity;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0224  */
    /* JADX WARN: Code duplicated, block: B:58:0x0226  */
    /* JADX WARN: Code duplicated, block: B:62:0x0244 A[LOOP:5: B:60:0x023e->B:62:0x0244, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0336  */
    /* JADX WARN: Code duplicated, block: B:99:0x0354 A[LOOP:8: B:97:0x034e->B:99:0x0354, LOOP_END] */
    @Override // defpackage.bf1
    public final Object invoke() {
        int i;
        Object next;
        ArrayList arrayList;
        Iterator it;
        Object obj;
        int i2;
        ArrayList arrayList2;
        Iterator it2;
        ln3 ln3Var;
        Object next2;
        int i3 = this.R;
        int i4 = R.string.tv_nav_position_side;
        int i5 = 4;
        int i6 = R.string.tv_card_style_wide;
        int i7 = -1;
        boolean z = true;
        pu4 pu4Var = pu4.a;
        TvSettingsActivity tvSettingsActivity = this.S;
        switch (i3) {
            case 0:
                TvSettingsActivity.y(tvSettingsActivity, cs4.U);
                return pu4Var;
            case 1:
                TvSettingsActivity.y(tvSettingsActivity, cs4.V);
                return pu4Var;
            case 2:
                TvSettingsActivity.y(tvSettingsActivity, cs4.W);
                return pu4Var;
            case 3:
                List list = ix2.a;
                int iJ = ix2.j(tvSettingsActivity);
                if (iJ < 0 || !ix2.f(tvSettingsActivity)) {
                    String string = tvSettingsActivity.getString(R.string.settings_parental_off);
                    xv1.e(string, "getString(...)");
                    return string;
                }
                String string2 = tvSettingsActivity.getString(R.string.parental_age_fmt, Integer.valueOf(iJ));
                xv1.e(string2, "getString(...)");
                return string2;
            case 4:
                Integer num = TvSettingsActivity.H0;
                tvSettingsActivity.G();
                return pu4Var;
            case 5:
                ls4 ls4Var = new ls4(tvSettingsActivity, i5);
                ic3 ic3Var = ic3.a;
                if (ic3.b(tvSettingsActivity) >= 0) {
                    oi1.p(tvSettingsActivity, null, new ko4(tvSettingsActivity, ls4Var, 3), 6);
                } else {
                    List list2 = ix2.a;
                    if (ix2.f(tvSettingsActivity)) {
                        HashMap map = eq4.a;
                        String string3 = tvSettingsActivity.getString(R.string.parental_enter_pin);
                        xv1.e(string3, "getString(...)");
                        eq4.a(tvSettingsActivity, string3, null, null, new z5(tvSettingsActivity, ls4Var, 19));
                    } else {
                        oi1.d(tvSettingsActivity, ls4Var);
                    }
                }
                return pu4Var;
            case 6:
                int i8 = SupportActivity.v0;
                tvSettingsActivity.startActivity(new Intent(tvSettingsActivity, (Class<?>) SupportActivity.class));
                return pu4Var;
            case 7:
                List list3 = tb3.a;
                xb3 xb3VarL = tb3.l(tvSettingsActivity);
                return ic0.a0(ic0.O(yg.v(new String[]{xb3VarL != null ? xb3VarL.b : null, j93.a.i0(tvSettingsActivity)})), " · ", null, null, null, 62);
            case 8:
                tvSettingsActivity.startActivity(new Intent(tvSettingsActivity, (Class<?>) TvAboutActivity.class));
                return pu4Var;
            case 9:
                j46.b(tvSettingsActivity);
                return pu4Var;
            case 10:
                ub6.a(tvSettingsActivity, true);
                return pu4Var;
            case 11:
                Integer num2 = TvSettingsActivity.H0;
                j93 j93Var = j93.a;
                String strB = j93.B(tvSettingsActivity);
                if (!strB.equals("system") && g62.a.contains(strB)) {
                    return g62.c(strB);
                }
                String string4 = tvSettingsActivity.getString(R.string.settings_lang_system);
                xv1.e(string4, "getString(...)");
                return string4;
            case 12:
                Integer num3 = TvSettingsActivity.H0;
                ArrayList arrayListI0 = ic0.i0(g62.a, v66.p("system"));
                ArrayList arrayList3 = new ArrayList(kc0.B(arrayListI0, 10));
                int size = arrayListI0.size();
                int i9 = 0;
                while (true) {
                    TvSettingsActivity tvSettingsActivity2 = this.S;
                    if (i9 >= size) {
                        j93 j93Var2 = j93.a;
                        String strB2 = j93.B(tvSettingsActivity2);
                        String str = arrayListI0.contains(strB2) ? strB2 : "system";
                        String string5 = tvSettingsActivity2.getString(R.string.settings_language);
                        xv1.e(string5, "getString(...)");
                        v01.A(tvSettingsActivity2, string5, arrayList3, arrayListI0.indexOf(str), null, null, null, new ps4(tvSettingsActivity2, arrayListI0, 1), 240);
                        return pu4Var;
                    }
                    Object obj2 = arrayListI0.get(i9);
                    i9++;
                    String str2 = (String) obj2;
                    arrayList3.add(xv1.a(str2, "system") ? tvSettingsActivity2.getString(R.string.settings_lang_system) : g62.c(str2));
                }
                break;
            case 13:
                tvSettingsActivity.startActivity(new Intent(tvSettingsActivity, (Class<?>) TvAccountActivity.class));
                return pu4Var;
            case 14:
                return wa6.g(tvSettingsActivity, wa6.f(tvSettingsActivity));
            case 15:
                Integer num4 = TvSettingsActivity.H0;
                TvSettingsActivity tvSettingsActivity3 = this.S;
                List<ws4> listP = c96.b(tvSettingsActivity3) ? v66.p(ws4.R) : jc0.v(ws4.R, ws4.S);
                String string6 = tvSettingsActivity3.getString(R.string.settings_interface);
                xv1.e(string6, "getString(...)");
                ArrayList arrayList4 = new ArrayList(kc0.B(listP, 10));
                for (ws4 ws4Var : listP) {
                    xv1.f(ws4Var, "layout");
                    int iOrdinal = ws4Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.tv_modern_layout;
                    } else {
                        if (iOrdinal != 1) {
                            throw new ke0();
                        }
                        i = R.string.tv_phone_layout;
                    }
                    String string7 = tvSettingsActivity3.getString(i);
                    xv1.e(string7, "getString(...)");
                    arrayList4.add(string7);
                }
                v01.A(tvSettingsActivity3, string6, arrayList4, listP.indexOf(wa6.f(tvSettingsActivity3)), null, null, null, new rs4(listP, tvSettingsActivity3), 240);
                return pu4Var;
            case 16:
                List list4 = tvSettingsActivity.A0;
                j93 j93Var3 = j93.a;
                return TvSettingsActivity.x(tvSettingsActivity, list4, Float.valueOf(j93.s0(tvSettingsActivity)));
            case 17:
                TvSettingsActivity tvSettingsActivity4 = this.S;
                List list5 = tvSettingsActivity4.A0;
                lv1 lv1Var = (lv1) jc0.t(list5).iterator();
                if (lv1Var.T) {
                    next = lv1Var.next();
                    if (lv1Var.T) {
                        float fFloatValue = ((Number) ((qw2) list5.get(((Number) next).intValue())).R).floatValue();
                        j93 j93Var4 = j93.a;
                        float fAbs = Math.abs(fFloatValue - j93.s0(tvSettingsActivity4));
                        do {
                            Object next3 = lv1Var.next();
                            float fFloatValue2 = ((Number) ((qw2) list5.get(((Number) next3).intValue())).R).floatValue();
                            j93 j93Var5 = j93.a;
                            float fAbs2 = Math.abs(fFloatValue2 - j93.s0(tvSettingsActivity4));
                            if (Float.compare(fAbs, fAbs2) > 0) {
                                next = next3;
                                fAbs = fAbs2;
                            }
                        } while (lv1Var.T);
                    }
                } else {
                    next = null;
                }
                Integer num5 = (Integer) next;
                int iIntValue = num5 != null ? num5.intValue() : 0;
                String string8 = tvSettingsActivity4.getString(R.string.tv_ui_scale_title);
                xv1.e(string8, "getString(...)");
                ArrayList arrayList5 = new ArrayList(kc0.B(list5, 10));
                Iterator it3 = list5.iterator();
                while (it3.hasNext()) {
                    String string9 = tvSettingsActivity4.getString(((Number) ((qw2) it3.next()).S).intValue());
                    xv1.e(string9, "getString(...)");
                    arrayList5.add(string9);
                }
                v01.A(tvSettingsActivity4, string8, arrayList5, iIntValue, null, null, null, new ns4(tvSettingsActivity4, 8), 240);
                return pu4Var;
            case 18:
                j93 j93Var6 = j93.a;
                if (!j93.q0(tvSettingsActivity)) {
                    i4 = R.string.tv_nav_position_top;
                }
                String string10 = tvSettingsActivity.getString(i4);
                xv1.e(string10, "getString(...)");
                return string10;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Integer num6 = TvSettingsActivity.H0;
                j93 j93Var7 = j93.a;
                TvSettingsActivity tvSettingsActivity5 = this.S;
                boolean zQ0 = j93.q0(tvSettingsActivity5);
                String string11 = tvSettingsActivity5.getString(R.string.tv_nav_position_title);
                xv1.e(string11, "getString(...)");
                v01.A(tvSettingsActivity5, string11, jc0.v(tvSettingsActivity5.getString(R.string.tv_nav_position_top), tvSettingsActivity5.getString(R.string.tv_nav_position_side)), zQ0 ? 1 : 0, null, null, null, new ns4(tvSettingsActivity5, 3), 240);
                return pu4Var;
            case 20:
                List list6 = tvSettingsActivity.z0;
                j93 j93Var8 = j93.a;
                return TvSettingsActivity.x(tvSettingsActivity, list6, Float.valueOf(j93.r0(tvSettingsActivity)));
            case 21:
                TvSettingsActivity tvSettingsActivity6 = this.S;
                List list7 = tvSettingsActivity6.z0;
                Iterator it4 = list7.iterator();
                int i10 = 0;
                while (it4.hasNext()) {
                    float fFloatValue3 = ((Number) ((qw2) it4.next()).R).floatValue();
                    j93 j93Var9 = j93.a;
                    if (Math.abs(fFloatValue3 - j93.r0(tvSettingsActivity6)) < 0.01f) {
                        i7 = i10;
                        int i11 = i7 >= 0 ? i7 : 0;
                        String string12 = tvSettingsActivity6.getString(R.string.settings_tv_poster_size);
                        xv1.e(string12, "getString(...)");
                        arrayList = new ArrayList(kc0.B(list7, 10));
                        it = list7.iterator();
                        while (it.hasNext()) {
                            String string13 = tvSettingsActivity6.getString(((Number) ((qw2) it.next()).S).intValue());
                            xv1.e(string13, "getString(...)");
                            arrayList.add(string13);
                        }
                        v01.A(tvSettingsActivity6, string12, arrayList, i11, null, null, null, new ns4(tvSettingsActivity6, i5), 240);
                        return pu4Var;
                    }
                    i10++;
                }
                if (i7 >= 0) {
                }
                String string14 = tvSettingsActivity6.getString(R.string.settings_tv_poster_size);
                xv1.e(string14, "getString(...)");
                arrayList = new ArrayList(kc0.B(list7, 10));
                it = list7.iterator();
                while (it.hasNext()) {
                    String string15 = tvSettingsActivity6.getString(((Number) ((qw2) it.next()).S).intValue());
                    xv1.e(string15, "getString(...)");
                    arrayList.add(string15);
                }
                v01.A(tvSettingsActivity6, string14, arrayList, i11, null, null, null, new ns4(tvSettingsActivity6, i5), 240);
                return pu4Var;
            case 22:
                j93 j93Var10 = j93.a;
                if (!j93.p0(tvSettingsActivity)) {
                    i6 = R.string.tv_card_style_posters;
                }
                String string16 = tvSettingsActivity.getString(i6);
                xv1.e(string16, "getString(...)");
                return string16;
            case 23:
                Integer num7 = TvSettingsActivity.H0;
                j93 j93Var11 = j93.a;
                TvSettingsActivity tvSettingsActivity7 = this.S;
                boolean zP0 = j93.p0(tvSettingsActivity7);
                String string17 = tvSettingsActivity7.getString(R.string.tv_card_style_title);
                xv1.e(string17, "getString(...)");
                v01.A(tvSettingsActivity7, string17, jc0.v(tvSettingsActivity7.getString(R.string.tv_card_style_posters), tvSettingsActivity7.getString(R.string.tv_card_style_wide)), zP0 ? 1 : 0, null, null, null, new qs4(zP0 ? 1 : 0, 0, tvSettingsActivity7), 240);
                return pu4Var;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Iterator it5 = tvSettingsActivity.y0.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        Object next4 = it5.next();
                        int iIntValue2 = ((Number) ((qw2) next4).R).intValue();
                        j93 j93Var12 = j93.a;
                        if (iIntValue2 == j93.v(tvSettingsActivity).getInt("tv_focus_color", -1)) {
                            obj = next4;
                        }
                    } else {
                        obj = null;
                    }
                }
                qw2 qw2Var = (qw2) obj;
                String string18 = tvSettingsActivity.getString(qw2Var != null ? ((Number) qw2Var.S).intValue() : R.string.color_white);
                xv1.e(string18, "getString(...)");
                return string18;
            case 25:
                TvSettingsActivity tvSettingsActivity8 = this.S;
                List list8 = tvSettingsActivity8.y0;
                Iterator it6 = list8.iterator();
                int i12 = 0;
                while (it6.hasNext()) {
                    int iIntValue3 = ((Number) ((qw2) it6.next()).R).intValue();
                    j93 j93Var13 = j93.a;
                    if (iIntValue3 == j93.v(tvSettingsActivity8).getInt("tv_focus_color", -1)) {
                        i7 = i12;
                        if (i7 < 0) {
                            i2 = 0;
                        } else {
                            i2 = i7;
                        }
                        String string19 = tvSettingsActivity8.getString(R.string.tv_focus_color_title);
                        xv1.e(string19, "getString(...)");
                        arrayList2 = new ArrayList(kc0.B(list8, 10));
                        it2 = list8.iterator();
                        while (it2.hasNext()) {
                            String string20 = tvSettingsActivity8.getString(((Number) ((qw2) it2.next()).S).intValue());
                            xv1.e(string20, "getString(...)");
                            arrayList2.add(string20);
                        }
                        v01.A(tvSettingsActivity8, string19, arrayList2, i2, null, null, null, new qs4(i2, 1, tvSettingsActivity8), 240);
                        return pu4Var;
                    }
                    i12++;
                }
                if (i7 < 0) {
                    i2 = 0;
                } else {
                    i2 = i7;
                }
                String string110 = tvSettingsActivity8.getString(R.string.tv_focus_color_title);
                xv1.e(string110, "getString(...)");
                arrayList2 = new ArrayList(kc0.B(list8, 10));
                it2 = list8.iterator();
                while (it2.hasNext()) {
                    String string21 = tvSettingsActivity8.getString(((Number) ((qw2) it2.next()).S).intValue());
                    xv1.e(string21, "getString(...)");
                    arrayList2.add(string21);
                }
                v01.A(tvSettingsActivity8, string110, arrayList2, i2, null, null, null, new qs4(i2, 1, tvSettingsActivity8), 240);
                return pu4Var;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                j93 j93Var14 = j93.a;
                String string22 = tvSettingsActivity.getString(TvSettingsActivity.A(j93.n0(tvSettingsActivity)));
                xv1.e(string22, "getString(...)");
                return string22;
            case 27:
                Integer num8 = TvSettingsActivity.H0;
                ArrayList arrayListI1 = ic0.i0(j93.c, v66.p("art"));
                TvSettingsActivity tvSettingsActivity9 = this.S;
                float f = tvSettingsActivity9.getResources().getDisplayMetrics().density;
                int i13 = (int) (64 * f);
                int i14 = (int) (36 * f);
                ArrayList arrayList6 = new ArrayList(kc0.B(arrayListI1, 10));
                int size2 = arrayListI1.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj3 = arrayListI1.get(i15);
                    i15++;
                    String str3 = (String) obj3;
                    if (xv1.a(str3, "art")) {
                        ao4 ao4Var = ao4.a;
                        Bitmap bitmapE = ao4.e();
                        if (bitmapE == null) {
                            bitmapE = ao4.g(i13, i14, "midnight");
                        }
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapE, i13, i14, z);
                        xv1.e(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                        ln3Var = new ln3(tvSettingsActivity9.getResources(), bitmapCreateScaledBitmap);
                        ln3Var.c(6 * f);
                    } else {
                        ao4 ao4Var2 = ao4.a;
                        xv1.f(str3, "style");
                        ln3 ln3Var2 = new ln3(tvSettingsActivity9.getResources(), ao4.g(i13, i14, str3));
                        ln3Var2.c(6 * f);
                        ln3Var = ln3Var2;
                    }
                    arrayList6.add(ln3Var);
                    z = true;
                }
                j93 j93Var15 = j93.a;
                int iIndexOf = arrayListI1.indexOf(j93.n0(tvSettingsActivity9));
                int i16 = iIndexOf < 0 ? 0 : iIndexOf;
                String string23 = tvSettingsActivity9.getString(R.string.tv_backdrop_title);
                xv1.e(string23, "getString(...)");
                ArrayList arrayList7 = new ArrayList(kc0.B(arrayListI1, 10));
                int size3 = arrayListI1.size();
                int i17 = 0;
                while (i17 < size3) {
                    Object obj4 = arrayListI1.get(i17);
                    i17++;
                    String string24 = tvSettingsActivity9.getString(TvSettingsActivity.A((String) obj4));
                    xv1.e(string24, "getString(...)");
                    arrayList7.add(string24);
                }
                v01.A(tvSettingsActivity9, string23, arrayList7, i16, arrayList6, null, null, new ps4(tvSettingsActivity9, arrayListI1, 0), 208);
                return pu4Var;
            case 28:
                List list9 = tvSettingsActivity.B0;
                j93 j93Var16 = j93.a;
                return TvSettingsActivity.x(tvSettingsActivity, list9, Float.valueOf(j93.o0(tvSettingsActivity)));
            default:
                TvSettingsActivity tvSettingsActivity10 = this.S;
                List list10 = tvSettingsActivity10.B0;
                lv1 lv1Var2 = (lv1) jc0.t(list10).iterator();
                if (lv1Var2.T) {
                    next2 = lv1Var2.next();
                    if (lv1Var2.T) {
                        float fFloatValue4 = ((Number) ((qw2) list10.get(((Number) next2).intValue())).R).floatValue();
                        j93 j93Var17 = j93.a;
                        float fAbs3 = Math.abs(fFloatValue4 - j93.o0(tvSettingsActivity10));
                        do {
                            Object next5 = lv1Var2.next();
                            float fFloatValue5 = ((Number) ((qw2) list10.get(((Number) next5).intValue())).R).floatValue();
                            j93 j93Var18 = j93.a;
                            float fAbs4 = Math.abs(fFloatValue5 - j93.o0(tvSettingsActivity10));
                            if (Float.compare(fAbs3, fAbs4) > 0) {
                                next2 = next5;
                                fAbs3 = fAbs4;
                            }
                        } while (lv1Var2.T);
                    }
                } else {
                    next2 = null;
                }
                Integer num9 = (Integer) next2;
                int iIntValue4 = num9 != null ? num9.intValue() : 0;
                String string25 = tvSettingsActivity10.getString(R.string.tv_blur_title);
                xv1.e(string25, "getString(...)");
                ArrayList arrayList8 = new ArrayList(kc0.B(list10, 10));
                Iterator it7 = list10.iterator();
                while (it7.hasNext()) {
                    String string26 = tvSettingsActivity10.getString(((Number) ((qw2) it7.next()).S).intValue());
                    xv1.e(string26, "getString(...)");
                    arrayList8.add(string26);
                }
                v01.A(tvSettingsActivity10, string25, arrayList8, iIntValue4, null, null, null, new ns4(tvSettingsActivity10, 2), 240);
                return pu4Var;
        }
    }
}
