package iptv.smarters.player.pages;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.Player;
import iptv.smarters.player.R;
import java.util.ArrayList;
import java.util.List;
import u3.l;
import u3.s;
import y3.g0;
import y3.v0;
import y3.x;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class e extends x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5509d;

    /* renamed from: e, reason: collision with root package name */
    public Object f5510e;

    /* renamed from: f, reason: collision with root package name */
    public Object f5511f;
    public Object g;
    public Object h;

    public /* synthetic */ e(int i10) {
        this.f5509d = i10;
    }

    @Override // y3.x
    public final int a() {
        switch (this.f5509d) {
            case 0:
                return ((ArrayList) this.h).size();
            case 1:
                return ((List) this.h).size();
            default:
                return ((String[]) this.h).length;
        }
    }

    @Override // y3.x
    public long b(int i10) {
        switch (this.f5509d) {
            case 2:
                return i10;
            default:
                return super.b(i10);
        }
    }

    @Override // y3.x
    public final void g(v0 v0Var, int i10) {
        int i11;
        int i12;
        switch (this.f5509d) {
            case 0:
                d dVar = (d) v0Var;
                ImageView imageView = dVar.f5507u;
                g gVar = (g) ((ArrayList) this.h).get(i10);
                if (gVar.f5513a != -1) {
                    if (gVar.f5516d.equals((String) this.g)) {
                        i11 = gVar.f5514b;
                    } else {
                        i11 = gVar.f5513a;
                    }
                    imageView.setImageResource(i11);
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
                TextView textView = dVar.f5508v;
                View view = dVar.f13218a;
                textView.setText(gVar.f5515c);
                view.setOnClickListener(new ga.b(this, i10, gVar, 16));
                view.setOnFocusChangeListener(new ga.a(this, dVar, i10, gVar, 11));
                k(false, dVar);
                return;
            case 1:
                f fVar = (f) v0Var;
                ImageView imageView2 = fVar.f5512u;
                g gVar2 = (g) ((List) this.h).get(i10);
                if (gVar2.f5513a != -1) {
                    if (gVar2.f5516d.equals((String) this.g)) {
                        i12 = gVar2.f5514b;
                    } else {
                        i12 = gVar2.f5513a;
                    }
                    imageView2.setImageResource(i12);
                    imageView2.setVisibility(0);
                } else {
                    imageView2.setVisibility(8);
                }
                fVar.f13218a.setOnClickListener(new ga.b(this, i10, gVar2, 17));
                return;
            default:
                l lVar = (l) v0Var;
                View view2 = lVar.f13218a;
                if (l(i10)) {
                    view2.setLayoutParams(new g0(-1, -2));
                } else {
                    view2.setLayoutParams(new g0(0, 0));
                }
                TextView textView2 = lVar.f11439u;
                ImageView imageView3 = lVar.f11441w;
                TextView textView3 = lVar.f11440v;
                textView2.setText(((String[]) this.h)[i10]);
                String str = ((String[]) this.f5511f)[i10];
                if (str == null) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(str);
                }
                Drawable drawable = ((Drawable[]) this.f5510e)[i10];
                if (drawable == null) {
                    imageView3.setVisibility(8);
                    return;
                } else {
                    imageView3.setImageDrawable(drawable);
                    return;
                }
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [iptv.smarters.player.pages.d, y3.v0] */
    /* JADX WARN: Type inference failed for: r5v5, types: [iptv.smarters.player.pages.f, y3.v0] */
    @Override // y3.x
    public final v0 h(ViewGroup viewGroup, int i10) {
        switch (this.f5509d) {
            case 0:
                this.f5510e = viewGroup.getContext();
                View inflate = LayoutInflater.from((Context) this.f5510e).inflate(R.layout.item_menu, viewGroup, false);
                ?? v0Var = new v0(inflate);
                v0Var.f5507u = (ImageView) inflate.findViewById(R.id.im_icon);
                v0Var.f5508v = (TextView) inflate.findViewById(R.id.tv_body);
                return v0Var;
            case 1:
                this.f5510e = viewGroup.getContext();
                View inflate2 = LayoutInflater.from((Context) this.f5510e).inflate(R.layout.item_menu_icon, viewGroup, false);
                ?? v0Var2 = new v0(inflate2);
                v0Var2.f5512u = (ImageView) inflate2.findViewById(R.id.im_icon);
                return v0Var2;
            default:
                s sVar = (s) this.g;
                return new l(sVar, LayoutInflater.from(sVar.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
        }
    }

    public void k(boolean z9, d dVar) {
        TextView textView = dVar.f5508v;
        if (z9) {
            textView.setTypeface(null, 1);
            textView.setTextColor(b0.b.a((Context) this.f5510e, R.color.white));
        } else {
            textView.setTypeface(null, 0);
            textView.setTextColor(b0.b.a((Context) this.f5510e, R.color.light_trans_gray));
        }
    }

    public boolean l(int i10) {
        s sVar = (s) this.g;
        Player player = sVar.f11497z0;
        if (player == null) {
            return false;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                return true;
            }
            if (!player.isCommandAvailable(30) || !sVar.f11497z0.isCommandAvailable(29)) {
                return false;
            }
            return true;
        }
        return player.isCommandAvailable(13);
    }

    public e(s sVar, String[] strArr, Drawable[] drawableArr) {
        this.f5509d = 2;
        this.g = sVar;
        this.h = strArr;
        this.f5511f = new String[strArr.length];
        this.f5510e = drawableArr;
    }
}
