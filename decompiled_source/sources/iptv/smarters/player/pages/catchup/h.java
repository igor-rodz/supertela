package iptv.smarters.player.pages.catchup;

import io.realm.j0;
import io.realm.u0;
import java.util.ArrayList;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5489a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jb.a f5490b;

    public /* synthetic */ h(jb.a aVar, int i10) {
        this.f5489a = i10;
        this.f5490b = aVar;
    }

    @Override // io.realm.j0
    public final void a(Object obj) {
        int i10 = this.f5489a;
        jb.a aVar = this.f5490b;
        u0 u0Var = (u0) obj;
        switch (i10) {
            case 0:
                aVar.a();
                u0Var.e();
                return;
            default:
                ArrayList arrayList = pa.j.f9397w1;
                if (aVar != null) {
                    aVar.a();
                }
                u0Var.e();
                return;
        }
    }
}
