package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import com.bumptech.glide.a;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ok3 extends Fragment {
    public final b5 R;
    public final b11 S;
    public final HashSet T;
    public nk3 U;
    public ok3 V;

    public ok3() {
        b5 b5Var = new b5();
        this.S = new b11(this, 25);
        this.T = new HashSet();
        this.R = b5Var;
    }

    public final void a(Activity activity) {
        ok3 ok3Var = this.V;
        if (ok3Var != null) {
            ok3Var.T.remove(this);
            this.V = null;
        }
        pk3 pk3Var = a.b(activity).W;
        pk3Var.getClass();
        ok3 ok3VarC = pk3Var.c(activity.getFragmentManager(), pk3.e(activity));
        this.V = ok3VarC;
        if (equals(ok3VarC)) {
            return;
        }
        this.V.T.add(this);
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException unused) {
            Log.isLoggable("RMFragment", 5);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.R.a();
        ok3 ok3Var = this.V;
        if (ok3Var != null) {
            ok3Var.T.remove(this);
            this.V = null;
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        ok3 ok3Var = this.V;
        if (ok3Var != null) {
            ok3Var.T.remove(this);
            this.V = null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.R.b();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.R.e();
    }

    @Override // android.app.Fragment
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = null;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }
}
