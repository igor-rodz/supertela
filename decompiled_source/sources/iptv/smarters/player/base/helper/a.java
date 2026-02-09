package iptv.smarters.player.base.helper;

import android.util.Log;
import com.android.billingclient.api.Purchase;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f5340a;

    public /* synthetic */ a(c cVar) {
        this.f5340a = cVar;
    }

    public void a(h4.d dVar) {
        b bVar = (b) this.f5340a.f5348c;
        if (dVar.f4684a == 0) {
            Log.d("BillingManager", "Purchase acknowledged successfully");
            bVar.i();
        } else {
            bVar.q("Failed to acknowledge purchase: " + dVar.f4686c);
        }
    }

    public void b(h4.d dVar, List list) {
        c cVar = this.f5340a;
        cVar.getClass();
        if (dVar.f4684a == 0) {
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    cVar.i((Purchase) it.next());
                }
                return;
            }
            Log.d("BillingManager", "No existing purchases found");
            return;
        }
        Log.e("BillingManager", "Failed to query existing purchases: " + dVar.f4686c);
    }
}
