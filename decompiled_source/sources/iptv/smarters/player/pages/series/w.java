package iptv.smarters.player.pages.series;

import android.util.Log;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import v7.g0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class w implements t1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SeriesPlayerActivity f5696a;

    public w(SeriesPlayerActivity seriesPlayerActivity) {
        this.f5696a = seriesPlayerActivity;
    }

    @Override // t1.c
    public final void a(String str) {
        SeriesPlayerActivity seriesPlayerActivity = this.f5696a;
        seriesPlayerActivity.W0 = str;
        seriesPlayerActivity.f5608a0.setText(str);
    }

    @Override // t1.c
    public final void b(t1.b bVar, int i10, long j8, long j10) {
        if (j10 > 0) {
            long j11 = j10 / 1000;
            String s2 = android.support.v4.media.session.a.s(new StringBuilder(), j11, " Kb/s");
            SeriesPlayerActivity seriesPlayerActivity = this.f5696a;
            seriesPlayerActivity.Y0 = s2;
            seriesPlayerActivity.Z.setText(j11 + " Kb/s");
        }
    }

    @Override // t1.c
    public final void c() {
        Log.d("ExoPlayer", "DRM Session Acquired");
        int i10 = SeriesPlayerActivity.f5607b1;
        SeriesPlayerActivity seriesPlayerActivity = this.f5696a;
        g0 listIterator = seriesPlayerActivity.O.getCurrentTracks().getGroups().listIterator(0);
        while (listIterator.hasNext()) {
            DrmInitData drmInitData = ((Tracks.Group) listIterator.next()).getTrackFormat(0).drmInitData;
            if (drmInitData != null) {
                String str = drmInitData.schemeType;
                seriesPlayerActivity.X0 = str;
                seriesPlayerActivity.f5610b0.setText(str);
            }
        }
    }

    @Override // t1.c
    public final void onVideoSizeChanged(VideoSize videoSize) {
        String str = videoSize.width + "x" + videoSize.height;
        SeriesPlayerActivity seriesPlayerActivity = this.f5696a;
        seriesPlayerActivity.V0 = str;
        seriesPlayerActivity.f5623p0.setText(videoSize.width + "x" + videoSize.height);
    }
}
