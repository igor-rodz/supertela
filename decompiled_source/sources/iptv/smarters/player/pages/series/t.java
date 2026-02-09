package iptv.smarters.player.pages.series;

import androidx.fragment.app.k0;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import na.r0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class t implements Player.Listener {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ SeriesMobilePlayerActivity f5691q;

    public t(SeriesMobilePlayerActivity seriesMobilePlayerActivity) {
        this.f5691q = seriesMobilePlayerActivity;
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i10) {
        SeriesMobilePlayerActivity seriesMobilePlayerActivity = this.f5691q;
        if (i10 == 4) {
            seriesMobilePlayerActivity.E();
            if (seriesMobilePlayerActivity.f5605y0 < seriesMobilePlayerActivity.B0.size() - 1) {
                seriesMobilePlayerActivity.f5605y0++;
                seriesMobilePlayerActivity.E();
                seriesMobilePlayerActivity.C(seriesMobilePlayerActivity.f5605y0);
                return;
            } else {
                seriesMobilePlayerActivity.E();
                seriesMobilePlayerActivity.finish();
                return;
            }
        }
        if (i10 == 3) {
            seriesMobilePlayerActivity.w0 = 0;
            return;
        }
        if (i10 == 2) {
            int i11 = SeriesMobilePlayerActivity.R0;
            if (seriesMobilePlayerActivity.S.getVisibility() == 0) {
                seriesMobilePlayerActivity.C0.removeCallbacks(seriesMobilePlayerActivity.D0);
                seriesMobilePlayerActivity.B();
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        int i10 = playbackException.errorCode;
        SeriesMobilePlayerActivity seriesMobilePlayerActivity = this.f5691q;
        if (i10 == 1002) {
            seriesMobilePlayerActivity.E();
            long z9 = seriesMobilePlayerActivity.z(seriesMobilePlayerActivity.f5602t0);
            seriesMobilePlayerActivity.f5603v0 = z9;
            seriesMobilePlayerActivity.D(z9, seriesMobilePlayerActivity.f5599q0);
            return;
        }
        int i11 = seriesMobilePlayerActivity.w0;
        if (i11 > 3) {
            seriesMobilePlayerActivity.E();
            k0 p2 = seriesMobilePlayerActivity.p();
            p2.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(p2);
            androidx.fragment.app.t B = p2.B("fragment_error");
            if (B != null) {
                android.support.v4.media.session.a.x(aVar, B, null, false);
                return;
            }
            r0 U = r0.U(seriesMobilePlayerActivity.f5597o0.getPlay_back_error(), seriesMobilePlayerActivity.f5597o0.getPlay_back_error_description(), false);
            U.E0 = new r(seriesMobilePlayerActivity, 2);
            U.T(p2, "fragment_error");
            return;
        }
        seriesMobilePlayerActivity.w0 = i11 + 1;
        seriesMobilePlayerActivity.E();
        seriesMobilePlayerActivity.D(0L, seriesMobilePlayerActivity.f5599q0);
    }
}
