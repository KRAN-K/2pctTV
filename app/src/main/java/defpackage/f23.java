package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.slider.Slider;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.R;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f23 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f23(int i, PlayerActivity playerActivity) {
        super(0);
        this.R = i;
        this.S = playerActivity;
    }

    /* JADX WARN: Code duplicated, block: B:210:0x0929  */
    /* JADX WARN: Code duplicated, block: B:257:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:84:0x04ba  */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v71, types: [java.lang.Object, java.util.Map] */
    @Override // defpackage.bf1
    public final Object invoke() throws Throwable {
        Object objA;
        boolean z;
        Display.HdrCapabilities hdrCapabilities;
        int[] supportedHdrTypes;
        Object objA2;
        boolean zBooleanValue;
        boolean z2;
        boolean z3;
        String string;
        String strValueOf;
        String string2;
        Object objA3;
        int i = this.R;
        int i2 = 5;
        qj0 qj0Var = null;
        pu4 pu4Var = pu4.a;
        PlayerActivity playerActivity = this.S;
        switch (i) {
            case 0:
                return new GestureDetector(playerActivity, new e23(0, playerActivity));
            case 1:
                List list = playerActivity.P6;
                ArrayList arrayList = new ArrayList(kc0.B(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(PlayerActivity.j1((String) it.next()));
                }
                return arrayList;
            case 2:
                MovieInfo movieInfo = playerActivity.c3;
                if (movieInfo != null) {
                    playerActivity.j4(null, movieInfo, true);
                }
                playerActivity.h4();
                return pu4Var;
            case 3:
                playerActivity.J0 = "lang";
                playerActivity.Q4();
                return pu4Var;
            case 4:
                return Float.valueOf(playerActivity.getResources().getDisplayMetrics().density * 42.0f);
            case 5:
                try {
                    Display display = Build.VERSION.SDK_INT >= 30 ? playerActivity.getDisplay() : playerActivity.getWindowManager().getDefaultDisplay();
                    if (display == null || (hdrCapabilities = display.getHdrCapabilities()) == null || (supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes()) == null) {
                        z = false;
                    } else if (!(supportedHdrTypes.length == 0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objA = Boolean.valueOf(z);
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                Object obj = Boolean.FALSE;
                if (objA instanceof dm3) {
                    objA = obj;
                }
                return (Boolean) objA;
            case 6:
                return Boolean.valueOf((playerActivity.isFinishing() || playerActivity.isDestroyed()) ? false : true);
            case 7:
                mi3 mi3Var = PlayerActivity.b9;
                playerActivity.b1();
                return pu4Var;
            case 8:
                if (!playerActivity.isFinishing() && !playerActivity.isDestroyed()) {
                    playerActivity.A2();
                }
                return pu4Var;
            case 9:
                PlayerActivity playerActivity2 = this.S;
                if (!playerActivity2.q7) {
                    try {
                        Object systemService = playerActivity2.getSystemService("connectivity");
                        xv1.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                        if (networkCapabilities == null) {
                            zBooleanValue = false;
                        } else {
                            objA2 = Boolean.valueOf(networkCapabilities.hasTransport(4));
                            Object obj2 = Boolean.FALSE;
                            if (objA2 instanceof dm3) {
                                objA2 = obj2;
                            }
                            zBooleanValue = ((Boolean) objA2).booleanValue();
                        }
                    } catch (Throwable th2) {
                        objA2 = o56.a(th2);
                    }
                    if (zBooleanValue) {
                        j9 j9Var = new j9(playerActivity2);
                        j9Var.l(R.string.cast_vpn_title);
                        j9Var.c(R.string.cast_vpn_body);
                        j9Var.setPositiveButton(android.R.string.ok, null).m();
                    } else {
                        playerActivity2.y1();
                        StreamSource streamSource = playerActivity2.D0;
                        if (streamSource == null) {
                            df6.o(playerActivity2, R.string.cast_no_stream, false);
                        } else {
                            playerActivity2.q7 = true;
                            g71 g71Var = playerActivity2.t0;
                            if (g71Var != null && g71Var.s()) {
                                z2 = true;
                            } else {
                                g71 g71Var2 = playerActivity2.t0;
                                if (g71Var2 != null && g71Var2.k0()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            playerActivity2.r7 = z2;
                            if (z2) {
                                g71 g71Var3 = playerActivity2.t0;
                                if (g71Var3 != null) {
                                    g71Var3.pause();
                                }
                                playerActivity2.N5();
                            }
                            float f = playerActivity2.getResources().getDisplayMetrics().density;
                            LinearLayout linearLayout = new LinearLayout(playerActivity2);
                            linearLayout.setOrientation(1);
                            int i3 = (int) (8 * f);
                            int i4 = (int) (4 * f);
                            linearLayout.setPadding(i3, i4, i3, i4);
                            ProgressBar progressBar = new ProgressBar(playerActivity2);
                            progressBar.setIndeterminate(true);
                            int i5 = (int) (22 * f);
                            progressBar.setLayoutParams(new LinearLayout.LayoutParams(i5, i5));
                            TextView textView = new TextView(playerActivity2);
                            textView.setText(playerActivity2.getString(R.string.cast_searching_title));
                            textView.setTextSize(13.0f);
                            textView.setTextColor(-6381922);
                            LinearLayout linearLayout2 = new LinearLayout(playerActivity2);
                            linearLayout2.setOrientation(0);
                            linearLayout2.setGravity(16);
                            int i6 = (int) (16 * f);
                            int i7 = (int) (12 * f);
                            linearLayout2.setPadding(i6, i7, i6, i7);
                            linearLayout2.addView(progressBar);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams.setMarginStart((int) (14 * f));
                            linearLayout2.addView(textView, layoutParams);
                            LinearLayout linearLayout3 = new LinearLayout(playerActivity2);
                            linearLayout3.setOrientation(0);
                            linearLayout3.setPadding(i6, i4, i6, i7);
                            ImageView imageView = new ImageView(playerActivity2);
                            imageView.setImageResource(R.drawable.ic_info);
                            imageView.setColorFilter(-6381922);
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i6, i6);
                            int i8 = (int) (2 * f);
                            layoutParams2.topMargin = i8;
                            linearLayout3.addView(imageView, layoutParams2);
                            TextView textView2 = new TextView(playerActivity2);
                            textView2.setText(playerActivity2.getString(R.string.cast_vpn_warning));
                            textView2.setTextSize(12.0f);
                            textView2.setTextColor(-6381922);
                            textView2.setLineSpacing(i8, 1.0f);
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                            layoutParams3.setMarginStart((int) (10 * f));
                            linearLayout3.addView(textView2, layoutParams3);
                            LinearLayout linearLayout4 = new LinearLayout(playerActivity2);
                            linearLayout4.setOrientation(1);
                            ScrollView scrollView = new ScrollView(playerActivity2);
                            scrollView.addView(linearLayout);
                            int i9 = gv0.a;
                            gv0.a(scrollView);
                            linearLayout4.addView(scrollView, new LinearLayout.LayoutParams(-1, -2));
                            linearLayout4.addView(linearLayout2);
                            linearLayout4.addView(linearLayout3);
                            th3 th3Var = new th3();
                            j9 j9Var2 = new j9(playerActivity2);
                            j9Var2.l(R.string.cast_pick_device);
                            k9 k9VarCreate = j9Var2.setView(linearLayout4).g(R.string.cast_enter_ip, null).setNegativeButton(android.R.string.cancel, null).a(false).create();
                            xv1.e(k9VarCreate, "create(...)");
                            k9VarCreate.setCanceledOnTouchOutside(false);
                            TypedArray typedArrayObtainStyledAttributes = playerActivity2.obtainStyledAttributes(new int[]{android.R.attr.selectableItemBackground});
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                            typedArrayObtainStyledAttributes.recycle();
                            th3 th3Var2 = new th3();
                            HashSet hashSet = new HashSet();
                            k9VarCreate.show();
                            Button buttonG = k9VarCreate.g(-3);
                            if (buttonG != null) {
                                buttonG.setOnClickListener(new m60(th3Var, k9VarCreate, playerActivity2, streamSource, 3));
                            }
                            k9VarCreate.setOnDismissListener(new t5(l46.c(pi5.a(playerActivity2), null, new l63(k9VarCreate, progressBar, textView, playerActivity2, hashSet, linearLayout, streamSource, th3Var2, f, resourceId, th3Var, null), 3), playerActivity2, th3Var));
                        }
                    }
                }
                return pu4Var;
            case 10:
                return Boolean.valueOf(c96.c(playerActivity));
            case 11:
                ConcurrentHashMap concurrentHashMap = v04.a;
                tt2 tt2VarA = v04.c().a();
                tt2VarA.e(45L, TimeUnit.SECONDS);
                tt2VarA.c.add(new gz(playerActivity, 2));
                return new ut2(tt2VarA);
            case 12:
                boolean zC = c96.c(playerActivity);
                mi3 mi3Var2 = PlayerActivity.b9;
                if (!playerActivity.isFinishing() && !playerActivity.isDestroyed()) {
                    int i10 = (int) (playerActivity.getResources().getDisplayMetrics().density * 16);
                    LinearLayout linearLayout5 = new LinearLayout(playerActivity);
                    linearLayout5.setOrientation(1);
                    linearLayout5.setPadding(0, i10, 0, 0);
                    EditText editText = new EditText(playerActivity);
                    editText.setHint(playerActivity.getString(R.string.search_language_hint));
                    editText.setTextColor(-1);
                    editText.setHintTextColor(-7829368);
                    editText.setSingleLine(true);
                    editText.setPadding(i10, i10, i10, i10);
                    editText.setBackground(null);
                    editText.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_search, 0, 0, 0);
                    editText.setCompoundDrawablePadding(i10 / 2);
                    linearLayout5.addView(editText);
                    LinearLayout linearLayout6 = new LinearLayout(playerActivity);
                    linearLayout6.setOrientation(1);
                    linearLayout5.addView(linearLayout6);
                    yh3 yh3Var = new yh3();
                    j93 j93Var = j93.a;
                    String string3 = j93.v(playerActivity).getString(playerActivity.x5(), null);
                    Locale[] availableLocales = Locale.getAvailableLocales();
                    xv1.e(availableLocales, "getAvailableLocales(...)");
                    ArrayList arrayList2 = new ArrayList(availableLocales.length);
                    for (Locale locale : availableLocales) {
                        arrayList2.add(locale.getLanguage());
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList2.get(i11);
                        i11++;
                        String str = (String) obj3;
                        String str2 = string3;
                        if (str.length() == 2 && !str.equals("und")) {
                            arrayList3.add(obj3);
                        }
                        string3 = str2;
                    }
                    String str3 = string3;
                    List<String> listO = ic0.O(arrayList3);
                    ArrayList arrayList4 = new ArrayList(kc0.B(listO, 10));
                    for (String str4 : listO) {
                        String displayLanguage = new Locale(str4).getDisplayLanguage(new Locale(str4));
                        xv1.c(displayLanguage);
                        if (displayLanguage.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            char cCharAt = displayLanguage.charAt(0);
                            if (Character.isLowerCase(cCharAt)) {
                                Locale locale2 = Locale.getDefault();
                                xv1.e(locale2, "getDefault(...)");
                                strValueOf = p66.f(cCharAt, locale2);
                            } else {
                                strValueOf = String.valueOf(cCharAt);
                            }
                            sb.append((Object) strValueOf);
                            String strSubstring = displayLanguage.substring(1);
                            xv1.e(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            displayLanguage = sb.toString();
                        }
                        arrayList4.add(new qw2(str4, displayLanguage));
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj4 = arrayList4.get(i12);
                        i12++;
                        if (!c24.J((CharSequence) ((qw2) obj4).S)) {
                            arrayList5.add(obj4);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    int size3 = arrayList5.size();
                    int i13 = 0;
                    while (i13 < size3) {
                        Object obj5 = arrayList5.get(i13);
                        i13++;
                        String str5 = (String) ((qw2) obj5).R;
                        i44 i44Var = i44.a;
                        xv1.c(str5);
                        if (TranslateLanguage.fromLanguageTag(str5) != null || playerActivity.R5.containsKey(str5)) {
                            arrayList6.add(obj5);
                        }
                    }
                    List list2 = g62.a;
                    List listO0 = ic0.o0(g62.f(jn1.r0, jn1.s0), arrayList6);
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayListI0 = ic0.i0(listO0, v66.p(new qw2("system", playerActivity.getString(R.string.settings_lang_system))));
                    int i14 = 0;
                    for (int size4 = arrayListI0.size(); i14 < size4; size4 = size4) {
                        Object obj6 = arrayListI0.get(i14);
                        i14++;
                        qw2 qw2Var = (qw2) obj6;
                        String str6 = (String) qw2Var.R;
                        String str7 = (String) qw2Var.S;
                        if (str3 == null) {
                            j93 j93Var2 = j93.a;
                            z3 = zC;
                            string = j93.v(playerActivity).getString("pref_subtitle_lang", "system");
                            if (string == null) {
                                string = "system";
                            }
                        } else {
                            z3 = zC;
                            string = str3;
                        }
                        boolean zA = xv1.a(str6, string);
                        TextView textView3 = new TextView(playerActivity);
                        textView3.setText(str7);
                        textView3.setTextColor(zA ? -1 : Color.parseColor("#CCCCCC"));
                        textView3.setTextSize(16.0f);
                        textView3.setPadding(i10, i10, i10, i10);
                        if (zA) {
                            textView3.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_check, 0, 0, 0);
                        }
                        textView3.setCompoundDrawablePadding(i10);
                        TypedValue typedValue = new TypedValue();
                        textView3.getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
                        textView3.setBackgroundResource(typedValue.resourceId);
                        textView3.setClickable(true);
                        textView3.setFocusable(true);
                        textView3.setOnClickListener(new f3(yh3Var, playerActivity, str6, 13));
                        linearLayout6.addView(textView3);
                        xv1.c(str7);
                        String lowerCase = str7.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                        arrayList7.add(new qw2(lowerCase, textView3));
                        zC = z3;
                        arrayListI0 = arrayListI0;
                        i10 = i10;
                    }
                    boolean z4 = zC;
                    editText.addTextChangedListener(new s12(1, arrayList7));
                    ScrollView scrollView2 = new ScrollView(playerActivity);
                    int i15 = gv0.a;
                    gv0.a(scrollView2);
                    scrollView2.addView(linearLayout5);
                    j9 j9Var3 = new j9(playerActivity);
                    j9Var3.l(R.string.subtitle_languages);
                    k9 k9VarM = j9Var3.setView(scrollView2).m();
                    yh3Var.R = k9VarM;
                    playerActivity.h3(k9VarM);
                    Window window = ((k9) yh3Var.R).getWindow();
                    if (window != null) {
                        window.setSoftInputMode(2);
                    }
                    gv0.m((k9) yh3Var.R);
                    if (z4) {
                        ((k9) yh3Var.R).setOnDismissListener(new b13(3, playerActivity));
                    }
                }
                return pu4Var;
            case 13:
                PlayerActivity playerActivity3 = this.S;
                b34 b34Var = playerActivity3.K7;
                if (b34Var == null) {
                    df6.o(playerActivity3, R.string.sync_only_downloaded, false);
                } else {
                    if (!b34Var.f()) {
                        b34Var = null;
                    }
                    if (b34Var == null) {
                        df6.o(playerActivity3, R.string.sync_only_downloaded, false);
                    } else if (!playerActivity3.Q8) {
                        playerActivity3.Q8 = true;
                        boolean zC2 = c96.c(playerActivity3);
                        View currentFocus = zC2 ? playerActivity3.getCurrentFocus() : null;
                        View viewInflate = playerActivity3.getLayoutInflater().inflate(R.layout.dialog_subtitle_sync, (ViewGroup) null);
                        TextView textView4 = (TextView) viewInflate.findViewById(R.id.syncStatus);
                        textView4.setText(R.string.subtitle_tapsync_working);
                        k9 k9VarCreate2 = new j9(playerActivity3).setView(viewInflate).a(true).create();
                        xv1.e(k9VarCreate2, "create(...)");
                        Window window2 = k9VarCreate2.getWindow();
                        if (window2 != null) {
                            window2.setBackgroundDrawable(new ColorDrawable(0));
                            window2.setDimAmount(0.0f);
                            window2.addFlags(32);
                            window2.clearFlags(2);
                            if (!zC2) {
                                window2.addFlags(8);
                            }
                            float f2 = playerActivity3.getResources().getDisplayMetrics().density;
                            WindowManager.LayoutParams attributes = window2.getAttributes();
                            attributes.gravity = 8388693;
                            DisplayMetrics displayMetrics = playerActivity3.getResources().getDisplayMetrics();
                            int i16 = (int) ((c96.c(playerActivity3) ? 48 : 16) * f2);
                            attributes.width = Math.min(displayMetrics.widthPixels - (i16 * 2), (int) (400 * f2));
                            attributes.height = -2;
                            attributes.x = i16;
                            attributes.y = i16;
                            window2.setAttributes(attributes);
                        }
                        playerActivity3.X3 = k9VarCreate2;
                        k9VarCreate2.setOnDismissListener(new r01(playerActivity3, currentFocus, 3));
                        if (zC2) {
                            k9VarCreate2.setOnShowListener(new vg0(viewInflate, 2));
                        }
                        viewInflate.findViewById(R.id.syncCancel).setOnClickListener(new c13(playerActivity3, k9VarCreate2, 1));
                        k9VarCreate2.show();
                        l46.c(pi5.a(playerActivity3), null, new s43(playerActivity3, textView4, b34Var, k9VarCreate2, null), 3);
                    }
                }
                return pu4Var;
            case 14:
                if (!playerActivity.V5) {
                    String strX2 = PlayerActivity.x2(playerActivity.u1());
                    if (!playerActivity.R5.containsKey(strX2)) {
                        strX2 = null;
                    }
                    playerActivity.U5 = strX2;
                }
                MovieInfo movieInfo2 = playerActivity.c3;
                String str8 = (!xv1.a(movieInfo2 != null ? movieInfo2.getType() : null, "tv") || movieInfo2.getSeason() == null || movieInfo2.getEpisode() == null) ? playerActivity.S1 : movieInfo2.getTitle() + " S" + c24.O(2, movieInfo2.getSeason().toString()) + "E" + c24.O(2, movieInfo2.getEpisode().toString());
                EditText editText2 = new EditText(playerActivity);
                editText2.setText(str8);
                editText2.setSelection(editText2.getText().length());
                editText2.setSingleLine();
                editText2.setHint(playerActivity.getString(R.string.subtitle_find_hint));
                int i17 = (int) (24 * playerActivity.getResources().getDisplayMetrics().density);
                Button button = new Button(playerActivity);
                String str9 = playerActivity.U5;
                if (str9 == null || (string2 = PlayerActivity.w2(str9)) == null) {
                    string2 = playerActivity.getString(R.string.subtitle_find_all_langs);
                }
                button.setText(string2);
                button.setOnClickListener(new v5(playerActivity, button, 11));
                LinearLayout linearLayout7 = new LinearLayout(playerActivity);
                linearLayout7.setOrientation(1);
                linearLayout7.setPadding(i17, i17 / 2, i17, 0);
                linearLayout7.addView(editText2);
                linearLayout7.addView(button);
                j9 j9Var4 = new j9(playerActivity);
                j9Var4.l(R.string.subtitle_find_online);
                k9 k9VarCreate3 = j9Var4.setView(linearLayout7).setPositiveButton(R.string.subtitle_search_go, new j60(editText2, playerActivity, 3)).setNegativeButton(android.R.string.cancel, null).create();
                playerActivity.h3(k9VarCreate3);
                xv1.c(k9VarCreate3);
                Context context = k9VarCreate3.getContext();
                xv1.e(context, "getContext(...)");
                if (c96.c(context)) {
                    k9VarCreate3.setOnShowListener(new vg0(k9VarCreate3, 1));
                }
                k9VarCreate3.show();
                return pu4Var;
            case 15:
                final PlayerActivity playerActivity4 = this.S;
                boolean zC3 = c96.c(playerActivity4);
                mi3 mi3Var3 = PlayerActivity.b9;
                if (!playerActivity4.isFinishing() && !playerActivity4.isDestroyed()) {
                    float f3 = playerActivity4.getResources().getDisplayMetrics().density;
                    int i18 = (int) (24 * f3);
                    LinearLayout linearLayout8 = new LinearLayout(playerActivity4);
                    linearLayout8.setOrientation(1);
                    linearLayout8.setPadding(0, (int) (4 * f3), 0, (int) (8 * f3));
                    linearLayout8.addView(PlayerActivity.X4(playerActivity4, i18, f3, R.string.subtitle_style_size));
                    j93 j93Var3 = j93.a;
                    float fL0 = j93.l0(playerActivity4);
                    RadioGroup radioGroup = new RadioGroup(playerActivity4);
                    radioGroup.setOrientation(1);
                    radioGroup.setPadding(i18, 0, i18, 0);
                    for (qw2 qw2Var2 : jc0.v(new qw2(Float.valueOf(0.75f), Integer.valueOf(R.string.settings_size_small)), new qw2(Float.valueOf(1.0f), Integer.valueOf(R.string.settings_size_normal)), new qw2(Float.valueOf(1.4f), Integer.valueOf(R.string.settings_size_large)), new qw2(Float.valueOf(1.8f), Integer.valueOf(R.string.settings_size_huge)))) {
                        final float fFloatValue = ((Number) qw2Var2.R).floatValue();
                        int iIntValue = ((Number) qw2Var2.S).intValue();
                        RadioButton radioButton = new RadioButton(playerActivity4);
                        radioButton.setId(View.generateViewId());
                        radioButton.setText(iIntValue);
                        radioButton.setTextColor(-1);
                        radioButton.setTextSize(16.0f);
                        radioButton.setMinHeight((int) (48 * f3));
                        if (c96.c(playerActivity4)) {
                            radioButton.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                            int i19 = (int) (12 * f3);
                            int i20 = (int) (6 * f3);
                            radioButton.setPaddingRelative(i19, i20, i19, i20);
                        } else {
                            radioButton.setPaddingRelative((int) (12 * f3), 0, 0, 0);
                        }
                        radioButton.setChecked(Math.abs(fFloatValue - fL0) < 0.01f);
                        radioButton.setOnClickListener(new View.OnClickListener() { // from class: e13
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                mi3 mi3Var4 = PlayerActivity.b9;
                                j93 j93Var4 = j93.a;
                                PlayerActivity playerActivity5 = playerActivity4;
                                j93.v(playerActivity5).edit().putFloat("subtitle_scale", fFloatValue).apply();
                                playerActivity5.D0();
                            }
                        });
                        radioGroup.addView(radioButton);
                    }
                    linearLayout8.addView(radioGroup);
                    linearLayout8.addView(PlayerActivity.Z4(playerActivity4, f3, i18));
                    linearLayout8.addView(PlayerActivity.X4(playerActivity4, i18, f3, R.string.subtitle_style_position));
                    Slider slider = new Slider(playerActivity4, null);
                    slider.setValueFrom(-8.0f);
                    slider.setValueTo(8.0f);
                    slider.setStepSize(1.0f);
                    j93 j93Var4 = j93.a;
                    slider.setValue(j93.k0(playerActivity4));
                    slider.setLabelFormatter(new w03(playerActivity4));
                    slider.g0.add(new zc0(playerActivity4, 2));
                    int i21 = gv0.a;
                    gv0.h(slider);
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams4.leftMargin = i18;
                    layoutParams4.rightMargin = i18;
                    slider.setLayoutParams(layoutParams4);
                    linearLayout8.addView(slider);
                    LinearLayout linearLayout9 = new LinearLayout(playerActivity4);
                    linearLayout9.setOrientation(0);
                    linearLayout9.setPadding(i18, 0, i18, 0);
                    TextView textView5 = new TextView(playerActivity4);
                    textView5.setText(R.string.subtitle_position_higher);
                    textView5.setTextSize(12.0f);
                    textView5.setTextColor(Color.parseColor("#8AFFFFFF"));
                    linearLayout9.addView(textView5, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    TextView textView6 = new TextView(playerActivity4);
                    textView6.setText(R.string.subtitle_position_lower);
                    textView6.setTextSize(12.0f);
                    textView6.setTextColor(Color.parseColor("#8AFFFFFF"));
                    textView6.setGravity(8388613);
                    linearLayout9.addView(textView6, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    linearLayout8.addView(linearLayout9);
                    linearLayout8.addView(PlayerActivity.Z4(playerActivity4, f3, i18));
                    SwitchCompat switchCompat = new SwitchCompat(playerActivity4, null);
                    switchCompat.setChecked(j93.v(playerActivity4).getBoolean("subtitle_bg", false));
                    switchCompat.setOnCheckedChangeListener(new d90(playerActivity4, 1));
                    linearLayout8.addView(PlayerActivity.Y4(playerActivity4, i18, f3, R.string.subtitle_style_bg, switchCompat, new a7(switchCompat, 9)));
                    ImageView imageView2 = new ImageView(playerActivity4);
                    int[] iArr = cd0.a;
                    imageView2.setImageDrawable(cd0.d(playerActivity4, j93.j0(playerActivity4)));
                    linearLayout8.addView(PlayerActivity.Y4(playerActivity4, i18, f3, R.string.settings_subtitle_color, imageView2, new s(playerActivity4, imageView2, 17)));
                    ScrollView scrollView3 = new ScrollView(playerActivity4);
                    scrollView3.addView(linearLayout8);
                    gv0.a(scrollView3);
                    j9 j9Var5 = new j9(playerActivity4);
                    j9Var5.l(R.string.subtitle_style_title);
                    k9 k9VarM2 = j9Var5.setView(scrollView3).setPositiveButton(android.R.string.ok, null).m();
                    playerActivity4.h3(k9VarM2);
                    gv0.m(k9VarM2);
                    if (zC3) {
                        k9VarM2.setOnDismissListener(new b13(2, playerActivity4));
                    }
                }
                return pu4Var;
            case 16:
                mi3 mi3Var4 = PlayerActivity.b9;
                try {
                    playerActivity.w5.a(new String[]{"*/*"});
                    objA3 = pu4Var;
                } catch (Throwable th3) {
                    objA3 = o56.a(th3);
                }
                if (em3.a(objA3) != null) {
                    l46.c(pi5.a(playerActivity), jw0.b, new u13(i2, qj0Var, playerActivity), 2);
                }
                return pu4Var;
            case 17:
                PlayerActivity playerActivity5 = this.S;
                if (playerActivity5.F7 != null) {
                    playerActivity5.C8 = true;
                    playerActivity5.G8 = null;
                    TextView textView7 = new TextView(playerActivity5);
                    textView7.setTextSize(18.0f);
                    textView7.setGravity(17);
                    textView7.setTextColor(-1);
                    textView7.setPadding(0, 24, 0, 8);
                    textView7.setText(playerActivity5.getString(R.string.subtitle_sync_offset_fmt, Double.valueOf(playerActivity5.I7 / 1000.0d)));
                    TextView textView8 = new TextView(playerActivity5);
                    textView8.setTextSize(12.0f);
                    textView8.setGravity(17);
                    textView8.setTextColor(Color.parseColor("#AAFFFFFF"));
                    textView8.setPadding(32, 0, 32, 16);
                    textView8.setText(playerActivity5.getString(R.string.subtitle_sync_hint));
                    s sVar = new s(textView7, playerActivity5, 18);
                    LinearLayout linearLayout10 = new LinearLayout(playerActivity5);
                    linearLayout10.setOrientation(1);
                    linearLayout10.addView(textView7);
                    linearLayout10.addView(textView8);
                    linearLayout10.addView(PlayerActivity.a5(playerActivity5, sVar, 2000L, R.string.subtitle_sync_earlier_big, R.string.subtitle_sync_later_big));
                    linearLayout10.addView(PlayerActivity.a5(playerActivity5, sVar, 250L, R.string.subtitle_sync_earlier, R.string.subtitle_sync_later));
                    int i22 = gv0.a;
                    j9 j9Var6 = new j9(playerActivity5);
                    j9Var6.l(R.string.subtitle_sync_title);
                    gv0.m(j9Var6.setView(linearLayout10).g(R.string.subtitle_sync_reset, new uz2(4, playerActivity5)).setPositiveButton(android.R.string.ok, new uz2(i2, playerActivity5)).m());
                } else {
                    df6.o(playerActivity5, R.string.sync_only_downloaded, false);
                }
                return pu4Var;
            case 18:
                playerActivity.finish();
                return pu4Var;
            default:
                g71 g71Var4 = playerActivity.t0;
                return Long.valueOf(g71Var4 != null ? g71Var4.P0() : 0L);
        }
    }
}
