package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.HeroFadeView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fw extends c {
    public final rn3 a;
    public TmdbMovie c;
    public q6 e;
    public int f;
    public boolean g;
    public RecyclerView h;
    public final int i;
    public final int j;
    public q6 k;
    public final /* synthetic */ BrowseActivity l;
    public final int b = 1000;
    public int d = -1;

    public fw(BrowseActivity browseActivity, rn3 rn3Var) {
        this.l = browseActivity;
        this.a = rn3Var;
        setHasStableIds(true);
        rn3Var.registerAdapterDataObserver(new cw(this, 0));
        this.i = 1001;
        this.j = 1002;
    }

    public static void a(ImageView imageView, Bitmap bitmap) {
        Context context = imageView.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
            int i = HeroFadeView.W;
            ad6.a(imageView, bitmap);
            if (imageView.getTag(R.id.tv_focus_applied) == null) {
                imageView.setTag(R.id.tv_focus_applied, Boolean.TRUE);
                imageView.addOnLayoutChangeListener(new bw());
            }
        }
    }

    public static void b(ImageView imageView, Bitmap bitmap) {
        HeroFadeView heroFadeView;
        int iIntValue;
        ViewParent parent = imageView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null || (heroFadeView = (HeroFadeView) viewGroup.findViewById(R.id.heroFade)) == null) {
            return;
        }
        int height = imageView.getHeight();
        Integer numValueOf = Integer.valueOf(height);
        if (height <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Integer numValueOf2 = layoutParams != null ? Integer.valueOf(layoutParams.height) : null;
            iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
        }
        if (bitmap == heroFadeView.T && iIntValue == heroFadeView.U) {
            return;
        }
        heroFadeView.T = bitmap;
        heroFadeView.U = iIntValue;
        heroFadeView.invalidate();
    }

    public final int c() {
        return this.a.a.size() - this.f;
    }

    public final boolean d() {
        if (this.e == null) {
            return false;
        }
        int size = this.a.a.size();
        int i = this.f;
        return 1 <= i && i < size;
    }

    public final int e(int i) {
        return (!d() || i <= c() + 1) ? i - 1 : i - 2;
    }

    public final boolean f(int i) {
        return d() && i == c() + 1;
    }

    public final void g(ImageView imageView, Bitmap bitmap, String str) {
        if (!this.l.J0) {
            imageView.animate().cancel();
            imageView.setImageBitmap(bitmap);
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
            imageView.setTag(R.id.heroBackdrop, str);
            imageView.post(new aw(this, imageView, bitmap, 0));
            return;
        }
        if (xv1.a(imageView.getTag(R.id.heroBackdrop), str)) {
            return;
        }
        imageView.setTag(R.id.heroBackdrop, str);
        imageView.animate().cancel();
        imageView.setImageBitmap(bitmap);
        imageView.post(new aw(this, imageView, bitmap, 1));
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.04f);
        imageView.setScaleY(1.04f);
        ViewPropertyAnimator viewPropertyAnimatorScaleY = imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f);
        xv1.e(viewPropertyAnimatorScaleY, "scaleY(...)");
        e26.a(viewPropertyAnimatorScaleY, 250L).setInterpolator(new DecelerateInterpolator(1.2f)).start();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return (d() ? 1 : 0) + this.a.a.size() + 1 + (this.k == null ? 0 : 1);
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        if (f(i)) {
            return -9223372036854775806L;
        }
        if (this.k == null || i != getItemCount() - 1) {
            return this.a.getItemId(e(i));
        }
        return -9223372036854775807L;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        if (i == 0) {
            return this.b;
        }
        if (f(i)) {
            return this.j;
        }
        return (this.k == null || i != getItemCount() + (-1)) ? this.a.getItemViewType(e(i)) : this.i;
    }

    public final void h(q6 q6Var) {
        q6 q6Var2 = this.k;
        if (q6Var2 == q6Var) {
            return;
        }
        boolean z = q6Var2 != null;
        this.k = q6Var;
        if (z && q6Var == null) {
            notifyItemRemoved(getItemCount());
        } else if (z || q6Var == null) {
            notifyItemChanged(getItemCount() - 1);
        } else {
            notifyItemInserted(getItemCount() - 1);
        }
    }

    public final void i(q6 q6Var) {
        if (this.e == q6Var) {
            return;
        }
        this.e = q6Var;
        this.f = this.a.a.size() / 2;
        this.g = d();
        notifyDataSetChanged();
    }

    public final void j(TmdbMovie tmdbMovie, boolean z) {
        g gVarI;
        View view;
        ImageView imageView;
        xv1.f(tmdbMovie, "m");
        if (z || tmdbMovie.getId() != this.d) {
            this.c = tmdbMovie;
            this.d = tmdbMovie.getId();
            RecyclerView recyclerView = this.h;
            if (recyclerView != null && (gVarI = recyclerView.I(0)) != null && (view = gVarI.itemView) != null && (imageView = (ImageView) view.findViewById(R.id.heroBackdrop)) != null) {
                imageView.setTag(R.id.heroBackdrop, null);
            }
            notifyItemChanged(0);
        }
    }

    public final void k(TmdbMovie tmdbMovie) {
        g gVarI;
        View view;
        ImageView imageView;
        this.c = tmdbMovie;
        this.d = tmdbMovie.getId();
        RecyclerView recyclerView = this.h;
        if (recyclerView == null || (gVarI = recyclerView.I(0)) == null || (view = gVarI.itemView) == null || (imageView = (ImageView) view.findViewById(R.id.heroBackdrop)) == null) {
            return;
        }
        imageView.setTag(R.id.heroBackdrop, null);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:35:0x0104  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    /* JADX WARN: Code duplicated, block: B:39:0x0133  */
    /* JADX WARN: Code duplicated, block: B:43:0x0142  */
    /* JADX WARN: Code duplicated, block: B:45:0x014d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0154  */
    /* JADX WARN: Code duplicated, block: B:48:0x0169  */
    /* JADX WARN: Code duplicated, block: B:50:0x0173  */
    /* JADX WARN: Code duplicated, block: B:52:0x0188  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x0212  */
    /* JADX WARN: Code duplicated, block: B:77:0x0218  */
    /* JADX WARN: Code duplicated, block: B:79:0x0222  */
    /* JADX WARN: Code duplicated, block: B:80:0x0228  */
    /* JADX WARN: Code duplicated, block: B:81:0x022b  */
    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        StringBuilder sb;
        int i2;
        String str;
        List list;
        LinearLayout linearLayout;
        ImageView imageView;
        String backdropHeroUrl;
        Bitmap bitmap;
        boolean zC;
        final float f;
        Integer num;
        int iIntValue;
        int childCount;
        int i3;
        boolean z;
        float f2;
        int size;
        int i4;
        LinearLayout.LayoutParams layoutParams;
        int i5;
        final BrowseActivity browseActivity = this.l;
        xv1.f(gVar, "holder");
        if (i == 0) {
            final TmdbMovie tmdbMovie = this.c;
            if (tmdbMovie == null) {
                return;
            }
            View view = gVar.itemView;
            xv1.e(view, "itemView");
            HashSet hashSet = browseActivity.d1;
            TextView textView = (TextView) view.findViewById(R.id.heroTitle);
            ImageView imageView2 = (ImageView) view.findViewById(R.id.heroLogo);
            final boolean z2 = false;
            if (imageView2 == null) {
                textView.setText(tmdbMovie.getTitle());
            } else {
                String strM = cd2.m(tmdbMovie.getId(), tmdbMovie.getMediaType(), ":");
                textView.animate().cancel();
                imageView2.animate().cancel();
                textView.setText(tmdbMovie.getTitle());
                imageView2.setTag(strM);
                imageView2.setContentDescription(tmdbMovie.getTitle());
                if (!hashSet.contains(strM)) {
                    gp4 gp4Var = gp4.a;
                    Bitmap bitmapA = gp4.a(tmdbMovie);
                    if (bitmapA == null) {
                        BrowseActivity.E(imageView2, textView);
                        l46.c(pi5.a(browseActivity), null, new n3(tmdbMovie, browseActivity, strM, imageView2, textView, (qj0) null), 3);
                    } else if (f96.e(bitmapA)) {
                        BrowseActivity.D(imageView2, textView, strM, bitmapA, false);
                    } else {
                        hashSet.add(strM);
                        BrowseActivity.E(imageView2, textView);
                    }
                    sb = new StringBuilder();
                    if (!c24.J(tmdbMovie.getYear())) {
                        sb.append(tmdbMovie.getYear());
                    }
                    if (tmdbMovie.getVoteAverage() > 0.0d) {
                        if (sb.length() > 0) {
                            sb.append("  •  ");
                        }
                        sb.append("★ ".concat(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tmdbMovie.getVoteAverage())}, 1))));
                    }
                    if (sb.length() > 0) {
                        sb.append("  •  ");
                    }
                    if (xv1.a(tmdbMovie.getMediaType(), "tv")) {
                        i2 = R.string.media_type_series;
                    } else {
                        i2 = R.string.media_type_movie;
                    }
                    sb.append(browseActivity.getString(i2));
                    String string = sb.toString();
                    xv1.e(string, "toString(...)");
                    ((TextView) view.findViewById(R.id.heroMeta)).setText(string);
                    str = browseActivity.W0;
                    list = (List) browseActivity.C0.get(str);
                    if (list == null) {
                        list = j21.R;
                    }
                    linearLayout = (LinearLayout) view.findViewById(R.id.heroDots);
                    if (linearLayout != null) {
                        zC = c96.c(browseActivity);
                        if (list.size() < 2) {
                            linearLayout.setVisibility(8);
                        } else {
                            f = browseActivity.getResources().getDisplayMetrics().density;
                            if (linearLayout.getChildCount() != list.size()) {
                                linearLayout.removeAllViews();
                                size = list.size();
                                for (i4 = 0; i4 < size; i4++) {
                                    View view2 = new View(browseActivity);
                                    view2.setBackgroundResource(R.drawable.hero_dot);
                                    i5 = (int) (6 * f);
                                    layoutParams = new LinearLayout.LayoutParams(i5, i5);
                                    if (i4 > 0) {
                                        layoutParams.setMarginStart(i5);
                                    }
                                    view2.setLayoutParams(layoutParams);
                                    linearLayout.addView(view2);
                                }
                            }
                            linearLayout.setVisibility(0);
                            num = (Integer) browseActivity.D0.get(str);
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            childCount = linearLayout.getChildCount();
                            for (i3 = 0; i3 < childCount; i3++) {
                                View childAt = linearLayout.getChildAt(i3);
                                if (i3 == iIntValue) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                childAt.setSelected(z);
                                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                                xv1.d(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                                if (i3 == iIntValue) {
                                    f2 = 18;
                                } else {
                                    f2 = 6;
                                }
                                layoutParams3.width = (int) (f2 * f);
                                layoutParams3.height = (int) (6 * f);
                                childAt.setLayoutParams(layoutParams3);
                            }
                            linearLayout.requestLayout();
                            if (!zC) {
                                final int scaledTouchSlop = ViewConfiguration.get(browseActivity).getScaledTouchSlop();
                                final vh3 vh3Var = new vh3();
                                final vh3 vh3Var2 = new vh3();
                                final th3 th3Var = new th3();
                                view.setOnTouchListener(new View.OnTouchListener() { // from class: xv
                                    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
                                    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
                                    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
                                    /* JADX WARN: Code duplicated, block: B:30:0x0093  */
                                    @Override // android.view.View.OnTouchListener
                                    public final boolean onTouch(View view3, MotionEvent motionEvent) {
                                        float rawX;
                                        ViewParent parent;
                                        int i6;
                                        int i7 = BrowseActivity.p1;
                                        vh3 vh3Var3 = vh3Var;
                                        xv1.f(vh3Var3, "$downX");
                                        vh3 vh3Var4 = vh3Var2;
                                        xv1.f(vh3Var4, "$downY");
                                        th3 th3Var2 = th3Var;
                                        xv1.f(th3Var2, "$claimed");
                                        BrowseActivity browseActivity2 = browseActivity;
                                        xv1.f(browseActivity2, "this$0");
                                        int actionMasked = motionEvent.getActionMasked();
                                        if (actionMasked == 0) {
                                            vh3Var3.R = motionEvent.getRawX();
                                            vh3Var4.R = motionEvent.getRawY();
                                            th3Var2.R = false;
                                            browseActivity2.G0 = true;
                                        } else if (actionMasked == 1) {
                                            browseActivity2.G0 = false;
                                            rawX = motionEvent.getRawX() - vh3Var3.R;
                                            if (th3Var2.R && Math.abs(rawX) > ((int) (64 * f))) {
                                                if (rawX < 0.0f) {
                                                    i6 = 1;
                                                } else {
                                                    i6 = -1;
                                                }
                                                browseActivity2.a0(i6, true);
                                            }
                                            parent = view3.getParent();
                                            if (parent != null) {
                                                parent.requestDisallowInterceptTouchEvent(false);
                                            }
                                            th3Var2.R = false;
                                        } else if (actionMasked == 2) {
                                            float rawX2 = motionEvent.getRawX() - vh3Var3.R;
                                            float rawY = motionEvent.getRawY() - vh3Var4.R;
                                            if (!th3Var2.R && Math.abs(rawX2) > scaledTouchSlop && Math.abs(rawX2) > Math.abs(rawY)) {
                                                th3Var2.R = true;
                                                ViewParent parent2 = view3.getParent();
                                                if (parent2 != null) {
                                                    parent2.requestDisallowInterceptTouchEvent(true);
                                                }
                                            }
                                        } else if (actionMasked == 3) {
                                            browseActivity2.G0 = false;
                                            rawX = motionEvent.getRawX() - vh3Var3.R;
                                            if (th3Var2.R) {
                                                if (rawX < 0.0f) {
                                                    i6 = 1;
                                                } else {
                                                    i6 = -1;
                                                }
                                                browseActivity2.a0(i6, true);
                                            }
                                            parent = view3.getParent();
                                            if (parent != null) {
                                                parent.requestDisallowInterceptTouchEvent(false);
                                            }
                                            th3Var2.R = false;
                                        }
                                        return true;
                                    }
                                });
                            }
                        }
                    }
                    imageView = (ImageView) view.findViewById(R.id.heroBackdrop);
                    backdropHeroUrl = tmdbMovie.getBackdropHeroUrl();
                    if (backdropHeroUrl == null) {
                        backdropHeroUrl = tmdbMovie.getPosterUrl();
                    }
                    if (backdropHeroUrl == null) {
                        bitmap = (Bitmap) browseActivity.I0.get(backdropHeroUrl);
                        if (bitmap != null) {
                            xv1.c(imageView);
                            g(imageView, bitmap, backdropHeroUrl);
                        } else {
                            imageView.setTag(R.id.heroBackdrop, null);
                            imageView.setTag(R.id.heroBackdrop, backdropHeroUrl.concat("_loading"));
                            l46.c(pi5.a(browseActivity), null, new q3((KeyEvent.Callback) imageView, backdropHeroUrl, (Object) browseActivity, (Object) this, (qj0) null, 1), 3);
                        }
                    }
                    View viewFindViewById = view.findViewById(R.id.heroPlay);
                    viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: zv
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            String lowerCase;
                            String string2;
                            int i6 = z2;
                            TmdbMovie tmdbMovie2 = tmdbMovie;
                            BrowseActivity browseActivity2 = browseActivity;
                            switch (i6) {
                                case 0:
                                    xv1.f(tmdbMovie2, "$m");
                                    int i7 = BrowseActivity.p1;
                                    if (ye6.a(browseActivity2)) {
                                        StringBuilder sb2 = new StringBuilder("hdoaz://player?title=");
                                        sb2.append(Uri.encode(tmdbMovie2.getTitle()));
                                        if (!c24.J(tmdbMovie2.getYear())) {
                                            sb2.append("&year=");
                                            sb2.append(tmdbMovie2.getYear());
                                        }
                                        sb2.append("&type=");
                                        sb2.append(xv1.a(tmdbMovie2.getMediaType(), "tv") ? "tv" : "movie");
                                        sb2.append("&tmdb_id=");
                                        sb2.append(tmdbMovie2.getId());
                                        if (xv1.a(tmdbMovie2.getMediaType(), "tv")) {
                                            j93 j93Var = j93.a;
                                            qw2 qw2VarC = j93.C(browseActivity2, tmdbMovie2.getId());
                                            int iIntValue2 = ((Number) qw2VarC.R).intValue();
                                            int iIntValue3 = ((Number) qw2VarC.S).intValue();
                                            sb2.append("&season=");
                                            sb2.append(iIntValue2);
                                            sb2.append("&episode=");
                                            sb2.append(iIntValue3);
                                        }
                                        List<Integer> genreIds = tmdbMovie2.getGenreIds();
                                        String originalLanguage = tmdbMovie2.getOriginalLanguage();
                                        xv1.f(genreIds, "genreIds");
                                        if (genreIds.contains(16)) {
                                            if (originalLanguage == null || (string2 = c24.p0(originalLanguage).toString()) == null) {
                                                lowerCase = null;
                                            } else {
                                                lowerCase = string2.toLowerCase(Locale.ROOT);
                                                xv1.e(lowerCase, "toLowerCase(...)");
                                            }
                                            if (xv1.a(lowerCase, TranslateLanguage.JAPANESE)) {
                                                sb2.append("&anime=1");
                                            }
                                        }
                                        String originalLanguage2 = tmdbMovie2.getOriginalLanguage();
                                        String str2 = originalLanguage2.length() == 2 ? originalLanguage2 : null;
                                        if (str2 != null) {
                                            sb2.append("&original_language=");
                                            sb2.append(str2);
                                        }
                                        String posterUrl = tmdbMovie2.getPosterUrl();
                                        if (posterUrl == null) {
                                            posterUrl = tmdbMovie2.getBackdropUrl();
                                        }
                                        if (posterUrl != null) {
                                            sb2.append("&poster=");
                                            sb2.append(Uri.encode(posterUrl));
                                        }
                                        String backdropUrl = tmdbMovie2.getBackdropUrl();
                                        if (backdropUrl != null) {
                                            sb2.append("&backdrop=");
                                            sb2.append(Uri.encode(backdropUrl));
                                        }
                                        String string3 = sb2.toString();
                                        xv1.e(string3, "toString(...)");
                                        Intent intent = new Intent(browseActivity2, (Class<?>) PlayerActivity.class);
                                        intent.setData(Uri.parse(string3));
                                        pa.f(browseActivity2, intent);
                                        break;
                                    }
                                    break;
                                default:
                                    xv1.f(browseActivity2, "this$0");
                                    xv1.f(tmdbMovie2, "$m");
                                    BrowseActivity.x(browseActivity2, tmdbMovie2);
                                    break;
                            }
                        }
                    });
                    w56.a(viewFindViewById);
                    boolean z3 = xn4.a;
                    final int i6 = 1;
                    xn4.a(viewFindViewById, 8.0f, true, new dw(browseActivity, this, z2));
                    View viewFindViewById2 = view.findViewById(R.id.heroInfo);
                    viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: zv
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            String lowerCase;
                            String string2;
                            int i7 = i6;
                            TmdbMovie tmdbMovie2 = tmdbMovie;
                            BrowseActivity browseActivity2 = browseActivity;
                            switch (i7) {
                                case 0:
                                    xv1.f(tmdbMovie2, "$m");
                                    int i8 = BrowseActivity.p1;
                                    if (ye6.a(browseActivity2)) {
                                        StringBuilder sb2 = new StringBuilder("hdoaz://player?title=");
                                        sb2.append(Uri.encode(tmdbMovie2.getTitle()));
                                        if (!c24.J(tmdbMovie2.getYear())) {
                                            sb2.append("&year=");
                                            sb2.append(tmdbMovie2.getYear());
                                        }
                                        sb2.append("&type=");
                                        sb2.append(xv1.a(tmdbMovie2.getMediaType(), "tv") ? "tv" : "movie");
                                        sb2.append("&tmdb_id=");
                                        sb2.append(tmdbMovie2.getId());
                                        if (xv1.a(tmdbMovie2.getMediaType(), "tv")) {
                                            j93 j93Var = j93.a;
                                            qw2 qw2VarC = j93.C(browseActivity2, tmdbMovie2.getId());
                                            int iIntValue2 = ((Number) qw2VarC.R).intValue();
                                            int iIntValue3 = ((Number) qw2VarC.S).intValue();
                                            sb2.append("&season=");
                                            sb2.append(iIntValue2);
                                            sb2.append("&episode=");
                                            sb2.append(iIntValue3);
                                        }
                                        List<Integer> genreIds = tmdbMovie2.getGenreIds();
                                        String originalLanguage = tmdbMovie2.getOriginalLanguage();
                                        xv1.f(genreIds, "genreIds");
                                        if (genreIds.contains(16)) {
                                            if (originalLanguage == null || (string2 = c24.p0(originalLanguage).toString()) == null) {
                                                lowerCase = null;
                                            } else {
                                                lowerCase = string2.toLowerCase(Locale.ROOT);
                                                xv1.e(lowerCase, "toLowerCase(...)");
                                            }
                                            if (xv1.a(lowerCase, TranslateLanguage.JAPANESE)) {
                                                sb2.append("&anime=1");
                                            }
                                        }
                                        String originalLanguage2 = tmdbMovie2.getOriginalLanguage();
                                        String str2 = originalLanguage2.length() == 2 ? originalLanguage2 : null;
                                        if (str2 != null) {
                                            sb2.append("&original_language=");
                                            sb2.append(str2);
                                        }
                                        String posterUrl = tmdbMovie2.getPosterUrl();
                                        if (posterUrl == null) {
                                            posterUrl = tmdbMovie2.getBackdropUrl();
                                        }
                                        if (posterUrl != null) {
                                            sb2.append("&poster=");
                                            sb2.append(Uri.encode(posterUrl));
                                        }
                                        String backdropUrl = tmdbMovie2.getBackdropUrl();
                                        if (backdropUrl != null) {
                                            sb2.append("&backdrop=");
                                            sb2.append(Uri.encode(backdropUrl));
                                        }
                                        String string3 = sb2.toString();
                                        xv1.e(string3, "toString(...)");
                                        Intent intent = new Intent(browseActivity2, (Class<?>) PlayerActivity.class);
                                        intent.setData(Uri.parse(string3));
                                        pa.f(browseActivity2, intent);
                                        break;
                                    }
                                    break;
                                default:
                                    xv1.f(browseActivity2, "this$0");
                                    xv1.f(tmdbMovie2, "$m");
                                    BrowseActivity.x(browseActivity2, tmdbMovie2);
                                    break;
                            }
                        }
                    });
                    w56.a(viewFindViewById2);
                    xn4.a(viewFindViewById2, 8.0f, true, new dw(browseActivity, this, i6));
                    return;
                }
                BrowseActivity.E(imageView2, textView);
            }
            sb = new StringBuilder();
            if (!c24.J(tmdbMovie.getYear())) {
                sb.append(tmdbMovie.getYear());
            }
            if (tmdbMovie.getVoteAverage() > 0.0d) {
                if (sb.length() > 0) {
                    sb.append("  •  ");
                }
                sb.append("★ ".concat(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tmdbMovie.getVoteAverage())}, 1))));
            }
            if (sb.length() > 0) {
                sb.append("  •  ");
            }
            if (xv1.a(tmdbMovie.getMediaType(), "tv")) {
                i2 = R.string.media_type_series;
            } else {
                i2 = R.string.media_type_movie;
            }
            sb.append(browseActivity.getString(i2));
            String string2 = sb.toString();
            xv1.e(string2, "toString(...)");
            ((TextView) view.findViewById(R.id.heroMeta)).setText(string2);
            str = browseActivity.W0;
            list = (List) browseActivity.C0.get(str);
            if (list == null) {
                list = j21.R;
            }
            linearLayout = (LinearLayout) view.findViewById(R.id.heroDots);
            if (linearLayout != null) {
                zC = c96.c(browseActivity);
                if (list.size() < 2) {
                    linearLayout.setVisibility(8);
                } else {
                    f = browseActivity.getResources().getDisplayMetrics().density;
                    if (linearLayout.getChildCount() != list.size()) {
                        linearLayout.removeAllViews();
                        size = list.size();
                        while (i4 < size) {
                            View view3 = new View(browseActivity);
                            view3.setBackgroundResource(R.drawable.hero_dot);
                            i5 = (int) (6 * f);
                            layoutParams = new LinearLayout.LayoutParams(i5, i5);
                            if (i4 > 0) {
                                layoutParams.setMarginStart(i5);
                            }
                            view3.setLayoutParams(layoutParams);
                            linearLayout.addView(view3);
                        }
                    }
                    linearLayout.setVisibility(0);
                    num = (Integer) browseActivity.D0.get(str);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    childCount = linearLayout.getChildCount();
                    while (i3 < childCount) {
                        View childAt2 = linearLayout.getChildAt(i3);
                        if (i3 == iIntValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        childAt2.setSelected(z);
                        ViewGroup.LayoutParams layoutParams4 = childAt2.getLayoutParams();
                        xv1.d(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
                        if (i3 == iIntValue) {
                            f2 = 18;
                        } else {
                            f2 = 6;
                        }
                        layoutParams5.width = (int) (f2 * f);
                        layoutParams5.height = (int) (6 * f);
                        childAt2.setLayoutParams(layoutParams5);
                    }
                    linearLayout.requestLayout();
                    if (!zC) {
                        final int scaledTouchSlop2 = ViewConfiguration.get(browseActivity).getScaledTouchSlop();
                        final vh3 vh3Var3 = new vh3();
                        final vh3 vh3Var4 = new vh3();
                        final th3 th3Var2 = new th3();
                        view.setOnTouchListener(new View.OnTouchListener() { // from class: xv
                            /* JADX WARN: Code duplicated, block: B:19:0x0065  */
                            /* JADX WARN: Code duplicated, block: B:25:0x0087  */
                            /* JADX WARN: Code duplicated, block: B:26:0x0089  */
                            /* JADX WARN: Code duplicated, block: B:30:0x0093  */
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view4, MotionEvent motionEvent) {
                                float rawX;
                                ViewParent parent;
                                int i7;
                                int i8 = BrowseActivity.p1;
                                vh3 vh3Var5 = vh3Var3;
                                xv1.f(vh3Var5, "$downX");
                                vh3 vh3Var6 = vh3Var4;
                                xv1.f(vh3Var6, "$downY");
                                th3 th3Var3 = th3Var2;
                                xv1.f(th3Var3, "$claimed");
                                BrowseActivity browseActivity2 = browseActivity;
                                xv1.f(browseActivity2, "this$0");
                                int actionMasked = motionEvent.getActionMasked();
                                if (actionMasked == 0) {
                                    vh3Var5.R = motionEvent.getRawX();
                                    vh3Var6.R = motionEvent.getRawY();
                                    th3Var3.R = false;
                                    browseActivity2.G0 = true;
                                } else if (actionMasked == 1) {
                                    browseActivity2.G0 = false;
                                    rawX = motionEvent.getRawX() - vh3Var5.R;
                                    if (th3Var3.R && Math.abs(rawX) > ((int) (64 * f))) {
                                        if (rawX < 0.0f) {
                                            i7 = 1;
                                        } else {
                                            i7 = -1;
                                        }
                                        browseActivity2.a0(i7, true);
                                    }
                                    parent = view4.getParent();
                                    if (parent != null) {
                                        parent.requestDisallowInterceptTouchEvent(false);
                                    }
                                    th3Var3.R = false;
                                } else if (actionMasked == 2) {
                                    float rawX2 = motionEvent.getRawX() - vh3Var5.R;
                                    float rawY = motionEvent.getRawY() - vh3Var6.R;
                                    if (!th3Var3.R && Math.abs(rawX2) > scaledTouchSlop2 && Math.abs(rawX2) > Math.abs(rawY)) {
                                        th3Var3.R = true;
                                        ViewParent parent2 = view4.getParent();
                                        if (parent2 != null) {
                                            parent2.requestDisallowInterceptTouchEvent(true);
                                        }
                                    }
                                } else if (actionMasked == 3) {
                                    browseActivity2.G0 = false;
                                    rawX = motionEvent.getRawX() - vh3Var5.R;
                                    if (th3Var3.R) {
                                        if (rawX < 0.0f) {
                                            i7 = 1;
                                        } else {
                                            i7 = -1;
                                        }
                                        browseActivity2.a0(i7, true);
                                    }
                                    parent = view4.getParent();
                                    if (parent != null) {
                                        parent.requestDisallowInterceptTouchEvent(false);
                                    }
                                    th3Var3.R = false;
                                }
                                return true;
                            }
                        });
                    }
                }
            }
            imageView = (ImageView) view.findViewById(R.id.heroBackdrop);
            backdropHeroUrl = tmdbMovie.getBackdropHeroUrl();
            if (backdropHeroUrl == null) {
                backdropHeroUrl = tmdbMovie.getPosterUrl();
            }
            if (backdropHeroUrl == null) {
                bitmap = (Bitmap) browseActivity.I0.get(backdropHeroUrl);
                if (bitmap != null) {
                    xv1.c(imageView);
                    g(imageView, bitmap, backdropHeroUrl);
                } else {
                    imageView.setTag(R.id.heroBackdrop, null);
                    imageView.setTag(R.id.heroBackdrop, backdropHeroUrl.concat("_loading"));
                    l46.c(pi5.a(browseActivity), null, new q3((KeyEvent.Callback) imageView, backdropHeroUrl, (Object) browseActivity, (Object) this, (qj0) null, 1), 3);
                }
            }
            View viewFindViewById3 = view.findViewById(R.id.heroPlay);
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: zv
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    String lowerCase;
                    String string3;
                    int i7 = z2;
                    TmdbMovie tmdbMovie2 = tmdbMovie;
                    BrowseActivity browseActivity2 = browseActivity;
                    switch (i7) {
                        case 0:
                            xv1.f(tmdbMovie2, "$m");
                            int i8 = BrowseActivity.p1;
                            if (ye6.a(browseActivity2)) {
                                StringBuilder sb2 = new StringBuilder("hdoaz://player?title=");
                                sb2.append(Uri.encode(tmdbMovie2.getTitle()));
                                if (!c24.J(tmdbMovie2.getYear())) {
                                    sb2.append("&year=");
                                    sb2.append(tmdbMovie2.getYear());
                                }
                                sb2.append("&type=");
                                sb2.append(xv1.a(tmdbMovie2.getMediaType(), "tv") ? "tv" : "movie");
                                sb2.append("&tmdb_id=");
                                sb2.append(tmdbMovie2.getId());
                                if (xv1.a(tmdbMovie2.getMediaType(), "tv")) {
                                    j93 j93Var = j93.a;
                                    qw2 qw2VarC = j93.C(browseActivity2, tmdbMovie2.getId());
                                    int iIntValue2 = ((Number) qw2VarC.R).intValue();
                                    int iIntValue3 = ((Number) qw2VarC.S).intValue();
                                    sb2.append("&season=");
                                    sb2.append(iIntValue2);
                                    sb2.append("&episode=");
                                    sb2.append(iIntValue3);
                                }
                                List<Integer> genreIds = tmdbMovie2.getGenreIds();
                                String originalLanguage = tmdbMovie2.getOriginalLanguage();
                                xv1.f(genreIds, "genreIds");
                                if (genreIds.contains(16)) {
                                    if (originalLanguage == null || (string3 = c24.p0(originalLanguage).toString()) == null) {
                                        lowerCase = null;
                                    } else {
                                        lowerCase = string3.toLowerCase(Locale.ROOT);
                                        xv1.e(lowerCase, "toLowerCase(...)");
                                    }
                                    if (xv1.a(lowerCase, TranslateLanguage.JAPANESE)) {
                                        sb2.append("&anime=1");
                                    }
                                }
                                String originalLanguage2 = tmdbMovie2.getOriginalLanguage();
                                String str2 = originalLanguage2.length() == 2 ? originalLanguage2 : null;
                                if (str2 != null) {
                                    sb2.append("&original_language=");
                                    sb2.append(str2);
                                }
                                String posterUrl = tmdbMovie2.getPosterUrl();
                                if (posterUrl == null) {
                                    posterUrl = tmdbMovie2.getBackdropUrl();
                                }
                                if (posterUrl != null) {
                                    sb2.append("&poster=");
                                    sb2.append(Uri.encode(posterUrl));
                                }
                                String backdropUrl = tmdbMovie2.getBackdropUrl();
                                if (backdropUrl != null) {
                                    sb2.append("&backdrop=");
                                    sb2.append(Uri.encode(backdropUrl));
                                }
                                String string4 = sb2.toString();
                                xv1.e(string4, "toString(...)");
                                Intent intent = new Intent(browseActivity2, (Class<?>) PlayerActivity.class);
                                intent.setData(Uri.parse(string4));
                                pa.f(browseActivity2, intent);
                                break;
                            }
                            break;
                        default:
                            xv1.f(browseActivity2, "this$0");
                            xv1.f(tmdbMovie2, "$m");
                            BrowseActivity.x(browseActivity2, tmdbMovie2);
                            break;
                    }
                }
            });
            w56.a(viewFindViewById3);
            boolean z4 = xn4.a;
            final int i7 = 1;
            xn4.a(viewFindViewById3, 8.0f, true, new dw(browseActivity, this, z2));
            View viewFindViewById4 = view.findViewById(R.id.heroInfo);
            viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: zv
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    String lowerCase;
                    String string3;
                    int i8 = i7;
                    TmdbMovie tmdbMovie2 = tmdbMovie;
                    BrowseActivity browseActivity2 = browseActivity;
                    switch (i8) {
                        case 0:
                            xv1.f(tmdbMovie2, "$m");
                            int i9 = BrowseActivity.p1;
                            if (ye6.a(browseActivity2)) {
                                StringBuilder sb2 = new StringBuilder("hdoaz://player?title=");
                                sb2.append(Uri.encode(tmdbMovie2.getTitle()));
                                if (!c24.J(tmdbMovie2.getYear())) {
                                    sb2.append("&year=");
                                    sb2.append(tmdbMovie2.getYear());
                                }
                                sb2.append("&type=");
                                sb2.append(xv1.a(tmdbMovie2.getMediaType(), "tv") ? "tv" : "movie");
                                sb2.append("&tmdb_id=");
                                sb2.append(tmdbMovie2.getId());
                                if (xv1.a(tmdbMovie2.getMediaType(), "tv")) {
                                    j93 j93Var = j93.a;
                                    qw2 qw2VarC = j93.C(browseActivity2, tmdbMovie2.getId());
                                    int iIntValue2 = ((Number) qw2VarC.R).intValue();
                                    int iIntValue3 = ((Number) qw2VarC.S).intValue();
                                    sb2.append("&season=");
                                    sb2.append(iIntValue2);
                                    sb2.append("&episode=");
                                    sb2.append(iIntValue3);
                                }
                                List<Integer> genreIds = tmdbMovie2.getGenreIds();
                                String originalLanguage = tmdbMovie2.getOriginalLanguage();
                                xv1.f(genreIds, "genreIds");
                                if (genreIds.contains(16)) {
                                    if (originalLanguage == null || (string3 = c24.p0(originalLanguage).toString()) == null) {
                                        lowerCase = null;
                                    } else {
                                        lowerCase = string3.toLowerCase(Locale.ROOT);
                                        xv1.e(lowerCase, "toLowerCase(...)");
                                    }
                                    if (xv1.a(lowerCase, TranslateLanguage.JAPANESE)) {
                                        sb2.append("&anime=1");
                                    }
                                }
                                String originalLanguage2 = tmdbMovie2.getOriginalLanguage();
                                String str2 = originalLanguage2.length() == 2 ? originalLanguage2 : null;
                                if (str2 != null) {
                                    sb2.append("&original_language=");
                                    sb2.append(str2);
                                }
                                String posterUrl = tmdbMovie2.getPosterUrl();
                                if (posterUrl == null) {
                                    posterUrl = tmdbMovie2.getBackdropUrl();
                                }
                                if (posterUrl != null) {
                                    sb2.append("&poster=");
                                    sb2.append(Uri.encode(posterUrl));
                                }
                                String backdropUrl = tmdbMovie2.getBackdropUrl();
                                if (backdropUrl != null) {
                                    sb2.append("&backdrop=");
                                    sb2.append(Uri.encode(backdropUrl));
                                }
                                String string4 = sb2.toString();
                                xv1.e(string4, "toString(...)");
                                Intent intent = new Intent(browseActivity2, (Class<?>) PlayerActivity.class);
                                intent.setData(Uri.parse(string4));
                                pa.f(browseActivity2, intent);
                                break;
                            }
                            break;
                        default:
                            xv1.f(browseActivity2, "this$0");
                            xv1.f(tmdbMovie2, "$m");
                            BrowseActivity.x(browseActivity2, tmdbMovie2);
                            break;
                    }
                }
            });
            w56.a(viewFindViewById4);
            xn4.a(viewFindViewById4, 8.0f, true, new dw(browseActivity, this, i7));
            return;
        }
        if (!f(i) && (this.k == null || i != getItemCount() - 1)) {
            this.a.onBindViewHolder((tn3) gVar, e(i));
            return;
        }
        View view4 = gVar.itemView;
        xv1.d(view4, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view4;
        q6 q6Var = f(i) ? this.e : this.k;
        if (q6Var == null) {
            return;
        }
        int childCount2 = viewGroup.getChildCount();
        while (true) {
            childCount2--;
            if (-1 >= childCount2) {
                q6Var.c(viewGroup);
                return;
            } else if (viewGroup.getChildAt(childCount2) != q6Var.d) {
                viewGroup.removeViewAt(childCount2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        if (i != this.i && i != this.j) {
            return i == this.b ? new ew(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.hero_header, viewGroup, false)) : this.a.d(viewGroup);
        }
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new dh3(-1, -2));
        return new ew(frameLayout);
    }
}
