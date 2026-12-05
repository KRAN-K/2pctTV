package com.streamflixreborn.streamflix.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import defpackage.a86;
import defpackage.at0;
import defpackage.bd2;
import defpackage.bt0;
import defpackage.df1;
import defpackage.dm3;
import defpackage.h21;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jb1;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kk0;
import defpackage.lj4;
import defpackage.mc1;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.s66;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;
import defpackage.vk0;
import defpackage.xf1;
import defpackage.xv1;
import defpackage.z12;
import defpackage.zc2;
import java.io.File;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ExtensionsKt {

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.ExtensionsKt$asyncOrNull$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.ExtensionsKt$asyncOrNull$1", f = "Extensions.kt", l = {244}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends v54 implements rf1 {
        final /* synthetic */ rf1 $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(rf1 rf1Var, qj0<? super AnonymousClass1> qj0Var) {
            super(2, qj0Var);
            this.$block = rf1Var;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, qj0Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super T> qj0Var) {
            return ((AnonymousClass1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            tk0 tk0Var = tk0.R;
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                rf1 rf1Var = this.$block;
                this.label = 1;
                Object objInvoke = rf1Var.invoke(sk0Var, this);
                return objInvoke == tk0Var ? tk0Var : objInvoke;
            } catch (Exception e) {
                Log.e("Extensions", "asyncOrNull: ", e);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.ExtensionsKt$retry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.ExtensionsKt", f = "Extensions.kt", l = {277}, m = "retry")
    public static final class C04731<T> extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04731(qj0<? super C04731> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExtensionsKt.retry(0, null, this);
        }
    }

    public static final <T> at0 asyncOrNull(sk0 sk0Var, kk0 kk0Var, vk0 vk0Var, rf1 rf1Var) {
        xv1.f(sk0Var, "<this>");
        xv1.f(kk0Var, "context");
        xv1.f(vk0Var, "start");
        xv1.f(rf1Var, "block");
        rf1 anonymousClass1 = new AnonymousClass1(rf1Var, null);
        kk0 kk0VarB = a86.b(sk0Var, kk0Var);
        bt0 z12Var = vk0Var == vk0.S ? new z12(kk0VarB, anonymousClass1) : new bt0(kk0VarB, true);
        z12Var.e0(vk0Var, z12Var, anonymousClass1);
        return z12Var;
    }

    public static /* synthetic */ at0 asyncOrNull$default(sk0 sk0Var, kk0 kk0Var, vk0 vk0Var, rf1 rf1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            kk0Var = h21.R;
        }
        if ((i & 2) != 0) {
            vk0Var = vk0.R;
        }
        return asyncOrNull(sk0Var, kk0Var, vk0Var, rf1Var);
    }

    public static final <T1, T2, T3, T4, T5, T6, R> jb1 combine(jb1 jb1Var, jb1 jb1Var2, jb1 jb1Var3, jb1 jb1Var4, jb1 jb1Var5, jb1 jb1Var6, xf1 xf1Var) {
        xv1.f(jb1Var, "flow");
        xv1.f(jb1Var2, "flow2");
        xv1.f(jb1Var3, "flow3");
        xv1.f(jb1Var4, "flow4");
        xv1.f(jb1Var5, "flow5");
        xv1.f(jb1Var6, "flow6");
        xv1.f(xf1Var, "transform");
        return new ExtensionsKt$combine$$inlined$combine$1(new jb1[]{jb1Var, jb1Var2, jb1Var3, jb1Var4, jb1Var5, jb1Var6}, xf1Var);
    }

    public static final int dp(int i, Context context) {
        xv1.f(context, "context");
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static final <K, V> Map<K, V> filterNotNullValues(Map<K, ? extends V> map) {
        xv1.f(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final <T> T findClosest(List<? extends T> list, float f, df1 df1Var) {
        xv1.f(list, "<this>");
        xv1.f(df1Var, "selector");
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        float fAbs = Math.abs(f - ((Number) df1Var.invoke(next)).floatValue());
        do {
            T next2 = it.next();
            float fAbs2 = Math.abs(f - ((Number) df1Var.invoke(next2)).floatValue());
            if (Float.compare(fAbs, fAbs2) > 0) {
                next = next2;
                fAbs = fAbs2;
            }
        } while (it.hasNext());
        return next;
    }

    public static final String format(Calendar calendar, String str) {
        xv1.f(calendar, "<this>");
        xv1.f(str, "pattern");
        try {
            return new SimpleDateFormat(str, Locale.ENGLISH).format(calendar.getTime());
        } catch (Exception unused) {
            return null;
        }
    }

    public static final int getAlpha(int i) {
        return Color.alpha(i);
    }

    private static final String getContentFileName(ContentResolver contentResolver, Uri uri) {
        Object objA;
        try {
            Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    cursorQuery.moveToFirst();
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    Integer numValueOf = Integer.valueOf(columnIndex);
                    if (columnIndex == -1) {
                        numValueOf = null;
                    }
                    objA = numValueOf != null ? cursorQuery.getString(numValueOf.intValue()) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s66.a(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                objA = null;
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        return (String) (objA instanceof dm3 ? null : objA);
    }

    private static final Bundle getExtras(zc2 zc2Var) throws NoSuchFieldException {
        Field declaredField = zc2Var.getClass().getDeclaredField("extras");
        declaredField.setAccessible(true);
        return (Bundle) declaredField.get(zc2Var);
    }

    public static final String getFileName(Uri uri, Context context) {
        xv1.f(uri, "<this>");
        xv1.f(context, "context");
        String scheme = uri.getScheme();
        if (scheme != null && scheme.hashCode() == 951530617 && scheme.equals("content")) {
            ContentResolver contentResolver = context.getContentResolver();
            xv1.e(contentResolver, "getContentResolver(...)");
            return getContentFileName(contentResolver, uri);
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path).getName();
        }
        return null;
    }

    public static final String getMediaServerId(bd2 bd2Var) {
        xv1.f(bd2Var, "<this>");
        Bundle bundle = bd2Var.I;
        if (bundle != null) {
            return bundle.getString("mediaServerId");
        }
        return null;
    }

    public static final List<MediaServer> getMediaServers(bd2 bd2Var) {
        Parcelable[] parcelableArray;
        xv1.f(bd2Var, "<this>");
        Bundle bundle = bd2Var.I;
        if (bundle == null || (parcelableArray = bundle.getParcelableArray("mediaServers")) == null) {
            return j21.R;
        }
        ArrayList arrayList = new ArrayList(parcelableArray.length);
        for (Parcelable parcelable : parcelableArray) {
            xv1.d(parcelable, "null cannot be cast to non-null type com.streamflixreborn.streamflix.utils.MediaServer");
            arrayList.add((MediaServer) parcelable);
        }
        return arrayList;
    }

    public static final int getRgb(int i) {
        return Color.rgb(Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final List<mc1> getTrackFormats(lj4 lj4Var) {
        xv1.f(lj4Var, "<this>");
        ArrayList arrayList = new ArrayList();
        int i = lj4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (lj4Var.c(i2)) {
                mc1 mc1VarA = lj4Var.a(i2);
                xv1.e(mc1VarA, "getTrackFormat(...)");
                arrayList.add(mc1VarA);
            }
        }
        return arrayList;
    }

    public static final void hideKeyboard(Context context, View view) {
        xv1.f(context, "<this>");
        xv1.f(view, "view");
        Object systemService = context.getSystemService("input_method");
        xv1.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static final <T extends ViewGroup.LayoutParams> void layoutParams(View view, df1 df1Var) {
        xv1.f(view, "<this>");
        xv1.f(df1Var, "block");
        view.getLayoutParams();
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static final <T> List<T> map(Cursor cursor, df1 df1Var) {
        xv1.f(cursor, "<this>");
        xv1.f(df1Var, "transform");
        ArrayList arrayList = new ArrayList();
        while (!cursor.isClosed() && cursor.moveToNext()) {
            arrayList.add(df1Var.invoke(cursor));
        }
        cursor.close();
        return ic0.w0(arrayList);
    }

    public static final void margin(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        xv1.f(view, "<this>");
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (num != null) {
                marginLayoutParams.leftMargin = num.intValue();
            }
            if (num2 != null) {
                marginLayoutParams.topMargin = num2.intValue();
            }
            if (num3 != null) {
                marginLayoutParams.rightMargin = num3.intValue();
            }
            if (num4 != null) {
                marginLayoutParams.bottomMargin = num4.intValue();
            }
        }
    }

    public static /* synthetic */ void margin$default(View view, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        if ((i & 8) != 0) {
            num4 = null;
        }
        margin(view, num, num2, num3, num4);
    }

    public static final <T extends Enum<T>> T next(T t) {
        xv1.f(t, "<this>");
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static final <K, V> Map<K, V> plus(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2) {
        xv1.f(map, "<this>");
        xv1.f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:23|37|24|(1:26)(1:27)) */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        r2 = r8;
        r8 = r2;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0076 -> B:30:0x0079). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object retry(int r6, defpackage.rf1 r7, defpackage.qj0<? super T> r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof com.streamflixreborn.streamflix.utils.ExtensionsKt.C04731
            if (r0 == 0) goto L13
            r0 = r8
            com.streamflixreborn.streamflix.utils.ExtensionsKt$retry$1 r0 = (com.streamflixreborn.streamflix.utils.ExtensionsKt.C04731) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.streamflixreborn.streamflix.utils.ExtensionsKt$retry$1 r0 = new com.streamflixreborn.streamflix.utils.ExtensionsKt$retry$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r6 = r0.L$2
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$1
            yh3 r7 = (defpackage.yh3) r7
            java.lang.Object r2 = r0.L$0
            rf1 r2 = (defpackage.rf1) r2
            defpackage.o56.d(r8)     // Catch: java.lang.Throwable -> L33
            return r8
        L33:
            r8 = move-exception
            goto L79
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            defpackage.o56.d(r8)
            if (r6 <= 0) goto L85
            yh3 r8 = new yh3
            r8.<init>()
            mv1 r2 = new mv1
            r2.<init>(r3, r6, r3)
            java.util.Iterator r6 = r2.iterator()
            r5 = r8
            r8 = r7
            r7 = r5
        L53:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L7d
            r2 = r6
            lv1 r2 = (defpackage.lv1) r2
            int r2 = r2.nextInt()
            java.lang.Integer r4 = new java.lang.Integer     // Catch: java.lang.Throwable -> L75
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L75
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L75
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L75
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L75
            r0.label = r3     // Catch: java.lang.Throwable -> L75
            java.lang.Object r6 = r8.invoke(r4, r0)     // Catch: java.lang.Throwable -> L75
            if (r6 != r1) goto L74
            return r1
        L74:
            return r6
        L75:
            r2 = move-exception
            r5 = r2
            r2 = r8
            r8 = r5
        L79:
            r7.R = r8
            r8 = r2
            goto L53
        L7d:
            java.lang.Object r6 = r7.R
            defpackage.xv1.c(r6)
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            throw r6
        L85:
            java.lang.String r7 = "Expected positive amount of retries, but had "
            java.lang.String r6 = defpackage.cd2.l(r6, r7)
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.utils.ExtensionsKt.retry(int, rf1, qj0):java.lang.Object");
    }

    public static final <T> List<T> safeSubList(List<? extends T> list, int i, int i2) {
        xv1.f(list, "<this>");
        if (i > i2) {
            return j21.R;
        }
        if (i < 0) {
            i = 0;
        }
        int iMax = Math.max(Math.min(i, list.size()), 0);
        int size = list.size();
        if (i2 > size) {
            i2 = size;
        }
        return list.subList(iMax, Math.max(Math.min(i2, list.size()), 0));
    }

    public static final int setAlpha(int i, int i2) {
        return Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final zc2 setMediaServerId(zc2 zc2Var, String str) throws NoSuchFieldException {
        xv1.f(zc2Var, "<this>");
        xv1.f(str, "mediaServerId");
        Bundle extras = getExtras(zc2Var);
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("mediaServerId", str);
        zc2Var.H = extras;
        return zc2Var;
    }

    public static final zc2 setMediaServers(zc2 zc2Var, List<MediaServer> list) throws NoSuchFieldException {
        xv1.f(zc2Var, "<this>");
        xv1.f(list, "mediaServers");
        Bundle extras = getExtras(zc2Var);
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putParcelableArray("mediaServers", (Parcelable[]) list.toArray(new MediaServer[0]));
        zc2Var.H = extras;
        return zc2Var;
    }

    public static final int setRgb(int i, int i2) {
        return Color.argb(Color.alpha(i), Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    public static final Calendar toCalendar(String str) {
        xv1.f(str, "<this>");
        Locale locale = Locale.ENGLISH;
        for (SimpleDateFormat simpleDateFormat : jc0.v(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", locale), new SimpleDateFormat("yyyy-MM-dd'T'HH:mm'Z'", locale), new SimpleDateFormat("yyyy-MM-dd", locale), new SimpleDateFormat("d MMMM yyyy ('USA')", locale), new SimpleDateFormat("d MMMM yyyy", Locale.FRENCH), new SimpleDateFormat("yyyy", locale), new SimpleDateFormat("MMM d, yyyy", locale), new SimpleDateFormat("MMMM d, yyyy ('United' 'States')", locale), new SimpleDateFormat("MMM. d, yyyy", locale))) {
            try {
                Calendar calendar = Calendar.getInstance();
                Date date = simpleDateFormat.parse(str);
                xv1.c(date);
                calendar.setTime(date);
                return calendar;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final String toSubtitleMimeType(String str) {
        xv1.f(str, "<this>");
        if (k24.m(str, "vtt", true)) {
            return "text/vtt";
        }
        if (k24.m(str, "srt", true)) {
            return "application/x-subrip";
        }
        return (k24.m(str, "xml", true) || k24.m(str, "ttml", true)) ? "application/ttml+xml" : "application/x-subrip";
    }
}
