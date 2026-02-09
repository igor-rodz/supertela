package iptv.smarters.player.pages.series;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.databinding.DataBinderMapperImpl;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.recyclerview.widget.LinearLayoutManager;
import io.realm.a0;
import iptv.smarters.player.R;
import iptv.smarters.player.base.BaseFragment;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.models.EpisodeModel;
import iptv.smarters.player.models.InfoSerie;
import iptv.smarters.player.models.ResumeModel;
import iptv.smarters.player.models.Season;
import iptv.smarters.player.models.SeriesModel;
import iptv.smarters.player.pages.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.hc.client5.http.entity.mime.MimeConsts;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class h extends BaseFragment implements View.OnClickListener {
    public ga.j A0;

    /* renamed from: q0, reason: collision with root package name */
    public ga.n f5647q0;

    /* renamed from: r0, reason: collision with root package name */
    public la.s f5648r0;

    /* renamed from: s0, reason: collision with root package name */
    public SeriesModel f5649s0;

    /* renamed from: t0, reason: collision with root package name */
    public iptv.smarters.player.base.s f5650t0;
    public Handler u0;

    /* renamed from: v0, reason: collision with root package name */
    public e f5651v0;
    public e w0;

    /* renamed from: z0, reason: collision with root package name */
    public InfoSerie f5654z0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f5644n0 = false;

    /* renamed from: o0, reason: collision with root package name */
    public int f5645o0 = 0;

    /* renamed from: p0, reason: collision with root package name */
    public int f5646p0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public ArrayList f5652x0 = new ArrayList();

    /* renamed from: y0, reason: collision with root package name */
    public String f5653y0 = MediaItem.DEFAULT_MEDIA_ID;

    public static Season V(h hVar, ArrayList arrayList, String str) {
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Season season = (Season) obj;
            if (str.equals(String.valueOf(season.getSeason_number()))) {
                return season;
            }
        }
        return new Season(hVar.f5318l0.getSeason() + " " + str, Integer.parseInt(str), MediaItem.DEFAULT_MEDIA_ID);
    }

    public static h X(String str, String str2, String str3, iptv.smarters.player.base.s sVar) {
        h hVar = new h();
        Bundle bundle = new Bundle();
        bundle.putString("tag", "series_details");
        bundle.putString(MimeConsts.FIELD_PARAM_NAME, str);
        bundle.putString("series_id", str2);
        bundle.putString("category_name", str3);
        hVar.f5650t0 = sVar;
        hVar.O(bundle);
        return hVar;
    }

    @Override // androidx.fragment.app.t
    public final void C() {
        this.S = true;
        b0();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0011. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0139 A[RETURN] */
    @Override // iptv.smarters.player.base.BaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean R(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iptv.smarters.player.pages.series.h.R(android.view.KeyEvent):boolean");
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final boolean T() {
        return this.f5648r0.F.requestFocus();
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final void U() {
        this.f5318l0 = iptv.smarters.player.base.helper.d.j(j());
        a0();
        this.f5648r0.Z.setText(this.f5318l0.getSeriesOne());
        this.f5648r0.F.setText(this.f5318l0.getPlay());
        this.f5648r0.G.setText(this.f5318l0.getTrailer_series());
    }

    public final int W(String str) {
        List a02 = this.f5317k0.a0();
        for (int i10 = 0; i10 < a02.size(); i10++) {
            if (((ResumeModel) a02.get(i10)).getName().equalsIgnoreCase(str)) {
                return ((ResumeModel) a02.get(i10)).getPro();
            }
        }
        return 0;
    }

    public final void Y(int i10, EpisodeModel episodeModel) {
        String e10;
        Intent intent;
        this.f5645o0 = i10;
        z.E0(j()).e(this.f5649s0.getName(), true, this.f5646p0, i10, new c(this, 2));
        int B = this.f5317k0.B();
        if (this.f5317k0.E()) {
            e10 = episodeModel.getUrl();
        } else {
            e10 = iptv.smarters.player.base.helper.d.e(this.f5317k0.b0(), this.f5317k0.j0(), this.f5317k0.U(), episodeModel.getId(), episodeModel.getContainer_extension());
        }
        if (B != 0) {
            if (B != 1) {
                if (B == 2) {
                    h8.c o10 = ja.c.o(j());
                    if (o10 != null) {
                        String str = o10.f4802b;
                        String str2 = o10.f4803c;
                        try {
                            Uri parse = Uri.parse(e10);
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            intent2.setPackage(str);
                            intent2.setClassName(str, str2);
                            intent2.setDataAndType(parse, MimeTypes.APPLICATION_M3U8);
                            P(intent2);
                            return;
                        } catch (ActivityNotFoundException unused) {
                            return;
                        }
                    }
                    c0(2);
                    return;
                }
                return;
            }
            if (ja.c.w(j()) != null) {
                String title = episodeModel.getTitle();
                Uri parse2 = Uri.parse(e10);
                Intent intent3 = new Intent("android.intent.action.VIEW");
                intent3.setPackage("org.videolan.vlc");
                intent3.setDataAndTypeAndNormalize(parse2, "video/*");
                intent3.putExtra("title", title);
                intent3.putExtra("from_start", true);
                intent3.putExtra("position", 90000L);
                intent3.setComponent(new ComponentName("org.videolan.vlc", "org.videolan.vlc.gui.video.VideoPlayerActivity"));
                P(intent3);
                return;
            }
            c0(1);
            return;
        }
        if (!this.f5317k0.E()) {
            z zVar = this.f5317k0;
            List<EpisodeModel> episodeModels = this.f5654z0.getSeasons().get(this.f5646p0).getEpisodeModels();
            SharedPreferences.Editor edit = ((SharedPreferences) zVar.f5361b).edit();
            edit.putString("episode_models", ((com.google.gson.j) zVar.f5360a).g(episodeModels));
            edit.apply();
        }
        if (iptv.smarters.player.base.helper.d.m(j())) {
            intent = new Intent(j(), (Class<?>) SeriesPlayerActivity.class);
        } else {
            intent = new Intent(j(), (Class<?>) SeriesMobilePlayerActivity.class);
        }
        iptv.smarters.player.base.n.w();
        iptv.smarters.player.base.n.w();
        intent.putExtra("stream_id", this.f5649s0.getSeries_id());
        intent.putExtra("season_pos", this.f5646p0);
        intent.putExtra("position", i10);
        intent.putExtra("series_name", this.f5649s0.getName());
        intent.putExtra("season_name", this.f5654z0.getSeasons().get(this.f5646p0).getName());
        intent.putExtra("tmdb_id", this.f5649s0.getTmdb());
        P(intent);
    }

    public final void Z(Season season, int i10) {
        this.f5645o0 = 0;
        this.f5646p0 = i10;
        if (i10 == this.f5649s0.getSeason_pos() && !season.getEpisodeModels().isEmpty() && this.f5649s0.getEpisode_pos() < season.getEpisodeModels().size()) {
            this.f5645o0 = this.f5649s0.getEpisode_pos();
        }
        this.f5648r0.Q.post(new a(this, 4));
        this.f5648r0.Q.e0(this.f5645o0);
    }

    public final void a0() {
        if (this.f5644n0) {
            this.f5648r0.O.setVisibility(0);
            this.f5648r0.E.setText(this.f5318l0.getRemove_favorites());
        } else {
            this.f5648r0.O.setVisibility(8);
            this.f5648r0.E.setText(this.f5318l0.getAdd_to_favorite());
        }
    }

    public final void b0() {
        InfoSerie infoSerie = this.f5654z0;
        if (infoSerie == null) {
            return;
        }
        ga.j jVar = this.A0;
        List<Season> seasons = infoSerie.getSeasons();
        int i10 = this.f5646p0;
        jVar.g = seasons;
        jVar.f4469e = i10;
        jVar.d();
        int season_pos = this.f5649s0.getSeason_pos();
        this.f5646p0 = season_pos;
        if (season_pos > this.f5654z0.getSeasons().size() - 1) {
            this.f5646p0 = 0;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<EpisodeModel> it = this.f5654z0.getSeasons().get(this.f5646p0).getEpisodeModels().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(W(this.f5649s0.getName() + this.f5654z0.getSeasons().get(this.f5646p0).getName() + it.next().getTitle())));
        }
        ga.n nVar = this.f5647q0;
        List<EpisodeModel> episodeModels = this.f5654z0.getSeasons().get(this.f5646p0).getEpisodeModels();
        this.f5654z0.getSeasons().get(this.f5646p0).getName();
        int i11 = this.f5646p0;
        nVar.f4494e = episodeModels;
        nVar.g = i11;
        nVar.f4496i = arrayList;
        nVar.d();
        Z(this.f5654z0.getSeasons().get(this.f5646p0), this.f5646p0);
        ga.j jVar2 = this.A0;
        int i12 = this.f5646p0;
        int i13 = jVar2.f4469e;
        jVar2.f4469e = i12;
        if (i13 != -1) {
            jVar2.e(i13);
        }
        jVar2.e(i12);
        this.f5648r0.R.setSelectedPosition(this.f5646p0);
        this.f5648r0.R.requestFocus();
    }

    public final void c0(int i10) {
        f.f fVar = new f.f(j());
        fVar.setTitle(this.f5318l0.getInstall_external_player());
        String want_external_player = this.f5318l0.getWant_external_player();
        f.b bVar = fVar.f3861a;
        bVar.f3782f = want_external_player;
        bVar.f3785k = false;
        String ok = this.f5318l0.getOk();
        iptv.smarters.player.pages.catchup.d dVar = new iptv.smarters.player.pages.catchup.d(this, i10, 1);
        bVar.g = ok;
        bVar.h = dVar;
        String cancel = this.f5318l0.getCancel();
        iptv.smarters.player.pages.catchup.e eVar = new iptv.smarters.player.pages.catchup.e(1);
        bVar.f3783i = cancel;
        bVar.f3784j = eVar;
        fVar.create().show();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.btn_play) {
            if (this.f5649s0 != null) {
                InfoSerie infoSerie = this.f5654z0;
                if (infoSerie != null && !infoSerie.getSeasons().isEmpty() && !this.f5654z0.getSeasons().get(this.f5646p0).getEpisodeModels().isEmpty()) {
                    Y(this.f5645o0, this.f5654z0.getSeasons().get(this.f5646p0).getEpisodeModels().get(this.f5645o0));
                    return;
                } else {
                    Toast.makeText(j(), this.f5318l0.getNo_episode(), 0).show();
                    return;
                }
            }
            Toast.makeText(j(), this.f5318l0.getNo_episode(), 0).show();
            return;
        }
        if (view.getId() == R.id.btn_trailer) {
            SeriesModel seriesModel = this.f5649s0;
            if (seriesModel != null) {
                String youtube = seriesModel.getYoutube();
                if (youtube != null && !youtube.isEmpty()) {
                    ja.c.C(j(), youtube);
                    return;
                }
                ia.b.a(iptv.smarters.player.base.r.g).m(this.f5649s0.getTmdb() + "/videos?api_key=" + this.f5317k0.w().getTmdbKey()).enqueue(new ha.d(9, this));
                return;
            }
            Toast.makeText(j(), this.f5318l0.getNo_trailer(), 0).show();
            return;
        }
        if (view.getId() == R.id.btn_fav) {
            if (this.f5644n0) {
                this.f5644n0 = false;
                z.E0(j()).c(this.f5649s0.getName(), false, new c(this, 0));
            } else {
                this.f5644n0 = true;
                z.E0(j()).c(this.f5649s0.getName(), true, new c(this, 1));
            }
            a0();
            return;
        }
        if (view.getId() == R.id.btn_back) {
            K().p().O();
        }
    }

    @Override // iptv.smarters.player.base.BaseFragment, androidx.fragment.app.t
    public final void v(Bundle bundle) {
        super.v(bundle);
        Bundle bundle2 = this.f999v;
        if (bundle2 != null) {
            this.f5319m0 = bundle2.getString("tag");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v25, types: [y3.x, ga.n] */
    @Override // androidx.fragment.app.t
    public final View w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i10 = la.s.f7498a0;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.b.f574a;
        final int i11 = 0;
        this.f5648r0 = (la.s) androidx.databinding.e.a0(layoutInflater, R.layout.fragment_series_details, viewGroup, false, null);
        Bundle bundle = this.f999v;
        if (bundle != null) {
            this.f5319m0 = bundle.getString("tag");
            String string = this.f999v.getString("series_id");
            if (!this.f5317k0.E() && !string.isEmpty()) {
                this.f5649s0 = (SeriesModel) android.support.v4.media.session.a.l((a0) z.E0(j()).f5361b, SeriesModel.class, "series_id", string);
            } else {
                z E0 = z.E0(j());
                this.f5649s0 = (SeriesModel) android.support.v4.media.session.a.l((a0) E0.f5361b, SeriesModel.class, MimeConsts.FIELD_PARAM_NAME, this.f999v.getString(MimeConsts.FIELD_PARAM_NAME));
            }
            this.f5649s0.getSeries_id();
        }
        U();
        this.f5648r0.F.setOnClickListener(this);
        this.f5648r0.D.setOnClickListener(this);
        this.f5648r0.G.setOnClickListener(this);
        this.f5648r0.E.setOnClickListener(this);
        this.f5648r0.F.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: iptv.smarters.player.pages.series.d

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ h f5639r;

            {
                this.f5639r = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z9) {
                switch (i11) {
                    case 0:
                        h hVar = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar.f5650t0).A0 = true;
                            return;
                        } else {
                            hVar.getClass();
                            return;
                        }
                    case 1:
                        h hVar2 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar2.f5650t0).A0 = false;
                            return;
                        } else {
                            hVar2.getClass();
                            return;
                        }
                    case 2:
                        h hVar3 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar3.f5650t0).A0 = false;
                            return;
                        } else {
                            hVar3.getClass();
                            return;
                        }
                    default:
                        h hVar4 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar4.f5650t0).A0 = true;
                            return;
                        } else {
                            hVar4.getClass();
                            return;
                        }
                }
            }
        });
        final int i12 = 1;
        this.f5648r0.G.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: iptv.smarters.player.pages.series.d

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ h f5639r;

            {
                this.f5639r = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z9) {
                switch (i12) {
                    case 0:
                        h hVar = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar.f5650t0).A0 = true;
                            return;
                        } else {
                            hVar.getClass();
                            return;
                        }
                    case 1:
                        h hVar2 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar2.f5650t0).A0 = false;
                            return;
                        } else {
                            hVar2.getClass();
                            return;
                        }
                    case 2:
                        h hVar3 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar3.f5650t0).A0 = false;
                            return;
                        } else {
                            hVar3.getClass();
                            return;
                        }
                    default:
                        h hVar4 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar4.f5650t0).A0 = true;
                            return;
                        } else {
                            hVar4.getClass();
                            return;
                        }
                }
            }
        });
        final int i13 = 2;
        this.f5648r0.E.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: iptv.smarters.player.pages.series.d

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ h f5639r;

            {
                this.f5639r = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z9) {
                switch (i13) {
                    case 0:
                        h hVar = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar.f5650t0).A0 = true;
                            return;
                        } else {
                            hVar.getClass();
                            return;
                        }
                    case 1:
                        h hVar2 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar2.f5650t0).A0 = false;
                            return;
                        } else {
                            hVar2.getClass();
                            return;
                        }
                    case 2:
                        h hVar3 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar3.f5650t0).A0 = false;
                            return;
                        } else {
                            hVar3.getClass();
                            return;
                        }
                    default:
                        h hVar4 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar4.f5650t0).A0 = true;
                            return;
                        } else {
                            hVar4.getClass();
                            return;
                        }
                }
            }
        });
        final int i14 = 3;
        this.f5648r0.D.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: iptv.smarters.player.pages.series.d

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ h f5639r;

            {
                this.f5639r = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z9) {
                switch (i14) {
                    case 0:
                        h hVar = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar.f5650t0).A0 = true;
                            return;
                        } else {
                            hVar.getClass();
                            return;
                        }
                    case 1:
                        h hVar2 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar2.f5650t0).A0 = false;
                            return;
                        } else {
                            hVar2.getClass();
                            return;
                        }
                    case 2:
                        h hVar3 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar3.f5650t0).A0 = false;
                            return;
                        } else {
                            hVar3.getClass();
                            return;
                        }
                    default:
                        h hVar4 = this.f5639r;
                        if (z9) {
                            ((MainActivity) hVar4.f5650t0).A0 = true;
                            return;
                        } else {
                            hVar4.getClass();
                            return;
                        }
                }
            }
        });
        Context j8 = j();
        ArrayList arrayList = new ArrayList();
        b bVar = new b(this, i12);
        ga.j jVar = new ga.j(i14);
        jVar.f4469e = -1;
        jVar.f4470f = j8;
        jVar.g = arrayList;
        jVar.h = bVar;
        this.A0 = jVar;
        this.f5648r0.R.setAdapter(jVar);
        if (iptv.smarters.player.base.helper.d.m(j())) {
            this.f5648r0.R.setNumRows(1);
            this.f5648r0.R.setLoop(false);
            this.f5648r0.R.setPreserveFocusAfterLayout(true);
        } else {
            this.f5648r0.R.setLayoutManager(new LinearLayoutManager(0));
        }
        Context j10 = j();
        ArrayList arrayList2 = new ArrayList();
        int i15 = this.f5645o0;
        this.f5649s0.getName();
        ArrayList arrayList3 = new ArrayList();
        b bVar2 = new b(this, i11);
        ?? xVar = new y3.x();
        xVar.f4493d = j10;
        xVar.f4494e = arrayList2;
        xVar.f4495f = i15;
        xVar.f4496i = arrayList3;
        xVar.h = bVar2;
        this.f5647q0 = xVar;
        this.f5648r0.Q.setAdapter(xVar);
        if (iptv.smarters.player.base.helper.d.m(j())) {
            this.f5648r0.Q.setNumRows(1);
            this.f5648r0.Q.setLoop(false);
            this.f5648r0.Q.setPreserveFocusAfterLayout(true);
        } else {
            this.f5648r0.Q.setLayoutManager(new LinearLayoutManager(0));
        }
        if (!this.f5317k0.E()) {
            ia.b.a(this.f5317k0.b0()).g(this.f5317k0.j0(), this.f5317k0.U(), this.f5649s0.getSeries_id()).enqueue(new g(this, new bc.b(i14, this)));
        } else {
            ArrayList t3 = z.E0(j()).t(this.f5649s0.getName());
            InfoSerie infoSerie = new InfoSerie();
            this.f5654z0 = infoSerie;
            infoSerie.setSeasons(t3);
            b0();
        }
        Handler handler = new Handler(Looper.getMainLooper());
        this.u0 = handler;
        e eVar = new e(this, i11);
        this.f5651v0 = eVar;
        this.w0 = new e(this, i12);
        handler.post(eVar);
        return this.f5648r0.f580u;
    }

    @Override // androidx.fragment.app.t
    public final void x() {
        e eVar;
        e eVar2;
        this.S = true;
        Handler handler = this.u0;
        if (handler != null && (eVar2 = this.f5651v0) != null) {
            handler.removeCallbacks(eVar2);
        }
        Handler handler2 = this.u0;
        if (handler2 != null && (eVar = this.w0) != null) {
            handler2.removeCallbacks(eVar);
        }
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final void S() {
    }
}
