package defpackage;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bs2 extends cs2 {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public dy2 c;
    public CharSequence d;
    public Boolean e;

    @Override // defpackage.cs2
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.c.a);
        bundle.putBundle("android.messagingStyleUser", this.c.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.d);
        if (this.d != null && this.e.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.d);
        }
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", as2.a(arrayList));
        }
        ArrayList arrayList2 = this.b;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", as2.a(arrayList2));
        }
        Boolean bool = this.e;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    @Override // defpackage.cs2
    public final void apply(er2 er2Var) {
        boolean zBooleanValue;
        Notification.MessagingStyle messagingStyleB;
        mr2 mr2Var = this.mBuilder;
        int i = 0;
        if (mr2Var == null || mr2Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.e != null) {
            Boolean bool = this.e;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
        } else if (this.d != null) {
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        this.e = Boolean.valueOf(zBooleanValue);
        if (Build.VERSION.SDK_INT >= 28) {
            dy2 dy2Var = this.c;
            dy2Var.getClass();
            messagingStyleB = xr2.a(cy2.b(dy2Var));
        } else {
            messagingStyleB = vr2.b(this.c.a);
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vr2.a(messagingStyleB, ((as2) obj).c());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ArrayList arrayList2 = this.b;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                wr2.a(messagingStyleB, ((as2) obj2).c());
            }
        }
        if (this.e.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            vr2.c(messagingStyleB, this.d);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            xr2.b(messagingStyleB, this.e.booleanValue());
        }
        messagingStyleB.setBuilder((Notification.Builder) ((r74) er2Var).T);
    }

    @Override // defpackage.cs2
    public final void clearCompatExtraKeys(Bundle bundle) {
        super.clearCompatExtraKeys(bundle);
        bundle.remove("android.messagingStyleUser");
        bundle.remove("android.selfDisplayName");
        bundle.remove("android.conversationTitle");
        bundle.remove("android.hiddenConversationTitle");
        bundle.remove("android.messages");
        bundle.remove("android.messages.historic");
        bundle.remove("android.isGroupConversation");
    }

    @Override // defpackage.cs2
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    @Override // defpackage.cs2
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        ArrayList arrayList = this.a;
        arrayList.clear();
        if (bundle.containsKey("android.messagingStyleUser")) {
            this.c = dy2.a(bundle.getBundle("android.messagingStyleUser"));
        } else {
            String string = bundle.getString("android.selfDisplayName");
            dy2 dy2Var = new dy2();
            dy2Var.a = string;
            dy2Var.b = null;
            dy2Var.c = null;
            dy2Var.d = null;
            dy2Var.e = false;
            dy2Var.f = false;
            this.c = dy2Var;
        }
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.d = charSequence;
        if (charSequence == null) {
            this.d = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            arrayList.addAll(as2.b(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            this.b.addAll(as2.b(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.e = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }
}
