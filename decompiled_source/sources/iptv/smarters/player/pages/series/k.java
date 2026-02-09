package iptv.smarters.player.pages.series;

import ga.p0;
import io.realm.j0;
import io.realm.u0;
import iptv.smarters.player.base.BaseFragment;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class k implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5662a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jb.a f5663b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseFragment f5664c;

    public /* synthetic */ k(BaseFragment baseFragment, jb.a aVar, int i10) {
        this.f5662a = i10;
        this.f5664c = baseFragment;
        this.f5663b = aVar;
    }

    @Override // io.realm.j0
    public final void a(Object obj) {
        switch (this.f5662a) {
            case 0:
                u0 u0Var = (u0) obj;
                p0 p0Var = ((o) this.f5664c).f5673p0;
                if (p0Var != null) {
                    if (p0Var.f4509d) {
                        if (p0Var.m()) {
                            p0Var.n(p0Var.g);
                        }
                        if (u0Var != null) {
                            p0Var.k(u0Var);
                        }
                    }
                    p0Var.g = u0Var;
                    p0Var.d();
                }
                jb.a aVar = this.f5663b;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            default:
                u0 u0Var2 = (u0) obj;
                p0 p0Var2 = ((ra.r) this.f5664c).f10384p0;
                if (p0Var2 != null) {
                    if (p0Var2.f4509d) {
                        if (p0Var2.m()) {
                            p0Var2.n(p0Var2.g);
                        }
                        if (u0Var2 != null) {
                            p0Var2.k(u0Var2);
                        }
                    }
                    p0Var2.g = u0Var2;
                    p0Var2.d();
                }
                jb.a aVar2 = this.f5663b;
                if (aVar2 != null) {
                    aVar2.a();
                    return;
                }
                return;
        }
    }
}
