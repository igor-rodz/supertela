package iptv.smarters.player.pages.series;

import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.k0;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.ui.AspectRatioFrameLayout;
import androidx.media3.ui.PlayerView;
import io.realm.RealmQuery;
import io.realm.a0;
import iptv.smarters.player.R;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.base.view.LiveHorizontalGridView;
import iptv.smarters.player.base.view.SubtitleView;
import iptv.smarters.player.models.EpisodeModel;
import iptv.smarters.player.models.ResumeModel;
import iptv.smarters.player.models.Season;
import iptv.smarters.player.models.SubtitleLinkModel;
import iptv.smarters.player.models.SubtitleModel;
import iptv.smarters.player.models.TrackInfoObj;
import iptv.smarters.player.models.WordModels;
import java.util.ArrayList;
import java.util.List;
import k.e0;
import n1.c0;
import na.a1;
import na.j0;
import na.t0;
import na.x0;
import org.json.JSONObject;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class SeriesPlayerActivity extends iptv.smarters.player.base.n implements View.OnClickListener, View.OnFocusChangeListener, SeekBar.OnSeekBarChangeListener, ha.e, ha.f {

    /* renamed from: b1, reason: collision with root package name */
    public static final /* synthetic */ int f5607b1 = 0;
    public String C0;
    public int H0;
    public int I0;
    public List N0;
    public a0.a P0;
    public na.w Q0;
    public na.w R0;
    public j0 S0;
    public ga.p T0;
    public int U0;
    public ConstraintLayout V;
    public ImageView W;
    public ImageView X;
    public TextView Y;
    public TextView Z;

    /* renamed from: a0, reason: collision with root package name */
    public TextView f5608a0;

    /* renamed from: b0, reason: collision with root package name */
    public TextView f5610b0;

    /* renamed from: c0, reason: collision with root package name */
    public ImageButton f5611c0;

    /* renamed from: d0, reason: collision with root package name */
    public ImageButton f5612d0;

    /* renamed from: e0, reason: collision with root package name */
    public ImageButton f5613e0;

    /* renamed from: f0, reason: collision with root package name */
    public ImageButton f5614f0;
    public ImageButton g0;

    /* renamed from: h0, reason: collision with root package name */
    public ImageButton f5615h0;

    /* renamed from: i0, reason: collision with root package name */
    public ImageButton f5616i0;

    /* renamed from: j0, reason: collision with root package name */
    public ImageButton f5617j0;

    /* renamed from: k0, reason: collision with root package name */
    public ImageButton f5618k0;

    /* renamed from: l0, reason: collision with root package name */
    public ImageButton f5619l0;

    /* renamed from: m0, reason: collision with root package name */
    public TextView f5620m0;

    /* renamed from: n0, reason: collision with root package name */
    public TextView f5621n0;

    /* renamed from: o0, reason: collision with root package name */
    public TextView f5622o0;

    /* renamed from: p0, reason: collision with root package name */
    public TextView f5623p0;

    /* renamed from: q0, reason: collision with root package name */
    public ImageView f5624q0;

    /* renamed from: r0, reason: collision with root package name */
    public ImageView f5625r0;

    /* renamed from: s0, reason: collision with root package name */
    public SeekBar f5626s0;

    /* renamed from: t0, reason: collision with root package name */
    public TextView f5627t0;
    public LiveHorizontalGridView u0;

    /* renamed from: v0, reason: collision with root package name */
    public ViewSwitcher f5628v0;
    public z w0;

    /* renamed from: x0, reason: collision with root package name */
    public WordModels f5629x0 = new WordModels();

    /* renamed from: y0, reason: collision with root package name */
    public String f5630y0 = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: z0, reason: collision with root package name */
    public String f5631z0 = MediaItem.DEFAULT_MEDIA_ID;
    public String A0 = MediaItem.DEFAULT_MEDIA_ID;
    public String B0 = MediaItem.DEFAULT_MEDIA_ID;
    public String D0 = MediaItem.DEFAULT_MEDIA_ID;
    public long E0 = 0;
    public int F0 = 0;
    public int G0 = 0;
    public int J0 = 0;
    public int K0 = 0;
    public int L0 = 0;
    public int M0 = 1;
    public final Handler O0 = new Handler();
    public String V0 = "1920x1080";
    public String W0 = MediaItem.DEFAULT_MEDIA_ID;
    public String X0 = MediaItem.DEFAULT_MEDIA_ID;
    public String Y0 = MediaItem.DEFAULT_MEDIA_ID;
    public String Z0 = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: a1, reason: collision with root package name */
    public final androidx.activity.i f5609a1 = new androidx.activity.i(17, this);

    public final boolean A() {
        if (!this.f5616i0.hasFocus() && !this.f5617j0.hasFocus() && !this.f5615h0.hasFocus() && !this.f5618k0.hasFocus() && !this.X.hasFocus()) {
            return false;
        }
        return true;
    }

    public final long B(String str) {
        List a02 = this.w0.a0();
        for (int i10 = 0; i10 < a02.size(); i10++) {
            if (((ResumeModel) a02.get(i10)).getName().equalsIgnoreCase(str)) {
                return ((ResumeModel) a02.get(i10)).getLast_position();
            }
        }
        return 0L;
    }

    public final ArrayList C(int i10) {
        String stringDefaultAlt;
        boolean z9;
        Tracks currentTracks = this.O.getCurrentTracks();
        ArrayList arrayList = new ArrayList();
        WordModels wordModels = this.f5629x0;
        if (i10 != 1) {
            stringDefaultAlt = wordModels.getStringDefault();
        } else {
            stringDefaultAlt = wordModels.getStringDefaultAlt();
        }
        arrayList.add(new TrackInfoObj("default", stringDefaultAlt, "Default", -1, -1));
        for (int i11 = 0; i11 < currentTracks.getGroups().size(); i11++) {
            Tracks.Group group = (Tracks.Group) currentTracks.getGroups().get(i11);
            if (group.getType() == i10) {
                int i12 = 0;
                while (i12 < group.length) {
                    Format trackFormat = group.getTrackFormat(i12);
                    String str = trackFormat.language;
                    if (i10 == 3) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    int i13 = i12;
                    arrayList.add(new TrackInfoObj(str, ja.c.m(str, z9), trackFormat.label, i11, i13));
                    i12 = i13 + 1;
                }
            }
        }
        return arrayList;
    }

    public final void D() {
        if (this.V.getVisibility() == 0) {
            this.f5628v0.showPrevious();
        }
        this.S.setVisibility(8);
    }

    public final void E() {
        this.U0 = 10;
        a0.a aVar = new a0.a(12, this);
        this.P0 = aVar;
        aVar.run();
    }

    public final void F(int i10) {
        String stream_icon;
        this.f5626s0.setProgress(0);
        this.f5630y0 = ((EpisodeModel) this.N0.get(i10)).getTitle();
        this.C0 = this.A0 + this.B0 + this.f5630y0;
        this.f5622o0.setText(this.f5630y0);
        this.Y.setText(this.A0);
        EpisodeModel episodeModel = (EpisodeModel) this.N0.get(i10);
        if (this.w0.E()) {
            stream_icon = episodeModel.getStream_icon();
        } else if (episodeModel.getInfo() != null) {
            stream_icon = episodeModel.getInfo().getMovie_image();
        } else {
            stream_icon = episodeModel.getStream_icon();
        }
        if (stream_icon != null && !stream_icon.isEmpty()) {
            ((com.bumptech.glide.k) com.bumptech.glide.b.b(this).c(this).n(stream_icon).e(R.drawable.media_placeholder)).z(this.W);
        } else {
            ((com.bumptech.glide.k) com.bumptech.glide.b.b(this).c(this).m(Integer.valueOf(R.drawable.media_placeholder)).e(R.drawable.media_placeholder)).z(this.W);
        }
        if (this.w0.E()) {
            this.f5631z0 = ((EpisodeModel) this.N0.get(i10)).getUrl();
        } else {
            this.f5631z0 = iptv.smarters.player.base.helper.d.e(this.w0.b0(), this.w0.j0(), this.w0.U(), ((EpisodeModel) this.N0.get(i10)).getId(), ((EpisodeModel) this.N0.get(i10)).getContainer_extension());
        }
        long B = B(this.C0);
        this.E0 = B;
        if (B != 0) {
            D();
            k0 p2 = p();
            p2.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(p2);
            androidx.fragment.app.t B2 = p2.B("fragment_resume");
            if (B2 != null) {
                android.support.v4.media.session.a.x(aVar, B2, null, false);
                return;
            }
            na.w U = na.w.U(this.f5629x0.getResume(), this.f5629x0.getResume_plyaback_from_ast_position(), this.f5629x0.getStr_yes(), this.f5629x0.getNo());
            this.Q0 = U;
            U.E0 = new v(this, 0);
            U.T(p2, "fragment_resume");
            return;
        }
        L();
        H(0L, this.f5631z0);
    }

    public final void G() {
        if (this.H0 < this.N0.size() - 1) {
            this.H0++;
            I();
            F(this.H0);
        } else {
            I();
            finish();
        }
    }

    public final void H(long j8, String str) {
        TrackSelectionParameters build;
        androidx.activity.i iVar = this.f5609a1;
        Handler handler = this.O0;
        try {
            ExoPlayer exoPlayer = this.O;
            if (exoPlayer != null) {
                exoPlayer.release();
            }
            String o10 = c0.o(c0.I(Uri.parse(str)));
            MediaItem.Builder builder = new MediaItem.Builder();
            builder.setUri(Uri.parse(str)).setMediaMetadata(new MediaMetadata.Builder().setTitle("title").build()).setMimeType(o10);
            MediaItem build2 = builder.build();
            if (this.w0.e0()) {
                build = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, false).setPreferredTextLanguage(this.w0.J()).build();
            } else {
                build = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, true).build();
            }
            ExoPlayer.Builder builder2 = new ExoPlayer.Builder(this);
            x1.h hVar = new x1.h();
            hVar.f12737d = ja.a.d(this, this.w0.I());
            DataSource.Factory b4 = ja.a.b(this, this.w0.I());
            androidx.media3.exoplayer.source.s sVar = new androidx.media3.exoplayer.source.s(this);
            sVar.f(b4);
            sVar.g(hVar);
            ExoPlayer build3 = builder2.setMediaSourceFactory(sVar).setRenderersFactory(ja.a.a(this, true)).build();
            this.O = build3;
            build3.setTrackSelectionParameters(build);
            this.O.addListener(new x(this));
            this.O.addAnalyticsListener(new w(this));
            this.O.setAudioAttributes(AudioAttributes.DEFAULT, true);
            this.O.setPlayWhenReady(true);
            this.P.setPlayer(this.O);
            this.O.setMediaItem(build2);
            this.O.prepare();
            this.O.play();
            if (j8 != 0) {
                this.O.seekTo(j8);
            }
            handler.removeCallbacks(iVar);
            handler.postDelayed(iVar, 100L);
        } catch (Exception unused) {
        }
    }

    public final void I() {
        if (this.O != null) {
            this.w0.a0().removeIf(new u(this.C0, 0));
            if (this.O.getCurrentPosition() > 120000 && this.O.getCurrentPosition() + Renderer.DEFAULT_DURATION_TO_PROGRESS_US < this.O.getDuration()) {
                ResumeModel resumeModel = new ResumeModel();
                resumeModel.setStream_id(this.Z0);
                resumeModel.setName(this.C0);
                resumeModel.setLast_position(this.O.getCurrentPosition());
                resumeModel.setPro((int) ((this.O.getCurrentPosition() * 100) / this.O.getDuration()));
                List a02 = this.w0.a0();
                a02.add(0, resumeModel);
                this.w0.A0(a02);
            }
            this.O.stop();
            this.O.release();
            this.O = null;
        }
    }

    public final void J(int i10) {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer != null) {
            long currentPosition = exoPlayer.getCurrentPosition();
            long duration = this.O.getDuration();
            int i11 = this.G0 + i10;
            this.G0 = i11;
            long j8 = i11 * 1000;
            if (duration < j8) {
                this.O.seekTo(duration - 10);
            } else {
                this.O.seekTo(j8 + currentPosition);
            }
            this.G0 = 0;
            Handler handler = this.O0;
            androidx.activity.i iVar = this.f5609a1;
            handler.removeCallbacks(iVar);
            handler.postDelayed(iVar, 100L);
        }
    }

    public final void K(int i10) {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer != null) {
            long currentPosition = exoPlayer.getCurrentPosition();
            int i11 = this.G0 + i10;
            this.G0 = i11;
            long j8 = i11 * 1000;
            if (currentPosition < j8) {
                this.O.seekTo(1L);
            } else {
                this.O.seekTo(currentPosition - j8);
            }
            this.G0 = 0;
            Handler handler = this.O0;
            androidx.activity.i iVar = this.f5609a1;
            handler.removeCallbacks(iVar);
            handler.postDelayed(iVar, 100L);
        }
    }

    public final void L() {
        this.S.setVisibility(0);
        this.u0.setFocusable(false);
        this.f5613e0.requestFocus();
        this.O0.removeCallbacks(this.P0);
        E();
    }

    public final void M() {
        k0 p2 = p();
        androidx.fragment.app.a b4 = e0.b(p2, p2);
        androidx.fragment.app.t B = p2.B("fragment_exit");
        if (B != null) {
            android.support.v4.media.session.a.x(b4, B, null, false);
            return;
        }
        na.w U = na.w.U(this.f5629x0.getStop_playback(), this.f5629x0.getPlayback_description(), this.f5629x0.getStr_yes(), this.f5629x0.getNo());
        this.R0 = U;
        U.E0 = new v(this, 1);
        U.T(p2, "fragment_exit");
    }

    public final void N(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("Default");
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(ja.c.m(((SubtitleModel.DataModel) obj).getAttributesModel().getLanguage(), true));
        }
        k0 p2 = p();
        androidx.fragment.app.a b4 = e0.b(p2, p2);
        androidx.fragment.app.t B = p2.B("fragment_subtitle");
        if (B != null) {
            android.support.v4.media.session.a.x(b4, B, null, false);
        } else {
            x0.U(this, arrayList2, this.K0, true, new androidx.media3.exoplayer.source.n(this, 7, arrayList)).T(p2, "fragment_subtitle");
        }
    }

    public final void O(ArrayList arrayList, boolean z9) {
        int i10;
        k0 p2 = p();
        androidx.fragment.app.a b4 = e0.b(p2, p2);
        androidx.fragment.app.t B = p2.B("fragment_subtitle");
        if (B != null) {
            android.support.v4.media.session.a.x(b4, B, null, false);
            return;
        }
        ArrayList n6 = ja.c.n(arrayList);
        if (z9) {
            i10 = this.K0;
        } else {
            i10 = this.L0;
        }
        x0.U(this, n6, i10, z9, new q(this, z9, arrayList, 1)).T(p2, "fragment_subtitle");
    }

    @Override // ha.e
    public final void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                SubtitleModel subtitleModel = (SubtitleModel) new com.google.gson.j().c(jSONObject.toString(), new t9.a(SubtitleModel.class));
                if (!subtitleModel.getDataModels().isEmpty()) {
                    N(iptv.smarters.player.base.helper.d.h(subtitleModel.getDataModels()));
                    return;
                } else {
                    Toast.makeText(getApplicationContext(), this.f5629x0.getNo_subtitle(), 1).show();
                    return;
                }
            } catch (Exception unused) {
                e0.j(this.f5629x0, getApplicationContext(), 1);
                return;
            }
        }
        e0.j(this.f5629x0, getApplicationContext(), 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0145, code lost:
    
        if (r6.J0 == 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x014e, code lost:
    
        if (r6.f5611c0.hasFocus() != false) goto L86;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x001f. Please report as an issue. */
    @Override // f.j, a0.j, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iptv.smarters.player.pages.series.SeriesPlayerActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // ha.f
    public final void g(JSONObject jSONObject) {
        if (jSONObject != null) {
            SubtitleLinkModel subtitleLinkModel = (SubtitleLinkModel) new com.google.gson.j().c(jSONObject.toString(), new t9.a(SubtitleLinkModel.class));
            if (this.O != null) {
                this.P.getSubtitleView().setVisibility(8);
                this.R.setVisibility(0);
                this.R.setPlayer(this.O);
                this.R.setSubSource(subtitleLinkModel.getLink());
                return;
            }
            return;
        }
        e0.j(this.f5629x0, getApplicationContext(), 1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String stream_icon;
        int id2 = view.getId();
        if (id2 == R.id.btn_opensub) {
            String str = this.D0;
            if (str != null && !str.isEmpty()) {
                ha.d dVar = new ha.d(1, false);
                dVar.B(iptv.smarters.player.base.r.f5401n + this.D0 + "&season_number=" + ((EpisodeModel) this.N0.get(this.H0)).getSeason() + "&episode_number=" + ((EpisodeModel) this.N0.get(this.H0)).getEpisode_num(), iptv.smarters.player.base.r.f5403p);
                dVar.f4809r = this;
                return;
            }
            e0.j(this.f5629x0, getApplicationContext(), 1);
            return;
        }
        if (id2 == R.id.btn_sub_setting) {
            k0 p2 = p();
            androidx.fragment.app.a b4 = e0.b(p2, p2);
            androidx.fragment.app.t B = p2.B("fragment_subtitle_setting");
            if (B != null) {
                android.support.v4.media.session.a.x(b4, B, null, false);
                return;
            }
            androidx.activity.d dVar2 = new androidx.activity.d(4, this);
            a1 a1Var = new a1();
            a1Var.A0 = this;
            a1Var.X0 = dVar2;
            a1Var.T(p2, "fragment_subtitle_setting");
            return;
        }
        if (id2 == R.id.btn_next) {
            G();
            return;
        }
        if (id2 == R.id.btn_previous) {
            int i10 = this.H0;
            if (i10 > 0) {
                this.H0 = i10 - 1;
                I();
                F(this.H0);
                return;
            }
            return;
        }
        Handler handler = this.O0;
        if (id2 == R.id.btn_rewind) {
            handler.removeCallbacks(this.P0);
            E();
            K(10);
            return;
        }
        if (id2 == R.id.btn_forward) {
            handler.removeCallbacks(this.P0);
            E();
            J(10);
            return;
        }
        if (id2 == R.id.btn_pip) {
            if (Build.VERSION.SDK_INT >= 26) {
                if (isInPictureInPictureMode()) {
                    finish();
                    return;
                } else {
                    x();
                    return;
                }
            }
            return;
        }
        if (id2 == R.id.btn_play) {
            ExoPlayer exoPlayer = this.O;
            if (exoPlayer != null) {
                if (exoPlayer.getPlayWhenReady()) {
                    this.O.setPlayWhenReady(false);
                    this.f5613e0.setImageResource(R.drawable.ic_play);
                    return;
                } else {
                    this.O.setPlayWhenReady(true);
                    this.f5613e0.setImageResource(R.drawable.ic_pause);
                    return;
                }
            }
            return;
        }
        if (id2 == R.id.btn_audio) {
            ArrayList C = C(1);
            if (C.size() > 1) {
                O(C, false);
                return;
            } else {
                Toast.makeText(getApplicationContext(), this.f5629x0.getNo_audio(), 1).show();
                return;
            }
        }
        if (id2 == R.id.btn_sub) {
            ArrayList C2 = C(3);
            if (C2.size() > 1) {
                O(C2, true);
                return;
            } else {
                e0.j(this.f5629x0, getApplicationContext(), 1);
                return;
            }
        }
        if (id2 == R.id.btn_resolution) {
            if (this.O != null) {
                k0 p8 = p();
                androidx.fragment.app.a b10 = e0.b(p8, p8);
                androidx.fragment.app.t B2 = p8.B("fragment_resolution");
                if (B2 != null) {
                    android.support.v4.media.session.a.x(b10, B2, null, false);
                    return;
                }
                ArrayList t3 = ja.c.t(this.f5629x0.getFill(), this.f5629x0.getStringDefaultAlt());
                int i11 = this.M0;
                androidx.media3.datasource.a aVar = new androidx.media3.datasource.a(13, this);
                t0 t0Var = new t0();
                t0Var.D0 = this;
                t0Var.A0 = t3;
                t0Var.G0 = i11;
                t0Var.H0 = aVar;
                t0Var.T(p8, "fragment_resolution");
                return;
            }
            return;
        }
        if (id2 == R.id.btn_info) {
            j0 j0Var = this.S0;
            if (j0Var != null && j0Var.p()) {
                this.S0.Q(false, false);
                return;
            }
            EpisodeModel episodeModel = (EpisodeModel) this.N0.get(this.H0);
            if (this.w0.E()) {
                stream_icon = episodeModel.getStream_icon();
            } else if (episodeModel.getInfo() != null) {
                stream_icon = episodeModel.getInfo().getMovie_image();
            } else {
                stream_icon = episodeModel.getStream_icon();
            }
            String str2 = stream_icon;
            String str3 = this.f5630y0;
            String plot = episodeModel.getInfo().getPlot();
            String str4 = this.V0;
            k0 p9 = p();
            androidx.fragment.app.a b11 = e0.b(p9, p9);
            androidx.fragment.app.t B3 = p9.B("fragment_info");
            if (B3 != null) {
                android.support.v4.media.session.a.x(b11, B3, null, false);
                return;
            }
            j0 U = j0.U(str3, plot, str2, str4, this.Y0, this.W0, this.X0);
            this.S0 = U;
            U.T(p9, "fragment_info");
            return;
        }
        if (id2 == R.id.btn_back) {
            M();
        }
    }

    @Override // iptv.smarters.player.base.n, f.j, androidx.activity.m, a0.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_series_player);
        ja.c.a(this);
        this.w0 = new z(this, 0);
        this.f5629x0 = iptv.smarters.player.base.helper.d.j(this);
        this.V = (ConstraintLayout) findViewById(R.id.ly_actions);
        this.Q = (AspectRatioFrameLayout) findViewById(R.id.video_surface_frame);
        PlayerView playerView = (PlayerView) findViewById(R.id.player_view);
        this.P = playerView;
        playerView.getSubtitleView().setApplyEmbeddedStyles(false);
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.subtitle_view);
        this.R = subtitleView;
        subtitleView.setVisibility(8);
        this.P.getSubtitleView().setStyle(new u3.c(Color.parseColor(this.w0.d0()), Color.parseColor(this.w0.c0()), 0, 0, 0, null));
        this.P.getSubtitleView().a(this.w0.f0());
        this.R.setTextSize(3, this.w0.f0());
        this.R.setBackgroundColor(Color.parseColor(this.w0.c0()));
        this.R.setTextColor(Color.parseColor(this.w0.d0()));
        this.S = (ConstraintLayout) findViewById(R.id.ly_control);
        this.f5619l0 = (ImageButton) findViewById(R.id.btn_back);
        this.f5611c0 = (ImageButton) findViewById(R.id.btn_previous);
        this.f5612d0 = (ImageButton) findViewById(R.id.btn_rewind);
        this.f5613e0 = (ImageButton) findViewById(R.id.btn_play);
        this.f5614f0 = (ImageButton) findViewById(R.id.btn_forward);
        this.g0 = (ImageButton) findViewById(R.id.btn_next);
        this.f5615h0 = (ImageButton) findViewById(R.id.btn_sub);
        ImageButton imageButton = (ImageButton) findViewById(R.id.btn_opensub);
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.btn_sub_setting);
        this.f5616i0 = (ImageButton) findViewById(R.id.btn_info);
        this.f5617j0 = (ImageButton) findViewById(R.id.btn_audio);
        this.f5618k0 = (ImageButton) findViewById(R.id.btn_resolution);
        this.f5623p0 = (TextView) findViewById(R.id.txt_resolution);
        this.f5620m0 = (TextView) findViewById(R.id.txt_start_time);
        this.f5621n0 = (TextView) findViewById(R.id.txt_end_time);
        this.f5622o0 = (TextView) findViewById(R.id.txt_name);
        this.f5627t0 = (TextView) findViewById(R.id.txt_season);
        this.f5624q0 = (ImageView) findViewById(R.id.image_rewind);
        this.f5625r0 = (ImageView) findViewById(R.id.image_forward);
        this.u0 = (LiveHorizontalGridView) findViewById(R.id.recycler_episodes);
        this.W = (ImageView) findViewById(R.id.stream_image);
        this.Y = (TextView) findViewById(R.id.txt_group);
        this.Z = (TextView) findViewById(R.id.txt_bitrate);
        this.f5608a0 = (TextView) findViewById(R.id.txt_decoder);
        this.f5610b0 = (TextView) findViewById(R.id.txt_drm);
        this.f5628v0 = (ViewSwitcher) findViewById(R.id.view_switcher);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f5626s0 = seekBar;
        seekBar.setMax(100);
        this.f5626s0.setOnSeekBarChangeListener(this);
        this.f5626s0.setOnKeyListener(new iptv.smarters.player.pages.catchup.j(this, 1));
        ImageView imageView = (ImageView) findViewById(R.id.btn_pip);
        this.X = imageView;
        imageView.setOnClickListener(this);
        this.f5619l0.setOnClickListener(this);
        this.f5612d0.setOnClickListener(this);
        this.f5613e0.setOnClickListener(this);
        this.f5614f0.setOnClickListener(this);
        this.f5615h0.setOnClickListener(this);
        imageButton.setOnClickListener(this);
        imageButton2.setOnClickListener(this);
        this.f5616i0.setOnClickListener(this);
        this.f5617j0.setOnClickListener(this);
        this.f5618k0.setOnClickListener(this);
        this.f5619l0.setOnFocusChangeListener(this);
        this.f5612d0.setOnFocusChangeListener(this);
        this.f5613e0.setOnFocusChangeListener(this);
        this.f5614f0.setOnFocusChangeListener(this);
        this.f5615h0.setOnFocusChangeListener(this);
        this.f5616i0.setOnFocusChangeListener(this);
        this.f5617j0.setOnFocusChangeListener(this);
        this.f5618k0.setOnFocusChangeListener(this);
        this.g0.setOnFocusChangeListener(this);
        this.f5611c0.setOnFocusChangeListener(this);
        this.g0.setOnClickListener(this);
        this.f5611c0.setOnClickListener(this);
        this.Z0 = getIntent().getStringExtra("stream_id");
        this.H0 = getIntent().getIntExtra("position", 0);
        this.I0 = getIntent().getIntExtra("season_pos", 0);
        this.A0 = getIntent().getStringExtra("series_name");
        this.B0 = getIntent().getStringExtra("season_name");
        this.D0 = getIntent().getStringExtra("tmdb_id");
        if (this.w0.E()) {
            z E0 = z.E0(this);
            String str = this.A0;
            String str2 = this.B0;
            RealmQuery I = ((a0) E0.f5361b).I(EpisodeModel.class);
            I.e("series_name", str);
            I.e("season_name", str2);
            ArrayList arrayList = new ArrayList(I.f());
            this.N0 = arrayList;
            if (arrayList.isEmpty()) {
                this.N0 = ((Season) z.E0(this).t(this.A0).get(0)).getEpisodeModels();
            }
        } else {
            this.N0 = this.w0.A();
        }
        this.f5627t0.setText(this.B0);
        new ArrayList();
        bc.c cVar = new bc.c(4, this);
        ga.p pVar = new ga.p(0);
        pVar.h = this;
        pVar.f4507f = -1;
        pVar.f4508i = cVar;
        this.T0 = pVar;
        List list = this.N0;
        int i10 = this.I0;
        pVar.f4506e = list;
        pVar.g = i10;
        pVar.d();
        this.u0.setNumRows(1);
        this.u0.setLoop(false);
        this.u0.setPreserveFocusAfterLayout(true);
        this.u0.setAdapter(this.T0);
        F(this.H0);
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z9) {
        if (z9) {
            this.O0.removeCallbacks(this.P0);
            E();
        }
    }

    @Override // f.j, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (c0.f8036a <= 23) {
            PlayerView playerView = this.P;
            if (playerView != null) {
                playerView.f();
            }
            I();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z9) {
        if (this.O != null && z9) {
            seekBar.setProgress(i10);
            long duration = (int) ((this.O.getDuration() * i10) / 100);
            this.O.seekTo(duration);
            this.f5620m0.setText(ja.c.y(duration, false, false));
        }
    }

    @Override // f.j, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (c0.f8036a > 23) {
            PlayerView playerView = this.P;
            if (playerView != null) {
                playerView.f();
            }
            I();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        if (this.O != null && seekBar.getId() == R.id.seekBar) {
            this.O0.removeCallbacks(this.f5609a1);
            long z9 = ja.c.z(seekBar.getProgress(), this.O.getDuration());
            this.O.seekTo(z9);
            this.f5620m0.setText(ja.c.y(z9, false, false));
        }
    }

    public final void y(TrackInfoObj trackInfoObj, int i10) {
        if (trackInfoObj == null) {
            if (i10 == 3) {
                ExoPlayer exoPlayer = this.O;
                exoPlayer.setTrackSelectionParameters(exoPlayer.getTrackSelectionParameters().buildUpon().setTrackTypeDisabled(i10, true).build());
                return;
            } else {
                ExoPlayer exoPlayer2 = this.O;
                exoPlayer2.setTrackSelectionParameters(exoPlayer2.getTrackSelectionParameters().buildUpon().clearOverridesOfType(i10).build());
                return;
            }
        }
        Tracks currentTracks = this.O.getCurrentTracks();
        TrackSelectionParameters.Builder buildUpon = this.O.getTrackSelectionParameters().buildUpon();
        if (i10 == 3) {
            buildUpon.setTrackTypeDisabled(3, false);
            this.R.setVisibility(8);
            this.P.getSubtitleView().setVisibility(0);
        }
        Tracks.Group group = (Tracks.Group) currentTracks.getGroups().get(trackInfoObj.getTrackIndex());
        if (group.getType() == i10) {
            buildUpon.setOverrideForType(new TrackSelectionOverride(group.getMediaTrackGroup(), trackInfoObj.getFormatIndex()));
        }
        this.O.setTrackSelectionParameters(buildUpon.build());
    }

    public final boolean z() {
        if (!this.f5611c0.hasFocus() && !this.f5612d0.hasFocus() && !this.f5613e0.hasFocus() && !this.f5614f0.hasFocus() && !this.g0.hasFocus()) {
            return false;
        }
        return true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }
}
