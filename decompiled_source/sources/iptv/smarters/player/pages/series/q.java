package iptv.smarters.player.pages.series;

import iptv.smarters.player.models.TrackInfoObj;
import iptv.smarters.player.pages.movie.MovieMobilePlayerActivity;
import iptv.smarters.player.pages.movie.MoviePlayerActivity;
import java.util.ArrayList;
import na.w0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements w0 {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5684q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f5685r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5686s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f5687t;

    public /* synthetic */ q(Object obj, boolean z9, ArrayList arrayList, int i10) {
        this.f5684q = i10;
        this.f5687t = obj;
        this.f5685r = z9;
        this.f5686s = arrayList;
    }

    @Override // na.w0
    public final void a(int i10) {
        switch (this.f5684q) {
            case 0:
                SeriesMobilePlayerActivity seriesMobilePlayerActivity = (SeriesMobilePlayerActivity) this.f5687t;
                boolean z9 = this.f5685r;
                ArrayList arrayList = this.f5686s;
                if (z9) {
                    seriesMobilePlayerActivity.I0 = i10;
                    if (i10 == 0) {
                        seriesMobilePlayerActivity.y(null, 3);
                        return;
                    } else {
                        seriesMobilePlayerActivity.y((TrackInfoObj) arrayList.get(i10), 3);
                        return;
                    }
                }
                seriesMobilePlayerActivity.J0 = i10;
                if (i10 == 0) {
                    seriesMobilePlayerActivity.y(null, 1);
                    return;
                } else {
                    seriesMobilePlayerActivity.y((TrackInfoObj) arrayList.get(i10), 1);
                    return;
                }
            case 1:
                SeriesPlayerActivity seriesPlayerActivity = (SeriesPlayerActivity) this.f5687t;
                boolean z10 = this.f5685r;
                ArrayList arrayList2 = this.f5686s;
                if (z10) {
                    seriesPlayerActivity.K0 = i10;
                    if (i10 == 0) {
                        seriesPlayerActivity.y(null, 3);
                        return;
                    } else {
                        seriesPlayerActivity.y((TrackInfoObj) arrayList2.get(i10), 3);
                        return;
                    }
                }
                seriesPlayerActivity.L0 = i10;
                if (i10 == 0) {
                    seriesPlayerActivity.y(null, 1);
                    return;
                } else {
                    seriesPlayerActivity.y((TrackInfoObj) arrayList2.get(i10), 1);
                    return;
                }
            case 2:
                pa.j jVar = (pa.j) this.f5687t;
                boolean z11 = this.f5685r;
                ArrayList arrayList3 = this.f5686s;
                if (z11) {
                    jVar.f9422s1 = i10;
                    if (i10 == 0) {
                        jVar.V(null, 3);
                        return;
                    } else {
                        jVar.V((TrackInfoObj) arrayList3.get(i10), 3);
                        return;
                    }
                }
                jVar.f9424t1 = i10;
                if (i10 == 0) {
                    jVar.V(null, 1);
                    return;
                } else {
                    jVar.V((TrackInfoObj) arrayList3.get(i10), 1);
                    return;
                }
            case 3:
                MovieMobilePlayerActivity movieMobilePlayerActivity = (MovieMobilePlayerActivity) this.f5687t;
                boolean z12 = this.f5685r;
                ArrayList arrayList4 = this.f5686s;
                if (z12) {
                    movieMobilePlayerActivity.H0 = i10;
                    if (i10 == 0) {
                        movieMobilePlayerActivity.y(null, 3);
                        return;
                    } else {
                        movieMobilePlayerActivity.y((TrackInfoObj) arrayList4.get(i10), 3);
                        return;
                    }
                }
                movieMobilePlayerActivity.I0 = i10;
                if (i10 == 0) {
                    movieMobilePlayerActivity.y(null, 1);
                    return;
                } else {
                    movieMobilePlayerActivity.y((TrackInfoObj) arrayList4.get(i10), 1);
                    return;
                }
            default:
                MoviePlayerActivity moviePlayerActivity = (MoviePlayerActivity) this.f5687t;
                boolean z13 = this.f5685r;
                ArrayList arrayList5 = this.f5686s;
                if (z13) {
                    moviePlayerActivity.M0 = i10;
                    if (i10 == 0) {
                        moviePlayerActivity.y(null, 3);
                        return;
                    } else {
                        moviePlayerActivity.y((TrackInfoObj) arrayList5.get(i10), 3);
                        return;
                    }
                }
                moviePlayerActivity.N0 = i10;
                if (i10 == 0) {
                    moviePlayerActivity.y(null, 1);
                    return;
                } else {
                    moviePlayerActivity.y((TrackInfoObj) arrayList5.get(i10), 1);
                    return;
                }
        }
    }
}
