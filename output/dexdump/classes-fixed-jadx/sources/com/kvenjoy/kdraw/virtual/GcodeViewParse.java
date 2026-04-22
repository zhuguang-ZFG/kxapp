package com.kvenjoy.kdraw.virtual;

import com.kvenjoy.kdraw.virtual.model.LineSegment;
import com.kvenjoy.kdraw.virtual.model.PlaneFormatter;
import com.kvenjoy.kdraw.virtual.model.PointSegment;
import com.kvenjoy.kdraw.virtual.processors.CommandSplitter;
import com.kvenjoy.kdraw.virtual.processors.CommentProcessor;
import com.kvenjoy.kdraw.virtual.processors.WhitespaceProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o2.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GcodeViewParse {
    static boolean absoluteIJK;
    boolean absoluteMode = true;
    private final boolean debug = true;
    private boolean cancelLoad = false;
    private final k min = new k();
    private final k max = new k();
    private final List<LineSegment> lines = new ArrayList();

    private List<LineSegment> addLinesFromPointSegment(k kVar, k kVar2, PointSegment pointSegment, float f, List<LineSegment> list) {
        pointSegment.convertToMetric();
        kVar2.set(pointSegment.point());
        if (kVar != null) {
            if (pointSegment.isArc()) {
                List<k> listGeneratePointsAlongArcBDring = GcodePreprocessorUtils.generatePointsAlongArcBDring(kVar, kVar2, pointSegment.center(), pointSegment.isClockwise(), pointSegment.getRadius(), 0.0f, f, new PlaneFormatter(pointSegment.getPlaneState()));
                if (listGeneratePointsAlongArcBDring != null) {
                    k kVar3 = kVar;
                    for (k kVar4 : listGeneratePointsAlongArcBDring) {
                        LineSegment lineSegment = new LineSegment(kVar3, kVar4, pointSegment.getLineNumber());
                        lineSegment.setIsArc(pointSegment.isArc());
                        lineSegment.setIsFastTraverse(pointSegment.isFastTraverse());
                        lineSegment.setIsZMovement(pointSegment.isZMovement());
                        testExtremes(kVar4);
                        list.add(lineSegment);
                        kVar3 = kVar4;
                    }
                }
            } else {
                LineSegment lineSegment2 = new LineSegment(kVar, kVar2, pointSegment.getLineNumber());
                lineSegment2.setIsArc(pointSegment.isArc());
                lineSegment2.setIsFastTraverse(pointSegment.isFastTraverse());
                lineSegment2.setIsZMovement(pointSegment.isZMovement());
                testExtremes(kVar2);
                list.add(lineSegment2);
            }
        }
        kVar.set(kVar2);
        return list;
    }

    private static GcodeParser getParser(float f) {
        GcodeParser gcodeParser = new GcodeParser();
        gcodeParser.addCommandProcessor(new WhitespaceProcessor());
        gcodeParser.addCommandProcessor(new CommentProcessor());
        gcodeParser.addCommandProcessor(new CommandSplitter());
        return gcodeParser;
    }

    private void testExtremes(float f, float f5, float f6) {
        k kVar = this.min;
        if (f < kVar.f4116x) {
            kVar.f4116x = f;
        }
        k kVar2 = this.max;
        if (f > kVar2.f4116x) {
            kVar2.f4116x = f;
        }
        if (f5 < kVar.f4117y) {
            kVar.f4117y = f5;
        }
        if (f5 > kVar2.f4117y) {
            kVar2.f4117y = f5;
        }
        if (f6 < kVar.f4118z) {
            kVar.f4118z = f6;
        }
        if (f6 > kVar2.f4118z) {
            kVar2.f4118z = f6;
        }
    }

    private void testExtremes(k kVar) {
        testExtremes(kVar.f4116x, kVar.f4117y, kVar.f4118z);
    }

    public void dispose() {
        this.cancelLoad = true;
        this.lines.clear();
    }

    public k getMaximumExtremes() {
        return this.max;
    }

    public k getMinimumExtremes() {
        return this.min;
    }

    public List<LineSegment> toObjRedux(List<String> list, float f) {
        GcodeParser parser = getParser(f);
        this.lines.clear();
        k kVar = new k();
        k kVar2 = new k();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Iterator<String> it2 = parser.preprocessCommand(it.next()).iterator();
            while (it2.hasNext()) {
                Iterator<PointSegment> it3 = parser.addCommand(it2.next()).iterator();
                while (it3.hasNext()) {
                    addLinesFromPointSegment(kVar, kVar2, it3.next(), f, this.lines);
                }
            }
            if (this.cancelLoad) {
                break;
            }
        }
        return this.lines;
    }
}
