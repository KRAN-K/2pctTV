package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Xml;
import android.view.View;
import android.widget.ImageView;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.clipbox.player.R;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class gv1 {
    public static Context a;
    public static Boolean b;
    public static final Object c = new Object();

    public static void a(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                mx0.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                mx0.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                mx0.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static ImageView.ScaleType b(int i) {
        if (i == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i != 5) {
            return i != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x02bb A[LOOP:1: B:69:0x027f->B:82:0x02bb, LOOP_END] */
    public static final g65 c(Context context, hg0 hg0Var) {
        fn3 fn3Var;
        int i;
        boolean zContainsKey;
        int i2;
        int i3;
        xv1.f(context, "context");
        ExecutorService executorService = (ExecutorService) hg0Var.f;
        i65 i65Var = new i65();
        i65Var.c = new Handler(Looper.getMainLooper());
        i65Var.d = new jw1(i65Var, 3);
        id idVar = new id(executorService);
        i65Var.a = idVar;
        i65Var.b = new a61(idVar);
        Context applicationContext = context.getApplicationContext();
        xv1.e(applicationContext, "context.applicationContext");
        id idVar2 = (id) i65Var.a;
        xv1.e(idVar2, "workTaskExecutor.serialTaskExecutor");
        t14 t14Var = (t14) hg0Var.g;
        boolean z = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        xv1.f(t14Var, "clock");
        if (z) {
            fn3Var = new fn3(applicationContext, null);
            fn3Var.i = true;
        } else {
            if (c24.J("androidx.work.workdb")) {
                throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            }
            fn3 fn3Var2 = new fn3(applicationContext, "androidx.work.workdb");
            fn3Var2.h = new li2(applicationContext, 24);
            fn3Var = fn3Var2;
        }
        fn3Var.f = idVar2;
        cb0 cb0Var = new cb0(t14Var);
        ArrayList arrayList = fn3Var.c;
        arrayList.add(cb0Var);
        fn3Var.a(ml2.h);
        fn3Var.a(new tk3(applicationContext, 2, 3));
        fn3Var.a(ml2.i);
        fn3Var.a(ml2.j);
        fn3Var.a(new tk3(applicationContext, 5, 6));
        fn3Var.a(ml2.k);
        fn3Var.a(ml2.l);
        fn3Var.a(ml2.m);
        fn3Var.a(new tk3(applicationContext));
        int i4 = 11;
        fn3Var.a(new tk3(applicationContext, 10, 11));
        fn3Var.a(ml2.d);
        fn3Var.a(ml2.e);
        fn3Var.a(ml2.f);
        fn3Var.a(ml2.g);
        fn3Var.k = false;
        fn3Var.l = true;
        Executor executor = fn3Var.f;
        if (executor == null && fn3Var.g == null) {
            z7 z7Var = cg.c;
            fn3Var.g = z7Var;
            fn3Var.f = z7Var;
        } else if (executor != null && fn3Var.g == null) {
            fn3Var.g = executor;
        } else if (executor == null) {
            fn3Var.f = fn3Var.g;
        }
        HashSet hashSet = fn3Var.p;
        LinkedHashSet linkedHashSet = fn3Var.o;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    throw new IllegalArgumentException(cd2.l(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ").toString());
                }
            }
        }
        x44 gl0Var = fn3Var.h;
        if (gl0Var == null) {
            gl0Var = new gl0(i4);
        }
        x44 x44Var = gl0Var;
        if (fn3Var.m > 0) {
            if (fn3Var.b != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        }
        boolean z2 = fn3Var.i;
        int i5 = fn3Var.j;
        if (i5 == 0) {
            throw null;
        }
        Context context2 = fn3Var.a;
        if (i5 != 1) {
            i = i5;
        } else {
            Object systemService = context2.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            i = (activityManager == null || activityManager.isLowRamDevice()) ? 2 : 3;
        }
        Executor executor2 = fn3Var.f;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor3 = fn3Var.g;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        boolean z3 = fn3Var.k;
        boolean z4 = fn3Var.l;
        String str = fn3Var.b;
        ze1 ze1Var = fn3Var.n;
        ArrayList arrayList2 = fn3Var.d;
        ArrayList arrayList3 = fn3Var.e;
        boolean z5 = false;
        ln0 ln0Var = new ln0(context2, str, x44Var, ze1Var, arrayList, z2, i, executor2, executor3, z3, z4, linkedHashSet, arrayList2, arrayList3);
        Package r9 = WorkDatabase.class.getPackage();
        xv1.c(r9);
        String name = r9.getName();
        String canonicalName = WorkDatabase.class.getCanonicalName();
        xv1.c(canonicalName);
        xv1.e(name, "fullPackage");
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            xv1.e(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String strConcat = k24.r(canonicalName, '.', '_').concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, WorkDatabase.class.getClassLoader());
            xv1.d(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            WorkDatabase workDatabase = (WorkDatabase) cls.getDeclaredConstructor(null).newInstance(null);
            fw1 fw1Var = workDatabase.d;
            LinkedHashMap linkedHashMap = workDatabase.g;
            workDatabase.c = workDatabase.e(ln0Var);
            Set setI = workDatabase.i();
            BitSet bitSet = new BitSet();
            Iterator it2 = setI.iterator();
            while (true) {
                int i6 = -1;
                if (!it2.hasNext()) {
                    boolean z6 = z5;
                    int size = arrayList3.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i7 = size - 1;
                            if (!bitSet.get(size)) {
                                throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                            }
                            if (i7 < 0) {
                                break;
                            }
                            size = i7;
                        }
                    }
                    for (ll2 ll2Var : workDatabase.g(linkedHashMap)) {
                        int i8 = ll2Var.a;
                        int i9 = ll2Var.b;
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) ze1Var.S;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i8))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i8));
                            if (map == null) {
                                map = k21.R;
                            }
                            zContainsKey = map.containsKey(Integer.valueOf(i9));
                        } else {
                            zContainsKey = z6 ? 1 : 0;
                        }
                        if (!zContainsKey) {
                            ze1Var.a(ll2Var);
                        }
                    }
                    workDatabase.h().setWriteAheadLoggingEnabled(ln0Var.g == 3 ? true : z6 ? 1 : 0);
                    workDatabase.f = ln0Var.e;
                    workDatabase.b = ln0Var.h;
                    xv1.f(ln0Var.i, "executor");
                    new ArrayDeque();
                    workDatabase.e = ln0Var.f;
                    Map mapJ = workDatabase.j();
                    BitSet bitSet2 = new BitSet();
                    for (Map.Entry entry : mapJ.entrySet()) {
                        Class cls2 = (Class) entry.getKey();
                        for (Class cls3 : (List) entry.getValue()) {
                            int size2 = arrayList2.size() - 1;
                            if (size2 < 0) {
                                size2 = -1;
                                break;
                            }
                            while (true) {
                                int i10 = size2 - 1;
                                if (cls3.isAssignableFrom(arrayList2.get(size2).getClass())) {
                                    bitSet2.set(size2);
                                    break;
                                }
                                if (i10 < 0) {
                                    size2 = -1;
                                    break;
                                }
                                size2 = i10;
                            }
                            if ((size2 >= 0 ? (char) 1 : z6 ? 1 : 0) == 0) {
                                throw new IllegalArgumentException(("A required type converter (" + cls3 + ") for " + cls2.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                            workDatabase.k.put(cls3, arrayList2.get(size2));
                        }
                    }
                    int size3 = arrayList2.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i11 = size3 - 1;
                            if (!bitSet2.get(size3)) {
                                throw new IllegalArgumentException("Unexpected type converter " + arrayList2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                            }
                            if (i11 >= 0) {
                                size3 = i11;
                            }
                        }
                    }
                    Context applicationContext2 = context.getApplicationContext();
                    xv1.e(applicationContext2, "context.applicationContext");
                    r74 r74Var = new r74(applicationContext2, i65Var);
                    eb3 eb3Var = new eb3(context.getApplicationContext(), hg0Var, i65Var, workDatabase);
                    int i12 = h65.R;
                    int i13 = np3.a;
                    t74 t74Var = new t74(context, workDatabase, hg0Var);
                    hw2.a(context, SystemJobService.class, true);
                    z62.d().getClass();
                    qi1 qi1Var = new qi1(context, hg0Var, r74Var, eb3Var, new h93(eb3Var, i65Var), i65Var);
                    jp3[] jp3VarArr = new jp3[2];
                    jp3VarArr[z6 ? 1 : 0] = t74Var;
                    jp3VarArr[1] = qi1Var;
                    return new g65(context.getApplicationContext(), hg0Var, i65Var, workDatabase, jc0.v(jp3VarArr), eb3Var, r74Var);
                }
                Class cls4 = (Class) it2.next();
                int size4 = arrayList3.size() - 1;
                boolean z7 = z5;
                if (size4 >= 0) {
                    while (true) {
                        int i14 = size4;
                        size4 = i14 - 1;
                        i2 = i6;
                        if (cls4.isAssignableFrom(arrayList3.get(i14).getClass())) {
                            bitSet.set(i14);
                            i3 = i14;
                            break;
                        }
                        if (size4 >= 0) {
                            i6 = i2;
                        }
                    }
                    if (i3 >= 0) {
                        throw new IllegalArgumentException(("A required auto migration spec (" + cls4.getCanonicalName() + ") is missing in the database configuration.").toString());
                    }
                    linkedHashMap.put(cls4, arrayList3.get(i3));
                    z5 = z7;
                } else {
                    i2 = -1;
                }
                i3 = i2;
                if (i3 >= 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + cls4.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                linkedHashMap.put(cls4, arrayList3.get(i3));
                z5 = z7;
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + WorkDatabase.class.getCanonicalName() + ". " + strConcat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + WorkDatabase.class.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + WorkDatabase.class.getCanonicalName());
        }
    }

    public static void d(Context context, String str) {
        synchronized (c) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, "locales");
                    xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                    xmlSerializerNewSerializer.endTag(null, "locales");
                    xmlSerializerNewSerializer.endDocument();
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (Exception unused2) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                } catch (Throwable th) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused4) {
            }
        }
    }

    public static String e(Context context) {
        String attributeValue;
        synchronized (c) {
            attributeValue = "";
            try {
                try {
                    FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    try {
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                        int depth = xmlPullParserNewPullParser.getDepth();
                        while (true) {
                            int next = xmlPullParserNewPullParser.next();
                            if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException | XmlPullParserException unused2) {
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    } catch (Throwable th) {
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                    if (attributeValue.isEmpty()) {
                        context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    }
                } catch (FileNotFoundException unused4) {
                    return "";
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return attributeValue;
    }

    public static void f(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        mx0.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void g(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = zz4.a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }
}
