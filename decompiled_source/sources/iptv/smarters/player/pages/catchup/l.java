package iptv.smarters.player.pages.catchup;

import na.q0;
import na.v;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class l implements q0, v {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5504q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ CatchUpPlayerActivity f5505r;

    public /* synthetic */ l(CatchUpPlayerActivity catchUpPlayerActivity, int i10) {
        this.f5504q = i10;
        this.f5505r = catchUpPlayerActivity;
    }

    @Override // na.q0, na.v
    public final void a() {
        switch (this.f5504q) {
            case 0:
                CatchUpPlayerActivity catchUpPlayerActivity = this.f5505r;
                if (catchUpPlayerActivity.f5465k0 < catchUpPlayerActivity.f5463i0.size() - 1) {
                    int i10 = catchUpPlayerActivity.f5465k0 + 1;
                    catchUpPlayerActivity.f5465k0 = i10;
                    catchUpPlayerActivity.x(i10);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // na.q0, na.v
    public final void c() {
        switch (this.f5504q) {
            case 0:
                this.f5505r.finish();
                return;
            default:
                CatchUpPlayerActivity catchUpPlayerActivity = this.f5505r;
                catchUpPlayerActivity.f5469o0.Q(false, false);
                catchUpPlayerActivity.z();
                catchUpPlayerActivity.finish();
                return;
        }
    }

    private final void b() {
    }

    @Override // na.v
    public void v() {
    }
}
