package iptv.smarters.player.base;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Process;
import android.util.Base64;
import android.widget.Toast;
import androidx.fragment.app.k0;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import com.google.android.gms.internal.play_billing.s1;
import io.realm.a0;
import io.realm.l0;
import io.realm.u0;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.models.AppInfoModel;
import iptv.smarters.player.models.CategoryModel;
import iptv.smarters.player.models.DataRequestBody;
import iptv.smarters.player.models.EPGChannel;
import iptv.smarters.player.models.EpisodeModel;
import iptv.smarters.player.models.MovieModel;
import iptv.smarters.player.models.ResumeSeriesModel;
import iptv.smarters.player.models.SeriesModel;
import iptv.smarters.player.models.WordModels;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import na.z0;
import org.json.JSONObject;
import retrofit2.Call;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public abstract class m extends f.j implements ha.c {
    public static boolean g0 = false;

    /* renamed from: h0, reason: collision with root package name */
    public static boolean f5375h0 = false;
    public AppInfoModel O;
    public z Q;
    public a0 S;
    public String T;
    public String U;
    public String V;
    public z0 W;
    public ha.b Z;

    /* renamed from: a0, reason: collision with root package name */
    public ha.a f5376a0;

    /* renamed from: b0, reason: collision with root package name */
    public ha.a f5377b0;

    /* renamed from: c0, reason: collision with root package name */
    public ha.a f5378c0;

    /* renamed from: d0, reason: collision with root package name */
    public HashMap f5379d0;

    /* renamed from: e0, reason: collision with root package name */
    public HashMap f5380e0;
    public WordModels P = new WordModels();
    public int R = 0;
    public boolean X = false;
    public int Y = 0;

    /* renamed from: f0, reason: collision with root package name */
    public ExecutorService f5381f0 = Executors.newFixedThreadPool(3);

    public static synchronized void W(boolean z9) {
        synchronized (m.class) {
            f5375h0 = z9;
        }
    }

    public abstract void A(boolean z9);

    public final void B() {
        List<ActivityManager.AppTask> appTasks;
        System.exit(0);
        Process.killProcess(Process.myPid());
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null && appTasks.size() > 0) {
            appTasks.get(0).setExcludeFromRecents(true);
        }
        finishAndRemoveTask();
    }

    public final void C() {
        u0 f7 = this.S.I(EpisodeModel.class).f();
        if (!f7.isEmpty() && !g0) {
            if (System.currentTimeMillis() / 1000 <= (this.Q.h0() * 72000) + this.Q.L()) {
                if (!this.X) {
                    M(new ArrayList(f7));
                    return;
                }
                return;
            }
        }
        ha.a aVar = this.f5378c0;
        if (aVar != null && !aVar.f4815f) {
            aVar.g = true;
            aVar.cancel(true);
        }
        ha.a aVar2 = new ha.a(this, 1);
        this.f5378c0 = aVar2;
        aVar2.h = new androidx.media3.exoplayer.source.n(this, 5, f7);
        aVar2.f4816i = new b(this, 2);
        aVar2.execute(null, null);
    }

    public final String D(String str) {
        String str2;
        Iterator it = new TreeSet(this.f5379d0.keySet()).iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (str3.contains("!@#%")) {
                str2 = str3.split("!@#%")[1];
            } else {
                str2 = "All";
            }
            if (str2.equalsIgnoreCase(str)) {
                return str3;
            }
        }
        return null;
    }

    public final void E(List list) {
        this.f5379d0 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EPGChannel ePGChannel = (EPGChannel) it.next();
            String D = D(ePGChannel.getCategory_name());
            if (((String) this.f5379d0.get(D)) == null) {
                D = new Date().getTime() + "!@#%" + ePGChannel.getCategory_name();
            }
            this.f5379d0.put(D, ePGChannel.getCategory_name());
        }
        TreeSet treeSet = new TreeSet(this.f5379d0.keySet());
        ArrayList arrayList = new ArrayList();
        String recently_viewed = this.P.getRecently_viewed();
        o oVar = o.f5382q;
        arrayList.add(new CategoryModel("resume_id", recently_viewed, oVar));
        arrayList.add(new CategoryModel("all_id", this.P.getAll(), oVar));
        arrayList.add(new CategoryModel("fav_id", this.P.getFavorite(), oVar));
        arrayList.add(new CategoryModel("lock_id", this.P.getLock(), oVar));
        List R = this.Q.R();
        int i10 = 0;
        int i11 = PlaybackException.ERROR_CODE_DRM_UNSPECIFIED;
        for (int i12 = 0; i12 < R.size(); i12++) {
            arrayList.add(new CategoryModel(String.valueOf(i11), (String) R.get(i12), oVar));
            i11 += PlaybackException.ERROR_CODE_UNSPECIFIED;
        }
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(new CategoryModel(String.valueOf(i10), (String) it2.next(), oVar));
            i10++;
        }
        this.Q.t0(arrayList);
        if (!this.X) {
            H();
        }
    }

    public final void F(Call call, CountDownLatch countDownLatch, int i10) {
        if (i10 >= 3) {
            countDownLatch.countDown();
            N(countDownLatch);
        } else {
            call.clone().enqueue(new i(this, countDownLatch, i10, 2));
        }
    }

    public final void G(List list) {
        this.f5379d0 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MovieModel movieModel = (MovieModel) it.next();
            String D = D(movieModel.getCategory_name());
            if (((String) this.f5379d0.get(D)) == null) {
                D = new Date().getTime() + "!@#%" + movieModel.getCategory_name();
            }
            this.f5379d0.put(D, movieModel.getCategory_name());
        }
        TreeSet treeSet = new TreeSet(this.f5379d0.keySet());
        ArrayList arrayList = new ArrayList();
        String resume_to_watch = this.P.getResume_to_watch();
        o oVar = o.f5383r;
        arrayList.add(new CategoryModel("resume_id", resume_to_watch, oVar));
        arrayList.add(new CategoryModel("all_id", this.P.getAll(), oVar));
        arrayList.add(new CategoryModel("fav_id", this.P.getFavorite(), oVar));
        Iterator it2 = treeSet.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            arrayList.add(new CategoryModel(String.valueOf(i10), (String) it2.next(), oVar));
            i10++;
        }
        this.Q.C0(arrayList);
        if (!this.X) {
            C();
        }
    }

    public final void H() {
        u0 f7 = this.S.I(MovieModel.class).f();
        List m02 = this.Q.m0();
        List W = this.Q.W();
        if (!f7.isEmpty() && !g0) {
            if (System.currentTimeMillis() / 1000 <= (this.Q.h0() * 72000) + this.Q.L()) {
                if (!this.X) {
                    G(new ArrayList(f7));
                    return;
                }
                return;
            }
        }
        ha.a aVar = this.f5377b0;
        if (aVar != null && !aVar.f4815f) {
            aVar.g = true;
            aVar.cancel(true);
        }
        ha.a aVar2 = new ha.a(this, 2);
        this.f5377b0 = aVar2;
        aVar2.h = new a(this, f7, m02, W, 1);
        aVar2.f4816i = new b(this, 1);
        aVar2.execute(null, null);
    }

    public final void I(Call call, CountDownLatch countDownLatch, int i10) {
        if (i10 >= 3) {
            countDownLatch.countDown();
            x(countDownLatch);
        } else {
            call.clone().enqueue(new i(this, countDownLatch, i10, 5));
        }
    }

    public final void J(Call call, CountDownLatch countDownLatch, int i10) {
        if (i10 >= 3) {
            countDownLatch.countDown();
            x(countDownLatch);
        } else {
            call.clone().enqueue(new i(this, countDownLatch, i10, 1));
        }
    }

    public final void K(Call call, CountDownLatch countDownLatch, int i10) {
        if (i10 >= 3) {
            countDownLatch.countDown();
            x(countDownLatch);
        } else {
            call.clone().enqueue(new i(this, countDownLatch, i10, 0));
        }
    }

    public final void L(Call call, CountDownLatch countDownLatch, int i10) {
        if (i10 >= 3) {
            countDownLatch.countDown();
            N(countDownLatch);
        } else {
            call.clone().enqueue(new i(this, countDownLatch, i10, 4));
        }
    }

    public final void M(List list) {
        int i10;
        List list2;
        List Z = this.Q.Z();
        List V = this.Q.V();
        this.f5380e0 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EpisodeModel episodeModel = (EpisodeModel) it.next();
            String series_name = episodeModel.getSeries_name();
            if (series_name == null || series_name.equals("null")) {
                series_name = "All";
            }
            List list3 = (List) this.f5380e0.get(series_name);
            if (list3 == null) {
                list3 = new ArrayList();
            }
            list3.add(episodeModel);
            this.f5380e0.put(series_name, list3);
        }
        ArrayList arrayList = new ArrayList();
        this.f5380e0.keySet();
        Iterator it2 = new TreeSet(this.f5380e0.keySet()).iterator();
        while (true) {
            i10 = 0;
            if (!it2.hasNext()) {
                break;
            }
            String str = (String) it2.next();
            if (str != null && (list2 = (List) this.f5380e0.get(str)) != null && !list2.isEmpty()) {
                SeriesModel seriesModel = new SeriesModel();
                seriesModel.setName(str);
                seriesModel.setCategory_name(((EpisodeModel) list2.get(0)).getCategory_name());
                seriesModel.setStream_icon(((EpisodeModel) list2.get(0)).getStream_icon());
                arrayList.add(seriesModel);
            }
        }
        this.S.C(new f(0, arrayList));
        if (!Z.isEmpty()) {
            Iterator it3 = Z.iterator();
            while (it3.hasNext()) {
                this.S.C(new com.google.gson.internal.a((String) it3.next(), 6));
            }
        }
        if (!V.isEmpty()) {
            Iterator it4 = V.iterator();
            while (it4.hasNext()) {
                this.S.C(new g((ResumeSeriesModel) it4.next(), 0));
            }
        }
        this.f5379d0 = new HashMap();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            SeriesModel seriesModel2 = (SeriesModel) obj;
            String D = D(seriesModel2.getCategory_name());
            if (((String) this.f5379d0.get(D)) == null) {
                D = new Date().getTime() + "!@#%" + seriesModel2.getCategory_name();
            }
            this.f5379d0.put(D, seriesModel2.getCategory_name());
        }
        this.f5379d0.keySet();
        TreeSet treeSet = new TreeSet(this.f5379d0.keySet());
        ArrayList arrayList2 = new ArrayList();
        String recently_viewed = this.P.getRecently_viewed();
        o oVar = o.f5384s;
        arrayList2.add(new CategoryModel("resume_id", recently_viewed, oVar));
        arrayList2.add(new CategoryModel("all_id", this.P.getAll(), oVar));
        arrayList2.add(new CategoryModel("fav_id", this.P.getFavorite(), oVar));
        Iterator it5 = treeSet.iterator();
        while (it5.hasNext()) {
            arrayList2.add(new CategoryModel(String.valueOf(i10), (String) it5.next(), oVar));
            i10++;
        }
        this.Q.y0(arrayList2);
        z zVar = this.Q;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences.Editor edit = ((SharedPreferences) zVar.f5361b).edit();
        edit.putLong("last_playlist_date", currentTimeMillis);
        edit.apply();
        if (!this.X) {
            A(true);
        }
    }

    public final void N(CountDownLatch countDownLatch) {
        if (countDownLatch.getCount() == 0) {
            this.f5381f0 = Executors.newFixedThreadPool(3);
            CountDownLatch countDownLatch2 = new CountDownLatch(3);
            this.f5381f0.execute(new c(this, countDownLatch2, 0));
            this.f5381f0.execute(new c(this, countDownLatch2, 1));
            this.f5381f0.execute(new c(this, countDownLatch2, 2));
        }
    }

    public final void O() {
        X();
        String str = this.Q.z() + "_" + MyApp.f5312y;
        long currentTimeMillis = System.currentTimeMillis();
        String replaceAll = f6.a.w(ja.c.k(this) + currentTimeMillis + (2 * currentTimeMillis)).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID);
        String replaceAll2 = f6.a.w(ja.c.k(this) + "___" + str).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID);
        String replaceAll3 = f6.a.w(ja.c.k(this) + "___" + str + "__" + currentTimeMillis).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ja.c.k(this));
        sb2.append(currentTimeMillis);
        String replaceAll4 = f6.a.w(sb2.toString()).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID);
        String replaceAll5 = f6.a.w(ja.c.k(this)).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID);
        String replaceAll6 = f6.a.u(ja.c.k(this)).replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID);
        String l10 = ja.c.l(this);
        String str2 = MyApp.f5312y;
        String z9 = this.Q.z();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_device_id", l10);
            jSONObject.put("app_type", z9);
            jSONObject.put("version", str2);
            jSONObject.put("is_paid", false);
        } catch (Exception unused) {
        }
        s1.n(this, PlaybackException.ERROR_CODE_UNSPECIFIED, new DataRequestBody(f6.a.A(jSONObject).trim().replaceAll("[\\n\\r]", MediaItem.DEFAULT_MEDIA_ID)), r.f5390a, replaceAll, replaceAll2, replaceAll3, replaceAll4, replaceAll5, replaceAll6);
    }

    public final void P(Call call, CountDownLatch countDownLatch, int i10) {
        if (i10 >= 3) {
            countDownLatch.countDown();
            N(countDownLatch);
        } else {
            call.clone().enqueue(new i(this, countDownLatch, i10, 3));
        }
    }

    public abstract void Q();

    public final void R(AppInfoModel.UrlModel urlModel) {
        String[] split;
        X();
        boolean contains = urlModel.getUrl().contains("username");
        String str = MediaItem.DEFAULT_MEDIA_ID;
        if (contains) {
            this.Q.r0(false);
            String url = urlModel.getUrl();
            WordModels wordModels = this.P;
            this.Q = new z(this, 0);
            if (!this.X) {
                try {
                    this.P = wordModels;
                    String replaceAll = url.replaceAll(" ", MediaItem.DEFAULT_MEDIA_ID);
                    URL url2 = new URL(replaceAll.trim());
                    z zVar = this.Q;
                    String str2 = url2.getProtocol() + "://" + url2.getAuthority();
                    SharedPreferences.Editor edit = ((SharedPreferences) zVar.f5361b).edit();
                    edit.putString("server_url", str2);
                    edit.apply();
                    if (url2.getQuery() == null) {
                        split = new String[0];
                    } else {
                        split = url2.getQuery().split("&");
                    }
                    String str3 = split[0];
                    if (str3 != null) {
                        str = str3.split("=")[1];
                    }
                    this.T = str;
                    this.U = split[1].split("=")[1];
                    this.V = ja.c.v(replaceAll);
                    if (!this.Q.i0().equalsIgnoreCase(this.V)) {
                        this.S.C(new e9.f(18));
                        z zVar2 = this.Q;
                        String str4 = this.V;
                        SharedPreferences.Editor edit2 = ((SharedPreferences) zVar2.f5361b).edit();
                        edit2.putString("user_id", str4);
                        edit2.apply();
                        this.Q.t0(iptv.smarters.player.base.helper.d.c());
                        this.Q.C0(iptv.smarters.player.base.helper.d.d());
                        this.Q.y0(iptv.smarters.player.base.helper.d.c());
                    }
                    w(replaceAll);
                    return;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    Toast.makeText(this, wordModels.getAdd_correct_alert(), 0).show();
                    A(false);
                    return;
                }
            }
            return;
        }
        if (iptv.smarters.player.base.helper.d.a(urlModel.getUrl())) {
            this.Q.r0(false);
            String url3 = urlModel.getUrl();
            WordModels wordModels2 = this.P;
            this.Q = new z(this, 0);
            if (!this.X) {
                try {
                    this.P = wordModels2;
                    String replaceAll2 = url3.replaceAll(" ", MediaItem.DEFAULT_MEDIA_ID);
                    URL url4 = new URL(replaceAll2.trim());
                    z zVar3 = this.Q;
                    String str5 = url4.getProtocol() + "://" + url4.getAuthority();
                    SharedPreferences.Editor edit3 = ((SharedPreferences) zVar3.f5361b).edit();
                    edit3.putString("server_url", str5);
                    edit3.apply();
                    this.T = iptv.smarters.player.base.helper.d.l(replaceAll2);
                    this.U = iptv.smarters.player.base.helper.d.k(replaceAll2);
                    if (!this.Q.i0().equalsIgnoreCase(this.V)) {
                        this.S.C(new e9.f(19));
                        z zVar4 = this.Q;
                        String str6 = this.V;
                        SharedPreferences.Editor edit4 = ((SharedPreferences) zVar4.f5361b).edit();
                        edit4.putString("user_id", str6);
                        edit4.apply();
                        this.Q.t0(iptv.smarters.player.base.helper.d.c());
                        this.Q.C0(iptv.smarters.player.base.helper.d.d());
                        this.Q.y0(iptv.smarters.player.base.helper.d.c());
                    }
                    w(replaceAll2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            return;
        }
        this.Q.r0(true);
        V(urlModel.getUrl(), this.P);
    }

    public abstract void S();

    public abstract void T();

    public abstract void U(DataRequestBody dataRequestBody);

    public final void V(String str, WordModels wordModels) {
        boolean z9;
        this.P = wordModels;
        this.Q = new z(this, 0);
        synchronized (m.class) {
            z9 = f5375h0;
        }
        if (!z9) {
            W(true);
            String trim = str.replaceAll(" ", MediaItem.DEFAULT_MEDIA_ID).trim();
            this.V = ja.c.v(trim);
            SharedPreferences.Editor edit = ((SharedPreferences) this.Q.f5361b).edit();
            edit.putString("server_url", trim);
            edit.apply();
            if (!this.Q.i0().equalsIgnoreCase(this.V)) {
                this.S.C(new e9.f(20));
                z zVar = this.Q;
                String str2 = this.V;
                SharedPreferences.Editor edit2 = ((SharedPreferences) zVar.f5361b).edit();
                edit2.putString("user_id", str2);
                edit2.apply();
            }
            if (!this.X) {
                ha.b bVar = this.Z;
                if (bVar != null && !bVar.f4815f) {
                    bVar.g = true;
                    bVar.cancel(true);
                }
                ha.b bVar2 = new ha.b(trim, this);
                this.Z = bVar2;
                bVar2.h = new b(this, 3);
                bVar2.f4816i = new b(this, 4);
                bVar2.f4817j = new b(this, 5);
                bVar2.execute(null, null);
            }
        }
    }

    public abstract void X();

    public final void Y(String str, int i10, String str2) {
        Q();
        k0 p2 = p();
        p2.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(p2);
        androidx.fragment.app.t B = p2.B("fragment_description");
        if (B != null) {
            android.support.v4.media.session.a.x(aVar, B, null, true);
            return;
        }
        Context applicationContext = getApplicationContext();
        z0 z0Var = new z0();
        z0Var.K0 = applicationContext;
        z0Var.L0 = str;
        z0Var.M0 = str2;
        z0Var.N0 = i10;
        this.W = z0Var;
        z0Var.R0 = new h4.q(i10, 7, this);
        if (!p2.L()) {
            this.W.T(p2, "fragment_description");
        }
    }

    @Override // ha.c
    public final void a(DataRequestBody dataRequestBody, int i10) {
        if (dataRequestBody != null) {
            if (i10 == 1000) {
                if (dataRequestBody.getData() != null) {
                    try {
                        try {
                            AppInfoModel appInfoModel = (AppInfoModel) new com.google.gson.j().c(new JSONObject(f6.a.z(dataRequestBody.getData())).toString(), new t9.a(AppInfoModel.class));
                            this.O = appInfoModel;
                            this.Q.n0(appInfoModel);
                            SharedPreferences.Editor edit = ((SharedPreferences) this.Q.f5361b).edit();
                            edit.putBoolean("is_changed", false);
                            edit.apply();
                            SharedPreferences.Editor edit2 = ((SharedPreferences) this.Q.f5361b).edit();
                            edit2.putBoolean("first_lunch", false);
                            edit2.apply();
                            z zVar = this.Q;
                            String mac_address = this.O.getMac_address();
                            SharedPreferences.Editor edit3 = ((SharedPreferences) zVar.f5361b).edit();
                            edit3.putString("mac_address", mac_address);
                            edit3.apply();
                            z zVar2 = this.Q;
                            String device_key = this.O.getDevice_key();
                            SharedPreferences.Editor edit4 = ((SharedPreferences) zVar2.f5361b).edit();
                            edit4.putString("device_key", device_key);
                            edit4.apply();
                            if (this.O.getParent_synced() == 1) {
                                z zVar3 = this.Q;
                                String parent_control = this.O.getParent_control();
                                SharedPreferences.Editor edit5 = ((SharedPreferences) zVar3.f5361b).edit();
                                edit5.putString("parent_control", parent_control);
                                edit5.apply();
                            }
                            ja.c.A(this.O, this);
                            y(this.O);
                            return;
                        } catch (Exception e10) {
                            z();
                            e10.printStackTrace();
                            return;
                        }
                    } catch (Exception unused) {
                        z();
                        return;
                    }
                }
                z();
                return;
            }
            if (i10 == 2000) {
                T();
                return;
            } else {
                if (i10 == 4000) {
                    U(dataRequestBody);
                    return;
                }
                return;
            }
        }
        z();
    }

    @Override // f.j, androidx.activity.m, a0.j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Object obj = a0.B;
        synchronized (a0.class) {
            a0.G(this);
        }
        io.realm.k0 k0Var = new io.realm.k0();
        k0Var.f5223b = "MTV.realm";
        k0Var.f5224c = 1L;
        k0Var.f5225d = true;
        k0Var.f5230k = true;
        l0 a5 = k0Var.a();
        synchronized (a0.B) {
            a0.C = a5;
        }
        this.S = a0.F(a5);
        z zVar = new z(this, 0);
        this.Q = zVar;
        this.O = zVar.w();
    }

    @Override // f.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f5381f0.shutdown();
        try {
            if (!this.f5381f0.awaitTermination(5L, TimeUnit.SECONDS)) {
                this.f5381f0.shutdownNow();
            }
        } catch (InterruptedException unused) {
            this.f5381f0.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public final void w(String str) {
        try {
            ia.b.a(this.Q.b0()).f(this.T, this.U).enqueue(new l(this, 0, str));
        } catch (Exception unused) {
            if (!this.X) {
                this.Q.r0(true);
                V(str, this.P);
            }
        }
    }

    public final void x(CountDownLatch countDownLatch) {
        if (countDownLatch.getCount() == 0) {
            runOnUiThread(new a0.a(9, this));
        }
    }

    public abstract void y(AppInfoModel appInfoModel);

    public final void z() {
        if (ja.c.e(this).isEmpty()) {
            AppInfoModel w8 = this.Q.w();
            this.O = w8;
            if (w8 == null) {
                int i10 = this.R + 1;
                this.R = i10;
                if (i10 < 3) {
                    O();
                    return;
                } else {
                    Toast.makeText(this, this.P.getCheck_internet(), 0).show();
                    return;
                }
            }
            y(w8);
            return;
        }
        AppInfoModel appInfoModel = (AppInfoModel) new com.google.gson.j().b(new String(Base64.decode(ja.c.e(this), 0), StandardCharsets.UTF_8).trim(), new t9.a().f11029b);
        this.O = appInfoModel;
        if (appInfoModel != null) {
            this.Q.n0(appInfoModel);
            y(this.O);
            z zVar = this.Q;
            String mac_address = this.O.getMac_address();
            SharedPreferences.Editor edit = ((SharedPreferences) zVar.f5361b).edit();
            edit.putString("mac_address", mac_address);
            edit.apply();
            return;
        }
        int i11 = this.R + 1;
        this.R = i11;
        if (i11 < 3) {
            O();
        } else {
            Toast.makeText(this, this.P.getCheck_internet(), 0).show();
        }
    }
}
