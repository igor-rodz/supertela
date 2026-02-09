package iptv.smarters.player;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.a;
import androidx.databinding.e;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.RecyclerView;
import iptv.smarters.player.base.view.LiveHorizontalGridView;
import iptv.smarters.player.base.view.LiveVerticalGridView;
import java.util.ArrayList;
import java.util.List;
import la.b;
import la.d;
import la.f;
import la.h;
import la.i;
import la.j;
import la.k;
import la.l;
import la.n;
import la.p;
import la.r;
import la.s;
import la.t;
import la.u;
import la.v;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class DataBinderMapperImpl extends a {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f5306a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(11);
        f5306a = sparseIntArray;
        sparseIntArray.put(R.layout.fragment_catch_up, 1);
        sparseIntArray.put(R.layout.fragment_epg, 2);
        sparseIntArray.put(R.layout.fragment_global_search, 3);
        sparseIntArray.put(R.layout.fragment_home, 4);
        sparseIntArray.put(R.layout.fragment_live, 5);
        sparseIntArray.put(R.layout.fragment_live_mobile, 6);
        sparseIntArray.put(R.layout.fragment_movie_info, 7);
        sparseIntArray.put(R.layout.fragment_movies, 8);
        sparseIntArray.put(R.layout.fragment_series, 9);
        sparseIntArray.put(R.layout.fragment_series_details, 10);
        sparseIntArray.put(R.layout.fragment_settings, 11);
    }

    @Override // androidx.databinding.a
    public final List a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [la.k, la.l, java.lang.Object, androidx.databinding.e] */
    /* JADX WARN: Type inference failed for: r1v19, types: [la.s, la.t, androidx.databinding.e] */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.databinding.e, la.u, la.v] */
    /* JADX WARN: Type inference failed for: r1v8, types: [la.i, la.j, java.lang.Object, androidx.databinding.e] */
    @Override // androidx.databinding.a
    public final e b(View view, int i10) {
        int i11 = f5306a.get(i10);
        if (i11 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i11) {
                    case 1:
                        if ("layout/fragment_catch_up_0".equals(tag)) {
                            return new b(view);
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_catch_up is invalid. Received: "));
                    case 2:
                        if ("layout/fragment_epg_0".equals(tag)) {
                            return new d(view);
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_epg is invalid. Received: "));
                    case 3:
                        if ("layout/fragment_global_search_0".equals(tag)) {
                            return new f(view);
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_global_search is invalid. Received: "));
                    case 4:
                        if ("layout/fragment_home_0".equals(tag)) {
                            return new h(view);
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_home is invalid. Received: "));
                    case 5:
                        if ("layout/fragment_live_0".equals(tag)) {
                            Object[] c02 = e.c0(view, 29, j.U);
                            AppCompatButton appCompatButton = (AppCompatButton) c02[26];
                            AppCompatButton appCompatButton2 = (AppCompatButton) c02[27];
                            EditText editText = (EditText) c02[12];
                            EditText editText2 = (EditText) c02[16];
                            View view2 = (View) c02[2];
                            ConstraintLayout constraintLayout = (ConstraintLayout) c02[0];
                            ImageView imageView = (ImageView) c02[19];
                            ImageView imageView2 = (ImageView) c02[23];
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) c02[1];
                            PlayerView playerView = (PlayerView) c02[18];
                            LiveVerticalGridView liveVerticalGridView = (LiveVerticalGridView) c02[13];
                            LiveVerticalGridView liveVerticalGridView2 = (LiveVerticalGridView) c02[17];
                            RecyclerView recyclerView = (RecyclerView) c02[24];
                            TextView textView = (TextView) c02[9];
                            TextView textView2 = (TextView) c02[22];
                            TextView textView3 = (TextView) c02[20];
                            ?? iVar = new i(view, appCompatButton, appCompatButton2, editText, editText2, view2, constraintLayout, imageView, imageView2, constraintLayout2, playerView, liveVerticalGridView, liveVerticalGridView2, recyclerView, textView, textView2, textView3);
                            iVar.T = -1L;
                            iVar.H.setTag(null);
                            iVar.K.setTag(null);
                            view.setTag(R.id.dataBinding, iVar);
                            synchronized (iVar) {
                                iVar.T = 1L;
                            }
                            iVar.d0();
                            return iVar;
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_live is invalid. Received: "));
                    case 6:
                        if ("layout/fragment_live_mobile_0".equals(tag)) {
                            Object[] c03 = e.c0(view, 29, l.U);
                            AppCompatButton appCompatButton3 = (AppCompatButton) c03[26];
                            AppCompatButton appCompatButton4 = (AppCompatButton) c03[27];
                            EditText editText3 = (EditText) c03[12];
                            EditText editText4 = (EditText) c03[16];
                            View view3 = (View) c03[2];
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) c03[0];
                            ImageView imageView3 = (ImageView) c03[19];
                            ImageView imageView4 = (ImageView) c03[23];
                            ConstraintLayout constraintLayout4 = (ConstraintLayout) c03[1];
                            PlayerView playerView2 = (PlayerView) c03[18];
                            LiveVerticalGridView liveVerticalGridView3 = (LiveVerticalGridView) c03[13];
                            LiveVerticalGridView liveVerticalGridView4 = (LiveVerticalGridView) c03[17];
                            RecyclerView recyclerView2 = (RecyclerView) c03[24];
                            TextView textView4 = (TextView) c03[9];
                            TextView textView5 = (TextView) c03[22];
                            TextView textView6 = (TextView) c03[20];
                            ?? kVar = new k(view, appCompatButton3, appCompatButton4, editText3, editText4, view3, constraintLayout3, imageView3, imageView4, constraintLayout4, playerView2, liveVerticalGridView3, liveVerticalGridView4, recyclerView2, textView4, textView5, textView6);
                            kVar.T = -1L;
                            kVar.H.setTag(null);
                            kVar.K.setTag(null);
                            view.setTag(R.id.dataBinding, kVar);
                            synchronized (kVar) {
                                kVar.T = 1L;
                            }
                            kVar.d0();
                            return kVar;
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_live_mobile is invalid. Received: "));
                    case 7:
                        if ("layout/fragment_movie_info_0".equals(tag)) {
                            return new n(view);
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_movie_info is invalid. Received: "));
                    case 8:
                        if ("layout/fragment_movies_0".equals(tag)) {
                            return new p(view);
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_movies is invalid. Received: "));
                    case 9:
                        if ("layout/fragment_series_0".equals(tag)) {
                            return new r(view);
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_series is invalid. Received: "));
                    case 10:
                        if ("layout/fragment_series_details_0".equals(tag)) {
                            Object[] c04 = e.c0(view, 31, t.f7499c0);
                            TextView textView7 = (TextView) c04[23];
                            ImageButton imageButton = (ImageButton) c04[5];
                            AppCompatButton appCompatButton5 = (AppCompatButton) c04[28];
                            AppCompatButton appCompatButton6 = (AppCompatButton) c04[26];
                            AppCompatButton appCompatButton7 = (AppCompatButton) c04[27];
                            TextView textView8 = (TextView) c04[19];
                            TextView textView9 = (TextView) c04[24];
                            TextView textView10 = (TextView) c04[22];
                            ImageView imageView5 = (ImageView) c04[1];
                            ImageView imageView6 = (ImageView) c04[12];
                            ImageView imageView7 = (ImageView) c04[13];
                            ImageView imageView8 = (ImageView) c04[8];
                            ImageView imageView9 = (ImageView) c04[10];
                            LinearLayout linearLayout = (LinearLayout) c04[20];
                            LiveHorizontalGridView liveHorizontalGridView = (LiveHorizontalGridView) c04[30];
                            LiveHorizontalGridView liveHorizontalGridView2 = (LiveHorizontalGridView) c04[29];
                            ScrollView scrollView = (ScrollView) c04[18];
                            TextView textView11 = (TextView) c04[9];
                            TextView textView12 = (TextView) c04[17];
                            TextView textView13 = (TextView) c04[15];
                            TextView textView14 = (TextView) c04[14];
                            TextView textView15 = (TextView) c04[16];
                            TextView textView16 = (TextView) c04[11];
                            TextView textView17 = (TextView) c04[6];
                            ?? sVar = new s(view, textView7, imageButton, appCompatButton5, appCompatButton6, appCompatButton7, textView8, textView9, textView10, imageView5, imageView6, imageView7, imageView8, imageView9, linearLayout, liveHorizontalGridView, liveHorizontalGridView2, scrollView, textView11, textView12, textView13, textView14, textView15, textView16, textView17);
                            sVar.f7500b0 = -1L;
                            ((ConstraintLayout) c04[0]).setTag(null);
                            sVar.e0(view);
                            synchronized (sVar) {
                                sVar.f7500b0 = 1L;
                            }
                            sVar.d0();
                            return sVar;
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_series_details is invalid. Received: "));
                    case 11:
                        if ("layout/fragment_settings_0".equals(tag)) {
                            Object[] c05 = e.c0(view, 12, v.K);
                            AppCompatButton appCompatButton8 = (AppCompatButton) c05[6];
                            AppCompatButton appCompatButton9 = (AppCompatButton) c05[7];
                            RecyclerView recyclerView3 = (RecyclerView) c05[10];
                            TextView textView18 = (TextView) c05[4];
                            TextView textView19 = (TextView) c05[8];
                            TextView textView20 = (TextView) c05[9];
                            ?? uVar = new u(view, appCompatButton8, appCompatButton9, recyclerView3, textView18, textView19, textView20);
                            uVar.J = -1L;
                            ((ConstraintLayout) c05[0]).setTag(null);
                            uVar.e0(view);
                            synchronized (uVar) {
                                uVar.J = 1L;
                            }
                            uVar.d0();
                            return uVar;
                        }
                        throw new IllegalArgumentException(android.support.v4.media.session.a.o(tag, "The tag for fragment_settings is invalid. Received: "));
                }
            }
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.a
    public final e c(View[] viewArr, int i10) {
        if (viewArr.length != 0 && f5306a.get(i10) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }
}
