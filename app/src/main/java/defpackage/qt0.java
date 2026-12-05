package defpackage;

import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qt0 extends iv3 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qt0(WorkDatabase workDatabase, int i) {
        super(workDatabase);
        this.d = i;
    }

    @Override // defpackage.iv3
    public final String c() {
        switch (this.d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public final void l(we1 we1Var, Object obj) throws Throwable {
        int i;
        int i2;
        byte[] byteArray;
        switch (this.d) {
            case 0:
                mt0 mt0Var = (mt0) obj;
                we1Var.h(1, mt0Var.a);
                String str = mt0Var.b;
                if (str == null) {
                    we1Var.H(2);
                    return;
                } else {
                    we1Var.h(2, str);
                    return;
                }
            case 1:
                g93 g93Var = (g93) obj;
                we1Var.h(1, g93Var.a);
                we1Var.p(2, g93Var.b.longValue());
                return;
            case 2:
                p74 p74Var = (p74) obj;
                String str2 = p74Var.a;
                if (str2 == null) {
                    we1Var.H(1);
                } else {
                    we1Var.h(1, str2);
                }
                we1Var.p(2, p74Var.b);
                we1Var.p(3, p74Var.c);
                return;
            case 3:
                j65 j65Var = (j65) obj;
                String str3 = j65Var.a;
                if (str3 == null) {
                    we1Var.H(1);
                } else {
                    we1Var.h(1, str3);
                }
                we1Var.h(2, j65Var.b);
                return;
            case 4:
                throw new ClassCastException();
            case 5:
                q65 q65Var = (q65) obj;
                String str4 = q65Var.a;
                int i3 = 1;
                if (str4 == null) {
                    we1Var.H(1);
                } else {
                    we1Var.h(1, str4);
                }
                we1Var.p(2, xv1.p(q65Var.b));
                String str5 = q65Var.c;
                if (str5 == null) {
                    we1Var.H(3);
                } else {
                    we1Var.h(3, str5);
                }
                String str6 = q65Var.d;
                if (str6 == null) {
                    we1Var.H(4);
                } else {
                    we1Var.h(4, str6);
                }
                byte[] bArrB = mm0.b(q65Var.e);
                if (bArrB == null) {
                    we1Var.H(5);
                } else {
                    we1Var.t(5, bArrB);
                }
                byte[] bArrB2 = mm0.b(q65Var.f);
                if (bArrB2 == null) {
                    we1Var.H(6);
                } else {
                    we1Var.t(6, bArrB2);
                }
                we1Var.p(7, q65Var.g);
                we1Var.p(8, q65Var.h);
                we1Var.p(9, q65Var.i);
                we1Var.p(10, q65Var.k);
                int i4 = q65Var.l;
                sc0.o(i4, "backoffPolicy");
                int iB = t00.B(i4);
                if (iB == 0) {
                    i = 0;
                } else {
                    if (iB != 1) {
                        throw new ke0();
                    }
                    i = 1;
                }
                we1Var.p(11, i);
                we1Var.p(12, q65Var.m);
                we1Var.p(13, q65Var.n);
                we1Var.p(14, q65Var.o);
                we1Var.p(15, q65Var.p);
                we1Var.p(16, q65Var.q ? 1L : 0L);
                int i5 = q65Var.r;
                sc0.o(i5, "policy");
                int iB2 = t00.B(i5);
                if (iB2 == 0) {
                    i3 = 0;
                } else if (iB2 != 1) {
                    throw new ke0();
                }
                we1Var.p(17, i3);
                we1Var.p(18, q65Var.s);
                we1Var.p(19, q65Var.t);
                we1Var.p(20, q65Var.u);
                we1Var.p(21, q65Var.v);
                we1Var.p(22, q65Var.w);
                li0 li0Var = q65Var.j;
                if (li0Var == null) {
                    we1Var.H(23);
                    we1Var.H(24);
                    we1Var.H(25);
                    we1Var.H(26);
                    we1Var.H(27);
                    we1Var.H(28);
                    we1Var.H(29);
                    we1Var.H(30);
                    return;
                }
                int i6 = li0Var.a;
                sc0.o(i6, "networkType");
                int iB3 = t00.B(i6);
                if (iB3 != 0) {
                    i2 = 1;
                    if (iB3 != 1) {
                        i2 = 2;
                        if (iB3 != 2) {
                            i2 = 3;
                            if (iB3 != 3) {
                                i2 = 4;
                                if (iB3 != 4) {
                                    if (Build.VERSION.SDK_INT < 30 || i6 != 6) {
                                        throw new IllegalArgumentException("Could not convert " + cd2.C(i6) + " to int");
                                    }
                                    i2 = 5;
                                }
                            }
                        }
                    }
                } else {
                    i2 = 0;
                }
                we1Var.p(23, i2);
                we1Var.p(24, li0Var.b ? 1L : 0L);
                we1Var.p(25, li0Var.c ? 1L : 0L);
                we1Var.p(26, li0Var.d ? 1L : 0L);
                we1Var.p(27, li0Var.e ? 1L : 0L);
                we1Var.p(28, li0Var.f);
                we1Var.p(29, li0Var.g);
                Set<ki0> set = li0Var.h;
                xv1.f(set, "triggers");
                if (set.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(set.size());
                            for (ki0 ki0Var : set) {
                                objectOutputStream.writeUTF(ki0Var.a.toString());
                                objectOutputStream.writeBoolean(ki0Var.b);
                            }
                            objectOutputStream.close();
                            byteArrayOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            xv1.e(byteArray, "outputStream.toByteArray()");
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                s66.a(objectOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            s66.a(byteArrayOutputStream, th3);
                            throw th4;
                        }
                    }
                }
                we1Var.t(30, byteArray);
                return;
            default:
                s65 s65Var = (s65) obj;
                String str7 = s65Var.a;
                if (str7 == null) {
                    we1Var.H(1);
                } else {
                    we1Var.h(1, str7);
                }
                String str8 = s65Var.b;
                if (str8 == null) {
                    we1Var.H(2);
                    return;
                } else {
                    we1Var.h(2, str8);
                    return;
                }
        }
    }

    public final void m(Object obj) {
        we1 we1VarA = a();
        try {
            l(we1VarA, obj);
            we1VarA.S.executeInsert();
        } finally {
            d(we1VarA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt0(WorkDatabase workDatabase) {
        super(workDatabase);
        this.d = 1;
        xv1.f(workDatabase, "database");
    }
}
