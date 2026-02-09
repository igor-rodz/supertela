package iptv.smarters.player.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import androidx.leanback.widget.HorizontalGridView;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class LiveHorizontalGridView extends HorizontalGridView {

    /* renamed from: q1, reason: collision with root package name */
    public int f5409q1;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f5410r1;

    public LiveHorizontalGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5409q1 = 0;
        this.f5410r1 = true;
    }

    @Override // androidx.leanback.widget.f, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int selectedPosition = getSelectedPosition();
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode == 22 && selectedPosition != -1 && getAdapter() != null && selectedPosition == getAdapter().a() - 1 && this.f5410r1) {
                    setSelectedPosition(0);
                    return true;
                }
            } else if (selectedPosition != -1 && getAdapter() != null) {
                int a5 = getAdapter().a();
                if (selectedPosition != 0 || !this.f5410r1) {
                    return false;
                }
                setSelectedPosition(a5 - 1);
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public int getPage() {
        return this.f5409q1;
    }

    public void setLoop(boolean z9) {
        this.f5410r1 = z9;
    }

    public void setPage(int i10) {
        this.f5409q1 = i10;
    }
}
