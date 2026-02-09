package iptv.smarters.player.pages.series;

import android.util.Log;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import v7.g0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class s implements t1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SeriesMobilePlayerActivity f5690a;

    public s(SeriesMobilePlayerActivity seriesMobilePlayerActivity) {
        this.f5690a = seriesMobilePlayerActivity;
    }

    @Override // t1.c
    public final void a(String str) {
        this.f5690a.L0 = str;
    }

    @Override // t1.c
    public final void b(t1.b bVar, int i10, long j8, long j10) {
        if (j10 > 0) {
            this.f5690a.N0 = android.support.v4.media.session.a.s(new StringBuilder(), j10 / 1000, " Kb/s");
        }
    }

    @Override // t1.c
    public final void c() {
        Log.d("ExoPlayer", "DRM Session Acquired");
        int i10 = SeriesMobilePlayerActivity.R0;
        SeriesMobilePlayerActivity seriesMobilePlayerActivity = this.f5690a;
        g0 listIterator = seriesMobilePlayerActivity.O.getCurrentTracks().getGroups().listIterator(0);
        while (listIterator.hasNext()) {
            DrmInitData drmInitData = ((Tracks.Group) listIterator.next()).getTrackFormat(0).drmInitData;
            if (drmInitData != null) {
                seriesMobilePlayerActivity.M0 = drmInitData.schemeType;
            }
        }
    }

    @Override // t1.c
    public final void onVideoSizeChanged(VideoSize videoSize) {
        this.f5690a.K0 = videoSize.width + "x" + videoSize.height;
    }
}
