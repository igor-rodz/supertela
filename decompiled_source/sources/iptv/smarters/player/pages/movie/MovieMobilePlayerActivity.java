package iptv.smarters.player.pages.movie;

import a0.a;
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
import androidx.activity.i;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.k0;
import androidx.fragment.app.t;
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
import androidx.media3.exoplayer.source.s;
import androidx.media3.ui.AspectRatioFrameLayout;
import androidx.media3.ui.PlayerView;
import com.google.gson.j;
import ha.e;
import ha.f;
import iptv.smarters.player.R;
import iptv.smarters.player.base.helper.d;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.base.l;
import iptv.smarters.player.base.n;
import iptv.smarters.player.base.r;
import iptv.smarters.player.base.view.SubtitleView;
import iptv.smarters.player.models.MovieModel;
import iptv.smarters.player.models.SubtitleLinkModel;
import iptv.smarters.player.models.SubtitleModel;
import iptv.smarters.player.models.TrackInfoObj;
import iptv.smarters.player.models.WordModels;
import iptv.smarters.player.pages.movie.MovieMobilePlayerActivity;
import iptv.smarters.player.pages.series.q;
import ja.c;
import java.util.ArrayList;
import k.e0;
import n1.c0;
import na.a1;
import na.j0;
import na.w;
import na.x0;
import org.apache.hc.client5.http.entity.mime.MimeConsts;
import org.apache.hc.core5.http2.frame.FrameConsts;
import org.json.JSONObject;
import ra.k;
import x1.h;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class MovieMobilePlayerActivity extends n implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, e, f {
    public static final /* synthetic */ int O0 = 0;
    public w A0;
    public j0 B0;
    public z F0;
    public int J0;
    public MovieModel V;
    public String Y;

    /* renamed from: c0, reason: collision with root package name */
    public ImageButton f5524c0;

    /* renamed from: d0, reason: collision with root package name */
    public ImageButton f5525d0;

    /* renamed from: e0, reason: collision with root package name */
    public ImageButton f5526e0;

    /* renamed from: f0, reason: collision with root package name */
    public ImageButton f5527f0;
    public ImageButton g0;

    /* renamed from: h0, reason: collision with root package name */
    public ImageButton f5528h0;

    /* renamed from: i0, reason: collision with root package name */
    public ImageButton f5529i0;

    /* renamed from: j0, reason: collision with root package name */
    public ImageButton f5530j0;

    /* renamed from: k0, reason: collision with root package name */
    public ImageButton f5531k0;

    /* renamed from: l0, reason: collision with root package name */
    public TextView f5532l0;

    /* renamed from: m0, reason: collision with root package name */
    public TextView f5533m0;

    /* renamed from: n0, reason: collision with root package name */
    public TextView f5534n0;

    /* renamed from: o0, reason: collision with root package name */
    public View f5535o0;

    /* renamed from: p0, reason: collision with root package name */
    public SeekBar f5536p0;

    /* renamed from: q0, reason: collision with root package name */
    public SeekBar f5537q0;

    /* renamed from: r0, reason: collision with root package name */
    public SeekBar f5538r0;

    /* renamed from: s0, reason: collision with root package name */
    public AudioManager f5539s0;

    /* renamed from: t0, reason: collision with root package name */
    public int f5540t0;

    /* renamed from: y0, reason: collision with root package name */
    public a f5543y0;

    /* renamed from: z0, reason: collision with root package name */
    public w f5544z0;
    public String W = MediaItem.DEFAULT_MEDIA_ID;
    public String X = MediaItem.DEFAULT_MEDIA_ID;
    public String Z = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: a0, reason: collision with root package name */
    public String f5522a0 = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: b0, reason: collision with root package name */
    public String f5523b0 = MediaItem.DEFAULT_MEDIA_ID;
    public long u0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public int f5541v0 = 0;
    public int w0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public final Handler f5542x0 = new Handler();
    public String C0 = "1920x1080";
    public boolean D0 = false;
    public boolean E0 = false;
    public WordModels G0 = new WordModels();
    public int H0 = 0;
    public int I0 = 0;
    public String K0 = MediaItem.DEFAULT_MEDIA_ID;
    public String L0 = MediaItem.DEFAULT_MEDIA_ID;
    public String M0 = MediaItem.DEFAULT_MEDIA_ID;
    public final i N0 = new i(28, this);

    public final void A() {
        this.J0 = 10;
        a aVar = new a(23, this);
        this.f5543y0 = aVar;
        aVar.run();
    }

    public final void B(long j8, String str) {
        TrackSelectionParameters build;
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer != null) {
            exoPlayer.release();
        }
        String o10 = c0.o(c0.I(Uri.parse(str)));
        MediaItem.Builder builder = new MediaItem.Builder();
        builder.setUri(Uri.parse(str)).setMediaMetadata(new MediaMetadata.Builder().setTitle("title").build()).setMimeType(o10);
        MediaItem build2 = builder.build();
        if (this.F0.e0()) {
            build = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, false).setPreferredTextLanguage(this.F0.J()).build();
        } else {
            build = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, true).build();
        }
        ExoPlayer.Builder builder2 = new ExoPlayer.Builder(this);
        h hVar = new h();
        hVar.f12737d = ja.a.d(this, this.F0.I());
        DataSource.Factory b4 = ja.a.b(this, this.F0.I());
        s sVar = new s(this);
        sVar.f(b4);
        sVar.g(hVar);
        ExoPlayer build3 = builder2.setMediaSourceFactory(sVar).setRenderersFactory(ja.a.a(this, true)).build();
        this.O = build3;
        build3.setTrackSelectionParameters(build);
        this.O.addListener(new k(this));
        this.O.addAnalyticsListener(new ra.i(this));
        this.O.setAudioAttributes(AudioAttributes.DEFAULT, true);
        this.O.setPlayWhenReady(true);
        this.P.setPlayer(this.O);
        this.O.setMediaItem(build2);
        this.O.prepare();
        this.O.play();
        if (j8 > 0) {
            this.O.seekTo(j8);
        }
        Handler handler = this.f5542x0;
        i iVar = this.N0;
        handler.removeCallbacks(iVar);
        handler.postDelayed(iVar, 100L);
    }

    public final void C() {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer == null) {
            return;
        }
        if (exoPlayer.getCurrentPosition() > 120000 && this.O.getCurrentPosition() + 60000 < this.O.getDuration()) {
            int currentPosition = (int) ((this.O.getCurrentPosition() * 100) / this.O.getDuration());
            this.u0 = this.O.getCurrentPosition();
            z.E0(this).a(this.V.getStream_id(), this.f5522a0, true, this.O.getCurrentPosition(), currentPosition, new ra.h(this, 0));
        } else {
            z.E0(this).a(this.V.getStream_id(), this.f5522a0, false, 0L, 0, new ra.h(this, 1));
        }
        this.O.stop();
        this.O.release();
        this.O = null;
        this.P.setPlayer(null);
    }

    public final void D(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("Default");
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(c.m(((SubtitleModel.DataModel) obj).getAttributesModel().getLanguage(), true));
        }
        k0 p2 = p();
        androidx.fragment.app.a b4 = e0.b(p2, p2);
        t B = p2.B("fragment_subtitle");
        if (B != null) {
            android.support.v4.media.session.a.x(b4, B, null, false);
        } else {
            x0.U(this, arrayList2, this.H0, true, new androidx.media3.exoplayer.source.n(this, 12, arrayList)).T(p2, "fragment_subtitle");
        }
    }

    public final void E(ArrayList arrayList, boolean z9) {
        int i10;
        k0 p2 = p();
        androidx.fragment.app.a b4 = e0.b(p2, p2);
        t B = p2.B("fragment_subtitle");
        if (B != null) {
            android.support.v4.media.session.a.x(b4, B, null, false);
            return;
        }
        ArrayList n6 = c.n(arrayList);
        if (z9) {
            i10 = this.H0;
        } else {
            i10 = this.I0;
        }
        x0.U(this, n6, i10, z9, new q(this, z9, arrayList, 3)).T(p2, "fragment_subtitle");
    }

    @Override // ha.e
    public final void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                SubtitleModel subtitleModel = (SubtitleModel) new j().c(jSONObject.toString(), new t9.a(SubtitleModel.class));
                if (!subtitleModel.getDataModels().isEmpty()) {
                    D(d.h(subtitleModel.getDataModels()));
                    return;
                } else {
                    Toast.makeText(getApplicationContext(), this.G0.getNo_subtitle(), 1).show();
                    return;
                }
            } catch (Exception unused) {
                e0.j(this.G0, getApplicationContext(), 1);
                return;
            }
        }
        e0.j(this.G0, getApplicationContext(), 1);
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
            SubtitleLinkModel subtitleLinkModel = (SubtitleLinkModel) new j().c(jSONObject.toString(), new t9.a(SubtitleLinkModel.class));
            if (this.O != null) {
                this.P.getSubtitleView().setVisibility(8);
                this.R.setVisibility(0);
                this.R.setPlayer(this.O);
                this.R.setSubSource(subtitleLinkModel.getLink());
                return;
            }
            return;
        }
        e0.j(this.G0, getApplicationContext(), 1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_fav) {
            if (c.g(this.Z)) {
                Toast.makeText(this, this.G0.getCant_add_this_movie(), 0).show();
                return;
            }
            if (this.E0) {
                this.E0 = false;
                this.f5531k0.setColorFilter(getResources().getColor(R.color.gray));
                z.E0(this).b(this.V.getName(), false, new ra.h(this, 2));
                return;
            } else {
                this.E0 = true;
                this.f5531k0.setColorFilter(getResources().getColor(R.color.yellow));
                z.E0(this).b(this.V.getName(), true, new ra.h(this, 3));
                return;
            }
        }
        if (id2 == R.id.btn_opensub) {
            String str = this.f5522a0;
            if (str != null && !str.isEmpty()) {
                ha.d dVar = new ha.d(1, false);
                dVar.B(r.f5400m + this.f5522a0, r.f5403p);
                dVar.f4809r = this;
                return;
            }
            e0.j(this.G0, getApplicationContext(), 1);
            return;
        }
        if (id2 == R.id.btn_sub_setting) {
            k0 p2 = p();
            androidx.fragment.app.a b4 = e0.b(p2, p2);
            t B = p2.B("fragment_subtitle_setting");
            if (B != null) {
                android.support.v4.media.session.a.x(b4, B, null, false);
                return;
            }
            androidx.activity.d dVar2 = new androidx.activity.d(9, this);
            a1 a1Var = new a1();
            a1Var.A0 = this;
            a1Var.X0 = dVar2;
            a1Var.T(p2, "fragment_subtitle_setting");
            return;
        }
        i iVar = this.N0;
        Handler handler = this.f5542x0;
        if (id2 == R.id.btn_rewind) {
            handler.removeCallbacks(this.f5543y0);
            A();
            ExoPlayer exoPlayer = this.O;
            if (exoPlayer != null) {
                long currentPosition = exoPlayer.getCurrentPosition();
                int i10 = this.w0 + 10;
                this.w0 = i10;
                long j8 = i10 * 1000;
                if (currentPosition < j8) {
                    this.O.seekTo(1L);
                } else {
                    this.O.seekTo(currentPosition - j8);
                }
                this.w0 = 0;
                handler.removeCallbacks(iVar);
                handler.postDelayed(iVar, 100L);
                return;
            }
            return;
        }
        if (id2 == R.id.btn_forward) {
            handler.removeCallbacks(this.f5543y0);
            A();
            ExoPlayer exoPlayer2 = this.O;
            if (exoPlayer2 != null) {
                long currentPosition2 = exoPlayer2.getCurrentPosition();
                long duration = this.O.getDuration();
                int i11 = this.w0 + 10;
                this.w0 = i11;
                long j10 = i11 * 1000;
                if (duration < j10) {
                    this.O.seekTo(duration - 10);
                } else {
                    this.O.seekTo(j10 + currentPosition2);
                }
                this.w0 = 0;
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
                    this.f5525d0.setImageResource(R.drawable.ic_play);
                    return;
                } else {
                    this.O.setPlayWhenReady(true);
                    this.f5525d0.setImageResource(R.drawable.ic_pause);
                    return;
                }
            }
            return;
        }
        if (id2 == R.id.btn_audio) {
            ArrayList z9 = z(1);
            if (z9.size() > 1) {
                E(z9, false);
                return;
            } else {
                Toast.makeText(getApplicationContext(), this.G0.getNo_audio(), 1).show();
                return;
            }
        }
        if (id2 == R.id.btn_sub) {
            ArrayList z10 = z(3);
            if (z10.size() > 1) {
                E(z10, true);
                return;
            } else {
                e0.j(this.G0, getApplicationContext(), 1);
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
            j0 j0Var = this.B0;
            if (j0Var != null && j0Var.p()) {
                this.B0.Q(false, false);
                return;
            }
            String str2 = this.X;
            String str3 = this.Y;
            String streamIcon = this.V.getStreamIcon();
            String str4 = this.C0;
            k0 p8 = p();
            androidx.fragment.app.a b10 = e0.b(p8, p8);
            t B2 = p8.B("fragment_info");
            if (B2 != null) {
                android.support.v4.media.session.a.x(b10, B2, null, false);
                return;
            }
            j0 U = j0.U(str2, str3, streamIcon, str4, this.M0, this.K0, this.L0);
            this.B0 = U;
            U.T(p8, "fragment_info");
            return;
        }
        if (id2 == R.id.btn_back) {
            k0 p9 = p();
            androidx.fragment.app.a b11 = e0.b(p9, p9);
            t B3 = p9.B("fragment_exit");
            if (B3 != null) {
                android.support.v4.media.session.a.x(b11, B3, null, false);
                return;
            }
            w U2 = w.U(this.G0.getStop_playback(), this.G0.getPlayback_description(), this.G0.getStr_yes(), this.G0.getNo());
            this.A0 = U2;
            U2.E0 = new ra.j(this, 0);
            U2.T(p9, "fragment_exit");
            return;
        }
        if (id2 == R.id.view_click && this.S.getVisibility() == 0) {
            handler.removeCallbacks(this.f5543y0);
            this.S.setVisibility(8);
        }
    }

    @Override // iptv.smarters.player.base.n, f.j, androidx.activity.m, a0.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_movie_mobile_player);
        c.a(this);
        this.F0 = new z(this, 0);
        this.G0 = d.j(this);
        this.Q = (AspectRatioFrameLayout) findViewById(R.id.video_surface_frame);
        PlayerView playerView = (PlayerView) findViewById(R.id.player_view);
        this.P = playerView;
        playerView.getSubtitleView().setApplyEmbeddedStyles(false);
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.subtitle_view);
        this.R = subtitleView;
        subtitleView.setVisibility(8);
        final int i10 = 0;
        u3.c cVar = new u3.c(Color.parseColor(this.F0.d0()), Color.parseColor(this.F0.c0()), 0, 0, 0, null);
        this.P.getSubtitleView().a(this.F0.f0());
        this.P.getSubtitleView().setStyle(cVar);
        this.R.setTextSize(3, this.F0.f0());
        this.R.setBackgroundColor(Color.parseColor(this.F0.c0()));
        this.R.setTextColor(Color.parseColor(this.F0.d0()));
        this.f5535o0 = findViewById(R.id.view_click);
        this.S = (ConstraintLayout) findViewById(R.id.ly_control);
        this.f5530j0 = (ImageButton) findViewById(R.id.btn_back);
        this.f5524c0 = (ImageButton) findViewById(R.id.btn_rewind);
        this.f5525d0 = (ImageButton) findViewById(R.id.btn_play);
        this.f5526e0 = (ImageButton) findViewById(R.id.btn_forward);
        this.f5527f0 = (ImageButton) findViewById(R.id.btn_info);
        this.g0 = (ImageButton) findViewById(R.id.btn_sub);
        ImageButton imageButton = (ImageButton) findViewById(R.id.btn_opensub);
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.btn_sub_setting);
        this.f5528h0 = (ImageButton) findViewById(R.id.btn_audio);
        this.f5529i0 = (ImageButton) findViewById(R.id.btn_resolution);
        this.f5531k0 = (ImageButton) findViewById(R.id.btn_fav);
        this.f5532l0 = (TextView) findViewById(R.id.txt_start_time);
        this.f5533m0 = (TextView) findViewById(R.id.txt_end_time);
        this.f5534n0 = (TextView) findViewById(R.id.txt_name);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f5536p0 = seekBar;
        seekBar.setMax(100);
        ((ImageView) findViewById(R.id.btn_pip)).setOnClickListener(new View.OnClickListener(this) { // from class: ra.g

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ MovieMobilePlayerActivity f10365r;

            {
                this.f10365r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                MovieMobilePlayerActivity movieMobilePlayerActivity = this.f10365r;
                switch (i11) {
                    case 0:
                        int i12 = MovieMobilePlayerActivity.O0;
                        if (Build.VERSION.SDK_INT >= 26) {
                            if (movieMobilePlayerActivity.isInPictureInPictureMode()) {
                                movieMobilePlayerActivity.finish();
                                return;
                            } else {
                                movieMobilePlayerActivity.x();
                                return;
                            }
                        }
                        movieMobilePlayerActivity.getClass();
                        return;
                    default:
                        int i13 = MovieMobilePlayerActivity.O0;
                        if (movieMobilePlayerActivity.S.getVisibility() == 8) {
                            movieMobilePlayerActivity.S.setVisibility(0);
                            movieMobilePlayerActivity.A();
                            return;
                        }
                        return;
                }
            }
        });
        this.f5536p0.setOnSeekBarChangeListener(this);
        this.f5524c0.setOnClickListener(this);
        this.f5525d0.setOnClickListener(this);
        this.f5526e0.setOnClickListener(this);
        this.f5527f0.setOnClickListener(this);
        this.g0.setOnClickListener(this);
        imageButton.setOnClickListener(this);
        imageButton2.setOnClickListener(this);
        this.f5528h0.setOnClickListener(this);
        this.f5530j0.setOnClickListener(this);
        this.f5529i0.setOnClickListener(this);
        this.f5531k0.setOnClickListener(this);
        this.f5535o0.setOnClickListener(this);
        final int i11 = 1;
        this.P.getVideoSurfaceView().setOnClickListener(new View.OnClickListener(this) { // from class: ra.g

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ MovieMobilePlayerActivity f10365r;

            {
                this.f10365r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i11;
                MovieMobilePlayerActivity movieMobilePlayerActivity = this.f10365r;
                switch (i112) {
                    case 0:
                        int i12 = MovieMobilePlayerActivity.O0;
                        if (Build.VERSION.SDK_INT >= 26) {
                            if (movieMobilePlayerActivity.isInPictureInPictureMode()) {
                                movieMobilePlayerActivity.finish();
                                return;
                            } else {
                                movieMobilePlayerActivity.x();
                                return;
                            }
                        }
                        movieMobilePlayerActivity.getClass();
                        return;
                    default:
                        int i13 = MovieMobilePlayerActivity.O0;
                        if (movieMobilePlayerActivity.S.getVisibility() == 8) {
                            movieMobilePlayerActivity.S.setVisibility(0);
                            movieMobilePlayerActivity.A();
                            return;
                        }
                        return;
                }
            }
        });
        SeekBar seekBar2 = (SeekBar) findViewById(R.id.volume_seekbar);
        this.f5538r0 = seekBar2;
        seekBar2.setOnSeekBarChangeListener(this);
        this.f5539s0 = (AudioManager) getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.f5538r0.setMax(100);
        this.f5540t0 = this.f5539s0.getStreamVolume(3);
        this.f5538r0.setProgress((int) ((this.f5540t0 / this.f5539s0.getStreamMaxVolume(3)) * 100.0f));
        SeekBar seekBar3 = (SeekBar) findViewById(R.id.bright_seekbar);
        this.f5537q0 = seekBar3;
        seekBar3.setMax(FrameConsts.MAX_PADDING);
        this.f5537q0.setProgress(Settings.System.getInt(getContentResolver(), "screen_brightness", 0));
        this.f5537q0.setOnSeekBarChangeListener(this);
        this.Y = getIntent().getStringExtra("description");
        this.X = getIntent().getStringExtra(MimeConsts.FIELD_PARAM_NAME);
        this.f5522a0 = getIntent().getStringExtra("tmdb_id");
        this.Z = getIntent().getStringExtra("category_name");
        this.f5523b0 = getIntent().getStringExtra("stream_id");
        if (this.F0.E()) {
            this.V = z.E0(this).p(this.X);
        } else if (this.f5523b0.isEmpty()) {
            this.V = z.E0(this).p(this.X);
        } else {
            this.V = z.E0(this).o(this.f5523b0);
        }
        this.E0 = this.V.isIs_favorite();
        this.f5534n0.setText(this.X);
        if (this.E0) {
            this.f5531k0.setColorFilter(getResources().getColor(R.color.yellow));
        } else {
            this.f5531k0.setColorFilter(getResources().getColor(R.color.gray));
        }
        if (this.F0.E()) {
            this.W = this.V.getUrl();
        } else {
            this.W = d.f(this.F0.b0(), this.F0.j0(), this.F0.U(), this.V.getStream_id(), this.V.getExtension());
        }
        long time = this.V.getTime();
        this.u0 = time;
        if (time != 0) {
            String str = this.W;
            k0 p2 = p();
            androidx.fragment.app.a b4 = e0.b(p2, p2);
            t B = p2.B("fragment_resume");
            if (B != null) {
                android.support.v4.media.session.a.x(b4, B, null, false);
                return;
            }
            w U = w.U(this.G0.getResume(), this.G0.getResume_plyaback_from_ast_position(), this.G0.getStr_yes(), this.G0.getNo());
            this.f5544z0 = U;
            U.E0 = new l(this, 23, str);
            U.T(p2, "fragment_resume");
            return;
        }
        this.S.setVisibility(0);
        B(0L, this.W);
        A();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z9) {
        if (seekBar.getId() == R.id.seekBar) {
            if (this.O != null && z9) {
                this.f5542x0.removeCallbacks(this.N0);
                seekBar.setProgress(i10);
                long duration = (int) ((this.O.getDuration() * i10) / 100);
                this.O.seekTo(duration);
                this.f5532l0.setText(c.y(duration, false, false));
                return;
            }
            return;
        }
        if (seekBar.getId() == R.id.volume_seekbar) {
            this.f5539s0.setStreamVolume(3, (this.f5539s0.getStreamMaxVolume(3) * i10) / 100, 0);
            return;
        }
        if (seekBar.getId() == R.id.bright_seekbar) {
            if (!Settings.System.canWrite(this)) {
                if (!this.D0) {
                    this.D0 = true;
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
        if ((exoPlayer == null || !exoPlayer.isPlaying()) && (str = this.W) != null && !str.isEmpty()) {
            B(this.u0, this.W);
        }
    }

    @Override // f.j, android.app.Activity
    public final void onStop() {
        super.onStop();
        PlayerView playerView = this.P;
        if (playerView != null) {
            playerView.f();
        }
        C();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        if (this.O != null && seekBar.getId() == R.id.seekBar) {
            this.f5542x0.removeCallbacks(this.N0);
            long z9 = c.z(seekBar.getProgress(), this.O.getDuration());
            this.O.seekTo(z9);
            this.f5532l0.setText(c.y(z9, false, false));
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

    public final ArrayList z(int i10) {
        String stringDefaultAlt;
        boolean z9;
        Tracks currentTracks = this.O.getCurrentTracks();
        ArrayList arrayList = new ArrayList();
        WordModels wordModels = this.G0;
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
                    arrayList.add(new TrackInfoObj(str, c.m(str, z9), trackFormat.label, i11, i13));
                    i12 = i13 + 1;
                }
            }
        }
        return arrayList;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }
}
