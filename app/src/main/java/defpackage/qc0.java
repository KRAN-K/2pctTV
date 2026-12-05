package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.util.SparseBooleanArray;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qc0 implements y71, x24, pr, qr {
    public static final be2 X = new be2(12);
    public static final sw2 Y = new sw2();
    public final /* synthetic */ int R;
    public Object S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;

    public /* synthetic */ qc0(int i) {
        this.R = i;
    }

    public static void h(int[] iArr, int i, int i2, int i3) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (i4 & 31) | (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5);
                i2++;
            }
            return;
        }
        if (i != -1) {
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = ((i5 >> 10) & 31) | ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5);
            i2++;
        }
    }

    public static int i(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public static uc5 v() {
        sb6 sb6VarM = uc5.M();
        sb6VarM.i(32768L);
        return (uc5) sb6VarM.e();
    }

    public static void z(qc0 qc0Var, nk6 nk6Var) {
        int i = nk6Var.e;
        if (i == 2 && ((pj6) qc0Var.V) != null) {
            qc0Var.B();
        }
        if (i == 2) {
            qc0Var.V = new pj6((gs5) qc0Var.S, (String) qc0Var.U);
        } else {
            qc0Var.V = qc0Var.A();
        }
        pj6 pj6Var = (pj6) qc0Var.V;
        k26.h(pj6Var);
        nk6Var.d = pj6Var.h;
        pj6Var.b.add(nk6Var);
    }

    public pj6 A() {
        if (((pj6) this.V) == null) {
            pj6 pj6Var = new pj6((gs5) this.S, (String) this.U);
            this.V = pj6Var;
            pj6Var.b(1);
        }
        return (pj6) this.V;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void B() {
        long jLongValue;
        int i;
        int i2;
        int i3;
        pj6 pj6Var = (pj6) this.V;
        if (pj6Var != null) {
            Map map = pj6Var.e;
            List<s96> list = pj6Var.d;
            List<ia5> list2 = pj6Var.c;
            List<nk6> list3 = pj6Var.b;
            y50 y50Var = pj6Var.j;
            if (y50Var != null) {
                y50Var.l = null;
                pj6Var.j = null;
            }
            long j = pj6Var.i;
            n46 n46VarM = p46.m();
            n46VarM.c();
            p46.t((p46) n46VarM.S, j);
            String str = pj6Var.l;
            if (str != null) {
                n46VarM.c();
                p46.y((p46) n46VarM.S, str);
            }
            String str2 = pj6Var.m;
            if (str2 != null) {
                n46VarM.c();
                p46.u((p46) n46VarM.S, str2);
            }
            u36 u36VarL = w36.l();
            String str3 = pj6.o;
            u36VarL.c();
            w36.n((w36) u36VarL.S, str3);
            String str4 = pj6Var.g;
            u36VarL.c();
            w36.m((w36) u36VarL.S, str4);
            w36 w36Var = (w36) u36VarL.a();
            n46VarM.c();
            p46.r((p46) n46VarM.S, w36Var);
            fj0 fj0Var = pj6Var.a;
            c56 c56VarL = e56.l();
            Object objZza = fj0Var.zza();
            if (objZza != null) {
                m66 m66VarL = o66.l();
                m66VarL.c();
                o66.m((o66) m66VarL.S, (String) objZza);
                o66 o66Var = (o66) m66VarL.a();
                c56VarL.c();
                e56.m((e56) c56VarL.S, o66Var);
            }
            String str5 = pj6Var.k;
            if (str5 != null) {
                try {
                    String strReplace = str5.replace("-", "");
                    jLongValue = new BigInteger(strReplace.substring(0, Math.min(16, strReplace.length())), 16).longValue();
                } catch (NumberFormatException unused) {
                    pj6.n.d("receiverSessionId %s is not valid for hash", str5);
                    jLongValue = 0;
                }
                c56VarL.c();
                e56.n((e56) c56VarL.S, jLongValue);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (nk6 nk6Var : list3) {
                    nk6Var.getClass();
                    x46 x46VarL = a56.l();
                    int i4 = nk6Var.e;
                    x46VarL.c();
                    a56.p((a56) x46VarL.S, i4);
                    ArrayList arrayList2 = arrayList;
                    int i5 = (int) (nk6Var.b - nk6Var.d);
                    x46VarL.c();
                    a56.m((a56) x46VarL.S, i5);
                    Integer num = nk6Var.a;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        x46VarL.c();
                        a56.n((a56) x46VarL.S, iIntValue);
                    }
                    Boolean bool = nk6Var.c;
                    if (bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        x46VarL.c();
                        a56.o((a56) x46VarL.S, zBooleanValue);
                    }
                    arrayList = arrayList2;
                    arrayList.add((a56) x46VarL.a());
                }
                c56VarL.c();
                e56.o((e56) c56VarL.S, arrayList);
            }
            int i6 = 3;
            if (list2.isEmpty()) {
                i = 1;
                i2 = 2;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (ia5 ia5Var : list2) {
                    ia5Var.getClass();
                    k56 k56VarL = n56.l();
                    int i7 = (int) (ia5Var.b - ia5Var.c);
                    k56VarL.c();
                    n56.m((n56) k56VarL.S, i7);
                    int i8 = ia5Var.a;
                    if (i8 == 1) {
                        i3 = 2;
                    } else if (i8 != 2) {
                        i3 = i8 != 3 ? 1 : 4;
                    } else {
                        i3 = 3;
                    }
                    k56VarL.c();
                    n56.n((n56) k56VarL.S, i3);
                    arrayList3.add((n56) k56VarL.a());
                }
                i = 1;
                i2 = 2;
                c56VarL.c();
                e56.q((e56) c56VarL.S, arrayList3);
            }
            if (!list.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (s96 s96Var : list) {
                    String str6 = s96Var.a;
                    s46 s46VarL = u46.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i = 13;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i9 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i9);
                            int i10 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i10);
                            int i11 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i11);
                            int i12 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i12);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i = 22;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i13 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i13);
                            int i14 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i14);
                            int i15 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i15);
                            int i16 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i16);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i = 15;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i17 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i17);
                            int i18 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i18);
                            int i19 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i19);
                            int i110 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i110);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i = 19;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i111 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i111);
                            int i112 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i112);
                            int i113 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i113);
                            int i114 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i114);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i = 23;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i115 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i115);
                            int i116 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i116);
                            int i117 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i117);
                            int i118 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i118);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i = 9;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i119 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i119);
                            int i1110 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i1110);
                            int i1111 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i1111);
                            int i1112 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i1112);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i = 21;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i1113 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i1113);
                            int i1114 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i1114);
                            int i1115 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i1115);
                            int i1116 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i1116);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i = 10;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i1117 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i1117);
                            int i1118 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i1118);
                            int i1119 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i1119);
                            int i11110 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i11110);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i = 14;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i11111 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i11111);
                            int i11112 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i11112);
                            int i11113 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i11113);
                            int i11114 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i11114);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i = 7;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i11115 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i11115);
                            int i11116 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i11116);
                            int i11117 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i11117);
                            int i11118 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i11118);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i = 20;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i11119 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i11119);
                            int i111110 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i111110);
                            int i111111 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i111111);
                            int i111112 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i111112);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i = i2;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i111113 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i111113);
                            int i111114 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i111114);
                            int i111115 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i111115);
                            int i111116 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i111116);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i = 8;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i111117 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i111117);
                            int i111118 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i111118);
                            int i111119 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i111119);
                            int i1111110 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i1111110);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i = i6;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i1111111 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i1111111);
                            int i1111112 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i1111112);
                            int i1111113 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i1111113);
                            int i1111114 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i1111114);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i = 6;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i1111115 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i1111115);
                            int i1111116 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i1111116);
                            int i1111117 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i1111117);
                            int i1111118 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i1111118);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i = 5;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i1111119 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i1111119);
                            int i11111110 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i11111110);
                            int i11111111 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i11111111);
                            int i11111112 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i11111112);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i = 4;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i11111113 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i11111113);
                            int i11111114 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i11111114);
                            int i11111115 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i11111115);
                            int i11111116 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i11111116);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i = 18;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i11111117 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i11111117);
                            int i11111118 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i11111118);
                            int i11111119 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i11111119);
                            int i111111110 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i111111110);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i = 16;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i111111111 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i111111111);
                            int i111111112 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i111111112);
                            int i111111113 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i111111113);
                            int i111111114 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i111111114);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i = 12;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i111111115 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i111111115);
                            int i111111116 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i111111116);
                            int i111111117 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i111111117);
                            int i111111118 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i111111118);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i = 11;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i111111119 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i111111119);
                            int i1111111110 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i1111111110);
                            int i1111111111 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i1111111111);
                            int i1111111112 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i1111111112);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i = 17;
                            }
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i1111111113 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i1111111113);
                            int i1111111114 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i1111111114);
                            int i1111111115 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i1111111115);
                            int i1111111116 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i1111111116);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                        default:
                            s46VarL.c();
                            u46.q((u46) s46VarL.S, i);
                            int i1111111117 = (int) s96Var.b;
                            s46VarL.c();
                            u46.m((u46) s46VarL.S, i1111111117);
                            int i1111111118 = s96Var.c;
                            s46VarL.c();
                            u46.n((u46) s46VarL.S, i1111111118);
                            int i1111111119 = (int) (s96Var.d - s96Var.f);
                            s46VarL.c();
                            u46.o((u46) s46VarL.S, i1111111119);
                            int i11111111110 = (int) (s96Var.e - s96Var.f);
                            s46VarL.c();
                            u46.p((u46) s46VarL.S, i11111111110);
                            arrayList4.add((u46) s46VarL.a());
                            i = 1;
                            i6 = 3;
                            break;
                    }
                }
                c56VarL.c();
                e56.p((e56) c56VarL.S, arrayList4);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                for (jb5 jb5Var : map.values()) {
                    jb5Var.getClass();
                    g56 g56VarL = i56.l();
                    int i20 = jb5Var.e;
                    g56VarL.c();
                    i56.p((i56) g56VarL.S, i20);
                    int i21 = jb5Var.d.get();
                    g56VarL.c();
                    i56.m((i56) g56VarL.S, i21);
                    int i22 = (int) (jb5Var.a - jb5Var.c);
                    g56VarL.c();
                    i56.n((i56) g56VarL.S, i22);
                    int i23 = (int) (jb5Var.b - jb5Var.c);
                    g56VarL.c();
                    i56.o((i56) g56VarL.S, i23);
                    arrayList5.add((i56) g56VarL.a());
                }
                c56VarL.c();
                e56.r((e56) c56VarL.S, arrayList5);
            }
            e56 e56Var = (e56) c56VarL.a();
            n46VarM.c();
            p46.q((p46) n46VarM.S, e56Var);
            pj6Var.f.a((p46) n46VarM.a(), 233);
            this.V = null;
        }
    }

    public void a(u22 u22Var, List list, kj4 kj4Var) {
        d32 d32Var;
        j21 j21Var = j21.R;
        synchronized (this.S) {
            try {
                boolean z = true;
                n26.b(!list.isEmpty());
                this.W = kj4Var;
                synchronized (u22Var.R) {
                    d32Var = u22Var.S;
                }
                v22 v22VarF = f(d32Var);
                if (v22VarF == null) {
                    return;
                }
                Set set = (Set) ((HashMap) this.U).get(v22VarF);
                kj4 kj4Var2 = (kj4) this.W;
                if (kj4Var2 == null || kj4Var2.S != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        u22 u22Var2 = (u22) ((HashMap) this.T).get((bm) it.next());
                        u22Var2.getClass();
                        if (!u22Var2.equals(u22Var) && !u22Var2.b().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    synchronized (u22Var.T.b0) {
                    }
                    r30 r30Var = u22Var.T;
                    synchronized (r30Var.b0) {
                        r30Var.Z = j21Var;
                    }
                    synchronized (u22Var.R) {
                        u22Var.T.b(list);
                    }
                    if (d32Var.e().d.compareTo(r22.U) < 0) {
                        z = false;
                    }
                    if (z) {
                        n(d32Var);
                    }
                } catch (p30 e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public lm b() {
        String strP = ((zs0) this.S) == null ? " surface" : "";
        if (((List) this.T) == null) {
            strP = strP.concat(" sharedSurfaces");
        }
        if (((Integer) this.U) == null) {
            strP = t00.p(strP, " mirrorMode");
        }
        if (((Integer) this.V) == null) {
            strP = t00.p(strP, " surfaceGroupId");
        }
        if (((e01) this.W) == null) {
            strP = t00.p(strP, " dynamicRange");
        }
        if (strP.isEmpty()) {
            return new lm((zs0) this.S, (List) this.T, ((Integer) this.U).intValue(), ((Integer) this.V).intValue(), (e01) this.W);
        }
        throw new IllegalStateException("Missing required properties:".concat(strP));
    }

    public nm c() {
        String strP = ((Size) this.S) == null ? " resolution" : "";
        if (((e01) this.T) == null) {
            strP = strP.concat(" dynamicRange");
        }
        if (((Range) this.U) == null) {
            strP = t00.p(strP, " expectedFrameRateRange");
        }
        if (((Boolean) this.W) == null) {
            strP = t00.p(strP, " zslDisabled");
        }
        if (strP.isEmpty()) {
            return new nm((Size) this.S, (e01) this.T, (Range) this.U, (gg0) this.V, ((Boolean) this.W).booleanValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strP));
    }

    public void d(x20 x20Var, x20 x20Var2, k54 k54Var, k54 k54Var2, Map.Entry entry) {
        k54 k54Var3 = (k54) entry.getValue();
        qm qmVar = new qm(k54Var.g.a, ((sl) entry.getKey()).a.d, k54Var.c ? x20Var : null, ((sl) entry.getKey()).a.f, ((sl) entry.getKey()).a.g);
        qm qmVar2 = new qm(k54Var2.g.a, ((sl) entry.getKey()).b.d, k54Var2.c ? x20Var2 : null, ((sl) entry.getKey()).b.f, ((sl) entry.getKey()).b.g);
        int i = ((sl) entry.getKey()).a.c;
        k54Var3.getClass();
        a96.a();
        k54Var3.a();
        n26.f("Consumer can only be linked once.", !k54Var3.j);
        k54Var3.j = true;
        j54 j54Var = k54Var3.l;
        s70 s70VarH = di5.h(j54Var.c(), new i54(k54Var3, j54Var, i, qmVar, qmVar2), a66.d());
        s70VarH.a(new lg1(s70VarH, new t65(this, k54Var3, 7), 0), a66.d());
    }

    public u22 e(d32 d32Var, r30 r30Var) {
        synchronized (this.S) {
            try {
                n26.a("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", ((HashMap) this.T).get(new bm(d32Var, r30Var.V)) == null);
                u22 u22Var = new u22(d32Var, r30Var);
                if (((ArrayList) r30Var.w()).isEmpty()) {
                    u22Var.h();
                }
                if (d32Var.e().d == r22.R) {
                    return u22Var;
                }
                k(u22Var);
                return u22Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public v22 f(d32 d32Var) {
        synchronized (this.S) {
            try {
                for (v22 v22Var : ((HashMap) this.U).keySet()) {
                    if (d32Var.equals(v22Var.S)) {
                        return v22Var;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean g(d32 d32Var) {
        synchronized (this.S) {
            try {
                v22 v22VarF = f(d32Var);
                if (v22VarF == null) {
                    return false;
                }
                Iterator it = ((Set) ((HashMap) this.U).get(v22VarF)).iterator();
                while (it.hasNext()) {
                    u22 u22Var = (u22) ((HashMap) this.T).get((bm) it.next());
                    u22Var.getClass();
                    if (!u22Var.b().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fd3
    public Object get() {
        return new zr0((Executor) ((fd3) this.S).get(), (al2) ((fd3) this.T).get(), (ah2) ((l65) this.U).get(), (p51) ((fd3) this.V).get(), (a74) ((fd3) this.W).get());
    }

    @Override // defpackage.x24
    public int j(long j) {
        long[] jArr = (long[]) this.T;
        int iB = lw4.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public void k(u22 u22Var) {
        d32 d32Var;
        synchronized (this.S) {
            try {
                synchronized (u22Var.R) {
                    d32Var = u22Var.S;
                }
                r30 r30Var = u22Var.T;
                bm bmVar = new bm(d32Var, r30.t(r30Var.h0, r30Var.i0));
                v22 v22VarF = f(d32Var);
                Set hashSet = v22VarF != null ? (Set) ((HashMap) this.U).get(v22VarF) : new HashSet();
                hashSet.add(bmVar);
                ((HashMap) this.T).put(bmVar, u22Var);
                if (v22VarF == null) {
                    v22 v22Var = new v22(d32Var, this);
                    ((HashMap) this.U).put(v22Var, hashSet);
                    d32Var.e().a(v22Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(Object obj, String str) {
        xv1.f(str, "key");
        ((LinkedHashMap) this.S).put(str, obj);
        do2 do2Var = (do2) ((LinkedHashMap) this.U).get(str);
        if (do2Var != null) {
            ((e04) do2Var).b(obj);
        }
        do2 do2Var2 = (do2) ((LinkedHashMap) this.V).get(str);
        if (do2Var2 != null) {
            ((e04) do2Var2).b(obj);
        }
    }

    @Override // defpackage.x24
    public long m(int i) {
        return ((long[]) this.T)[i];
    }

    public void n(d32 d32Var) {
        synchronized (this.S) {
            try {
                if (g(d32Var)) {
                    if (((ArrayDeque) this.V).isEmpty()) {
                        ((ArrayDeque) this.V).push(d32Var);
                    } else {
                        kj4 kj4Var = (kj4) this.W;
                        if (kj4Var == null || kj4Var.S != 2) {
                            d32 d32Var2 = (d32) ((ArrayDeque) this.V).peek();
                            if (!d32Var.equals(d32Var2)) {
                                r(d32Var2);
                                ((ArrayDeque) this.V).remove(d32Var);
                                ((ArrayDeque) this.V).push(d32Var);
                            }
                        }
                    }
                    t(d32Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(d32 d32Var) {
        synchronized (this.S) {
            try {
                ((ArrayDeque) this.V).remove(d32Var);
                r(d32Var);
                if (!((ArrayDeque) this.V).isEmpty()) {
                    t((d32) ((ArrayDeque) this.V).peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pr
    public void onConnected(Bundle bundle) {
        tu5 tu5Var;
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) this.V;
        HandlerThread handlerThread = (HandlerThread) this.W;
        try {
            tu5Var = (tu5) ((mu5) this.S).getService();
        } catch (DeadObjectException | IllegalStateException unused) {
            tu5Var = null;
        }
        if (tu5Var != null) {
            try {
                try {
                    String str = (String) this.T;
                    String str2 = (String) this.U;
                    Parcel parcelA0 = tu5Var.A0();
                    int i = nq5.a;
                    parcelA0.writeInt(1);
                    int iP = a66.p(20293, parcelA0);
                    a66.r(parcelA0, 1, 4);
                    parcelA0.writeInt(1);
                    a66.l(parcelA0, 2, str);
                    a66.l(parcelA0, 3, str2);
                    a66.q(iP, parcelA0);
                    Parcel parcelE0 = tu5Var.E0(1, parcelA0);
                    qu5 qu5VarCreateFromParcel = parcelE0.readInt() == 0 ? null : qu5.CREATOR.createFromParcel(parcelE0);
                    parcelE0.recycle();
                    if (qu5VarCreateFromParcel.S == null) {
                        try {
                            qu5VarCreateFromParcel.S = uc5.c0(qu5VarCreateFromParcel.T, bb5.a());
                            qu5VarCreateFromParcel.T = null;
                        } catch (NullPointerException | tb5 e) {
                            throw new IllegalStateException(e);
                        }
                    }
                    qu5VarCreateFromParcel.zzb();
                    linkedBlockingQueue.put(qu5VarCreateFromParcel.S);
                } catch (Throwable unused2) {
                    linkedBlockingQueue.put(v());
                }
            } catch (InterruptedException unused3) {
            } finally {
                w();
                handlerThread.quit();
            }
        }
    }

    @Override // defpackage.qr
    public void onConnectionFailed(yg0 yg0Var) {
        try {
            ((LinkedBlockingQueue) this.V).put(v());
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.pr
    public void onConnectionSuspended(int i) {
        try {
            ((LinkedBlockingQueue) this.V).put(v());
        } catch (InterruptedException unused) {
        }
    }

    public boolean p(float[] fArr) {
        sw2[] sw2VarArr = (sw2[]) this.V;
        if (sw2VarArr != null && sw2VarArr.length > 0) {
            for (sw2 sw2Var : sw2VarArr) {
                sw2Var.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.x24
    public List q(long j) {
        el4 el4Var = (el4) this.S;
        Map map = (Map) this.U;
        HashMap map2 = (HashMap) this.V;
        HashMap map3 = (HashMap) this.W;
        ArrayList arrayList = new ArrayList();
        el4Var.g(j, el4Var.h, arrayList);
        TreeMap treeMap = new TreeMap();
        el4Var.i(j, false, el4Var.h, treeMap);
        el4Var.h(j, map, map2, el4Var.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                gl4 gl4Var = (gl4) map2.get(pair.first);
                gl4Var.getClass();
                arrayList2.add(new fl0(null, null, null, bitmapDecodeByteArray, gl4Var.c, 0, gl4Var.e, gl4Var.b, 0, Integer.MIN_VALUE, -3.4028235E38f, gl4Var.f, gl4Var.g, false, -16777216, gl4Var.j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            gl4 gl4Var2 = (gl4) map2.get(entry.getKey());
            gl4Var2.getClass();
            el0 el0Var = (el0) entry.getValue();
            CharSequence charSequence = el0Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (jt0 jt0Var : (jt0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), jt0.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(jt0Var), spannableStringBuilder.getSpanEnd(jt0Var), (CharSequence) "");
            }
            for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i6 = 0; i6 < spannableStringBuilder.length() - 1; i6++) {
                if (spannableStringBuilder.charAt(i6) == '\n') {
                    int i7 = i6 + 1;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        spannableStringBuilder.delete(i7, i6 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
                if (spannableStringBuilder.charAt(i8) == ' ') {
                    int i9 = i8 + 1;
                    if (spannableStringBuilder.charAt(i9) == '\n') {
                        spannableStringBuilder.delete(i8, i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = gl4Var2.c;
            int i10 = gl4Var2.d;
            el0Var.e = f;
            el0Var.f = i10;
            el0Var.g = gl4Var2.e;
            el0Var.h = gl4Var2.b;
            el0Var.l = gl4Var2.f;
            float f2 = gl4Var2.i;
            int i11 = gl4Var2.h;
            el0Var.k = f2;
            el0Var.j = i11;
            el0Var.p = gl4Var2.j;
            arrayList2.add(el0Var.a());
        }
        return arrayList2;
    }

    public void r(d32 d32Var) {
        synchronized (this.S) {
            try {
                v22 v22VarF = f(d32Var);
                if (v22VarF == null) {
                    return;
                }
                Iterator it = ((Set) ((HashMap) this.U).get(v22VarF)).iterator();
                while (it.hasNext()) {
                    u22 u22Var = (u22) ((HashMap) this.T).get((bm) it.next());
                    u22Var.getClass();
                    u22Var.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s() {
        d32 d32Var;
        synchronized (this.S) {
            Iterator it = ((HashMap) this.T).keySet().iterator();
            while (it.hasNext()) {
                u22 u22Var = (u22) ((HashMap) this.T).get((bm) it.next());
                synchronized (u22Var.R) {
                    r30 r30Var = u22Var.T;
                    r30Var.z((ArrayList) r30Var.w());
                }
                synchronized (u22Var.R) {
                    d32Var = u22Var.S;
                }
                o(d32Var);
            }
        }
    }

    public void t(d32 d32Var) {
        synchronized (this.S) {
            try {
                Iterator it = ((Set) ((HashMap) this.U).get(f(d32Var))).iterator();
                while (it.hasNext()) {
                    u22 u22Var = (u22) ((HashMap) this.T).get((bm) it.next());
                    u22Var.getClass();
                    if (!u22Var.b().isEmpty()) {
                        u22Var.o();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.R) {
            case 8:
                List list = (List) this.V;
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.S) + ", mProviderPackage: " + ((String) this.T) + ", mQuery: " + ((String) this.U) + ", mCertificates:");
                for (int i = 0; i < list.size(); i++) {
                    sb.append(" [");
                    List list2 = (List) list.get(i);
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.x24
    public int u() {
        return ((long[]) this.T).length;
    }

    public void w() {
        mu5 mu5Var = (mu5) this.S;
        if (mu5Var != null) {
            if (mu5Var.isConnected() || mu5Var.isConnecting()) {
                mu5Var.disconnect();
            }
        }
    }

    public void x(Uri uri) {
        int i;
        Context context = (Context) this.S;
        if (uri == null) {
            y();
            return;
        }
        if (uri.equals((Uri) this.U)) {
            return;
        }
        y();
        this.U = uri;
        qs1 qs1Var = (qs1) this.T;
        int i2 = qs1Var.S;
        if (i2 == 0 || (i = qs1Var.T) == 0) {
            this.V = new up5(context, 0, 0, this);
        } else {
            this.V = new up5(context, i2, i, this);
        }
        up5 up5Var = (up5) this.V;
        k26.h(up5Var);
        Uri uri2 = (Uri) this.U;
        k26.h(uri2);
        up5Var.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public void y() {
        up5 up5Var = (up5) this.V;
        if (up5Var != null) {
            up5Var.cancel(true);
            this.V = null;
        }
        this.U = null;
    }

    public /* synthetic */ qc0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = obj4;
        this.W = obj5;
    }

    public qc0(gs5 gs5Var, sc5 sc5Var, String str) {
        this.R = 14;
        this.S = gs5Var;
        this.T = sc5Var;
        this.U = str;
        this.W = new f34(this, 18);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qc0(Context context) {
        this(context, new qs1(-1, 0, 0));
        this.R = 12;
    }

    public qc0(Context context, String str, String str2) {
        this.R = 13;
        this.T = str;
        this.U = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.W = handlerThread;
        handlerThread.start();
        mu5 mu5Var = new mu5(context, handlerThread.getLooper(), this, this);
        this.S = mu5Var;
        this.V = new LinkedBlockingQueue();
        mu5Var.checkAvailabilityAndConnect();
    }

    public qc0(Context context, qs1 qs1Var) {
        this.R = 12;
        this.S = context;
        this.T = qs1Var;
        y();
    }

    public qc0(Map map) {
        this.R = 10;
        xv1.f(map, "initialState");
        this.S = q82.n(map);
        this.T = new LinkedHashMap();
        this.U = new LinkedHashMap();
        this.V = new LinkedHashMap();
        this.W = new md1(this, 1);
    }

    public qc0(el4 el4Var, HashMap map, HashMap map2, HashMap map3) {
        this.R = 11;
        this.S = el4Var;
        this.V = map2;
        this.W = map3;
        this.U = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        el4Var.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.T = jArr;
    }

    public qc0(String str, String str2, String str3, List list) {
        this.R = 8;
        str.getClass();
        this.S = str;
        str2.getClass();
        this.T = str2;
        this.U = str3;
        list.getClass();
        this.V = list;
        this.W = str + "-" + str2 + "-" + str3;
    }

    public qc0() {
        this.R = 9;
        this.S = new Object();
        this.T = new HashMap();
        this.U = new HashMap();
        this.V = new ArrayDeque();
    }

    public qc0(int[] iArr, int i, sw2[] sw2VarArr) {
        pc0 pc0Var;
        this.R = 0;
        this.W = new float[3];
        this.V = sw2VarArr;
        int[] iArr2 = new int[32768];
        this.T = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            int i4 = i(Color.blue(i3), 8, 5) | (i(Color.red(i3), 8, 5) << 10) | (i(Color.green(i3), 8, 5) << 5);
            iArr[i2] = i4;
            iArr2[i4] = iArr2[i4] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int iRgb = Color.rgb(i((i6 >> 10) & 31, 5, 8), i((i6 >> 5) & 31, 5, 8), i(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.W;
                ThreadLocal threadLocal = ed0.a;
                ed0.a(Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb), fArr);
                if (p(fArr)) {
                    iArr2[i6] = 0;
                }
            }
            if (iArr2[i6] > 0) {
                i5++;
            }
        }
        int[] iArr3 = new int[i5];
        this.S = iArr3;
        int i7 = 0;
        for (int i8 = 0; i8 < 32768; i8++) {
            if (iArr2[i8] > 0) {
                iArr3[i7] = i8;
                i7++;
            }
        }
        if (i5 <= i) {
            this.U = new ArrayList();
            for (int i9 = 0; i9 < i5; i9++) {
                int i10 = iArr3[i9];
                ((ArrayList) this.U).add(new tw2(Color.rgb(i((i10 >> 10) & 31, 5, 8), i((i10 >> 5) & 31, 5, 8), i(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue<pc0> priorityQueue = new PriorityQueue(i, X);
        priorityQueue.offer(new pc0(this, 0, ((int[]) this.S).length - 1));
        while (priorityQueue.size() < i && (pc0Var = (pc0) priorityQueue.poll()) != null) {
            int i11 = pc0Var.b;
            int iMin = pc0Var.a;
            if ((i11 + 1) - iMin <= 1) {
                break;
            }
            qc0 qc0Var = pc0Var.j;
            if ((i11 + 1) - iMin > 1) {
                int i12 = pc0Var.e - pc0Var.d;
                int i13 = pc0Var.g - pc0Var.f;
                int i14 = pc0Var.i - pc0Var.h;
                int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
                int[] iArr4 = (int[]) qc0Var.S;
                int[] iArr5 = (int[]) qc0Var.T;
                h(iArr4, i15, iMin, i11);
                Arrays.sort(iArr4, iMin, pc0Var.b + 1);
                h(iArr4, i15, iMin, pc0Var.b);
                int i16 = pc0Var.c / 2;
                int i17 = 0;
                int i18 = iMin;
                while (true) {
                    int i19 = pc0Var.b;
                    if (i18 > i19) {
                        break;
                    }
                    i17 += iArr5[iArr4[i18]];
                    if (i17 >= i16) {
                        iMin = Math.min(i19 - 1, i18);
                        break;
                    }
                    i18++;
                }
                pc0 pc0Var2 = new pc0(qc0Var, iMin + 1, pc0Var.b);
                pc0Var.b = iMin;
                pc0Var.a();
                priorityQueue.offer(pc0Var2);
                priorityQueue.offer(pc0Var);
            } else {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (pc0 pc0Var3 : priorityQueue) {
            qc0 qc0Var2 = pc0Var3.j;
            int[] iArr6 = (int[]) qc0Var2.S;
            int[] iArr7 = (int[]) qc0Var2.T;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = pc0Var3.a; i24 <= pc0Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            tw2 tw2Var = new tw2(Color.rgb(i(Math.round(i20 / f), 5, 8), i(Math.round(i22 / f), 5, 8), i(Math.round(i23 / f), 5, 8)), i21);
            if (!p(tw2Var.b())) {
                arrayList.add(tw2Var);
            }
        }
        this.U = arrayList;
    }

    public qc0(x20 x20Var, x20 x20Var2, oz0 oz0Var) {
        this.R = 7;
        this.T = x20Var;
        this.U = x20Var2;
        this.S = oz0Var;
    }

    public qc0(ArrayList arrayList, List list) {
        this.R = 1;
        this.S = list;
        this.T = arrayList;
        this.V = new SparseBooleanArray();
        this.U = new tg();
        int size = list.size();
        int i = Integer.MIN_VALUE;
        tw2 tw2Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            tw2 tw2Var2 = (tw2) list.get(i2);
            int i3 = tw2Var2.e;
            if (i3 > i) {
                tw2Var = tw2Var2;
                i = i3;
            }
        }
        this.W = tw2Var;
    }
}
