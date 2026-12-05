package defpackage;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m42 implements View.OnTouchListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ m42(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.R) {
            case 0:
                n42 n42Var = (n42) this.S;
                j42 j42Var = n42Var.i0;
                Handler handler = n42Var.m0;
                he heVar = n42Var.q0;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && heVar != null && heVar.isShowing() && x >= 0 && x < heVar.getWidth() && y >= 0 && y < heVar.getHeight()) {
                    handler.postDelayed(j42Var, 250L);
                    return false;
                }
                if (action != 1) {
                    return false;
                }
                handler.removeCallbacks(j42Var);
                return false;
            default:
                if (((Checkable) view).isChecked()) {
                    return ((GestureDetector) this.S).onTouchEvent(motionEvent);
                }
                return false;
        }
    }
}
