package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.google.android.gms.common.util.DynamiteApi;
import defpackage.ba5;
import defpackage.ft2;
import defpackage.ki5;
import defpackage.si5;
import defpackage.yk5;
import defpackage.zq1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class FlagProviderImpl extends yk5 {
    public boolean e;
    public SharedPreferences f;

    public FlagProviderImpl() {
        attachInterface(this, "com.google.android.gms.flags.IFlagProvider");
        this.e = false;
    }

    @Override // defpackage.kn5
    public boolean getBooleanFlagValue(String str, boolean z, int i) {
        if (!this.e) {
            return z;
        }
        SharedPreferences sharedPreferences = this.f;
        Boolean boolValueOf = Boolean.valueOf(z);
        try {
            boolValueOf = (Boolean) ki5.d(new ba5(sharedPreferences, str, boolValueOf, 0));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return boolValueOf.booleanValue();
    }

    @Override // defpackage.kn5
    public int getIntFlagValue(String str, int i, int i2) {
        if (!this.e) {
            return i;
        }
        SharedPreferences sharedPreferences = this.f;
        Integer numValueOf = Integer.valueOf(i);
        try {
            numValueOf = (Integer) ki5.d(new ba5(sharedPreferences, str, numValueOf, 1));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return numValueOf.intValue();
    }

    @Override // defpackage.kn5
    public long getLongFlagValue(String str, long j, int i) {
        if (!this.e) {
            return j;
        }
        SharedPreferences sharedPreferences = this.f;
        Long lValueOf = Long.valueOf(j);
        try {
            lValueOf = (Long) ki5.d(new ba5(sharedPreferences, str, lValueOf, 2));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return lValueOf.longValue();
    }

    @Override // defpackage.kn5
    public String getStringFlagValue(String str, String str2, int i) {
        if (this.e) {
            try {
                return (String) ki5.d(new ba5(this.f, str, str2, 3));
            } catch (Exception e) {
                String strValueOf = String.valueOf(e.getMessage());
                if (strValueOf.length() != 0) {
                    "Flag value not available, returning default: ".concat(strValueOf);
                }
            }
        }
        return str2;
    }

    @Override // defpackage.kn5
    public void init(zq1 zq1Var) {
        Context context = (Context) ft2.C0(zq1Var);
        if (this.e) {
            return;
        }
        try {
            this.f = si5.d(context.createPackageContext("com.google.android.gms", 0));
            this.e = true;
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            if (strValueOf.length() != 0) {
                "Could not retrieve sdk flags, continuing with defaults: ".concat(strValueOf);
            }
        }
    }
}
