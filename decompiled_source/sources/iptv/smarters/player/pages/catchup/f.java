package iptv.smarters.player.pages.catchup;

import iptv.smarters.player.base.helper.a0;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.models.CategoryModel;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements a0 {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5484q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ i f5485r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5486s;

    public /* synthetic */ f(i iVar, int i10, int i11) {
        this.f5484q = i11;
        this.f5485r = iVar;
        this.f5486s = i10;
    }

    @Override // iptv.smarters.player.base.helper.a0
    public final void b() {
        switch (this.f5484q) {
            case 0:
                i iVar = this.f5485r;
                if (!((CategoryModel) iVar.f5493p0.get(iVar.w0)).getId().equalsIgnoreCase("fav_id")) {
                    iVar.f5498v0.e(this.f5486s);
                } else {
                    iVar.c0(new c(iVar, 1));
                }
                iVar.f5317k0.u0(z.E0(iVar.j()).h());
                iVar.u0.e(3);
                return;
            default:
                i iVar2 = this.f5485r;
                if (!((CategoryModel) iVar2.f5493p0.get(iVar2.w0)).getId().equalsIgnoreCase("lock_id")) {
                    iVar2.f5498v0.e(this.f5486s);
                } else {
                    iVar2.c0(new c(iVar2, 2));
                }
                iVar2.f5317k0.v0(z.E0(iVar2.j()).n());
                iVar2.u0.e(4);
                return;
        }
    }
}
