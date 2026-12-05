package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wa5 extends lh5 {
    public final /* synthetic */ int o;
    public final /* synthetic */ sj3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wa5(sj3 sj3Var, int i) {
        super(sj3Var, false);
        this.o = i;
        this.p = sj3Var;
    }

    @Override // defpackage.lh5
    public final void p() {
        switch (this.o) {
            case 0:
                xe5 xe5Var = this.p.c;
                cf5 cf5VarQ = q();
                xe5Var.getClass();
                tw1 tw1Var = new tw1();
                long jB = xe5Var.b();
                try {
                    tw1Var.y(Long.valueOf(jB), "requestId");
                    tw1Var.y("GET_STATUS", "type");
                    pj2 pj2Var = xe5Var.f;
                    if (pj2Var != null) {
                        tw1Var.y(Long.valueOf(pj2Var.S), "mediaSessionId");
                    }
                    break;
                } catch (sw1 unused) {
                }
                xe5Var.c(jB, tw1Var.toString());
                xe5Var.p.a(jB, cf5VarQ);
                break;
            case 1:
                this.p.c.d(q(), -1);
                break;
            case 2:
                this.p.c.d(q(), 1);
                break;
            case 3:
                xe5 xe5Var2 = this.p.c;
                cf5 cf5VarQ2 = q();
                xe5Var2.getClass();
                tw1 tw1Var2 = new tw1();
                long jB2 = xe5Var2.b();
                try {
                    tw1Var2.y(Long.valueOf(jB2), "requestId");
                    tw1Var2.y("QUEUE_GET_ITEM_IDS", "type");
                    tw1Var2.y(Long.valueOf(xe5Var2.o()), "mediaSessionId");
                    break;
                } catch (sw1 unused2) {
                }
                xe5Var2.c(jB2, tw1Var2.toString());
                xe5Var2.s.a(jB2, cf5VarQ2);
                break;
            case 4:
                xe5 xe5Var3 = this.p.c;
                cf5 cf5VarQ3 = q();
                xe5Var3.getClass();
                tw1 tw1Var3 = new tw1();
                long jB3 = xe5Var3.b();
                try {
                    tw1Var3.y(Long.valueOf(jB3), "requestId");
                    tw1Var3.y("PAUSE", "type");
                    tw1Var3.y(Long.valueOf(xe5Var3.o()), "mediaSessionId");
                    break;
                } catch (sw1 unused3) {
                }
                xe5Var3.c(jB3, tw1Var3.toString());
                xe5Var3.k.a(jB3, cf5VarQ3);
                break;
            default:
                xe5 xe5Var4 = this.p.c;
                cf5 cf5VarQ4 = q();
                xe5Var4.getClass();
                tw1 tw1Var4 = new tw1();
                long jB4 = xe5Var4.b();
                try {
                    tw1Var4.y(Long.valueOf(jB4), "requestId");
                    tw1Var4.y("PLAY", "type");
                    tw1Var4.y(Long.valueOf(xe5Var4.o()), "mediaSessionId");
                    break;
                } catch (sw1 unused4) {
                }
                xe5Var4.c(jB4, tw1Var4.toString());
                xe5Var4.l.a(jB4, cf5VarQ4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa5(sj3 sj3Var) {
        super(sj3Var, true);
        this.o = 3;
        this.p = sj3Var;
    }
}
