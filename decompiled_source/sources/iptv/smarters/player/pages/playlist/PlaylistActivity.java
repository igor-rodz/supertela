package iptv.smarters.player.pages.playlist;

import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.a;
import androidx.fragment.app.k0;
import androidx.fragment.app.t;
import androidx.media3.common.MediaItem;
import androidx.recyclerview.widget.GridLayoutManager;
import com.google.android.gms.internal.play_billing.s1;
import ga.c0;
import iptv.smarters.player.R;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.base.helper.c;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.base.m;
import iptv.smarters.player.base.r;
import iptv.smarters.player.base.view.LiveVerticalGridView;
import iptv.smarters.player.models.AppInfoModel;
import iptv.smarters.player.models.DataRequestBody;
import iptv.smarters.player.pages.MainActivity;
import iptv.smarters.player.pages.playlist.PlaylistActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import k.e0;
import na.f;
import na.l0;
import na.w;
import org.apache.hc.core5.util.d;
import org.json.JSONException;
import org.json.JSONObject;
import pl.droidsonroids.gif.GifImageView;
import sa.b;
import y3.x;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class PlaylistActivity extends m {
    public static final /* synthetic */ int L0 = 0;
    public c0 C0;
    public f F0;
    public GifImageView H0;
    public c J0;

    /* renamed from: i0, reason: collision with root package name */
    public LiveVerticalGridView f5568i0;

    /* renamed from: j0, reason: collision with root package name */
    public TextView f5569j0;

    /* renamed from: k0, reason: collision with root package name */
    public TextView f5570k0;

    /* renamed from: l0, reason: collision with root package name */
    public TextView f5571l0;

    /* renamed from: m0, reason: collision with root package name */
    public TextView f5572m0;

    /* renamed from: n0, reason: collision with root package name */
    public TextView f5573n0;

    /* renamed from: o0, reason: collision with root package name */
    public TextView f5574o0;

    /* renamed from: p0, reason: collision with root package name */
    public TextView f5575p0;

    /* renamed from: q0, reason: collision with root package name */
    public TextView f5576q0;

    /* renamed from: r0, reason: collision with root package name */
    public TextView f5577r0;

    /* renamed from: s0, reason: collision with root package name */
    public TextView f5578s0;

    /* renamed from: t0, reason: collision with root package name */
    public TextView f5579t0;
    public TextView u0;

    /* renamed from: v0, reason: collision with root package name */
    public Button f5580v0;
    public Button w0;

    /* renamed from: x0, reason: collision with root package name */
    public Button f5581x0;

    /* renamed from: y0, reason: collision with root package name */
    public ImageView f5582y0;

    /* renamed from: z0, reason: collision with root package name */
    public final SimpleDateFormat f5583z0 = new SimpleDateFormat("yyyy-MM-dd");
    public long A0 = 0;
    public List B0 = new ArrayList();
    public int D0 = 0;
    public int E0 = 0;
    public AppInfoModel.UrlModel G0 = null;
    public boolean I0 = false;
    public int K0 = 0;

    @Override // iptv.smarters.player.base.m
    public final void A(boolean z9) {
        if (z9) {
            this.H0.setVisibility(8);
            z zVar = this.Q;
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor edit = ((SharedPreferences) zVar.f5361b).edit();
            edit.putLong("last_playlist_date", currentTimeMillis);
            edit.apply();
            z zVar2 = this.Q;
            int i10 = this.D0;
            SharedPreferences.Editor edit2 = ((SharedPreferences) zVar2.f5361b).edit();
            edit2.putInt("playlist_position", i10);
            edit2.apply();
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.addFlags(268468224);
            startActivity(intent);
            finish();
            return;
        }
        this.H0.setVisibility(8);
        k0 p2 = p();
        p2.getClass();
        a aVar = new a(p2);
        t B = p2.B("fragment_no_connection");
        if (B != null) {
            android.support.v4.media.session.a.x(aVar, B, null, true);
            return;
        }
        String playlist_is_not_working = this.P.getPlaylist_is_not_working();
        l0 l0Var = new l0();
        l0Var.E0 = this;
        l0Var.G0 = playlist_is_not_working;
        l0Var.D0 = new d(9, this);
        l0Var.T(p2, "fragment_no_connection");
    }

    @Override // iptv.smarters.player.base.m
    public final void Q() {
        this.H0.setVisibility(8);
    }

    @Override // iptv.smarters.player.base.m
    public final void T() {
        try {
            AppInfoModel.UrlModel urlModel = this.G0;
            if (urlModel != null) {
                this.B0.remove(urlModel);
                c0 c0Var = this.C0;
                c0Var.f4422d = this.B0;
                c0Var.d();
                this.O.setResult(this.B0);
                this.Q.n0(this.O);
                ja.c.A(this.O, this);
                O();
            }
        } catch (Exception unused) {
        }
    }

    @Override // iptv.smarters.player.base.m
    public final void U(DataRequestBody dataRequestBody) {
        try {
            if (dataRequestBody.getData() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(f6.a.z(dataRequestBody.getData()));
                    if (jSONObject.has("status") && jSONObject.getString("status").equalsIgnoreCase("true")) {
                        this.O.setIs_trial(2);
                        this.O.setIs_google_pay(true);
                        SharedPreferences.Editor edit = ((SharedPreferences) this.Q.f5361b).edit();
                        edit.putBoolean("is_changed", true);
                        edit.apply();
                        this.Q.n0(this.O);
                        this.f5580v0.setVisibility(8);
                        y(this.O);
                        return;
                    }
                    throw new RuntimeException(new Exception());
                } catch (JSONException unused) {
                    throw new RuntimeException(new Exception());
                }
            }
        } catch (Exception unused2) {
            if (this.K0 < 3) {
                Z();
            }
        }
    }

    @Override // iptv.smarters.player.base.m
    public final void X() {
        this.H0.setVisibility(0);
    }

    public final void Z() {
        String str = this.Q.z() + "_" + MyApp.f5312y;
        long currentTimeMillis = System.currentTimeMillis();
        String replaceAll = f6.a.w(ja.c.k(this) + currentTimeMillis + (2 * currentTimeMillis)).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID);
        String replaceAll2 = f6.a.w(ja.c.k(this) + "___" + str).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID);
        String replaceAll3 = f6.a.w(ja.c.k(this) + "___" + str + "__" + currentTimeMillis).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ja.c.k(this));
        sb2.append(currentTimeMillis);
        s1.n(this, 4000, new DataRequestBody(f6.a.x(ja.c.l(this), this.O.getPrice(), this.Q.z())), r.f5394e.replace("%s%", this.O.getPay().getPath()), replaceAll, replaceAll2, replaceAll3, f6.a.w(sb2.toString()).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID), f6.a.w(ja.c.k(this)).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID), f6.a.u(ja.c.k(this)).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID));
        this.K0 = this.K0 + 1;
    }

    public final void a0() {
        try {
            this.A0 = this.f5583z0.parse(this.O.getExpiredDate()).getTime();
        } catch (Exception unused) {
            this.A0 = 0L;
        }
        AppInfoModel appInfoModel = this.O;
        if (appInfoModel != null) {
            if (appInfoModel.getIs_trial() != 2 && this.A0 - new Date().getTime() <= 604800000) {
                int i10 = 0;
                if (this.A0 - new Date().getTime() > 0) {
                    this.f5570k0.setText(this.P.getTv_is_trial());
                    this.f5571l0.setText(this.P.getStr_trial_description());
                    this.f5571l0.setVisibility(0);
                } else {
                    this.f5570k0.setText(this.P.getTv_mac_expired());
                    this.f5571l0.setVisibility(8);
                }
                Button button = this.f5580v0;
                if (this.O.getPay() == null || !this.O.getPay().isEnabled()) {
                    i10 = 8;
                }
                button.setVisibility(i10);
            } else {
                this.f5570k0.setText(this.P.getMac_activated());
                this.f5580v0.setVisibility(8);
                this.f5572m0.setText(this.P.getEnjoy_tv());
                this.f5571l0.setVisibility(8);
            }
        }
        if (ja.c.b()) {
            this.f5580v0.setVisibility(8);
        }
    }

    public final void b0(int i10) {
        k0 p2 = p();
        a b4 = e0.b(p2, p2);
        t B = p2.B("fragment_add");
        if (B != null) {
            android.support.v4.media.session.a.x(b4, B, null, false);
            return;
        }
        b bVar = new b(this);
        f fVar = new f();
        fVar.N0 = this;
        fVar.Z0 = bVar;
        fVar.S0 = i10;
        this.F0 = fVar;
        fVar.T(p2, "fragment_add");
    }

    @Override // f.j, a0.j, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 4) {
                switch (keyCode) {
                    case 19:
                        if (this.f5581x0.hasFocus()) {
                            this.f5581x0.setFocusable(false);
                            this.f5568i0.post(new a0.a(26, this));
                            return true;
                        }
                        break;
                    case 20:
                        if (this.E0 > this.B0.size() - 3) {
                            this.f5581x0.setFocusable(true);
                            this.f5581x0.requestFocus();
                            return true;
                        }
                        break;
                    case 21:
                        if (this.f5581x0.hasFocus()) {
                            this.f5581x0.setFocusable(false);
                            this.f5568i0.post(new a0.a(26, this));
                            return true;
                        }
                        if (this.f5580v0.hasFocus()) {
                            this.f5581x0.requestFocus();
                            return true;
                        }
                        break;
                    case 22:
                        if (this.f5581x0.hasFocus() && this.f5580v0.getVisibility() == 0) {
                            this.f5580v0.setFocusable(true);
                            this.f5580v0.requestFocus();
                            return true;
                        }
                        int i10 = this.E0;
                        if (i10 % 3 == 2 || i10 == this.B0.size()) {
                            this.f5581x0.setFocusable(true);
                            this.f5581x0.requestFocus();
                            return true;
                        }
                        break;
                }
            } else if (this.I0) {
                finish();
            } else {
                k0 p2 = p();
                a b4 = e0.b(p2, p2);
                t B = p2.B("fragment_exit");
                if (B != null) {
                    android.support.v4.media.session.a.x(b4, B, null, false);
                    return true;
                }
                w U = w.U(this.P.getExit(), this.P.getExit_description(), this.P.getStr_yes(), this.P.getNo());
                U.E0 = new b(this);
                U.T(p2, "fragment_exit");
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v56, types: [y3.x, ga.c0] */
    @Override // iptv.smarters.player.base.m, f.j, androidx.activity.m, a0.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ja.c.a(this);
        setContentView(R.layout.activity_playlist);
        AppInfoModel appInfoModel = this.O;
        if (appInfoModel != null) {
            this.B0 = appInfoModel.getResult();
            int g = iptv.smarters.player.base.helper.d.g(this);
            this.D0 = g;
            this.E0 = g;
        }
        this.P = iptv.smarters.player.base.helper.d.j(this);
        this.f5568i0 = (LiveVerticalGridView) findViewById(R.id.recycler_playlist);
        this.f5569j0 = (TextView) findViewById(R.id.txt_mac_address);
        this.f5570k0 = (TextView) findViewById(R.id.str_mac_trial);
        this.f5571l0 = (TextView) findViewById(R.id.str_trial);
        this.f5576q0 = (TextView) findViewById(R.id.str_scan_code);
        this.f5581x0 = (Button) findViewById(R.id.btn_reload);
        this.f5577r0 = (TextView) findViewById(R.id.str_device_key);
        this.f5572m0 = (TextView) findViewById(R.id.txt_description);
        this.f5574o0 = (TextView) findViewById(R.id.str_mac_address);
        this.f5575p0 = (TextView) findViewById(R.id.txt_device_key);
        this.f5573n0 = (TextView) findViewById(R.id.txt_version);
        this.f5578s0 = (TextView) findViewById(R.id.notiTitle);
        this.f5579t0 = (TextView) findViewById(R.id.notiContent);
        this.u0 = (TextView) findViewById(R.id.str_upload);
        this.w0 = (Button) findViewById(R.id.btn_web_site);
        this.f5582y0 = (ImageView) findViewById(R.id.image_logo);
        ((TextView) findViewById(R.id.txt_add)).setText(this.P.getPlaylists());
        this.H0 = (GifImageView) findViewById(R.id.progress_bar);
        Button button = (Button) findViewById(R.id.btn_pay);
        this.f5580v0 = button;
        button.setText(this.P.getPay_with_google_pay());
        Button button2 = (Button) findViewById(R.id.btn_reload);
        button2.setText(this.P.getReload());
        final int i10 = 1;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: sa.a

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ PlaylistActivity f10621r;

            {
                this.f10621r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                PlaylistActivity playlistActivity = this.f10621r;
                switch (i11) {
                    case 0:
                        playlistActivity.J0.n();
                        return;
                    case 1:
                        int i12 = PlaylistActivity.L0;
                        playlistActivity.O();
                        return;
                    case 2:
                        int i13 = PlaylistActivity.L0;
                        playlistActivity.getClass();
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://iptvsmart4kplayer.com/manage/"));
                            intent.addFlags(276856832);
                            playlistActivity.startActivity(intent);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        String charSequence = playlistActivity.f5569j0.getText().toString();
                        ClipboardManager clipboardManager = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                    default:
                        String charSequence2 = playlistActivity.f5575p0.getText().toString();
                        ClipboardManager clipboardManager2 = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager2 != null) {
                            clipboardManager2.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence2));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        final int i11 = 2;
        this.w0.setOnClickListener(new View.OnClickListener(this) { // from class: sa.a

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ PlaylistActivity f10621r;

            {
                this.f10621r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i11;
                PlaylistActivity playlistActivity = this.f10621r;
                switch (i112) {
                    case 0:
                        playlistActivity.J0.n();
                        return;
                    case 1:
                        int i12 = PlaylistActivity.L0;
                        playlistActivity.O();
                        return;
                    case 2:
                        int i13 = PlaylistActivity.L0;
                        playlistActivity.getClass();
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://iptvsmart4kplayer.com/manage/"));
                            intent.addFlags(276856832);
                            playlistActivity.startActivity(intent);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        String charSequence = playlistActivity.f5569j0.getText().toString();
                        ClipboardManager clipboardManager = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                    default:
                        String charSequence2 = playlistActivity.f5575p0.getText().toString();
                        ClipboardManager clipboardManager2 = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager2 != null) {
                            clipboardManager2.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence2));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        final int i12 = 3;
        final int i13 = 0;
        if (iptv.smarters.player.base.helper.d.m(this)) {
            this.f5568i0.setNumColumns(3);
            this.f5568i0.setLoop(false);
            this.f5568i0.setPreserveFocusAfterLayout(true);
            this.f5582y0.setVisibility(0);
            this.w0.setVisibility(8);
            this.f5576q0.setVisibility(0);
        } else {
            this.f5568i0.setLayoutManager(new GridLayoutManager(3));
            this.f5582y0.setVisibility(8);
            this.w0.setVisibility(0);
            this.f5576q0.setVisibility(8);
        }
        this.w0.setText(this.P.getOpen_website());
        this.f5578s0.setText(this.P.getAppDescription());
        this.f5579t0.setText(this.P.getAppGeneralPlayer());
        this.u0.setText(this.P.getTo_add_manage());
        this.f5574o0.setText(this.P.getMac_address());
        if (this.Q.Q() != null && !this.Q.Q().isEmpty() && this.Q.y() != null && !this.Q.y().isEmpty()) {
            this.f5569j0.setText(this.Q.Q());
            this.f5575p0.setText(this.Q.y());
        } else {
            O();
        }
        this.f5576q0.setText(this.P.getScan_code());
        this.f5577r0.setText(this.P.getDevice_key());
        ArrayList arrayList = MyApp.f5308u;
        ((MyApp) ((Application) getApplicationContext())).getClass();
        MyApp.c();
        ((MyApp) ((Application) getApplicationContext())).b();
        this.f5573n0.setText("v" + MyApp.f5312y);
        if (ja.c.h(this.O)) {
            findViewById(R.id.mac_info_layout).setVisibility(8);
        }
        ((ImageView) findViewById(R.id.imCopyMac)).setOnClickListener(new View.OnClickListener(this) { // from class: sa.a

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ PlaylistActivity f10621r;

            {
                this.f10621r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i12;
                PlaylistActivity playlistActivity = this.f10621r;
                switch (i112) {
                    case 0:
                        playlistActivity.J0.n();
                        return;
                    case 1:
                        int i122 = PlaylistActivity.L0;
                        playlistActivity.O();
                        return;
                    case 2:
                        int i132 = PlaylistActivity.L0;
                        playlistActivity.getClass();
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://iptvsmart4kplayer.com/manage/"));
                            intent.addFlags(276856832);
                            playlistActivity.startActivity(intent);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        String charSequence = playlistActivity.f5569j0.getText().toString();
                        ClipboardManager clipboardManager = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                    default:
                        String charSequence2 = playlistActivity.f5575p0.getText().toString();
                        ClipboardManager clipboardManager2 = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager2 != null) {
                            clipboardManager2.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence2));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        final int i14 = 4;
        ((ImageView) findViewById(R.id.imCopyKey)).setOnClickListener(new View.OnClickListener(this) { // from class: sa.a

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ PlaylistActivity f10621r;

            {
                this.f10621r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i14;
                PlaylistActivity playlistActivity = this.f10621r;
                switch (i112) {
                    case 0:
                        playlistActivity.J0.n();
                        return;
                    case 1:
                        int i122 = PlaylistActivity.L0;
                        playlistActivity.O();
                        return;
                    case 2:
                        int i132 = PlaylistActivity.L0;
                        playlistActivity.getClass();
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://iptvsmart4kplayer.com/manage/"));
                            intent.addFlags(276856832);
                            playlistActivity.startActivity(intent);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        String charSequence = playlistActivity.f5569j0.getText().toString();
                        ClipboardManager clipboardManager = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                    default:
                        String charSequence2 = playlistActivity.f5575p0.getText().toString();
                        ClipboardManager clipboardManager2 = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager2 != null) {
                            clipboardManager2.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence2));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        this.I0 = getIntent().getBooleanExtra("is_home", false);
        this.X = false;
        m.W(false);
        if (this.B0 == null) {
            this.B0 = new ArrayList();
        }
        a0();
        List list = this.B0;
        String add_playlist = this.P.getAdd_playlist();
        int i15 = this.D0;
        boolean h = ja.c.h(this.O);
        bc.c cVar = new bc.c(9, this);
        ?? xVar = new x();
        xVar.f4423e = -1;
        xVar.f4422d = new ArrayList(list);
        xVar.f4424f = cVar;
        xVar.f4423e = i15;
        xVar.h = h;
        xVar.g = add_playlist;
        this.C0 = xVar;
        this.f5568i0.setAdapter(xVar);
        this.f5568i0.post(new a0.a(26, this));
        this.J0 = new c(this, new b(this));
        this.f5580v0.setOnClickListener(new View.OnClickListener(this) { // from class: sa.a

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ PlaylistActivity f10621r;

            {
                this.f10621r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i13;
                PlaylistActivity playlistActivity = this.f10621r;
                switch (i112) {
                    case 0:
                        playlistActivity.J0.n();
                        return;
                    case 1:
                        int i122 = PlaylistActivity.L0;
                        playlistActivity.O();
                        return;
                    case 2:
                        int i132 = PlaylistActivity.L0;
                        playlistActivity.getClass();
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://iptvsmart4kplayer.com/manage/"));
                            intent.addFlags(276856832);
                            playlistActivity.startActivity(intent);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        String charSequence = playlistActivity.f5569j0.getText().toString();
                        ClipboardManager clipboardManager = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                    default:
                        String charSequence2 = playlistActivity.f5575p0.getText().toString();
                        ClipboardManager clipboardManager2 = (ClipboardManager) playlistActivity.getSystemService("clipboard");
                        if (clipboardManager2 != null) {
                            clipboardManager2.setPrimaryClip(ClipData.newPlainText("Copied Text", charSequence2));
                            Toast.makeText(playlistActivity, "Copied to clipboard", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
    }

    @Override // iptv.smarters.player.base.m, f.j, android.app.Activity
    public final void onDestroy() {
        h4.a aVar;
        super.onDestroy();
        c cVar = this.J0;
        if (cVar != null && (aVar = (h4.a) cVar.f5349d) != null && aVar.p()) {
            ((h4.a) cVar.f5349d).b();
        }
    }

    @Override // iptv.smarters.player.base.m
    public final void y(AppInfoModel appInfoModel) {
        Q();
        this.O = appInfoModel;
        if (appInfoModel != null) {
            List<AppInfoModel.UrlModel> result = appInfoModel.getResult();
            this.B0 = result;
            if (result == null) {
                this.B0 = new ArrayList();
            }
            this.f5569j0.setText(this.Q.Q());
            this.f5575p0.setText(this.Q.y());
            a0();
            c0 c0Var = this.C0;
            c0Var.f4422d = this.B0;
            c0Var.d();
        }
    }

    @Override // iptv.smarters.player.base.m
    public final void S() {
    }
}
