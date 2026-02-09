package iptv.smarters.player.base;

import io.realm.RealmQuery;
import io.realm.a0;
import io.realm.z;
import iptv.smarters.player.models.EPGChannel;
import iptv.smarters.player.models.SeriesModel;
import java.util.ArrayList;
import org.apache.hc.client5.http.entity.mime.MimeConsts;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements z {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5334q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5335r;

    public /* synthetic */ f(int i10, ArrayList arrayList) {
        this.f5334q = i10;
        this.f5335r = arrayList;
    }

    @Override // io.realm.z
    public final void a(a0 a0Var) {
        switch (this.f5334q) {
            case 0:
                a0Var.I(SeriesModel.class).f().d();
                a0Var.H(this.f5335r);
                return;
            default:
                int i10 = 0;
                while (true) {
                    ArrayList arrayList = this.f5335r;
                    if (i10 < arrayList.size()) {
                        RealmQuery I = a0Var.I(EPGChannel.class);
                        I.e(MimeConsts.FIELD_PARAM_NAME, (String) arrayList.get(i10));
                        ((EPGChannel) I.h()).setFavoriteIndex(i10);
                        i10++;
                    } else {
                        return;
                    }
                }
        }
    }
}
