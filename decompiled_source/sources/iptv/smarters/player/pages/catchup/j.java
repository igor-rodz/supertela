package iptv.smarters.player.pages.catchup;

import android.view.KeyEvent;
import android.view.View;
import iptv.smarters.player.pages.movie.MoviePlayerActivity;
import iptv.smarters.player.pages.series.SeriesPlayerActivity;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements View.OnKeyListener {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5502q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ f.j f5503r;

    public /* synthetic */ j(f.j jVar, int i10) {
        this.f5502q = i10;
        this.f5503r = jVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        int i11 = this.f5502q;
        f.j jVar = this.f5503r;
        switch (i11) {
            case 0:
                CatchUpPlayerActivity catchUpPlayerActivity = (CatchUpPlayerActivity) jVar;
                int i12 = CatchUpPlayerActivity.f5455t0;
                catchUpPlayerActivity.getClass();
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                if (i10 == 21) {
                    catchUpPlayerActivity.B(30);
                } else {
                    if (i10 != 22) {
                        return false;
                    }
                    catchUpPlayerActivity.A(30);
                }
                return true;
            case 1:
                SeriesPlayerActivity seriesPlayerActivity = (SeriesPlayerActivity) jVar;
                int i13 = SeriesPlayerActivity.f5607b1;
                seriesPlayerActivity.getClass();
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                if (i10 == 21) {
                    seriesPlayerActivity.K(30);
                } else {
                    if (i10 != 22) {
                        return false;
                    }
                    seriesPlayerActivity.J(30);
                }
                return true;
            default:
                MoviePlayerActivity moviePlayerActivity = (MoviePlayerActivity) jVar;
                int i14 = MoviePlayerActivity.U0;
                moviePlayerActivity.getClass();
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                if (i10 == 21) {
                    moviePlayerActivity.E(30);
                } else {
                    if (i10 != 22) {
                        return false;
                    }
                    moviePlayerActivity.D(30);
                }
                return true;
        }
    }
}
