package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaRouter2;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import java.util.Iterator;
import org.clipbox.player.ui.ClipBoxCastButton;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zd2 extends View {
    public static final SparseArray j0 = new SparseArray(2);
    public static final int[] k0 = {R.attr.state_checked};
    public static final int[] l0 = {R.attr.state_checkable};
    public final vf2 R;
    public final xd2 S;
    public jf2 T;
    public pe2 U;
    public boolean V;
    public boolean W;
    public yd2 a0;
    public Drawable b0;
    public int c0;
    public int d0;
    public int e0;
    public final ColorStateList f0;
    public final int g0;
    public final int h0;
    public boolean i0;

    public zd2(Context context, AttributeSet attributeSet) {
        Drawable.ConstantState constantState;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, kk5.h(context));
        int iJ = kk5.j(contextThemeWrapper, org.clipbox.player.R.attr.mediaRouteTheme);
        super(iJ != 0 ? new ContextThemeWrapper(contextThemeWrapper, iJ) : contextThemeWrapper, attributeSet, org.clipbox.player.R.attr.mediaRouteButtonStyle);
        this.T = jf2.c;
        this.U = pe2.a;
        Context context2 = getContext();
        int[] iArr = kf3.a;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, org.clipbox.player.R.attr.mediaRouteButtonStyle, 0);
        zz4.l(this, context2, iArr, attributeSet, typedArrayObtainStyledAttributes, org.clipbox.player.R.attr.mediaRouteButtonStyle);
        if (isInEditMode()) {
            this.R = null;
            this.S = null;
            this.b0 = l26.h(context2, typedArrayObtainStyledAttributes.getResourceId(3, 0));
            return;
        }
        this.R = vf2.d(context2);
        this.S = new xd2((ClipBoxCastButton) this, 0);
        tf2 tf2VarG = vf2.g();
        int i = !tf2VarG.d() ? tf2VarG.h : 0;
        this.e0 = i;
        this.d0 = i;
        this.f0 = typedArrayObtainStyledAttributes.getColorStateList(4);
        this.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.c0 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        int i2 = this.c0;
        SparseArray sparseArray = j0;
        if (i2 != 0 && (constantState = (Drawable.ConstantState) sparseArray.get(i2)) != null) {
            setRemoteIndicatorDrawable(constantState.newDrawable());
        }
        if (this.b0 == null) {
            if (resourceId != 0) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) sparseArray.get(resourceId);
                if (constantState2 != null) {
                    setRemoteIndicatorDrawableInternal(constantState2.newDrawable());
                } else {
                    yd2 yd2Var = new yd2(this, resourceId, getContext());
                    this.a0 = yd2Var;
                    yd2Var.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
                }
            } else {
                a();
            }
        }
        d();
        setClickable(true);
    }

    private Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private ud1 getFragmentManager() {
        Activity activity = getActivity();
        if (activity instanceof zc) {
            return ((zc) activity).n();
        }
        return null;
    }

    public final void a() {
        if (this.c0 > 0) {
            yd2 yd2Var = this.a0;
            if (yd2Var != null) {
                yd2Var.cancel(false);
            }
            yd2 yd2Var2 = new yd2(this, this.c0, getContext());
            this.a0 = yd2Var2;
            this.c0 = 0;
            yd2Var2.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    public final void b() {
        this.R.getClass();
        tf2 tf2VarG = vf2.g();
        int i = !tf2VarG.d() ? tf2VarG.h : 0;
        if (this.e0 != i) {
            this.e0 = i;
            d();
            refreshDrawableState();
        }
        if (i == 1) {
            a();
        }
    }

    public final boolean c() {
        ud1 fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            throw new IllegalStateException("The activity must be a subclass of FragmentActivity");
        }
        this.R.getClass();
        if (vf2.g().d()) {
            if (fragmentManager.B("android.support.v7.mediarouter:MediaRouteChooserDialogFragment") == null) {
                this.U.getClass();
                de2 de2Var = new de2();
                jf2 jf2Var = this.T;
                if (jf2Var == null) {
                    throw new IllegalArgumentException("selector must not be null");
                }
                de2Var.K();
                if (!de2Var.b1.equals(jf2Var)) {
                    de2Var.b1 = jf2Var;
                    Bundle bundle = de2Var.W;
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    bundle.putBundle("selector", jf2Var.a);
                    de2Var.I(bundle);
                    zd zdVar = de2Var.a1;
                    if (zdVar != null) {
                        if (de2Var.Z0) {
                            ((we2) zdVar).h(jf2Var);
                        } else {
                            ((ce2) zdVar).i(jf2Var);
                        }
                    }
                }
                ln lnVar = new ln(fragmentManager);
                lnVar.e(0, de2Var, "android.support.v7.mediarouter:MediaRouteChooserDialogFragment", 1);
                lnVar.d(true);
                return true;
            }
        } else if (fragmentManager.B("android.support.v7.mediarouter:MediaRouteControllerDialogFragment") == null) {
            this.U.getClass();
            me2 me2Var = new me2();
            jf2 jf2Var2 = this.T;
            if (jf2Var2 == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            if (me2Var.b1 == null) {
                Bundle bundle2 = me2Var.W;
                if (bundle2 != null) {
                    me2Var.b1 = jf2.b(bundle2.getBundle("selector"));
                }
                if (me2Var.b1 == null) {
                    me2Var.b1 = jf2.c;
                }
            }
            if (!me2Var.b1.equals(jf2Var2)) {
                me2Var.b1 = jf2Var2;
                Bundle bundle3 = me2Var.W;
                if (bundle3 == null) {
                    bundle3 = new Bundle();
                }
                bundle3.putBundle("selector", jf2Var2.a);
                me2Var.I(bundle3);
                zd zdVar2 = me2Var.a1;
                if (zdVar2 != null && me2Var.Z0) {
                    ((df2) zdVar2).j(jf2Var2);
                }
            }
            ln lnVar2 = new ln(fragmentManager);
            lnVar2.e(0, me2Var, "android.support.v7.mediarouter:MediaRouteControllerDialogFragment", 1);
            lnVar2.d(true);
            return true;
        }
        return false;
    }

    public final void d() {
        int i;
        int i2 = this.e0;
        if (i2 != 1) {
            i = i2 != 2 ? org.clipbox.player.R.string.mr_cast_button_disconnected : org.clipbox.player.R.string.mr_cast_button_connected;
        } else {
            i = org.clipbox.player.R.string.mr_cast_button_connecting;
        }
        String string = getContext().getString(i);
        setContentDescription(string);
        if (!this.i0 || TextUtils.isEmpty(string)) {
            string = null;
        }
        i96.b(this, string);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.b0 != null) {
            this.b0.setState(getDrawableState());
            if (this.b0.getCurrent() instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) this.b0.getCurrent();
                int i = this.e0;
                if (i == 1 || this.d0 != i) {
                    if (!animationDrawable.isRunning()) {
                        animationDrawable.start();
                    }
                } else if (i == 2 && !animationDrawable.isRunning()) {
                    animationDrawable.selectDrawable(animationDrawable.getNumberOfFrames() - 1);
                }
            }
            invalidate();
        }
        this.d0 = this.e0;
    }

    public pe2 getDialogFactory() {
        return this.U;
    }

    public jf2 getRouteSelector() {
        return this.T;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.b0;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        this.V = true;
        if (!this.T.d()) {
            this.R.a(this.T, this.S, 0);
        }
        b();
    }

    @Override // android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.R != null && !this.W) {
            int i2 = this.e0;
            if (i2 == 1) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, l0);
                return iArrOnCreateDrawableState;
            }
            if (i2 == 2) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, k0);
                return iArrOnCreateDrawableState;
            }
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        if (!isInEditMode()) {
            this.V = false;
            if (!this.T.d()) {
                this.R.i(this.S);
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.b0 != null) {
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int height = getHeight() - getPaddingBottom();
            int intrinsicWidth = this.b0.getIntrinsicWidth();
            int intrinsicHeight = this.b0.getIntrinsicHeight();
            int i = (((width - paddingLeft) - intrinsicWidth) / 2) + paddingLeft;
            int i2 = (((height - paddingTop) - intrinsicHeight) / 2) + paddingTop;
            this.b0.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.b0.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingRight;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        Drawable drawable = this.b0;
        int paddingBottom = 0;
        if (drawable != null) {
            paddingRight = getPaddingRight() + getPaddingLeft() + drawable.getIntrinsicWidth();
        } else {
            paddingRight = 0;
        }
        int iMax = Math.max(this.g0, paddingRight);
        Drawable drawable2 = this.b0;
        if (drawable2 != null) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + drawable2.getIntrinsicHeight();
        }
        int iMax2 = Math.max(this.h0, paddingBottom);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, iMax);
        } else if (mode != 1073741824) {
            size = iMax;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, iMax2);
        } else if (mode2 != 1073741824) {
            size2 = iMax2;
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f  */
    @Override // android.view.View
    public boolean performClick() {
        boolean zC;
        boolean zC2;
        ApplicationInfo applicationInfo;
        boolean z;
        boolean z2;
        ApplicationInfo applicationInfo2;
        boolean zPerformClick = super.performClick();
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        a();
        if (this.V) {
            this.R.getClass();
            vf2.b();
            qf2 qf2VarC = vf2.c();
            bg2 bg2Var = qf2VarC == null ? null : qf2VarC.q;
            if (bg2Var == null || !bg2Var.b) {
                zC = c();
            } else {
                if (vf2.c == null ? false : vf2.c().f()) {
                    Context context = getContext();
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        if (i >= 30) {
                            MediaRouter2 mediaRouter2A = d84.a(context);
                            if (i >= 34) {
                                zC2 = e84.a(mediaRouter2A);
                            } else {
                                zC2 = false;
                            }
                        } else {
                            zC2 = false;
                        }
                    } else if (i >= 31) {
                        Intent intentPutExtra = new Intent().setAction("com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_DIALOG").setPackage("com.android.systemui").putExtra("package_name", context.getPackageName());
                        Iterator<ResolveInfo> it = context.getPackageManager().queryBroadcastReceivers(intentPutExtra, 0).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ActivityInfo activityInfo = it.next().activityInfo;
                                if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                                    context.sendBroadcast(intentPutExtra);
                                }
                            } else if (!a86.c(context)) {
                                zC2 = false;
                            }
                            zC2 = true;
                        }
                    } else if (i == 30) {
                        zC2 = a86.c(context);
                    } else {
                        zC2 = false;
                    }
                    if (zC2) {
                        z = true;
                    } else {
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            Intent intentPutExtra2 = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(268468224).putExtra("EXTRA_CONNECTION_ONLY", true).putExtra("android.bluetooth.devicepicker.extra.FILTER_TYPE", 1);
                            Iterator<ResolveInfo> it2 = context.getPackageManager().queryIntentActivities(intentPutExtra2, 0).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                ActivityInfo activityInfo2 = it2.next().activityInfo;
                                if (activityInfo2 != null && (applicationInfo2 = activityInfo2.applicationInfo) != null && (applicationInfo2.flags & 129) != 0) {
                                    context.startActivity(intentPutExtra2);
                                    z2 = true;
                                    break;
                                }
                            }
                            if (z2) {
                                z = true;
                            }
                        }
                        z = false;
                    }
                    if (z) {
                        zC = true;
                    } else {
                        zC = c();
                    }
                } else {
                    zC = c();
                }
            }
        } else {
            zC = false;
        }
        return zC || zPerformClick;
    }

    public void setCheatSheetEnabled(boolean z) {
        if (z != this.i0) {
            this.i0 = z;
            d();
        }
    }

    public void setDialogFactory(pe2 pe2Var) {
        if (pe2Var == null) {
            throw new IllegalArgumentException("factory must not be null");
        }
        this.U = pe2Var;
    }

    public void setRemoteIndicatorDrawable(Drawable drawable) {
        this.c0 = 0;
        setRemoteIndicatorDrawableInternal(drawable);
    }

    public void setRemoteIndicatorDrawableInternal(Drawable drawable) {
        yd2 yd2Var = this.a0;
        if (yd2Var != null) {
            yd2Var.cancel(false);
        }
        Drawable drawable2 = this.b0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.b0);
        }
        if (drawable != null) {
            ColorStateList colorStateList = this.f0;
            if (colorStateList != null) {
                drawable = drawable.mutate();
                mx0.h(drawable, colorStateList);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
        }
        this.b0 = drawable;
        refreshDrawableState();
    }

    public void setRouteSelector(jf2 jf2Var) {
        if (jf2Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.T.equals(jf2Var)) {
            return;
        }
        if (this.V) {
            boolean zD = this.T.d();
            xd2 xd2Var = this.S;
            vf2 vf2Var = this.R;
            if (!zD) {
                vf2Var.i(xd2Var);
            }
            if (!jf2Var.d()) {
                vf2Var.a(jf2Var, xd2Var, 0);
            }
        }
        this.T = jf2Var;
        b();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        Drawable drawable = this.b0;
        if (drawable != null) {
            drawable.setVisible(i == 0, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.b0;
    }

    @Deprecated
    public void setAlwaysVisible(boolean z) {
    }
}
