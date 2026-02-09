package iptv.smarters.player.pages.series;

import na.q0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class v implements na.v, q0 {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5694q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ SeriesPlayerActivity f5695r;

    public /* synthetic */ v(SeriesPlayerActivity seriesPlayerActivity, int i10) {
        this.f5694q = i10;
        this.f5695r = seriesPlayerActivity;
    }

    @Override // na.v
    public final void a() {
        int i10 = this.f5694q;
        SeriesPlayerActivity seriesPlayerActivity = this.f5695r;
        switch (i10) {
            case 0:
                int i11 = SeriesPlayerActivity.f5607b1;
                seriesPlayerActivity.L();
                seriesPlayerActivity.H(0L, seriesPlayerActivity.f5631z0);
                return;
            case 1:
                int i12 = SeriesPlayerActivity.f5607b1;
                seriesPlayerActivity.L();
                return;
            default:
                if (seriesPlayerActivity.H0 < seriesPlayerActivity.N0.size() - 1) {
                    seriesPlayerActivity.H0++;
                    seriesPlayerActivity.I();
                    seriesPlayerActivity.F(seriesPlayerActivity.H0);
                    return;
                }
                return;
        }
    }

    @Override // na.v
    public final void c() {
        switch (this.f5694q) {
            case 0:
                SeriesPlayerActivity seriesPlayerActivity = this.f5695r;
                seriesPlayerActivity.Q0.Q(false, false);
                seriesPlayerActivity.L();
                seriesPlayerActivity.H(seriesPlayerActivity.E0, seriesPlayerActivity.f5631z0);
                return;
            case 1:
                SeriesPlayerActivity seriesPlayerActivity2 = this.f5695r;
                seriesPlayerActivity2.R0.Q(false, false);
                seriesPlayerActivity2.I();
                seriesPlayerActivity2.finish();
                return;
            default:
                this.f5695r.finish();
                return;
        }
    }

    @Override // na.v
    public void v() {
        switch (this.f5694q) {
            case 0:
                int i10 = SeriesPlayerActivity.f5607b1;
                SeriesPlayerActivity seriesPlayerActivity = this.f5695r;
                seriesPlayerActivity.L();
                seriesPlayerActivity.H(0L, seriesPlayerActivity.f5631z0);
                return;
            default:
                return;
        }
    }

    private final void b() {
    }
}
