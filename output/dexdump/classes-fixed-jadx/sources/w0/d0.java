package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class d0 {

    public enum a {
        Project,
        ExportToJson,
        ImportFromJson,
        ExportToESRIShape,
        ImportFromESRIShape,
        Union,
        Difference,
        Proximity2D,
        Centroid2D,
        Relate,
        Equals,
        Disjoint,
        Intersects,
        Within,
        Contains,
        Crosses,
        Touches,
        Overlaps,
        Buffer,
        Distance,
        Intersection,
        Clip,
        Cut,
        DensifyByLength,
        /* JADX INFO: Fake field, exist only in values array */
        DensifyByAngle,
        /* JADX INFO: Fake field, exist only in values array */
        LabelPoint,
        GeodesicBuffer,
        GeodeticDensifyByLength,
        ShapePreservingDensify,
        GeodeticLength,
        GeodeticArea,
        Simplify,
        SimplifyOGC,
        Offset,
        Generalize,
        ExportToWkb,
        ImportFromWkb,
        ExportToWkt,
        ImportFromWkt,
        ImportFromGeoJson,
        ExportToGeoJson,
        SymmetricDifference,
        ConvexHull,
        Boundary;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static a[] valuesCustom() {
            a[] aVarArr = new a[44];
            System.arraycopy(values(), 0, aVarArr, 0, 44);
            return aVarArr;
        }
    }
}
