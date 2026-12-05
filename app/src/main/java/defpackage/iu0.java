package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iu0 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public /* synthetic */ Object X;
    public Object Y;
    public final /* synthetic */ zc Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu0(int i, String str, boolean z, DetailActivity detailActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = i;
        this.U = str;
        this.V = z;
        this.Z = detailActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                iu0 iu0Var = new iu0(this.W, this.U, this.V, (DetailActivity) this.Z, qj0Var);
                iu0Var.X = obj;
                return iu0Var;
            default:
                iu0 iu0Var2 = new iu0((MovieInfo) this.X, this.U, (StreamSource) this.Y, this.V, this.W, (PlayerActivity) this.Z, qj0Var);
                iu0Var2.T = obj;
                return iu0Var2;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((iu0) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0209  */
    /* JADX WARN: Code duplicated, block: B:105:0x021c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0222  */
    /* JADX WARN: Code duplicated, block: B:111:0x0247  */
    /* JADX WARN: Code duplicated, block: B:113:0x024d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0272  */
    /* JADX WARN: Code duplicated, block: B:119:0x027d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0281  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:134:0x0311  */
    /* JADX WARN: Code duplicated, block: B:135:0x0318  */
    /* JADX WARN: Code duplicated, block: B:137:0x031c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0321  */
    /* JADX WARN: Code duplicated, block: B:141:0x0326  */
    /* JADX WARN: Code duplicated, block: B:144:0x0337  */
    /* JADX WARN: Code duplicated, block: B:146:0x033b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0344  */
    /* JADX WARN: Code duplicated, block: B:149:0x034b  */
    /* JADX WARN: Code duplicated, block: B:151:0x034f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0353  */
    /* JADX WARN: Code duplicated, block: B:155:0x0357  */
    /* JADX WARN: Code duplicated, block: B:158:0x0368  */
    /* JADX WARN: Code duplicated, block: B:160:0x036c  */
    /* JADX WARN: Code duplicated, block: B:162:0x038a  */
    /* JADX WARN: Code duplicated, block: B:163:0x0391  */
    /* JADX WARN: Code duplicated, block: B:165:0x0395  */
    /* JADX WARN: Code duplicated, block: B:169:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:171:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:173:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:175:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:176:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:178:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:180:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:182:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:184:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:186:0x0404  */
    /* JADX WARN: Code duplicated, block: B:188:0x041c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0430  */
    /* JADX WARN: Code duplicated, block: B:193:0x0434  */
    /* JADX WARN: Code duplicated, block: B:195:0x0446  */
    /* JADX WARN: Code duplicated, block: B:197:0x045a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0461  */
    /* JADX WARN: Code duplicated, block: B:200:0x0467  */
    /* JADX WARN: Code duplicated, block: B:202:0x046d  */
    /* JADX WARN: Code duplicated, block: B:211:0x0486  */
    /* JADX WARN: Code duplicated, block: B:218:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:220:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:222:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:224:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:226:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:228:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:232:0x0506  */
    /* JADX WARN: Code duplicated, block: B:234:0x0510  */
    /* JADX WARN: Code duplicated, block: B:236:0x051b  */
    /* JADX WARN: Code duplicated, block: B:238:0x0534  */
    /* JADX WARN: Code duplicated, block: B:240:0x0549  */
    /* JADX WARN: Code duplicated, block: B:242:0x054d  */
    /* JADX WARN: Code duplicated, block: B:244:0x0551  */
    /* JADX WARN: Code duplicated, block: B:246:0x0555  */
    /* JADX WARN: Code duplicated, block: B:248:0x0559  */
    /* JADX WARN: Code duplicated, block: B:250:0x055e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0563  */
    /* JADX WARN: Code duplicated, block: B:254:0x0568  */
    /* JADX WARN: Code duplicated, block: B:256:0x056e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0574  */
    /* JADX WARN: Code duplicated, block: B:260:0x057b  */
    /* JADX WARN: Code duplicated, block: B:262:0x0582  */
    /* JADX WARN: Code duplicated, block: B:264:0x0589  */
    /* JADX WARN: Code duplicated, block: B:266:0x0590  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01be  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01df  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f1  */
    /* JADX WARN: Instruction removed from duplicated block: B:160:0x036c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objZ;
        sk0 sk0Var;
        at0 at0Var;
        TmdbDetail tmdbDetail;
        Object objL;
        DetailActivity detailActivity;
        Bitmap bitmap;
        String title;
        lx3 lx3Var;
        Throwable th;
        a5 a5Var;
        a5 a5Var2;
        a5 a5Var3;
        a5 a5Var4;
        StringBuilder sb;
        String string;
        a5 a5Var5;
        String str;
        a5 a5Var6;
        String strA;
        a5 a5Var7;
        a5 a5Var8;
        a5 a5Var9;
        a5 a5Var10;
        int i;
        a5 a5Var11;
        a5 a5Var12;
        a5 a5Var13;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        a5 a5Var14;
        a5 a5Var15;
        a5 a5Var16;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        a5 a5Var17;
        Integer seasons;
        a5 a5Var18;
        List<CastMember> cast;
        a5 a5Var19;
        a5 a5Var20;
        a5 a5Var21;
        a5 a5Var22;
        a5 a5Var23;
        a5 a5Var24;
        a5 a5Var25;
        a5 a5Var26;
        a5 a5Var27;
        a5 a5Var28;
        a5 a5Var29;
        a5 a5Var30;
        a5 a5Var31;
        a5 a5Var32;
        a5 a5Var33;
        Object objA;
        Object objC;
        int i2 = this.R;
        pu4 pu4Var = pu4.a;
        zc zcVar = this.Z;
        switch (i2) {
            case 0:
                DetailActivity detailActivity2 = (DetailActivity) zcVar;
                tk0 tk0Var = tk0.R;
                int i3 = this.S;
                String str2 = this.U;
                int i4 = this.W;
                if (i3 == 0) {
                    o56.d(obj);
                    sk0 sk0Var2 = (sk0) this.X;
                    bt0 bt0VarA = l46.a(sk0Var2, null, new hu0(detailActivity2, i4, str2, (qj0) null), 3);
                    me4 me4Var = me4.a;
                    this.X = sk0Var2;
                    this.T = bt0VarA;
                    this.S = 1;
                    objZ = me4.z(i4, str2, this);
                    if (objZ != tk0Var) {
                        sk0Var = sk0Var2;
                        at0Var = bt0VarA;
                    }
                    return tk0Var;
                }
                if (i3 == 1) {
                    at0Var = (at0) this.T;
                    sk0Var = (sk0) this.X;
                    o56.d(obj);
                    objZ = obj;
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    detailActivity = (DetailActivity) this.Y;
                    TmdbDetail tmdbDetail2 = (TmdbDetail) this.T;
                    sk0Var = (sk0) this.X;
                    o56.d(obj);
                    tmdbDetail = tmdbDetail2;
                    objL = obj;
                }
                bitmap = (Bitmap) objL;
                title = tmdbDetail.getMovie().getTitle();
                int i5 = DetailActivity.P0;
                detailActivity.getClass();
                if (bitmap != null || !f96.e(bitmap)) {
                    bitmap = null;
                }
                if (bitmap == null) {
                    a5Var32 = detailActivity.q0;
                    if (a5Var32 != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var32.g.setVisibility(8);
                    a5Var33 = detailActivity.q0;
                    if (a5Var33 != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var33.n.setVisibility(0);
                    th = null;
                } else {
                    lx3Var = lx3.a;
                    th = null;
                    a5Var = detailActivity.q0;
                    if (a5Var != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    lx3Var.a(a5Var.g, bitmap);
                    a5Var2 = detailActivity.q0;
                    if (a5Var2 != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var2.g.setContentDescription(title);
                    a5Var3 = detailActivity.q0;
                    if (a5Var3 != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var3.g.setVisibility(0);
                    a5Var4 = detailActivity.q0;
                    if (a5Var4 != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var4.n.setVisibility(8);
                }
                sb = new StringBuilder();
                if (!c24.J(tmdbDetail.getMovie().getYear())) {
                    sb.append(tmdbDetail.getMovie().getYear());
                }
                if (tmdbDetail.getRuntime() > 0) {
                    if (sb.length() > 0) {
                        sb.append("  •  ");
                    }
                    sb.append(tmdbDetail.getRuntime() + " min");
                }
                if (!tmdbDetail.getGenres().isEmpty()) {
                    if (sb.length() > 0) {
                        sb.append("  •  ");
                    }
                    sb.append(ic0.a0(tmdbDetail.getGenres(), ", ", null, null, null, 62));
                }
                string = sb.toString();
                xv1.e(string, "toString(...)");
                a5Var5 = detailActivity2.q0;
                if (a5Var5 != null) {
                    Throwable th2 = th;
                    xv1.q("binding");
                    throw th2;
                }
                a5Var5.h.setText(string);
                if (tmdbDetail.getUnreleased()) {
                    a5Var30 = detailActivity2.q0;
                    if (a5Var30 != null) {
                        xv1.q("binding");
                        throw th;
                    }
                    TextView textView = a5Var30.o;
                    String string2 = detailActivity2.getString(R.string.detail_unreleased);
                    xv1.e(string2, "getString(...)");
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
                    spannableStringBuilder.setSpan(new StyleSpan(1), 0, string2.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FFC14D")), 0, string2.length(), 33);
                    spannableStringBuilder.append((CharSequence) "  ·  ");
                    spannableStringBuilder.append((CharSequence) detailActivity2.getString(R.string.detail_unreleased_note));
                    textView.setText(spannableStringBuilder);
                    a5Var31 = detailActivity2.q0;
                    if (a5Var31 != null) {
                        xv1.q("binding");
                        throw th;
                    }
                    a5Var31.o.setVisibility(0);
                }
                if (tmdbDetail.getMovie().getVoteAverage() > 0.0d) {
                    a5Var28 = detailActivity2.q0;
                    if (a5Var28 != null) {
                        xv1.q("binding");
                        throw th;
                    }
                    str = "binding";
                    a5Var28.k.setText(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{new Double(tmdbDetail.getMovie().getVoteAverage())}, 1)));
                    a5Var29 = detailActivity2.q0;
                    if (a5Var29 != null) {
                        xv1.q(str);
                        throw th;
                    }
                    a5Var29.k.setVisibility(0);
                } else {
                    str = "binding";
                    a5Var6 = detailActivity2.q0;
                    if (a5Var6 != null) {
                        Throwable th3 = th;
                        xv1.q(str);
                        throw th3;
                    }
                    a5Var6.k.setVisibility(8);
                }
                strA = y8.a(detailActivity2, tmdbDetail.getCertification());
                if (strA != null) {
                    a5Var26 = detailActivity2.q0;
                    if (a5Var26 != null) {
                        xv1.q(str);
                        throw th;
                    }
                    a5Var26.j.setText(strA);
                    a5Var27 = detailActivity2.q0;
                    if (a5Var27 != null) {
                        xv1.q(str);
                        throw th;
                    }
                    a5Var27.j.setVisibility(0);
                } else {
                    a5Var7 = detailActivity2.q0;
                    if (a5Var7 != null) {
                        Throwable th4 = th;
                        xv1.q(str);
                        throw th4;
                    }
                    a5Var7.j.setVisibility(8);
                }
                if (!c24.J(tmdbDetail.getTagline())) {
                    a5Var24 = detailActivity2.q0;
                    if (a5Var24 != null) {
                        xv1.q(str);
                        throw th;
                    }
                    a5Var24.m.setText("\"" + tmdbDetail.getTagline() + "\"");
                    a5Var25 = detailActivity2.q0;
                    if (a5Var25 != null) {
                        xv1.q(str);
                        throw th;
                    }
                    a5Var25.m.setVisibility(0);
                }
                if (c24.J(tmdbDetail.getMovie().getOverview())) {
                    a5Var21 = detailActivity2.q0;
                    if (a5Var21 != null) {
                        Throwable th5 = th;
                        xv1.q(str);
                        throw th5;
                    }
                    a5Var21.i.setText(detailActivity2.getString(R.string.no_description_available));
                    a5Var22 = detailActivity2.q0;
                    if (a5Var22 != null) {
                        Throwable th6 = th;
                        xv1.q(str);
                        throw th6;
                    }
                    a5Var22.i.setTextColor(detailActivity2.getResources().getColor(R.color.text_secondary, detailActivity2.getTheme()));
                    a5Var23 = detailActivity2.q0;
                    if (a5Var23 != null) {
                        Throwable th7 = th;
                        xv1.q(str);
                        throw th7;
                    }
                    a5Var23.i.setTypeface(th, 2);
                    i = 0;
                } else {
                    a5Var8 = detailActivity2.q0;
                    if (a5Var8 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    a5Var8.i.setText(tmdbDetail.getMovie().getOverview());
                    a5Var9 = detailActivity2.q0;
                    if (a5Var9 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    a5Var9.i.setTextColor(detailActivity2.getResources().getColor(R.color.text_primary, detailActivity2.getTheme()));
                    a5Var10 = detailActivity2.q0;
                    if (a5Var10 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    i = 0;
                    a5Var10.i.setTypeface(null, 0);
                }
                detailActivity2.K();
                if (!tmdbDetail.getCast().isEmpty()) {
                    a5Var18 = detailActivity2.q0;
                    if (a5Var18 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    a5Var18.d.setLayoutManager(new LinearLayoutManager(i));
                    cast = tmdbDetail.getCast();
                    a5Var19 = detailActivity2.q0;
                    if (a5Var19 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    a5Var19.d.setAdapter(new j50(cast, new gu0(detailActivity2, 2)));
                    a5Var20 = detailActivity2.q0;
                    if (a5Var20 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    a5Var20.e.setVisibility(0);
                }
                if (tmdbDetail.getSeasons() != null || ((seasons = tmdbDetail.getSeasons()) != null && seasons.intValue() == 0)) {
                    detailActivity2.H();
                }
                if (tmdbDetail.getSeasons() != null && tmdbDetail.getSeasons().intValue() > 0) {
                    detailActivity2.y0 = tmdbDetail.getSeasons();
                    a5Var15 = detailActivity2.q0;
                    if (a5Var15 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    a5Var15.w.setOnClickListener(new v5(detailActivity2, tmdbDetail, 6));
                    detailActivity2.z();
                    detailActivity2.G(i4);
                    a5Var16 = detailActivity2.q0;
                    if (a5Var16 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    ViewGroup.LayoutParams layoutParams = a5Var16.b.getLayoutParams();
                    xv1.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = (int) (4 * detailActivity2.getResources().getDisplayMetrics().density);
                    a5Var17 = detailActivity2.q0;
                    if (a5Var17 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    a5Var17.b.setLayoutParams(marginLayoutParams);
                }
                qj0 qj0Var = null;
                l46.c(sk0Var, null, new hu0(i4, str2, detailActivity2, (qj0) null), 3);
                l46.c(sk0Var, null, new s60(detailActivity2, i4, str2, qj0Var, 2), 3);
                a5Var11 = detailActivity2.q0;
                if (a5Var11 != null) {
                    xv1.q(str);
                    throw null;
                }
                a5Var11.f.setAlpha(0.0f);
                a5Var12 = detailActivity2.q0;
                if (a5Var12 != null) {
                    xv1.q(str);
                    throw null;
                }
                a5Var12.f.setTranslationY(24.0f);
                a5Var13 = detailActivity2.q0;
                if (a5Var13 != null) {
                    xv1.q(str);
                    throw null;
                }
                viewPropertyAnimatorTranslationY = a5Var13.f.animate().alpha(1.0f).translationY(0.0f);
                xv1.e(viewPropertyAnimatorTranslationY, "translationY(...)");
                a5Var14 = detailActivity2.q0;
                if (a5Var14 != null) {
                    e26.b(viewPropertyAnimatorTranslationY, a5Var14.f, 360L).setInterpolator(new DecelerateInterpolator()).start();
                    return pu4Var;
                }
                xv1.q(str);
                throw null;
                tmdbDetail = (TmdbDetail) objZ;
                if (tmdbDetail == null && this.V) {
                    df6.o(detailActivity2, R.string.parental_blocked_toast, true);
                    detailActivity2.finish();
                    return pu4Var;
                }
                if (tmdbDetail == null) {
                    a5 a5Var34 = detailActivity2.q0;
                    if (a5Var34 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var34.i.setText(detailActivity2.getString(R.string.detail_failed_load));
                    a5 a5Var35 = detailActivity2.q0;
                    if (a5Var35 != null) {
                        a5Var35.f.setAlpha(1.0f);
                        return pu4Var;
                    }
                    xv1.q("binding");
                    throw null;
                }
                detailActivity2.r0 = tmdbDetail;
                me4 me4Var2 = me4.a;
                if (me4.W(tmdbDetail.getMovie())) {
                    df6.o(detailActivity2, R.string.title_not_available, true);
                    detailActivity2.finish();
                    return pu4Var;
                }
                List list = ix2.a;
                if (ix2.b(detailActivity2, tmdbDetail.getCertification())) {
                    df6.o(detailActivity2, R.string.parental_blocked_toast, true);
                    detailActivity2.finish();
                    return pu4Var;
                }
                detailActivity2.B(tmdbDetail.getMovie().getPosterUrl(), tmdbDetail.getMovie().getBackdropUrl());
                a5 a5Var36 = detailActivity2.q0;
                if (a5Var36 == null) {
                    xv1.q("binding");
                    throw null;
                }
                a5Var36.n.setText(tmdbDetail.getMovie().getTitle());
                detailActivity2.w0 = tmdbDetail.getMovie().getTitle();
                this.X = sk0Var;
                this.T = tmdbDetail;
                this.Y = detailActivity2;
                this.S = 2;
                objL = at0Var.L(this);
                if (objL != tk0Var) {
                    detailActivity = detailActivity2;
                    bitmap = (Bitmap) objL;
                    title = tmdbDetail.getMovie().getTitle();
                    int i6 = DetailActivity.P0;
                    detailActivity.getClass();
                    if (bitmap != null) {
                        bitmap = null;
                    } else {
                        bitmap = null;
                    }
                    if (bitmap == null) {
                        a5Var32 = detailActivity.q0;
                        if (a5Var32 != null) {
                            xv1.q("binding");
                            throw null;
                        }
                        a5Var32.g.setVisibility(8);
                        a5Var33 = detailActivity.q0;
                        if (a5Var33 != null) {
                            xv1.q("binding");
                            throw null;
                        }
                        a5Var33.n.setVisibility(0);
                        th = null;
                    } else {
                        lx3Var = lx3.a;
                        th = null;
                        a5Var = detailActivity.q0;
                        if (a5Var != null) {
                            xv1.q("binding");
                            throw null;
                        }
                        lx3Var.a(a5Var.g, bitmap);
                        a5Var2 = detailActivity.q0;
                        if (a5Var2 != null) {
                            xv1.q("binding");
                            throw null;
                        }
                        a5Var2.g.setContentDescription(title);
                        a5Var3 = detailActivity.q0;
                        if (a5Var3 != null) {
                            xv1.q("binding");
                            throw null;
                        }
                        a5Var3.g.setVisibility(0);
                        a5Var4 = detailActivity.q0;
                        if (a5Var4 != null) {
                            xv1.q("binding");
                            throw null;
                        }
                        a5Var4.n.setVisibility(8);
                    }
                    sb = new StringBuilder();
                    if (!c24.J(tmdbDetail.getMovie().getYear())) {
                        sb.append(tmdbDetail.getMovie().getYear());
                    }
                    if (tmdbDetail.getRuntime() > 0) {
                        if (sb.length() > 0) {
                            sb.append("  •  ");
                        }
                        sb.append(tmdbDetail.getRuntime() + " min");
                    }
                    if (!tmdbDetail.getGenres().isEmpty()) {
                        if (sb.length() > 0) {
                            sb.append("  •  ");
                        }
                        sb.append(ic0.a0(tmdbDetail.getGenres(), ", ", null, null, null, 62));
                    }
                    string = sb.toString();
                    xv1.e(string, "toString(...)");
                    a5Var5 = detailActivity2.q0;
                    if (a5Var5 != null) {
                        Throwable th8 = th;
                        xv1.q("binding");
                        throw th8;
                    }
                    a5Var5.h.setText(string);
                    if (tmdbDetail.getUnreleased()) {
                        a5Var30 = detailActivity2.q0;
                        if (a5Var30 != null) {
                            xv1.q("binding");
                            throw th;
                        }
                        TextView textView2 = a5Var30.o;
                        String string3 = detailActivity2.getString(R.string.detail_unreleased);
                        xv1.e(string3, "getString(...)");
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string3);
                        spannableStringBuilder2.setSpan(new StyleSpan(1), 0, string3.length(), 33);
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(Color.parseColor("#FFC14D")), 0, string3.length(), 33);
                        spannableStringBuilder2.append((CharSequence) "  ·  ");
                        spannableStringBuilder2.append((CharSequence) detailActivity2.getString(R.string.detail_unreleased_note));
                        textView2.setText(spannableStringBuilder2);
                        a5Var31 = detailActivity2.q0;
                        if (a5Var31 != null) {
                            xv1.q("binding");
                            throw th;
                        }
                        a5Var31.o.setVisibility(0);
                    }
                    if (tmdbDetail.getMovie().getVoteAverage() > 0.0d) {
                        a5Var28 = detailActivity2.q0;
                        if (a5Var28 != null) {
                            xv1.q("binding");
                            throw th;
                        }
                        str = "binding";
                        a5Var28.k.setText(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{new Double(tmdbDetail.getMovie().getVoteAverage())}, 1)));
                        a5Var29 = detailActivity2.q0;
                        if (a5Var29 != null) {
                            xv1.q(str);
                            throw th;
                        }
                        a5Var29.k.setVisibility(0);
                    } else {
                        str = "binding";
                        a5Var6 = detailActivity2.q0;
                        if (a5Var6 != null) {
                            Throwable th9 = th;
                            xv1.q(str);
                            throw th9;
                        }
                        a5Var6.k.setVisibility(8);
                    }
                    strA = y8.a(detailActivity2, tmdbDetail.getCertification());
                    if (strA != null) {
                        a5Var26 = detailActivity2.q0;
                        if (a5Var26 != null) {
                            xv1.q(str);
                            throw th;
                        }
                        a5Var26.j.setText(strA);
                        a5Var27 = detailActivity2.q0;
                        if (a5Var27 != null) {
                            xv1.q(str);
                            throw th;
                        }
                        a5Var27.j.setVisibility(0);
                    } else {
                        a5Var7 = detailActivity2.q0;
                        if (a5Var7 != null) {
                            Throwable th10 = th;
                            xv1.q(str);
                            throw th10;
                        }
                        a5Var7.j.setVisibility(8);
                    }
                    if (!c24.J(tmdbDetail.getTagline())) {
                        a5Var24 = detailActivity2.q0;
                        if (a5Var24 != null) {
                            xv1.q(str);
                            throw th;
                        }
                        a5Var24.m.setText("\"" + tmdbDetail.getTagline() + "\"");
                        a5Var25 = detailActivity2.q0;
                        if (a5Var25 != null) {
                            xv1.q(str);
                            throw th;
                        }
                        a5Var25.m.setVisibility(0);
                    }
                    if (c24.J(tmdbDetail.getMovie().getOverview())) {
                        a5Var21 = detailActivity2.q0;
                        if (a5Var21 != null) {
                            Throwable th11 = th;
                            xv1.q(str);
                            throw th11;
                        }
                        a5Var21.i.setText(detailActivity2.getString(R.string.no_description_available));
                        a5Var22 = detailActivity2.q0;
                        if (a5Var22 != null) {
                            Throwable th12 = th;
                            xv1.q(str);
                            throw th12;
                        }
                        a5Var22.i.setTextColor(detailActivity2.getResources().getColor(R.color.text_secondary, detailActivity2.getTheme()));
                        a5Var23 = detailActivity2.q0;
                        if (a5Var23 != null) {
                            Throwable th13 = th;
                            xv1.q(str);
                            throw th13;
                        }
                        a5Var23.i.setTypeface(th, 2);
                        i = 0;
                    } else {
                        a5Var8 = detailActivity2.q0;
                        if (a5Var8 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        a5Var8.i.setText(tmdbDetail.getMovie().getOverview());
                        a5Var9 = detailActivity2.q0;
                        if (a5Var9 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        a5Var9.i.setTextColor(detailActivity2.getResources().getColor(R.color.text_primary, detailActivity2.getTheme()));
                        a5Var10 = detailActivity2.q0;
                        if (a5Var10 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        i = 0;
                        a5Var10.i.setTypeface(null, 0);
                    }
                    detailActivity2.K();
                    if (!tmdbDetail.getCast().isEmpty()) {
                        a5Var18 = detailActivity2.q0;
                        if (a5Var18 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        a5Var18.d.setLayoutManager(new LinearLayoutManager(i));
                        cast = tmdbDetail.getCast();
                        a5Var19 = detailActivity2.q0;
                        if (a5Var19 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        a5Var19.d.setAdapter(new j50(cast, new gu0(detailActivity2, 2)));
                        a5Var20 = detailActivity2.q0;
                        if (a5Var20 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        a5Var20.e.setVisibility(0);
                    }
                    if (tmdbDetail.getSeasons() != null) {
                        detailActivity2.H();
                    } else {
                        detailActivity2.H();
                    }
                    if (tmdbDetail.getSeasons() != null) {
                        detailActivity2.y0 = tmdbDetail.getSeasons();
                        a5Var15 = detailActivity2.q0;
                        if (a5Var15 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        a5Var15.w.setOnClickListener(new v5(detailActivity2, tmdbDetail, 6));
                        detailActivity2.z();
                        detailActivity2.G(i4);
                        a5Var16 = detailActivity2.q0;
                        if (a5Var16 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        ViewGroup.LayoutParams layoutParams2 = a5Var16.b.getLayoutParams();
                        xv1.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams.topMargin = (int) (4 * detailActivity2.getResources().getDisplayMetrics().density);
                        a5Var17 = detailActivity2.q0;
                        if (a5Var17 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        a5Var17.b.setLayoutParams(marginLayoutParams);
                    }
                    qj0 qj0Var2 = null;
                    l46.c(sk0Var, null, new hu0(i4, str2, detailActivity2, (qj0) null), 3);
                    l46.c(sk0Var, null, new s60(detailActivity2, i4, str2, qj0Var2, 2), 3);
                    a5Var11 = detailActivity2.q0;
                    if (a5Var11 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    a5Var11.f.setAlpha(0.0f);
                    a5Var12 = detailActivity2.q0;
                    if (a5Var12 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    a5Var12.f.setTranslationY(24.0f);
                    a5Var13 = detailActivity2.q0;
                    if (a5Var13 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    viewPropertyAnimatorTranslationY = a5Var13.f.animate().alpha(1.0f).translationY(0.0f);
                    xv1.e(viewPropertyAnimatorTranslationY, "translationY(...)");
                    a5Var14 = detailActivity2.q0;
                    if (a5Var14 != null) {
                        e26.b(viewPropertyAnimatorTranslationY, a5Var14.f, 360L).setInterpolator(new DecelerateInterpolator()).start();
                        return pu4Var;
                    }
                    xv1.q(str);
                    throw null;
                }
                return tk0Var;
            default:
                tk0 tk0Var2 = tk0.R;
                int i7 = this.S;
                qj0 qj0Var3 = null;
                try {
                    if (i7 == 0) {
                        o56.d(obj);
                        MovieInfo movieInfo = (MovieInfo) this.X;
                        String str3 = this.U;
                        StreamSource streamSource = (StreamSource) this.Y;
                        boolean z = this.V;
                        String provider = streamSource.getProvider();
                        this.S = 1;
                        b41 b41VarD = c41.d();
                        v90 v90VarU = b41VarD != null ? b41VarD.u() : null;
                        objC = v90VarU != null ? v90VarU.c(movieInfo, str3, provider, z, this) : null;
                        if (objC == tk0Var2) {
                        }
                        return tk0Var2;
                    }
                    if (i7 != 1) {
                        if (i7 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                        return pu4Var;
                    }
                    o56.d(obj);
                    objC = obj;
                    objA = (StreamSource) objC;
                    break;
                } catch (Throwable th14) {
                    objA = o56.a(th14);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                StreamSource streamSource2 = (StreamSource) objA;
                yr0 yr0Var = jw0.a;
                vj1 vj1Var = r72.a;
                y33 y33Var = new y33(this.W, 0, qj0Var3, streamSource2, (PlayerActivity) zcVar);
                this.S = 2;
                if (l46.g(vj1Var, y33Var, this) != tk0Var2) {
                    return pu4Var;
                }
                return tk0Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu0(MovieInfo movieInfo, String str, StreamSource streamSource, boolean z, int i, PlayerActivity playerActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.X = movieInfo;
        this.U = str;
        this.Y = streamSource;
        this.V = z;
        this.W = i;
        this.Z = playerActivity;
    }
}
