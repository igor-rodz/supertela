package iptv.smarters.player.pages.series;

import y3.v0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5632q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ h f5633r;

    public /* synthetic */ a(h hVar, int i10) {
        this.f5632q = i10;
        this.f5633r = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5632q) {
            case 0:
                v0 F = this.f5633r.f5648r0.R.F(0);
                if (F != null) {
                    F.f13218a.requestFocus();
                    return;
                }
                return;
            case 1:
                v0 F2 = this.f5633r.f5648r0.Q.F(0);
                if (F2 != null) {
                    F2.f13218a.requestFocus();
                    return;
                }
                return;
            case 2:
                v0 F3 = this.f5633r.f5648r0.R.F(r0.f5654z0.getSeasons().size() - 1);
                if (F3 != null) {
                    F3.f13218a.requestFocus();
                    return;
                }
                return;
            case 3:
                v0 F4 = this.f5633r.f5648r0.Q.F(r0.f5654z0.getSeasons().get(r0.f5646p0).getEpisodeModels().size() - 1);
                if (F4 != null) {
                    F4.f13218a.requestFocus();
                    return;
                }
                return;
            default:
                h hVar = this.f5633r;
                v0 F5 = hVar.f5648r0.Q.F(hVar.f5645o0);
                if (F5 != null) {
                    F5.f13218a.requestFocus();
                    return;
                }
                return;
        }
    }
}
