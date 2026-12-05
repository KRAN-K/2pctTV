package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Base64;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.R;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbExtras;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.tv.TvDevicesActivity;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.TvMyListActivity;
import org.clipbox.player.tv.TvProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class le4 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ le4(Object obj, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.V = obj;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                le4 le4Var = new le4((TmdbMovie) this.V, qj0Var, 0);
                le4Var.T = obj;
                return le4Var;
            case 1:
                le4 le4Var2 = new le4((ArrayList) this.U, (Map) this.V, qj0Var, 1);
                le4Var2.T = obj;
                return le4Var2;
            case 2:
                le4 le4Var3 = new le4((ArrayList) this.U, (ArrayList) this.V, qj0Var, 2);
                le4Var3.T = obj;
                return le4Var3;
            case 3:
                le4 le4Var4 = new le4((TvDetailActivity) this.U, (gr4) this.V, qj0Var, 3);
                le4Var4.T = obj;
                return le4Var4;
            case 4:
                le4 le4Var5 = new le4((TvDetailActivity) this.U, (TmdbMovie) this.V, qj0Var, 4);
                le4Var5.T = obj;
                return le4Var5;
            case 5:
                return new le4((String) this.U, (xn) this.T, (TvDevicesActivity) this.V, qj0Var, 5);
            case 6:
                return new le4((String) this.U, (View) this.T, (TvDevicesActivity) this.V, qj0Var, 6);
            case 7:
                le4 le4Var6 = new le4((TvHomeActivity) this.U, (gr4) this.V, qj0Var, 7);
                le4Var6.T = obj;
                return le4Var6;
            case 8:
                le4 le4Var7 = new le4((ConcurrentHashMap) this.U, (TmdbMovie) this.V, qj0Var, 8);
                le4Var7.T = obj;
                return le4Var7;
            case 9:
                le4 le4Var8 = new le4((TvHomeActivity) this.U, (ArrayList) this.V, qj0Var, 9);
                le4Var8.T = obj;
                return le4Var8;
            case 10:
                le4 le4Var9 = new le4((TvMyListActivity) this.U, (ArrayList) this.V, qj0Var, 10);
                le4Var9.T = obj;
                return le4Var9;
            case 11:
                le4 le4Var10 = new le4((TvProfileEditActivity) this.U, (Uri) this.V, qj0Var, 11);
                le4Var10.T = obj;
                return le4Var10;
            case 12:
                le4 le4Var11 = new le4((String) this.U, (yh3) this.V, qj0Var, 12);
                le4Var11.T = obj;
                return le4Var11;
            case 13:
                le4 le4Var12 = new le4((String) this.V, qj0Var, 13);
                le4Var12.T = obj;
                return le4Var12;
            default:
                return new le4((yb4) this.U, (q65) this.T, (ou2) this.V, qj0Var, 14);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
        }
        return ((le4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:226:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:229:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:231:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:232:0x03ff  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v70, types: [rf1, v54] */
    /* JADX WARN: Type inference failed for: r9v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v34 */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws Throwable {
        Integer num;
        String str;
        int id;
        String str2;
        Object objH;
        Object objC;
        Object objC2;
        CastMember castMemberCopy$default;
        Object objA;
        Object objQ0;
        Object objA2;
        String title;
        Object objTrailerYoutubeKey;
        Object obj2;
        Object obj3;
        Object objA3;
        int i;
        ArrayList arrayList;
        Object objInvoke;
        Object objA4;
        Object objE;
        Object objG;
        Object objA5;
        Object objA6;
        WebView webView;
        Object objF;
        WebView webView2;
        Throwable th;
        int i2 = 3;
        ?? r9 = 0;
        int i3 = 0;
        int i4 = 1;
        switch (this.R) {
            case 0:
                TmdbMovie tmdbMovie = (TmdbMovie) this.V;
                tk0 tk0Var = tk0.R;
                int i5 = this.S;
                if (i5 == 0) {
                    o56.d(obj);
                    num = new Integer(tmdbMovie.getId());
                    ConcurrentHashMap concurrentHashMap = me4.P;
                    me4 me4Var = me4.a;
                    str = (String) concurrentHashMap.get(me4.B(tmdbMovie.getId(), tmdbMovie.getMediaType()));
                    if (str == null) {
                        if (xv1.a(tmdbMovie.getMediaType(), "tv")) {
                            id = tmdbMovie.getId();
                            str2 = "/tv/";
                        } else {
                            id = tmdbMovie.getId();
                            str2 = "/movie/";
                        }
                        String strL = cd2.l(id, str2);
                        this.T = tmdbMovie;
                        this.U = num;
                        this.S = 1;
                        objH = me4.H(me4Var, strL, null, "en-US", 0, this, 10);
                        if (objH == tk0Var) {
                            return tk0Var;
                        }
                    }
                    return new qw2(num, str);
                }
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Integer num2 = (Integer) this.U;
                tmdbMovie = (TmdbMovie) this.T;
                o56.d(obj);
                num = num2;
                objH = obj;
                tw1 tw1Var = (tw1) objH;
                String strW = tw1Var != null ? tw1Var.w("title", "") : null;
                if (strW == null) {
                    strW = "";
                }
                if (c24.J(strW)) {
                    String strW2 = tw1Var != null ? tw1Var.w("name", "") : null;
                    str = strW2 != null ? strW2 : "";
                } else {
                    str = strW;
                }
                if (!c24.J(str)) {
                    ConcurrentHashMap concurrentHashMap2 = me4.P;
                    me4 me4Var2 = me4.a;
                    concurrentHashMap2.put(me4.B(tmdbMovie.getId(), tmdbMovie.getMediaType()), str);
                }
                return new qw2(num, str);
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i6 = this.S;
                if (i6 == 0) {
                    o56.d(obj);
                    sk0 sk0Var = (sk0) this.T;
                    ArrayList arrayList2 = (ArrayList) this.U;
                    Map map = (Map) this.V;
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj4 = arrayList2.get(i7);
                        i7++;
                        if (!map.containsKey(new Integer(((TmdbMovie) obj4).getId()))) {
                            arrayList3.add(obj4);
                        }
                    }
                    List listP0 = ic0.p0(arrayList3, 12);
                    ArrayList arrayList4 = new ArrayList(kc0.B(listP0, 10));
                    Iterator it = listP0.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(l46.a(sk0Var, jw0.b, new le4((TmdbMovie) it.next(), null, i3), 2));
                    }
                    this.S = 1;
                    objC = x26.c(arrayList4, this);
                    if (objC == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objC = obj;
                }
                return q82.k((Iterable) objC);
            case 2:
                qj0 qj0Var = null;
                tk0 tk0Var3 = tk0.R;
                int i8 = this.S;
                if (i8 == 0) {
                    o56.d(obj);
                    sk0 sk0Var2 = (sk0) this.T;
                    ArrayList arrayList5 = (ArrayList) this.U;
                    ArrayList arrayList6 = new ArrayList(kc0.B(arrayList5, 10));
                    int size2 = arrayList5.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj5 = arrayList5.get(i9);
                        i9++;
                        arrayList6.add(l46.a(sk0Var2, jw0.b, new rq((CastMember) obj5, qj0Var, 29), 2));
                        qj0Var = null;
                    }
                    this.S = 1;
                    objC2 = x26.c(arrayList6, this);
                    if (objC2 == tk0Var3) {
                        return tk0Var3;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objC2 = obj;
                }
                Map mapK = q82.k((Iterable) objC2);
                me4 me4Var3 = me4.a;
                if (me4.x) {
                    me4.x = false;
                    try {
                        tw1 tw1Var2 = new tw1();
                        for (Map.Entry entry : me4.v.entrySet()) {
                            tw1Var2.y((String) entry.getValue(), String.valueOf(((Number) entry.getKey()).intValue()));
                        }
                        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                        r66.c().getSharedPreferences("tmdb_latin_names", 0).edit().putString("data", tw1Var2.toString()).apply();
                        break;
                    } catch (Throwable unused) {
                    }
                }
                ArrayList arrayList7 = (ArrayList) this.V;
                ArrayList arrayList8 = new ArrayList(kc0.B(arrayList7, 10));
                int size3 = arrayList7.size();
                while (i3 < size3) {
                    Object obj6 = arrayList7.get(i3);
                    i3++;
                    CastMember castMember = (CastMember) obj6;
                    String str3 = (String) mapK.get(new Integer(castMember.getId()));
                    if (str3 != null && (castMemberCopy$default = CastMember.copy$default(castMember, 0, str3, null, null, 13, null)) != null) {
                        castMember = castMemberCopy$default;
                    }
                    arrayList8.add(castMember);
                }
                return arrayList8;
            case 3:
                pu4 pu4Var = pu4.a;
                ArrayList arrayList9 = ((gr4) this.V).f;
                TvDetailActivity tvDetailActivity = (TvDetailActivity) this.U;
                tk0 tk0Var4 = tk0.R;
                int i10 = this.S;
                try {
                    if (i10 == 0) {
                        o56.d(obj);
                        me4 me4Var4 = me4.a;
                        int i11 = tvDetailActivity.y0;
                        String str4 = tvDetailActivity.z0;
                        this.S = 1;
                        objQ0 = me4.a.q0(i11, 1, this, str4);
                        if (objQ0 == tk0Var4) {
                            return tk0Var4;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                        objQ0 = obj;
                    }
                    objA = (List) objQ0;
                    break;
                } catch (Throwable th2) {
                    objA = o56.a(th2);
                }
                j21 j21Var = j21.R;
                boolean z = objA instanceof dm3;
                Object obj7 = objA;
                if (z) {
                    obj7 = j21Var;
                }
                List list = (List) obj7;
                if (tvDetailActivity.isFinishing() || tvDetailActivity.isDestroyed()) {
                    return pu4Var;
                }
                arrayList9.clear();
                arrayList9.addAll(list);
                ln4 ln4Var = (ln4) ic0.c0(tvDetailActivity.v0);
                if (ln4Var == null) {
                    return pu4Var;
                }
                ln4Var.b.notifyDataSetChanged();
                return pu4Var;
            case 4:
                TmdbMovie tmdbMovie2 = (TmdbMovie) this.V;
                TvDetailActivity tvDetailActivity2 = (TvDetailActivity) this.U;
                tk0 tk0Var5 = tk0.R;
                int i12 = this.S;
                try {
                    if (i12 == 0) {
                        o56.d(obj);
                        TmdbExtras tmdbExtras = TmdbExtras.INSTANCE;
                        int i13 = tvDetailActivity2.y0;
                        String str5 = tvDetailActivity2.z0;
                        this.S = 1;
                        objTrailerYoutubeKey = tmdbExtras.trailerYoutubeKey(i13, str5, this);
                        if (objTrailerYoutubeKey == tk0Var5) {
                            return tk0Var5;
                        }
                    } else {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                        objTrailerYoutubeKey = obj;
                    }
                    objA2 = (String) objTrailerYoutubeKey;
                } catch (Throwable th3) {
                    objA2 = o56.a(th3);
                }
                boolean z2 = objA2 instanceof dm3;
                Object obj8 = objA2;
                if (z2) {
                    obj8 = null;
                }
                String str6 = (String) obj8;
                List list2 = nj4.a;
                if (tmdbMovie2 == null || (title = tmdbMovie2.getTitle()) == null) {
                    title = tvDetailActivity2.A0;
                }
                if (!nj4.a(tvDetailActivity2, str6, title, tmdbMovie2 != null ? tmdbMovie2.getYear() : null)) {
                    int i14 = TvDetailActivity.Y0;
                    df6.m(tvDetailActivity2, R.string.detail_failed_load, false);
                }
                return pu4.a;
            case 5:
                tk0 tk0Var6 = tk0.R;
                int i15 = this.S;
                if (i15 == 0) {
                    o56.d(obj);
                    cr crVar = cr.a;
                    String str7 = (String) this.U;
                    int i16 = ((xn) this.T).a;
                    this.S = 1;
                    Object objE0 = crVar.e0(i16, this, str7);
                    if (objE0 == tk0Var6) {
                        return tk0Var6;
                    }
                    obj2 = objE0;
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    obj2 = ((em3) obj).R;
                }
                TvDevicesActivity tvDevicesActivity = (TvDevicesActivity) this.V;
                if (em3.a(obj2) == null) {
                    ((Boolean) obj2).getClass();
                    int i17 = TvDevicesActivity.u0;
                    tvDevicesActivity.w();
                } else {
                    df6.m(tvDevicesActivity, R.string.premium_unavailable, false);
                }
                return pu4.a;
            case 6:
                tk0 tk0Var7 = tk0.R;
                int i18 = this.S;
                if (i18 == 0) {
                    o56.d(obj);
                    cr crVar2 = cr.a;
                    String str8 = (String) this.U;
                    this.S = 1;
                    Object objO = crVar2.o(str8, this);
                    if (objO == tk0Var7) {
                        return tk0Var7;
                    }
                    obj3 = objO;
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    obj3 = ((em3) obj).R;
                }
                TvDevicesActivity tvDevicesActivity2 = (TvDevicesActivity) this.V;
                if (em3.a(obj3) == null) {
                    wn wnVar = (wn) obj3;
                    TextView textView = tvDevicesActivity2.r0;
                    if (textView == null) {
                        xv1.q("summary");
                        throw null;
                    }
                    ArrayList arrayList10 = wnVar.b;
                    textView.setText(arrayList10.isEmpty() ? tvDevicesActivity2.getString(R.string.devices_empty) : tvDevicesActivity2.getString(R.string.devices_summary_fmt, Integer.valueOf(arrayList10.size()), Integer.valueOf(wnVar.a)));
                    LinearLayout linearLayout = tvDevicesActivity2.q0;
                    if (linearLayout == null) {
                        xv1.q("list");
                        throw null;
                    }
                    linearLayout.removeAllViews();
                    float f = tvDevicesActivity2.getResources().getDisplayMetrics().density;
                    yh3 yh3Var = new yh3();
                    for (xn xnVar : ic0.o0(new nn4(0), arrayList10)) {
                        TextView textView2 = new TextView(tvDevicesActivity2);
                        ?? r16 = r9;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(t00.p(d96.a(tvDevicesActivity2, xnVar), xnVar.f ? t00.z("  ·  ", tvDevicesActivity2.getString(R.string.devices_this_device)) : ""));
                        spannableStringBuilder.append((CharSequence) "\n");
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) d96.b(tvDevicesActivity2, xnVar));
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(tvDevicesActivity2.getColor(R.color.tv_text_muted)), length, spannableStringBuilder.length(), 0);
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 0);
                        textView2.setText(spannableStringBuilder);
                        textView2.setTextColor(tvDevicesActivity2.getColor(R.color.tv_text_primary));
                        textView2.setTextSize(17.0f);
                        textView2.setBackgroundResource(R.drawable.tv_action_row_bg);
                        textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(xnVar.c.equals("tv") ? R.drawable.ic_device_tv : R.drawable.ic_device_phone, 0, 0, 0);
                        textView2.setCompoundDrawablePadding((int) (16 * f));
                        textView2.setCompoundDrawableTintList(ColorStateList.valueOf(tvDevicesActivity2.getColor(R.color.tv_text_secondary)));
                        int i19 = (int) (10 * f);
                        textView2.setPadding((int) (18 * f), i19, (int) (14 * f), i19);
                        textView2.setMinHeight((int) (62 * f));
                        textView2.setGravity(16);
                        textView2.setClickable(true);
                        textView2.setFocusable(true);
                        textView2.setOnClickListener(new v5(tvDevicesActivity2, xnVar, 24));
                        LinearLayout linearLayout2 = tvDevicesActivity2.q0;
                        if (linearLayout2 == null) {
                            xv1.q("list");
                            throw r16;
                        }
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams.bottomMargin = (int) (8 * f);
                        linearLayout2.addView(textView2, layoutParams);
                        xn4.b(textView2, 12.0f, false, 8);
                        if (yh3Var.R == null) {
                            yh3Var.R = textView2;
                        }
                        r9 = r16;
                    }
                    View view = (View) yh3Var.R;
                    if (view != null) {
                        view.post(new j73(yh3Var, 17));
                    }
                } else {
                    TextView textView3 = tvDevicesActivity2.r0;
                    if (textView3 == null) {
                        xv1.q("summary");
                        throw null;
                    }
                    textView3.setText(tvDevicesActivity2.getString(R.string.premium_unavailable));
                }
                ((View) this.T).setVisibility(8);
                return pu4.a;
            case 7:
                pu4 pu4Var2 = pu4.a;
                TvHomeActivity tvHomeActivity = (TvHomeActivity) this.U;
                gr4 gr4Var = (gr4) this.V;
                tk0 tk0Var8 = tk0.R;
                int i20 = this.S;
                try {
                    if (i20 == 0) {
                        o56.d(obj);
                        ?? r4 = gr4Var.e;
                        Integer num3 = new Integer(1);
                        this.S = 1;
                        objInvoke = r4.invoke(num3, this);
                        if (objInvoke == tk0Var8) {
                            return tk0Var8;
                        }
                    } else {
                        if (i20 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                        objInvoke = obj;
                    }
                    objA3 = (List) objInvoke;
                    break;
                } catch (Throwable th4) {
                    objA3 = o56.a(th4);
                }
                j21 j21Var2 = j21.R;
                boolean z3 = objA3 instanceof dm3;
                Object obj9 = objA3;
                if (z3) {
                    obj9 = j21Var2;
                }
                List list3 = (List) obj9;
                if (tvHomeActivity.isFinishing() || tvHomeActivity.isDestroyed()) {
                    return pu4Var2;
                }
                if (list3.isEmpty() && !tvHomeActivity.U0) {
                    if (wg0.a(tvHomeActivity) && ((arrayList = tvHomeActivity.B0) == null || !arrayList.isEmpty())) {
                        int size4 = arrayList.size();
                        while (true) {
                            if (i3 < size4) {
                                Object obj10 = arrayList.get(i3);
                                i3++;
                                gr4 gr4Var2 = (gr4) obj10;
                                if (!gr4Var2.g || gr4Var2.f.isEmpty()) {
                                }
                            } else if (wg0.a(tvHomeActivity)) {
                                tvHomeActivity.U0 = true;
                                if (!wg0.b(tvHomeActivity, new qo4(tvHomeActivity, i2))) {
                                    if (wg0.a(tvHomeActivity)) {
                                        i = R.string.error_no_content_pull_to_refresh;
                                    } else {
                                        i = R.string.error_no_internet_pull_to_refresh;
                                    }
                                    df6.m(tvHomeActivity, i, true);
                                }
                            } else {
                                tvHomeActivity.U0 = true;
                                if (!wg0.b(tvHomeActivity, new qo4(tvHomeActivity, i2))) {
                                    if (wg0.a(tvHomeActivity)) {
                                        i = R.string.error_no_internet_pull_to_refresh;
                                    } else {
                                        i = R.string.error_no_content_pull_to_refresh;
                                    }
                                    df6.m(tvHomeActivity, i, true);
                                }
                            }
                        }
                    } else if (wg0.a(tvHomeActivity) || me4.p0(me4.a)) {
                        tvHomeActivity.U0 = true;
                        if (!wg0.b(tvHomeActivity, new qo4(tvHomeActivity, i2))) {
                            if (wg0.a(tvHomeActivity)) {
                                i = R.string.error_no_internet_pull_to_refresh;
                            } else {
                                i = R.string.error_no_content_pull_to_refresh;
                            }
                            df6.m(tvHomeActivity, i, true);
                        }
                    }
                }
                gr4Var.g = true;
                ArrayList arrayList11 = gr4Var.f;
                arrayList11.clear();
                arrayList11.addAll(list3);
                rq4 rq4Var = gr4Var.i;
                if (rq4Var == null) {
                    return pu4Var2;
                }
                rq4Var.notifyDataSetChanged();
                return pu4Var2;
            case 8:
                TmdbMovie tmdbMovie3 = (TmdbMovie) this.V;
                tk0 tk0Var9 = tk0.R;
                int i21 = this.S;
                try {
                    if (i21 == 0) {
                        o56.d(obj);
                        gp4 gp4Var = gp4.a;
                        this.S = 1;
                        objE = gp4Var.e(tmdbMovie3.getId(), this, tmdbMovie3.getMediaType());
                        if (objE == tk0Var9) {
                            return tk0Var9;
                        }
                    } else {
                        if (i21 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                        objE = obj;
                    }
                    objA4 = (String) objE;
                    break;
                } catch (Throwable th5) {
                    objA4 = o56.a(th5);
                }
                if ((objA4 instanceof dm3 ? null : objA4) != null) {
                    ((ConcurrentHashMap) this.U).put(new Integer(tmdbMovie3.getId()), Boolean.TRUE);
                }
                return pu4.a;
            case 9:
                pu4 pu4Var3 = pu4.a;
                TvHomeActivity tvHomeActivity2 = (TvHomeActivity) this.U;
                tk0 tk0Var10 = tk0.R;
                int i22 = this.S;
                try {
                    if (i22 == 0) {
                        o56.d(obj);
                        ArrayList arrayList12 = (ArrayList) this.V;
                        me4 me4Var5 = me4.a;
                        this.S = 1;
                        if (me4Var5.J0(arrayList12, this) == tk0Var10) {
                            return tk0Var10;
                        }
                    } else {
                        if (i22 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    break;
                } catch (Throwable th6) {
                    o56.a(th6);
                }
                if (tvHomeActivity2.isFinishing() || tvHomeActivity2.isDestroyed() || !xv1.a(tvHomeActivity2.D0, "home") || !tvHomeActivity2.I0) {
                    return pu4Var3;
                }
                tvHomeActivity2.J0 = ic0.a0(d24.c(tvHomeActivity2), ",", null, null, uc4.X, 30);
                if (!xv1.a(tvHomeActivity2.D0, "home")) {
                    return pu4Var3;
                }
                l46.c(pi5.a(tvHomeActivity2), null, new so4(tvHomeActivity2, r9, i4), 3);
                return pu4Var3;
            case 10:
                TvMyListActivity tvMyListActivity = (TvMyListActivity) this.U;
                tk0 tk0Var11 = tk0.R;
                int i23 = this.S;
                try {
                    if (i23 == 0) {
                        o56.d(obj);
                        ArrayList arrayList13 = (ArrayList) this.V;
                        me4 me4Var6 = me4.a;
                        this.S = 1;
                        if (me4Var6.J0(arrayList13, this) == tk0Var11) {
                            return tk0Var11;
                        }
                    } else {
                        if (i23 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    break;
                } catch (Throwable th7) {
                    o56.a(th7);
                }
                if (!tvMyListActivity.isFinishing() && !tvMyListActivity.isDestroyed()) {
                    tvMyListActivity.w0();
                }
                return pu4.a;
            case 11:
                pu4 pu4Var4 = pu4.a;
                TvProfileEditActivity tvProfileEditActivity = (TvProfileEditActivity) this.U;
                tk0 tk0Var12 = tk0.R;
                int i24 = this.S;
                if (i24 == 0) {
                    o56.d(obj);
                    sk0 sk0Var3 = (sk0) this.T;
                    Uri uri = (Uri) this.V;
                    this.T = sk0Var3;
                    this.S = 1;
                    objG = l46.g(jw0.b, new zm(tvProfileEditActivity, uri, r9, i3), this);
                    if (objG == tk0Var12) {
                        return tk0Var12;
                    }
                } else {
                    if (i24 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objG = obj;
                }
                String str9 = (String) objG;
                if (str9 == null) {
                    df6.o(tvProfileEditActivity, R.string.avatar_process_failed, false);
                    return pu4Var4;
                }
                tvProfileEditActivity.y0 = str9;
                try {
                    byte[] bArrDecode = Base64.decode(str9, 0);
                    objA5 = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    break;
                } catch (Throwable th8) {
                    objA5 = o56.a(th8);
                }
                tvProfileEditActivity.z0 = (Bitmap) (objA5 instanceof dm3 ? null : objA5);
                tvProfileEditActivity.x0 = "photo-new";
                tvProfileEditActivity.w();
                tvProfileEditActivity.y();
                return pu4Var4;
            case 12:
                tk0 tk0Var13 = tk0.R;
                int i25 = this.S;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                sk0 sk0Var4 = (sk0) this.T;
                mv1 mv1Var = new mv1(1, 8, 1);
                String str10 = (String) this.U;
                yh3 yh3Var2 = (yh3) this.V;
                ArrayList arrayList14 = new ArrayList(kc0.B(mv1Var, 10));
                Iterator it2 = mv1Var.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it2;
                    if (!lv1Var.T) {
                        this.S = 1;
                        Object objC3 = x26.c(arrayList14, this);
                        return objC3 == tk0Var13 ? tk0Var13 : objC3;
                    }
                    arrayList14.add(l46.a(sk0Var4, null, new s60(lv1Var.nextInt(), str10, yh3Var2, (qj0) null), 3));
                }
                break;
            case 13:
                tk0 tk0Var14 = tk0.R;
                int i26 = this.S;
                if (i26 == 0) {
                    o56.d(obj);
                    sk0 sk0Var5 = (sk0) this.T;
                    List list4 = j35.a;
                    try {
                        ClipBoxApplication clipBoxApplication2 = ClipBoxApplication.Z;
                        WebView webView3 = new WebView(r66.c());
                        webView3.getSettings().setJavaScriptEnabled(true);
                        webView3.getSettings().setDomStorageEnabled(true);
                        webView3.getSettings().setDatabaseEnabled(true);
                        webView3.getSettings().setUserAgentString(WebSettings.getDefaultUserAgent(webView3.getContext()));
                        CookieManager.getInstance().setAcceptCookie(true);
                        CookieManager.getInstance().setAcceptThirdPartyCookies(webView3, true);
                        objA6 = webView3;
                    } catch (Throwable th9) {
                        objA6 = o56.a(th9);
                    }
                    boolean z4 = objA6 instanceof dm3;
                    Object obj11 = objA6;
                    if (z4) {
                        obj11 = null;
                    }
                    webView = (WebView) obj11;
                    if (webView == null) {
                        return null;
                    }
                    try {
                        rc4 rc4Var = new rc4(webView, (String) this.V, (qj0) null);
                        this.T = sk0Var5;
                        this.U = webView;
                        this.S = 1;
                        objF = d96.f(25000L, rc4Var, this);
                        if (objF == tk0Var14) {
                            return tk0Var14;
                        }
                        webView2 = webView;
                    } catch (Throwable th10) {
                        th = th10;
                        th = th;
                        webView.stopLoading();
                        webView.destroy();
                        throw th;
                    }
                    break;
                } else {
                    if (i26 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    webView2 = (WebView) this.U;
                    try {
                        o56.d(obj);
                        objF = obj;
                    } catch (Throwable th11) {
                        th = th11;
                        webView = webView2;
                        th = th;
                        try {
                            webView.stopLoading();
                            webView.destroy();
                            throw th;
                        } catch (Throwable th12) {
                            o56.a(th12);
                            throw th;
                        }
                    }
                }
                String str11 = (String) objF;
                try {
                    webView2.stopLoading();
                    webView2.destroy();
                    return str11;
                } catch (Throwable th13) {
                    o56.a(th13);
                    return str11;
                }
            default:
                q65 q65Var = (q65) this.T;
                tk0 tk0Var15 = tk0.R;
                int i27 = this.S;
                if (i27 == 0) {
                    o56.d(obj);
                    yb4 yb4Var = (yb4) this.U;
                    yb4Var.getClass();
                    List list5 = (List) yb4Var.S;
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj12 : list5) {
                        if (((rh0) obj12).b(q65Var)) {
                            arrayList15.add(obj12);
                        }
                    }
                    ArrayList arrayList16 = new ArrayList(kc0.B(arrayList15, 10));
                    int size5 = arrayList15.size();
                    int i28 = 0;
                    while (i28 < size5) {
                        Object obj13 = arrayList15.get(i28);
                        i28++;
                        rh0 rh0Var = (rh0) obj13;
                        rh0Var.getClass();
                        arrayList16.add(new vz(new rq(rh0Var, r9, 7)));
                    }
                    vz vzVar = new vz((jb1[]) ic0.w0(arrayList16).toArray(new jb1[0]));
                    boolean z5 = vzVar instanceof do2;
                    jb1 sw0Var = vzVar;
                    if (!z5) {
                        sw0Var = new sw0(vzVar);
                    }
                    rw0 rw0Var = new rw0((ou2) this.V, q65Var);
                    this.S = 1;
                    if (sw0Var.collect(rw0Var, this) == tk0Var15) {
                        return tk0Var15;
                    }
                } else {
                    if (i27 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ le4(Object obj, Object obj2, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = obj;
        this.V = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ le4(Object obj, Object obj2, Object obj3, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = obj;
        this.T = obj2;
        this.V = obj3;
    }
}
