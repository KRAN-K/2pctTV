package defpackage;

import android.graphics.RectF;
import android.util.Rational;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bh implements Comparator {
    public final /* synthetic */ int R;
    public final Object S;
    public final Object T;

    /* JADX WARN: Multi-variable type inference failed */
    public bh(df1 df1Var, s34 s34Var) {
        this.R = 5;
        this.S = (u02) df1Var;
        this.T = s34Var;
    }

    public static float a(RectF rectF, RectF rectF2) {
        return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
    }

    public RectF b(Rational rational) {
        float fFloatValue = rational.floatValue();
        Rational rational2 = (Rational) this.T;
        if (fFloatValue == rational2.floatValue()) {
            return new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator());
        }
        return rational.floatValue() > rational2.floatValue() ? new RectF(0.0f, 0.0f, rational2.getNumerator(), (rational.getDenominator() * rational2.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * rational2.getDenominator()) / rational.getDenominator(), rational2.getDenominator());
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [df1, u02] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.R;
        boolean z = false;
        Object obj3 = this.T;
        Object obj4 = this.S;
        switch (i) {
            case 0:
                Rational rational = (Rational) obj;
                Rational rational2 = (Rational) obj2;
                RectF rectF = (RectF) obj4;
                if (rational.equals(rational2)) {
                    return 0;
                }
                RectF rectFB = b(rational);
                RectF rectFB2 = b(rational2);
                boolean z2 = rectFB.width() >= rectF.width() && rectFB.height() >= rectF.height();
                if (rectFB2.width() >= rectF.width() && rectFB2.height() >= rectF.height()) {
                    z = true;
                }
                if (z2 && z) {
                    return (int) Math.signum((rectFB.height() * rectFB.width()) - (rectFB2.height() * rectFB2.width()));
                }
                if (z2) {
                    return -1;
                }
                if (z) {
                    return 1;
                }
                return -((int) Math.signum(a(rectFB, rectF) - a(rectFB2, rectF)));
            case 1:
                Integer num = 0;
                boolean z3 = ((g81) obj3).d;
                int iCompare = ((jw) obj4).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                Integer num2 = (z3 || !z81.i.a(((w02) obj).h)) ? num : 1;
                w02 w02Var = (w02) obj2;
                if (!z3 && z81.i.a(w02Var.h)) {
                    num = 1;
                }
                return d76.b(num2, num);
            case 2:
                Integer num3 = 0;
                Set set = (Set) obj3;
                int iCompare2 = ((dx) obj4).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                return d76.b(set.contains(((h81) obj).a.getProvider()) ? 1 : num3, set.contains(((h81) obj2).a.getProvider()) ? 1 : 0);
            case 3:
                qw2 qw2Var = (qw2) obj;
                ArrayList arrayList = (ArrayList) obj4;
                PlayerActivity playerActivity = (PlayerActivity) obj3;
                mc1 mc1VarA = ((lj4) qw2Var.R).a(((Number) qw2Var.S).intValue());
                xv1.e(mc1VarA, "getTrackFormat(...)");
                Integer numValueOf = Integer.valueOf(PlayerActivity.x(arrayList, playerActivity, mc1VarA));
                qw2 qw2Var2 = (qw2) obj2;
                mc1 mc1VarA2 = ((lj4) qw2Var2.R).a(((Number) qw2Var2.S).intValue());
                xv1.e(mc1VarA2, "getTrackFormat(...)");
                return d76.b(numValueOf, Integer.valueOf(PlayerActivity.x(arrayList, playerActivity, mc1VarA2)));
            case 4:
                Integer num4 = 1;
                PlayerActivity playerActivity2 = (PlayerActivity) obj3;
                int iCompare3 = ((p42) obj4).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                return d76.b(playerActivity2.J2(((h81) ((du1) obj).b).a.getProvider(), false) ? 0 : num4, playerActivity2.J2(((h81) ((du1) obj2).b).a.getProvider(), false) ? 0 : 1);
            default:
                List list = t34.a;
                ?? r4 = (u02) obj4;
                s34 s34Var = (s34) obj3;
                return d76.b(Integer.valueOf(t34.d((r34) r4.invoke(obj2), s34Var)), Integer.valueOf(t34.d((r34) r4.invoke(obj), s34Var)));
        }
    }

    public /* synthetic */ bh(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    public bh(Rational rational, Rational rational2) {
        this.R = 0;
        this.T = rational2 == null ? new Rational(4, 3) : rational2;
        this.S = b(rational);
    }
}
