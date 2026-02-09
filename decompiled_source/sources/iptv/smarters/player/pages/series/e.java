package iptv.smarters.player.pages.series;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.ScrollView;
import androidx.media3.common.C;
import androidx.media3.exoplayer.Renderer;
import java.util.ArrayList;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5640q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ h f5641r;

    public /* synthetic */ e(h hVar, int i10) {
        this.f5640q = i10;
        this.f5641r = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5640q) {
            case 0:
                h hVar = this.f5641r;
                if (!hVar.f5652x0.isEmpty()) {
                    int i10 = 0;
                    while (true) {
                        try {
                            if (i10 < hVar.f5652x0.size()) {
                                if (hVar.f5652x0.get(i10) == null || !((String) hVar.f5652x0.get(i10)).equals(hVar.f5653y0)) {
                                    i10++;
                                }
                            } else {
                                i10 = -1;
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                    if (i10 == -1) {
                        hVar.f5653y0 = (String) hVar.f5652x0.get(0);
                    } else {
                        ArrayList arrayList = hVar.f5652x0;
                        hVar.f5653y0 = (String) arrayList.get((i10 + 1) % arrayList.size());
                    }
                    Context L = hVar.L();
                    com.bumptech.glide.b.b(L).b(L).n(hVar.f5653y0).z(hVar.f5648r0.K);
                }
                hVar.u0.postDelayed(this, Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
                return;
            default:
                h hVar2 = this.f5641r;
                ScrollView scrollView = hVar2.f5648r0.S;
                ObjectAnimator ofInt = ObjectAnimator.ofInt(scrollView, "scrollY", 0, scrollView.getChildAt(0).getHeight());
                ofInt.setDuration(C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
                ofInt.start();
                hVar2.u0.postDelayed(this, 16000L);
                return;
        }
    }
}
