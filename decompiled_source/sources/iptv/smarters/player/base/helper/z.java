package iptv.smarters.player.base.helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.MediaItem;
import io.realm.RealmQuery;
import io.realm.k0;
import io.realm.u0;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.models.AppInfoModel;
import iptv.smarters.player.models.CategoryModel;
import iptv.smarters.player.models.EPGChannel;
import iptv.smarters.player.models.EpisodeModel;
import iptv.smarters.player.models.MovieModel;
import iptv.smarters.player.models.ResumeModel;
import iptv.smarters.player.models.Season;
import iptv.smarters.player.models.SeriesModel;
import iptv.smarters.player.models.SubTitleUserModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.apache.hc.client5.http.entity.mime.MimeConsts;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: c, reason: collision with root package name */
    public static z f5358c;

    /* renamed from: d, reason: collision with root package name */
    public static HashMap f5359d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f5360a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5361b;

    public z(Context context, int i10) {
        switch (i10) {
            case 1:
                k0 k0Var = new k0();
                k0Var.f5223b = "MTV.realm";
                k0Var.f5224c = 1L;
                k0Var.f5225d = true;
                k0Var.f5230k = true;
                this.f5361b = io.realm.a0.F(k0Var.a());
                this.f5360a = new z(context, 0);
                return;
            default:
                this.f5360a = new com.google.gson.j();
                this.f5361b = context.getSharedPreferences("PREF", 0);
                return;
        }
    }

    public static z E0(Context context) {
        if (f5358c == null) {
            MyApp a5 = MyApp.a(context);
            Object obj = io.realm.a0.B;
            synchronized (io.realm.a0.class) {
                io.realm.a0.G(a5);
            }
            f5358c = new z(context, 1);
        }
        return f5358c;
    }

    public List A() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("episode_models", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public void A0(List list) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("episode_resume_model" + i0(), ((com.google.gson.j) this.f5360a).g(list));
        edit.apply();
        edit.commit();
    }

    public int B() {
        try {
            return ((SharedPreferences) this.f5361b).getInt("external_player", 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public void B0(int i10) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putInt("subtitle_font", i10);
        edit.apply();
    }

    public int C() {
        try {
            return ((SharedPreferences) this.f5361b).getInt("home_series_category" + i0(), 1);
        } catch (Exception unused) {
            return 1;
        }
    }

    public void C0(List list) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("vod_category", ((com.google.gson.j) this.f5360a).g(list));
        edit.apply();
    }

    public int D() {
        try {
            return ((SharedPreferences) this.f5361b).getInt("home_vod_category" + i0(), 1);
        } catch (Exception unused) {
            return 1;
        }
    }

    public void D0(ArrayList arrayList) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("vod_fav_names" + i0(), ((com.google.gson.j) this.f5360a).g(arrayList));
        edit.apply();
    }

    public boolean E() {
        try {
            return ((SharedPreferences) this.f5361b).getBoolean("is_m3u", false);
        } catch (Exception unused) {
            return false;
        }
    }

    public List F() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("invisible_live_categories" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public List G() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("invisible_series_categories" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public List H() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("invisible_vod_categories" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public boolean I() {
        try {
            return ((SharedPreferences) this.f5361b).getBoolean("is_allow_protocol", true);
        } catch (Exception unused) {
            return true;
        }
    }

    public String J() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("language_code", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null) {
                if (!string.isEmpty()) {
                    return string;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public List K() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("language_model", MediaItem.DEFAULT_MEDIA_ID);
            if (!string.equals("null") && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public long L() {
        return ((SharedPreferences) this.f5361b).getLong("last_playlist_date", 0L);
    }

    public List M() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("live_custom_categories_ids" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string.isEmpty()) {
                return new ArrayList();
            }
            return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public List N() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("live_fav_names" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public List O() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("live_lock_names" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public int P() {
        return ((SharedPreferences) this.f5361b).getInt("live_order", 0);
    }

    public String Q() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("mac_address", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null) {
                if (!string.isEmpty()) {
                    return string;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public List R() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("my_group" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public List S(String str) {
        try {
            String string = ((SharedPreferences) this.f5361b).getString(str + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public String T() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("parent_control", "0000");
            if (string != null) {
                if (!string.isEmpty()) {
                    return string;
                }
            }
        } catch (Exception unused) {
        }
        return "0000";
    }

    public String U() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("password", MediaItem.DEFAULT_MEDIA_ID);
            if (string == null) {
                return MediaItem.DEFAULT_MEDIA_ID;
            }
            return string;
        } catch (Exception unused) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
    }

    public List V() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("series_recent_models" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public List W() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("vod_resume_model" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public List X() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("series_category", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public List Y() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("series_custom_categories_ids" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string.isEmpty()) {
                return new ArrayList();
            }
            return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public List Z() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("series_fav_names" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public void a(final String str, final String str2, final boolean z9, final long j8, final int i10, a0 a0Var) {
        ((io.realm.a0) this.f5361b).D(new io.realm.z() { // from class: iptv.smarters.player.base.helper.b0
            @Override // io.realm.z
            public final void a(io.realm.a0 a0Var2) {
                MovieModel movieModel = (MovieModel) android.support.v4.media.session.a.l(a0Var2, MovieModel.class, "stream_id", str);
                if (movieModel != null) {
                    movieModel.setIs_recent(z9);
                    movieModel.setTime(j8);
                    movieModel.setPro(i10);
                    movieModel.setTmdb_id(str2);
                }
            }
        }, new androidx.media3.datasource.a(11, a0Var), null);
    }

    public List a0() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("episode_resume_model" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public void b(String str, boolean z9, a0 a0Var) {
        ((io.realm.a0) this.f5361b).D(new c0(1, str, z9), new androidx.media3.datasource.a(11, a0Var), null);
    }

    public String b0() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("server_url", MediaItem.DEFAULT_MEDIA_ID);
            if (string == null) {
                return MediaItem.DEFAULT_MEDIA_ID;
            }
            return string;
        } catch (Exception unused) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
    }

    public void c(String str, boolean z9, a0 a0Var) {
        ((io.realm.a0) this.f5361b).D(new c0(3, str, z9), new androidx.media3.datasource.a(11, a0Var), null);
    }

    public String c0() {
        try {
            return ((SharedPreferences) this.f5361b).getString("subtitle_bg_color", "#00ffffff");
        } catch (Exception unused) {
            return "#00ffffff";
        }
    }

    public void d(String str, boolean z9, a0 a0Var) {
        ((io.realm.a0) this.f5361b).D(new c0(4, str, z9), new androidx.media3.datasource.a(11, a0Var), null);
    }

    public String d0() {
        try {
            return ((SharedPreferences) this.f5361b).getString("subtitle_color", "#ffffff");
        } catch (Exception unused) {
            return "#ffffff";
        }
    }

    public void e(final String str, final boolean z9, final int i10, final int i11, a0 a0Var) {
        ((io.realm.a0) this.f5361b).D(new io.realm.z() { // from class: iptv.smarters.player.base.helper.d0
            @Override // io.realm.z
            public final void a(io.realm.a0 a0Var2) {
                SeriesModel seriesModel = (SeriesModel) android.support.v4.media.session.a.l(a0Var2, SeriesModel.class, MimeConsts.FIELD_PARAM_NAME, str);
                if (seriesModel != null) {
                    seriesModel.setIs_recent(z9);
                    seriesModel.setSeason_pos(i10);
                    seriesModel.setEpisode_pos(i11);
                }
            }
        }, new androidx.media3.datasource.a(11, a0Var), null);
    }

    public boolean e0() {
        try {
            return ((SharedPreferences) this.f5361b).getBoolean("subtitle_enable", true);
        } catch (Exception unused) {
            return false;
        }
    }

    public u0 f(String str, List list) {
        return g(str, list).g();
    }

    public int f0() {
        try {
            return ((SharedPreferences) this.f5361b).getInt("subtitle_font", 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public RealmQuery g(String str, List list) {
        String[] strArr = (String[]) list.toArray(new String[list.size()]);
        RealmQuery I = ((io.realm.a0) this.f5361b).I(EPGChannel.class);
        I.i(MimeConsts.FIELD_PARAM_NAME, strArr);
        I.a(MimeConsts.FIELD_PARAM_NAME, 2, str.toLowerCase());
        return I;
    }

    public SubTitleUserModel g0() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("subtitle_login", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                com.google.gson.j jVar = (com.google.gson.j) this.f5360a;
                jVar.getClass();
                return (SubTitleUserModel) jVar.c(string, new t9.a(SubTitleUserModel.class));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        RealmQuery I = ((io.realm.a0) this.f5361b).I(EPGChannel.class);
        I.d("is_favorite");
        io.realm.s sVar = new io.realm.s(I.f());
        while (sVar.hasNext()) {
            arrayList.add(((EPGChannel) sVar.next()).getName());
        }
        return arrayList;
    }

    public int h0() {
        return ((SharedPreferences) this.f5361b).getInt("update_period", 1);
    }

    public ArrayList i() {
        ArrayList arrayList = new ArrayList();
        RealmQuery I = ((io.realm.a0) this.f5361b).I(MovieModel.class);
        I.d("is_favorite");
        io.realm.s sVar = new io.realm.s(I.f());
        while (sVar.hasNext()) {
            arrayList.add(((MovieModel) sVar.next()).getName());
        }
        return arrayList;
    }

    public String i0() {
        try {
            return ((SharedPreferences) this.f5361b).getString("user_id", MediaItem.DEFAULT_MEDIA_ID);
        } catch (Exception unused) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
    }

    public ArrayList j() {
        ArrayList arrayList = new ArrayList();
        RealmQuery I = ((io.realm.a0) this.f5361b).I(SeriesModel.class);
        I.d("is_favorite");
        io.realm.s sVar = new io.realm.s(I.f());
        while (sVar.hasNext()) {
            arrayList.add(((SeriesModel) sVar.next()).getName());
        }
        return arrayList;
    }

    public String j0() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("user_name", MediaItem.DEFAULT_MEDIA_ID);
            if (string == null) {
                return MediaItem.DEFAULT_MEDIA_ID;
            }
            return string;
        } catch (Exception unused) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
    }

    public u0 k(CategoryModel categoryModel, String str, boolean z9, int i10, boolean z10) {
        return l(categoryModel, str, z9, i10, z10).g();
    }

    public List k0() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("vod_category", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public RealmQuery l(CategoryModel categoryModel, String str, boolean z9, int i10, boolean z10) {
        String str2;
        String id2;
        RealmQuery I;
        z zVar = (z) this.f5360a;
        io.realm.a0 a0Var = (io.realm.a0) this.f5361b;
        if (z9) {
            str2 = "category_name";
        } else {
            str2 = "category_id";
        }
        if (z9) {
            if (categoryModel.getName().contains("!@#%")) {
                id2 = categoryModel.getName().split("!@#%")[1];
            } else {
                id2 = categoryModel.getName();
            }
        } else {
            id2 = categoryModel.getId();
        }
        if (categoryModel.getId().equalsIgnoreCase("fav_id")) {
            I = a0Var.I(EPGChannel.class);
            I.d("is_favorite");
            I.l(1, "favoriteIndex");
            I.j();
            I.i(str2, (String[]) zVar.F().toArray(new String[0]));
        } else if (categoryModel.getId().equalsIgnoreCase("resume_id")) {
            I = a0Var.I(EPGChannel.class);
            I.d("is_recent");
            I.l(2, "recent_pos");
            I.j();
            I.i(str2, (String[]) zVar.F().toArray(new String[0]));
        } else if (categoryModel.getId().equalsIgnoreCase("all_id")) {
            I = a0Var.I(EPGChannel.class);
            I.j();
            I.i(str2, (String[]) zVar.F().toArray(new String[0]));
        } else if (categoryModel.getId().equalsIgnoreCase("lock_id")) {
            I = a0Var.I(EPGChannel.class);
            I.d("is_locked");
            I.j();
            I.i(str2, (String[]) zVar.F().toArray(new String[0]));
        } else {
            I = a0Var.I(EPGChannel.class);
            I.e(str2, id2);
        }
        I.a(MimeConsts.FIELD_PARAM_NAME, 2, str.toLowerCase());
        if (!categoryModel.getId().equalsIgnoreCase("resume_id") && !categoryModel.getId().equalsIgnoreCase("fav_id")) {
            if (i10 != 1) {
                if (i10 == 2) {
                    I.l(2, MimeConsts.FIELD_PARAM_NAME);
                }
            } else {
                I.l(1, MimeConsts.FIELD_PARAM_NAME);
            }
        }
        if (z10) {
            I.e("tv_archive", "1");
        }
        return I;
    }

    public List l0() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("vod_custom_categories_ids" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string.isEmpty()) {
                return new ArrayList();
            }
            return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public long m(CategoryModel categoryModel, String str, boolean z9, int i10) {
        return l(categoryModel, str, z9, i10, false).b();
    }

    public List m0() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("vod_fav_names" + i0(), MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public ArrayList n() {
        ArrayList arrayList = new ArrayList();
        RealmQuery I = ((io.realm.a0) this.f5361b).I(EPGChannel.class);
        I.d("is_locked");
        io.realm.s sVar = new io.realm.s(I.f());
        while (sVar.hasNext()) {
            arrayList.add(((EPGChannel) sVar.next()).getName());
        }
        return arrayList;
    }

    public void n0(AppInfoModel appInfoModel) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("APP_INFO_MODEL", ((com.google.gson.j) this.f5360a).g(appInfoModel));
        edit.apply();
        edit.commit();
    }

    public MovieModel o(String str) {
        return (MovieModel) android.support.v4.media.session.a.l((io.realm.a0) this.f5361b, MovieModel.class, "stream_id", str);
    }

    public void o0(int i10) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putInt("category_pos" + i0(), i10);
        edit.apply();
    }

    public MovieModel p(String str) {
        return (MovieModel) android.support.v4.media.session.a.l((io.realm.a0) this.f5361b, MovieModel.class, MimeConsts.FIELD_PARAM_NAME, str);
    }

    public void p0(int i10) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putInt("channel_pos" + i0(), i10);
        edit.apply();
    }

    public RealmQuery q(CategoryModel categoryModel, String str, boolean z9, int i10) {
        String str2;
        String id2;
        RealmQuery I;
        z zVar = (z) this.f5360a;
        io.realm.a0 a0Var = (io.realm.a0) this.f5361b;
        if (z9) {
            str2 = "category_name";
        } else {
            str2 = "category_id";
        }
        if (z9) {
            if (categoryModel.getName().contains("!@#%")) {
                id2 = categoryModel.getName().split("!@#%")[1];
            } else {
                id2 = categoryModel.getName();
            }
        } else {
            id2 = categoryModel.getId();
        }
        if (categoryModel.getId().equalsIgnoreCase("resume_id")) {
            I = a0Var.I(MovieModel.class);
            I.d("is_recent");
            I.j();
            I.i(str2, (String[]) zVar.H().toArray(new String[0]));
        } else if (categoryModel.getId().equalsIgnoreCase("all_id")) {
            I = a0Var.I(MovieModel.class);
            I.j();
            I.i(str2, (String[]) zVar.H().toArray(new String[0]));
        } else if (categoryModel.getId().equalsIgnoreCase("fav_id")) {
            I = a0Var.I(MovieModel.class);
            I.d("is_favorite");
            I.j();
            I.i(str2, (String[]) zVar.H().toArray(new String[0]));
        } else {
            I = a0Var.I(MovieModel.class);
            I.e(str2, id2);
        }
        io.realm.a0 a0Var2 = I.f5016a;
        I.a(MimeConsts.FIELD_PARAM_NAME, 2, str.toLowerCase());
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        a0Var2.b();
                        I.l(1, "num");
                        return I;
                    }
                    I.l(2, MimeConsts.FIELD_PARAM_NAME);
                    return I;
                }
                a0Var2.b();
                I.l(1, MimeConsts.FIELD_PARAM_NAME);
                return I;
            }
            I.l(2, "rating");
            return I;
        }
        I.l(2, "added");
        return I;
    }

    public void q0(String str) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("device_type", str);
        edit.apply();
    }

    public ArrayList r() {
        ArrayList arrayList = new ArrayList();
        RealmQuery I = ((io.realm.a0) this.f5361b).I(EPGChannel.class);
        I.d("is_recent");
        io.realm.s sVar = new io.realm.s(I.f());
        while (sVar.hasNext()) {
            arrayList.add(((EPGChannel) sVar.next()).getName());
        }
        return arrayList;
    }

    public void r0(boolean z9) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putBoolean("is_m3u", z9);
        edit.apply();
    }

    public ArrayList s() {
        ArrayList arrayList = new ArrayList();
        RealmQuery I = ((io.realm.a0) this.f5361b).I(MovieModel.class);
        I.d("is_recent");
        io.realm.s sVar = new io.realm.s(I.f());
        while (sVar.hasNext()) {
            MovieModel movieModel = (MovieModel) sVar.next();
            ResumeModel resumeModel = new ResumeModel();
            resumeModel.setStream_id(movieModel.getStream_id());
            resumeModel.setName(movieModel.getName());
            resumeModel.setPro(movieModel.getPro());
            resumeModel.setLast_position(movieModel.getTime());
            resumeModel.setTmdb_id(movieModel.getTmdb_id());
            arrayList.add(resumeModel);
        }
        return arrayList;
    }

    public void s0(String str) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("language_code", str);
        edit.apply();
    }

    public ArrayList t(String str) {
        RealmQuery I = ((io.realm.a0) this.f5361b).I(EpisodeModel.class);
        I.e("series_name", str);
        ArrayList arrayList = new ArrayList(I.f());
        f5359d = new HashMap();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            EpisodeModel episodeModel = (EpisodeModel) obj;
            String season_name = episodeModel.getSeason_name();
            List list = (List) f5359d.get(season_name);
            if (list == null) {
                list = new ArrayList();
            }
            list.add(episodeModel);
            f5359d.put(season_name, list);
        }
        TreeSet treeSet = new TreeSet(f5359d.keySet());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            List<EpisodeModel> list2 = (List) f5359d.get(str2);
            if (list2 != null && !list2.isEmpty()) {
                Season season = new Season();
                season.setName(str2);
                season.setCategory_name(list2.get(0).getCategory_name());
                season.setEpisodeModels(list2);
                arrayList2.add(season);
            }
        }
        return arrayList2;
    }

    public void t0(List list) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("live_category", ((com.google.gson.j) this.f5360a).g(list));
        edit.apply();
    }

    public RealmQuery u(CategoryModel categoryModel, String str, boolean z9, int i10) {
        String str2;
        String id2;
        RealmQuery I;
        z zVar = (z) this.f5360a;
        io.realm.a0 a0Var = (io.realm.a0) this.f5361b;
        if (z9) {
            str2 = "category_name";
        } else {
            str2 = "category_id";
        }
        if (z9) {
            if (categoryModel.getName().contains("!@#%")) {
                id2 = categoryModel.getName().split("!@#%")[1];
            } else {
                id2 = categoryModel.getName();
            }
        } else {
            id2 = categoryModel.getId();
        }
        if (categoryModel.getId().equalsIgnoreCase("all_id")) {
            I = a0Var.I(SeriesModel.class);
            I.j();
            I.i(str2, (String[]) zVar.G().toArray(new String[0]));
        } else if (categoryModel.getId().equalsIgnoreCase("fav_id")) {
            I = a0Var.I(SeriesModel.class);
            I.d("is_favorite");
            I.j();
            I.i(str2, (String[]) zVar.G().toArray(new String[0]));
        } else if (categoryModel.getId().equalsIgnoreCase("resume_id")) {
            I = a0Var.I(SeriesModel.class);
            I.d("is_recent");
            I.j();
            I.i(str2, (String[]) zVar.G().toArray(new String[0]));
        } else {
            I = a0Var.I(SeriesModel.class);
            I.e(str2, id2);
        }
        io.realm.a0 a0Var2 = I.f5016a;
        I.a(MimeConsts.FIELD_PARAM_NAME, 2, str.toLowerCase());
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        a0Var2.b();
                        I.l(1, "num");
                        return I;
                    }
                    I.l(2, MimeConsts.FIELD_PARAM_NAME);
                    return I;
                }
                a0Var2.b();
                I.l(1, MimeConsts.FIELD_PARAM_NAME);
                return I;
            }
            I.l(2, "rating");
            return I;
        }
        I.l(2, "last_modified");
        return I;
    }

    public void u0(ArrayList arrayList) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("live_fav_names" + i0(), ((com.google.gson.j) this.f5360a).g(arrayList));
        edit.apply();
    }

    public List v() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("live_category", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                return (List) ((com.google.gson.j) this.f5360a).b(string, new t9.a().f11029b);
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public void v0(ArrayList arrayList) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("live_lock_names" + i0(), ((com.google.gson.j) this.f5360a).g(arrayList));
        edit.apply();
    }

    public AppInfoModel w() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("APP_INFO_MODEL", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                com.google.gson.j jVar = (com.google.gson.j) this.f5360a;
                jVar.getClass();
                return (AppInfoModel) jVar.c(string, new t9.a(AppInfoModel.class));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public void w0(ArrayList arrayList) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("series_recent_models" + i0(), ((com.google.gson.j) this.f5360a).g(arrayList));
        edit.apply();
    }

    public int x() {
        try {
            return ((SharedPreferences) this.f5361b).getInt("channel_pos" + i0(), 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public void x0(ArrayList arrayList) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("vod_resume_model" + i0(), ((com.google.gson.j) this.f5360a).g(arrayList));
        edit.apply();
        edit.commit();
    }

    public String y() {
        try {
            return ((SharedPreferences) this.f5361b).getString("device_key", MediaItem.DEFAULT_MEDIA_ID);
        } catch (Exception unused) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
    }

    public void y0(List list) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("series_category", ((com.google.gson.j) this.f5360a).g(list));
        edit.apply();
    }

    public String z() {
        try {
            String string = ((SharedPreferences) this.f5361b).getString("device_type", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null) {
                if (!string.isEmpty()) {
                    return string;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public void z0(ArrayList arrayList) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f5361b).edit();
        edit.putString("series_fav_names" + i0(), ((com.google.gson.j) this.f5360a).g(arrayList));
        edit.apply();
    }
}
