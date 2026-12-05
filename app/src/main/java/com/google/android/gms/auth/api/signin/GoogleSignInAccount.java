package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.a66;
import defpackage.g2;
import defpackage.jm3;
import defpackage.k26;
import defpackage.rw1;
import defpackage.tw1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends g2 implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new jm3(20);
    public final int R;
    public final String S;
    public final String T;
    public final String U;
    public final String V;
    public final Uri W;
    public String X;
    public final long Y;
    public final String Z;
    public final List a0;
    public final String b0;
    public final String c0;
    public final HashSet d0 = new HashSet();

    public GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.R = i;
        this.S = str;
        this.T = str2;
        this.U = str3;
        this.V = str4;
        this.W = uri;
        this.X = str5;
        this.Y = j;
        this.Z = str6;
        this.a0 = arrayList;
        this.b0 = str7;
        this.c0 = str8;
    }

    public static GoogleSignInAccount d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        tw1 tw1Var = new tw1(str);
        String strW = tw1Var.w("photoUrl", "");
        Uri uri = !TextUtils.isEmpty(strW) ? Uri.parse(strW) : null;
        long j = Long.parseLong(tw1Var.k("expirationTime"));
        HashSet hashSet = new HashSet();
        rw1 rw1VarH = tw1Var.h("grantedScopes");
        int size = rw1VarH.R.size();
        for (int i = 0; i < size; i++) {
            hashSet.add(new Scope(1, rw1VarH.g(i)));
        }
        String strW2 = tw1Var.w(TranslateLanguage.INDONESIAN, "");
        HashMap map = tw1Var.a;
        String strW3 = map.containsKey("tokenId") ? tw1Var.w("tokenId", "") : null;
        String strW4 = map.containsKey("email") ? tw1Var.w("email", "") : null;
        String strW5 = map.containsKey("displayName") ? tw1Var.w("displayName", "") : null;
        String strW6 = map.containsKey("givenName") ? tw1Var.w("givenName", "") : null;
        String strW7 = map.containsKey("familyName") ? tw1Var.w("familyName", "") : null;
        String strK = tw1Var.k("obfuscatedIdentifier");
        k26.d(strK);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strW2, strW3, strW4, strW5, uri, null, j, strK, new ArrayList(hashSet), strW6, strW7);
        googleSignInAccount.X = map.containsKey("serverAuthCode") ? tw1Var.w("serverAuthCode", "") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.Z.equals(this.Z)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.a0);
        hashSet.addAll(googleSignInAccount.d0);
        HashSet hashSet2 = new HashSet(this.a0);
        hashSet2.addAll(this.d0);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.Z.hashCode() + 527;
        HashSet hashSet = new HashSet(this.a0);
        hashSet.addAll(this.d0);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.l(parcel, 2, this.S);
        a66.l(parcel, 3, this.T);
        a66.l(parcel, 4, this.U);
        a66.l(parcel, 5, this.V);
        a66.k(parcel, 6, this.W, i);
        a66.l(parcel, 7, this.X);
        a66.r(parcel, 8, 8);
        parcel.writeLong(this.Y);
        a66.l(parcel, 9, this.Z);
        a66.o(parcel, 10, this.a0);
        a66.l(parcel, 11, this.b0);
        a66.l(parcel, 12, this.c0);
        a66.q(iP, parcel);
    }
}
