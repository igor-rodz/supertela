package iptv.smarters.player.pages.series;

import na.q0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class r implements na.v, q0 {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5688q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ SeriesMobilePlayerActivity f5689r;

    public /* synthetic */ r(SeriesMobilePlayerActivity seriesMobilePlayerActivity, int i10) {
        this.f5688q = i10;
        this.f5689r = seriesMobilePlayerActivity;
    }

    @Override // na.v
    public void a() {
        switch (this.f5688q) {
            case 0:
                d();
                return;
            case 1:
                SeriesMobilePlayerActivity seriesMobilePlayerActivity = this.f5689r;
                seriesMobilePlayerActivity.C0.removeCallbacks(seriesMobilePlayerActivity.D0);
                seriesMobilePlayerActivity.S.setVisibility(0);
                seriesMobilePlayerActivity.B();
                seriesMobilePlayerActivity.W.requestFocus();
                return;
            default:
                SeriesMobilePlayerActivity seriesMobilePlayerActivity2 = this.f5689r;
                if (seriesMobilePlayerActivity2.f5605y0 < seriesMobilePlayerActivity2.B0.size() - 1) {
                    seriesMobilePlayerActivity2.f5605y0++;
                    seriesMobilePlayerActivity2.E();
                    seriesMobilePlayerActivity2.C(seriesMobilePlayerActivity2.f5605y0);
                    return;
                }
                return;
        }
    }

    @Override // na.v
    public void c() {
        switch (this.f5688q) {
            case 0:
                SeriesMobilePlayerActivity seriesMobilePlayerActivity = this.f5689r;
                seriesMobilePlayerActivity.E0.Q(false, false);
                seriesMobilePlayerActivity.S.setVisibility(0);
                seriesMobilePlayerActivity.W.requestFocus();
                seriesMobilePlayerActivity.D(seriesMobilePlayerActivity.f5603v0, seriesMobilePlayerActivity.f5599q0);
                seriesMobilePlayerActivity.C0.removeCallbacks(seriesMobilePlayerActivity.D0);
                seriesMobilePlayerActivity.B();
                return;
            case 1:
                SeriesMobilePlayerActivity seriesMobilePlayerActivity2 = this.f5689r;
                seriesMobilePlayerActivity2.F0.Q(false, false);
                seriesMobilePlayerActivity2.E();
                seriesMobilePlayerActivity2.finish();
                return;
            default:
                this.f5689r.finish();
                return;
        }
    }

    public void d() {
        int i10 = SeriesMobilePlayerActivity.R0;
        SeriesMobilePlayerActivity seriesMobilePlayerActivity = this.f5689r;
        seriesMobilePlayerActivity.S.setVisibility(0);
        seriesMobilePlayerActivity.D(0L, seriesMobilePlayerActivity.f5599q0);
        seriesMobilePlayerActivity.C0.removeCallbacks(seriesMobilePlayerActivity.D0);
        seriesMobilePlayerActivity.B();
        seriesMobilePlayerActivity.W.requestFocus();
    }

    @Override // na.v
    public void v() {
        switch (this.f5688q) {
            case 0:
                d();
                return;
            default:
                return;
        }
    }

    private final void b() {
    }
}
