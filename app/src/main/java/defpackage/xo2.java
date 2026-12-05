package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvAboutActivity;
import org.clipbox.player.tv.TvPluginsActivity;
import org.clipbox.player.tv.TvSettingsActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.util.AutoFitGridLayoutManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xo2 extends c {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ xo2() {
        this.a = 3;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, java.util.List] */
    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        switch (this.a) {
            case 0:
                MyListActivity myListActivity = (MyListActivity) this.b;
                int i = MyListActivity.G0;
                return myListActivity.y() ? 1 : 5;
            case 1:
                return ((TvAboutActivity) this.b).s0.size();
            case 2:
                return ((TvPluginsActivity) this.b).s0.size();
            case 3:
                return this.b.size();
            default:
                return ((TvSettingsActivity) this.b).s0.size();
        }
    }

    @Override // androidx.recyclerview.widget.c
    public int getItemViewType(int i) {
        switch (this.a) {
            case 1:
                return ((TvAboutActivity) this.b).s0.get(i) instanceof jl4 ? 1 : 0;
            case 2:
                return !(((TvPluginsActivity) this.b).s0.get(i) instanceof jq4) ? 1 : 0;
            case 3:
            default:
                return super.getItemViewType(i);
            case 4:
                is4 is4Var = (is4) ((TvSettingsActivity) this.b).s0.get(i);
                if (is4Var instanceof es4) {
                    return 0;
                }
                return is4Var instanceof gs4 ? 2 : 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, java.util.List] */
    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        ?? r1;
        int i2;
        int i3;
        int i4 = 12;
        int i5 = 17;
        int i6 = 4;
        int i7 = 2;
        int i8 = 1;
        switch (this.a) {
            case 0:
                vo2 vo2Var = (vo2) gVar;
                xv1.f(vo2Var, "holder");
                TextView textView = vo2Var.c;
                ImageView imageView = vo2Var.d;
                RecyclerView recyclerView = vo2Var.b;
                recyclerView.setFocusable(false);
                recyclerView.setFocusableInTouchMode(false);
                recyclerView.setDescendantFocusability(262144);
                MyListActivity myListActivity = (MyListActivity) this.b;
                int i9 = MyListActivity.G0;
                if (myListActivity.y() || i != 4) {
                    recyclerView.setLayoutManager(new AutoFitGridLayoutManager(myListActivity));
                    if (c96.c(myListActivity)) {
                        imageView.setFocusable(false);
                        imageView.setFocusableInTouchMode(false);
                    }
                    if (c96.c(myListActivity) && recyclerView.getItemDecorationCount() == 0) {
                        recyclerView.i(new yi1((int) (8 * myListActivity.getResources().getDisplayMetrics().density)));
                        recyclerView.setClipToPadding(false);
                    }
                    recyclerView.setItemAnimator(null);
                    List listB = myListActivity.B(i);
                    if (!c24.J(myListActivity.r0)) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listB) {
                            String lowerCase = ((TmdbMovie) obj).getTitle().toLowerCase(Locale.ROOT);
                            xv1.e(lowerCase, "toLowerCase(...)");
                            if (c24.w(lowerCase, myListActivity.r0, false)) {
                                arrayList.add(obj);
                            }
                        }
                        listB = arrayList;
                    }
                    int i10 = myListActivity.y0;
                    int i11 = 3;
                    if (i10 == 1) {
                        listB = ic0.o0(new p42(i11), listB);
                    } else if (i10 == 2) {
                        listB = ic0.o0(new p42(i6), listB);
                    } else if (i10 == 3) {
                        listB = ic0.o0(new p42(i7), listB);
                    } else if (i10 == 4) {
                        listB = ic0.o0(new p42(5), listB);
                    }
                    recyclerView.setAdapter(new to2(myListActivity, listB, 1));
                    textView.setVisibility(listB.isEmpty() ? 0 : 8);
                    recyclerView.setVisibility(listB.isEmpty() ? 8 : 0);
                    imageView.setOnClickListener(new i(vo2Var, 14));
                    ArrayList arrayList2 = recyclerView.b1;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    recyclerView.j(new wo2(myListActivity, vo2Var));
                    MyListActivity.G(imageView, listB.size() > 9);
                    recyclerView.post(new mz0(myListActivity, vo2Var, i5));
                } else {
                    recyclerView.setLayoutManager(new AutoFitGridLayoutManager(myListActivity, 160, 2));
                    recyclerView.setItemAnimator(null);
                    if (c24.J(myListActivity.r0)) {
                        r1 = myListActivity.u0;
                    } else {
                        ?? r2 = myListActivity.u0;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : r2) {
                            String lowerCase2 = ((bw4) obj2).b.toLowerCase(Locale.ROOT);
                            xv1.e(lowerCase2, "toLowerCase(...)");
                            if (c24.w(lowerCase2, myListActivity.r0, false)) {
                                arrayList3.add(obj2);
                            }
                        }
                        r1 = arrayList3;
                    }
                    recyclerView.setAdapter(new to2(myListActivity, r1, 0));
                    textView.setVisibility(8);
                    recyclerView.setVisibility(0);
                    ArrayList arrayList4 = recyclerView.b1;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    imageView.setOnClickListener(null);
                    MyListActivity.G(imageView, false);
                }
                break;
            case 1:
                xv1.f(gVar, "holder");
                TvAboutActivity tvAboutActivity = (TvAboutActivity) this.b;
                ll4 ll4Var = (ll4) tvAboutActivity.s0.get(i);
                if (ll4Var instanceof jl4) {
                    sa6.b(tvAboutActivity, ((ml4) gVar).a, 64);
                } else if (ll4Var instanceof kl4) {
                    nl4 nl4Var = (nl4) gVar;
                    kl4 kl4Var = (kl4) ll4Var;
                    TextView textView2 = nl4Var.c;
                    CharSequence charSequence = kl4Var.b;
                    TextView textView3 = nl4Var.b;
                    String str = kl4Var.a;
                    textView3.setText(str);
                    TextView textView4 = nl4Var.d;
                    textView4.setVisibility(8);
                    TvAboutActivity tvAboutActivity2 = nl4Var.e;
                    boolean zA = xv1.a(str, tvAboutActivity2.getString(R.string.app_name));
                    View view = nl4Var.a;
                    view.setOnLongClickListener(!zA ? null : new l41(tvAboutActivity2, i8));
                    view.setLongClickable(zA);
                    if (kl4Var.c) {
                        HashMap map = tvAboutActivity2.v0;
                        Integer numValueOf = Integer.valueOf(i);
                        Object objV0 = map.get(numValueOf);
                        if (objV0 == null) {
                            int length = charSequence.length() - 1;
                            if (length >= 0) {
                                while (true) {
                                    int i12 = length - 1;
                                    if (p66.d(charSequence.charAt(length))) {
                                        if (i12 < 0) {
                                            length = -1;
                                        } else {
                                            length = i12;
                                        }
                                    }
                                }
                            } else {
                                length = -1;
                            }
                            ArrayList arrayListX = jc0.x(0);
                            int i13 = 0;
                            while (i13 <= length) {
                                int i14 = i13;
                                int i15 = -1;
                                int i16 = -1;
                                int i17 = 0;
                                while (i14 < charSequence.length() && i17 < i4 && i14 - i13 < 900) {
                                    char cCharAt = charSequence.charAt(i14);
                                    if (cCharAt == '\n') {
                                        i17++;
                                        i15 = i14;
                                    } else if (cCharAt == ' ') {
                                        i16 = i14;
                                    }
                                    i14++;
                                    i4 = 12;
                                }
                                if (i14 < charSequence.length()) {
                                    i2 = 12;
                                    if (i17 < 12 && ((i3 = i15) > i13 || (i3 = i16) > i13)) {
                                        i14 = i3 + 1;
                                    }
                                } else {
                                    i2 = 12;
                                }
                                i13 = i14;
                                if (i13 <= length) {
                                    arrayListX.add(Integer.valueOf(i13));
                                }
                                i4 = i2;
                            }
                            objV0 = ic0.v0(arrayListX);
                            map.put(numValueOf, objV0);
                        }
                        int[] iArr = (int[]) objV0;
                        if (iArr.length <= 1) {
                            textView2.setMaxLines(Integer.MAX_VALUE);
                            textView2.setText(charSequence);
                            view.setOnClickListener(null);
                        } else {
                            Integer num = (Integer) tvAboutActivity2.u0.get(Integer.valueOf(i));
                            if (num == null) {
                                num = 0;
                            }
                            int iD = q46.d(num.intValue(), 0, iArr.length - 1);
                            int i18 = iD + 1;
                            int length2 = i18 < iArr.length ? iArr[i18] : charSequence.length();
                            textView2.setMaxLines(Integer.MAX_VALUE);
                            textView2.setText(c24.p0(charSequence.subSequence(iArr[iD], length2)));
                            textView4.setVisibility(0);
                            textView4.setText(tvAboutActivity2.getString(i18 < iArr.length ? R.string.tv_read_more : R.string.tv_read_less) + "   " + i18 + " / " + iArr.length);
                            view.setOnClickListener(new bu0(tvAboutActivity2, i, iD, iArr, 1));
                        }
                    } else {
                        textView2.setMaxLines(Integer.MAX_VALUE);
                        textView2.setText(charSequence);
                        view.setOnClickListener(null);
                    }
                } else if (ll4Var instanceof il4) {
                    nl4 nl4Var2 = (nl4) gVar;
                    il4 il4Var = (il4) ll4Var;
                    nl4Var2.b.setText(il4Var.a);
                    TextView textView5 = nl4Var2.c;
                    textView5.setMaxLines(Integer.MAX_VALUE);
                    textView5.setText(il4Var.b);
                    nl4Var2.d.setVisibility(8);
                    nl4Var2.a.setOnClickListener(new i(il4Var, 20));
                }
                break;
            case 2:
                xv1.f(gVar, "holder");
                lq4 lq4Var = (lq4) ((TvPluginsActivity) this.b).s0.get(i);
                if (lq4Var instanceof jq4) {
                    ((hq4) gVar).a.setText(((jq4) lq4Var).a);
                } else if (lq4Var instanceof kq4) {
                    mq4 mq4Var = (mq4) gVar;
                    kq4 kq4Var = (kq4) lq4Var;
                    mq4Var.b(R.drawable.ic_extension, kq4Var.a, kq4Var.b);
                    TvPluginsActivity tvPluginsActivity = mq4Var.f;
                    mq4.a(mq4Var, tvPluginsActivity, kq4Var);
                    mq4Var.a.setOnClickListener(new f3(kq4Var, mq4Var, tvPluginsActivity, 15));
                } else if (lq4Var instanceof iq4) {
                    mq4 mq4Var2 = (mq4) gVar;
                    iq4 iq4Var = (iq4) lq4Var;
                    mq4Var2.b(iq4Var.c, iq4Var.a, iq4Var.b);
                    mq4Var2.e.setVisibility(8);
                    mq4Var2.a.setOnClickListener(new i(iq4Var, 22));
                }
                break;
            case 3:
                vr4 vr4Var = (vr4) gVar;
                xv1.f(vr4Var, "h");
                ImageView imageView2 = vr4Var.b;
                ImageView imageView3 = vr4Var.d;
                ur4 ur4Var = (ur4) this.b.get(i);
                TextView textView6 = vr4Var.c;
                String str2 = ur4Var.a;
                int i19 = ur4Var.b;
                textView6.setText(str2);
                View view2 = vr4Var.a;
                view2.setBackgroundResource(R.drawable.tv_chooser_row_bg);
                if (i19 == 0) {
                    imageView2.setVisibility(4);
                } else {
                    imageView2.setVisibility(0);
                    imageView2.setImageResource(i19);
                }
                view2.setOnClickListener(new i(ur4Var, 24));
                bf1 bf1Var = ur4Var.c;
                if (bf1Var == null) {
                    imageView3.setVisibility(8);
                    imageView3.setOnClickListener(null);
                    view2.setNextFocusRightId(-1);
                } else {
                    imageView3.setVisibility(0);
                    boolean z = xn4.a;
                    xn4.b(imageView3, 22.0f, false, 12);
                    imageView3.setOnClickListener(new o93(bf1Var, 1));
                    view2.setNextFocusRightId(imageView3.getId());
                    imageView3.setNextFocusLeftId(view2.getId());
                    imageView3.setNextFocusRightId(imageView3.getId());
                }
                break;
            default:
                xv1.f(gVar, "holder");
                TvSettingsActivity tvSettingsActivity = (TvSettingsActivity) this.b;
                is4 is4Var = (is4) tvSettingsActivity.s0.get(i);
                if (is4Var instanceof es4) {
                    ((bs4) gVar).a.setText(((es4) is4Var).a);
                } else if (is4Var instanceof gs4) {
                    sa6.b(tvSettingsActivity, ((ks4) gVar).a, 44);
                } else if (is4Var instanceof hs4) {
                    js4 js4Var = (js4) gVar;
                    hs4 hs4Var = (hs4) is4Var;
                    js4Var.b(hs4Var.e, hs4Var.b, hs4Var.c);
                    TvSettingsActivity tvSettingsActivity2 = js4Var.f;
                    js4.a(js4Var, tvSettingsActivity2, hs4Var);
                    js4Var.a.setOnClickListener(new f3(hs4Var, tvSettingsActivity2, js4Var, i5));
                } else if (is4Var instanceof ds4) {
                    js4 js4Var2 = (js4) gVar;
                    ds4 ds4Var = (ds4) is4Var;
                    js4Var2.b(ds4Var.c, ds4Var.a, ds4Var.b);
                    js4Var2.e.setText((CharSequence) ds4Var.d.invoke());
                    js4Var2.a.setOnClickListener(new f3(js4Var2.f, js4Var2, ds4Var, 16));
                } else if (is4Var instanceof fs4) {
                    js4 js4Var3 = (js4) gVar;
                    fs4 fs4Var = (fs4) is4Var;
                    String str3 = fs4Var.a;
                    js4Var3.b(fs4Var.c, str3, "");
                    js4Var3.e.setText(fs4Var.b);
                    TvSettingsActivity tvSettingsActivity3 = js4Var3.f;
                    boolean zEquals = str3.equals(tvSettingsActivity3.getString(R.string.settings_app_version));
                    View view3 = js4Var3.a;
                    view3.setOnClickListener(!zEquals ? null : new i(tvSettingsActivity3, 25));
                    view3.setOnLongClickListener(zEquals ? new l41(tvSettingsActivity3, i7) : null);
                    view3.setLongClickable(zEquals);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        switch (this.a) {
            case 0:
                xv1.f(viewGroup, "parent");
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.page_mylist, viewGroup, false);
                xv1.e(viewInflate, "inflate(...)");
                return new vo2(viewInflate);
            case 1:
                TvAboutActivity tvAboutActivity = (TvAboutActivity) this.b;
                xv1.f(viewGroup, "parent");
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                if (i == 1) {
                    View viewInflate2 = layoutInflaterFrom.inflate(R.layout.tv_about_socials, viewGroup, false);
                    xv1.e(viewInflate2, "inflate(...)");
                    return new ml4(viewInflate2);
                }
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.tv_about_text, viewGroup, false);
                xv1.c(viewInflate3);
                nl4 nl4Var = new nl4(tvAboutActivity, viewInflate3);
                boolean z = xn4.a;
                xn4.b(nl4Var.a, 12.0f, false, 8);
                return nl4Var;
            case 2:
                TvPluginsActivity tvPluginsActivity = (TvPluginsActivity) this.b;
                xv1.f(viewGroup, "parent");
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
                if (i == 0) {
                    View viewInflate4 = layoutInflaterFrom2.inflate(R.layout.tv_settings_header, viewGroup, false);
                    xv1.e(viewInflate4, "inflate(...)");
                    return new hq4(viewInflate4);
                }
                View viewInflate5 = layoutInflaterFrom2.inflate(R.layout.tv_settings_row, viewGroup, false);
                xv1.c(viewInflate5);
                mq4 mq4Var = new mq4(tvPluginsActivity, viewInflate5);
                boolean z2 = xn4.a;
                xn4.b(mq4Var.a, 12.0f, false, 8);
                return mq4Var;
            case 3:
                xv1.f(viewGroup, "parent");
                View viewInflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_suggestion_row, viewGroup, false);
                xv1.c(viewInflate6);
                vr4 vr4Var = new vr4(viewInflate6);
                boolean z3 = xn4.a;
                xn4.b(vr4Var.a, 12.0f, false, 8);
                return vr4Var;
            default:
                TvSettingsActivity tvSettingsActivity = (TvSettingsActivity) this.b;
                xv1.f(viewGroup, "parent");
                LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(viewGroup.getContext());
                if (i == 0) {
                    View viewInflate7 = layoutInflaterFrom3.inflate(R.layout.tv_settings_header, viewGroup, false);
                    xv1.e(viewInflate7, "inflate(...)");
                    return new bs4(viewInflate7);
                }
                if (i == 2) {
                    View viewInflate8 = layoutInflaterFrom3.inflate(R.layout.tv_settings_socials, viewGroup, false);
                    xv1.e(viewInflate8, "inflate(...)");
                    return new ks4(viewInflate8);
                }
                View viewInflate9 = layoutInflaterFrom3.inflate(R.layout.tv_settings_row, viewGroup, false);
                xv1.c(viewInflate9);
                js4 js4Var = new js4(tvSettingsActivity, viewInflate9);
                boolean z4 = xn4.a;
                xn4.b(js4Var.a, 12.0f, false, 8);
                return js4Var;
        }
    }

    public /* synthetic */ xo2(zc zcVar, int i) {
        this.a = i;
        this.b = zcVar;
    }
}
