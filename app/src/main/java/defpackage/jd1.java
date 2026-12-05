package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jd1 implements LayoutInflater.Factory2 {
    public final ud1 R;

    public jd1(ud1 ud1Var) {
        this.R = ud1Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        ce1 ce1VarF;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        ud1 ud1Var = this.R;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, ud1Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, if3.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = ed1.class.isAssignableFrom(od1.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    ed1 ed1VarA = resourceId != -1 ? ud1Var.A(resourceId) : null;
                    if (ed1VarA == null && string != null) {
                        ed1VarA = ud1Var.B(string);
                    }
                    if (ed1VarA == null && id != -1) {
                        ed1VarA = ud1Var.A(id);
                    }
                    if (ed1VarA == null) {
                        od1 od1VarD = ud1Var.D();
                        context.getClassLoader();
                        ed1VarA = od1VarD.a(attributeValue);
                        ed1VarA.d0 = true;
                        ed1VarA.m0 = resourceId != 0 ? resourceId : id;
                        ed1VarA.n0 = id;
                        ed1VarA.o0 = string;
                        ed1VarA.e0 = true;
                        ed1VarA.i0 = ud1Var;
                        gd1 gd1Var = ud1Var.u;
                        ed1VarA.j0 = gd1Var;
                        zc zcVar = gd1Var.S;
                        ed1VarA.t0 = true;
                        if ((gd1Var != null ? gd1Var.R : null) != null) {
                            ed1VarA.t0 = true;
                        }
                        ce1VarF = ud1Var.a(ed1VarA);
                        if (ud1.F(2)) {
                            ed1VarA.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (ed1VarA.e0) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        ed1VarA.e0 = true;
                        ed1VarA.i0 = ud1Var;
                        gd1 gd1Var2 = ud1Var.u;
                        ed1VarA.j0 = gd1Var2;
                        zc zcVar2 = gd1Var2.S;
                        ed1VarA.t0 = true;
                        if ((gd1Var2 != null ? gd1Var2.R : null) != null) {
                            ed1VarA.t0 = true;
                        }
                        ce1VarF = ud1Var.f(ed1VarA);
                        if (ud1.F(2)) {
                            ed1VarA.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    de1 de1Var = ee1.a;
                    ae1 ae1Var = new ae1(ed1VarA, "Attempting to use <fragment> tag to add fragment " + ed1VarA + " to container " + viewGroup);
                    if (ud1.F(3)) {
                        ae1Var.R.getClass();
                    }
                    ee1.a(ed1VarA).getClass();
                    ed1VarA.u0 = viewGroup;
                    ce1VarF.k();
                    ce1VarF.j();
                    View view2 = ed1VarA.v0;
                    if (view2 == null) {
                        throw new IllegalStateException(cd2.p("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (ed1VarA.v0.getTag() == null) {
                        ed1VarA.v0.setTag(string);
                    }
                    ed1VarA.v0.addOnAttachStateChangeListener(new id1(this, ce1VarF));
                    return ed1VarA.v0;
                }
            }
        }
        return null;
    }
}
