package iptv.smarters.player.app;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.StrictMode;
import java.util.ArrayList;
import v3.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class MyApp extends b {

    /* renamed from: t, reason: collision with root package name */
    public static long f5307t;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f5314q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f5315r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public ArrayList f5316s = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public static ArrayList f5308u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public static ArrayList f5309v = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    public static ArrayList f5310w = new ArrayList();

    /* renamed from: x, reason: collision with root package name */
    public static ArrayList f5311x = new ArrayList();

    /* renamed from: y, reason: collision with root package name */
    public static String f5312y = "1.0";

    /* renamed from: z, reason: collision with root package name */
    public static final int f5313z = 4;
    public static final int A = 3;
    public static final int B = 3;

    public static MyApp a(Context context) {
        return (MyApp) ((Application) context.getApplicationContext());
    }

    public static void c() {
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
    }

    public final void b() {
        PackageInfo packageInfo;
        try {
            packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            packageInfo = null;
        }
        f5312y = packageInfo.versionName;
    }
}
