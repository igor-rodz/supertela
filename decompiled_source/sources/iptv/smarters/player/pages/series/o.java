package iptv.smarters.player.pages.series;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.media3.common.MediaItem;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import ga.m0;
import ga.p0;
import ga.t0;
import io.realm.u0;
import iptv.smarters.player.R;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.base.BaseFragment;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.base.view.LiveVerticalGridView;
import iptv.smarters.player.models.CategoryModel;
import iptv.smarters.player.models.InfoSerie;
import iptv.smarters.player.models.SeriesModel;
import iptv.smarters.player.models.WordModels;
import iptv.smarters.player.pages.MainActivity;
import java.util.ArrayList;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class o extends BaseFragment {
    public static ArrayList E0 = new ArrayList();
    public Handler B0;
    public androidx.media3.common.n C0;

    /* renamed from: o0, reason: collision with root package name */
    public m0 f5672o0;

    /* renamed from: p0, reason: collision with root package name */
    public p0 f5673p0;
    public MainActivity w0;

    /* renamed from: x0, reason: collision with root package name */
    public la.q f5679x0;

    /* renamed from: n0, reason: collision with root package name */
    public final int[] f5671n0 = {-1, -1};

    /* renamed from: q0, reason: collision with root package name */
    public ArrayList f5674q0 = new ArrayList();

    /* renamed from: r0, reason: collision with root package name */
    public u0 f5675r0 = null;

    /* renamed from: s0, reason: collision with root package name */
    public ArrayList f5676s0 = new ArrayList();

    /* renamed from: t0, reason: collision with root package name */
    public int f5677t0 = 0;
    public int u0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public int f5678v0 = 0;

    /* renamed from: y0, reason: collision with root package name */
    public int f5680y0 = -1;

    /* renamed from: z0, reason: collision with root package name */
    public ArrayList f5681z0 = new ArrayList();
    public String A0 = MediaItem.DEFAULT_MEDIA_ID;
    public final String D0 = MediaItem.DEFAULT_MEDIA_ID;

    public static void X(TextView textView, String str) {
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.t
    public final void B() {
        this.S = true;
        this.f5679x0.M.setFocusable(false);
        this.f5679x0.M.setDescendantFocusability(393216);
        this.f5679x0.L.setFocusable(false);
        this.f5679x0.L.setDescendantFocusability(393216);
    }

    @Override // androidx.fragment.app.t
    public final void C() {
        this.S = true;
        if (E0.size() != MyApp.f5311x.size()) {
            W();
        }
        this.f5672o0.e(0);
        this.f5672o0.e(2);
        this.f5679x0.M.setFocusable(true);
        this.f5679x0.M.setDescendantFocusability(131072);
        this.f5679x0.L.setFocusable(true);
        this.f5679x0.L.setDescendantFocusability(131072);
        T();
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final boolean R(KeyEvent keyEvent) {
        int i10;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 89) {
                if (keyCode != 90) {
                    switch (keyCode) {
                        case 19:
                            if (this.f5679x0.M.hasFocus() && this.f5678v0 < 5) {
                                this.f5679x0.N.requestFocus();
                                return true;
                            }
                            return false;
                        case 20:
                            if (this.f5679x0.N.hasFocus()) {
                                this.f5679x0.M.requestFocus();
                                return true;
                            }
                            return false;
                        case 21:
                            if ((this.f5679x0.M.hasFocus() && this.f5678v0 % 5 == 0) || this.f5679x0.N.hasFocus()) {
                                this.f5679x0.L.requestFocus();
                                return true;
                            }
                            return false;
                        case 22:
                            if (this.f5679x0.L.hasFocus()) {
                                if (this.f5679x0.M.getAdapter().a() > 0) {
                                    this.f5679x0.M.requestFocus();
                                    return true;
                                }
                                this.f5679x0.N.requestFocus();
                                return true;
                            }
                            return false;
                        default:
                            return false;
                    }
                }
                if (this.f5679x0.L.hasFocus()) {
                    if (this.u0 < this.f5674q0.size() - 11) {
                        int i11 = this.u0 + 10;
                        this.u0 = i11;
                        this.f5679x0.L.setSelectedPosition(i11);
                        return false;
                    }
                    return false;
                }
                if (this.f5679x0.M.hasFocus() && this.f5678v0 < this.f5675r0.size() - 11) {
                    int i12 = this.f5678v0 + 10;
                    this.f5678v0 = i12;
                    this.f5679x0.M.setSelectedPosition(i12);
                    return false;
                }
                return false;
            }
            if (this.f5679x0.L.hasFocus()) {
                int i13 = this.u0;
                if (i13 > 10) {
                    int i14 = i13 - 10;
                    this.u0 = i14;
                    this.f5679x0.L.setSelectedPosition(i14);
                    return false;
                }
                return false;
            }
            if (this.f5679x0.M.hasFocus() && (i10 = this.f5678v0) > 10) {
                int i15 = i10 - 10;
                this.f5678v0 = i15;
                this.f5679x0.M.setSelectedPosition(i15);
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final void S() {
        a0(new androidx.activity.d(2, this));
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final boolean T() {
        int i10;
        LiveVerticalGridView liveVerticalGridView;
        int i11 = this.f5680y0;
        if (i11 != -1 && (i10 = this.f5671n0[i11]) != -1) {
            if (i11 != 0) {
                if (i11 != 1) {
                    liveVerticalGridView = null;
                } else {
                    liveVerticalGridView = this.f5679x0.M;
                }
            } else {
                liveVerticalGridView = this.f5679x0.L;
            }
            if (liveVerticalGridView != null) {
                liveVerticalGridView.postDelayed(new i(this, liveVerticalGridView, i10, 0), 100L);
            }
            return true;
        }
        return false;
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final void U() {
        WordModels j8 = iptv.smarters.player.base.helper.d.j(j());
        this.f5318l0 = j8;
        this.f5679x0.U.setText(j8.getSeries());
    }

    public final void V(String str, jb.l lVar) {
        try {
            ia.b.a(this.f5317k0.b0()).e(this.f5317k0.j0(), this.f5317k0.U(), str).enqueue(new n(lVar, 0));
        } catch (Exception unused) {
            lVar.invoke(null);
        }
    }

    public final void W() {
        Z();
        if (!this.f5674q0.isEmpty()) {
            int i10 = 1;
            while (true) {
                if (i10 >= this.f5674q0.size()) {
                    break;
                }
                if (z.E0(j()).u((CategoryModel) this.f5674q0.get(i10), MediaItem.DEFAULT_MEDIA_ID, this.f5317k0.E(), 0).b() > 0) {
                    this.f5677t0 = i10;
                    break;
                }
                i10++;
            }
        }
        a0(new androidx.activity.d(2, this));
    }

    public final void Y(InfoSerie infoSerie, SeriesModel seriesModel) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (seriesModel != null) {
            if (infoSerie != null) {
                arrayList.addAll(infoSerie.getInfo().getBackdrop_path());
            }
            if (arrayList.isEmpty()) {
                if (seriesModel.getImage() != null && !seriesModel.getImage().isEmpty()) {
                    arrayList.add(seriesModel.getImage());
                } else if (seriesModel.getStream_icon() != null && !seriesModel.getStream_icon().isEmpty()) {
                    arrayList.add(seriesModel.getStream_icon());
                }
            }
        }
        this.f5681z0 = arrayList;
        if (j() != null) {
            if (!arrayList.isEmpty()) {
                com.bumptech.glide.b.d(j()).n((String) arrayList.get(0)).z(this.f5679x0.G);
            } else {
                this.f5679x0.G.setImageResource(R.drawable.background_splash);
            }
        }
        this.f5679x0.I.setVisibility(8);
        if (seriesModel == null) {
            return;
        }
        if (seriesModel.isIs_favorite()) {
            this.f5679x0.J.setVisibility(0);
        } else {
            this.f5679x0.J.setVisibility(8);
        }
        this.f5679x0.O.setText(seriesModel.getName());
        this.f5679x0.D.setText(seriesModel.getPlot());
        if (seriesModel.getGenre().isEmpty()) {
            this.f5679x0.K.setVisibility(8);
        } else {
            this.f5679x0.K.setVisibility(0);
            this.f5679x0.F.setText(seriesModel.getGenre());
        }
        TextView textView = this.f5679x0.T;
        if (seriesModel.getReleaseDate() != null && !seriesModel.getReleaseDate().split("-")[0].isEmpty()) {
            str = android.support.v4.media.session.a.t(new StringBuilder(), seriesModel.getReleaseDate().split("-")[0], " •");
        } else {
            str = MediaItem.DEFAULT_MEDIA_ID;
        }
        textView.setText(str);
        if (infoSerie != null && infoSerie.getSeasons() != null && !infoSerie.getSeasons().isEmpty()) {
            this.f5679x0.R.setVisibility(0);
            TextView textView2 = this.f5679x0.R;
            int size = infoSerie.getSeasons().size();
            textView2.setText(ja.c.q(" " + this.f5318l0.getSeason(), size, " " + this.f5318l0.getSeasons()));
        } else {
            this.f5679x0.R.setVisibility(0);
            this.f5679x0.R.setText("1 " + this.f5318l0.getSeason());
        }
        this.f5679x0.Q.setText("HD");
        X(this.f5679x0.P, seriesModel.getAge());
        X(this.f5679x0.S, String.valueOf(seriesModel.getRating()));
        X(this.f5679x0.C, seriesModel.getCast());
        X(this.f5679x0.E, seriesModel.getDirector());
    }

    public final void Z() {
        E0 = MyApp.f5311x;
        ArrayList arrayList = new ArrayList(E0);
        this.f5674q0 = arrayList;
        m0 m0Var = this.f5672o0;
        if (m0Var != null) {
            m0Var.f4490e = arrayList;
            m0Var.d();
        }
    }

    public final void a0(androidx.activity.d dVar) {
        u0 g = z.E0(j()).u((CategoryModel) this.f5674q0.get(this.f5677t0), this.D0, this.f5317k0.E(), ((SharedPreferences) this.f5317k0.f5361b).getInt("series_order", 1)).g();
        this.f5675r0 = g;
        g.b(new k(this, dVar, 0));
    }

    @Override // iptv.smarters.player.base.BaseFragment, androidx.fragment.app.t
    public final void v(Bundle bundle) {
        super.v(bundle);
        Bundle bundle2 = this.f999v;
        if (bundle2 != null) {
            this.f5319m0 = bundle2.getString("tag");
        }
    }

    @Override // androidx.fragment.app.t
    public final View w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        la.q qVar = this.f5679x0;
        if (qVar != null) {
            return qVar.f580u;
        }
        int i10 = la.q.V;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.b.f574a;
        int i11 = 0;
        this.f5679x0 = (la.q) androidx.databinding.e.a0(layoutInflater, R.layout.fragment_series, viewGroup, false, null);
        U();
        if (iptv.smarters.player.base.helper.d.m(j())) {
            this.f5679x0.L.setNumColumns(1);
            this.f5679x0.L.setLoop(false);
            this.f5679x0.L.setPreserveFocusAfterLayout(true);
            this.f5679x0.M.setNumColumns(5);
            this.f5679x0.M.setLoop(false);
            this.f5679x0.M.setPreserveFocusAfterLayout(true);
        } else {
            this.f5679x0.L.setLayoutManager(new LinearLayoutManager(1));
            this.f5679x0.M.setLayoutManager(new GridLayoutManager(5));
        }
        W();
        m0 m0Var = new m0(j(), this.f5674q0, this.f5677t0, this.f5317k0.E(), false, new bc.c(3, this));
        this.f5672o0 = m0Var;
        this.f5679x0.L.setAdapter(m0Var);
        this.f5679x0.L.setSelectedPosition(this.f5677t0);
        this.f5679x0.L.requestFocus();
        Context j8 = j();
        p0 p0Var = new p0(this.f5675r0, 0);
        p0Var.f4513j = -1;
        p0Var.f4512i = j8;
        this.f5673p0 = p0Var;
        p0Var.f4514k = new ha.d(10, this);
        this.f5679x0.M.setAdapter(p0Var);
        this.f5676s0 = iptv.smarters.player.base.helper.d.i(this.f5318l0);
        this.f5679x0.N.setAdapter((SpinnerAdapter) new t0(j(), this.f5676s0));
        this.f5679x0.N.setSelection(((SharedPreferences) this.f5317k0.f5361b).getInt("series_order", 1));
        this.f5679x0.N.setOnItemSelectedListener(new m(i11, this));
        Handler handler = new Handler(Looper.getMainLooper());
        this.B0 = handler;
        handler.post(new androidx.activity.i(15, this));
        return this.f5679x0.f580u;
    }
}
