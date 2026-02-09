package iptv.smarters.player.base;

import io.realm.a0;
import io.realm.z;
import iptv.smarters.player.models.EPGChannel;
import iptv.smarters.player.models.EpisodeModel;
import iptv.smarters.player.models.MovieModel;
import iptv.smarters.player.models.SeriesModel;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements z, n1.n {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5330q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ List f5331r;

    public /* synthetic */ d(int i10, List list) {
        this.f5330q = i10;
        this.f5331r = list;
    }

    @Override // io.realm.z
    public void a(a0 a0Var) {
        switch (this.f5330q) {
            case 0:
                a0Var.I(EPGChannel.class).f().d();
                a0Var.H(this.f5331r);
                return;
            case 1:
                a0Var.I(MovieModel.class).f().d();
                a0Var.H(this.f5331r);
                return;
            case 2:
                a0Var.I(EpisodeModel.class).f().d();
                a0Var.I(SeriesModel.class).f().d();
                a0Var.H(this.f5331r);
                return;
            case 3:
                a0Var.I(SeriesModel.class).f().d();
                a0Var.B(this.f5331r, new io.realm.l[0]);
                return;
            case 4:
                a0Var.I(SeriesModel.class).f().d();
                a0Var.B(this.f5331r, new io.realm.l[0]);
                return;
            case 5:
                a0Var.I(EPGChannel.class).f().d();
                a0Var.B(this.f5331r, new io.realm.l[0]);
                return;
            default:
                a0Var.I(MovieModel.class).f().d();
                a0Var.B(this.f5331r, new io.realm.l[0]);
                return;
        }
    }

    @Override // n1.n
    public void invoke(Object obj) {
        ((t1.c) obj).getClass();
    }

    public /* synthetic */ d(t1.b bVar, List list) {
        this.f5330q = 7;
        this.f5331r = list;
    }
}
