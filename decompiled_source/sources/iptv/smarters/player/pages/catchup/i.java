package iptv.smarters.player.pages.catchup;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.k0;
import androidx.fragment.app.t;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import ga.e0;
import ga.f0;
import h4.q;
import io.realm.u0;
import iptv.smarters.player.R;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.base.BaseFragment;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.base.r;
import iptv.smarters.player.base.view.LiveVerticalGridView;
import iptv.smarters.player.models.CatchUpEpg;
import iptv.smarters.player.models.CatchupModel;
import iptv.smarters.player.models.CategoryModel;
import iptv.smarters.player.models.EPGChannel;
import iptv.smarters.player.models.WordModels;
import iptv.smarters.player.pages.MainActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import na.i0;
import y3.v0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class i extends BaseFragment {
    public ga.j C0;
    public e0 D0;
    public MainActivity E0;
    public Handler G0;
    public androidx.activity.i H0;

    /* renamed from: o0, reason: collision with root package name */
    public la.a f5492o0;

    /* renamed from: p0, reason: collision with root package name */
    public ArrayList f5493p0;

    /* renamed from: q0, reason: collision with root package name */
    public u0 f5494q0;

    /* renamed from: r0, reason: collision with root package name */
    public List f5495r0;

    /* renamed from: s0, reason: collision with root package name */
    public List f5496s0;

    /* renamed from: t0, reason: collision with root package name */
    public ArrayList f5497t0;
    public f0 u0;

    /* renamed from: v0, reason: collision with root package name */
    public ga.j f5498v0;

    /* renamed from: n0, reason: collision with root package name */
    public final int[] f5491n0 = {-1, -1, -1, -1};
    public int w0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public int f5499x0 = 0;

    /* renamed from: y0, reason: collision with root package name */
    public final SimpleDateFormat f5500y0 = new SimpleDateFormat("MMM d, yyyy");

    /* renamed from: z0, reason: collision with root package name */
    public final SimpleDateFormat f5501z0 = new SimpleDateFormat("EEEE");
    public int A0 = -1;
    public int B0 = -1;
    public int F0 = -1;

    @Override // androidx.fragment.app.t
    public final void B() {
        androidx.activity.i iVar;
        this.S = true;
        Handler handler = this.G0;
        if (handler != null && (iVar = this.H0) != null) {
            handler.removeCallbacks(iVar);
        }
    }

    @Override // androidx.fragment.app.t
    public final void C() {
        this.S = true;
        T();
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final boolean R(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            switch (keyEvent.getKeyCode()) {
                case 19:
                    int i10 = this.F0;
                    if (i10 == 2) {
                        if (this.B0 < 3) {
                            this.f5492o0.F.requestFocus();
                            this.f5492o0.F.setSelectedPosition(this.A0);
                            return true;
                        }
                        return false;
                    }
                    if (i10 == 3) {
                        return true;
                    }
                    return false;
                case 20:
                    if (this.F0 == 3) {
                        this.f5492o0.G.requestFocus();
                        this.f5492o0.G.setSelectedPosition(this.B0);
                        return true;
                    }
                    return false;
                case 21:
                    int i11 = this.F0;
                    if (i11 == 1) {
                        this.f5492o0.D.requestFocus();
                        this.f5492o0.D.setSelectedPosition(this.w0);
                        return true;
                    }
                    if ((i11 == 2 && this.B0 % 3 == 0) || (i11 == 3 && this.A0 == 0)) {
                        this.f5492o0.E.requestFocus();
                        this.f5492o0.E.setSelectedPosition(this.f5499x0);
                        return true;
                    }
                    return false;
                case 22:
                    int i12 = this.F0;
                    if (i12 == 0) {
                        this.f5492o0.E.requestFocus();
                        this.f5492o0.E.setSelectedPosition(this.f5499x0);
                        return true;
                    }
                    if (i12 == 1) {
                        this.f5492o0.F.requestFocus();
                        this.f5492o0.F.setSelectedPosition(this.A0);
                        return true;
                    }
                    return false;
                default:
                    return false;
            }
        }
        return false;
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final void S() {
        ArrayList arrayList = MyApp.f5310w;
        this.f5493p0 = arrayList;
        f0 f0Var = this.u0;
        f0Var.f4442e = arrayList;
        f0Var.d();
        int i10 = this.w0;
        int i11 = MyApp.f5313z;
        if (i10 > i11 - 1 && i10 < this.f5317k0.R().size() + i11) {
            if (!this.f5317k0.R().isEmpty()) {
                u0 f7 = z.E0(j()).f(MediaItem.DEFAULT_MEDIA_ID, this.f5317k0.S((String) this.f5317k0.R().get(this.w0 - i11)));
                this.f5494q0 = f7;
                f7.b(new b(this, 2));
                return;
            }
            return;
        }
        c0(new c(this, 5));
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final boolean T() {
        int i10;
        LiveVerticalGridView liveVerticalGridView;
        int i11 = this.F0;
        if (i11 != -1 && (i10 = this.f5491n0[i11]) != -1) {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        liveVerticalGridView = null;
                    } else {
                        liveVerticalGridView = this.f5492o0.G;
                    }
                } else {
                    liveVerticalGridView = this.f5492o0.E;
                }
            } else {
                liveVerticalGridView = this.f5492o0.D;
            }
            if (liveVerticalGridView != null && liveVerticalGridView.getLayoutManager() != null) {
                liveVerticalGridView.getLayoutManager().F0(i10);
                v0 F = liveVerticalGridView.F(i10);
                if (F != null) {
                    F.f13218a.requestFocus();
                    return true;
                }
                StringBuilder u10 = android.support.v4.media.session.a.u("ViewHolder for position ", i10, " not found in GridView ");
                u10.append(this.F0);
                Log.d("FocusState", u10.toString());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // iptv.smarters.player.base.BaseFragment
    public final void U() {
        WordModels j8 = iptv.smarters.player.base.helper.d.j(j());
        this.f5318l0 = j8;
        this.f5492o0.J.setText(j8.getCatch_up());
    }

    public final void V() {
        if (!this.f5494q0.isEmpty()) {
            if (this.f5499x0 > this.f5494q0.size() - 1) {
                this.f5499x0 = 0;
            }
        } else {
            this.f5499x0 = -1;
        }
        this.f5498v0.l(this.f5499x0, this.f5494q0);
        if (!this.f5494q0.isEmpty()) {
            if (r.d(this.f5317k0, ((EPGChannel) this.f5494q0.get(this.f5499x0)).getCategory_id(), ((EPGChannel) this.f5494q0.get(this.f5499x0)).getCategory_name())) {
                this.f5499x0 = 0;
            }
            if (((EPGChannel) this.f5494q0.get(this.f5499x0)).is_locked()) {
                Y((EPGChannel) this.f5494q0.get(this.f5499x0), this.f5499x0, 3);
            } else {
                X();
                this.f5492o0.E.requestFocus();
                this.f5492o0.E.setSelectedPosition(this.f5499x0);
                this.f5492o0.E.e0(this.f5499x0);
            }
        } else {
            this.w0 = 2;
            this.f5499x0 = 0;
            c0(new c(this, 4));
            if (r.d(this.f5317k0, ((EPGChannel) this.f5494q0.get(this.f5499x0)).getCategory_id(), ((EPGChannel) this.f5494q0.get(this.f5499x0)).getCategory_name())) {
                this.f5492o0.D.requestFocus();
            } else {
                X();
                this.f5492o0.E.requestFocus();
                this.f5492o0.E.setSelectedPosition(this.f5499x0);
                this.f5492o0.E.e0(this.f5499x0);
            }
        }
        int i10 = this.w0;
        int[] iArr = this.f5491n0;
        iArr[0] = i10;
        iArr[1] = this.f5499x0;
        this.F0 = 1;
        X();
        this.G0 = new Handler(Looper.getMainLooper());
        this.H0 = new androidx.activity.i(13, this);
    }

    public final void W(List list) {
        SimpleDateFormat simpleDateFormat;
        this.f5497t0 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        String str = null;
        String str2 = null;
        int i10 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            simpleDateFormat = this.f5500y0;
            if (!hasNext) {
                break;
            }
            CatchUpEpg catchUpEpg = (CatchUpEpg) it.next();
            i10++;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(catchUpEpg.getStart_timestamp() * 1000);
            String format = simpleDateFormat.format(calendar.getTime());
            SimpleDateFormat simpleDateFormat2 = this.f5501z0;
            if (str == null) {
                str2 = simpleDateFormat2.format(calendar.getTime());
                arrayList = new ArrayList();
                str = format;
            }
            if (!format.equals(str)) {
                CatchupModel catchupModel = new CatchupModel();
                catchupModel.setName(str);
                catchupModel.setDayofweek(str2);
                catchupModel.setEpgEvents(arrayList);
                this.f5497t0.add(catchupModel);
                str2 = simpleDateFormat2.format(calendar.getTime());
                arrayList = new ArrayList();
                str = format;
            }
            arrayList.add(catchUpEpg);
            if (i10 == list.size()) {
                CatchupModel catchupModel2 = new CatchupModel();
                catchupModel2.setName(str);
                String format2 = simpleDateFormat2.format(calendar.getTime());
                catchupModel2.setDayofweek(format2);
                catchupModel2.setEpgEvents(arrayList);
                this.f5497t0.add(catchupModel2);
                str2 = format2;
            }
        }
        this.f5492o0.Q.showPrevious();
        if (!this.f5497t0.isEmpty()) {
            ArrayList arrayList2 = this.f5497t0;
            int i11 = 0;
            while (true) {
                if (i11 < arrayList2.size()) {
                    if (simpleDateFormat.format(new Date()).equalsIgnoreCase(((CatchupModel) arrayList2.get(i11)).getName())) {
                        break;
                    } else {
                        i11++;
                    }
                } else {
                    i11 = 0;
                    break;
                }
            }
            this.A0 = i11;
            ga.j jVar = this.C0;
            jVar.g = this.f5497t0;
            jVar.f4469e = i11;
            jVar.d();
            this.f5496s0 = ((CatchupModel) this.f5497t0.get(this.A0)).getEpgEvents();
            int i12 = -1;
            for (int i13 = 0; i13 < this.f5496s0.size(); i13++) {
                if (((CatchUpEpg) this.f5496s0.get(i13)).getNow_playing() == 1) {
                    i12 = i13;
                }
            }
            if (i12 == -1) {
                this.B0 = 0;
            } else {
                this.B0 = i12;
            }
            this.D0.k(this.f5496s0);
            this.f5492o0.G.setSelectedPosition(this.B0);
            e0 e0Var = this.D0;
            int i14 = this.B0;
            e0Var.getClass();
            e0Var.e(i14);
            e0 e0Var2 = this.D0;
            e0Var2.g = i12;
            e0Var2.e(i12);
            b0();
            this.f5492o0.F.requestFocus();
            this.f5492o0.F.setSelectedPosition(this.A0);
            return;
        }
        Toast.makeText(j(), this.f5318l0.getNo_epg_avaliable(), 0).show();
        ga.j jVar2 = this.C0;
        jVar2.g = this.f5497t0;
        jVar2.f4469e = -1;
        jVar2.d();
        ArrayList arrayList3 = new ArrayList();
        this.f5496s0 = arrayList3;
        this.D0.k(arrayList3);
        b0();
    }

    public final void X() {
        this.f5492o0.Q.showNext();
        try {
            ia.b.a(this.f5317k0.b0()).d(this.f5317k0.j0(), this.f5317k0.U(), ((EPGChannel) this.f5494q0.get(this.f5499x0)).getStream_id()).enqueue(new ha.d(8, this));
        } catch (Exception unused) {
            ArrayList arrayList = new ArrayList();
            this.f5495r0 = arrayList;
            W(arrayList);
        }
    }

    public final void Y(EPGChannel ePGChannel, int i10, int i11) {
        k0 i12 = i();
        androidx.fragment.app.a k6 = android.support.v4.media.session.a.k(i12, i12);
        t B = i12.B("fragment_channel_lock");
        if (B != null) {
            android.support.v4.media.session.a.x(k6, B, null, false);
            return;
        }
        i0 U = i0.U(this.f5317k0.T());
        U.B0 = new f3.d(this, i11, i10, ePGChannel, 1);
        U.T(i12, "fragment_channel_lock");
    }

    public final void Z(int i10) {
        f.f fVar = new f.f(j());
        fVar.setTitle(this.f5318l0.getInstall_external_player());
        String want_external_player = this.f5318l0.getWant_external_player();
        f.b bVar = fVar.f3861a;
        bVar.f3782f = want_external_player;
        bVar.f3785k = false;
        String ok = this.f5318l0.getOk();
        d dVar = new d(this, i10, 0);
        bVar.g = ok;
        bVar.h = dVar;
        String cancel = this.f5318l0.getCancel();
        e eVar = new e(0);
        bVar.f3783i = cancel;
        bVar.f3784j = eVar;
        fVar.create().show();
    }

    public final void a0(int i10) {
        k0 i11 = i();
        androidx.fragment.app.a k6 = android.support.v4.media.session.a.k(i11, i11);
        t B = i11.B("fragment_lock");
        if (B != null) {
            android.support.v4.media.session.a.x(k6, B, null, false);
            return;
        }
        i0 U = i0.U(this.f5317k0.T());
        U.B0 = new q(i10, 8, this);
        U.T(i11, "fragment_lock");
    }

    public final void b0() {
        Handler handler;
        androidx.activity.i iVar;
        if (j() != null) {
            if (!this.f5496s0.isEmpty()) {
                int size = this.f5496s0.size();
                int i10 = this.B0;
                if (size > i10) {
                    CatchUpEpg catchUpEpg = (CatchUpEpg) this.f5496s0.get(i10);
                    this.f5492o0.N.setText(ja.c.i(catchUpEpg.getTitle()));
                    this.f5492o0.P.setText(ja.c.d(catchUpEpg.getStart_timestamp() * 1000, j()));
                    this.f5492o0.M.setText(ja.c.d(catchUpEpg.getStop_timestamp() * 1000, j()));
                    this.f5492o0.C.setVisibility(0);
                    this.f5492o0.I.setText(catchUpEpg.getReadableDuration());
                    this.f5492o0.L.setText(ja.c.i(catchUpEpg.getDescription()));
                    this.f5492o0.O.setVisibility(0);
                    this.f5492o0.K.setText(((EPGChannel) this.f5494q0.get(this.f5499x0)).getName());
                    handler = this.G0;
                    if (handler == null && (iVar = this.H0) != null) {
                        handler.removeCallbacks(iVar);
                        this.G0.post(this.H0);
                        return;
                    }
                }
            }
            this.f5492o0.N.setText(MediaItem.DEFAULT_MEDIA_ID);
            this.f5492o0.P.setText(MediaItem.DEFAULT_MEDIA_ID);
            this.f5492o0.M.setText(MediaItem.DEFAULT_MEDIA_ID);
            this.f5492o0.C.setVisibility(8);
            this.f5492o0.I.setText(MediaItem.DEFAULT_MEDIA_ID);
            this.f5492o0.L.setText(this.f5318l0.getNo_epg_avaliable());
            this.f5492o0.O.setVisibility(8);
            this.f5492o0.K.setText(((EPGChannel) this.f5494q0.get(this.f5499x0)).getName());
            handler = this.G0;
            if (handler == null) {
            }
        }
    }

    public final void c0(jb.a aVar) {
        u0 k6 = z.E0(j()).k((CategoryModel) this.f5493p0.get(this.w0), MediaItem.DEFAULT_MEDIA_ID, this.f5317k0.E(), this.f5317k0.P(), true);
        this.f5494q0 = k6;
        k6.b(new h(aVar, 0));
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
    @Override // androidx.fragment.app.t
    public final View w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        la.a aVar = this.f5492o0;
        if (aVar != null) {
            return aVar.f580u;
        }
        int i10 = la.a.R;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.b.f574a;
        boolean z9 = false;
        Object[] objArr = 0;
        this.f5492o0 = (la.a) androidx.databinding.e.a0(layoutInflater, R.layout.fragment_catch_up, viewGroup, false, null);
        int i11 = 3;
        final int i12 = 1;
        if (iptv.smarters.player.base.helper.d.m(j())) {
            this.f5492o0.D.setNumColumns(1);
            this.f5492o0.D.setLoop(false);
            this.f5492o0.D.setPreserveFocusAfterLayout(true);
            this.f5492o0.E.setNumColumns(1);
            this.f5492o0.E.setLoop(false);
            this.f5492o0.E.setPreserveFocusAfterLayout(true);
            this.f5492o0.F.setNumRows(1);
            this.f5492o0.F.setLoop(false);
            this.f5492o0.F.setPreserveFocusAfterLayout(true);
            this.f5492o0.G.setNumColumns(3);
            this.f5492o0.G.setLoop(false);
            this.f5492o0.G.setPreserveFocusAfterLayout(true);
        } else {
            this.f5492o0.D.setLayoutManager(new LinearLayoutManager(1));
            this.f5492o0.E.setLayoutManager(new LinearLayoutManager(1));
            this.f5492o0.F.setLayoutManager(new LinearLayoutManager(0));
            this.f5492o0.G.setLayoutManager(new GridLayoutManager(3, 0));
        }
        U();
        ArrayList arrayList = MyApp.f5310w;
        this.f5493p0 = arrayList;
        if (arrayList.isEmpty()) {
            Toast.makeText(j(), "No Catch up categories", 0).show();
            return this.f5492o0.f580u;
        }
        Context j8 = j();
        ArrayList arrayList2 = this.f5493p0;
        boolean E = this.f5317k0.E();
        int i13 = this.w0;
        final Object[] objArr2 = objArr == true ? 1 : 0;
        f0 f0Var = new f0(j8, arrayList2, E, i13, new jb.q(this) { // from class: iptv.smarters.player.pages.catchup.a

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ i f5475r;

            {
                this.f5475r = this;
            }

            @Override // jb.q
            public final Object c(Object obj, Object obj2, Object obj3) {
                switch (objArr2) {
                    case 0:
                        CategoryModel categoryModel = (CategoryModel) obj;
                        Integer num = (Integer) obj2;
                        boolean booleanValue = ((Boolean) obj3).booleanValue();
                        i iVar = this.f5475r;
                        if (booleanValue) {
                            if (iVar.w0 != num.intValue()) {
                                if (!r.f5404q.contains(categoryModel.getId()) && !categoryModel.getId().equalsIgnoreCase("lock_id")) {
                                    int intValue = num.intValue();
                                    iVar.w0 = intValue;
                                    int i14 = MyApp.f5313z;
                                    if (intValue > i14 - 1 && intValue < iVar.f5317k0.R().size() + i14) {
                                        if (!iVar.f5317k0.R().isEmpty()) {
                                            u0 f7 = z.E0(iVar.j()).f(MediaItem.DEFAULT_MEDIA_ID, iVar.f5317k0.S((String) iVar.f5317k0.R().get(iVar.w0 - i14)));
                                            iVar.f5494q0 = f7;
                                            f7.b(new b(iVar, 0));
                                            return null;
                                        }
                                        return null;
                                    }
                                    iVar.c0(new c(iVar, 0));
                                    return null;
                                }
                                if (categoryModel.getId().equalsIgnoreCase("lock_id")) {
                                    if (!iVar.f5317k0.O().isEmpty()) {
                                        iVar.a0(num.intValue());
                                        return null;
                                    }
                                    iVar.w0 = num.intValue();
                                    Toast.makeText(iVar.j(), iVar.f5318l0.getStr_no_lock_channels(), 0).show();
                                    return null;
                                }
                                iVar.a0(num.intValue());
                                return null;
                            }
                            return null;
                        }
                        iVar.f5491n0[0] = num.intValue();
                        iVar.F0 = 0;
                        iVar.E0.A0 = true;
                        return null;
                    case 1:
                        CatchupModel catchupModel = (CatchupModel) obj;
                        Integer num2 = (Integer) obj2;
                        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                        i iVar2 = this.f5475r;
                        if (booleanValue2) {
                            iVar2.f5496s0 = catchupModel.getEpgEvents();
                            int i15 = -1;
                            for (int i16 = 0; i16 < iVar2.f5496s0.size(); i16++) {
                                if (((CatchUpEpg) iVar2.f5496s0.get(i16)).getNow_playing() == 1) {
                                    i15 = i16;
                                }
                            }
                            if (i15 == -1) {
                                iVar2.B0 = 0;
                            } else {
                                iVar2.B0 = i15;
                            }
                            iVar2.D0.k(iVar2.f5496s0);
                            iVar2.f5492o0.G.setSelectedPosition(iVar2.B0);
                            e0 e0Var = iVar2.D0;
                            int i17 = iVar2.B0;
                            e0Var.getClass();
                            e0Var.e(i17);
                            e0 e0Var2 = iVar2.D0;
                            e0Var2.g = i15;
                            e0Var2.e(i15);
                        } else {
                            iVar2.f5491n0[3] = num2.intValue();
                            iVar2.F0 = 3;
                            iVar2.E0.A0 = false;
                        }
                        iVar2.A0 = num2.intValue();
                        return null;
                    default:
                        CatchUpEpg catchUpEpg = (CatchUpEpg) obj;
                        Integer num3 = (Integer) obj2;
                        boolean booleanValue3 = ((Boolean) obj3).booleanValue();
                        i iVar3 = this.f5475r;
                        if (booleanValue3) {
                            if (catchUpEpg.getHas_archive() == 1) {
                                int intValue2 = num3.intValue();
                                int B = iVar3.f5317k0.B();
                                String url = ((CatchUpEpg) iVar3.f5496s0.get(intValue2)).getUrl(iVar3.f5317k0.b0(), iVar3.f5317k0.j0(), iVar3.f5317k0.U(), ((EPGChannel) iVar3.f5494q0.get(iVar3.f5499x0)).getStream_id());
                                if (B == 0) {
                                    Intent intent = new Intent(iVar3.j(), (Class<?>) CatchUpPlayerActivity.class);
                                    intent.putExtra("position", intValue2);
                                    intent.putExtra("stream_id", ((EPGChannel) iVar3.f5494q0.get(iVar3.f5499x0)).getStream_id());
                                    intent.putExtra("epg_model", new com.google.gson.j().g(iVar3.f5496s0));
                                    iVar3.P(intent);
                                    return null;
                                }
                                if (B == 1) {
                                    if (ja.c.w(iVar3.j()) != null) {
                                        String name = ((EPGChannel) iVar3.f5494q0.get(iVar3.f5499x0)).getName();
                                        try {
                                            Uri parse = Uri.parse(url);
                                            Intent intent2 = new Intent("android.intent.action.VIEW");
                                            intent2.setPackage("org.videolan.vlc");
                                            intent2.setDataAndTypeAndNormalize(parse, "video/*");
                                            intent2.putExtra("title", name);
                                            intent2.setFlags(268435456);
                                            iVar3.P(intent2);
                                            return null;
                                        } catch (ActivityNotFoundException | Exception unused) {
                                            return null;
                                        }
                                    }
                                    iVar3.Z(1);
                                    return null;
                                }
                                if (B == 2) {
                                    h8.c o10 = ja.c.o(iVar3.j());
                                    if (o10 != null) {
                                        String str = o10.f4802b;
                                        String str2 = o10.f4803c;
                                        Uri parse2 = Uri.parse(url);
                                        Intent intent3 = new Intent("android.intent.action.VIEW");
                                        intent3.setPackage(str);
                                        intent3.setClassName(str, str2);
                                        intent3.setDataAndType(parse2, MimeTypes.APPLICATION_M3U8);
                                        iVar3.P(intent3);
                                        return null;
                                    }
                                    iVar3.Z(2);
                                    return null;
                                }
                                return null;
                            }
                            Toast.makeText(iVar3.j(), "This program can not be play", 0).show();
                            return null;
                        }
                        iVar3.B0 = num3.intValue();
                        iVar3.f5491n0[2] = num3.intValue();
                        iVar3.F0 = 2;
                        iVar3.E0.A0 = false;
                        iVar3.b0();
                        return null;
                }
            }
        });
        this.u0 = f0Var;
        this.f5492o0.D.setAdapter(f0Var);
        this.f5492o0.D.setSelectedPosition(this.w0);
        int i14 = this.w0;
        int i15 = MyApp.f5313z;
        if (i14 > i15 - 1 && i14 < this.f5317k0.R().size() + i15) {
            if (!this.f5317k0.R().isEmpty()) {
                u0 f7 = z.E0(j()).f(MediaItem.DEFAULT_MEDIA_ID, this.f5317k0.S((String) this.f5317k0.R().get(this.w0 - i15)));
                this.f5494q0 = f7;
                f7.b(new b(this, i12));
            }
        } else {
            c0(new c(this, i11));
        }
        this.f5499x0 = this.f5317k0.x();
        ga.j jVar = new ga.j(j(), this.f5494q0, this.f5499x0, new g(0, this));
        this.f5498v0 = jVar;
        this.f5492o0.E.setAdapter(jVar);
        ga.j jVar2 = new ga.j(j(), new ArrayList(), new jb.q(this) { // from class: iptv.smarters.player.pages.catchup.a

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ i f5475r;

            {
                this.f5475r = this;
            }

            @Override // jb.q
            public final Object c(Object obj, Object obj2, Object obj3) {
                switch (i12) {
                    case 0:
                        CategoryModel categoryModel = (CategoryModel) obj;
                        Integer num = (Integer) obj2;
                        boolean booleanValue = ((Boolean) obj3).booleanValue();
                        i iVar = this.f5475r;
                        if (booleanValue) {
                            if (iVar.w0 != num.intValue()) {
                                if (!r.f5404q.contains(categoryModel.getId()) && !categoryModel.getId().equalsIgnoreCase("lock_id")) {
                                    int intValue = num.intValue();
                                    iVar.w0 = intValue;
                                    int i142 = MyApp.f5313z;
                                    if (intValue > i142 - 1 && intValue < iVar.f5317k0.R().size() + i142) {
                                        if (!iVar.f5317k0.R().isEmpty()) {
                                            u0 f72 = z.E0(iVar.j()).f(MediaItem.DEFAULT_MEDIA_ID, iVar.f5317k0.S((String) iVar.f5317k0.R().get(iVar.w0 - i142)));
                                            iVar.f5494q0 = f72;
                                            f72.b(new b(iVar, 0));
                                            return null;
                                        }
                                        return null;
                                    }
                                    iVar.c0(new c(iVar, 0));
                                    return null;
                                }
                                if (categoryModel.getId().equalsIgnoreCase("lock_id")) {
                                    if (!iVar.f5317k0.O().isEmpty()) {
                                        iVar.a0(num.intValue());
                                        return null;
                                    }
                                    iVar.w0 = num.intValue();
                                    Toast.makeText(iVar.j(), iVar.f5318l0.getStr_no_lock_channels(), 0).show();
                                    return null;
                                }
                                iVar.a0(num.intValue());
                                return null;
                            }
                            return null;
                        }
                        iVar.f5491n0[0] = num.intValue();
                        iVar.F0 = 0;
                        iVar.E0.A0 = true;
                        return null;
                    case 1:
                        CatchupModel catchupModel = (CatchupModel) obj;
                        Integer num2 = (Integer) obj2;
                        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                        i iVar2 = this.f5475r;
                        if (booleanValue2) {
                            iVar2.f5496s0 = catchupModel.getEpgEvents();
                            int i152 = -1;
                            for (int i16 = 0; i16 < iVar2.f5496s0.size(); i16++) {
                                if (((CatchUpEpg) iVar2.f5496s0.get(i16)).getNow_playing() == 1) {
                                    i152 = i16;
                                }
                            }
                            if (i152 == -1) {
                                iVar2.B0 = 0;
                            } else {
                                iVar2.B0 = i152;
                            }
                            iVar2.D0.k(iVar2.f5496s0);
                            iVar2.f5492o0.G.setSelectedPosition(iVar2.B0);
                            e0 e0Var = iVar2.D0;
                            int i17 = iVar2.B0;
                            e0Var.getClass();
                            e0Var.e(i17);
                            e0 e0Var2 = iVar2.D0;
                            e0Var2.g = i152;
                            e0Var2.e(i152);
                        } else {
                            iVar2.f5491n0[3] = num2.intValue();
                            iVar2.F0 = 3;
                            iVar2.E0.A0 = false;
                        }
                        iVar2.A0 = num2.intValue();
                        return null;
                    default:
                        CatchUpEpg catchUpEpg = (CatchUpEpg) obj;
                        Integer num3 = (Integer) obj2;
                        boolean booleanValue3 = ((Boolean) obj3).booleanValue();
                        i iVar3 = this.f5475r;
                        if (booleanValue3) {
                            if (catchUpEpg.getHas_archive() == 1) {
                                int intValue2 = num3.intValue();
                                int B = iVar3.f5317k0.B();
                                String url = ((CatchUpEpg) iVar3.f5496s0.get(intValue2)).getUrl(iVar3.f5317k0.b0(), iVar3.f5317k0.j0(), iVar3.f5317k0.U(), ((EPGChannel) iVar3.f5494q0.get(iVar3.f5499x0)).getStream_id());
                                if (B == 0) {
                                    Intent intent = new Intent(iVar3.j(), (Class<?>) CatchUpPlayerActivity.class);
                                    intent.putExtra("position", intValue2);
                                    intent.putExtra("stream_id", ((EPGChannel) iVar3.f5494q0.get(iVar3.f5499x0)).getStream_id());
                                    intent.putExtra("epg_model", new com.google.gson.j().g(iVar3.f5496s0));
                                    iVar3.P(intent);
                                    return null;
                                }
                                if (B == 1) {
                                    if (ja.c.w(iVar3.j()) != null) {
                                        String name = ((EPGChannel) iVar3.f5494q0.get(iVar3.f5499x0)).getName();
                                        try {
                                            Uri parse = Uri.parse(url);
                                            Intent intent2 = new Intent("android.intent.action.VIEW");
                                            intent2.setPackage("org.videolan.vlc");
                                            intent2.setDataAndTypeAndNormalize(parse, "video/*");
                                            intent2.putExtra("title", name);
                                            intent2.setFlags(268435456);
                                            iVar3.P(intent2);
                                            return null;
                                        } catch (ActivityNotFoundException | Exception unused) {
                                            return null;
                                        }
                                    }
                                    iVar3.Z(1);
                                    return null;
                                }
                                if (B == 2) {
                                    h8.c o10 = ja.c.o(iVar3.j());
                                    if (o10 != null) {
                                        String str = o10.f4802b;
                                        String str2 = o10.f4803c;
                                        Uri parse2 = Uri.parse(url);
                                        Intent intent3 = new Intent("android.intent.action.VIEW");
                                        intent3.setPackage(str);
                                        intent3.setClassName(str, str2);
                                        intent3.setDataAndType(parse2, MimeTypes.APPLICATION_M3U8);
                                        iVar3.P(intent3);
                                        return null;
                                    }
                                    iVar3.Z(2);
                                    return null;
                                }
                                return null;
                            }
                            Toast.makeText(iVar3.j(), "This program can not be play", 0).show();
                            return null;
                        }
                        iVar3.B0 = num3.intValue();
                        iVar3.f5491n0[2] = num3.intValue();
                        iVar3.F0 = 2;
                        iVar3.E0.A0 = false;
                        iVar3.b0();
                        return null;
                }
            }
        });
        this.C0 = jVar2;
        this.f5492o0.F.setAdapter(jVar2);
        Context j10 = j();
        if (((SharedPreferences) this.f5317k0.f5361b).getInt("time_format", 0) == 0) {
            z9 = true;
        }
        final int i16 = 2;
        e0 e0Var = new e0(j10, z9, new ArrayList(), new jb.q(this) { // from class: iptv.smarters.player.pages.catchup.a

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ i f5475r;

            {
                this.f5475r = this;
            }

            @Override // jb.q
            public final Object c(Object obj, Object obj2, Object obj3) {
                switch (i16) {
                    case 0:
                        CategoryModel categoryModel = (CategoryModel) obj;
                        Integer num = (Integer) obj2;
                        boolean booleanValue = ((Boolean) obj3).booleanValue();
                        i iVar = this.f5475r;
                        if (booleanValue) {
                            if (iVar.w0 != num.intValue()) {
                                if (!r.f5404q.contains(categoryModel.getId()) && !categoryModel.getId().equalsIgnoreCase("lock_id")) {
                                    int intValue = num.intValue();
                                    iVar.w0 = intValue;
                                    int i142 = MyApp.f5313z;
                                    if (intValue > i142 - 1 && intValue < iVar.f5317k0.R().size() + i142) {
                                        if (!iVar.f5317k0.R().isEmpty()) {
                                            u0 f72 = z.E0(iVar.j()).f(MediaItem.DEFAULT_MEDIA_ID, iVar.f5317k0.S((String) iVar.f5317k0.R().get(iVar.w0 - i142)));
                                            iVar.f5494q0 = f72;
                                            f72.b(new b(iVar, 0));
                                            return null;
                                        }
                                        return null;
                                    }
                                    iVar.c0(new c(iVar, 0));
                                    return null;
                                }
                                if (categoryModel.getId().equalsIgnoreCase("lock_id")) {
                                    if (!iVar.f5317k0.O().isEmpty()) {
                                        iVar.a0(num.intValue());
                                        return null;
                                    }
                                    iVar.w0 = num.intValue();
                                    Toast.makeText(iVar.j(), iVar.f5318l0.getStr_no_lock_channels(), 0).show();
                                    return null;
                                }
                                iVar.a0(num.intValue());
                                return null;
                            }
                            return null;
                        }
                        iVar.f5491n0[0] = num.intValue();
                        iVar.F0 = 0;
                        iVar.E0.A0 = true;
                        return null;
                    case 1:
                        CatchupModel catchupModel = (CatchupModel) obj;
                        Integer num2 = (Integer) obj2;
                        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                        i iVar2 = this.f5475r;
                        if (booleanValue2) {
                            iVar2.f5496s0 = catchupModel.getEpgEvents();
                            int i152 = -1;
                            for (int i162 = 0; i162 < iVar2.f5496s0.size(); i162++) {
                                if (((CatchUpEpg) iVar2.f5496s0.get(i162)).getNow_playing() == 1) {
                                    i152 = i162;
                                }
                            }
                            if (i152 == -1) {
                                iVar2.B0 = 0;
                            } else {
                                iVar2.B0 = i152;
                            }
                            iVar2.D0.k(iVar2.f5496s0);
                            iVar2.f5492o0.G.setSelectedPosition(iVar2.B0);
                            e0 e0Var2 = iVar2.D0;
                            int i17 = iVar2.B0;
                            e0Var2.getClass();
                            e0Var2.e(i17);
                            e0 e0Var22 = iVar2.D0;
                            e0Var22.g = i152;
                            e0Var22.e(i152);
                        } else {
                            iVar2.f5491n0[3] = num2.intValue();
                            iVar2.F0 = 3;
                            iVar2.E0.A0 = false;
                        }
                        iVar2.A0 = num2.intValue();
                        return null;
                    default:
                        CatchUpEpg catchUpEpg = (CatchUpEpg) obj;
                        Integer num3 = (Integer) obj2;
                        boolean booleanValue3 = ((Boolean) obj3).booleanValue();
                        i iVar3 = this.f5475r;
                        if (booleanValue3) {
                            if (catchUpEpg.getHas_archive() == 1) {
                                int intValue2 = num3.intValue();
                                int B = iVar3.f5317k0.B();
                                String url = ((CatchUpEpg) iVar3.f5496s0.get(intValue2)).getUrl(iVar3.f5317k0.b0(), iVar3.f5317k0.j0(), iVar3.f5317k0.U(), ((EPGChannel) iVar3.f5494q0.get(iVar3.f5499x0)).getStream_id());
                                if (B == 0) {
                                    Intent intent = new Intent(iVar3.j(), (Class<?>) CatchUpPlayerActivity.class);
                                    intent.putExtra("position", intValue2);
                                    intent.putExtra("stream_id", ((EPGChannel) iVar3.f5494q0.get(iVar3.f5499x0)).getStream_id());
                                    intent.putExtra("epg_model", new com.google.gson.j().g(iVar3.f5496s0));
                                    iVar3.P(intent);
                                    return null;
                                }
                                if (B == 1) {
                                    if (ja.c.w(iVar3.j()) != null) {
                                        String name = ((EPGChannel) iVar3.f5494q0.get(iVar3.f5499x0)).getName();
                                        try {
                                            Uri parse = Uri.parse(url);
                                            Intent intent2 = new Intent("android.intent.action.VIEW");
                                            intent2.setPackage("org.videolan.vlc");
                                            intent2.setDataAndTypeAndNormalize(parse, "video/*");
                                            intent2.putExtra("title", name);
                                            intent2.setFlags(268435456);
                                            iVar3.P(intent2);
                                            return null;
                                        } catch (ActivityNotFoundException | Exception unused) {
                                            return null;
                                        }
                                    }
                                    iVar3.Z(1);
                                    return null;
                                }
                                if (B == 2) {
                                    h8.c o10 = ja.c.o(iVar3.j());
                                    if (o10 != null) {
                                        String str = o10.f4802b;
                                        String str2 = o10.f4803c;
                                        Uri parse2 = Uri.parse(url);
                                        Intent intent3 = new Intent("android.intent.action.VIEW");
                                        intent3.setPackage(str);
                                        intent3.setClassName(str, str2);
                                        intent3.setDataAndType(parse2, MimeTypes.APPLICATION_M3U8);
                                        iVar3.P(intent3);
                                        return null;
                                    }
                                    iVar3.Z(2);
                                    return null;
                                }
                                return null;
                            }
                            Toast.makeText(iVar3.j(), "This program can not be play", 0).show();
                            return null;
                        }
                        iVar3.B0 = num3.intValue();
                        iVar3.f5491n0[2] = num3.intValue();
                        iVar3.F0 = 2;
                        iVar3.E0.A0 = false;
                        iVar3.b0();
                        return null;
                }
            }
        });
        this.D0 = e0Var;
        this.f5492o0.G.setAdapter(e0Var);
        return this.f5492o0.f580u;
    }
}
