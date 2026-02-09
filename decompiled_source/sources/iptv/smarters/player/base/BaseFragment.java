package iptv.smarters.player.base;

import android.os.Bundle;
import android.view.KeyEvent;
import androidx.media3.common.MediaItem;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.models.WordModels;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public abstract class BaseFragment extends androidx.fragment.app.t {

    /* renamed from: k0, reason: collision with root package name */
    public z f5317k0;

    /* renamed from: l0, reason: collision with root package name */
    public WordModels f5318l0 = new WordModels();

    /* renamed from: m0, reason: collision with root package name */
    public String f5319m0 = MediaItem.DEFAULT_MEDIA_ID;

    public boolean Q() {
        return false;
    }

    public abstract boolean R(KeyEvent keyEvent);

    public abstract void S();

    public abstract boolean T();

    public abstract void U();

    @Override // androidx.fragment.app.t
    public void v(Bundle bundle) {
        super.v(bundle);
        this.f5318l0 = iptv.smarters.player.base.helper.d.j(j());
        this.f5317k0 = new z(j(), 0);
    }
}
