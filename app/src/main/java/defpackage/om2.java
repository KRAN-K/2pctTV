package defpackage;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class om2 implements Comparable, Parcelable {
    public static final Parcelable.Creator<om2> CREATOR = new v92(14);
    public final Calendar R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final long W;
    public String X;

    public om2(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarA = ew4.a(calendar);
        this.R = calendarA;
        this.S = calendarA.get(2);
        this.T = calendarA.get(1);
        this.U = calendarA.getMaximum(7);
        this.V = calendarA.getActualMaximum(5);
        this.W = calendarA.getTimeInMillis();
    }

    public static om2 d(int i, int i2) {
        Calendar calendarC = ew4.c(null);
        calendarC.set(1, i);
        calendarC.set(2, i2);
        return new om2(calendarC);
    }

    public static om2 e(long j) {
        Calendar calendarC = ew4.c(null);
        calendarC.setTimeInMillis(j);
        return new om2(calendarC);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.R.compareTo(((om2) obj).R);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof om2)) {
            return false;
        }
        om2 om2Var = (om2) obj;
        return this.S == om2Var.S && this.T == om2Var.T;
    }

    public final String f() {
        if (this.X == null) {
            long timeInMillis = this.R.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = ew4.a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.X = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.X;
    }

    public final int g(om2 om2Var) {
        if (!(this.R instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (om2Var.S - this.S) + ((om2Var.T - this.T) * 12);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.S), Integer.valueOf(this.T)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.T);
        parcel.writeInt(this.S);
    }
}
