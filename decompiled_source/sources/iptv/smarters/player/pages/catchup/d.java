package iptv.smarters.player.pages.catchup;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import iptv.smarters.player.base.BaseFragment;
import java.util.ArrayList;
import ra.r;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5480q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f5481r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ BaseFragment f5482s;

    public /* synthetic */ d(BaseFragment baseFragment, int i10, int i11) {
        this.f5480q = i11;
        this.f5482s = baseFragment;
        this.f5481r = i10;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = this.f5480q;
        Intent intent = null;
        int i12 = this.f5481r;
        BaseFragment baseFragment = this.f5482s;
        switch (i11) {
            case 0:
                i iVar = (i) baseFragment;
                if (i12 != 1) {
                    if (i12 == 2) {
                        intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=com.mxtech.videoplayer.ad"));
                    }
                } else {
                    intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=org.videolan.vlc&hl=en_US"));
                }
                iVar.P(intent);
                return;
            case 1:
                iptv.smarters.player.pages.series.h hVar = (iptv.smarters.player.pages.series.h) baseFragment;
                if (i12 != 1) {
                    if (i12 == 2) {
                        intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=com.mxtech.videoplayer.ad"));
                    }
                } else {
                    intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=org.videolan.vlc&hl=en_US"));
                }
                hVar.P(intent);
                return;
            case 2:
                qa.b bVar = (qa.b) baseFragment;
                if (i12 != 1) {
                    if (i12 == 2) {
                        intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=com.mxtech.videoplayer.ad"));
                    }
                } else {
                    intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=org.videolan.vlc&hl=en_US"));
                }
                bVar.P(intent);
                return;
            case 3:
                ra.f fVar = (ra.f) baseFragment;
                if (i12 != 1) {
                    if (i12 == 2) {
                        intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=com.mxtech.videoplayer.ad"));
                    }
                } else {
                    intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=org.videolan.vlc&hl=en_US"));
                }
                fVar.P(intent);
                return;
            default:
                r rVar = (r) baseFragment;
                ArrayList arrayList = r.E0;
                if (i12 != 1) {
                    if (i12 == 2) {
                        intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=com.mxtech.videoplayer.ad"));
                    }
                } else {
                    intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=org.videolan.vlc&hl=en_US"));
                }
                rVar.P(intent);
                return;
        }
    }
}
