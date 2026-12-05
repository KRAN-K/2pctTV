package defpackage;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import androidx.media3.ui.DefaultTimeBar;
import com.google.android.material.slider.Slider;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.R;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a03 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    public /* synthetic */ a03(int i, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0296  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:153:0x037e  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x0209  */
    /* JADX WARN: Code duplicated, block: B:78:0x020d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        bz4 bz4Var;
        int i;
        int i2;
        int iIntValue;
        mc1 mc1Var;
        String lowerCase;
        String strA0;
        int i3;
        mc1 mc1Var2;
        long j;
        int i4 = this.R;
        int i5 = 1;
        PlayerActivity playerActivity = this.S;
        switch (i4) {
            case 0:
                mi3 mi3Var = PlayerActivity.b9;
                try {
                    l50 l50VarA = l50.a(playerActivity.getApplicationContext());
                    l50VarA.getClass();
                    k26.c();
                    l50VarA.c.b(true);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                mi3 mi3Var2 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.V4();
                return;
            case 2:
                mi3 mi3Var3 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.D4();
                return;
            case 3:
                mi3 mi3Var4 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.Q4();
                return;
            case 4:
                mi3 mi3Var5 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.Q4();
                return;
            case 5:
                mi3 mi3Var6 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.V4();
                return;
            case 6:
                mi3 mi3Var7 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.D4();
                return;
            case 7:
                mi3 mi3Var8 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.p5();
                return;
            case 8:
                mi3 mi3Var9 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.z5();
                return;
            case 9:
                mi3 mi3Var10 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.n1(-10000L);
                return;
            case 10:
                mi3 mi3Var11 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.n1(ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS);
                return;
            case 11:
                mi3 mi3Var12 = PlayerActivity.b9;
                PlayerActivity playerActivity2 = this.S;
                vw0 vw0Var = playerActivity2.g2;
                if (vw0Var == null) {
                    return;
                }
                Slider sliderE4 = playerActivity2.E4(playerActivity2.D8, false, new o53(playerActivity2, vw0Var, 0), new o53(playerActivity2, vw0Var, i5));
                playerActivity2.E8 = sliderE4;
                l46.c(pi5.a(playerActivity2), null, new q3(vw0Var, playerActivity2, sliderE4, (qj0) null, 12), 3);
                return;
            case 12:
                mi3 mi3Var13 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                MovieInfo movieInfo = playerActivity.c3;
                if (!xv1.a(movieInfo != null ? movieInfo.getType() : null, "tv") || movieInfo.getSeason() == null || movieInfo.getEpisode() == null || movieInfo.getEpisode().intValue() <= 1) {
                    return;
                }
                playerActivity.n2();
                playerActivity.p0(movieInfo.getSeason().intValue(), movieInfo.getEpisode().intValue() - 1);
                return;
            case 13:
                mi3 mi3Var14 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                MovieInfo movieInfo2 = playerActivity.c3;
                if (!xv1.a(movieInfo2 != null ? movieInfo2.getType() : null, "tv") || movieInfo2.getSeason() == null || movieInfo2.getEpisode() == null) {
                    return;
                }
                playerActivity.n2();
                playerActivity.e2();
                return;
            case 14:
                mi3 mi3Var15 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.A2();
                return;
            case 15:
                mi3 mi3Var16 = PlayerActivity.b9;
                playerActivity.A4(true);
                playerActivity.V3(3500L);
                return;
            case 16:
                mi3 mi3Var17 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.I5();
                return;
            case 17:
                mi3 mi3Var18 = PlayerActivity.b9;
                playerActivity.W1(false);
                return;
            case 18:
                mi3 mi3Var19 = PlayerActivity.b9;
                playerActivity.c2[playerActivity.getResources().getConfiguration().orientation == 2 ? (char) 1 : (char) 0] = (playerActivity.b2() + 1) % PlayerActivity.k9.size();
                playerActivity.s0();
                g71 g71Var = playerActivity.t0;
                if (g71Var != null) {
                    g71Var.F1();
                    bz4Var = g71Var.c1;
                } else {
                    bz4Var = null;
                }
                c5 c5Var = playerActivity.q0;
                if (c5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                float width = c5Var.b0.getWidth();
                c5 c5Var2 = playerActivity.q0;
                if (c5Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                int height = c5Var2.b0.getHeight();
                if (height < 1) {
                    height = 1;
                }
                float f = width / height;
                float f2 = (bz4Var == null || (i = bz4Var.a) <= 0 || (i2 = bz4Var.b) <= 0) ? 0.0f : (i * bz4Var.d) / i2;
                i5 = (f2 <= 0.0f || Math.abs((f2 / f) - 1.0f) >= 0.03f || playerActivity.A3 == 0.0f || playerActivity.z3 > 0.04f) ? 0 : 1;
                String string = playerActivity.getString(((Number) PlayerActivity.l9.get(playerActivity.b2())).intValue());
                xv1.e(string, "getString(...)");
                if (i5 != 0) {
                    string = sc0.f(string, " · ", playerActivity.getString(R.string.aspect_fills_already));
                }
                c5 c5Var3 = playerActivity.q0;
                if (c5Var3 == null) {
                    xv1.q("binding");
                    throw null;
                }
                if (c5Var3.N.getVisibility() != 0) {
                    df6.n(playerActivity, string, false);
                } else {
                    c5 c5Var4 = playerActivity.q0;
                    if (c5Var4 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var4.v0.setText(string);
                    c5 c5Var5 = playerActivity.q0;
                    if (c5Var5 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var5.v0.setVisibility(0);
                    playerActivity.W1.postDelayed(new vz2(2, playerActivity), 1500L);
                }
                playerActivity.V3(3500L);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                mi3 mi3Var20 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.z1(true);
                return;
            case 20:
                List list = PlayerActivity.j9;
                PlayerActivity playerActivity3 = this.S;
                if (!wa6.b(playerActivity3) && !c96.c(playerActivity3)) {
                    PlayerActivity.B4((playerActivity3.b2 + 1) % list.size(), playerActivity3);
                    return;
                }
                playerActivity3.h3(null);
                String string2 = playerActivity3.getString(R.string.playback_speed_title);
                xv1.e(string2, "getString(...)");
                ArrayList arrayList = new ArrayList(kc0.B(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    float fFloatValue = ((Number) it.next()).floatValue();
                    arrayList.add(fFloatValue == 1.0f ? t00.z("1× · ", playerActivity3.getString(R.string.settings_size_normal)) : PlayerActivity.e5(fFloatValue));
                }
                v01.A(playerActivity3, string2, arrayList, playerActivity3.b2, null, null, null, new a23(4, playerActivity3), 224);
                return;
            case 21:
                mi3 mi3Var21 = PlayerActivity.b9;
                if (playerActivity.a2) {
                    playerActivity.W1(false);
                    return;
                }
                playerActivity.H5 = null;
                playerActivity.K5 = false;
                Long l = playerActivity.I5;
                if (l != null) {
                    playerActivity.E5.add(Long.valueOf(l.longValue()));
                }
                playerActivity.n2();
                playerActivity.V3(3500L);
                return;
            case 22:
                mi3 mi3Var22 = PlayerActivity.b9;
                playerActivity.V4();
                playerActivity.V3(3500L);
                return;
            case 23:
                mi3 mi3Var23 = PlayerActivity.b9;
                playerActivity.C4();
                playerActivity.V3(3500L);
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                mi3 mi3Var24 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.A2();
                return;
            case 25:
                mi3 mi3Var25 = PlayerActivity.b9;
                PlayerActivity playerActivity4 = this.S;
                if (playerActivity4.t0 == null) {
                    j = 3500;
                } else {
                    List listJ0 = playerActivity4.J0();
                    if (listJ0.isEmpty()) {
                        df6.o(playerActivity4, R.string.player_no_quality, false);
                        j = 3500;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj : listJ0) {
                            String strI2 = playerActivity4.i2(((Number) obj).intValue());
                            Object obj2 = linkedHashMap.get(strI2);
                            if (obj2 == null) {
                                ArrayList arrayList2 = new ArrayList();
                                linkedHashMap.put(strI2, arrayList2);
                                obj2 = arrayList2;
                            }
                            ((List) obj2).add(obj);
                        }
                        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            arrayList3.add(new qw2(ic0.e0((List) entry.getValue()), (String) entry.getKey()));
                        }
                        List listO0 = ic0.o0(new p42(10), arrayList3);
                        String string3 = playerActivity4.getString(R.string.quality_auto);
                        String strH1 = playerActivity4.h1();
                        ArrayList arrayListX = jc0.x(new qw2(-1, string3 + ((Object) (c24.J(strH1) ? "" : cd2.p(" (", strH1, ")")))));
                        oc0.F(listO0, arrayListX);
                        Integer num = playerActivity4.O5;
                        if (num == null) {
                            iIntValue = 0;
                        } else {
                            int size = arrayListX.size();
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                if (i6 < size) {
                                    Object obj3 = arrayListX.get(i6);
                                    i6++;
                                    if (((Number) ((qw2) obj3).R).intValue() != num.intValue()) {
                                        i7++;
                                    }
                                } else {
                                    i7 = -1;
                                }
                            }
                            Integer numValueOf = Integer.valueOf(i7);
                            if (i7 < 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = 0;
                            }
                        }
                        ConcurrentHashMap concurrentHashMap = w04.a;
                        g71 g71Var2 = playerActivity4.t0;
                        if (g71Var2 != null) {
                            g71Var2.F1();
                            mc1Var = g71Var2.G0;
                            if (mc1Var == null) {
                                mc1Var = playerActivity4.M5;
                            }
                        } else {
                            mc1Var = playerActivity4.M5;
                        }
                        if (mc1Var == null) {
                            strA0 = null;
                        } else {
                            a42 a42VarD = v66.d();
                            String str = mc1Var.m;
                            String str2 = mc1Var.j;
                            if (str2 != null) {
                                lowerCase = str2.toLowerCase(Locale.ROOT);
                                xv1.e(lowerCase, "toLowerCase(...)");
                            } else {
                                lowerCase = null;
                            }
                            String str3 = lowerCase != null ? lowerCase : "";
                            String str4 = "HEVC";
                            if (!xv1.a(str, "video/hevc") && !k24.u(str3, "hvc1", false) && !k24.u(str3, "hev1", false)) {
                                if (xv1.a(str, "video/avc") || k24.u(str3, "avc", false)) {
                                    str4 = "H.264";
                                } else if (xv1.a(str, "video/av01") || k24.u(str3, "av01", false)) {
                                    str4 = "AV1";
                                } else if (xv1.a(str, "video/x-vnd.on2.vp9") || k24.u(str3, "vp09", false) || str3.equals("vp9")) {
                                    str4 = "VP9";
                                } else if (!xv1.a(str, "video/dolby-vision")) {
                                    str4 = xv1.a(str, "video/mpeg2") ? "MPEG-2" : null;
                                } else if (k24.u(str3, "dav1", false)) {
                                    str4 = "AV1";
                                } else if (k24.u(str3, "dva", false)) {
                                    str4 = "H.264";
                                }
                            }
                            if (str4 != null) {
                                a42VarD.add(str4);
                            }
                            int i8 = mc1Var.s;
                            if (i8 > 0 && (i3 = mc1Var.t) > 0) {
                                a42VarD.add(i8 + "×" + i3);
                            }
                            float f3 = mc1Var.u;
                            if (f3 > 0.0f) {
                                a42VarD.add(Math.abs(f3 - Math.round(f3)) < 0.01f ? Math.round(f3) + " fps" : cd2.r("0+ fps$", "compile(...)", String.format(Locale.US, "%.3f fps", Arrays.copyOf(new Object[]{Float.valueOf(f3)}, 1)), " fps", "replaceAll(...)"));
                            }
                            String strE = w04.e(mc1Var);
                            if (strE == null) {
                                strE = "SDR";
                            }
                            a42VarD.add(strE);
                            int i9 = mc1Var.i;
                            if (i9 > 0) {
                                a42VarD.add(String.format(Locale.US, "%.1f Mb/s", Arrays.copyOf(new Object[]{Double.valueOf(((double) i9) / 1000000.0d)}, 1)));
                            }
                            a42 a42VarA = v66.a(a42VarD);
                            a42 a42Var = a42VarA.d() > 1 ? a42VarA : null;
                            if (a42Var != null) {
                                strA0 = ic0.a0(a42Var, " · ", null, null, null, 62);
                            } else {
                                strA0 = null;
                            }
                        }
                        g71 g71Var3 = playerActivity4.t0;
                        if (g71Var3 != null) {
                            g71Var3.F1();
                            mc1Var2 = g71Var3.H0;
                            if (mc1Var2 == null) {
                                mc1Var2 = playerActivity4.N5;
                            }
                        } else {
                            mc1Var2 = playerActivity4.N5;
                        }
                        String strA1 = ic0.a0(yg.v(new String[]{strA0, w04.c(mc1Var2)}), "\n", null, null, null, 62);
                        String str5 = !c24.J(strA1) ? strA1 : null;
                        if (wa6.b(playerActivity4)) {
                            playerActivity4.h3(null);
                            String string4 = playerActivity4.getString(R.string.quality_title);
                            xv1.e(string4, "getString(...)");
                            ArrayList arrayList4 = new ArrayList(kc0.B(arrayListX, 10));
                            int size2 = arrayListX.size();
                            int i10 = 0;
                            while (i10 < size2) {
                                Object obj4 = arrayListX.get(i10);
                                i10++;
                                arrayList4.add((String) ((qw2) obj4).S);
                            }
                            v01.A(playerActivity4, string4, arrayList4, iIntValue, null, null, str5, new z5(arrayListX, playerActivity4, 10), 112);
                        } else {
                            int i11 = iIntValue;
                            String str6 = str5;
                            j9 j9Var = new j9(playerActivity4);
                            if (str6 == null) {
                                j9Var.l(R.string.quality_title);
                            } else {
                                float f4 = playerActivity4.getResources().getDisplayMetrics().density;
                                LinearLayout linearLayout = new LinearLayout(playerActivity4);
                                linearLayout.setOrientation(1);
                                int i12 = (int) (24 * f4);
                                linearLayout.setPadding(i12, (int) (20 * f4), i12, (int) (4 * f4));
                                TextView textView = new TextView(playerActivity4);
                                textView.setText(R.string.quality_title);
                                textView.setTextColor(-1);
                                textView.setTextSize(20.0f);
                                textView.setTypeface(Typeface.DEFAULT_BOLD);
                                linearLayout.addView(textView);
                                TextView textView2 = new TextView(playerActivity4);
                                textView2.setText(str6);
                                textView2.setTextColor(Color.parseColor("#B8B8BE"));
                                textView2.setTextSize(13.0f);
                                textView2.setLineSpacing(2 * f4, 1.0f);
                                textView2.setPadding(0, (int) (6 * f4), 0, 0);
                                linearLayout.addView(textView2);
                                j9Var.a.e = linearLayout;
                            }
                            ArrayList arrayList5 = new ArrayList(kc0.B(arrayListX, 10));
                            int size3 = arrayListX.size();
                            int i13 = 0;
                            while (i13 < size3) {
                                Object obj5 = arrayListX.get(i13);
                                i13++;
                                arrayList5.add((String) ((qw2) obj5).S);
                            }
                            j9Var.k((CharSequence[]) arrayList5.toArray(new String[0]), i11, new xz2(arrayListX, playerActivity4, 0));
                            k9 k9VarM = j9Var.m();
                            playerActivity4.h3(k9VarM);
                            int i14 = gv0.a;
                            gv0.b(k9VarM);
                        }
                        j = 3500;
                    }
                }
                playerActivity4.V3(j);
                return;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                mi3 mi3Var26 = PlayerActivity.b9;
                float f5 = playerActivity.getWindow().getAttributes().screenBrightness;
                Float fValueOf = Float.valueOf(f5);
                if (f5 < 0.0f) {
                    fValueOf = null;
                }
                float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : playerActivity.F3();
                SeekBar seekBar = new SeekBar(playerActivity);
                seekBar.setMax(100);
                seekBar.setProgress(q46.d((int) (fFloatValue2 * 100), 5, 100));
                LinearLayout linearLayout2 = new LinearLayout(playerActivity);
                linearLayout2.setOrientation(1);
                linearLayout2.setPadding(48, 32, 48, 16);
                linearLayout2.addView(seekBar);
                seekBar.setOnSeekBarChangeListener(new f53(playerActivity, 1));
                j9 j9Var2 = new j9(playerActivity);
                j9Var2.l(R.string.brightness_title);
                playerActivity.h3(j9Var2.setView(linearLayout2).g(R.string.brightness_system_default, new uz2(0, playerActivity)).setPositiveButton(android.R.string.ok, null).m());
                playerActivity.V3(3500L);
                return;
            case 27:
                mi3 mi3Var27 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.f2(playerActivity.getIntent());
                return;
            case 28:
                mi3 mi3Var28 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.Q4();
                return;
            default:
                mi3 mi3Var29 = PlayerActivity.b9;
                g71 g71Var4 = playerActivity.t0;
                if (g71Var4 == null) {
                    return;
                }
                if (g71Var4.e() == 4) {
                    g71Var4.X0(5, 0L);
                    g71Var4.f();
                    playerActivity.N5();
                    playerActivity.V3(3500L);
                    return;
                }
                if (g71Var4.e() == 1) {
                    g71Var4.a();
                }
                if (g71Var4.k0() || g71Var4.s()) {
                    g71Var4.pause();
                } else {
                    g71Var4.f();
                }
                playerActivity.N5();
                playerActivity.V3(3500L);
                return;
        }
    }
}
