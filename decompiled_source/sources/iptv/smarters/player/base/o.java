package iptv.smarters.player.base;

import java.io.Serializable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class o implements Serializable {

    /* renamed from: q, reason: collision with root package name */
    public static final o f5382q;

    /* renamed from: r, reason: collision with root package name */
    public static final o f5383r;

    /* renamed from: s, reason: collision with root package name */
    public static final o f5384s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ o[] f5385t;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, iptv.smarters.player.base.o] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, iptv.smarters.player.base.o] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, iptv.smarters.player.base.o] */
    static {
        ?? r02 = new Enum("LIVE", 0);
        f5382q = r02;
        ?? r12 = new Enum("VOD", 1);
        f5383r = r12;
        ?? r22 = new Enum("SERIES", 2);
        f5384s = r22;
        f5385t = new o[]{r02, r12, r22};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f5385t.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return "Series";
                }
                throw new IncompatibleClassChangeError();
            }
            return "VOD";
        }
        return "Live";
    }
}
