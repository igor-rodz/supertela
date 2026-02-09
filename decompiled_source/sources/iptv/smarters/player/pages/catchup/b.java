package iptv.smarters.player.pages.catchup;

import io.realm.j0;
import io.realm.u0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5476a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f5477b;

    public /* synthetic */ b(i iVar, int i10) {
        this.f5476a = i10;
        this.f5477b = iVar;
    }

    @Override // io.realm.j0
    public final void a(Object obj) {
        u0 u0Var = (u0) obj;
        switch (this.f5476a) {
            case 0:
                i iVar = this.f5477b;
                iVar.f5498v0.l(-1, u0Var);
                iVar.f5492o0.E.setSelectedPosition(0);
                u0Var.e();
                return;
            case 1:
                this.f5477b.V();
                u0Var.e();
                return;
            default:
                this.f5477b.V();
                u0Var.e();
                return;
        }
    }
}
