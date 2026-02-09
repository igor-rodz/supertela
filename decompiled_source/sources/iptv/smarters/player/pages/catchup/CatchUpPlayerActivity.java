package iptv.smarters.player.pages.catchup;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.k0;
import androidx.fragment.app.t;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.s;
import androidx.media3.ui.PlayerView;
import iptv.smarters.player.R;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.base.n;
import iptv.smarters.player.models.CatchUpEpg;
import iptv.smarters.player.models.WordModels;
import java.util.List;
import k.e0;
import n1.c0;
import na.w;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class CatchUpPlayerActivity extends f.j implements View.OnClickListener, View.OnFocusChangeListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: t0, reason: collision with root package name */
    public static final /* synthetic */ int f5455t0 = 0;
    public ExoPlayer O;
    public PlayerView P;
    public TrackSelectionParameters Q;
    public DataSource.Factory R;
    public ConstraintLayout S;
    public ImageButton T;
    public ImageButton U;
    public ImageButton V;
    public ImageButton W;
    public ImageButton X;
    public ImageButton Y;
    public TextView Z;

    /* renamed from: a0, reason: collision with root package name */
    public TextView f5456a0;

    /* renamed from: b0, reason: collision with root package name */
    public TextView f5457b0;

    /* renamed from: c0, reason: collision with root package name */
    public ImageView f5458c0;

    /* renamed from: d0, reason: collision with root package name */
    public ImageView f5459d0;

    /* renamed from: e0, reason: collision with root package name */
    public SeekBar f5460e0;

    /* renamed from: h0, reason: collision with root package name */
    public a0.a f5462h0;

    /* renamed from: i0, reason: collision with root package name */
    public List f5463i0;

    /* renamed from: j0, reason: collision with root package name */
    public CatchUpEpg f5464j0;

    /* renamed from: o0, reason: collision with root package name */
    public w f5469o0;

    /* renamed from: p0, reason: collision with root package name */
    public z f5470p0;

    /* renamed from: r0, reason: collision with root package name */
    public int f5472r0;

    /* renamed from: f0, reason: collision with root package name */
    public int f5461f0 = 0;
    public final Handler g0 = new Handler();

    /* renamed from: k0, reason: collision with root package name */
    public int f5465k0 = 0;

    /* renamed from: l0, reason: collision with root package name */
    public int f5466l0 = 0;

    /* renamed from: m0, reason: collision with root package name */
    public String f5467m0 = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: n0, reason: collision with root package name */
    public String f5468n0 = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: q0, reason: collision with root package name */
    public WordModels f5471q0 = new WordModels();

    /* renamed from: s0, reason: collision with root package name */
    public final androidx.activity.i f5473s0 = new androidx.activity.i(14, this);

    public final void A(int i10) {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer != null) {
            long currentPosition = exoPlayer.getCurrentPosition();
            long duration = this.O.getDuration();
            int i11 = this.f5461f0 + i10;
            this.f5461f0 = i11;
            long j8 = i11 * 1000;
            if (duration < j8) {
                this.O.seekTo(duration - 30);
            } else {
                this.O.seekTo(j8 + currentPosition);
            }
            this.f5461f0 = 0;
            Handler handler = this.g0;
            androidx.activity.i iVar = this.f5473s0;
            handler.removeCallbacks(iVar);
            handler.postDelayed(iVar, 100L);
        }
    }

    public final void B(int i10) {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer != null) {
            long currentPosition = exoPlayer.getCurrentPosition();
            int i11 = this.f5461f0 + i10;
            this.f5461f0 = i11;
            long j8 = i11 * 1000;
            if (currentPosition < j8) {
                this.O.seekTo(1L);
            } else {
                this.O.seekTo(currentPosition - j8);
            }
            this.f5461f0 = 0;
            Handler handler = this.g0;
            androidx.activity.i iVar = this.f5473s0;
            handler.removeCallbacks(iVar);
            handler.postDelayed(iVar, 100L);
        }
    }

    public final void C() {
        k0 p2 = p();
        androidx.fragment.app.a b4 = e0.b(p2, p2);
        t B = p2.B("fragment_exit");
        if (B != null) {
            android.support.v4.media.session.a.x(b4, B, null, false);
            return;
        }
        w U = w.U(this.f5471q0.getStop_playback(), this.f5471q0.getPlayback_description(), this.f5471q0.getStr_yes(), this.f5471q0.getNo());
        this.f5469o0 = U;
        U.E0 = new l(this, 1);
        U.T(p2, "fragment_exit");
    }

    @Override // f.j, a0.j, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 4) {
                if (keyCode != 85) {
                    if (keyCode != 89) {
                        if (keyCode != 90) {
                            Handler handler = this.g0;
                            switch (keyCode) {
                                case 19:
                                    if (!this.T.hasFocus() && !this.U.hasFocus() && !this.V.hasFocus() && !this.W.hasFocus() && !this.X.hasFocus()) {
                                        if (this.f5460e0.hasFocus()) {
                                            this.Y.requestFocus();
                                            return true;
                                        }
                                    } else {
                                        this.f5460e0.requestFocus();
                                        return true;
                                    }
                                    break;
                                case 20:
                                    if (this.S.getVisibility() == 8) {
                                        this.S.setVisibility(0);
                                        this.V.requestFocus();
                                        handler.removeCallbacks(this.f5462h0);
                                        w();
                                        return true;
                                    }
                                    if (this.Y.hasFocus()) {
                                        this.f5460e0.requestFocus();
                                        return true;
                                    }
                                    if (this.f5460e0.hasFocus()) {
                                        this.V.requestFocus();
                                        return true;
                                    }
                                    break;
                                case 23:
                                    if (this.S.getVisibility() == 8) {
                                        this.S.setVisibility(0);
                                        this.V.requestFocus();
                                        handler.removeCallbacks(this.f5462h0);
                                        w();
                                        return true;
                                    }
                                    break;
                            }
                        }
                        if (this.S.getVisibility() == 8) {
                            this.f5458c0.setVisibility(0);
                            A(10);
                        }
                    }
                    if (this.S.getVisibility() == 8) {
                        this.f5459d0.setVisibility(0);
                        B(10);
                    } else if (this.T.hasFocus()) {
                        return true;
                    }
                } else {
                    ExoPlayer exoPlayer = this.O;
                    if (exoPlayer != null) {
                        if (exoPlayer.getPlayWhenReady()) {
                            this.O.setPlayWhenReady(false);
                            this.V.setImageResource(R.drawable.ic_play);
                        } else {
                            this.O.setPlayWhenReady(true);
                            this.V.setImageResource(R.drawable.ic_pause);
                        }
                    }
                }
            } else {
                if (this.S.getVisibility() == 0) {
                    this.S.setVisibility(8);
                    return true;
                }
                C();
                return false;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        Handler handler = this.g0;
        if (id2 == R.id.btn_rewind) {
            handler.removeCallbacks(this.f5462h0);
            w();
            B(10);
            return;
        }
        if (id2 == R.id.btn_forward) {
            handler.removeCallbacks(this.f5462h0);
            w();
            A(10);
            return;
        }
        if (id2 == R.id.btn_play) {
            ExoPlayer exoPlayer = this.O;
            if (exoPlayer != null) {
                if (exoPlayer.getPlayWhenReady()) {
                    this.O.setPlayWhenReady(false);
                    this.V.setImageResource(R.drawable.ic_play);
                    return;
                } else {
                    this.O.setPlayWhenReady(true);
                    this.V.setImageResource(R.drawable.ic_pause);
                    return;
                }
            }
            return;
        }
        if (id2 == R.id.btn_next) {
            if (this.f5465k0 < this.f5463i0.size() - 1) {
                int i10 = this.f5465k0 + 1;
                this.f5465k0 = i10;
                x(i10);
                return;
            }
            return;
        }
        if (id2 == R.id.btn_previous) {
            int i11 = this.f5465k0;
            if (i11 > 0) {
                int i12 = i11 - 1;
                this.f5465k0 = i12;
                x(i12);
                return;
            }
            return;
        }
        if (id2 == R.id.btn_back) {
            C();
        }
    }

    @Override // f.j, androidx.activity.m, a0.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TrackSelectionParameters build;
        super.onCreate(bundle);
        setContentView(R.layout.activity_catch_up_player);
        n.w();
        n.w();
        n.w();
        n.w();
        ja.c.a(this);
        this.f5470p0 = new z(this, 0);
        this.f5471q0 = iptv.smarters.player.base.helper.d.j(this);
        PlayerView playerView = (PlayerView) findViewById(R.id.player_view);
        this.P = playerView;
        playerView.setResizeMode(3);
        this.S = (ConstraintLayout) findViewById(R.id.ly_control);
        this.Y = (ImageButton) findViewById(R.id.btn_back);
        this.T = (ImageButton) findViewById(R.id.btn_previous);
        this.U = (ImageButton) findViewById(R.id.btn_rewind);
        this.V = (ImageButton) findViewById(R.id.btn_play);
        this.W = (ImageButton) findViewById(R.id.btn_forward);
        this.X = (ImageButton) findViewById(R.id.btn_next);
        this.f5457b0 = (TextView) findViewById(R.id.txt_name);
        this.Z = (TextView) findViewById(R.id.txt_start_time);
        this.f5456a0 = (TextView) findViewById(R.id.txt_end_time);
        this.f5460e0 = (SeekBar) findViewById(R.id.seekBar);
        this.f5458c0 = (ImageView) findViewById(R.id.image_forward);
        this.f5459d0 = (ImageView) findViewById(R.id.image_rewind);
        this.f5460e0.setMax(100);
        this.f5460e0.setOnSeekBarChangeListener(this);
        this.f5460e0.setOnKeyListener(new j(this, 0));
        this.U.setOnClickListener(this);
        this.V.setOnClickListener(this);
        this.W.setOnClickListener(this);
        this.X.setOnClickListener(this);
        this.T.setOnClickListener(this);
        this.Y.setOnClickListener(this);
        this.U.setOnFocusChangeListener(this);
        this.V.setOnFocusChangeListener(this);
        this.W.setOnFocusChangeListener(this);
        this.X.setOnFocusChangeListener(this);
        this.T.setOnFocusChangeListener(this);
        this.Y.setOnFocusChangeListener(this);
        this.P.getVideoSurfaceView().setOnClickListener(new com.google.android.material.datepicker.n(1, this));
        this.R = ja.a.b(this, this.f5470p0.I());
        if (bundle != null) {
            this.Q = TrackSelectionParameters.fromBundle(bundle.getBundle("track_selection_parameters"));
        } else {
            if (this.f5470p0.e0()) {
                build = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, false).setPreferredTextLanguage(this.f5470p0.J()).build();
            } else {
                build = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, true).build();
            }
            this.Q = build;
        }
        this.f5465k0 = getIntent().getIntExtra("position", 0);
        this.f5468n0 = getIntent().getStringExtra("stream_id");
        this.f5463i0 = (List) new com.google.gson.j().b(getIntent().getStringExtra("epg_model"), new t9.a().f11029b);
        x(this.f5465k0);
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z9) {
        if (z9) {
            this.g0.removeCallbacks(this.f5462h0);
            w();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z9) {
        if (this.O != null && z9) {
            this.g0.removeCallbacks(this.f5473s0);
            seekBar.setProgress(i10);
            long duration = (int) ((this.O.getDuration() * i10) / 100);
            this.O.seekTo(duration);
            this.Z.setText(ja.c.y(duration, false, false));
        }
    }

    @Override // f.j, android.app.Activity
    public final void onResume() {
        String str;
        super.onResume();
        ExoPlayer exoPlayer = this.O;
        if ((exoPlayer == null || !exoPlayer.isPlaying()) && (str = this.f5467m0) != null && !str.isEmpty()) {
            y(this.f5467m0);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        if (this.O != null && seekBar.getId() == R.id.seekBar) {
            this.g0.removeCallbacks(this.f5473s0);
            long z9 = ja.c.z(seekBar.getProgress(), this.O.getDuration());
            this.O.seekTo(z9);
            this.Z.setText(ja.c.y(z9, false, false));
        }
    }

    public final void w() {
        this.f5472r0 = 10;
        a0.a aVar = new a0.a(10, this);
        this.f5462h0 = aVar;
        aVar.run();
    }

    public final void x(int i10) {
        CatchUpEpg catchUpEpg = (CatchUpEpg) this.f5463i0.get(i10);
        this.f5464j0 = catchUpEpg;
        this.f5457b0.setText(ja.c.i(catchUpEpg.getTitle()));
        this.f5467m0 = this.f5464j0.getUrl(this.f5470p0.b0(), this.f5470p0.j0(), this.f5470p0.U(), this.f5468n0);
        z();
        this.S.setVisibility(0);
        y(this.f5467m0);
        w();
    }

    public final void y(String str) {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer != null) {
            exoPlayer.release();
        }
        String o10 = c0.o(c0.I(Uri.parse(str)));
        MediaItem.Builder builder = new MediaItem.Builder();
        builder.setUri(Uri.parse(str)).setMediaMetadata(new MediaMetadata.Builder().setTitle("title").build()).setMimeType(o10);
        MediaItem build = builder.build();
        ExoPlayer.Builder builder2 = new ExoPlayer.Builder(this);
        x1.h hVar = new x1.h();
        hVar.f12737d = ja.a.d(this, this.f5470p0.I());
        s sVar = new s(this);
        sVar.f(this.R);
        sVar.g(hVar);
        ExoPlayer.Builder mediaSourceFactory = builder2.setMediaSourceFactory(sVar);
        mediaSourceFactory.setRenderersFactory(ja.a.a(this, false));
        ExoPlayer build2 = mediaSourceFactory.build();
        this.O = build2;
        build2.setTrackSelectionParameters(this.Q);
        this.O.addListener(new m(this));
        this.O.setAudioAttributes(AudioAttributes.DEFAULT, true);
        this.O.setPlayWhenReady(true);
        this.P.setPlayer(this.O);
        this.O.setMediaItem(build);
        this.O.prepare();
        this.O.play();
        Handler handler = this.g0;
        androidx.activity.i iVar = this.f5473s0;
        handler.removeCallbacks(iVar);
        handler.postDelayed(iVar, 100L);
    }

    public final void z() {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.stop();
        this.O.release();
        this.O = null;
        this.P.setPlayer(null);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }
}
