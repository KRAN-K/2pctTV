package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ve0 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();
    public final /* synthetic */ zc h;

    public ve0(zc zcVar) {
        this.h = zcVar;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        o5 o5Var = (o5) this.e.get(str);
        if ((o5Var != null ? o5Var.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                o5Var.a.l(o5Var.b.a(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new h5(intent, i2));
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(int i, j5 j5Var, Object obj) {
        m35 m35Var;
        Intent type;
        Intent intent;
        Bundle bundleExtra;
        int i2;
        Bundle bundleExtra2;
        int i3 = j5Var.a;
        zc zcVar = this.h;
        switch (i3) {
            case 0:
                xv1.f((String[]) obj, "input");
                m35Var = null;
                break;
            case 1:
                xv1.f((ly2) obj, "input");
                m35Var = null;
                break;
            case 2:
                String[] strArr = (String[]) obj;
                xv1.f(strArr, "input");
                if (strArr.length == 0) {
                    m35Var = new m35(k21.R, 4);
                } else {
                    int length = strArr.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            int iC = q82.c(strArr.length);
                            if (iC < 16) {
                                iC = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                            for (String str : strArr) {
                                linkedHashMap.put(str, Boolean.TRUE);
                            }
                            m35Var = new m35(linkedHashMap, 4);
                        } else if (yf3.a(zcVar, strArr[i4]) != 0) {
                            m35Var = null;
                        } else {
                            i4++;
                        }
                    }
                }
                break;
            case 3:
                String str2 = (String) obj;
                xv1.f(str2, "input");
                if (yf3.a(zcVar, str2) == 0) {
                    m35Var = new m35(Boolean.TRUE, 4);
                } else {
                    m35Var = null;
                }
                break;
            default:
                m35Var = null;
                break;
        }
        if (m35Var != null) {
            new Handler(Looper.getMainLooper()).post(new k7(this, i, m35Var, 5));
            return;
        }
        switch (j5Var.a) {
            case 0:
                String[] strArr2 = (String[]) obj;
                xv1.f(strArr2, "input");
                type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr2).setType("*/*");
                xv1.e(type, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
                break;
            case 1:
                ly2 ly2Var = (ly2) obj;
                xv1.f(ly2Var, "input");
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 33 && (i5 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) {
                    if (zcVar.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) != null) {
                        ResolveInfo resolveInfoResolveActivity = zcVar.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
                        if (resolveInfoResolveActivity == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                        intent = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                        intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                        intent.setType(a26.a(ly2Var.a));
                    } else if (zcVar.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112) == null) {
                        type = new Intent("android.intent.action.OPEN_DOCUMENT");
                        type.setType(a26.a(ly2Var.a));
                        if (type.getType() == null) {
                            type.setType("*/*");
                            type.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                        }
                    } else {
                        ResolveInfo resolveInfoResolveActivity2 = zcVar.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112);
                        if (resolveInfoResolveActivity2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ActivityInfo activityInfo2 = resolveInfoResolveActivity2.activityInfo;
                        intent = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
                        intent.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                        intent.setType(a26.a(ly2Var.a));
                    }
                    type = intent;
                } else {
                    type = new Intent("android.provider.action.PICK_IMAGES");
                    type.setType(a26.a(ly2Var.a));
                }
                break;
            case 2:
                String[] strArr3 = (String[]) obj;
                xv1.f(strArr3, "input");
                type = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr3);
                xv1.e(type, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                break;
            case 3:
                String str3 = (String) obj;
                xv1.f(str3, "input");
                type = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{str3});
                xv1.e(type, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                break;
            case 4:
                type = (Intent) obj;
                xv1.f(type, "input");
                break;
            default:
                ov1 ov1Var = (ov1) obj;
                type = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = ov1Var.S;
                if (intent2 != null && (bundleExtra2 = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    type.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra2);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        ov1Var = new ov1(ov1Var.R, null, ov1Var.T, ov1Var.U);
                    }
                }
                type.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", ov1Var);
                if (ud1.F(2)) {
                    type.toString();
                }
                break;
        }
        if (type.getExtras() != null) {
            Bundle extras = type.getExtras();
            xv1.c(extras);
            if (extras.getClassLoader() == null) {
                type.setExtrasClassLoader(zcVar.getClassLoader());
            }
        }
        if (type.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = type.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            type.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(type.getAction())) {
            String[] stringArrayExtra = type.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            HashSet hashSet = new HashSet();
            for (int i6 = 0; i6 < stringArrayExtra.length; i6++) {
                if (TextUtils.isEmpty(stringArrayExtra[i6])) {
                    throw new IllegalArgumentException(sc0.i(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i6], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i6));
                }
            }
            int size = hashSet.size();
            String[] strArr4 = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
            if (size > 0) {
                if (size == stringArrayExtra.length) {
                    return;
                }
                int i7 = 0;
                for (int i8 = 0; i8 < stringArrayExtra.length; i8++) {
                    if (!hashSet.contains(Integer.valueOf(i8))) {
                        strArr4[i7] = stringArrayExtra[i8];
                        i7++;
                    }
                }
            }
            z4.b(zcVar, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(type.getAction())) {
            zcVar.startActivityForResult(type, i, bundle);
            return;
        }
        ov1 ov1Var2 = (ov1) type.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            xv1.c(ov1Var2);
            i2 = i;
            try {
                zcVar.startIntentSenderForResult(ov1Var2.R, i2, ov1Var2.S, ov1Var2.T, ov1Var2.U, 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                new Handler(Looper.getMainLooper()).post(new k7(this, i2, e, 6));
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }

    public final q5 c(String str, j5 j5Var, i5 i5Var) {
        xv1.f(str, "key");
        d(str);
        this.e.put(str, new o5(i5Var, j5Var));
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            i5Var.l(obj);
        }
        Bundle bundle = this.g;
        h5 h5Var = (h5) q46.f(str, bundle);
        if (h5Var != null) {
            bundle.remove(str);
            i5Var.l(j5Var.a(h5Var.S, h5Var.R));
        }
        return new q5(this, str, j5Var, 1);
    }

    public final void d(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : new nh0(new ia1(l3.T, new uc4(1, 22)))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void e(String str) {
        Integer num;
        xv1.f(str, "key");
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Objects.toString(linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Objects.toString((h5) q46.f(str, bundle));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        p5 p5Var = (p5) linkedHashMap2.get(str);
        if (p5Var != null) {
            ArrayList arrayList = p5Var.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p5Var.a.f((z22) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
