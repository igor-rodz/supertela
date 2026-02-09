package iptv.smarters.player.pages.catchup;

import androidx.fragment.app.k0;
import androidx.fragment.app.t;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import na.r0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class m implements Player.Listener {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ CatchUpPlayerActivity f5506q;

    public m(CatchUpPlayerActivity catchUpPlayerActivity) {
        this.f5506q = catchUpPlayerActivity;
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i10) {
        CatchUpPlayerActivity catchUpPlayerActivity = this.f5506q;
        if (i10 == 4) {
            int i11 = CatchUpPlayerActivity.f5455t0;
            catchUpPlayerActivity.z();
            catchUpPlayerActivity.y(catchUpPlayerActivity.f5467m0);
        } else if (i10 == 3) {
            catchUpPlayerActivity.f5466l0 = 0;
            catchUpPlayerActivity.f5458c0.setVisibility(8);
            catchUpPlayerActivity.f5459d0.setVisibility(8);
        } else if (i10 == 2 && catchUpPlayerActivity.S.getVisibility() == 0) {
            catchUpPlayerActivity.g0.removeCallbacks(catchUpPlayerActivity.f5462h0);
            catchUpPlayerActivity.w();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        int i10 = playbackException.errorCode;
        CatchUpPlayerActivity catchUpPlayerActivity = this.f5506q;
        if (i10 == 1002) {
            catchUpPlayerActivity.f5458c0.setVisibility(8);
            catchUpPlayerActivity.f5459d0.setVisibility(8);
            catchUpPlayerActivity.z();
            catchUpPlayerActivity.y(catchUpPlayerActivity.f5467m0);
            return;
        }
        int i11 = catchUpPlayerActivity.f5466l0;
        if (i11 > 2) {
            catchUpPlayerActivity.z();
            k0 p2 = catchUpPlayerActivity.p();
            p2.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(p2);
            t B = p2.B("fragment_error");
            if (B != null) {
                android.support.v4.media.session.a.x(aVar, B, null, false);
                return;
            }
            r0 U = r0.U(catchUpPlayerActivity.f5471q0.getPlay_back_error(), catchUpPlayerActivity.f5471q0.getPlay_back_error_description(), false);
            U.E0 = new l(catchUpPlayerActivity, 0);
            U.T(p2, "fragment_error");
            return;
        }
        catchUpPlayerActivity.f5466l0 = i11 + 1;
        catchUpPlayerActivity.z();
        catchUpPlayerActivity.y(catchUpPlayerActivity.f5467m0);
    }
}
