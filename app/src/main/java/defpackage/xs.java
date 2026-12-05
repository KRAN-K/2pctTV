package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xs implements Handler.Callback {
    public final /* synthetic */ int R;

    public /* synthetic */ xs(int i) {
        this.R = i;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        switch (this.R) {
            case 0:
                int i = message.what;
                if (i == 0) {
                    dt dtVar = (dt) message.obj;
                    ct ctVar = dtVar.i;
                    if (ctVar.getParent() == null) {
                        ViewGroup.LayoutParams layoutParams = ctVar.getLayoutParams();
                        if (layoutParams instanceof ek0) {
                            ek0 ek0Var = (ek0) layoutParams;
                            BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                            m35 m35Var = baseTransientBottomBar$Behavior.Z;
                            m35Var.getClass();
                            m35Var.S = dtVar.t;
                            baseTransientBottomBar$Behavior.S = new hn3(dtVar, 10);
                            ek0Var.b(baseTransientBottomBar$Behavior);
                            ek0Var.g = 80;
                        }
                        ViewGroup viewGroup = dtVar.g;
                        ctVar.e0 = true;
                        viewGroup.addView(ctVar);
                        ctVar.e0 = false;
                        dtVar.e();
                        ctVar.setVisibility(4);
                    }
                    WeakHashMap weakHashMap = zz4.a;
                    if (ctVar.isLaidOut()) {
                        dtVar.d();
                        return true;
                    }
                    dtVar.r = true;
                    return true;
                }
                if (i != 1) {
                    return false;
                }
                dt dtVar2 = (dt) message.obj;
                int i2 = message.arg1;
                ct ctVar2 = dtVar2.i;
                AccessibilityManager accessibilityManager = dtVar2.s;
                if ((accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) || ctVar2.getVisibility() != 0) {
                    dtVar2.b();
                    return true;
                }
                if (ctVar2.getAnimationMode() == 1) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setInterpolator(dtVar2.d);
                    valueAnimatorOfFloat.addUpdateListener(new ws(dtVar2, 0, (byte) 0));
                    valueAnimatorOfFloat.setDuration(dtVar2.b);
                    valueAnimatorOfFloat.addListener(new vs(dtVar2, i2, 0));
                    valueAnimatorOfFloat.start();
                    return true;
                }
                ValueAnimator valueAnimator = new ValueAnimator();
                ct ctVar3 = dtVar2.i;
                int height = ctVar3.getHeight();
                ViewGroup.LayoutParams layoutParams2 = ctVar3.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    height += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                }
                valueAnimator.setIntValues(0, height);
                valueAnimator.setInterpolator(dtVar2.e);
                valueAnimator.setDuration(dtVar2.c);
                valueAnimator.addListener(new vs(dtVar2, i2, 2));
                valueAnimator.addUpdateListener(new ws(dtVar2, 3, (byte) 0));
                valueAnimator.start();
                return true;
            default:
                if (message.what != 1) {
                    return false;
                }
                ((al3) message.obj).b();
                return true;
        }
    }
}
