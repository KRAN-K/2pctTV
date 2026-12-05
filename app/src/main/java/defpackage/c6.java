package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbExtras;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c6 {
    public static String a(String str) {
        Object objA;
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(str);
            xv1.c(date);
            objA = DateFormat.getDateInstance(1).format(date);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = str;
        if (!(objA instanceof dm3)) {
            obj = objA;
        }
        return (String) obj;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x026d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    public static void b(zc zcVar, CastMember castMember, df1 df1Var) {
        char c;
        Object obj;
        boolean z;
        View childAt;
        xv1.f(castMember, "member");
        final Dialog dialog = new Dialog(zcVar);
        View viewInflate = zcVar.getLayoutInflater().inflate(R.layout.dialog_actor, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        int i = 0;
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        s sVar = new s(dialog, zcVar, 2);
        sVar.invoke();
        b6 b6Var = new b6(sVar);
        dialog.setOnShowListener(new s5(zcVar, b6Var, 0));
        th3 th3Var = new th3();
        dialog.setOnDismissListener(new t5(th3Var, zcVar, b6Var));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.actorPhoto);
        TextView textView = (TextView) viewInflate.findViewById(R.id.actorName);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.actorKnownFor);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.actorBio);
        NestedScrollView nestedScrollView = (NestedScrollView) viewInflate.findViewById(R.id.actorBioScroll);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.actorBioMore);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.actorLoading);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.actorWikiButton);
        ?? r12 = 1;
        View[] viewArr = {textView4, imageView2};
        if (c96.c(zcVar)) {
            ArrayList arrayList = (ArrayList) yg.v(viewArr);
            int size = arrayList.size();
            while (i < size) {
                Object obj2 = arrayList.get(i);
                int i2 = i + 1;
                View view = (View) obj2;
                view.setFocusable((boolean) r12);
                view.setClickable(r12);
                view.setFocusableInTouchMode(r12);
                boolean z2 = xn4.a;
                xn4.a(view, 8.0f, false, new y(view, (int) r12));
                arrayList = arrayList;
                i = i2;
                size = size;
                r12 = 1;
            }
        }
        if (imageView2 != null) {
            imageView2.setNextFocusDownId(R.id.actorBioMore);
        }
        if (textView4 != null) {
            textView4.setNextFocusDownId(R.id.actorMovies);
        }
        if (nestedScrollView != null) {
            nestedScrollView.setVerticalScrollBarEnabled(false);
        }
        if (c96.c(zcVar)) {
            if (nestedScrollView != null) {
                nestedScrollView.setFocusable(false);
            }
            if (nestedScrollView != null) {
                nestedScrollView.setFocusableInTouchMode(false);
            }
            if (textView4 != null) {
                float f = zcVar.getResources().getDisplayMetrics().density;
                int i3 = (int) (10 * f);
                int i4 = (int) (4 * f);
                textView4.setPadding(i3, i4, i3, i4);
                ViewGroup.LayoutParams layoutParams = textView4.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginStart(marginLayoutParams.getMarginStart() - i3);
                    marginLayoutParams.leftMargin -= i3;
                    textView4.setLayoutParams(marginLayoutParams);
                }
            }
        }
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.actorMoviesLabel);
        final RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.actorMovies);
        if (c96.c(zcVar)) {
            gv0.n(dialog, viewInflate, false, 4);
            int dimensionPixelSize = zcVar.getResources().getDimensionPixelSize(R.dimen.tv_focus_room);
            ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
            if (viewGroup != null && (childAt = viewGroup.getChildAt(0)) != null) {
                int i5 = dimensionPixelSize * 2;
                childAt.setPadding(childAt.getPaddingLeft() + i5, childAt.getPaddingTop() + dimensionPixelSize, childAt.getPaddingRight() + i5, childAt.getPaddingBottom());
            }
            if (recyclerView != null) {
                recyclerView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            }
            ViewGroup.LayoutParams layoutParams2 = recyclerView != null ? recyclerView.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.leftMargin -= dimensionPixelSize;
                marginLayoutParams2.rightMargin -= dimensionPixelSize;
                recyclerView.setLayoutParams(marginLayoutParams2);
            }
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: u5
                /* JADX WARN: Code duplicated, block: B:43:0x007a A[PHI: r4
  0x007a: PHI (r4v6 java.lang.Integer) = (r4v2 java.lang.Integer), (r4v4 java.lang.Integer) binds: [B:42:0x0078, B:48:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i6, KeyEvent keyEvent) {
                    View currentFocus;
                    View currentFocus2;
                    Dialog dialog2 = dialog;
                    RecyclerView recyclerView2 = recyclerView;
                    if (keyEvent.getAction() == 0) {
                        if (i6 == 20 && (currentFocus2 = dialog2.getCurrentFocus()) != null && recyclerView2 != null && !currentFocus2.canScrollVertically(1)) {
                            boolean z3 = xn4.a;
                            if (!xn4.o(currentFocus2, recyclerView2)) {
                                View rootView = currentFocus2.getRootView();
                                View viewS = null;
                                ViewGroup viewGroup2 = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
                                View viewFindNextFocus = viewGroup2 != null ? FocusFinder.getInstance().findNextFocus(viewGroup2, currentFocus2, 130) : null;
                                if (viewFindNextFocus != null) {
                                    if (viewFindNextFocus != recyclerView2 && !xn4.o(viewFindNextFocus, recyclerView2)) {
                                        viewFindNextFocus = null;
                                    }
                                    if (viewFindNextFocus != null) {
                                        e layoutManager = recyclerView2.getLayoutManager();
                                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                                        if (linearLayoutManager != null) {
                                            View viewF1 = linearLayoutManager.f1(0, linearLayoutManager.x(), true, false);
                                            int iN = viewF1 == null ? -1 : e.N(viewF1);
                                            Integer numValueOf = Integer.valueOf(iN);
                                            if (iN < 0) {
                                                numValueOf = null;
                                            }
                                            if (numValueOf != null) {
                                                viewS = linearLayoutManager.s(numValueOf.intValue());
                                            } else {
                                                int iC1 = linearLayoutManager.c1();
                                                numValueOf = Integer.valueOf(iC1);
                                                if (iC1 < 0) {
                                                    numValueOf = null;
                                                }
                                                if (numValueOf != null) {
                                                    viewS = linearLayoutManager.s(numValueOf.intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (viewS != null) {
                                    viewS.requestFocus();
                                    return true;
                                }
                            }
                        }
                        boolean z4 = i6 == 22;
                        if ((z4 || i6 == 21) && (currentFocus = dialog2.getCurrentFocus()) != null) {
                            boolean z5 = xn4.a;
                            if (xn4.o(currentFocus, recyclerView2)) {
                                xn4.t(currentFocus, z4);
                                return true;
                            }
                        }
                    }
                    return false;
                }
            });
        } else {
            textView4 = textView4;
            th3Var = th3Var;
            imageView2 = imageView2;
        }
        textView.setText(castMember.getName());
        ((ImageView) viewInflate.findViewById(R.id.actorWikiButton)).setOnClickListener(new v5(castMember, zcVar, 0));
        if (!c24.J(castMember.getCharacter())) {
            List list = x50.a;
            textView2.setText(x50.a(zcVar, castMember.getCharacter()));
            textView2.setVisibility(0);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(0));
        TextView textView6 = (TextView) viewInflate.findViewById(R.id.actorFacts);
        imageView.setImageResource(R.drawable.ic_account);
        imageView.setImageTintList(ColorStateList.valueOf(hj0.a(zcVar, R.color.text_tertiary)));
        String profilePath = castMember.getProfilePath();
        if (profilePath == null) {
            c = 3;
            obj = null;
            z = true;
        } else {
            String str = (c24.J(profilePath) || profilePath.equals("null")) ? null : profilePath;
            if (str != null) {
                w22 w22VarA = pi5.a(zcVar);
                c = 3;
                z = true;
                j3 j3Var = new j3(str, th3Var, imageView, null, 1);
                obj = null;
                l46.c(w22VarA, null, j3Var, 3);
            } else {
                c = 3;
                obj = null;
                z = true;
            }
        }
        dialog.show();
        viewInflate.post(new w5(0, viewInflate));
        if (castMember.getId() <= 0) {
            progressBar.setVisibility(8);
            return;
        }
        boolean z3 = TmdbExtras.INSTANCE.cachedPerson(castMember.getId()) != null ? z : false;
        if (z3) {
            
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x02a1: INVOKE (r18v0 ?? I:??[OBJECT, ARRAY]), (8 int) VIRTUAL call: android.view.View.setVisibility(int):void A[MD:(int):void (c)] (LINE:674) in method: c6.b(zc, org.clipbox.player.api.CastMember, df1):void, file: classes2.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 715
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: defpackage.c6.b(zc, org.clipbox.player.api.CastMember, df1):void");
        }
    }
