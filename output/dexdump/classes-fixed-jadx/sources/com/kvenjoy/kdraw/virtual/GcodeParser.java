package com.kvenjoy.kdraw.virtual;

import com.kvenjoy.kdraw.virtual.model.GcodeState;
import com.kvenjoy.kdraw.virtual.model.Plane;
import com.kvenjoy.kdraw.virtual.model.PlaneFormatter;
import com.kvenjoy.kdraw.virtual.model.PointSegment;
import com.kvenjoy.kdraw.virtual.processors.ICommandProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o2.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GcodeParser implements IGcodeParser {
    private PointSegment latest;
    private PointSegment secondLatest;
    private final ArrayList<ICommandProcessor> processors = new ArrayList<>();
    private GcodeState state = new GcodeState();

    public static class GcodeMeta {
        public String command;
        public PointSegment point;
        public GcodeState state;
    }

    public GcodeParser() {
        reset();
    }

    private static PointSegment addArcPointSegment(k kVar, boolean z5, List<String> list, int i5, GcodeState gcodeState) {
        PointSegment pointSegment = new PointSegment(kVar, i5);
        k kVarUpdateCenterWithCommand = GcodePreprocessorUtils.updateCenterWithCommand(list, gcodeState.currentPoint, kVar, gcodeState.inAbsoluteIJKMode, z5, new PlaneFormatter(gcodeState.plane));
        float coord = GcodePreprocessorUtils.parseCoord(list, 'R');
        if (Double.isNaN(coord)) {
            coord = (float) Math.sqrt(Math.pow(gcodeState.currentPoint.f4117y - kVarUpdateCenterWithCommand.f4117y, 2.0d) + Math.pow(gcodeState.currentPoint.f4116x - kVarUpdateCenterWithCommand.f4116x, 2.0d));
        }
        pointSegment.setIsMetric(gcodeState.isMetric);
        pointSegment.setArcCenter(kVarUpdateCenterWithCommand);
        pointSegment.setIsArc(true);
        pointSegment.setRadius(coord);
        pointSegment.setIsClockwise(z5);
        pointSegment.setPlaneState(gcodeState.plane);
        gcodeState.currentPoint = kVar;
        return pointSegment;
    }

    private static PointSegment addLinearPointSegment(k kVar, boolean z5, int i5, GcodeState gcodeState) {
        PointSegment pointSegment = new PointSegment(kVar, i5);
        k kVar2 = gcodeState.currentPoint;
        boolean z6 = kVar2.f4116x == kVar.f4116x && kVar2.f4117y == kVar.f4117y && kVar2.f4118z != kVar.f4118z;
        pointSegment.setIsMetric(gcodeState.isMetric);
        pointSegment.setIsZMovement(z6);
        pointSegment.setIsFastTraverse(z5);
        gcodeState.currentPoint = kVar;
        return pointSegment;
    }

    private static GcodeMeta handleGCode(String str, List<String> list, int i5, GcodeState gcodeState) {
        GcodeMeta gcodeMeta;
        k kVarUpdatePointWithCommand;
        PointSegment pointSegmentAddLinearPointSegment;
        Plane plane;
        gcodeMeta = new GcodeMeta();
        kVarUpdatePointWithCommand = GcodePreprocessorUtils.updatePointWithCommand(list, gcodeState.currentPoint, gcodeState.inAbsoluteMode);
        if (str.length() > 1 && str.startsWith("0")) {
            str = str.substring(1);
        }
        str.getClass();
        switch (str) {
            case "0":
                pointSegmentAddLinearPointSegment = addLinearPointSegment(kVarUpdatePointWithCommand, true, i5, gcodeState);
                gcodeMeta.point = pointSegmentAddLinearPointSegment;
                break;
            case "1":
                pointSegmentAddLinearPointSegment = addLinearPointSegment(kVarUpdatePointWithCommand, false, i5, gcodeState);
                gcodeMeta.point = pointSegmentAddLinearPointSegment;
                break;
            case "2":
                pointSegmentAddLinearPointSegment = addArcPointSegment(kVarUpdatePointWithCommand, true, list, i5, gcodeState);
                gcodeMeta.point = pointSegmentAddLinearPointSegment;
                break;
            case "3":
                pointSegmentAddLinearPointSegment = addArcPointSegment(kVarUpdatePointWithCommand, false, list, i5, gcodeState);
                gcodeMeta.point = pointSegmentAddLinearPointSegment;
                break;
            case "17":
                plane = Plane.XY;
                gcodeState.plane = plane;
                break;
            case "18":
                plane = Plane.ZX;
                gcodeState.plane = plane;
                break;
            case "19":
                plane = Plane.YZ;
                gcodeState.plane = plane;
                break;
            case "20":
                gcodeState.isMetric = false;
                break;
            case "21":
                gcodeState.isMetric = true;
                break;
            case "90":
                gcodeState.inAbsoluteMode = true;
                break;
            case "91":
                gcodeState.inAbsoluteMode = false;
                break;
            case "17.1":
                plane = Plane.UV;
                gcodeState.plane = plane;
                break;
            case "18.1":
                plane = Plane.WU;
                gcodeState.plane = plane;
                break;
            case "19.1":
                plane = Plane.VW;
                gcodeState.plane = plane;
                break;
            case "90.1":
                gcodeState.inAbsoluteIJKMode = true;
                break;
            case "91.1":
                gcodeState.inAbsoluteIJKMode = false;
                break;
        }
        gcodeState.lastGcodeCommand = str;
        gcodeMeta.state = gcodeState.copy();
        return gcodeMeta;
    }

    public static List<GcodeMeta> processCommand(String str, int i5, GcodeState gcodeState) {
        String str2;
        List<String> listSplitCommand = GcodePreprocessorUtils.splitCommand(str);
        if (listSplitCommand.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        GcodeState gcodeStateCopy = gcodeState.copy();
        gcodeStateCopy.commandNumber = i5;
        List<String> codes = GcodePreprocessorUtils.parseCodes(listSplitCommand, 'F');
        if (!codes.isEmpty()) {
            gcodeStateCopy.speed = Float.parseFloat(codes.remove(codes.size() - 1));
        }
        List<String> codes2 = GcodePreprocessorUtils.parseCodes(listSplitCommand, 'G');
        if (codes2.isEmpty() && (str2 = gcodeStateCopy.lastGcodeCommand) != null && !str2.isEmpty()) {
            codes2.add(gcodeStateCopy.lastGcodeCommand);
        }
        Iterator<String> it = codes2.iterator();
        while (it.hasNext()) {
            GcodeMeta gcodeMetaHandleGCode = handleGCode(it.next(), listSplitCommand, i5, gcodeStateCopy);
            gcodeMetaHandleGCode.command = str;
            PointSegment pointSegment = gcodeMetaHandleGCode.point;
            if (pointSegment != null) {
                pointSegment.setSpeed(gcodeStateCopy.speed);
            }
            arrayList.add(gcodeMetaHandleGCode);
        }
        return arrayList;
    }

    @Override // com.kvenjoy.kdraw.virtual.IGcodeParser
    public List<PointSegment> addCommand(String str) {
        GcodeState gcodeState = this.state;
        int i5 = gcodeState.commandNumber + 1;
        gcodeState.commandNumber = i5;
        return addCommand(str, i5);
    }

    @Override // com.kvenjoy.kdraw.virtual.IGcodeParser
    public List<PointSegment> addCommand(String str, int i5) {
        ArrayList<PointSegment> arrayList = new ArrayList();
        List<GcodeMeta> listProcessCommand = processCommand(str, i5, this.state);
        if (listProcessCommand != null) {
            for (GcodeMeta gcodeMeta : listProcessCommand) {
                PointSegment pointSegment = gcodeMeta.point;
                if (pointSegment != null) {
                    arrayList.add(pointSegment);
                }
                GcodeState gcodeState = gcodeMeta.state;
                if (gcodeState != null) {
                    this.state = gcodeState;
                }
            }
        }
        for (PointSegment pointSegment2 : arrayList) {
            this.secondLatest = this.latest;
            this.latest = pointSegment2;
        }
        return arrayList;
    }

    @Override // com.kvenjoy.kdraw.virtual.IGcodeParser
    public void addCommandProcessor(ICommandProcessor iCommandProcessor) {
        this.processors.add(iCommandProcessor);
    }

    @Override // com.kvenjoy.kdraw.virtual.IGcodeParser
    public GcodeState getCurrentState() {
        return this.state;
    }

    @Override // com.kvenjoy.kdraw.virtual.IGcodeParser
    public int numCommandProcessors() {
        return this.processors.size();
    }

    @Override // com.kvenjoy.kdraw.virtual.IGcodeParser
    public List<String> preprocessCommand(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        for (ICommandProcessor iCommandProcessor : this.processors) {
            for (int size = arrayList.size(); size > 0; size--) {
                arrayList.addAll(iCommandProcessor.processCommand((String) arrayList.remove(0), this.state));
            }
        }
        return arrayList;
    }

    public void reset() {
        this.state.currentPoint = new k();
        GcodeState gcodeState = this.state;
        gcodeState.commandNumber = -1;
        this.latest = new PointSegment(gcodeState.currentPoint, -1);
        this.secondLatest = null;
    }

    @Override // com.kvenjoy.kdraw.virtual.IGcodeParser
    public void resetCommandProcessors() {
        this.processors.clear();
    }
}
