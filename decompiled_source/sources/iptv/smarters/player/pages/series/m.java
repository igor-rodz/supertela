package iptv.smarters.player.pages.series;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import l.c2;
import l.q1;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class m implements AdapterView.OnItemSelectedListener {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5667q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f5668r;

    public /* synthetic */ m(int i10, Object obj) {
        this.f5667q = i10;
        this.f5668r = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i10, long j8) {
        q1 q1Var;
        int i11 = this.f5667q;
        Object obj = this.f5668r;
        switch (i11) {
            case 0:
                o oVar = (o) obj;
                ArrayList arrayList = o.E0;
                if (((SharedPreferences) oVar.f5317k0.f5361b).getInt("series_order", 1) != i10) {
                    SharedPreferences.Editor edit = ((SharedPreferences) oVar.f5317k0.f5361b).edit();
                    edit.putInt("series_order", i10);
                    edit.apply();
                    oVar.a0(new androidx.activity.d(2, oVar));
                    return;
                }
                return;
            case 1:
                if (i10 != -1 && (q1Var = ((c2) obj).f6647s) != null) {
                    q1Var.setListSelectionHidden(false);
                    return;
                }
                return;
            default:
                ra.r rVar = (ra.r) obj;
                ArrayList arrayList2 = ra.r.E0;
                if (((SharedPreferences) rVar.f5317k0.f5361b).getInt("vod_order", 1) != i10) {
                    SharedPreferences.Editor edit2 = ((SharedPreferences) rVar.f5317k0.f5361b).edit();
                    edit2.putInt("vod_order", i10);
                    edit2.apply();
                    rVar.c0(null);
                    return;
                }
                return;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i10 = this.f5667q;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    private final void c(AdapterView adapterView) {
    }
}
