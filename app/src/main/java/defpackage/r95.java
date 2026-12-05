package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r95 extends g2 {
    public static final Parcelable.Creator<r95> CREATOR = new jm3(28);
    public final int R;
    public final Account S;
    public final int T;
    public final GoogleSignInAccount U;

    public r95(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.R = i;
        this.S = account;
        this.T = i2;
        this.U = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.k(parcel, 2, this.S, i);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.T);
        a66.k(parcel, 4, this.U, i);
        a66.q(iP, parcel);
    }
}
