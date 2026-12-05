package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oi4 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static oi4 b0;
    public static oi4 c0;
    public final View R;
    public final CharSequence S;
    public final int T;
    public final ni4 U;
    public final ni4 V;
    public int W;
    public int X;
    public qi4 Y;
    public boolean Z;
    public boolean a0;

    /* JADX WARN: Type inference failed for: r0v0, types: [ni4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [ni4] */
    public oi4(View view, CharSequence charSequence) {
        final int i = 0;
        this.U = new Runnable(this) { // from class: ni4
            public final /* synthetic */ oi4 S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        this.S.c(false);
                        break;
                    default:
                        this.S.a();
                        break;
                }
            }
        };
        final int i2 = 1;
        this.V = new Runnable(this) { // from class: ni4
            public final /* synthetic */ oi4 S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        this.S.c(false);
                        break;
                    default:
                        this.S.a();
                        break;
                }
            }
        };
        this.R = view;
        this.S = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = d05.a;
        this.T = Build.VERSION.SDK_INT >= 28 ? b05.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.a0 = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(oi4 oi4Var) {
        oi4 oi4Var2 = b0;
        if (oi4Var2 != null) {
            oi4Var2.R.removeCallbacks(oi4Var2.U);
        }
        b0 = oi4Var;
        if (oi4Var != null) {
            oi4Var.R.postDelayed(oi4Var.U, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        oi4 oi4Var = c0;
        View view = this.R;
        if (oi4Var == this) {
            c0 = null;
            qi4 qi4Var = this.Y;
            if (qi4Var != null) {
                View view2 = (View) qi4Var.S;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) qi4Var.R).getSystemService("window")).removeView(view2);
                }
                this.Y = null;
                this.a0 = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (b0 == this) {
            b(null);
        }
        view.removeCallbacks(this.V);
    }

    public final void c(boolean z) {
        int height;
        int i;
        int i2;
        int i3;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.R;
        if (view.isAttachedToWindow()) {
            b(null);
            oi4 oi4Var = c0;
            if (oi4Var != null) {
                oi4Var.a();
            }
            c0 = this;
            this.Z = z;
            Context context = view.getContext();
            qi4 qi4Var = new qi4();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            qi4Var.U = layoutParams;
            qi4Var.V = new Rect();
            qi4Var.W = new int[2];
            qi4Var.X = new int[2];
            qi4Var.R = context;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
            qi4Var.S = viewInflate;
            qi4Var.T = (TextView) viewInflate.findViewById(R.id.message);
            layoutParams.setTitle(qi4.class.getSimpleName());
            layoutParams.packageName = context.getPackageName();
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
            layoutParams.flags = 24;
            View view2 = (View) qi4Var.S;
            Context context2 = (Context) qi4Var.R;
            this.Y = qi4Var;
            int width = this.W;
            int i4 = this.X;
            boolean z2 = this.Z;
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) qi4Var.U;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context2.getSystemService("window")).removeView(view2);
            }
            ((TextView) qi4Var.T).setText(this.S);
            int[] iArr = (int[]) qi4Var.X;
            int[] iArr2 = (int[]) qi4Var.W;
            Rect rect = (Rect) qi4Var.V;
            layoutParams2.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i4 + dimensionPixelOffset2;
                i = i4 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams2.gravity = 49;
            int dimensionPixelOffset3 = context2.getResources().getDimensionPixelOffset(z2 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
            int i5 = width;
            if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != 2) {
                for (Context context3 = view.getContext(); context3 instanceof ContextWrapper; context3 = ((ContextWrapper) context3).getBaseContext()) {
                    if (context3 instanceof Activity) {
                        rootView = ((Activity) context3).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i3 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = 0;
                    i3 = 1;
                } else {
                    Resources resources = context2.getResources();
                    i3 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i2 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i6 = iArr2[i2] - iArr[i2];
                iArr2[i2] = i6;
                iArr2[i3] = iArr2[i3] - iArr[i3];
                layoutParams2.x = (i6 + i5) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, i2);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i7 = iArr2[i3];
                int i8 = ((i7 + i) - dimensionPixelOffset3) - measuredHeight;
                int i9 = i7 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i8 >= 0) {
                        layoutParams2.y = i8;
                    } else {
                        layoutParams2.y = i9;
                    }
                } else if (measuredHeight + i9 <= rect.height()) {
                    layoutParams2.y = i9;
                } else {
                    layoutParams2.y = i8;
                }
            }
            ((WindowManager) context2.getSystemService("window")).addView(view2, layoutParams2);
            view.addOnAttachStateChangeListener(this);
            if (this.Z) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = zz4.a;
                if ((view.getWindowSystemUiVisibility() & 1) == i3) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            ni4 ni4Var = this.V;
            view.removeCallbacks(ni4Var);
            view.postDelayed(ni4Var, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.Y == null || !this.Z) {
            View view2 = this.R;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.a0 = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.Y == null) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (this.a0) {
                        this.W = x;
                        this.X = y;
                        this.a0 = false;
                        b(this);
                    } else {
                        int iAbs = Math.abs(x - this.W);
                        int i = this.T;
                        if (iAbs > i || Math.abs(y - this.X) > i) {
                            this.W = x;
                            this.X = y;
                            this.a0 = false;
                            b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.W = view.getWidth() / 2;
        this.X = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
