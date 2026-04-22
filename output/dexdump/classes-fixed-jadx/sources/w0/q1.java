package w0;

import java.util.HashMap;
import w0.d0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q1 extends p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<d0.a, d0> f5689a;

    static {
        HashMap<d0.a, d0> map = new HashMap<>();
        f5689a = map;
        map.put(d0.a.Project, new v2());
        map.put(d0.a.ExportToJson, new k1());
        map.put(d0.a.ImportFromJson, new g2());
        map.put(d0.a.ExportToESRIShape, new f1());
        map.put(d0.a.ImportFromESRIShape, new c2());
        map.put(d0.a.Proximity2D, new x2());
        map.put(d0.a.Centroid2D, new j0());
        map.put(d0.a.DensifyByLength, new v0());
        map.put(d0.a.Relate, new z2());
        map.put(d0.a.Equals, new d1());
        map.put(d0.a.Disjoint, new z0());
        map.put(d0.a.Intersects, new p2());
        map.put(d0.a.Within, new q3());
        map.put(d0.a.Contains, new n0());
        map.put(d0.a.Crosses, new r0());
        map.put(d0.a.Touches, new l3());
        map.put(d0.a.Overlaps, new t2());
        map.put(d0.a.SimplifyOGC, new g3());
        map.put(d0.a.Simplify, new e3());
        map.put(d0.a.Offset, new r2());
        map.put(d0.a.GeodeticDensifyByLength, new y1());
        map.put(d0.a.ShapePreservingDensify, new b3());
        map.put(d0.a.GeodesicBuffer, new u1());
        map.put(d0.a.GeodeticLength, new a2());
        map.put(d0.a.GeodeticArea, new w1());
        map.put(d0.a.Buffer, new h0());
        map.put(d0.a.Distance, new b1());
        map.put(d0.a.Intersection, new n2());
        map.put(d0.a.Difference, new x0());
        map.put(d0.a.SymmetricDifference, new j3());
        map.put(d0.a.Clip, new l0());
        map.put(d0.a.Cut, new t0());
        map.put(d0.a.ExportToWkb, new m1());
        map.put(d0.a.ImportFromWkb, new i2());
        map.put(d0.a.ExportToWkt, new o1());
        map.put(d0.a.ImportFromWkt, new k2());
        map.put(d0.a.ImportFromGeoJson, new e2());
        map.put(d0.a.ExportToGeoJson, new h1());
        map.put(d0.a.Union, new o3());
        map.put(d0.a.Generalize, new s1());
        map.put(d0.a.ConvexHull, new p0());
        map.put(d0.a.Boundary, new f0());
    }

    public static d0 a(d0.a aVar) {
        HashMap<d0.a, d0> map = f5689a;
        if (map.containsKey(aVar)) {
            return map.get(aVar);
        }
        throw new IllegalArgumentException();
    }
}
