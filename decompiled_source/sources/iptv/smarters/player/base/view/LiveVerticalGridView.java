package iptv.smarters.player.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import androidx.leanback.widget.VerticalGridView;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class LiveVerticalGridView extends VerticalGridView {

    /* renamed from: e1, reason: collision with root package name */
    public int f5411e1;

    /* renamed from: f1, reason: collision with root package name */
    public boolean f5412f1;

    public LiveVerticalGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5411e1 = 0;
        this.f5412f1 = true;
    }

    @Override // androidx.leanback.widget.f, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int selectedPosition = getSelectedPosition();
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 19) {
                if (keyCode == 20 && selectedPosition != -1 && getAdapter() != null && selectedPosition == getAdapter().a() - 1 && this.f5412f1) {
                    setSelectedPosition(0);
                    return true;
                }
            } else if (selectedPosition != -1 && getAdapter() != null) {
                int a5 = getAdapter().a();
                if (selectedPosition != 0 || !this.f5412f1) {
                    return false;
                }
                setSelectedPosition(a5 - 1);
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public int getPage() {
        return this.f5411e1;
    }

    public void setLoop(boolean z9) {
        this.f5412f1 = z9;
    }

    public void setPage(int i10) {
        this.f5411e1 = i10;
    }
}
