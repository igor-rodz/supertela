package iptv.smarters.player.pages.series;

import android.content.Intent;
import android.graphics.Color;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.k0;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.MimeTypes;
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
import iptv.smarters.player.base.view.SubtitleView;
import iptv.smarters.player.models.EpisodeModel;
import iptv.smarters.player.models.ResumeModel;
import iptv.smarters.player.models.Season;
import iptv.smarters.player.models.SubtitleLinkModel;
import iptv.smarters.player.models.SubtitleModel;
import iptv.smarters.player.models.TrackInfoObj;
import iptv.smarters.player.models.WordModels;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k.e0;
import n1.c0;
import na.a1;
import na.j0;
import na.x0;
import org.apache.hc.core5.http2.frame.FrameConsts;
import org.json.JSONObject;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class SeriesMobilePlayerActivity extends iptv.smarters.player.base.n implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, ha.e, ha.f {
    public static final /* synthetic */ int R0 = 0;
    public List B0;
    public a0.a D0;
    public na.w E0;
    public na.w F0;
    public j0 G0;
    public na.t H0;
    public int P0;
    public ImageButton V;
    public ImageButton W;
    public ImageButton X;
    public ImageButton Y;
    public ImageButton Z;

    /* renamed from: a0, reason: collision with root package name */
    public ImageButton f5584a0;

    /* renamed from: b0, reason: collision with root package name */
    public ImageButton f5585b0;

    /* renamed from: c0, reason: collision with root package name */
    public ImageButton f5586c0;

    /* renamed from: d0, reason: collision with root package name */
    public ImageButton f5587d0;

    /* renamed from: e0, reason: collision with root package name */
    public TextView f5588e0;

    /* renamed from: f0, reason: collision with root package name */
    public TextView f5589f0;
    public TextView g0;

    /* renamed from: h0, reason: collision with root package name */
    public View f5590h0;

    /* renamed from: i0, reason: collision with root package name */
    public SeekBar f5591i0;

    /* renamed from: j0, reason: collision with root package name */
    public SeekBar f5592j0;

    /* renamed from: k0, reason: collision with root package name */
    public SeekBar f5593k0;

    /* renamed from: l0, reason: collision with root package name */
    public AudioManager f5594l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f5595m0;

    /* renamed from: n0, reason: collision with root package name */
    public z f5596n0;

    /* renamed from: p0, reason: collision with root package name */
    public String f5598p0;

    /* renamed from: q0, reason: collision with root package name */
    public String f5599q0;

    /* renamed from: r0, reason: collision with root package name */
    public String f5600r0;

    /* renamed from: s0, reason: collision with root package name */
    public String f5601s0;

    /* renamed from: t0, reason: collision with root package name */
    public String f5602t0;

    /* renamed from: y0, reason: collision with root package name */
    public int f5605y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f5606z0;

    /* renamed from: o0, reason: collision with root package name */
    public WordModels f5597o0 = new WordModels();
    public String u0 = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: v0, reason: collision with root package name */
    public long f5603v0 = 0;
    public int w0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public int f5604x0 = 0;
    public boolean A0 = false;
    public final Handler C0 = new Handler();
    public int I0 = 0;
    public int J0 = 0;
    public String K0 = "1920x1080";
    public String L0 = MediaItem.DEFAULT_MEDIA_ID;
    public String M0 = MediaItem.DEFAULT_MEDIA_ID;
    public String N0 = MediaItem.DEFAULT_MEDIA_ID;
    public String O0 = MediaItem.DEFAULT_MEDIA_ID;
    public final androidx.activity.i Q0 = new androidx.activity.i(16, this);

    public final ArrayList A(int i10) {
        String stringDefaultAlt;
        boolean z9;
        Tracks currentTracks = this.O.getCurrentTracks();
        ArrayList arrayList = new ArrayList();
        WordModels wordModels = this.f5597o0;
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

    public final void B() {
        this.P0 = 10;
        a0.a aVar = new a0.a(11, this);
        this.D0 = aVar;
        aVar.run();
    }

    public final void C(int i10) {
        this.f5591i0.setProgress(0);
        this.f5598p0 = ((EpisodeModel) this.B0.get(i10)).getTitle();
        this.f5602t0 = this.f5600r0 + this.f5601s0 + this.f5598p0;
        this.g0.setText(this.f5598p0);
        if (this.f5596n0.E()) {
            this.f5599q0 = ((EpisodeModel) this.B0.get(i10)).getUrl();
        } else {
            this.f5599q0 = iptv.smarters.player.base.helper.d.e(this.f5596n0.b0(), this.f5596n0.j0(), this.f5596n0.U(), ((EpisodeModel) this.B0.get(i10)).getId(), ((EpisodeModel) this.B0.get(i10)).getContainer_extension());
        }
        long z9 = z(this.f5602t0);
        this.f5603v0 = z9;
        if (z9 != 0) {
            this.S.setVisibility(8);
            k0 p2 = p();
            p2.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(p2);
            androidx.fragment.app.t B = p2.B("fragment_resume");
            if (B != null) {
                android.support.v4.media.session.a.x(aVar, B, null, false);
                return;
            }
            na.w U = na.w.U(this.f5597o0.getResume(), this.f5597o0.getResume_plyaback_from_ast_position(), this.f5597o0.getStr_yes(), this.f5597o0.getNo());
            this.E0 = U;
            U.E0 = new r(this, 0);
            U.T(p2, "fragment_resume");
            return;
        }
        this.S.setVisibility(0);
        this.W.requestFocus();
        D(0L, this.f5599q0);
        this.C0.removeCallbacks(this.D0);
        B();
    }

    public final void D(long j8, String str) {
        TrackSelectionParameters build;
        androidx.activity.i iVar = this.Q0;
        Handler handler = this.C0;
        try {
            ExoPlayer exoPlayer = this.O;
            if (exoPlayer != null) {
                exoPlayer.release();
            }
            String o10 = c0.o(c0.I(Uri.parse(str)));
            MediaItem.Builder builder = new MediaItem.Builder();
            builder.setUri(Uri.parse(str)).setMediaMetadata(new MediaMetadata.Builder().setTitle("title").build()).setMimeType(o10);
            MediaItem build2 = builder.build();
            if (this.f5596n0.e0()) {
                build = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, false).setPreferredTextLanguage(this.f5596n0.J()).build();
            } else {
                build = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, true).build();
            }
            ExoPlayer.Builder builder2 = new ExoPlayer.Builder(this);
            x1.h hVar = new x1.h();
            hVar.f12737d = ja.a.d(this, this.f5596n0.I());
            DataSource.Factory b4 = ja.a.b(this, this.f5596n0.I());
            androidx.media3.exoplayer.source.s sVar = new androidx.media3.exoplayer.source.s(this);
            sVar.f(b4);
            sVar.g(hVar);
            ExoPlayer build3 = builder2.setMediaSourceFactory(sVar).setRenderersFactory(ja.a.a(this, true)).build();
            this.O = build3;
            build3.setTrackSelectionParameters(build);
            this.O.addListener(new t(this));
            this.O.addAnalyticsListener(new s(this));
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

    public final void E() {
        if (this.O != null) {
            String str = this.f5602t0;
            Iterator it = this.f5596n0.a0().iterator();
            while (it.hasNext()) {
                if (((ResumeModel) it.next()).getName().equals(str)) {
                    it.remove();
                }
            }
            if (this.O.getCurrentPosition() > 120000 && this.O.getCurrentPosition() + Renderer.DEFAULT_DURATION_TO_PROGRESS_US < this.O.getDuration()) {
                ResumeModel resumeModel = new ResumeModel();
                resumeModel.setStream_id(this.O0);
                resumeModel.setName(this.f5602t0);
                resumeModel.setLast_position(this.O.getCurrentPosition());
                resumeModel.setPro((int) ((this.O.getCurrentPosition() * 100) / this.O.getDuration()));
                List a02 = this.f5596n0.a0();
                a02.add(0, resumeModel);
                this.f5603v0 = this.O.getCurrentPosition();
                this.f5596n0.A0(a02);
            }
            this.O.stop();
            this.O.release();
            this.O = null;
        }
    }

    public final void F(ArrayList arrayList) {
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
            x0.U(this, arrayList2, this.I0, true, new androidx.media3.exoplayer.source.n(this, 6, arrayList)).T(p2, "fragment_subtitle");
        }
    }

    public final void G(ArrayList arrayList, boolean z9) {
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
            i10 = this.I0;
        } else {
            i10 = this.J0;
        }
        x0.U(this, n6, i10, z9, new q(this, z9, arrayList, 0)).T(p2, "fragment_subtitle");
    }

    @Override // ha.e
    public final void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                SubtitleModel subtitleModel = (SubtitleModel) new com.google.gson.j().c(jSONObject.toString(), new t9.a(SubtitleModel.class));
                if (!subtitleModel.getDataModels().isEmpty()) {
                    F(iptv.smarters.player.base.helper.d.h(subtitleModel.getDataModels()));
                    return;
                } else {
                    Toast.makeText(getApplicationContext(), this.f5597o0.getNo_subtitle(), 1).show();
                    return;
                }
            } catch (Exception unused) {
                e0.j(this.f5597o0, getApplicationContext(), 1);
                return;
            }
        }
        e0.j(this.f5597o0, getApplicationContext(), 1);
    }

    @Override // f.j, a0.j, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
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
        e0.j(this.f5597o0, getApplicationContext(), 1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String stream_icon;
        int id2 = view.getId();
        if (id2 == R.id.btn_opensub) {
            String str = this.u0;
            if (str != null && !str.isEmpty()) {
                ha.d dVar = new ha.d(1, false);
                dVar.B(iptv.smarters.player.base.r.f5401n + this.u0 + "&season_number=" + ((EpisodeModel) this.B0.get(this.f5605y0)).getSeason() + "&episode_number=" + ((EpisodeModel) this.B0.get(this.f5605y0)).getEpisode_num(), iptv.smarters.player.base.r.f5403p);
                dVar.f4809r = this;
                return;
            }
            e0.j(this.f5597o0, getApplicationContext(), 1);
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
            androidx.activity.d dVar2 = new androidx.activity.d(3, this);
            a1 a1Var = new a1();
            a1Var.A0 = this;
            a1Var.X0 = dVar2;
            a1Var.T(p2, "fragment_subtitle_setting");
            return;
        }
        androidx.activity.i iVar = this.Q0;
        Handler handler = this.C0;
        if (id2 == R.id.btn_rewind) {
            handler.removeCallbacks(this.D0);
            B();
            ExoPlayer exoPlayer = this.O;
            if (exoPlayer != null) {
                long currentPosition = exoPlayer.getCurrentPosition();
                int i10 = this.f5604x0 + 10;
                this.f5604x0 = i10;
                long j8 = i10 * 1000;
                if (currentPosition < j8) {
                    this.O.seekTo(1L);
                } else {
                    this.O.seekTo(currentPosition - j8);
                }
                this.f5604x0 = 0;
                handler.removeCallbacks(iVar);
                handler.postDelayed(iVar, 100L);
                return;
            }
            return;
        }
        if (id2 == R.id.btn_forward) {
            handler.removeCallbacks(this.D0);
            B();
            ExoPlayer exoPlayer2 = this.O;
            if (exoPlayer2 != null) {
                long currentPosition2 = exoPlayer2.getCurrentPosition();
                long duration = this.O.getDuration();
                int i11 = this.f5604x0 + 10;
                this.f5604x0 = i11;
                long j10 = i11 * 1000;
                if (duration < j10) {
                    this.O.seekTo(duration - 10);
                } else {
                    this.O.seekTo(j10 + currentPosition2);
                }
                this.f5604x0 = 0;
                handler.removeCallbacks(iVar);
                handler.postDelayed(iVar, 100L);
                return;
            }
            return;
        }
        if (id2 == R.id.btn_play) {
            ExoPlayer exoPlayer3 = this.O;
            if (exoPlayer3 != null) {
                if (exoPlayer3.getPlayWhenReady()) {
                    this.O.setPlayWhenReady(false);
                    this.W.setImageResource(R.drawable.ic_play);
                    return;
                } else {
                    this.O.setPlayWhenReady(true);
                    this.W.setImageResource(R.drawable.ic_pause);
                    return;
                }
            }
            return;
        }
        if (id2 == R.id.btn_audio) {
            ArrayList A = A(1);
            if (A.size() > 1) {
                G(A, false);
                return;
            } else {
                Toast.makeText(getApplicationContext(), this.f5597o0.getNo_audio(), 1).show();
                return;
            }
        }
        if (id2 == R.id.btn_sub) {
            ArrayList A2 = A(3);
            if (A2.size() > 1) {
                G(A2, true);
                return;
            } else {
                e0.j(this.f5597o0, getApplicationContext(), 1);
                return;
            }
        }
        if (id2 == R.id.btn_resolution) {
            ExoPlayer exoPlayer4 = this.O;
            if (exoPlayer4 != null && exoPlayer4.getPlayWhenReady()) {
                if (this.P.getResizeMode() == 3) {
                    this.P.setResizeMode(0);
                    return;
                } else {
                    this.P.setResizeMode(3);
                    return;
                }
            }
            return;
        }
        if (id2 == R.id.btn_info) {
            j0 j0Var = this.G0;
            if (j0Var != null && j0Var.p()) {
                this.G0.Q(false, false);
                return;
            }
            EpisodeModel episodeModel = (EpisodeModel) this.B0.get(this.f5605y0);
            if (this.f5596n0.E()) {
                stream_icon = episodeModel.getStream_icon();
            } else if (episodeModel.getInfo() != null) {
                stream_icon = episodeModel.getInfo().getMovie_image();
            } else {
                stream_icon = episodeModel.getStream_icon();
            }
            String str2 = stream_icon;
            String str3 = this.f5598p0;
            String plot = episodeModel.getInfo().getPlot();
            String str4 = this.K0;
            k0 p8 = p();
            androidx.fragment.app.a b10 = e0.b(p8, p8);
            androidx.fragment.app.t B2 = p8.B("fragment_info");
            if (B2 != null) {
                android.support.v4.media.session.a.x(b10, B2, null, false);
                return;
            }
            j0 U = j0.U(str3, plot, str2, str4, this.N0, this.L0, this.M0);
            this.G0 = U;
            U.T(p8, "fragment_info");
            return;
        }
        if (id2 == R.id.btn_down) {
            k0 p9 = p();
            androidx.fragment.app.a b11 = e0.b(p9, p9);
            androidx.fragment.app.t B3 = p9.B("episode_group");
            if (B3 != null) {
                android.support.v4.media.session.a.x(b11, B3, null, false);
                return;
            }
            List list = this.B0;
            int i12 = this.f5606z0;
            int i13 = this.f5605y0;
            na.t tVar = new na.t();
            tVar.F0 = list;
            tVar.G0 = i12;
            tVar.H0 = i13;
            this.H0 = tVar;
            tVar.J0 = new r(this, 3);
            tVar.T(p9, "episode_group");
            return;
        }
        if (id2 == R.id.btn_back) {
            k0 p10 = p();
            androidx.fragment.app.a b12 = e0.b(p10, p10);
            androidx.fragment.app.t B4 = p10.B("fragment_exit");
            if (B4 != null) {
                android.support.v4.media.session.a.x(b12, B4, null, false);
                return;
            }
            na.w U2 = na.w.U(this.f5597o0.getStop_playback(), this.f5597o0.getPlayback_description(), this.f5597o0.getStr_yes(), this.f5597o0.getNo());
            this.F0 = U2;
            U2.E0 = new r(this, 1);
            U2.T(p10, "fragment_exit");
        }
    }

    @Override // iptv.smarters.player.base.n, f.j, androidx.activity.m, a0.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_series_mobile_player);
        ja.c.a(this);
        this.f5596n0 = new z(this, 0);
        this.f5597o0 = iptv.smarters.player.base.helper.d.j(this);
        this.Q = (AspectRatioFrameLayout) findViewById(R.id.video_surface_frame);
        PlayerView playerView = (PlayerView) findViewById(R.id.player_view);
        this.P = playerView;
        playerView.getSubtitleView().setApplyEmbeddedStyles(false);
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.subtitle_view);
        this.R = subtitleView;
        subtitleView.setVisibility(8);
        final int i10 = 0;
        this.P.getSubtitleView().setStyle(new u3.c(Color.parseColor(this.f5596n0.d0()), Color.parseColor(this.f5596n0.c0()), 0, 0, 0, null));
        this.P.getSubtitleView().a(this.f5596n0.f0());
        this.R.setTextSize(3, this.f5596n0.f0());
        this.R.setBackgroundColor(Color.parseColor(this.f5596n0.c0()));
        this.R.setTextColor(Color.parseColor(this.f5596n0.d0()));
        this.S = (ConstraintLayout) findViewById(R.id.ly_control);
        this.f5586c0 = (ImageButton) findViewById(R.id.btn_back);
        this.V = (ImageButton) findViewById(R.id.btn_rewind);
        this.W = (ImageButton) findViewById(R.id.btn_play);
        this.X = (ImageButton) findViewById(R.id.btn_forward);
        this.Y = (ImageButton) findViewById(R.id.btn_sub);
        ImageButton imageButton = (ImageButton) findViewById(R.id.btn_opensub);
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.btn_sub_setting);
        this.Z = (ImageButton) findViewById(R.id.btn_info);
        this.f5584a0 = (ImageButton) findViewById(R.id.btn_audio);
        this.f5585b0 = (ImageButton) findViewById(R.id.btn_resolution);
        this.f5587d0 = (ImageButton) findViewById(R.id.btn_down);
        this.f5588e0 = (TextView) findViewById(R.id.txt_start_time);
        this.f5589f0 = (TextView) findViewById(R.id.txt_end_time);
        this.g0 = (TextView) findViewById(R.id.txt_name);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f5591i0 = seekBar;
        seekBar.setMax(100);
        ((ImageView) findViewById(R.id.btn_pip)).setOnClickListener(new View.OnClickListener(this) { // from class: iptv.smarters.player.pages.series.p

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ SeriesMobilePlayerActivity f5683r;

            {
                this.f5683r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                SeriesMobilePlayerActivity seriesMobilePlayerActivity = this.f5683r;
                switch (i11) {
                    case 0:
                        int i12 = SeriesMobilePlayerActivity.R0;
                        if (Build.VERSION.SDK_INT >= 26) {
                            if (seriesMobilePlayerActivity.isInPictureInPictureMode()) {
                                seriesMobilePlayerActivity.finish();
                                return;
                            } else {
                                seriesMobilePlayerActivity.x();
                                return;
                            }
                        }
                        seriesMobilePlayerActivity.getClass();
                        return;
                    case 1:
                        int i13 = SeriesMobilePlayerActivity.R0;
                        if (seriesMobilePlayerActivity.S.getVisibility() == 0) {
                            seriesMobilePlayerActivity.C0.removeCallbacks(seriesMobilePlayerActivity.D0);
                            seriesMobilePlayerActivity.S.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        int i14 = SeriesMobilePlayerActivity.R0;
                        if (seriesMobilePlayerActivity.S.getVisibility() == 8) {
                            seriesMobilePlayerActivity.S.setVisibility(0);
                            seriesMobilePlayerActivity.B();
                            return;
                        }
                        return;
                }
            }
        });
        this.f5591i0.setOnSeekBarChangeListener(this);
        this.f5586c0.setOnClickListener(this);
        this.V.setOnClickListener(this);
        this.W.setOnClickListener(this);
        this.X.setOnClickListener(this);
        this.Y.setOnClickListener(this);
        imageButton.setOnClickListener(this);
        imageButton2.setOnClickListener(this);
        this.Z.setOnClickListener(this);
        this.f5584a0.setOnClickListener(this);
        this.f5587d0.setOnClickListener(this);
        this.f5585b0.setOnClickListener(this);
        View findViewById = findViewById(R.id.view_click);
        this.f5590h0 = findViewById;
        final int i11 = 1;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: iptv.smarters.player.pages.series.p

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ SeriesMobilePlayerActivity f5683r;

            {
                this.f5683r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i11;
                SeriesMobilePlayerActivity seriesMobilePlayerActivity = this.f5683r;
                switch (i112) {
                    case 0:
                        int i12 = SeriesMobilePlayerActivity.R0;
                        if (Build.VERSION.SDK_INT >= 26) {
                            if (seriesMobilePlayerActivity.isInPictureInPictureMode()) {
                                seriesMobilePlayerActivity.finish();
                                return;
                            } else {
                                seriesMobilePlayerActivity.x();
                                return;
                            }
                        }
                        seriesMobilePlayerActivity.getClass();
                        return;
                    case 1:
                        int i13 = SeriesMobilePlayerActivity.R0;
                        if (seriesMobilePlayerActivity.S.getVisibility() == 0) {
                            seriesMobilePlayerActivity.C0.removeCallbacks(seriesMobilePlayerActivity.D0);
                            seriesMobilePlayerActivity.S.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        int i14 = SeriesMobilePlayerActivity.R0;
                        if (seriesMobilePlayerActivity.S.getVisibility() == 8) {
                            seriesMobilePlayerActivity.S.setVisibility(0);
                            seriesMobilePlayerActivity.B();
                            return;
                        }
                        return;
                }
            }
        });
        final int i12 = 2;
        this.P.getVideoSurfaceView().setOnClickListener(new View.OnClickListener(this) { // from class: iptv.smarters.player.pages.series.p

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ SeriesMobilePlayerActivity f5683r;

            {
                this.f5683r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i12;
                SeriesMobilePlayerActivity seriesMobilePlayerActivity = this.f5683r;
                switch (i112) {
                    case 0:
                        int i122 = SeriesMobilePlayerActivity.R0;
                        if (Build.VERSION.SDK_INT >= 26) {
                            if (seriesMobilePlayerActivity.isInPictureInPictureMode()) {
                                seriesMobilePlayerActivity.finish();
                                return;
                            } else {
                                seriesMobilePlayerActivity.x();
                                return;
                            }
                        }
                        seriesMobilePlayerActivity.getClass();
                        return;
                    case 1:
                        int i13 = SeriesMobilePlayerActivity.R0;
                        if (seriesMobilePlayerActivity.S.getVisibility() == 0) {
                            seriesMobilePlayerActivity.C0.removeCallbacks(seriesMobilePlayerActivity.D0);
                            seriesMobilePlayerActivity.S.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        int i14 = SeriesMobilePlayerActivity.R0;
                        if (seriesMobilePlayerActivity.S.getVisibility() == 8) {
                            seriesMobilePlayerActivity.S.setVisibility(0);
                            seriesMobilePlayerActivity.B();
                            return;
                        }
                        return;
                }
            }
        });
        SeekBar seekBar2 = (SeekBar) findViewById(R.id.volume_seekbar);
        this.f5593k0 = seekBar2;
        seekBar2.setOnSeekBarChangeListener(this);
        this.f5594l0 = (AudioManager) getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.f5593k0.setMax(100);
        this.f5595m0 = this.f5594l0.getStreamVolume(3);
        this.f5593k0.setProgress((int) ((this.f5595m0 / this.f5594l0.getStreamMaxVolume(3)) * 100.0f));
        SeekBar seekBar3 = (SeekBar) findViewById(R.id.bright_seekbar);
        this.f5592j0 = seekBar3;
        seekBar3.setMax(FrameConsts.MAX_PADDING);
        this.f5592j0.setProgress(Settings.System.getInt(getContentResolver(), "screen_brightness", 0));
        this.f5592j0.setOnSeekBarChangeListener(this);
        this.O0 = getIntent().getStringExtra("stream_id");
        this.f5605y0 = getIntent().getIntExtra("position", 0);
        this.f5606z0 = getIntent().getIntExtra("season_pos", 0);
        this.f5600r0 = getIntent().getStringExtra("series_name");
        this.f5601s0 = getIntent().getStringExtra("season_name");
        this.u0 = getIntent().getStringExtra("tmdb_id");
        if (this.f5596n0.E()) {
            z E0 = z.E0(this);
            String str = this.f5600r0;
            String str2 = this.f5601s0;
            RealmQuery I = ((a0) E0.f5361b).I(EpisodeModel.class);
            I.e("series_name", str);
            I.e("season_name", str2);
            ArrayList arrayList = new ArrayList(I.f());
            this.B0 = arrayList;
            if (arrayList.isEmpty()) {
                this.B0 = ((Season) z.E0(this).t(this.f5600r0).get(0)).getEpisodeModels();
            }
        } else {
            this.B0 = this.f5596n0.A();
        }
        C(this.f5605y0);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z9) {
        int id2 = seekBar.getId();
        if (id2 == R.id.seekBar) {
            if (this.O != null && z9) {
                this.C0.removeCallbacks(this.Q0);
                seekBar.setProgress(i10);
                long duration = (int) ((this.O.getDuration() * i10) / 100);
                this.O.seekTo(duration);
                this.f5588e0.setText(ja.c.y(duration, false, false));
                return;
            }
            return;
        }
        if (id2 == R.id.volume_seekbar) {
            this.f5594l0.setStreamVolume(3, (this.f5594l0.getStreamMaxVolume(3) * i10) / 100, 0);
            return;
        }
        if (id2 == R.id.bright_seekbar) {
            if (!Settings.System.canWrite(this)) {
                if (!this.A0) {
                    this.A0 = true;
                    Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                    intent.setData(Uri.parse("package:" + getPackageName()));
                    startActivity(intent);
                    return;
                }
                return;
            }
            Settings.System.putInt(getContentResolver(), "screen_brightness_mode", 0);
            Settings.System.putInt(getContentResolver(), "screen_brightness", i10);
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = i10 / 255.0f;
            window.setAttributes(attributes);
        }
    }

    @Override // f.j, android.app.Activity
    public final void onResume() {
        String str;
        super.onResume();
        ExoPlayer exoPlayer = this.O;
        if ((exoPlayer == null || !exoPlayer.isPlaying()) && (str = this.f5599q0) != null && !str.isEmpty()) {
            D(this.f5603v0, this.f5599q0);
        }
    }

    @Override // f.j, android.app.Activity
    public final void onStop() {
        super.onStop();
        PlayerView playerView = this.P;
        if (playerView != null) {
            playerView.f();
        }
        E();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        if (this.O != null && seekBar.getId() == R.id.seekBar) {
            this.C0.removeCallbacks(this.Q0);
            long z9 = ja.c.z(seekBar.getProgress(), this.O.getDuration());
            this.O.seekTo(z9);
            this.f5588e0.setText(ja.c.y(z9, false, false));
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

    public final long z(String str) {
        List a02 = this.f5596n0.a0();
        for (int i10 = 0; i10 < a02.size(); i10++) {
            if (((ResumeModel) a02.get(i10)).getName().equalsIgnoreCase(str)) {
                return ((ResumeModel) a02.get(i10)).getLast_position();
            }
        }
        return 0L;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }
}
