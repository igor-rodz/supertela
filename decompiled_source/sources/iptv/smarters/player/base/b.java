package iptv.smarters.player.base;

import android.app.Application;
import android.widget.Toast;
import io.realm.u0;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.models.EPGChannel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements ha.g {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5325q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ m f5326r;

    public /* synthetic */ b(m mVar, int i10) {
        this.f5325q = i10;
        this.f5326r = mVar;
    }

    public void a() {
        switch (this.f5325q) {
            case 0:
                this.f5326r.H();
                return;
            case 1:
                this.f5326r.C();
                return;
            case 2:
                m.W(false);
                m mVar = this.f5326r;
                if (!mVar.X) {
                    mVar.A(true);
                    return;
                }
                return;
            default:
                m mVar2 = this.f5326r;
                if (!mVar2.X) {
                    mVar2.A(false);
                    Toast.makeText(mVar2.getApplicationContext(), mVar2.P.getUser_incorrect(), 0).show();
                }
                m.W(false);
                return;
        }
    }

    @Override // ha.g
    public void j(Object obj) {
        char c10;
        List<fa.a> list = (List) obj;
        boolean isEmpty = list.isEmpty();
        m mVar = this.f5326r;
        int i10 = 0;
        if (isEmpty) {
            mVar.A(false);
            Toast.makeText(mVar.getApplicationContext(), mVar.P.getUser_incorrect(), 0).show();
        } else if (!mVar.X) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (fa.a aVar : list) {
                String str = aVar.f4165d;
                String lowerCase = aVar.a().toLowerCase();
                if (str != null && !str.isEmpty()) {
                    if (!str.contains("movie/") && !str.contains("=movie") && !str.contains("==movie") && !str.contains("movies/") && !str.contains("vod/") && !str.contains("video/") && !lowerCase.contains("vod") && !lowerCase.contains("movie")) {
                        if (!str.contains("series/") && !lowerCase.contains("series")) {
                            c10 = 0;
                        } else {
                            c10 = 2;
                        }
                    } else {
                        c10 = 1;
                    }
                } else {
                    c10 = 65535;
                }
                if (c10 != 65535) {
                    if (c10 == 0) {
                        arrayList.add(aVar);
                    } else if (c10 == 1) {
                        arrayList2.add(aVar);
                    } else {
                        arrayList3.add(aVar);
                    }
                }
            }
            ArrayList arrayList4 = MyApp.f5308u;
            ((MyApp) ((Application) mVar.getApplicationContext())).f5314q = arrayList;
            ((MyApp) ((Application) mVar.getApplicationContext())).f5315r = arrayList2;
            ((MyApp) ((Application) mVar.getApplicationContext())).f5316s = arrayList3;
            u0 f7 = mVar.S.I(EPGChannel.class).f();
            List N = mVar.Q.N();
            List O = mVar.Q.O();
            if (!f7.isEmpty() && !m.g0) {
                if (System.currentTimeMillis() / 1000 <= (mVar.Q.h0() * 72000) + mVar.Q.L()) {
                    if (!mVar.X) {
                        mVar.E(new ArrayList(f7));
                    }
                }
            }
            ha.a aVar2 = mVar.f5376a0;
            if (aVar2 != null && !aVar2.f4815f) {
                aVar2.g = true;
                aVar2.cancel(true);
            }
            ha.a aVar3 = new ha.a(mVar, i10);
            mVar.f5376a0 = aVar3;
            aVar3.h = new a(mVar, f7, N, O, 0);
            aVar3.f4816i = new b(mVar, i10);
            aVar3.execute(null, null);
        }
        m.W(false);
    }
}
