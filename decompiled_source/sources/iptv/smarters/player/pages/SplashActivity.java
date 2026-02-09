package iptv.smarters.player.pages;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.KeyEvent;
import android.widget.Toast;
import androidx.fragment.app.k0;
import androidx.fragment.app.t;
import androidx.media3.common.MediaItem;
import com.google.gson.j;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.base.m;
import iptv.smarters.player.models.AppInfoModel;
import iptv.smarters.player.models.DataRequestBody;
import iptv.smarters.player.pages.playlist.PlaylistActivity;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import k.e0;
import na.w;
import pl.droidsonroids.gif.GifImageView;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class SplashActivity extends m {

    /* renamed from: i0, reason: collision with root package name */
    public GifImageView f5447i0;

    /* renamed from: j0, reason: collision with root package name */
    public List f5448j0 = new ArrayList();

    /* renamed from: k0, reason: collision with root package name */
    public int f5449k0 = 0;

    @Override // iptv.smarters.player.base.m
    public final void A(boolean z9) {
        Q();
        if (z9) {
            z zVar = this.Q;
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor edit = ((SharedPreferences) zVar.f5361b).edit();
            edit.putLong("last_playlist_date", currentTimeMillis);
            edit.apply();
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.addFlags(335544320);
            startActivity(intent);
        } else {
            this.f5447i0.setVisibility(8);
            Toast.makeText(this, this.P.getPlaylist_is_not_working(), 0).show();
            startActivity(new Intent(this, (Class<?>) PlaylistActivity.class));
        }
        finish();
    }

    @Override // iptv.smarters.player.base.m
    public final void Q() {
        this.f5447i0.setVisibility(8);
    }

    @Override // iptv.smarters.player.base.m
    public final void S() {
        this.f5449k0 = iptv.smarters.player.base.helper.d.g(this);
        try {
            AppInfoModel appInfoModel = this.O;
            if (appInfoModel != null && appInfoModel.getResult() != null && !this.O.getResult().isEmpty() && (ja.c.b() || ja.c.h(this.O) || !this.O.getResult().get(0).getId().equalsIgnoreCase("0"))) {
                R(this.O.getResult().get(this.f5449k0));
                return;
            }
        } catch (Exception unused) {
        }
        startActivity(new Intent(this, (Class<?>) PlaylistActivity.class));
        finish();
    }

    @Override // iptv.smarters.player.base.m
    public final void X() {
        this.f5447i0.setVisibility(0);
    }

    public final void Z() {
        String str;
        if (this.Q.J() != null) {
            this.Q.J();
        } else {
            this.Q.s0(Locale.getDefault().getLanguage());
        }
        if (this.Q.f0() == 0) {
            if (iptv.smarters.player.base.helper.d.m(this)) {
                this.Q.B0(21);
            } else {
                this.Q.B0(12);
            }
            if (ja.c.b()) {
                this.Q.B0(25);
            }
        }
        ArrayList arrayList = MyApp.f5308u;
        ((MyApp) ((Application) getApplicationContext())).getClass();
        MyApp.c();
        ((MyApp) ((Application) getApplicationContext())).b();
        try {
            j jVar = new j();
            this.f5448j0 = new ArrayList();
            try {
                InputStream open = getAssets().open("languages.json");
                byte[] bArr = new byte[open.available()];
                open.read(bArr);
                open.close();
                str = new String(bArr, StandardCharsets.UTF_8);
            } catch (IOException e10) {
                e10.printStackTrace();
                str = MediaItem.DEFAULT_MEDIA_ID;
            }
            List list = (List) jVar.b(str, new t9.a().f11029b);
            this.f5448j0 = list;
            z zVar = this.Q;
            SharedPreferences.Editor edit = ((SharedPreferences) zVar.f5361b).edit();
            edit.putString("language_model", ((j) zVar.f5360a).g(list));
            edit.apply();
        } catch (Exception unused) {
        }
        O();
    }

    @Override // f.j, a0.j, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
            if (this.f5447i0.getVisibility() == 0) {
                this.X = true;
                startActivity(new Intent(this, (Class<?>) PlaylistActivity.class));
                finish();
                return true;
            }
            this.X = true;
            k0 p2 = p();
            androidx.fragment.app.a b4 = e0.b(p2, p2);
            t B = p2.B("fragment_exit");
            if (B != null) {
                android.support.v4.media.session.a.x(b4, B, null, false);
                return true;
            }
            w U = w.U(this.P.getExit(), this.P.getExit_description(), this.P.getStr_yes(), this.P.getNo());
            U.E0 = new ha.d(7, this);
            U.T(p2, "fragment_exit");
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r6 > 0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    @Override // iptv.smarters.player.base.m, f.j, androidx.activity.m, a0.j, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iptv.smarters.player.pages.SplashActivity.onCreate(android.os.Bundle):void");
    }

    @Override // f.j, androidx.activity.m, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        Z();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // iptv.smarters.player.base.m
    public final void y(AppInfoModel appInfoModel) {
        long j8;
        String tv_mac_expired;
        String no_playlist_description;
        this.P = iptv.smarters.player.base.helper.d.j(this);
        this.R = 0;
        try {
            j8 = new SimpleDateFormat("yyyy-MM-dd").parse(appInfoModel.getExpiredDate()).getTime();
        } catch (Exception unused) {
            j8 = 0;
        }
        if (j8 - new Date().getTime() < 604800000 && !ja.c.h(appInfoModel)) {
            if (j8 - new Date().getTime() > 0 && j8 - new Date().getTime() < 604800000) {
                String replaceFirst = this.P.getSub_remaining().replaceFirst("%s%", String.valueOf((int) ((((j8 - new Date().getTime()) / 1000) / 3600) / 24)));
                if (!appInfoModel.getResult().isEmpty() && !appInfoModel.getResult().get(0).getId().equalsIgnoreCase("0")) {
                    no_playlist_description = this.P.getTo_add_manage();
                } else {
                    no_playlist_description = this.P.getNo_playlist_description();
                }
                Y(replaceFirst, appInfoModel.getResult().size(), no_playlist_description);
                return;
            }
            if (appInfoModel.getIs_trial() == 1) {
                tv_mac_expired = this.P.getTrial_ended();
            } else {
                tv_mac_expired = this.P.getTv_mac_expired();
            }
            Y(tv_mac_expired, -1, this.P.getTo_continue() + " $" + appInfoModel.getPrice() + " " + this.P.getVia_website());
            return;
        }
        if (!appInfoModel.getResult().isEmpty()) {
            S();
        } else {
            Y(MediaItem.DEFAULT_MEDIA_ID, 0, this.P.getNo_playlist_description());
        }
    }

    @Override // iptv.smarters.player.base.m
    public final void T() {
    }

    @Override // iptv.smarters.player.base.m
    public final void U(DataRequestBody dataRequestBody) {
    }
}
