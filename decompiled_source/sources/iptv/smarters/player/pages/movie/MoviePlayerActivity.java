package iptv.smarters.player.pages.movie;

import a0.a;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.activity.i;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.k0;
import androidx.fragment.app.t;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.s;
import androidx.media3.ui.AspectRatioFrameLayout;
import androidx.media3.ui.PlayerView;
import com.bumptech.glide.b;
import com.bumptech.glide.k;
import com.google.gson.j;
import ha.e;
import ha.f;
import iptv.smarters.player.R;
import iptv.smarters.player.base.helper.d;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.base.n;
import iptv.smarters.player.base.r;
import iptv.smarters.player.base.view.SubtitleView;
import iptv.smarters.player.models.MovieModel;
import iptv.smarters.player.models.SubtitleLinkModel;
import iptv.smarters.player.models.SubtitleModel;
import iptv.smarters.player.models.TrackInfoObj;
import iptv.smarters.player.models.WordModels;
import iptv.smarters.player.pages.series.q;
import ja.c;
import java.util.ArrayList;
import k.e0;
import n1.c0;
import na.a1;
import na.j0;
import na.t0;
import na.w;
import na.x0;
import org.apache.hc.client5.http.entity.mime.MimeConsts;
import org.json.JSONObject;
import ra.l;
import ra.m;
import ra.o;
import x1.h;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class MoviePlayerActivity extends n implements View.OnClickListener, View.OnFocusChangeListener, SeekBar.OnSeekBarChangeListener, e, f {
    public static final /* synthetic */ int U0 = 0;
    public a F0;
    public w G0;
    public w H0;
    public j0 I0;
    public z K0;
    public int O0;
    public MovieModel V;
    public ViewSwitcher W;
    public ConstraintLayout X;
    public ImageView Y;
    public ImageView Z;

    /* renamed from: a0, reason: collision with root package name */
    public TextView f5545a0;

    /* renamed from: b0, reason: collision with root package name */
    public TextView f5546b0;

    /* renamed from: c0, reason: collision with root package name */
    public TextView f5547c0;

    /* renamed from: d0, reason: collision with root package name */
    public TextView f5548d0;
    public String g0;

    /* renamed from: h0, reason: collision with root package name */
    public String f5551h0;

    /* renamed from: k0, reason: collision with root package name */
    public ImageButton f5554k0;

    /* renamed from: l0, reason: collision with root package name */
    public ImageButton f5555l0;

    /* renamed from: m0, reason: collision with root package name */
    public ImageButton f5556m0;

    /* renamed from: n0, reason: collision with root package name */
    public ImageButton f5557n0;

    /* renamed from: o0, reason: collision with root package name */
    public ImageButton f5558o0;

    /* renamed from: p0, reason: collision with root package name */
    public ImageButton f5559p0;

    /* renamed from: q0, reason: collision with root package name */
    public ImageButton f5560q0;

    /* renamed from: r0, reason: collision with root package name */
    public ImageButton f5561r0;

    /* renamed from: s0, reason: collision with root package name */
    public ImageButton f5562s0;

    /* renamed from: t0, reason: collision with root package name */
    public TextView f5563t0;
    public TextView u0;

    /* renamed from: v0, reason: collision with root package name */
    public TextView f5564v0;
    public TextView w0;

    /* renamed from: x0, reason: collision with root package name */
    public ImageView f5565x0;

    /* renamed from: y0, reason: collision with root package name */
    public ImageView f5566y0;

    /* renamed from: z0, reason: collision with root package name */
    public SeekBar f5567z0;

    /* renamed from: e0, reason: collision with root package name */
    public String f5549e0 = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: f0, reason: collision with root package name */
    public String f5550f0 = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: i0, reason: collision with root package name */
    public String f5552i0 = MediaItem.DEFAULT_MEDIA_ID;

    /* renamed from: j0, reason: collision with root package name */
    public String f5553j0 = MediaItem.DEFAULT_MEDIA_ID;
    public long A0 = 0;
    public int B0 = 0;
    public int C0 = 0;
    public int D0 = 1;
    public final Handler E0 = new Handler();
    public String J0 = "1920x1080";
    public WordModels L0 = new WordModels();
    public int M0 = 0;
    public int N0 = 0;
    public String P0 = MediaItem.DEFAULT_MEDIA_ID;
    public String Q0 = MediaItem.DEFAULT_MEDIA_ID;
    public String R0 = MediaItem.DEFAULT_MEDIA_ID;
    public boolean S0 = false;
    public final i T0 = new i(29, this);

    public final void A() {
        this.O0 = 10;
        a aVar = new a(24, this);
        this.F0 = aVar;
        aVar.run();
    }

    public final void B(long j8, String str) {
        TrackSelectionParameters.Builder trackTypeDisabled;
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer != null) {
            exoPlayer.release();
        }
        String o10 = c0.o(c0.I(Uri.parse(str)));
        MediaItem.Builder builder = new MediaItem.Builder();
        builder.setUri(Uri.parse(str)).setMediaMetadata(new MediaMetadata.Builder().setTitle("title").build()).setMimeType(o10);
        MediaItem build = builder.build();
        if (this.K0.e0()) {
            trackTypeDisabled = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, false).setPreferredTextLanguage(this.K0.J());
        } else {
            trackTypeDisabled = new TrackSelectionParameters.Builder(this).setTrackTypeDisabled(3, true);
        }
        TrackSelectionParameters build2 = trackTypeDisabled.build();
        ExoPlayer.Builder builder2 = new ExoPlayer.Builder(this);
        h hVar = new h();
        hVar.f12737d = ja.a.d(this, this.K0.I());
        DataSource.Factory b4 = ja.a.b(this, this.K0.I());
        s sVar = new s(this);
        sVar.f(b4);
        sVar.g(hVar);
        ExoPlayer build3 = builder2.setMediaSourceFactory(sVar).setRenderersFactory(ja.a.a(this, true)).build();
        this.O = build3;
        build3.setTrackSelectionParameters(build2);
        this.O.addListener(new o(this));
        this.O.addAnalyticsListener(new m(this));
        this.O.setAudioAttributes(AudioAttributes.DEFAULT, true);
        this.O.setPlayWhenReady(true);
        this.P.setPlayer(this.O);
        this.O.setMediaItem(build);
        this.O.prepare();
        this.O.play();
        if (j8 > 0) {
            this.O.seekTo(j8);
        }
        Handler handler = this.E0;
        i iVar = this.T0;
        handler.removeCallbacks(iVar);
        handler.postDelayed(iVar, 100L);
    }

    public final void C() {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer == null) {
            return;
        }
        if (exoPlayer.getCurrentPosition() > 120000 && this.O.getCurrentPosition() + 60000 < this.O.getDuration()) {
            z.E0(this).a(this.V.getStream_id(), this.f5552i0, true, this.O.getCurrentPosition(), (int) ((this.O.getCurrentPosition() * 100) / this.O.getDuration()), new l(this, 0));
        } else {
            z.E0(this).a(this.V.getStream_id(), this.f5552i0, false, 0L, 0, new l(this, 1));
        }
        this.O.stop();
        this.O.release();
        this.O = null;
        this.P.setPlayer(null);
    }

    public final void D(int i10) {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer != null) {
            long currentPosition = exoPlayer.getCurrentPosition();
            long duration = this.O.getDuration();
            int i11 = this.C0 + i10;
            this.C0 = i11;
            long j8 = i11 * 1000;
            if (duration < j8) {
                this.O.seekTo(duration - 10);
            } else {
                this.O.seekTo(j8 + currentPosition);
            }
            this.C0 = 0;
            Handler handler = this.E0;
            i iVar = this.T0;
            handler.removeCallbacks(iVar);
            handler.postDelayed(iVar, 100L);
        }
    }

    public final void E(int i10) {
        ExoPlayer exoPlayer = this.O;
        if (exoPlayer != null) {
            long currentPosition = exoPlayer.getCurrentPosition();
            int i11 = this.C0 + i10;
            this.C0 = i11;
            long j8 = i11 * 1000;
            if (currentPosition < j8) {
                this.O.seekTo(1L);
            } else {
                this.O.seekTo(currentPosition - j8);
            }
            this.C0 = 0;
            Handler handler = this.E0;
            i iVar = this.T0;
            handler.removeCallbacks(iVar);
            handler.postDelayed(iVar, 100L);
        }
    }

    public final void F() {
        this.E0.removeCallbacks(this.F0);
        this.S.setVisibility(0);
        this.f5555l0.requestFocus();
        A();
    }

    public final void G() {
        k0 p2 = p();
        androidx.fragment.app.a b4 = e0.b(p2, p2);
        t B = p2.B("fragment_exit");
        if (B != null) {
            android.support.v4.media.session.a.x(b4, B, null, false);
            return;
        }
        w U = w.U(this.L0.getStop_playback(), this.L0.getPlayback_description(), this.L0.getStr_yes(), this.L0.getNo());
        this.H0 = U;
        U.E0 = new ra.n(this, 0);
        U.T(p2, "fragment_exit");
    }

    public final void H(ArrayList arrayList) {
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
            x0.U(this, arrayList2, this.M0, true, new androidx.media3.exoplayer.source.n(this, 13, arrayList)).T(p2, "fragment_subtitle");
        }
    }

    public final void I(ArrayList arrayList, boolean z9) {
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
            i10 = this.M0;
        } else {
            i10 = this.N0;
        }
        x0.U(this, n6, i10, z9, new q(this, z9, arrayList, 4)).T(p2, "fragment_subtitle");
    }

    @Override // ha.e
    public final void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                SubtitleModel subtitleModel = (SubtitleModel) new j().c(jSONObject.toString(), new t9.a(SubtitleModel.class));
                if (!subtitleModel.getDataModels().isEmpty()) {
                    H(d.h(subtitleModel.getDataModels()));
                    return;
                } else {
                    Toast.makeText(getApplicationContext(), this.L0.getNo_subtitle(), 1).show();
                    return;
                }
            } catch (Exception unused) {
                e0.j(this.L0, getApplicationContext(), 1);
                return;
            }
        }
        e0.j(this.L0, getApplicationContext(), 1);
    }

    @Override // f.j, a0.j, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 4) {
                if (keyCode != 85) {
                    if (keyCode != 89) {
                        if (keyCode != 90) {
                            switch (keyCode) {
                                case 19:
                                    if (!this.f5558o0.hasFocus() && !this.f5560q0.hasFocus() && !this.f5559p0.hasFocus() && !this.f5561r0.hasFocus() && !this.Z.hasFocus()) {
                                        if (!this.f5554k0.hasFocus() && !this.f5555l0.hasFocus() && !this.f5556m0.hasFocus()) {
                                            if (this.f5567z0.hasFocus()) {
                                                this.f5562s0.requestFocus();
                                                return true;
                                            }
                                        } else {
                                            this.f5567z0.requestFocus();
                                            return true;
                                        }
                                    } else {
                                        this.W.showPrevious();
                                        this.f5555l0.requestFocus();
                                        return true;
                                    }
                                    break;
                                case 20:
                                    if (this.S.getVisibility() == 8) {
                                        F();
                                        return true;
                                    }
                                    if (this.f5562s0.hasFocus()) {
                                        this.f5567z0.requestFocus();
                                        return true;
                                    }
                                    if (this.f5567z0.hasFocus()) {
                                        this.f5555l0.requestFocus();
                                        return true;
                                    }
                                    if (this.f5554k0.hasFocus() || this.f5555l0.hasFocus() || this.f5556m0.hasFocus()) {
                                        this.W.showNext();
                                        this.f5558o0.requestFocus();
                                        return true;
                                    }
                                    break;
                                case 23:
                                    if (this.S.getVisibility() == 8) {
                                        F();
                                        return true;
                                    }
                                    break;
                            }
                        }
                        if (this.S.getVisibility() == 8) {
                            this.f5565x0.setVisibility(0);
                            D(10);
                        }
                    }
                    if (this.S.getVisibility() == 8) {
                        this.f5566y0.setVisibility(0);
                        E(10);
                    }
                } else {
                    ExoPlayer exoPlayer = this.O;
                    if (exoPlayer != null) {
                        if (exoPlayer.getPlayWhenReady()) {
                            this.O.setPlayWhenReady(false);
                            this.f5555l0.setImageResource(R.drawable.ic_play);
                        } else {
                            this.O.setPlayWhenReady(true);
                            this.f5555l0.setImageResource(R.drawable.ic_pause);
                        }
                    }
                }
            } else {
                j0 j0Var = this.I0;
                if (j0Var != null && j0Var.p()) {
                    this.I0.Q(false, false);
                    return true;
                }
                if (this.S.getVisibility() == 0) {
                    if (this.X.getVisibility() == 0) {
                        this.W.showPrevious();
                    }
                    this.S.setVisibility(8);
                    return true;
                }
                G();
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // ha.f
    public final void g(JSONObject jSONObject) {
        if (jSONObject != null) {
            SubtitleLinkModel subtitleLinkModel = (SubtitleLinkModel) new j().c(jSONObject.toString(), new t9.a(SubtitleLinkModel.class));
            ExoPlayer exoPlayer = this.O;
            if (exoPlayer != null && exoPlayer.getMediaItemCount() > 0) {
                this.P.getSubtitleView().setVisibility(8);
                this.R.setVisibility(0);
                this.R.setPlayer(this.O);
                this.R.setSubSource(subtitleLinkModel.getLink());
                return;
            }
            return;
        }
        e0.j(this.L0, getApplicationContext(), 1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (view.getId() == R.id.btn_fav) {
            if (c.g(this.f5551h0)) {
                Toast.makeText(this, this.L0.getCant_add_this_movie(), 0).show();
                return;
            }
            if (this.S0) {
                this.S0 = false;
                this.f5557n0.setColorFilter(getResources().getColor(R.color.gray));
                z.E0(this).b(this.V.getName(), false, new l(this, 2));
                return;
            } else {
                this.S0 = true;
                this.f5557n0.setColorFilter(getResources().getColor(R.color.yellow));
                z.E0(this).b(this.V.getName(), true, new l(this, 3));
                return;
            }
        }
        if (id2 == R.id.btn_opensub) {
            String str = this.f5552i0;
            if (str != null && !str.isEmpty()) {
                ha.d dVar = new ha.d(1, false);
                dVar.B(r.f5400m + this.f5552i0, r.f5403p);
                dVar.f4809r = this;
                return;
            }
            e0.j(this.L0, getApplicationContext(), 1);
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
            androidx.activity.d dVar2 = new androidx.activity.d(10, this);
            a1 a1Var = new a1();
            a1Var.A0 = this;
            a1Var.X0 = dVar2;
            a1Var.T(p2, "fragment_subtitle_setting");
            return;
        }
        Handler handler = this.E0;
        if (id2 == R.id.btn_rewind) {
            handler.removeCallbacks(this.F0);
            A();
            E(10);
            return;
        }
        if (id2 == R.id.btn_forward) {
            handler.removeCallbacks(this.F0);
            A();
            D(10);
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
                    this.f5555l0.setImageResource(R.drawable.ic_play);
                    return;
                } else {
                    this.O.setPlayWhenReady(true);
                    this.f5555l0.setImageResource(R.drawable.ic_pause);
                    return;
                }
            }
            return;
        }
        if (id2 == R.id.btn_audio) {
            ArrayList z9 = z(1);
            if (z9.size() > 1) {
                I(z9, false);
                return;
            } else {
                Toast.makeText(getApplicationContext(), this.L0.getNo_audio(), 1).show();
                return;
            }
        }
        if (id2 == R.id.btn_sub) {
            ArrayList z10 = z(3);
            if (z10.size() > 1) {
                I(z10, true);
                return;
            } else {
                e0.j(this.L0, getApplicationContext(), 1);
                return;
            }
        }
        if (id2 == R.id.btn_resolution) {
            if (this.O != null) {
                k0 p8 = p();
                androidx.fragment.app.a b10 = e0.b(p8, p8);
                t B2 = p8.B("fragment_resolution");
                if (B2 != null) {
                    android.support.v4.media.session.a.x(b10, B2, null, false);
                    return;
                }
                ArrayList t3 = c.t(this.L0.getFill(), this.L0.getStringDefaultAlt());
                int i10 = this.D0;
                l lVar = new l(this, 4);
                t0 t0Var = new t0();
                t0Var.D0 = this;
                t0Var.A0 = t3;
                t0Var.G0 = i10;
                t0Var.H0 = lVar;
                t0Var.T(p8, "fragment_resolution");
                return;
            }
            return;
        }
        if (id2 == R.id.btn_info) {
            j0 j0Var = this.I0;
            if (j0Var != null && j0Var.p()) {
                this.I0.Q(false, false);
                return;
            }
            String str2 = this.f5550f0;
            String str3 = this.g0;
            String streamIcon = this.V.getStreamIcon();
            String str4 = this.J0;
            k0 p9 = p();
            androidx.fragment.app.a b11 = e0.b(p9, p9);
            t B3 = p9.B("fragment_info");
            if (B3 != null) {
                android.support.v4.media.session.a.x(b11, B3, null, false);
                return;
            }
            j0 U = j0.U(str2, str3, streamIcon, str4, this.R0, this.P0, this.Q0);
            this.I0 = U;
            U.T(p9, "fragment_info");
            return;
        }
        if (id2 == R.id.btn_back) {
            G();
        }
    }

    @Override // iptv.smarters.player.base.n, f.j, androidx.activity.m, a0.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_movie_player);
        c.a(this);
        this.K0 = new z(this, 0);
        this.L0 = d.j(this);
        this.X = (ConstraintLayout) findViewById(R.id.ly_actions);
        this.Q = (AspectRatioFrameLayout) findViewById(R.id.video_surface_frame);
        PlayerView playerView = (PlayerView) findViewById(R.id.player_view);
        this.P = playerView;
        playerView.getSubtitleView().setApplyEmbeddedStyles(false);
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.subtitle_view);
        this.R = subtitleView;
        subtitleView.setVisibility(8);
        u3.c cVar = new u3.c(Color.parseColor(this.K0.d0()), Color.parseColor(this.K0.c0()), 0, 0, 0, null);
        this.P.getSubtitleView().a(this.K0.f0());
        this.P.getSubtitleView().setStyle(cVar);
        this.R.setTextSize(3, this.K0.f0());
        this.R.setBackgroundColor(Color.parseColor(this.K0.c0()));
        this.R.setTextColor(Color.parseColor(this.K0.d0()));
        this.S = (ConstraintLayout) findViewById(R.id.ly_control);
        this.f5562s0 = (ImageButton) findViewById(R.id.btn_back);
        this.f5554k0 = (ImageButton) findViewById(R.id.btn_rewind);
        this.f5555l0 = (ImageButton) findViewById(R.id.btn_play);
        this.f5556m0 = (ImageButton) findViewById(R.id.btn_forward);
        this.f5558o0 = (ImageButton) findViewById(R.id.btn_info);
        this.f5559p0 = (ImageButton) findViewById(R.id.btn_sub);
        this.f5557n0 = (ImageButton) findViewById(R.id.btn_fav);
        ImageButton imageButton = (ImageButton) findViewById(R.id.btn_opensub);
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.btn_sub_setting);
        this.f5560q0 = (ImageButton) findViewById(R.id.btn_audio);
        this.f5561r0 = (ImageButton) findViewById(R.id.btn_resolution);
        this.f5563t0 = (TextView) findViewById(R.id.txt_start_time);
        this.u0 = (TextView) findViewById(R.id.txt_end_time);
        this.f5565x0 = (ImageView) findViewById(R.id.image_forward);
        this.f5566y0 = (ImageView) findViewById(R.id.image_rewind);
        this.f5564v0 = (TextView) findViewById(R.id.txt_name);
        this.w0 = (TextView) findViewById(R.id.txt_resolution);
        this.Y = (ImageView) findViewById(R.id.stream_image);
        this.f5545a0 = (TextView) findViewById(R.id.txt_group);
        this.f5546b0 = (TextView) findViewById(R.id.txt_bitrate);
        this.f5547c0 = (TextView) findViewById(R.id.txt_decoder);
        this.f5548d0 = (TextView) findViewById(R.id.txt_drm);
        this.W = (ViewSwitcher) findViewById(R.id.view_switcher);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f5567z0 = seekBar;
        seekBar.setMax(100);
        this.f5567z0.setOnSeekBarChangeListener(this);
        this.f5567z0.setOnKeyListener(new iptv.smarters.player.pages.catchup.j(this, 2));
        ImageView imageView = (ImageView) findViewById(R.id.btn_pip);
        this.Z = imageView;
        imageView.setOnClickListener(this);
        this.f5554k0.setOnClickListener(this);
        this.f5555l0.setOnClickListener(this);
        this.f5556m0.setOnClickListener(this);
        this.f5558o0.setOnClickListener(this);
        this.f5559p0.setOnClickListener(this);
        this.f5560q0.setOnClickListener(this);
        this.f5562s0.setOnClickListener(this);
        this.f5561r0.setOnClickListener(this);
        this.f5557n0.setOnClickListener(this);
        imageButton.setOnClickListener(this);
        imageButton2.setOnClickListener(this);
        this.f5554k0.setOnFocusChangeListener(this);
        this.f5555l0.setOnFocusChangeListener(this);
        this.f5556m0.setOnFocusChangeListener(this);
        this.f5558o0.setOnFocusChangeListener(this);
        this.f5559p0.setOnFocusChangeListener(this);
        this.f5560q0.setOnFocusChangeListener(this);
        this.f5561r0.setOnFocusChangeListener(this);
        this.f5562s0.setOnFocusChangeListener(this);
        this.g0 = getIntent().getStringExtra("description");
        this.f5550f0 = getIntent().getStringExtra(MimeConsts.FIELD_PARAM_NAME);
        this.f5552i0 = getIntent().getStringExtra("tmdb_id");
        this.f5553j0 = getIntent().getStringExtra("stream_id");
        this.f5551h0 = getIntent().getStringExtra("category_name");
        if (this.K0.E()) {
            this.V = z.E0(this).p(this.f5550f0);
        } else if (this.f5553j0.isEmpty()) {
            this.V = z.E0(this).p(this.f5550f0);
        } else {
            this.V = z.E0(this).o(this.f5553j0);
        }
        boolean isIs_favorite = this.V.isIs_favorite();
        this.S0 = isIs_favorite;
        if (isIs_favorite) {
            this.f5557n0.setColorFilter(getResources().getColor(R.color.yellow));
        } else {
            this.f5557n0.setColorFilter(getResources().getColor(R.color.gray));
        }
        String str = this.f5552i0;
        if (str == null || str.isEmpty()) {
            this.f5552i0 = this.V.getTmdb_id();
        }
        this.f5564v0.setText(this.f5550f0);
        this.f5545a0.setText(this.f5551h0);
        String streamIcon = this.V.getStreamIcon();
        if (streamIcon != null && !streamIcon.isEmpty()) {
            ((k) b.b(this).c(this).n(streamIcon).e(R.drawable.media_placeholder)).z(this.Y);
        } else {
            ((k) b.b(this).c(this).m(Integer.valueOf(R.drawable.media_placeholder)).e(R.drawable.media_placeholder)).z(this.Y);
        }
        if (this.K0.E()) {
            this.f5549e0 = this.V.getUrl();
        } else {
            this.f5549e0 = d.f(this.K0.b0(), this.K0.j0(), this.K0.U(), this.V.getStream_id(), this.V.getExtension());
        }
        long time = this.V.getTime();
        this.A0 = time;
        if (time != 0) {
            String str2 = this.f5549e0;
            k0 p2 = p();
            androidx.fragment.app.a b4 = e0.b(p2, p2);
            t B = p2.B("fragment_resume");
            if (B != null) {
                android.support.v4.media.session.a.x(b4, B, null, false);
                return;
            }
            w U = w.U(this.L0.getResume(), this.L0.getResume_plyaback_from_ast_position(), this.L0.getStr_yes(), this.L0.getNo());
            this.G0 = U;
            U.E0 = new iptv.smarters.player.base.l(this, 24, str2);
            U.T(p2, "fragment_resume");
            return;
        }
        F();
        B(0L, this.f5549e0);
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z9) {
        if (z9) {
            this.E0.removeCallbacks(this.F0);
            A();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z9) {
        if (this.O != null && z9) {
            seekBar.setProgress(i10);
            long duration = (int) ((this.O.getDuration() * i10) / 100);
            this.O.seekTo(duration);
            this.f5563t0.setText(c.y(duration, false, false));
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
            this.E0.removeCallbacks(this.T0);
            long z9 = c.z(seekBar.getProgress(), this.O.getDuration());
            this.O.seekTo(z9);
            this.f5563t0.setText(c.y(z9, false, false));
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
        WordModels wordModels = this.L0;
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
