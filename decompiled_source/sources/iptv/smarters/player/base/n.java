package iptv.smarters.player.base;

import android.app.PictureInPictureParams;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Rational;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.AspectRatioFrameLayout;
import androidx.media3.ui.PlayerView;
import iptv.smarters.player.base.view.SubtitleView;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public abstract class n extends f.j {
    public static boolean T = false;
    public static n U;
    public ExoPlayer O;
    public PlayerView P;
    public AspectRatioFrameLayout Q;
    public SubtitleView R;
    public ConstraintLayout S;

    public static void w() {
        if (T && U != null) {
            if (Build.VERSION.SDK_INT > 26 && U.isInPictureInPictureMode()) {
                U.moveTaskToBack(false);
            }
            U.finish();
        }
    }

    @Override // f.j, androidx.activity.m, a0.j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        U = this;
    }

    @Override // f.j, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        n nVar = U;
        if (nVar != null && nVar == this) {
            U = null;
        }
    }

    @Override // androidx.activity.m, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z9, Configuration configuration) {
        super.onPictureInPictureModeChanged(z9, configuration);
        if (z9) {
            this.S.setVisibility(8);
            this.P.setUseController(false);
        } else {
            this.S.setVisibility(0);
            this.P.setUseController(true);
            T = false;
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (!isInPictureInPictureMode()) {
            this.S.setVisibility(8);
            x();
        }
    }

    public final void x() {
        PictureInPictureParams build;
        if (Build.VERSION.SDK_INT >= 26) {
            Rational rational = new Rational(this.P.getWidth(), this.P.getHeight());
            PictureInPictureParams.Builder c10 = androidx.media3.exoplayer.a.c();
            if (rational.doubleValue() <= 0.418d || rational.doubleValue() >= 2.39d) {
                c10.setAspectRatio(new Rational(16, 9));
            } else {
                c10.setAspectRatio(rational);
            }
            build = c10.build();
            enterPictureInPictureMode(build);
            T = true;
        }
    }
}
