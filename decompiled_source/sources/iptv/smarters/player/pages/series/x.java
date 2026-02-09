package iptv.smarters.player.pages.series;

import androidx.fragment.app.k0;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import na.r0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class x implements Player.Listener {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ SeriesPlayerActivity f5697q;

    public x(SeriesPlayerActivity seriesPlayerActivity) {
        this.f5697q = seriesPlayerActivity;
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i10) {
        SeriesPlayerActivity seriesPlayerActivity = this.f5697q;
        if (i10 == 4) {
            seriesPlayerActivity.I();
            seriesPlayerActivity.G();
            return;
        }
        if (i10 == 3) {
            seriesPlayerActivity.F0 = 0;
            seriesPlayerActivity.f5624q0.setVisibility(8);
            seriesPlayerActivity.f5625r0.setVisibility(8);
        } else if (i10 == 2) {
            int i11 = SeriesPlayerActivity.f5607b1;
            if (seriesPlayerActivity.S.getVisibility() == 0) {
                seriesPlayerActivity.O0.removeCallbacks(seriesPlayerActivity.P0);
                seriesPlayerActivity.E();
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        int i10 = playbackException.errorCode;
        SeriesPlayerActivity seriesPlayerActivity = this.f5697q;
        if (i10 == 1002) {
            seriesPlayerActivity.f5625r0.setVisibility(8);
            seriesPlayerActivity.f5624q0.setVisibility(8);
            seriesPlayerActivity.I();
            long B = seriesPlayerActivity.B(seriesPlayerActivity.C0);
            seriesPlayerActivity.E0 = B;
            seriesPlayerActivity.H(B, seriesPlayerActivity.f5631z0);
            return;
        }
        int i11 = seriesPlayerActivity.F0;
        if (i11 > 3) {
            seriesPlayerActivity.I();
            k0 p2 = seriesPlayerActivity.p();
            p2.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(p2);
            androidx.fragment.app.t B2 = p2.B("fragment_error");
            if (B2 != null) {
                android.support.v4.media.session.a.x(aVar, B2, null, false);
                return;
            }
            r0 U = r0.U(seriesPlayerActivity.f5629x0.getPlay_back_error(), seriesPlayerActivity.f5629x0.getPlay_back_error_description(), false);
            U.E0 = new v(seriesPlayerActivity, 2);
            U.T(p2, "fragment_error");
            return;
        }
        seriesPlayerActivity.F0 = i11 + 1;
        seriesPlayerActivity.I();
        seriesPlayerActivity.H(0L, seriesPlayerActivity.f5631z0);
    }
}
