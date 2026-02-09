package iptv.smarters.player.base.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;
import k.e0;
import ka.b;
import l.x0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class SubtitleView extends x0 implements Runnable {

    /* renamed from: x, reason: collision with root package name */
    public ExoPlayer f5413x;

    /* renamed from: y, reason: collision with root package name */
    public TreeMap f5414y;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static long g(String str) {
        String[] split;
        if (str == null) {
            split = new String[0];
        } else {
            split = str.split(":");
        }
        long parseLong = Long.parseLong(split[0].trim());
        long parseLong2 = Long.parseLong(split[1].trim());
        long parseLong3 = Long.parseLong(split[2].split(",")[0].trim()) * 1000;
        return parseLong3 + (parseLong2 * 60000) + (parseLong * 3600000) + Long.parseLong(split[2].split(",")[1].trim());
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [ka.b, java.lang.Object] */
    public static TreeMap h(InputStream inputStream) {
        String[] split;
        LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        TreeMap treeMap = new TreeMap();
        while (lineNumberReader.readLine() != null) {
            String readLine = lineNumberReader.readLine();
            String str = MediaItem.DEFAULT_MEDIA_ID;
            while (true) {
                String readLine2 = lineNumberReader.readLine();
                if (readLine2 == null || readLine2.trim().equals(MediaItem.DEFAULT_MEDIA_ID)) {
                    break;
                }
                str = e0.f(str, readLine2, "\n");
            }
            if (readLine == null) {
                split = new String[0];
            } else {
                split = readLine.split("-->");
            }
            long g = g(split[0]);
            long g10 = g(split[1]);
            Long valueOf = Long.valueOf(g);
            ?? obj = new Object();
            obj.f6583a = g10;
            obj.f6584b = str;
            treeMap.put(valueOf, obj);
        }
        return treeMap;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(this, 300L);
    }

    @Override // l.x0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExoPlayer exoPlayer = this.f5413x;
        if (exoPlayer != null && this.f5414y != null) {
            exoPlayer.getCurrentPosition();
            String str = MediaItem.DEFAULT_MEDIA_ID;
            StringBuilder sb2 = new StringBuilder(MediaItem.DEFAULT_MEDIA_ID);
            long currentPosition = this.f5413x.getCurrentPosition();
            for (Map.Entry entry : this.f5414y.entrySet()) {
                if (currentPosition < ((Long) entry.getKey()).longValue()) {
                    break;
                } else if (currentPosition < ((b) entry.getValue()).f6583a) {
                    str = ((b) entry.getValue()).f6584b;
                }
            }
            sb2.append(str);
            setText(sb2.toString());
        }
        postDelayed(this, 300L);
    }

    public void setPlayer(ExoPlayer exoPlayer) {
        this.f5413x = exoPlayer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0016, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001b, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (r4 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r4 != null) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSubSource(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L28
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L28
            java.net.URLConnection r4 = r1.openConnection()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L28
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L28
            java.io.InputStream r4 = r4.getInputStream()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L28
            java.util.TreeMap r0 = h(r4)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            if (r4 == 0) goto L30
        L16:
            r4.close()     // Catch: java.io.IOException -> L1a
            goto L30
        L1a:
            r4 = move-exception
            r4.printStackTrace()
            goto L30
        L1f:
            r0 = move-exception
            goto L33
        L21:
            r1 = move-exception
            goto L2a
        L23:
            r4 = move-exception
            r2 = r0
            r0 = r4
            r4 = r2
            goto L33
        L28:
            r1 = move-exception
            r4 = r0
        L2a:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L1f
            if (r4 == 0) goto L30
            goto L16
        L30:
            r3.f5414y = r0
            return
        L33:
            if (r4 == 0) goto L3d
            r4.close()     // Catch: java.io.IOException -> L39
            goto L3d
        L39:
            r4 = move-exception
            r4.printStackTrace()
        L3d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: iptv.smarters.player.base.view.SubtitleView.setSubSource(java.lang.String):void");
    }
}
