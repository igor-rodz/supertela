package iptv.smarters.player.pages;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.transition.TransitionManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextClock;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.k0;
import androidx.fragment.app.t;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.play_billing.s1;
import iptv.smarters.player.R;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.base.BaseFragment;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.base.m;
import iptv.smarters.player.base.r;
import iptv.smarters.player.base.s;
import iptv.smarters.player.base.view.LiveVerticalGridView;
import iptv.smarters.player.models.AppInfoModel;
import iptv.smarters.player.models.DataRequestBody;
import iptv.smarters.player.models.WordModels;
import iptv.smarters.player.pages.playlist.PlaylistActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import lc.i0;
import lc.u;
import na.w;
import org.json.JSONObject;
import pa.j;
import pl.droidsonroids.gif.GifImageView;
import w.n;
import y3.v0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class MainActivity extends m implements s {
    public static final /* synthetic */ int D0 = 0;

    /* renamed from: j0, reason: collision with root package name */
    public WordModels f5432j0;

    /* renamed from: k0, reason: collision with root package name */
    public z f5433k0;

    /* renamed from: l0, reason: collision with root package name */
    public RecyclerView f5434l0;

    /* renamed from: m0, reason: collision with root package name */
    public LiveVerticalGridView f5435m0;

    /* renamed from: n0, reason: collision with root package name */
    public ConstraintLayout f5436n0;

    /* renamed from: o0, reason: collision with root package name */
    public RelativeLayout f5437o0;

    /* renamed from: p0, reason: collision with root package name */
    public RelativeLayout f5438p0;

    /* renamed from: q0, reason: collision with root package name */
    public ImageView f5439q0;

    /* renamed from: r0, reason: collision with root package name */
    public ImageView f5440r0;

    /* renamed from: s0, reason: collision with root package name */
    public ImageView f5441s0;

    /* renamed from: t0, reason: collision with root package name */
    public ImageView f5442t0;
    public ImageView u0;

    /* renamed from: v0, reason: collision with root package name */
    public LinearLayout f5443v0;
    public LinearLayout w0;

    /* renamed from: x0, reason: collision with root package name */
    public e f5444x0;

    /* renamed from: y0, reason: collision with root package name */
    public e f5445y0;

    /* renamed from: i0, reason: collision with root package name */
    public String f5431i0 = "home";

    /* renamed from: z0, reason: collision with root package name */
    public boolean f5446z0 = true;
    public boolean A0 = false;
    public boolean B0 = false;
    public boolean C0 = false;

    public static void Z(MainActivity mainActivity, g gVar, Boolean bool) {
        int i10;
        String str = "settings";
        if (bool.booleanValue()) {
            String str2 = mainActivity.f5431i0;
            String str3 = gVar.f5516d;
            if (!str2.equals(str3)) {
                if (str3.equals("catch_up") && MyApp.f5310w.isEmpty()) {
                    Toast.makeText(mainActivity, "No Catch up categories", 0).show();
                } else {
                    if (str3.equals("exit")) {
                        mainActivity.i0();
                    } else if (str3.equals("account")) {
                        mainActivity.h0();
                    } else if (str3.equals("playlists")) {
                        Intent intent = new Intent(mainActivity, (Class<?>) PlaylistActivity.class);
                        intent.addFlags(C.BUFFER_FLAG_NOT_DEPENDED_ON);
                        intent.putExtra("is_home", true);
                        mainActivity.startActivity(intent);
                    } else {
                        mainActivity.f5431i0 = str3;
                        ImageView imageView = mainActivity.f5439q0;
                        if (str3.equals("settings")) {
                            i10 = R.drawable.icon_settings_selected;
                        } else {
                            i10 = R.drawable.icon_settings;
                        }
                        imageView.setImageResource(i10);
                        mainActivity.f0();
                    }
                    String str4 = mainActivity.f5431i0;
                    if (mainActivity.f5446z0) {
                        str = "exit";
                    }
                    mainActivity.C0 = Objects.equals(str4, str);
                    mainActivity.B0 = Objects.equals(mainActivity.f5431i0, "search");
                }
            }
            if (mainActivity.f5446z0) {
                mainActivity.j0();
                return;
            }
            return;
        }
        if (!iptv.smarters.player.base.helper.d.m(mainActivity) || mainActivity.f5446z0) {
            String str5 = gVar.f5516d;
            if (mainActivity.f5446z0) {
                str = "exit";
            }
            mainActivity.C0 = str5.equals(str);
            mainActivity.B0 = gVar.f5516d.equals("search");
        }
    }

    @Override // iptv.smarters.player.base.m
    public final void A(boolean z9) {
        Q();
        m.g0 = false;
        BaseFragment baseFragment = (BaseFragment) p().A(R.id.frameLayout);
        if (baseFragment != null && baseFragment.p()) {
            baseFragment.S();
        }
    }

    @Override // iptv.smarters.player.base.m
    public final void Q() {
        ((GifImageView) findViewById(R.id.image_loader)).setVisibility(8);
    }

    @Override // iptv.smarters.player.base.m
    public final void S() {
        int g = iptv.smarters.player.base.helper.d.g(this);
        try {
            AppInfoModel appInfoModel = this.O;
            if (appInfoModel != null && appInfoModel.getResult() != null && !this.O.getResult().isEmpty() && (ja.c.b() || !this.O.getResult().get(0).getId().equalsIgnoreCase("0"))) {
                R(this.O.getResult().get(g));
                return;
            }
            throw new Exception();
        } catch (Exception unused) {
            startActivity(new Intent(this, (Class<?>) PlaylistActivity.class));
            finish();
        }
    }

    @Override // iptv.smarters.player.base.m
    public final void X() {
        ((GifImageView) findViewById(R.id.image_loader)).setVisibility(0);
    }

    public final void a0() {
        List<ActivityManager.AppTask> appTasks;
        System.exit(0);
        Process.killProcess(Process.myPid());
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null && !appTasks.isEmpty()) {
            appTasks.get(0).setExcludeFromRecents(true);
        }
        finishAndRemoveTask();
    }

    public final BaseFragment b0() {
        return (BaseFragment) p().A(R.id.frameLayout);
    }

    public final ArrayList c0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new g(R.drawable.icon_search, R.drawable.icon_search_selected, this.f5432j0.getSearch(), "search"));
        arrayList.add(new g(R.drawable.icon_home, R.drawable.icon_home_selected, this.f5432j0.getHome(), "home"));
        if (!((SharedPreferences) this.f5433k0.f5361b).getBoolean("hide_live", false)) {
            arrayList.add(new g(R.drawable.icon_live, R.drawable.icon_live_selected, this.f5432j0.getLive_tv(), "live_tv"));
            arrayList.add(new g(R.drawable.icon_catch_up, R.drawable.icon_catch_up_selected, this.f5432j0.getCatch_up(), "catch_up"));
        }
        if (!((SharedPreferences) this.f5433k0.f5361b).getBoolean("hide_vod", false)) {
            arrayList.add(new g(R.drawable.icon_movie, R.drawable.icon_movie_selected, this.f5432j0.getMovies(), "films"));
        }
        if (!((SharedPreferences) this.f5433k0.f5361b).getBoolean("hide_series", false)) {
            arrayList.add(new g(R.drawable.icon_series, R.drawable.icon_series_selected, this.f5432j0.getSeries(), "series"));
        }
        arrayList.add(new g(R.drawable.icon_reload, R.drawable.icon_reload_selected, this.f5432j0.getReload_portal(), "reload"));
        arrayList.add(new g(R.drawable.icon_playlist, R.drawable.icon_playlist_selected, this.f5432j0.getChange_playlist(), "playlists"));
        arrayList.add(new g(R.drawable.icon_account, R.drawable.icon_account_selected, this.f5432j0.getAccount(), "account"));
        arrayList.add(new g(R.drawable.icon_settings, R.drawable.icon_settings_selected, this.f5432j0.getSettings(), "settings"));
        arrayList.add(new g(R.drawable.icon_exit, R.drawable.icon_exit_selected, this.f5432j0.getExit(), "exit"));
        e eVar = this.f5444x0;
        if (eVar != null) {
            eVar.h = arrayList;
            eVar.d();
        }
        e eVar2 = this.f5445y0;
        if (eVar2 != null) {
            eVar2.h = arrayList.subList(0, arrayList.size() - 3);
            eVar2.d();
        }
        return arrayList;
    }

    public final void d0(String str, j jVar) {
        this.f5431i0 = str;
        if (!str.equals((String) this.f5445y0.g)) {
            e eVar = this.f5445y0;
            eVar.g = this.f5431i0;
            eVar.d();
        }
        if (!e0(jVar)) {
            f0();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
    
        if (r3.f5446z0 != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
    
        if (r3.C0 != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
    
        if (r3.B0 != false) goto L39;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x002b. Please report as an issue. */
    @Override // f.j, a0.j, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            if (r0 != 0) goto L6a
            boolean r0 = r3.f5446z0
            r1 = 1
            if (r0 != 0) goto L20
            iptv.smarters.player.base.BaseFragment r0 = r3.b0()
            boolean r0 = r0.p()
            if (r0 == 0) goto L20
            iptv.smarters.player.base.BaseFragment r0 = r3.b0()
            boolean r0 = r0.R(r4)
            if (r0 == 0) goto L20
            goto L65
        L20:
            int r0 = r4.getKeyCode()
            r2 = 4
            if (r0 == r2) goto L66
            r2 = 82
            if (r0 == r2) goto L66
            switch(r0) {
                case 19: goto L61;
                case 20: goto L5c;
                case 21: goto L41;
                case 22: goto L2f;
                default: goto L2e;
            }
        L2e:
            goto L6a
        L2f:
            iptv.smarters.player.base.BaseFragment r0 = r3.b0()
            boolean r0 = r0.Q()
            if (r0 != 0) goto L6a
            boolean r0 = r3.f5446z0
            if (r0 == 0) goto L6a
            r3.j0()
            return r1
        L41:
            iptv.smarters.player.base.BaseFragment r0 = r3.b0()
            boolean r0 = r0.Q()
            if (r0 != 0) goto L6a
            boolean r0 = r3.A0
            if (r0 == 0) goto L57
            boolean r0 = r3.f5446z0
            if (r0 != 0) goto L57
            r3.j0()
            return r1
        L57:
            boolean r0 = r3.f5446z0
            if (r0 == 0) goto L6a
            goto L65
        L5c:
            boolean r0 = r3.C0
            if (r0 == 0) goto L6a
            goto L65
        L61:
            boolean r0 = r3.B0
            if (r0 == 0) goto L6a
        L65:
            return r1
        L66:
            r3.j0()
            return r1
        L6a:
            boolean r4 = super.dispatchKeyEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: iptv.smarters.player.pages.MainActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final boolean e0(BaseFragment baseFragment) {
        if (baseFragment == null || baseFragment.p()) {
            return false;
        }
        k0 p2 = p();
        p2.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(p2);
        aVar.i(R.id.frameLayout, baseFragment, null);
        aVar.c(this.f5431i0);
        aVar.e(false);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0092, code lost:
    
        if (r0.equals("series") == false) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.fragment.app.t, ua.e] */
    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.fragment.app.t, oa.h] */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.fragment.app.t, iptv.smarters.player.pages.series.o] */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.fragment.app.t, iptv.smarters.player.pages.catchup.i] */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.fragment.app.t, ra.r] */
    /* JADX WARN: Type inference failed for: r6v5, types: [androidx.fragment.app.t, pa.j, pa.l] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [androidx.fragment.app.t, pa.j, pa.k] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f0() {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iptv.smarters.player.pages.MainActivity.f0():void");
    }

    public final void g0() {
        if (this.w0 != null) {
            if (((SharedPreferences) this.f5433k0.f5361b).getBoolean("show_clock", true)) {
                this.w0.setVisibility(0);
                TextClock textClock = (TextClock) findViewById(R.id.textClock);
                if (((SharedPreferences) this.f5433k0.f5361b).getInt("time_format", 0) == 0) {
                    textClock.setFormat12Hour("hh:mm a");
                    textClock.setFormat24Hour(null);
                    return;
                } else {
                    textClock.setFormat12Hour(null);
                    textClock.setFormat24Hour("HH:mm");
                    return;
                }
            }
            this.w0.setVisibility(8);
        }
    }

    public final void h0() {
        this.f5440r0.setImageResource(R.drawable.icon_account_selected);
        k0 p2 = p();
        p2.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(p2);
        t B = p2.B("fragment_account");
        if (B != null) {
            android.support.v4.media.session.a.x(aVar, B, null, false);
            return;
        }
        na.b bVar = new na.b();
        bVar.V0 = this;
        bVar.Y0 = new c(this);
        bVar.T(p2, "fragment_account");
    }

    public final void i0() {
        this.f5441s0.setImageResource(R.drawable.icon_exit_selected);
        k0 p2 = p();
        p2.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(p2);
        t B = p2.B("fragment_exit");
        if (B != null) {
            android.support.v4.media.session.a.x(aVar, B, null, false);
            return;
        }
        w U = w.U(this.f5432j0.getExit(), this.f5432j0.getExit_description(), this.f5432j0.getStr_yes(), this.f5432j0.getNo());
        U.E0 = new c(this);
        U.T(p2, "fragment_exit");
    }

    public final void j0() {
        if (this.f5446z0) {
            this.f5446z0 = false;
            String str = this.f5431i0;
            if (str != null) {
                if (!str.equals((String) this.f5445y0.g)) {
                    e eVar = this.f5445y0;
                    eVar.g = this.f5431i0;
                    eVar.d();
                }
                final int i10 = 0;
                new Handler().postDelayed(new Runnable(this) { // from class: iptv.smarters.player.pages.a

                    /* renamed from: r, reason: collision with root package name */
                    public final /* synthetic */ MainActivity f5451r;

                    {
                        this.f5451r = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i11 = i10;
                        MainActivity mainActivity = this.f5451r;
                        int i12 = 0;
                        switch (i11) {
                            case 0:
                                mainActivity.f5437o0.setVisibility(0);
                                n nVar = new n();
                                nVar.b(mainActivity.f5436n0);
                                nVar.j(R.id.guideline13, -0.3f);
                                nVar.j(R.id.guideline14, 0.0f);
                                TransitionManager.beginDelayedTransition(mainActivity.f5436n0);
                                ConstraintLayout constraintLayout = mainActivity.f5436n0;
                                nVar.a(constraintLayout);
                                constraintLayout.setConstraintSet(null);
                                constraintLayout.requestLayout();
                                if (iptv.smarters.player.base.helper.d.m(mainActivity)) {
                                    mainActivity.B0 = false;
                                    mainActivity.C0 = false;
                                    return;
                                }
                                return;
                            default:
                                LiveVerticalGridView liveVerticalGridView = mainActivity.f5435m0;
                                String str2 = mainActivity.f5431i0;
                                str2.getClass();
                                char c10 = 65535;
                                switch (str2.hashCode()) {
                                    case -934641255:
                                        if (str2.equals("reload")) {
                                            c10 = 0;
                                            break;
                                        }
                                        break;
                                    case -906336856:
                                        if (str2.equals("search")) {
                                            c10 = 1;
                                            break;
                                        }
                                        break;
                                    case -905838985:
                                        if (str2.equals("series")) {
                                            c10 = 2;
                                            break;
                                        }
                                        break;
                                    case 3127582:
                                        if (str2.equals("exit")) {
                                            c10 = 3;
                                            break;
                                        }
                                        break;
                                    case 48678559:
                                        if (str2.equals("catch_up")) {
                                            c10 = 4;
                                            break;
                                        }
                                        break;
                                    case 97434479:
                                        if (str2.equals("films")) {
                                            c10 = 5;
                                            break;
                                        }
                                        break;
                                    case 184289973:
                                        if (str2.equals("live_tv")) {
                                            c10 = 6;
                                            break;
                                        }
                                        break;
                                    case 1434631203:
                                        if (str2.equals("settings")) {
                                            c10 = 7;
                                            break;
                                        }
                                        break;
                                }
                                switch (c10) {
                                    case 0:
                                        i12 = 6;
                                        break;
                                    case 1:
                                        break;
                                    case 2:
                                        i12 = 5;
                                        break;
                                    case 3:
                                        i12 = 8;
                                        break;
                                    case 4:
                                        i12 = 3;
                                        break;
                                    case 5:
                                        i12 = 4;
                                        break;
                                    case 6:
                                        i12 = 2;
                                        break;
                                    case 7:
                                        i12 = 7;
                                        break;
                                    default:
                                        i12 = 1;
                                        break;
                                }
                                v0 F = liveVerticalGridView.F(i12);
                                if (F != null) {
                                    F.f13218a.requestFocus();
                                }
                                mainActivity.f5437o0.setVisibility(4);
                                n nVar2 = new n();
                                nVar2.b(mainActivity.f5436n0);
                                nVar2.j(R.id.guideline13, 0.0f);
                                nVar2.j(R.id.guideline14, 0.3f);
                                TransitionManager.beginDelayedTransition(mainActivity.f5436n0);
                                ConstraintLayout constraintLayout2 = mainActivity.f5436n0;
                                nVar2.a(constraintLayout2);
                                constraintLayout2.setConstraintSet(null);
                                constraintLayout2.requestLayout();
                                return;
                        }
                    }
                }, 100L);
                BaseFragment b02 = b0();
                if (b02 != null && b02.p() && b02.f5319m0.equals(this.f5431i0)) {
                    b02.T();
                    return;
                }
                return;
            }
            return;
        }
        this.f5446z0 = true;
        String str2 = this.f5431i0;
        if (str2 == null) {
            return;
        }
        if (!str2.equals((String) this.f5444x0.g)) {
            e eVar2 = this.f5444x0;
            eVar2.g = this.f5431i0;
            eVar2.d();
        }
        final int i11 = 1;
        new Handler().postDelayed(new Runnable(this) { // from class: iptv.smarters.player.pages.a

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ MainActivity f5451r;

            {
                this.f5451r = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i112 = i11;
                MainActivity mainActivity = this.f5451r;
                int i12 = 0;
                switch (i112) {
                    case 0:
                        mainActivity.f5437o0.setVisibility(0);
                        n nVar = new n();
                        nVar.b(mainActivity.f5436n0);
                        nVar.j(R.id.guideline13, -0.3f);
                        nVar.j(R.id.guideline14, 0.0f);
                        TransitionManager.beginDelayedTransition(mainActivity.f5436n0);
                        ConstraintLayout constraintLayout = mainActivity.f5436n0;
                        nVar.a(constraintLayout);
                        constraintLayout.setConstraintSet(null);
                        constraintLayout.requestLayout();
                        if (iptv.smarters.player.base.helper.d.m(mainActivity)) {
                            mainActivity.B0 = false;
                            mainActivity.C0 = false;
                            return;
                        }
                        return;
                    default:
                        LiveVerticalGridView liveVerticalGridView = mainActivity.f5435m0;
                        String str22 = mainActivity.f5431i0;
                        str22.getClass();
                        char c10 = 65535;
                        switch (str22.hashCode()) {
                            case -934641255:
                                if (str22.equals("reload")) {
                                    c10 = 0;
                                    break;
                                }
                                break;
                            case -906336856:
                                if (str22.equals("search")) {
                                    c10 = 1;
                                    break;
                                }
                                break;
                            case -905838985:
                                if (str22.equals("series")) {
                                    c10 = 2;
                                    break;
                                }
                                break;
                            case 3127582:
                                if (str22.equals("exit")) {
                                    c10 = 3;
                                    break;
                                }
                                break;
                            case 48678559:
                                if (str22.equals("catch_up")) {
                                    c10 = 4;
                                    break;
                                }
                                break;
                            case 97434479:
                                if (str22.equals("films")) {
                                    c10 = 5;
                                    break;
                                }
                                break;
                            case 184289973:
                                if (str22.equals("live_tv")) {
                                    c10 = 6;
                                    break;
                                }
                                break;
                            case 1434631203:
                                if (str22.equals("settings")) {
                                    c10 = 7;
                                    break;
                                }
                                break;
                        }
                        switch (c10) {
                            case 0:
                                i12 = 6;
                                break;
                            case 1:
                                break;
                            case 2:
                                i12 = 5;
                                break;
                            case 3:
                                i12 = 8;
                                break;
                            case 4:
                                i12 = 3;
                                break;
                            case 5:
                                i12 = 4;
                                break;
                            case 6:
                                i12 = 2;
                                break;
                            case 7:
                                i12 = 7;
                                break;
                            default:
                                i12 = 1;
                                break;
                        }
                        v0 F = liveVerticalGridView.F(i12);
                        if (F != null) {
                            F.f13218a.requestFocus();
                        }
                        mainActivity.f5437o0.setVisibility(4);
                        n nVar2 = new n();
                        nVar2.b(mainActivity.f5436n0);
                        nVar2.j(R.id.guideline13, 0.0f);
                        nVar2.j(R.id.guideline14, 0.3f);
                        TransitionManager.beginDelayedTransition(mainActivity.f5436n0);
                        ConstraintLayout constraintLayout2 = mainActivity.f5436n0;
                        nVar2.a(constraintLayout2);
                        constraintLayout2.setConstraintSet(null);
                        constraintLayout2.requestLayout();
                        return;
                }
            }
        }, 100L);
    }

    @Override // androidx.activity.m, android.app.Activity
    public final void onBackPressed() {
        int i10;
        ArrayList arrayList = p().f895d;
        if (arrayList != null) {
            i10 = arrayList.size();
        } else {
            i10 = 0;
        }
        int i11 = i10 - 1;
        if (i11 < 1) {
            return;
        }
        ((androidx.fragment.app.a) p().f895d.get(i11)).getClass();
        super.onBackPressed();
    }

    @Override // iptv.smarters.player.base.m, f.j, androidx.activity.m, a0.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        final int i10 = 0;
        z zVar = new z(this, 0);
        this.f5433k0 = zVar;
        r.a(zVar.F(), this, this.f5433k0);
        r.c(this.f5433k0.H(), this.f5433k0);
        r.b(this.f5433k0.G(), this.f5433k0);
        this.f5432j0 = iptv.smarters.player.base.helper.d.j(this);
        this.f5431i0 = "home";
        ((TextView) findViewById(R.id.textDate)).setText(new SimpleDateFormat("E, MMM dd", Locale.getDefault()).format(Calendar.getInstance().getTime()));
        this.w0 = (LinearLayout) findViewById(R.id.lay_clock);
        this.f5443v0 = (LinearLayout) findViewById(R.id.layoutBottom);
        this.f5435m0 = (LiveVerticalGridView) findViewById(R.id.menu_recyclerview);
        this.f5436n0 = (ConstraintLayout) findViewById(R.id.drawer_layout);
        this.f5442t0 = (ImageView) findViewById(R.id.im_icon);
        this.f5434l0 = (RecyclerView) findViewById(R.id.icon_recyclerview);
        this.f5437o0 = (RelativeLayout) findViewById(R.id.view_menu);
        this.f5439q0 = (ImageView) findViewById(R.id.im_settings);
        this.u0 = (ImageView) findViewById(R.id.im_update_icon);
        this.f5438p0 = (RelativeLayout) findViewById(R.id.lay_settings);
        final int i11 = 1;
        if (ja.c.f(this.O)) {
            this.u0.setVisibility(0);
            Toast.makeText(this, this.f5432j0.getNew_software_update_available(), 1).show();
        } else {
            this.u0.setVisibility(8);
        }
        this.f5440r0 = (ImageView) findViewById(R.id.im_account);
        this.f5441s0 = (ImageView) findViewById(R.id.im_exit);
        ArrayList c02 = c0();
        this.f5434l0.setLayoutManager(new LinearLayoutManager(1));
        int i12 = 3;
        List subList = c02.subList(0, c02.size() - 3);
        final int i13 = 2;
        bc.c cVar = new bc.c(i13, this);
        e eVar = new e(i11);
        eVar.g = "home";
        eVar.h = subList;
        eVar.f5511f = cVar;
        this.f5445y0 = eVar;
        this.f5434l0.setAdapter(eVar);
        if (iptv.smarters.player.base.helper.d.m(this)) {
            this.f5435m0.setNumColumns(1);
            this.f5435m0.setLoop(false);
            this.f5435m0.setPreserveFocusAfterLayout(true);
        } else {
            this.f5435m0.setLayoutManager(new LinearLayoutManager(1));
        }
        bc.c cVar2 = new bc.c(i13, this);
        e eVar2 = new e(i10);
        eVar2.g = "home";
        eVar2.h = c02;
        eVar2.f5511f = cVar2;
        this.f5444x0 = eVar2;
        this.f5435m0.setAdapter(eVar2);
        if (iptv.smarters.player.base.helper.d.m(this)) {
            this.f5441s0.setVisibility(8);
        } else {
            this.f5441s0.setVisibility(0);
            this.f5441s0.setOnClickListener(new View.OnClickListener(this) { // from class: iptv.smarters.player.pages.b

                /* renamed from: r, reason: collision with root package name */
                public final /* synthetic */ MainActivity f5453r;

                {
                    this.f5453r = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i14 = i10;
                    MainActivity mainActivity = this.f5453r;
                    switch (i14) {
                        case 0:
                            int i15 = MainActivity.D0;
                            mainActivity.i0();
                            return;
                        case 1:
                            mainActivity.f5431i0 = "settings";
                            mainActivity.f0();
                            if (mainActivity.f5446z0) {
                                mainActivity.j0();
                                return;
                            }
                            return;
                        default:
                            int i16 = MainActivity.D0;
                            mainActivity.h0();
                            return;
                    }
                }
            });
        }
        this.f5438p0.setOnClickListener(new View.OnClickListener(this) { // from class: iptv.smarters.player.pages.b

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ MainActivity f5453r;

            {
                this.f5453r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i11;
                MainActivity mainActivity = this.f5453r;
                switch (i14) {
                    case 0:
                        int i15 = MainActivity.D0;
                        mainActivity.i0();
                        return;
                    case 1:
                        mainActivity.f5431i0 = "settings";
                        mainActivity.f0();
                        if (mainActivity.f5446z0) {
                            mainActivity.j0();
                            return;
                        }
                        return;
                    default:
                        int i16 = MainActivity.D0;
                        mainActivity.h0();
                        return;
                }
            }
        });
        this.f5440r0.setOnClickListener(new View.OnClickListener(this) { // from class: iptv.smarters.player.pages.b

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ MainActivity f5453r;

            {
                this.f5453r = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i13;
                MainActivity mainActivity = this.f5453r;
                switch (i14) {
                    case 0:
                        int i15 = MainActivity.D0;
                        mainActivity.i0();
                        return;
                    case 1:
                        mainActivity.f5431i0 = "settings";
                        mainActivity.f0();
                        if (mainActivity.f5446z0) {
                            mainActivity.j0();
                            return;
                        }
                        return;
                    default:
                        int i16 = MainActivity.D0;
                        mainActivity.h0();
                        return;
                }
            }
        });
        j0();
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(128);
        getWindow().getDecorView().setSystemUiVisibility(4098);
        f0();
        androidx.media3.datasource.a aVar = new androidx.media3.datasource.a(12, this);
        String str = r.f5398k;
        String str2 = r.f5399l;
        HashMap hashMap = new HashMap();
        hashMap.put("username", str);
        hashMap.put("password", str2);
        JSONObject jSONObject = new JSONObject(hashMap);
        String str3 = r.f5397j;
        String str4 = r.f5403p;
        try {
            rb.g gVar = u.f7668d;
            ia.b.a("https://iptvsmart4kplayer.com/").q(str3, i0.create(s1.w("application/json; charset=utf-8"), jSONObject.toString()), str4, "PostmanRuntime/7.33.0").enqueue(new ha.d(i12, aVar));
        } catch (Exception unused) {
            aVar.j(null);
        }
        g0();
    }

    @Override // iptv.smarters.player.base.m
    public final void y(AppInfoModel appInfoModel) {
        long j8;
        this.f5432j0 = iptv.smarters.player.base.helper.d.j(this);
        this.R = 0;
        try {
            j8 = new SimpleDateFormat("yyyy-MM-dd").parse(appInfoModel.getExpiredDate()).getTime();
        } catch (Exception unused) {
            j8 = 0;
        }
        if (j8 - new Date().getTime() < 604800000 && !ja.c.h(appInfoModel)) {
            if (j8 - new Date().getTime() > 0 && j8 - new Date().getTime() < 604800000) {
                S();
                return;
            } else {
                Toast.makeText(this, this.f5432j0.getAccount_expired(), 0).show();
                a0();
                return;
            }
        }
        if (!appInfoModel.getResult().isEmpty()) {
            S();
        } else {
            Y(MediaItem.DEFAULT_MEDIA_ID, 0, this.f5432j0.getNo_playlist_description());
        }
    }

    @Override // iptv.smarters.player.base.m
    public final void T() {
    }

    @Override // iptv.smarters.player.base.m
    public final void U(DataRequestBody dataRequestBody) {
    }
}
