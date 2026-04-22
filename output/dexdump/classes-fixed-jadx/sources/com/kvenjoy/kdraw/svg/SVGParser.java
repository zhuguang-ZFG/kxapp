package com.kvenjoy.kdraw.svg;

import androidx.activity.b;
import com.kvenjoy.kdraw.AndroidMatrix;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.svg.CSSParser;
import com.kvenjoy.kdraw.svg.PreserveAspectRatio;
import com.kvenjoy.kdraw.svg.SVG;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import p.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SVGParser extends DefaultHandler2 {
    private static final String CURRENTCOLOR = "currentColor";
    private static final String FEATURE_STRING_PREFIX = "http://www.w3.org/TR/SVG11/feature#";
    private static final String NONE = "none";
    private static final String SVG_NAMESPACE = "http://www.w3.org/2000/svg";
    private static final String VALID_DISPLAY_VALUES = "|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|";
    private static final String VALID_VISIBILITY_VALUES = "|visible|hidden|collapse|";
    private static final String XLINK_NAMESPACE = "http://www.w3.org/1999/xlink";
    static SAXParserFactory saxFactory;
    private int ignoreDepth;
    private SVG svgDocument = null;
    private SVG.SvgContainer currentElement = null;
    private boolean ignoring = false;
    private boolean inMetadataElement = false;
    private SVGElem metadataTag = null;
    private StringBuilder metadataElementContents = null;
    private boolean inStyleElement = false;
    private StringBuilder styleElementContents = null;
    private Set<String> supportedFormats = null;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.svg.SVGParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr;
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem;

        static {
            int[] iArr = new int[SVGAttr.values().length];
            $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr = iArr;
            try {
                iArr[SVGAttr.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.viewBox.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.type.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.media.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            int[] iArr2 = new int[SVGElem.values().length];
            $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem = iArr2;
            try {
                iArr2[SVGElem.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused119) {
            }
        }
    }

    public static class AspectRatioKeywords {
        private static final Map<String, PreserveAspectRatio.Alignment> aspectRatioKeywords;

        static {
            HashMap map = new HashMap(10);
            aspectRatioKeywords = map;
            map.put(SVGParser.NONE, PreserveAspectRatio.Alignment.None);
            map.put("xMinYMin", PreserveAspectRatio.Alignment.XMinYMin);
            map.put("xMidYMin", PreserveAspectRatio.Alignment.XMidYMin);
            map.put("xMaxYMin", PreserveAspectRatio.Alignment.XMaxYMin);
            map.put("xMinYMid", PreserveAspectRatio.Alignment.XMinYMid);
            map.put("xMidYMid", PreserveAspectRatio.Alignment.XMidYMid);
            map.put("xMaxYMid", PreserveAspectRatio.Alignment.XMaxYMid);
            map.put("xMinYMax", PreserveAspectRatio.Alignment.XMinYMax);
            map.put("xMidYMax", PreserveAspectRatio.Alignment.XMidYMax);
            map.put("xMaxYMax", PreserveAspectRatio.Alignment.XMaxYMax);
        }

        private AspectRatioKeywords() {
        }

        public static PreserveAspectRatio.Alignment get(String str) {
            return aspectRatioKeywords.get(str);
        }
    }

    public static class ColourKeywords {
        private static final Map<String, Integer> colourKeywords;

        private ColourKeywords() {
        }

        public static Integer get(String str) {
            return colourKeywords.get(str);
        }

        static {
            HashMap map = new HashMap(47);
            colourKeywords = map;
            map.put("aliceblue", 15792383);
            map.put("antiquewhite", 16444375);
            map.put("aqua", 65535);
            b.o(8388564, map, "aquamarine", 15794175, "azure", 16119260, "beige", 16770244, "bisque");
            b.o(0, map, "black", 16772045, "blanchedalmond", 255, "blue", 9055202, "blueviolet");
            b.o(10824234, map, "brown", 14596231, "burlywood", 6266528, "cadetblue", 8388352, "chartreuse");
            b.o(13789470, map, "chocolate", 16744272, "coral", 6591981, "cornflowerblue", 16775388, "cornsilk");
            map.put("crimson", 14423100);
            map.put("cyan", 65535);
            map.put("darkblue", 139);
            map.put("darkcyan", 35723);
            map.put("darkgoldenrod", 12092939);
            map.put("darkgray", 11119017);
            map.put("darkgreen", 25600);
            map.put("darkgrey", 11119017);
            map.put("darkkhaki", 12433259);
            b.o(9109643, map, "darkmagenta", 5597999, "darkolivegreen", 16747520, "darkorange", 10040012, "darkorchid");
            b.o(9109504, map, "darkred", 15308410, "darksalmon", 9419919, "darkseagreen", 4734347, "darkslateblue");
            map.put("darkslategray", 3100495);
            map.put("darkslategrey", 3100495);
            map.put("darkturquoise", 52945);
            map.put("darkviolet", 9699539);
            map.put("deeppink", 16716947);
            map.put("deepskyblue", 49151);
            map.put("dimgray", 6908265);
            map.put("dimgrey", 6908265);
            b.o(2003199, map, "dodgerblue", 11674146, "firebrick", 16775920, "floralwhite", 2263842, "forestgreen");
            map.put("fuchsia", 16711935);
            map.put("gainsboro", 14474460);
            map.put("ghostwhite", 16316671);
            map.put("gold", 16766720);
            map.put("goldenrod", 14329120);
            map.put("gray", 8421504);
            map.put("green", 32768);
            map.put("greenyellow", 11403055);
            map.put("grey", 8421504);
            b.o(15794160, map, "honeydew", 16738740, "hotpink", 13458524, "indianred", 4915330, "indigo");
            b.o(16777200, map, "ivory", 15787660, "khaki", 15132410, "lavender", 16773365, "lavenderblush");
            b.o(8190976, map, "lawngreen", 16775885, "lemonchiffon", 11393254, "lightblue", 15761536, "lightcoral");
            map.put("lightcyan", 14745599);
            map.put("lightgoldenrodyellow", 16448210);
            map.put("lightgray", 13882323);
            map.put("lightgreen", 9498256);
            map.put("lightgrey", 13882323);
            map.put("lightpink", 16758465);
            map.put("lightsalmon", 16752762);
            map.put("lightseagreen", 2142890);
            map.put("lightskyblue", 8900346);
            map.put("lightslategray", 7833753);
            map.put("lightslategrey", 7833753);
            map.put("lightsteelblue", 11584734);
            map.put("lightyellow", 16777184);
            map.put("lime", 65280);
            map.put("limegreen", 3329330);
            map.put("linen", 16445670);
            map.put("magenta", 16711935);
            map.put("maroon", 8388608);
            map.put("mediumaquamarine", 6737322);
            b.o(205, map, "mediumblue", 12211667, "mediumorchid", 9662683, "mediumpurple", 3978097, "mediumseagreen");
            b.o(8087790, map, "mediumslateblue", 64154, "mediumspringgreen", 4772300, "mediumturquoise", 13047173, "mediumvioletred");
            b.o(1644912, map, "midnightblue", 16121850, "mintcream", 16770273, "mistyrose", 16770229, "moccasin");
            b.o(16768685, map, "navajowhite", 128, "navy", 16643558, "oldlace", 8421376, "olive");
            b.o(7048739, map, "olivedrab", 16753920, "orange", 16729344, "orangered", 14315734, "orchid");
            b.o(15657130, map, "palegoldenrod", 10025880, "palegreen", 11529966, "paleturquoise", 14381203, "palevioletred");
            b.o(16773077, map, "papayawhip", 16767673, "peachpuff", 13468991, "peru", 16761035, "pink");
            b.o(14524637, map, "plum", 11591910, "powderblue", 8388736, "purple", 16711680, "red");
            b.o(12357519, map, "rosybrown", 4286945, "royalblue", 9127187, "saddlebrown", 16416882, "salmon");
            b.o(16032864, map, "sandybrown", 3050327, "seagreen", 16774638, "seashell", 10506797, "sienna");
            map.put("silver", 12632256);
            map.put("skyblue", 8900331);
            map.put("slateblue", 6970061);
            map.put("slategray", 7372944);
            map.put("slategrey", 7372944);
            map.put("snow", 16775930);
            map.put("springgreen", 65407);
            b.o(4620980, map, "steelblue", 13808780, "tan", 32896, "teal", 14204888, "thistle");
            b.o(16737095, map, "tomato", 4251856, "turquoise", 15631086, "violet", 16113331, "wheat");
            b.o(16777215, map, "white", 16119285, "whitesmoke", 16776960, "yellow", 10145074, "yellowgreen");
        }
    }

    public static class FontSizeKeywords {
        private static final Map<String, SVG.Length> fontSizeKeywords;

        static {
            HashMap map = new HashMap(9);
            fontSizeKeywords = map;
            SVG.Unit unit = SVG.Unit.pt;
            map.put("xx-small", new SVG.Length(0.694f, unit));
            map.put("x-small", new SVG.Length(0.833f, unit));
            map.put("small", new SVG.Length(10.0f, unit));
            map.put("medium", new SVG.Length(12.0f, unit));
            map.put("large", new SVG.Length(14.4f, unit));
            map.put("x-large", new SVG.Length(17.3f, unit));
            map.put("xx-large", new SVG.Length(20.7f, unit));
            SVG.Unit unit2 = SVG.Unit.percent;
            map.put("smaller", new SVG.Length(83.33f, unit2));
            map.put("larger", new SVG.Length(120.0f, unit2));
        }

        private FontSizeKeywords() {
        }

        public static SVG.Length get(String str) {
            return fontSizeKeywords.get(str);
        }
    }

    public static class FontWeightKeywords {
        private static final Map<String, Integer> fontWeightKeywords;

        private FontWeightKeywords() {
        }

        public static Integer get(String str) {
            return fontWeightKeywords.get(str);
        }

        static {
            HashMap map = new HashMap(13);
            fontWeightKeywords = map;
            map.put("normal", 400);
            Integer numValueOf = Integer.valueOf(SVG.Style.FONT_WEIGHT_BOLD);
            map.put("bold", numValueOf);
            b.o(1, map, "bolder", -1, "lighter", 100, "100", 200, "200");
            map.put("300", 300);
            map.put("400", 400);
            map.put("500", 500);
            map.put("600", 600);
            map.put("700", numValueOf);
            map.put("800", 800);
            map.put("900", 900);
        }
    }

    public enum SVGAttr {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        id,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;

        private static final Map<String, SVGAttr> cache = new HashMap();

        public static SVGAttr fromString(String str) {
            SVGAttr sVGAttr;
            Map<String, SVGAttr> map = cache;
            SVGAttr sVGAttr2 = map.get(str);
            if (sVGAttr2 != null) {
                return sVGAttr2;
            }
            if (str.equals("class")) {
                sVGAttr = CLASS;
            } else {
                if (str.indexOf(95) == -1) {
                    try {
                        SVGAttr sVGAttrValueOf = valueOf(str.replace('-', '_'));
                        if (sVGAttrValueOf != CLASS) {
                            map.put(str, sVGAttrValueOf);
                            return sVGAttrValueOf;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                    map = cache;
                }
                sVGAttr = UNSUPPORTED;
            }
            map.put(str, sVGAttr);
            return sVGAttr;
        }
    }

    public enum SVGElem {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;

        private static final Map<String, SVGElem> cache = new HashMap();

        public static SVGElem fromString(String str) {
            SVGElem sVGElem;
            Map<String, SVGElem> map = cache;
            SVGElem sVGElem2 = map.get(str);
            if (sVGElem2 != null) {
                return sVGElem2;
            }
            if (str.equals("switch")) {
                sVGElem = SWITCH;
            } else {
                try {
                    SVGElem sVGElemValueOf = valueOf(str);
                    if (sVGElemValueOf != SWITCH) {
                        map.put(str, sVGElemValueOf);
                        return sVGElemValueOf;
                    }
                } catch (IllegalArgumentException unused) {
                }
                map = cache;
                sVGElem = UNSUPPORTED;
            }
            map.put(str, sVGElem);
            return sVGElem;
        }
    }

    public static class TextScanner {
        protected String input;
        protected int inputLength;
        protected int position = 0;
        private NumberParser numberParser = new NumberParser();

        public TextScanner(String str) {
            this.inputLength = 0;
            String strTrim = str.trim();
            this.input = strTrim;
            this.inputLength = strTrim.length();
        }

        public int advanceChar() {
            int i5 = this.position;
            int i6 = this.inputLength;
            if (i5 == i6) {
                return -1;
            }
            int i7 = i5 + 1;
            this.position = i7;
            if (i7 < i6) {
                return this.input.charAt(i7);
            }
            return -1;
        }

        public String ahead() {
            int i5 = this.position;
            while (!empty() && !isWhitespace(this.input.charAt(this.position))) {
                this.position++;
            }
            String strSubstring = this.input.substring(i5, this.position);
            this.position = i5;
            return strSubstring;
        }

        public Boolean checkedNextFlag(Object obj) {
            if (obj == null) {
                return null;
            }
            skipCommaWhitespace();
            return nextFlag();
        }

        public float checkedNextFloat(float f) {
            if (Float.isNaN(f)) {
                return Float.NaN;
            }
            skipCommaWhitespace();
            return nextFloat();
        }

        public boolean consume(char c6) {
            int i5 = this.position;
            boolean z5 = i5 < this.inputLength && this.input.charAt(i5) == c6;
            if (z5) {
                this.position++;
            }
            return z5;
        }

        public boolean consume(String str) {
            int length = str.length();
            int i5 = this.position;
            boolean z5 = i5 <= this.inputLength - length && this.input.substring(i5, i5 + length).equals(str);
            if (z5) {
                this.position += length;
            }
            return z5;
        }

        public boolean empty() {
            return this.position == this.inputLength;
        }

        public boolean hasLetter() {
            int i5 = this.position;
            if (i5 == this.inputLength) {
                return false;
            }
            char cCharAt = this.input.charAt(i5);
            return (cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z');
        }

        public boolean isEOL(int i5) {
            return i5 == 10 || i5 == 13;
        }

        public boolean isWhitespace(int i5) {
            return i5 == 32 || i5 == 10 || i5 == 13 || i5 == 9;
        }

        public Integer nextChar() {
            int i5 = this.position;
            if (i5 == this.inputLength) {
                return null;
            }
            String str = this.input;
            this.position = i5 + 1;
            return Integer.valueOf(str.charAt(i5));
        }

        public Boolean nextFlag() {
            int i5 = this.position;
            if (i5 == this.inputLength) {
                return null;
            }
            char cCharAt = this.input.charAt(i5);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.position++;
            return Boolean.valueOf(cCharAt == '1');
        }

        public float nextFloat() {
            float number = this.numberParser.parseNumber(this.input, this.position, this.inputLength);
            if (!Float.isNaN(number)) {
                this.position = this.numberParser.getEndPos();
            }
            return number;
        }

        public String nextFunction() {
            if (empty()) {
                return null;
            }
            int i5 = this.position;
            int iCharAt = this.input.charAt(i5);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = advanceChar();
            }
            int i6 = this.position;
            while (isWhitespace(iCharAt)) {
                iCharAt = advanceChar();
            }
            if (iCharAt == 40) {
                this.position++;
                return this.input.substring(i5, i6);
            }
            this.position = i5;
            return null;
        }

        public Integer nextInteger() {
            IntegerParser integerParser = IntegerParser.parseInt(this.input, this.position, this.inputLength);
            if (integerParser == null) {
                return null;
            }
            this.position = integerParser.getEndPos();
            return Integer.valueOf(integerParser.value());
        }

        public SVG.Length nextLength() {
            float fNextFloat = nextFloat();
            if (Float.isNaN(fNextFloat)) {
                return null;
            }
            SVG.Unit unitNextUnit = nextUnit();
            return unitNextUnit == null ? new SVG.Length(fNextFloat, SVG.Unit.px) : new SVG.Length(fNextFloat, unitNextUnit);
        }

        public String nextQuotedString() {
            int iAdvanceChar;
            if (empty()) {
                return null;
            }
            int i5 = this.position;
            char cCharAt = this.input.charAt(i5);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            do {
                iAdvanceChar = advanceChar();
                if (iAdvanceChar == -1) {
                    break;
                }
            } while (iAdvanceChar != cCharAt);
            if (iAdvanceChar == -1) {
                this.position = i5;
                return null;
            }
            int i6 = this.position + 1;
            this.position = i6;
            return this.input.substring(i5 + 1, i6 - 1);
        }

        public String nextToken() {
            return nextToken(' ');
        }

        public String nextToken(char c6) {
            int iAdvanceChar;
            if (empty()) {
                return null;
            }
            char cCharAt = this.input.charAt(this.position);
            if (isWhitespace(cCharAt) || cCharAt == c6) {
                return null;
            }
            int i5 = this.position;
            do {
                iAdvanceChar = advanceChar();
                if (iAdvanceChar == -1 || iAdvanceChar == c6) {
                    break;
                }
            } while (!isWhitespace(iAdvanceChar));
            return this.input.substring(i5, this.position);
        }

        public SVG.Unit nextUnit() {
            if (empty()) {
                return null;
            }
            if (this.input.charAt(this.position) == '%') {
                this.position++;
                return SVG.Unit.percent;
            }
            int i5 = this.position;
            if (i5 > this.inputLength - 2) {
                return null;
            }
            try {
                SVG.Unit unitValueOf = SVG.Unit.valueOf(this.input.substring(i5, i5 + 2).toLowerCase(Locale.US));
                this.position += 2;
                return unitValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public float possibleNextFloat() {
            skipCommaWhitespace();
            float number = this.numberParser.parseNumber(this.input, this.position, this.inputLength);
            if (!Float.isNaN(number)) {
                this.position = this.numberParser.getEndPos();
            }
            return number;
        }

        public String restOfText() {
            if (empty()) {
                return null;
            }
            int i5 = this.position;
            this.position = this.inputLength;
            return this.input.substring(i5);
        }

        public boolean skipCommaWhitespace() {
            skipWhitespace();
            int i5 = this.position;
            if (i5 == this.inputLength || this.input.charAt(i5) != ',') {
                return false;
            }
            this.position++;
            skipWhitespace();
            return true;
        }

        public void skipWhitespace() {
            while (true) {
                int i5 = this.position;
                if (i5 >= this.inputLength || !isWhitespace(this.input.charAt(i5))) {
                    return;
                } else {
                    this.position++;
                }
            }
        }
    }

    static {
        SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
        saxFactory = sAXParserFactoryNewInstance;
        try {
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            saxFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            saxFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        } catch (ParserConfigurationException | SAXNotRecognizedException | SAXNotSupportedException e5) {
            e5.printStackTrace();
        }
    }

    private void circle(Attributes attributes) throws SAXException {
        debug("<circle>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Circle circle = new SVG.Circle();
        circle.document = this.svgDocument;
        circle.parent = this.currentElement;
        parseAttributesCore(circle, attributes);
        parseAttributesStyle(circle, attributes);
        parseAttributesTransform(circle, attributes);
        parseAttributesConditional(circle, attributes);
        parseAttributesCircle(circle, attributes);
        this.currentElement.addChild(circle);
    }

    private static int clamp255(float f) {
        if (f < 0.0f) {
            return 0;
        }
        if (f > 255.0f) {
            return 255;
        }
        return Math.round(f);
    }

    private void clipPath(Attributes attributes) throws SAXException {
        debug("<clipPath>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.ClipPath clipPath = new SVG.ClipPath();
        clipPath.document = this.svgDocument;
        clipPath.parent = this.currentElement;
        parseAttributesCore(clipPath, attributes);
        parseAttributesStyle(clipPath, attributes);
        parseAttributesTransform(clipPath, attributes);
        parseAttributesConditional(clipPath, attributes);
        parseAttributesClipPath(clipPath, attributes);
        this.currentElement.addChild(clipPath);
        this.currentElement = clipPath;
    }

    private void debug(String str, Object... objArr) {
    }

    private void defs(Attributes attributes) throws SAXException {
        debug("<defs>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Defs defs = new SVG.Defs();
        defs.document = this.svgDocument;
        defs.parent = this.currentElement;
        parseAttributesCore(defs, attributes);
        parseAttributesStyle(defs, attributes);
        parseAttributesTransform(defs, attributes);
        this.currentElement.addChild(defs);
        this.currentElement = defs;
    }

    private void ellipse(Attributes attributes) throws SAXException {
        debug("<ellipse>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Ellipse ellipse = new SVG.Ellipse();
        ellipse.document = this.svgDocument;
        ellipse.parent = this.currentElement;
        parseAttributesCore(ellipse, attributes);
        parseAttributesStyle(ellipse, attributes);
        parseAttributesTransform(ellipse, attributes);
        parseAttributesConditional(ellipse, attributes);
        parseAttributesEllipse(ellipse, attributes);
        this.currentElement.addChild(ellipse);
    }

    private static SVG.Style.FontStyle fontStyleKeyword(String str) {
        if ("italic".equals(str)) {
            return SVG.Style.FontStyle.Italic;
        }
        if ("normal".equals(str)) {
            return SVG.Style.FontStyle.Normal;
        }
        if ("oblique".equals(str)) {
            return SVG.Style.FontStyle.Oblique;
        }
        return null;
    }

    private void g(Attributes attributes) throws SAXException {
        debug("<g>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Group group = new SVG.Group();
        group.document = this.svgDocument;
        group.parent = this.currentElement;
        parseAttributesCore(group, attributes);
        parseAttributesStyle(group, attributes);
        parseAttributesTransform(group, attributes);
        parseAttributesConditional(group, attributes);
        this.currentElement.addChild(group);
        this.currentElement = group;
    }

    private void image(Attributes attributes) throws SAXException {
        debug("<image>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Image image = new SVG.Image();
        image.document = this.svgDocument;
        image.parent = this.currentElement;
        parseAttributesCore(image, attributes);
        parseAttributesStyle(image, attributes);
        parseAttributesTransform(image, attributes);
        parseAttributesConditional(image, attributes);
        parseAttributesImage(image, attributes);
        this.currentElement.addChild(image);
        this.currentElement = image;
    }

    private void line(Attributes attributes) throws SAXException {
        debug("<line>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Line line = new SVG.Line();
        line.document = this.svgDocument;
        line.parent = this.currentElement;
        parseAttributesCore(line, attributes);
        parseAttributesStyle(line, attributes);
        parseAttributesTransform(line, attributes);
        parseAttributesConditional(line, attributes);
        parseAttributesLine(line, attributes);
        this.currentElement.addChild(line);
    }

    private void linearGradient(Attributes attributes) throws SAXException {
        debug("<linearGradient>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.SvgLinearGradient svgLinearGradient = new SVG.SvgLinearGradient();
        svgLinearGradient.document = this.svgDocument;
        svgLinearGradient.parent = this.currentElement;
        parseAttributesCore(svgLinearGradient, attributes);
        parseAttributesStyle(svgLinearGradient, attributes);
        parseAttributesGradient(svgLinearGradient, attributes);
        parseAttributesLinearGradient(svgLinearGradient, attributes);
        this.currentElement.addChild(svgLinearGradient);
        this.currentElement = svgLinearGradient;
    }

    private void marker(Attributes attributes) throws SAXException {
        debug("<marker>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Marker marker = new SVG.Marker();
        marker.document = this.svgDocument;
        marker.parent = this.currentElement;
        parseAttributesCore(marker, attributes);
        parseAttributesStyle(marker, attributes);
        parseAttributesConditional(marker, attributes);
        parseAttributesViewBox(marker, attributes);
        parseAttributesMarker(marker, attributes);
        this.currentElement.addChild(marker);
        this.currentElement = marker;
    }

    private void mask(Attributes attributes) throws SAXException {
        debug("<mask>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Mask mask = new SVG.Mask();
        mask.document = this.svgDocument;
        mask.parent = this.currentElement;
        parseAttributesCore(mask, attributes);
        parseAttributesStyle(mask, attributes);
        parseAttributesConditional(mask, attributes);
        parseAttributesMask(mask, attributes);
        this.currentElement.addChild(mask);
        this.currentElement = mask;
    }

    private void parseAttributesCircle(SVG.Circle circle, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            switch (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()]) {
                case 12:
                    circle.cx = parseLength(strTrim);
                    break;
                case 13:
                    circle.cy = parseLength(strTrim);
                    break;
                case 14:
                    SVG.Length length = parseLength(strTrim);
                    circle.f2792r = length;
                    if (length.isNegative()) {
                        throw new SAXException("Invalid <circle> element. r cannot be negative");
                    }
                    break;
                    break;
            }
        }
    }

    private void parseAttributesClipPath(SVG.ClipPath clipPath, Attributes attributes) throws SAXException {
        Boolean bool;
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            if (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    bool = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SAXException("Invalid value for attribute clipPathUnits");
                    }
                    bool = Boolean.TRUE;
                }
                clipPath.clipPathUnitsAreUser = bool;
            }
        }
    }

    private void parseAttributesConditional(SVG.SvgConditional svgConditional, Attributes attributes) {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            switch (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()]) {
                case 21:
                    svgConditional.setRequiredFeatures(parseRequiredFeatures(strTrim));
                    break;
                case 22:
                    svgConditional.setRequiredExtensions(strTrim);
                    break;
                case 23:
                    svgConditional.setSystemLanguage(parseSystemLanguage(strTrim));
                    break;
                case 24:
                    svgConditional.setRequiredFormats(parseRequiredFormats(strTrim));
                    break;
                case 25:
                    List<String> fontFamily = parseFontFamily(strTrim);
                    svgConditional.setRequiredFonts(fontFamily != null ? new HashSet(fontFamily) : new HashSet(0));
                    break;
            }
        }
    }

    private void parseAttributesCore(SVG.SvgElementBase svgElementBase, Attributes attributes) throws SAXException {
        Boolean bool;
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String qName = attributes.getQName(i5);
            if (qName.equals("id") || qName.equals("xml:id")) {
                svgElementBase.id = attributes.getValue(i5).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i5).trim();
                if ("default".equals(strTrim)) {
                    bool = Boolean.FALSE;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new SAXException(b.k("Invalid value for \"xml:space\" attribute: ", strTrim));
                    }
                    bool = Boolean.TRUE;
                }
                svgElementBase.spacePreserve = bool;
                return;
            }
        }
    }

    private void parseAttributesEllipse(SVG.Ellipse ellipse, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            switch (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()]) {
                case 10:
                    SVG.Length length = parseLength(strTrim);
                    ellipse.rx = length;
                    if (length.isNegative()) {
                        throw new SAXException("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                    break;
                case 11:
                    SVG.Length length2 = parseLength(strTrim);
                    ellipse.ry = length2;
                    if (length2.isNegative()) {
                        throw new SAXException("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                    break;
                case 12:
                    ellipse.cx = parseLength(strTrim);
                    break;
                case 13:
                    ellipse.cy = parseLength(strTrim);
                    break;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0071, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void parseAttributesGradient(SVG.GradientElement gradientElement, Attributes attributes) throws SAXException {
        Boolean bool;
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 != 6) {
                switch (i6) {
                    case 32:
                        if ("objectBoundingBox".equals(strTrim)) {
                            bool = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new SAXException("Invalid value for attribute gradientUnits");
                            }
                            bool = Boolean.TRUE;
                        }
                        gradientElement.gradientUnitsAreUser = bool;
                        break;
                    case 33:
                        gradientElement.gradientTransform = parseTransformList(strTrim);
                        break;
                    case 34:
                        try {
                            gradientElement.spreadMethod = SVG.GradientSpread.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new SAXException(b.l("Invalid spreadMethod attribute. \"", strTrim, "\" is not a valid value."));
                        }
                        break;
                }
            } else if (XLINK_NAMESPACE.equals(attributes.getURI(i5))) {
                gradientElement.href = strTrim;
            }
        }
    }

    private void parseAttributesImage(SVG.Image image, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 1) {
                image.f2793x = parseLength(strTrim);
            } else if (i6 == 2) {
                image.f2794y = parseLength(strTrim);
            } else if (i6 == 3) {
                SVG.Length length = parseLength(strTrim);
                image.width = length;
                if (length.isNegative()) {
                    throw new SAXException("Invalid <use> element. width cannot be negative");
                }
            } else if (i6 == 4) {
                SVG.Length length2 = parseLength(strTrim);
                image.height = length2;
                if (length2.isNegative()) {
                    throw new SAXException("Invalid <use> element. height cannot be negative");
                }
            } else if (i6 != 6) {
                if (i6 == 7) {
                    parsePreserveAspectRatio(image, strTrim);
                }
            } else if (XLINK_NAMESPACE.equals(attributes.getURI(i5))) {
                image.href = strTrim;
            }
        }
    }

    private void parseAttributesLine(SVG.Line line, Attributes attributes) {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            switch (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()]) {
                case 15:
                    line.f2795x1 = parseLength(strTrim);
                    break;
                case 16:
                    line.f2797y1 = parseLength(strTrim);
                    break;
                case 17:
                    line.f2796x2 = parseLength(strTrim);
                    break;
                case 18:
                    line.f2798y2 = parseLength(strTrim);
                    break;
            }
        }
    }

    private void parseAttributesLinearGradient(SVG.SvgLinearGradient svgLinearGradient, Attributes attributes) {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            switch (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()]) {
                case 15:
                    svgLinearGradient.f2808x1 = parseLength(strTrim);
                    break;
                case 16:
                    svgLinearGradient.f2810y1 = parseLength(strTrim);
                    break;
                case 17:
                    svgLinearGradient.f2809x2 = parseLength(strTrim);
                    break;
                case 18:
                    svgLinearGradient.f2811y2 = parseLength(strTrim);
                    break;
            }
        }
    }

    private void parseAttributesMarker(SVG.Marker marker, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            switch (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()]) {
                case 26:
                    marker.refX = parseLength(strTrim);
                    break;
                case 27:
                    marker.refY = parseLength(strTrim);
                    break;
                case 28:
                    SVG.Length length = parseLength(strTrim);
                    marker.markerWidth = length;
                    if (length.isNegative()) {
                        throw new SAXException("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                    break;
                case 29:
                    SVG.Length length2 = parseLength(strTrim);
                    marker.markerHeight = length2;
                    if (length2.isNegative()) {
                        throw new SAXException("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                    break;
                case 30:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new SAXException("Invalid value for attribute markerUnits");
                        }
                        marker.markerUnitsAreUser = true;
                    } else {
                        marker.markerUnitsAreUser = false;
                    }
                    break;
                case 31:
                    marker.orient = Float.valueOf("auto".equals(strTrim) ? Float.NaN : parseFloat(strTrim));
                    break;
            }
        }
    }

    private void parseAttributesMask(SVG.Mask mask, Attributes attributes) throws SAXException {
        Boolean bool;
        Boolean bool2;
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 1) {
                mask.f2799x = parseLength(strTrim);
            } else if (i6 == 2) {
                mask.f2800y = parseLength(strTrim);
            } else if (i6 == 3) {
                SVG.Length length = parseLength(strTrim);
                mask.width = length;
                if (length.isNegative()) {
                    throw new SAXException("Invalid <mask> element. width cannot be negative");
                }
            } else if (i6 == 4) {
                SVG.Length length2 = parseLength(strTrim);
                mask.height = length2;
                if (length2.isNegative()) {
                    throw new SAXException("Invalid <mask> element. height cannot be negative");
                }
            } else if (i6 == 43) {
                if ("objectBoundingBox".equals(strTrim)) {
                    bool = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SAXException("Invalid value for attribute maskUnits");
                    }
                    bool = Boolean.TRUE;
                }
                mask.maskUnitsAreUser = bool;
            } else if (i6 == 44) {
                if ("objectBoundingBox".equals(strTrim)) {
                    bool2 = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SAXException("Invalid value for attribute maskContentUnits");
                    }
                    bool2 = Boolean.TRUE;
                }
                mask.maskContentUnitsAreUser = bool2;
            } else {
                continue;
            }
        }
    }

    private void parseAttributesPath(SVG.Path path, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 8) {
                path.f2801d = parsePath(strTrim);
            } else if (i6 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(parseFloat(strTrim));
                path.pathLength = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new SAXException("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00bf, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void parseAttributesPattern(SVG.Pattern pattern, Attributes attributes) throws SAXException {
        Boolean bool;
        Boolean bool2;
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 1) {
                pattern.f2802x = parseLength(strTrim);
            } else if (i6 == 2) {
                pattern.f2803y = parseLength(strTrim);
            } else if (i6 == 3) {
                SVG.Length length = parseLength(strTrim);
                pattern.width = length;
                if (length.isNegative()) {
                    throw new SAXException("Invalid <pattern> element. width cannot be negative");
                }
            } else if (i6 == 4) {
                SVG.Length length2 = parseLength(strTrim);
                pattern.height = length2;
                if (length2.isNegative()) {
                    throw new SAXException("Invalid <pattern> element. height cannot be negative");
                }
            } else if (i6 != 6) {
                switch (i6) {
                    case 40:
                        if ("objectBoundingBox".equals(strTrim)) {
                            bool = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new SAXException("Invalid value for attribute patternUnits");
                            }
                            bool = Boolean.TRUE;
                        }
                        pattern.patternUnitsAreUser = bool;
                        break;
                    case 41:
                        if ("objectBoundingBox".equals(strTrim)) {
                            bool2 = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new SAXException("Invalid value for attribute patternContentUnits");
                            }
                            bool2 = Boolean.TRUE;
                        }
                        pattern.patternContentUnitsAreUser = bool2;
                        break;
                    case 42:
                        pattern.patternTransform = parseTransformList(strTrim);
                        break;
                }
            } else if (XLINK_NAMESPACE.equals(attributes.getURI(i5))) {
                pattern.href = strTrim;
            }
        }
    }

    private void parseAttributesPolyLine(SVG.PolyLine polyLine, Attributes attributes, String str) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            if (SVGAttr.fromString(attributes.getLocalName(i5)) == SVGAttr.points) {
                TextScanner textScanner = new TextScanner(attributes.getValue(i5));
                ArrayList arrayList = new ArrayList();
                textScanner.skipWhitespace();
                while (!textScanner.empty()) {
                    float fNextFloat = textScanner.nextFloat();
                    if (Float.isNaN(fNextFloat)) {
                        throw new SAXException(b.l("Invalid <", str, "> points attribute. Non-coordinate content found in list."));
                    }
                    textScanner.skipCommaWhitespace();
                    float fNextFloat2 = textScanner.nextFloat();
                    if (Float.isNaN(fNextFloat2)) {
                        throw new SAXException(b.l("Invalid <", str, "> points attribute. There should be an even number of coordinates."));
                    }
                    textScanner.skipCommaWhitespace();
                    arrayList.add(Float.valueOf(fNextFloat));
                    arrayList.add(Float.valueOf(fNextFloat2));
                }
                polyLine.points = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i6 = 0;
                while (it.hasNext()) {
                    polyLine.points[i6] = ((Float) it.next()).floatValue();
                    i6++;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void parseAttributesRadialGradient(SVG.SvgRadialGradient svgRadialGradient, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 35) {
                svgRadialGradient.fx = parseLength(strTrim);
            } else if (i6 != 36) {
                switch (i6) {
                    case 12:
                        svgRadialGradient.cx = parseLength(strTrim);
                        break;
                    case 13:
                        svgRadialGradient.cy = parseLength(strTrim);
                        break;
                    case 14:
                        SVG.Length length = parseLength(strTrim);
                        svgRadialGradient.f2812r = length;
                        if (length.isNegative()) {
                            throw new SAXException("Invalid <radialGradient> element. r cannot be negative");
                        }
                        break;
                        break;
                }
            } else {
                svgRadialGradient.fy = parseLength(strTrim);
            }
        }
    }

    private void parseAttributesRect(SVG.Rect rect, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 1) {
                rect.f2804x = parseLength(strTrim);
            } else if (i6 == 2) {
                rect.f2805y = parseLength(strTrim);
            } else if (i6 == 3) {
                SVG.Length length = parseLength(strTrim);
                rect.width = length;
                if (length.isNegative()) {
                    throw new SAXException("Invalid <rect> element. width cannot be negative");
                }
            } else if (i6 == 4) {
                SVG.Length length2 = parseLength(strTrim);
                rect.height = length2;
                if (length2.isNegative()) {
                    throw new SAXException("Invalid <rect> element. height cannot be negative");
                }
            } else if (i6 == 10) {
                SVG.Length length3 = parseLength(strTrim);
                rect.rx = length3;
                if (length3.isNegative()) {
                    throw new SAXException("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i6 != 11) {
                continue;
            } else {
                SVG.Length length4 = parseLength(strTrim);
                rect.ry = length4;
                if (length4.isNegative()) {
                    throw new SAXException("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    private void parseAttributesSVG(SVG.Svg svg, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 1) {
                svg.f2806x = parseLength(strTrim);
            } else if (i6 == 2) {
                svg.f2807y = parseLength(strTrim);
            } else if (i6 == 3) {
                SVG.Length length = parseLength(strTrim);
                svg.width = length;
                if (length.isNegative()) {
                    throw new SAXException("Invalid <svg> element. width cannot be negative");
                }
            } else if (i6 == 4) {
                SVG.Length length2 = parseLength(strTrim);
                svg.height = length2;
                if (length2.isNegative()) {
                    throw new SAXException("Invalid <svg> element. height cannot be negative");
                }
            } else if (i6 == 5) {
                svg.version = strTrim;
            }
        }
    }

    private void parseAttributesStop(SVG.Stop stop, Attributes attributes) {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            if (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()] == 37) {
                stop.offset = parseGradientOffset(strTrim);
            }
        }
    }

    private void parseAttributesStyle(SVG.SvgElementBase svgElementBase, Attributes attributes) {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            if (strTrim.length() != 0) {
                int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
                if (i6 == 45) {
                    parseStyle(svgElementBase, strTrim);
                } else if (i6 != 46) {
                    if (svgElementBase.baseStyle == null) {
                        svgElementBase.baseStyle = new SVG.Style();
                    }
                    processStyleProperty(svgElementBase.baseStyle, attributes.getLocalName(i5), attributes.getValue(i5).trim());
                } else {
                    svgElementBase.classNames = CSSParser.parseClassAttribute(strTrim);
                }
            }
        }
    }

    private void parseAttributesTRef(SVG.TRef tRef, Attributes attributes) {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            if (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()] == 6 && XLINK_NAMESPACE.equals(attributes.getURI(i5))) {
                tRef.href = strTrim;
            }
        }
    }

    private void parseAttributesTextPath(SVG.TextPath textPath, Attributes attributes) {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 != 6) {
                if (i6 == 39) {
                    textPath.startOffset = parseLength(strTrim);
                }
            } else if (XLINK_NAMESPACE.equals(attributes.getURI(i5))) {
                textPath.href = strTrim;
            }
        }
    }

    private void parseAttributesTextPosition(SVG.TextPositionedContainer textPositionedContainer, Attributes attributes) {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 1) {
                textPositionedContainer.f2813x = parseLengthList(strTrim);
            } else if (i6 == 2) {
                textPositionedContainer.f2814y = parseLengthList(strTrim);
            } else if (i6 == 19) {
                textPositionedContainer.dx = parseLengthList(strTrim);
            } else if (i6 == 20) {
                textPositionedContainer.dy = parseLengthList(strTrim);
            }
        }
    }

    private void parseAttributesTransform(SVG.HasTransform hasTransform, Attributes attributes) {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            if (SVGAttr.fromString(attributes.getLocalName(i5)) == SVGAttr.transform) {
                hasTransform.setTransform(parseTransformList(attributes.getValue(i5)));
            }
        }
    }

    private void parseAttributesUse(SVG.Use use, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            String localName = attributes.getLocalName(i5);
            int iIndexOf = localName.indexOf(":");
            if (iIndexOf != -1) {
                localName = localName.substring(iIndexOf + 1);
            }
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(localName).ordinal()];
            if (i6 == 1) {
                use.f2815x = parseLength(strTrim);
            } else if (i6 == 2) {
                use.f2816y = parseLength(strTrim);
            } else if (i6 == 3) {
                SVG.Length length = parseLength(strTrim);
                use.width = length;
                if (length.isNegative()) {
                    throw new SAXException("Invalid <use> element. width cannot be negative");
                }
            } else if (i6 == 4) {
                SVG.Length length2 = parseLength(strTrim);
                use.height = length2;
                if (length2.isNegative()) {
                    throw new SAXException("Invalid <use> element. height cannot be negative");
                }
            } else if (i6 == 6) {
                use.href = strTrim;
            }
        }
    }

    private void parseAttributesViewBox(SVG.SvgViewBoxContainer svgViewBoxContainer, Attributes attributes) throws SAXException {
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 7) {
                parsePreserveAspectRatio(svgViewBoxContainer, strTrim);
            } else if (i6 == 86) {
                svgViewBoxContainer.viewBox = parseViewBox(strTrim);
            }
        }
    }

    private void parseCSSStyleSheet(String str) {
        this.svgDocument.addCSSRules(new CSSParser(CSSParser.MediaType.screen).parse(str));
    }

    private static SVG.CSSClipRect parseClip(String str) throws SAXException {
        if ("auto".equals(str)) {
            return null;
        }
        if (!str.toLowerCase(Locale.US).startsWith("rect(")) {
            throw new SAXException("Invalid clip attribute shape. Only rect() is supported.");
        }
        TextScanner textScanner = new TextScanner(str.substring(5));
        textScanner.skipWhitespace();
        SVG.Length lengthOrAuto = parseLengthOrAuto(textScanner);
        textScanner.skipCommaWhitespace();
        SVG.Length lengthOrAuto2 = parseLengthOrAuto(textScanner);
        textScanner.skipCommaWhitespace();
        SVG.Length lengthOrAuto3 = parseLengthOrAuto(textScanner);
        textScanner.skipCommaWhitespace();
        SVG.Length lengthOrAuto4 = parseLengthOrAuto(textScanner);
        textScanner.skipWhitespace();
        if (textScanner.consume(')')) {
            return new SVG.CSSClipRect(lengthOrAuto, lengthOrAuto2, lengthOrAuto3, lengthOrAuto4);
        }
        throw new SAXException("Bad rect() clip definition: ".concat(str));
    }

    private static SVG.Colour parseColour(String str) throws SAXException {
        if (str.charAt(0) == '#') {
            IntegerParser hex = IntegerParser.parseHex(str, 1, str.length());
            if (hex == null) {
                throw new SAXException("Bad hex colour value: ".concat(str));
            }
            int endPos = hex.getEndPos();
            if (endPos == 7) {
                return new SVG.Colour(hex.value());
            }
            if (endPos != 4) {
                throw new SAXException("Bad hex colour value: ".concat(str));
            }
            int iValue = hex.value();
            int i5 = iValue & 3840;
            int i6 = iValue & 240;
            int i7 = iValue & 15;
            return new SVG.Colour(i7 | (i5 << 8) | (i5 << 12) | (i6 << 8) | (i6 << 4) | (i7 << 4));
        }
        if (!str.toLowerCase(Locale.US).startsWith("rgb(")) {
            return parseColourKeyword(str);
        }
        TextScanner textScanner = new TextScanner(str.substring(4));
        textScanner.skipWhitespace();
        float fNextFloat = textScanner.nextFloat();
        if (!Float.isNaN(fNextFloat) && textScanner.consume('%')) {
            fNextFloat = (fNextFloat * 256.0f) / 100.0f;
        }
        float fCheckedNextFloat = textScanner.checkedNextFloat(fNextFloat);
        if (!Float.isNaN(fCheckedNextFloat) && textScanner.consume('%')) {
            fCheckedNextFloat = (fCheckedNextFloat * 256.0f) / 100.0f;
        }
        float fCheckedNextFloat2 = textScanner.checkedNextFloat(fCheckedNextFloat);
        if (!Float.isNaN(fCheckedNextFloat2) && textScanner.consume('%')) {
            fCheckedNextFloat2 = (fCheckedNextFloat2 * 256.0f) / 100.0f;
        }
        textScanner.skipWhitespace();
        if (Float.isNaN(fCheckedNextFloat2) || !textScanner.consume(')')) {
            throw new SAXException("Bad rgb() colour value: ".concat(str));
        }
        return new SVG.Colour((clamp255(fNextFloat) << 16) | (clamp255(fCheckedNextFloat) << 8) | clamp255(fCheckedNextFloat2));
    }

    private static SVG.Colour parseColourKeyword(String str) throws SAXException {
        Integer num = ColourKeywords.get(str.toLowerCase(Locale.US));
        if (num != null) {
            return new SVG.Colour(num.intValue());
        }
        throw new SAXException("Invalid colour keyword: ".concat(str));
    }

    private static SVG.SvgPaint parseColourSpecifer(String str) {
        if (str.equals(NONE)) {
            return null;
        }
        return str.equals(CURRENTCOLOR) ? SVG.CurrentColor.getInstance() : parseColour(str);
    }

    private static float parseFloat(String str) throws SAXException {
        int length = str.length();
        if (length != 0) {
            return parseFloat(str, 0, length);
        }
        throw new SAXException("Invalid float value (empty string)");
    }

    private static void parseFont(SVG.Style style, String str) throws SAXException {
        String strNextToken;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".indexOf("|" + str + '|') != -1) {
            return;
        }
        TextScanner textScanner = new TextScanner(str);
        Integer num = null;
        SVG.Style.FontStyle fontStyleFontStyleKeyword = null;
        String str2 = null;
        while (true) {
            strNextToken = textScanner.nextToken('/');
            textScanner.skipWhitespace();
            if (strNextToken == null) {
                throw new SAXException("Invalid font style attribute: missing font size and family");
            }
            if (num != null && fontStyleFontStyleKeyword != null) {
                break;
            }
            if (!strNextToken.equals("normal") && (num != null || (num = FontWeightKeywords.get(strNextToken)) == null)) {
                if (fontStyleFontStyleKeyword != null || (fontStyleFontStyleKeyword = fontStyleKeyword(strNextToken)) == null) {
                    if (str2 != null || !strNextToken.equals("small-caps")) {
                        break;
                    } else {
                        str2 = strNextToken;
                    }
                }
            }
        }
        SVG.Length fontSize = parseFontSize(strNextToken);
        if (textScanner.consume('/')) {
            textScanner.skipWhitespace();
            String strNextToken2 = textScanner.nextToken();
            if (strNextToken2 == null) {
                throw new SAXException("Invalid font style attribute: missing line-height");
            }
            parseLength(strNextToken2);
            textScanner.skipWhitespace();
        }
        style.fontFamily = parseFontFamily(textScanner.restOfText());
        style.fontSize = fontSize;
        style.fontWeight = Integer.valueOf(num == null ? 400 : num.intValue());
        if (fontStyleFontStyleKeyword == null) {
            fontStyleFontStyleKeyword = SVG.Style.FontStyle.Normal;
        }
        style.fontStyle = fontStyleFontStyleKeyword;
        style.specifiedFlags |= 122880;
    }

    private static List<String> parseFontFamily(String str) {
        TextScanner textScanner = new TextScanner(str);
        ArrayList arrayList = null;
        do {
            String strNextQuotedString = textScanner.nextQuotedString();
            if (strNextQuotedString == null) {
                strNextQuotedString = textScanner.nextToken(',');
            }
            if (strNextQuotedString == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strNextQuotedString);
            textScanner.skipCommaWhitespace();
        } while (!textScanner.empty());
        return arrayList;
    }

    private static SVG.Length parseFontSize(String str) {
        SVG.Length length = FontSizeKeywords.get(str);
        return length == null ? parseLength(str) : length;
    }

    private Float parseGradientOffset(String str) throws SAXException {
        if (str.length() == 0) {
            throw new SAXException("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z5 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z5 = false;
        }
        try {
            float f = parseFloat(str, 0, length);
            float f5 = 100.0f;
            if (z5) {
                f /= 100.0f;
            }
            if (f < 0.0f) {
                f5 = 0.0f;
            } else if (f <= 100.0f) {
                f5 = f;
            }
            return Float.valueOf(f5);
        } catch (NumberFormatException e5) {
            throw new SAXException("Invalid offset value in <stop>: ".concat(str), e5);
        }
    }

    public static SVG.Length parseLength(String str) throws SAXException {
        if (str.length() == 0) {
            throw new SAXException("Invalid length value (empty string)");
        }
        int length = str.length();
        SVG.Unit unitValueOf = SVG.Unit.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            unitValueOf = SVG.Unit.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                unitValueOf = SVG.Unit.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SAXException("Invalid length unit specifier: ".concat(str));
            }
        }
        try {
            return new SVG.Length(parseFloat(str, 0, length), unitValueOf);
        } catch (NumberFormatException e5) {
            throw new SAXException("Invalid length value: ".concat(str), e5);
        }
    }

    private static List<SVG.Length> parseLengthList(String str) throws SAXException {
        if (str.length() == 0) {
            throw new SAXException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        while (!textScanner.empty()) {
            float fNextFloat = textScanner.nextFloat();
            if (Float.isNaN(fNextFloat)) {
                throw new SAXException("Invalid length list value: " + textScanner.ahead());
            }
            SVG.Unit unitNextUnit = textScanner.nextUnit();
            if (unitNextUnit == null) {
                unitNextUnit = SVG.Unit.px;
            }
            arrayList.add(new SVG.Length(fNextFloat, unitNextUnit));
            textScanner.skipCommaWhitespace();
        }
        return arrayList;
    }

    private static SVG.Length parseLengthOrAuto(TextScanner textScanner) {
        return textScanner.consume("auto") ? new SVG.Length(0.0f) : textScanner.nextLength();
    }

    private static float parseOpacity(String str) throws SAXException {
        float f = parseFloat(str);
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        r1.append((char) r12);
        r1.append(" path segment");
        r0.println(r1.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0224, code lost:
    
        r0 = java.lang.System.out;
        r1 = new java.lang.StringBuilder("Bad path coords for ");
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SVG.PathDefinition parsePath(String str) {
        float fPossibleNextFloat;
        float fCheckedNextFloat;
        PrintStream printStream;
        StringBuilder sb;
        float fNextFloat;
        float fCheckedNextFloat2;
        float fCheckedNextFloat3;
        float f;
        float f5;
        float f6;
        SVG.PathDefinition pathDefinition;
        float fCheckedNextFloat4;
        float fCheckedNextFloat5;
        TextScanner textScanner = new TextScanner(str);
        SVG.PathDefinition pathDefinition2 = new SVG.PathDefinition();
        if (textScanner.empty()) {
            return pathDefinition2;
        }
        int iIntValue = textScanner.nextChar().intValue();
        int i5 = 109;
        if (iIntValue != 77 && iIntValue != 109) {
            return pathDefinition2;
        }
        int iIntValue2 = iIntValue;
        float f7 = 0.0f;
        float fNextFloat2 = 0.0f;
        float f8 = 0.0f;
        float fCheckedNextFloat6 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        while (true) {
            textScanner.skipWhitespace();
            switch (iIntValue2) {
                case 65:
                case 97:
                    float fNextFloat3 = textScanner.nextFloat();
                    float fCheckedNextFloat7 = textScanner.checkedNextFloat(fNextFloat3);
                    float fCheckedNextFloat8 = textScanner.checkedNextFloat(fCheckedNextFloat7);
                    Boolean boolCheckedNextFlag = textScanner.checkedNextFlag(Float.valueOf(fCheckedNextFloat8));
                    Boolean boolCheckedNextFlag2 = textScanner.checkedNextFlag(boolCheckedNextFlag);
                    if (boolCheckedNextFlag2 == null) {
                        fCheckedNextFloat = Float.NaN;
                        fPossibleNextFloat = Float.NaN;
                    } else {
                        fPossibleNextFloat = textScanner.possibleNextFloat();
                        fCheckedNextFloat = textScanner.checkedNextFloat(fPossibleNextFloat);
                    }
                    if (!Float.isNaN(fCheckedNextFloat) && fNextFloat3 >= 0.0f && fCheckedNextFloat7 >= 0.0f) {
                        if (iIntValue2 == 97) {
                            fPossibleNextFloat += f7;
                            fCheckedNextFloat += f8;
                        }
                        pathDefinition2.arcTo(fNextFloat3, fCheckedNextFloat7, fCheckedNextFloat8, boolCheckedNextFlag.booleanValue(), boolCheckedNextFlag2.booleanValue(), fPossibleNextFloat, fCheckedNextFloat);
                        f7 = fPossibleNextFloat;
                        fNextFloat2 = f7;
                        f8 = fCheckedNextFloat;
                        fCheckedNextFloat6 = f8;
                        textScanner.skipCommaWhitespace();
                        if (textScanner.empty()) {
                            if (textScanner.hasLetter()) {
                                iIntValue2 = textScanner.nextChar().intValue();
                            }
                            i5 = 109;
                        }
                    }
                    break;
                case 67:
                case 99:
                    fNextFloat = textScanner.nextFloat();
                    float fCheckedNextFloat9 = textScanner.checkedNextFloat(fNextFloat);
                    float fCheckedNextFloat10 = textScanner.checkedNextFloat(fCheckedNextFloat9);
                    float fCheckedNextFloat11 = textScanner.checkedNextFloat(fCheckedNextFloat10);
                    fCheckedNextFloat2 = textScanner.checkedNextFloat(fCheckedNextFloat11);
                    fCheckedNextFloat3 = textScanner.checkedNextFloat(fCheckedNextFloat2);
                    if (Float.isNaN(fCheckedNextFloat3)) {
                        printStream = System.out;
                        sb = new StringBuilder("Bad path coords for ");
                        break;
                    } else {
                        if (iIntValue2 == 99) {
                            fCheckedNextFloat2 += f7;
                            fCheckedNextFloat3 += f8;
                            fNextFloat += f7;
                            fCheckedNextFloat9 += f8;
                            fCheckedNextFloat10 += f7;
                            fCheckedNextFloat11 += f8;
                        }
                        f = fCheckedNextFloat9;
                        f5 = fCheckedNextFloat10;
                        f6 = fCheckedNextFloat11;
                        pathDefinition = pathDefinition2;
                        pathDefinition.cubicTo(fNextFloat, f, f5, f6, fCheckedNextFloat2, fCheckedNextFloat3);
                        fNextFloat2 = f5;
                        f7 = fCheckedNextFloat2;
                        f8 = fCheckedNextFloat3;
                        fCheckedNextFloat6 = f6;
                        textScanner.skipCommaWhitespace();
                        if (textScanner.empty()) {
                        }
                    }
                    break;
                case 72:
                case 104:
                    float fNextFloat4 = textScanner.nextFloat();
                    if (Float.isNaN(fNextFloat4)) {
                        printStream = System.out;
                        sb = new StringBuilder("Bad path coords for ");
                        break;
                    } else {
                        if (iIntValue2 == 104) {
                            fNextFloat4 += f7;
                        }
                        f7 = fNextFloat4;
                        pathDefinition2.lineTo(f7, f8);
                        fNextFloat2 = f7;
                        textScanner.skipCommaWhitespace();
                        if (textScanner.empty()) {
                        }
                    }
                    break;
                case 76:
                case 108:
                    float fNextFloat5 = textScanner.nextFloat();
                    float fCheckedNextFloat12 = textScanner.checkedNextFloat(fNextFloat5);
                    if (Float.isNaN(fCheckedNextFloat12)) {
                        printStream = System.out;
                        sb = new StringBuilder("Bad path coords for ");
                        break;
                    } else {
                        if (iIntValue2 == 108) {
                            fNextFloat5 += f7;
                            fCheckedNextFloat12 += f8;
                        }
                        f7 = fNextFloat5;
                        f8 = fCheckedNextFloat12;
                        pathDefinition2.lineTo(f7, f8);
                        fNextFloat2 = f7;
                        fCheckedNextFloat6 = f8;
                        textScanner.skipCommaWhitespace();
                        if (textScanner.empty()) {
                        }
                    }
                    break;
                case 77:
                case 109:
                    float fNextFloat6 = textScanner.nextFloat();
                    float fCheckedNextFloat13 = textScanner.checkedNextFloat(fNextFloat6);
                    if (Float.isNaN(fCheckedNextFloat13)) {
                        printStream = System.out;
                        sb = new StringBuilder("Bad path coords for ");
                        break;
                    } else {
                        if (iIntValue2 == i5 && !pathDefinition2.isEmpty()) {
                            fNextFloat6 += f7;
                            fCheckedNextFloat13 += f8;
                        }
                        f7 = fNextFloat6;
                        f8 = fCheckedNextFloat13;
                        pathDefinition2.moveTo(f7, f8);
                        fNextFloat2 = f7;
                        f9 = fNextFloat2;
                        fCheckedNextFloat6 = f8;
                        f10 = fCheckedNextFloat6;
                        iIntValue2 = iIntValue2 != i5 ? 76 : 108;
                        textScanner.skipCommaWhitespace();
                        if (textScanner.empty()) {
                        }
                    }
                    break;
                case 81:
                case R.styleable.AppCompatTheme_toolbarStyle /* 113 */:
                    fNextFloat2 = textScanner.nextFloat();
                    fCheckedNextFloat6 = textScanner.checkedNextFloat(fNextFloat2);
                    fCheckedNextFloat4 = textScanner.checkedNextFloat(fCheckedNextFloat6);
                    fCheckedNextFloat5 = textScanner.checkedNextFloat(fCheckedNextFloat4);
                    if (Float.isNaN(fCheckedNextFloat5)) {
                        printStream = System.out;
                        sb = new StringBuilder("Bad path coords for ");
                        break;
                    } else {
                        if (iIntValue2 == 113) {
                            fCheckedNextFloat4 += f7;
                            fCheckedNextFloat5 += f8;
                            fNextFloat2 += f7;
                            fCheckedNextFloat6 += f8;
                        }
                        f7 = fCheckedNextFloat4;
                        f8 = fCheckedNextFloat5;
                        pathDefinition2.quadTo(fNextFloat2, fCheckedNextFloat6, f7, f8);
                        textScanner.skipCommaWhitespace();
                        if (textScanner.empty()) {
                        }
                    }
                    break;
                case 83:
                case R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                    fNextFloat = (f7 * 2.0f) - fNextFloat2;
                    float f11 = (2.0f * f8) - fCheckedNextFloat6;
                    float fNextFloat7 = textScanner.nextFloat();
                    float fCheckedNextFloat14 = textScanner.checkedNextFloat(fNextFloat7);
                    fCheckedNextFloat2 = textScanner.checkedNextFloat(fCheckedNextFloat14);
                    fCheckedNextFloat3 = textScanner.checkedNextFloat(fCheckedNextFloat2);
                    if (Float.isNaN(fCheckedNextFloat3)) {
                        printStream = System.out;
                        sb = new StringBuilder("Bad path coords for ");
                        break;
                    } else {
                        if (iIntValue2 == 115) {
                            fCheckedNextFloat2 += f7;
                            fCheckedNextFloat3 += f8;
                            fNextFloat7 += f7;
                            fCheckedNextFloat14 += f8;
                        }
                        f5 = fNextFloat7;
                        f6 = fCheckedNextFloat14;
                        pathDefinition = pathDefinition2;
                        f = f11;
                        pathDefinition.cubicTo(fNextFloat, f, f5, f6, fCheckedNextFloat2, fCheckedNextFloat3);
                        fNextFloat2 = f5;
                        f7 = fCheckedNextFloat2;
                        f8 = fCheckedNextFloat3;
                        fCheckedNextFloat6 = f6;
                        textScanner.skipCommaWhitespace();
                        if (textScanner.empty()) {
                        }
                    }
                    break;
                case 84:
                case R.styleable.AppCompatTheme_viewInflaterClass /* 116 */:
                    fNextFloat2 = (f7 * 2.0f) - fNextFloat2;
                    fCheckedNextFloat6 = (2.0f * f8) - fCheckedNextFloat6;
                    fCheckedNextFloat4 = textScanner.nextFloat();
                    fCheckedNextFloat5 = textScanner.checkedNextFloat(fCheckedNextFloat4);
                    if (Float.isNaN(fCheckedNextFloat5)) {
                        printStream = System.out;
                        sb = new StringBuilder("Bad path coords for ");
                        break;
                    } else {
                        if (iIntValue2 == 116) {
                            fCheckedNextFloat4 += f7;
                            fCheckedNextFloat5 += f8;
                        }
                        f7 = fCheckedNextFloat4;
                        f8 = fCheckedNextFloat5;
                        pathDefinition2.quadTo(fNextFloat2, fCheckedNextFloat6, f7, f8);
                        textScanner.skipCommaWhitespace();
                        if (textScanner.empty()) {
                        }
                    }
                    break;
                case 86:
                case R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                    float fNextFloat8 = textScanner.nextFloat();
                    if (Float.isNaN(fNextFloat8)) {
                        printStream = System.out;
                        sb = new StringBuilder("Bad path coords for ");
                        break;
                    } else {
                        if (iIntValue2 == 118) {
                            fNextFloat8 += f8;
                        }
                        f8 = fNextFloat8;
                        pathDefinition2.lineTo(f7, f8);
                        fCheckedNextFloat6 = f8;
                        textScanner.skipCommaWhitespace();
                        if (textScanner.empty()) {
                        }
                    }
                    break;
                case 90:
                case R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                    pathDefinition2.close();
                    f7 = f9;
                    fNextFloat2 = f7;
                    f8 = f10;
                    fCheckedNextFloat6 = f8;
                    textScanner.skipCommaWhitespace();
                    if (textScanner.empty()) {
                    }
                    break;
            }
            return pathDefinition2;
        }
    }

    private static Set<String> parseRequiredFeatures(String str) {
        TextScanner textScanner = new TextScanner(str);
        HashSet hashSet = new HashSet();
        while (!textScanner.empty()) {
            String strNextToken = textScanner.nextToken();
            hashSet.add(strNextToken.startsWith(FEATURE_STRING_PREFIX) ? strNextToken.substring(35) : "UNSUPPORTED");
            textScanner.skipWhitespace();
        }
        return hashSet;
    }

    private static Set<String> parseRequiredFormats(String str) {
        TextScanner textScanner = new TextScanner(str);
        HashSet hashSet = new HashSet();
        while (!textScanner.empty()) {
            hashSet.add(textScanner.nextToken());
            textScanner.skipWhitespace();
        }
        return hashSet;
    }

    private static void parseStyle(SVG.SvgElementBase svgElementBase, String str) {
        TextScanner textScanner = new TextScanner(str.replaceAll("/\\*.*?\\*/", GcodePreprocessorUtils.EMPTY));
        while (true) {
            String strNextToken = textScanner.nextToken(':');
            textScanner.skipWhitespace();
            if (!textScanner.consume(':')) {
                return;
            }
            textScanner.skipWhitespace();
            String strNextToken2 = textScanner.nextToken(';');
            if (strNextToken2 == null) {
                return;
            }
            textScanner.skipWhitespace();
            if (textScanner.empty() || textScanner.consume(';')) {
                if (svgElementBase.style == null) {
                    svgElementBase.style = new SVG.Style();
                }
                processStyleProperty(svgElementBase.style, strNextToken, strNextToken2);
                textScanner.skipWhitespace();
            }
        }
    }

    private static Set<String> parseSystemLanguage(String str) {
        TextScanner textScanner = new TextScanner(str);
        HashSet hashSet = new HashSet();
        while (!textScanner.empty()) {
            String strNextToken = textScanner.nextToken();
            int iIndexOf = strNextToken.indexOf(45);
            if (iIndexOf != -1) {
                strNextToken = strNextToken.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strNextToken, GcodePreprocessorUtils.EMPTY, GcodePreprocessorUtils.EMPTY).getLanguage());
            textScanner.skipWhitespace();
        }
        return hashSet;
    }

    public static SVG.Box parseViewBox(String str) throws SAXException {
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        float fNextFloat = textScanner.nextFloat();
        textScanner.skipCommaWhitespace();
        float fNextFloat2 = textScanner.nextFloat();
        textScanner.skipCommaWhitespace();
        float fNextFloat3 = textScanner.nextFloat();
        textScanner.skipCommaWhitespace();
        float fNextFloat4 = textScanner.nextFloat();
        if (Float.isNaN(fNextFloat) || Float.isNaN(fNextFloat2) || Float.isNaN(fNextFloat3) || Float.isNaN(fNextFloat4)) {
            throw new SAXException("Invalid viewBox definition - should have four numbers");
        }
        if (fNextFloat3 < 0.0f) {
            throw new SAXException("Invalid viewBox. width cannot be negative");
        }
        if (fNextFloat4 >= 0.0f) {
            return new SVG.Box(fNextFloat, fNextFloat2, fNextFloat3, fNextFloat4);
        }
        throw new SAXException("Invalid viewBox. height cannot be negative");
    }

    private void path(Attributes attributes) throws SAXException {
        debug("<path>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Path path = new SVG.Path();
        path.document = this.svgDocument;
        path.parent = this.currentElement;
        parseAttributesCore(path, attributes);
        parseAttributesStyle(path, attributes);
        parseAttributesTransform(path, attributes);
        parseAttributesConditional(path, attributes);
        parseAttributesPath(path, attributes);
        this.currentElement.addChild(path);
    }

    private void pattern(Attributes attributes) throws SAXException {
        debug("<pattern>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Pattern pattern = new SVG.Pattern();
        pattern.document = this.svgDocument;
        pattern.parent = this.currentElement;
        parseAttributesCore(pattern, attributes);
        parseAttributesStyle(pattern, attributes);
        parseAttributesConditional(pattern, attributes);
        parseAttributesViewBox(pattern, attributes);
        parseAttributesPattern(pattern, attributes);
        this.currentElement.addChild(pattern);
        this.currentElement = pattern;
    }

    private void polygon(Attributes attributes) throws SAXException {
        debug("<polygon>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.PolyLine polygon = new SVG.Polygon();
        polygon.document = this.svgDocument;
        polygon.parent = this.currentElement;
        parseAttributesCore(polygon, attributes);
        parseAttributesStyle(polygon, attributes);
        parseAttributesTransform(polygon, attributes);
        parseAttributesConditional(polygon, attributes);
        parseAttributesPolyLine(polygon, attributes, "polygon");
        this.currentElement.addChild(polygon);
    }

    private void polyline(Attributes attributes) throws SAXException {
        debug("<polyline>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.PolyLine polyLine = new SVG.PolyLine();
        polyLine.document = this.svgDocument;
        polyLine.parent = this.currentElement;
        parseAttributesCore(polyLine, attributes);
        parseAttributesStyle(polyLine, attributes);
        parseAttributesTransform(polyLine, attributes);
        parseAttributesConditional(polyLine, attributes);
        parseAttributesPolyLine(polyLine, attributes, "polyline");
        this.currentElement.addChild(polyLine);
    }

    public static void processStyleProperty(SVG.Style style, String str, String str2) {
        long j5;
        long j6;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        switch (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(str).ordinal()]) {
            case 47:
                style.fill = parsePaintSpecifier(str2, "fill");
                j5 = style.specifiedFlags;
                j6 = 1;
                break;
            case 48:
                style.fillRule = parseFillRule(str2);
                j5 = style.specifiedFlags;
                j6 = 2;
                break;
            case 49:
                style.fillOpacity = Float.valueOf(parseOpacity(str2));
                j5 = style.specifiedFlags;
                j6 = 4;
                break;
            case 50:
                style.stroke = parsePaintSpecifier(str2, "stroke");
                j5 = style.specifiedFlags;
                j6 = 8;
                break;
            case 51:
                style.strokeOpacity = Float.valueOf(parseOpacity(str2));
                j5 = style.specifiedFlags;
                j6 = 16;
                break;
            case 52:
                style.strokeWidth = parseLength(str2);
                j5 = style.specifiedFlags;
                j6 = 32;
                break;
            case 53:
                style.strokeLineCap = parseStrokeLineCap(str2);
                j5 = style.specifiedFlags;
                j6 = 64;
                break;
            case 54:
                style.strokeLineJoin = parseStrokeLineJoin(str2);
                j5 = style.specifiedFlags;
                j6 = 128;
                break;
            case 55:
                style.strokeMiterLimit = Float.valueOf(parseFloat(str2));
                j5 = style.specifiedFlags;
                j6 = 256;
                break;
            case 56:
                if (NONE.equals(str2)) {
                    style.strokeDashArray = null;
                } else {
                    style.strokeDashArray = parseStrokeDashArray(str2);
                }
                j5 = style.specifiedFlags;
                j6 = 512;
                break;
            case 57:
                style.strokeDashOffset = parseLength(str2);
                j5 = style.specifiedFlags;
                j6 = 1024;
                break;
            case 58:
                style.opacity = Float.valueOf(parseOpacity(str2));
                j5 = style.specifiedFlags;
                j6 = 2048;
                break;
            case 59:
                style.color = parseColour(str2);
                j5 = style.specifiedFlags;
                j6 = 4096;
                break;
            case 60:
                parseFont(style, str2);
                return;
            case 61:
                style.fontFamily = parseFontFamily(str2);
                j5 = style.specifiedFlags;
                j6 = 8192;
                break;
            case 62:
                style.fontSize = parseFontSize(str2);
                j5 = style.specifiedFlags;
                j6 = 16384;
                break;
            case 63:
                style.fontWeight = parseFontWeight(str2);
                j5 = style.specifiedFlags;
                j6 = 32768;
                break;
            case 64:
                style.fontStyle = parseFontStyle(str2);
                j5 = style.specifiedFlags;
                j6 = 65536;
                break;
            case 65:
                style.textDecoration = parseTextDecoration(str2);
                j5 = style.specifiedFlags;
                j6 = 131072;
                break;
            case 66:
                style.direction = parseTextDirection(str2);
                j5 = style.specifiedFlags;
                j6 = 68719476736L;
                break;
            case 67:
                style.textAnchor = parseTextAnchor(str2);
                j5 = style.specifiedFlags;
                j6 = 262144;
                break;
            case 68:
                style.overflow = parseOverflow(str2);
                j5 = style.specifiedFlags;
                j6 = 524288;
                break;
            case 69:
                String functionalIRI = parseFunctionalIRI(str2, str);
                style.markerStart = functionalIRI;
                style.markerMid = functionalIRI;
                style.markerEnd = functionalIRI;
                j5 = style.specifiedFlags;
                j6 = 14680064;
                break;
            case 70:
                style.markerStart = parseFunctionalIRI(str2, str);
                j5 = style.specifiedFlags;
                j6 = 2097152;
                break;
            case 71:
                style.markerMid = parseFunctionalIRI(str2, str);
                j5 = style.specifiedFlags;
                j6 = 4194304;
                break;
            case 72:
                style.markerEnd = parseFunctionalIRI(str2, str);
                j5 = style.specifiedFlags;
                j6 = 8388608;
                break;
            case 73:
                if (str2.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor) < 0) {
                    if (VALID_DISPLAY_VALUES.indexOf("|" + str2 + '|') != -1) {
                        style.display = Boolean.valueOf(!str2.equals(NONE));
                        j5 = style.specifiedFlags;
                        j6 = 16777216;
                    }
                    break;
                }
                throw new SAXException("Invalid value for \"display\" attribute: ".concat(str2));
            case 74:
                if (str2.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor) < 0) {
                    if (VALID_VISIBILITY_VALUES.indexOf("|" + str2 + '|') != -1) {
                        style.visibility = Boolean.valueOf(str2.equals("visible"));
                        j5 = style.specifiedFlags;
                        j6 = 33554432;
                    }
                    break;
                }
                throw new SAXException("Invalid value for \"visibility\" attribute: ".concat(str2));
            case 75:
                style.stopColor = str2.equals(CURRENTCOLOR) ? SVG.CurrentColor.getInstance() : parseColour(str2);
                j5 = style.specifiedFlags;
                j6 = 67108864;
                break;
            case 76:
                style.stopOpacity = Float.valueOf(parseOpacity(str2));
                j5 = style.specifiedFlags;
                j6 = 134217728;
                break;
            case 77:
                style.clip = parseClip(str2);
                j5 = style.specifiedFlags;
                j6 = 1048576;
                break;
            case 78:
                style.clipPath = parseFunctionalIRI(str2, str);
                j5 = style.specifiedFlags;
                j6 = 268435456;
                break;
            case 79:
                style.clipRule = parseFillRule(str2);
                j5 = style.specifiedFlags;
                j6 = 536870912;
                break;
            case 80:
                style.mask = parseFunctionalIRI(str2, str);
                j5 = style.specifiedFlags;
                j6 = 1073741824;
                break;
            case 81:
                style.solidColor = str2.equals(CURRENTCOLOR) ? SVG.CurrentColor.getInstance() : parseColour(str2);
                j5 = style.specifiedFlags;
                j6 = 2147483648L;
                break;
            case 82:
                style.solidOpacity = Float.valueOf(parseOpacity(str2));
                j5 = style.specifiedFlags;
                j6 = 4294967296L;
                break;
            case 83:
                style.viewportFill = str2.equals(CURRENTCOLOR) ? SVG.CurrentColor.getInstance() : parseColour(str2);
                j5 = style.specifiedFlags;
                j6 = 8589934592L;
                break;
            case 84:
                style.viewportFillOpacity = Float.valueOf(parseOpacity(str2));
                j5 = style.specifiedFlags;
                j6 = 17179869184L;
                break;
            case 85:
                style.vectorEffect = parseVectorEffect(str2);
                j5 = style.specifiedFlags;
                j6 = 34359738368L;
                break;
            default:
                return;
        }
        style.specifiedFlags = j5 | j6;
    }

    private void radialGradient(Attributes attributes) throws SAXException {
        debug("<radialGradient>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.SvgRadialGradient svgRadialGradient = new SVG.SvgRadialGradient();
        svgRadialGradient.document = this.svgDocument;
        svgRadialGradient.parent = this.currentElement;
        parseAttributesCore(svgRadialGradient, attributes);
        parseAttributesStyle(svgRadialGradient, attributes);
        parseAttributesGradient(svgRadialGradient, attributes);
        parseAttributesRadialGradient(svgRadialGradient, attributes);
        this.currentElement.addChild(svgRadialGradient);
        this.currentElement = svgRadialGradient;
    }

    private void rect(Attributes attributes) throws SAXException {
        debug("<rect>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Rect rect = new SVG.Rect();
        rect.document = this.svgDocument;
        rect.parent = this.currentElement;
        parseAttributesCore(rect, attributes);
        parseAttributesStyle(rect, attributes);
        parseAttributesTransform(rect, attributes);
        parseAttributesConditional(rect, attributes);
        parseAttributesRect(rect, attributes);
        this.currentElement.addChild(rect);
    }

    private void solidColor(Attributes attributes) throws SAXException {
        debug("<solidColor>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.SolidColor solidColor = new SVG.SolidColor();
        solidColor.document = this.svgDocument;
        solidColor.parent = this.currentElement;
        parseAttributesCore(solidColor, attributes);
        parseAttributesStyle(solidColor, attributes);
        this.currentElement.addChild(solidColor);
        this.currentElement = solidColor;
    }

    private void stop(Attributes attributes) throws SAXException {
        debug("<stop>", new Object[0]);
        SVG.SvgContainer svgContainer = this.currentElement;
        if (svgContainer == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        if (!(svgContainer instanceof SVG.GradientElement)) {
            throw new SAXException("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        SVG.Stop stop = new SVG.Stop();
        stop.document = this.svgDocument;
        stop.parent = this.currentElement;
        parseAttributesCore(stop, attributes);
        parseAttributesStyle(stop, attributes);
        parseAttributesStop(stop, attributes);
        this.currentElement.addChild(stop);
        this.currentElement = stop;
    }

    private void style(Attributes attributes) throws SAXException {
        debug("<style>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        String str = "all";
        boolean zEquals = true;
        for (int i5 = 0; i5 < attributes.getLength(); i5++) {
            String strTrim = attributes.getValue(i5).trim();
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGAttr[SVGAttr.fromString(attributes.getLocalName(i5)).ordinal()];
            if (i6 == 87) {
                zEquals = strTrim.equals("text/css");
            } else if (i6 == 88) {
                str = strTrim;
            }
        }
        if (zEquals && CSSParser.mediaMatches(str, CSSParser.MediaType.screen)) {
            this.inStyleElement = true;
        } else {
            this.ignoring = true;
            this.ignoreDepth = 1;
        }
    }

    private void svg(Attributes attributes) throws SAXException {
        debug("<svg>", new Object[0]);
        SVG.Svg svg = new SVG.Svg();
        svg.document = this.svgDocument;
        svg.parent = this.currentElement;
        parseAttributesCore(svg, attributes);
        parseAttributesStyle(svg, attributes);
        parseAttributesConditional(svg, attributes);
        parseAttributesViewBox(svg, attributes);
        parseAttributesSVG(svg, attributes);
        SVG.SvgContainer svgContainer = this.currentElement;
        if (svgContainer == null) {
            this.svgDocument.setRootElement(svg);
        } else {
            svgContainer.addChild(svg);
        }
        this.currentElement = svg;
    }

    private void symbol(Attributes attributes) throws SAXException {
        debug("<symbol>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.SvgViewBoxContainer symbol = new SVG.Symbol();
        symbol.document = this.svgDocument;
        symbol.parent = this.currentElement;
        parseAttributesCore(symbol, attributes);
        parseAttributesStyle(symbol, attributes);
        parseAttributesConditional(symbol, attributes);
        parseAttributesViewBox(symbol, attributes);
        this.currentElement.addChild(symbol);
        this.currentElement = symbol;
    }

    private void text(Attributes attributes) throws SAXException {
        debug("<text>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Text text = new SVG.Text();
        text.document = this.svgDocument;
        text.parent = this.currentElement;
        parseAttributesCore(text, attributes);
        parseAttributesStyle(text, attributes);
        parseAttributesTransform(text, attributes);
        parseAttributesConditional(text, attributes);
        parseAttributesTextPosition(text, attributes);
        this.currentElement.addChild(text);
        this.currentElement = text;
    }

    private void textPath(Attributes attributes) throws SAXException {
        debug("<textPath>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.TextPath textPath = new SVG.TextPath();
        textPath.document = this.svgDocument;
        textPath.parent = this.currentElement;
        parseAttributesCore(textPath, attributes);
        parseAttributesStyle(textPath, attributes);
        parseAttributesConditional(textPath, attributes);
        parseAttributesTextPath(textPath, attributes);
        this.currentElement.addChild(textPath);
        this.currentElement = textPath;
        SVG.SvgContainer svgContainer = textPath.parent;
        textPath.setTextRoot(svgContainer instanceof SVG.TextRoot ? (SVG.TextRoot) svgContainer : ((SVG.TextChild) svgContainer).getTextRoot());
    }

    private void tref(Attributes attributes) throws SAXException {
        debug("<tref>", new Object[0]);
        SVG.SvgContainer svgContainer = this.currentElement;
        if (svgContainer == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        if (!(svgContainer instanceof SVG.TextContainer)) {
            throw new SAXException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        SVG.TRef tRef = new SVG.TRef();
        tRef.document = this.svgDocument;
        tRef.parent = this.currentElement;
        parseAttributesCore(tRef, attributes);
        parseAttributesStyle(tRef, attributes);
        parseAttributesConditional(tRef, attributes);
        parseAttributesTRef(tRef, attributes);
        this.currentElement.addChild(tRef);
        SVG.SvgContainer svgContainer2 = tRef.parent;
        tRef.setTextRoot(svgContainer2 instanceof SVG.TextRoot ? (SVG.TextRoot) svgContainer2 : ((SVG.TextChild) svgContainer2).getTextRoot());
    }

    private void tspan(Attributes attributes) throws SAXException {
        debug("<tspan>", new Object[0]);
        SVG.SvgContainer svgContainer = this.currentElement;
        if (svgContainer == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        if (!(svgContainer instanceof SVG.TextContainer)) {
            throw new SAXException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        SVG.TSpan tSpan = new SVG.TSpan();
        tSpan.document = this.svgDocument;
        tSpan.parent = this.currentElement;
        parseAttributesCore(tSpan, attributes);
        parseAttributesStyle(tSpan, attributes);
        parseAttributesConditional(tSpan, attributes);
        parseAttributesTextPosition(tSpan, attributes);
        this.currentElement.addChild(tSpan);
        this.currentElement = tSpan;
        SVG.SvgContainer svgContainer2 = tSpan.parent;
        tSpan.setTextRoot(svgContainer2 instanceof SVG.TextRoot ? (SVG.TextRoot) svgContainer2 : ((SVG.TextChild) svgContainer2).getTextRoot());
    }

    private void use(Attributes attributes) throws SAXException {
        debug("<use>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Use use = new SVG.Use();
        use.document = this.svgDocument;
        use.parent = this.currentElement;
        parseAttributesCore(use, attributes);
        parseAttributesStyle(use, attributes);
        parseAttributesTransform(use, attributes);
        parseAttributesConditional(use, attributes);
        parseAttributesUse(use, attributes);
        this.currentElement.addChild(use);
        this.currentElement = use;
    }

    private void view(Attributes attributes) throws SAXException {
        debug("<view>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.SvgViewBoxContainer view = new SVG.View();
        view.document = this.svgDocument;
        view.parent = this.currentElement;
        parseAttributesCore(view, attributes);
        parseAttributesConditional(view, attributes);
        parseAttributesViewBox(view, attributes);
        this.currentElement.addChild(view);
        this.currentElement = view;
    }

    private void zwitch(Attributes attributes) throws SAXException {
        debug("<switch>", new Object[0]);
        if (this.currentElement == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.Switch r0 = new SVG.Switch();
        r0.document = this.svgDocument;
        r0.parent = this.currentElement;
        parseAttributesCore(r0, attributes);
        parseAttributesStyle(r0, attributes);
        parseAttributesTransform(r0, attributes);
        parseAttributesConditional(r0, attributes);
        this.currentElement.addChild(r0);
        this.currentElement = r0;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i5, int i6) {
        StringBuilder sb;
        if (this.ignoring) {
            return;
        }
        if (this.inMetadataElement) {
            if (this.metadataElementContents == null) {
                this.metadataElementContents = new StringBuilder(i6);
            }
            sb = this.metadataElementContents;
        } else {
            if (!this.inStyleElement) {
                SVG.SvgContainer svgContainer = this.currentElement;
                if (svgContainer instanceof SVG.TextContainer) {
                    SVG.SvgConditionalContainer svgConditionalContainer = (SVG.SvgConditionalContainer) svgContainer;
                    int size = svgConditionalContainer.children.size();
                    SVG.SvgObject svgObject = size == 0 ? null : svgConditionalContainer.children.get(size - 1);
                    if (!(svgObject instanceof SVG.TextSequence)) {
                        ((SVG.SvgConditionalContainer) this.currentElement).addChild(new SVG.TextSequence(new String(cArr, i5, i6)));
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    SVG.TextSequence textSequence = (SVG.TextSequence) svgObject;
                    sb2.append(textSequence.text);
                    sb2.append(new String(cArr, i5, i6));
                    textSequence.text = sb2.toString();
                    return;
                }
                return;
            }
            if (this.styleElementContents == null) {
                this.styleElementContents = new StringBuilder(i6);
            }
            sb = this.styleElementContents;
        }
        sb.append(cArr, i5, i6);
    }

    @Override // org.xml.sax.ext.DefaultHandler2, org.xml.sax.ext.LexicalHandler
    public void comment(char[] cArr, int i5, int i6) {
        if (!this.ignoring && this.inStyleElement) {
            if (this.styleElementContents == null) {
                this.styleElementContents = new StringBuilder(i6);
            }
            this.styleElementContents.append(cArr, i5, i6);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) {
        if (this.ignoring) {
            int i5 = this.ignoreDepth - 1;
            this.ignoreDepth = i5;
            if (i5 == 0) {
                this.ignoring = false;
                return;
            }
        }
        if (SVG_NAMESPACE.equals(str) || GcodePreprocessorUtils.EMPTY.equals(str)) {
            int i6 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[SVGElem.fromString(str3).ordinal()];
            if (i6 != 1 && i6 != 2 && i6 != 3 && i6 != 4 && i6 != 5 && i6 != 13 && i6 != 14) {
                switch (i6) {
                    case 22:
                    case 23:
                        this.inMetadataElement = false;
                        StringBuilder sb = this.metadataElementContents;
                        if (sb != null) {
                            SVGElem sVGElem = this.metadataTag;
                            if (sVGElem == SVGElem.title) {
                                this.svgDocument.setTitle(sb.toString());
                            } else if (sVGElem == SVGElem.desc) {
                                this.svgDocument.setDesc(sb.toString());
                            }
                            this.metadataElementContents.setLength(0);
                        }
                        break;
                    case 30:
                        StringBuilder sb2 = this.styleElementContents;
                        if (sb2 != null) {
                            this.inStyleElement = false;
                            parseCSSStyleSheet(sb2.toString());
                            this.styleElementContents.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.currentElement = ((SVG.SvgObject) this.currentElement).parent;
        }
    }

    public SVG getDocument() {
        return this.svgDocument;
    }

    public SVG parse(InputStream inputStream) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i5 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i5 == 35615) {
                inputStream = new GZIPInputStream(inputStream);
            }
        } catch (IOException unused) {
        }
        try {
            try {
                try {
                    try {
                        XMLReader xMLReader = saxFactory.newSAXParser().getXMLReader();
                        xMLReader.setContentHandler(this);
                        xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", this);
                        xMLReader.parse(new InputSource(inputStream));
                        inputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                } catch (SAXException e6) {
                    throw new SVGParseException("SVG parse error: " + e6.getMessage(), e6);
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e8) {
            throw new SVGParseException("File error", e8);
        } catch (ParserConfigurationException e9) {
            e9.printStackTrace();
            inputStream.close();
        }
        return this.svgDocument;
    }

    public void setSupportedFormats(String[] strArr) {
        HashSet hashSet = new HashSet(strArr.length);
        this.supportedFormats = hashSet;
        Collections.addAll(hashSet, strArr);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() {
        this.svgDocument = new SVG();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        if (this.ignoring) {
            this.ignoreDepth++;
        }
        if (SVG_NAMESPACE.equals(str) || GcodePreprocessorUtils.EMPTY.equals(str)) {
            SVGElem sVGElemFromString = SVGElem.fromString(str3);
            switch (AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVGParser$SVGElem[sVGElemFromString.ordinal()]) {
                case 1:
                    svg(attributes);
                    break;
                case 2:
                case 3:
                    g(attributes);
                    break;
                case 4:
                    defs(attributes);
                    break;
                case 5:
                    use(attributes);
                    break;
                case 6:
                    path(attributes);
                    break;
                case 7:
                    rect(attributes);
                    break;
                case 8:
                    circle(attributes);
                    break;
                case 9:
                    ellipse(attributes);
                    break;
                case 10:
                    line(attributes);
                    break;
                case 11:
                    polyline(attributes);
                    break;
                case 12:
                    polygon(attributes);
                    break;
                case 13:
                    text(attributes);
                    break;
                case 14:
                    tspan(attributes);
                    break;
                case 15:
                    tref(attributes);
                    break;
                case 16:
                    zwitch(attributes);
                    break;
                case 17:
                    symbol(attributes);
                    break;
                case 18:
                    marker(attributes);
                    break;
                case 19:
                    linearGradient(attributes);
                    break;
                case 20:
                    radialGradient(attributes);
                    break;
                case 21:
                    stop(attributes);
                    break;
                case 22:
                case 23:
                    this.inMetadataElement = true;
                    this.metadataTag = sVGElemFromString;
                    break;
                case 24:
                    clipPath(attributes);
                    break;
                case 25:
                    textPath(attributes);
                    break;
                case 26:
                    pattern(attributes);
                    break;
                case 27:
                    image(attributes);
                    break;
                case 28:
                    view(attributes);
                    break;
                case 29:
                    mask(attributes);
                    break;
                case 30:
                    style(attributes);
                    break;
                case 31:
                    solidColor(attributes);
                    break;
                default:
                    this.ignoring = true;
                    this.ignoreDepth = 1;
                    break;
            }
        }
    }

    private void dumpNode(SVG.SvgObject svgObject, String str) {
        if (svgObject instanceof SVG.SvgConditionalContainer) {
            String strC = f.c(str, "  ");
            Iterator<SVG.SvgObject> it = ((SVG.SvgConditionalContainer) svgObject).children.iterator();
            while (it.hasNext()) {
                dumpNode(it.next(), strC);
            }
        }
    }

    private static SVG.Style.FillRule parseFillRule(String str) throws SAXException {
        if ("nonzero".equals(str)) {
            return SVG.Style.FillRule.NonZero;
        }
        if ("evenodd".equals(str)) {
            return SVG.Style.FillRule.EvenOdd;
        }
        throw new SAXException(b.k("Invalid fill-rule property: ", str));
    }

    private static float parseFloat(String str, int i5, int i6) throws SAXException {
        float number = new NumberParser().parseNumber(str, i5, i6);
        if (Float.isNaN(number)) {
            throw new SAXException(b.k("Invalid float value: ", str));
        }
        return number;
    }

    private static String parseFunctionalIRI(String str, String str2) throws SAXException {
        if (str.equals(NONE)) {
            return null;
        }
        if (str.startsWith("url(") && str.endsWith(")")) {
            return str.substring(4, str.length() - 1).trim();
        }
        throw new SAXException(b.l("Bad ", str2, " attribute. Expected \"none\" or \"url()\" format"));
    }

    private static Boolean parseOverflow(String str) throws SAXException {
        if ("visible".equals(str) || "auto".equals(str)) {
            return Boolean.TRUE;
        }
        if ("hidden".equals(str) || "scroll".equals(str)) {
            return Boolean.FALSE;
        }
        throw new SAXException(b.k("Invalid toverflow property: ", str));
    }

    private static SVG.SvgPaint parsePaintSpecifier(String str, String str2) throws SAXException {
        if (!str.startsWith("url(")) {
            return parseColourSpecifer(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            throw new SAXException(b.l("Bad ", str2, " attribute. Unterminated url() reference"));
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new SVG.PaintReference(strTrim, strTrim2.length() > 0 ? parseColourSpecifer(strTrim2) : null);
    }

    private static void parsePreserveAspectRatio(SVG.SvgPreserveAspectRatioContainer svgPreserveAspectRatioContainer, String str) throws SAXException {
        PreserveAspectRatio.Scale scale;
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        String strNextToken = textScanner.nextToken();
        if ("defer".equals(strNextToken)) {
            textScanner.skipWhitespace();
            strNextToken = textScanner.nextToken();
        }
        PreserveAspectRatio.Alignment alignment = AspectRatioKeywords.get(strNextToken);
        textScanner.skipWhitespace();
        if (textScanner.empty()) {
            scale = null;
        } else {
            String strNextToken2 = textScanner.nextToken();
            if (strNextToken2.equals("meet")) {
                scale = PreserveAspectRatio.Scale.Meet;
            } else {
                if (!strNextToken2.equals("slice")) {
                    throw new SAXException(b.k("Invalid preserveAspectRatio definition: ", str));
                }
                scale = PreserveAspectRatio.Scale.Slice;
            }
        }
        svgPreserveAspectRatioContainer.preserveAspectRatio = new PreserveAspectRatio(alignment, scale);
    }

    private static SVG.Length[] parseStrokeDashArray(String str) throws SAXException {
        SVG.Length lengthNextLength;
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        if (textScanner.empty() || (lengthNextLength = textScanner.nextLength()) == null) {
            return null;
        }
        if (lengthNextLength.isNegative()) {
            throw new SAXException(b.k("Invalid stroke-dasharray. Dash segemnts cannot be negative: ", str));
        }
        float fFloatValue = lengthNextLength.floatValue();
        ArrayList arrayList = new ArrayList();
        arrayList.add(lengthNextLength);
        while (!textScanner.empty()) {
            textScanner.skipCommaWhitespace();
            SVG.Length lengthNextLength2 = textScanner.nextLength();
            if (lengthNextLength2 == null) {
                throw new SAXException(b.k("Invalid stroke-dasharray. Non-Length content found: ", str));
            }
            if (lengthNextLength2.isNegative()) {
                throw new SAXException(b.k("Invalid stroke-dasharray. Dash segemnts cannot be negative: ", str));
            }
            arrayList.add(lengthNextLength2);
            fFloatValue += lengthNextLength2.floatValue();
        }
        if (fFloatValue == 0.0f) {
            return null;
        }
        return (SVG.Length[]) arrayList.toArray(new SVG.Length[arrayList.size()]);
    }

    private static SVG.Style.LineCaps parseStrokeLineCap(String str) throws SAXException {
        if ("butt".equals(str)) {
            return SVG.Style.LineCaps.Butt;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineCaps.Round;
        }
        if ("square".equals(str)) {
            return SVG.Style.LineCaps.Square;
        }
        throw new SAXException(b.k("Invalid stroke-linecap property: ", str));
    }

    private static SVG.Style.LineJoin parseStrokeLineJoin(String str) throws SAXException {
        if ("miter".equals(str)) {
            return SVG.Style.LineJoin.Miter;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineJoin.Round;
        }
        if ("bevel".equals(str)) {
            return SVG.Style.LineJoin.Bevel;
        }
        throw new SAXException(b.k("Invalid stroke-linejoin property: ", str));
    }

    private static SVG.Style.TextAnchor parseTextAnchor(String str) throws SAXException {
        if ("start".equals(str)) {
            return SVG.Style.TextAnchor.Start;
        }
        if ("middle".equals(str)) {
            return SVG.Style.TextAnchor.Middle;
        }
        if ("end".equals(str)) {
            return SVG.Style.TextAnchor.End;
        }
        throw new SAXException(b.k("Invalid text-anchor property: ", str));
    }

    private static SVG.Style.TextDecoration parseTextDecoration(String str) throws SAXException {
        if (NONE.equals(str)) {
            return SVG.Style.TextDecoration.None;
        }
        if ("underline".equals(str)) {
            return SVG.Style.TextDecoration.Underline;
        }
        if ("overline".equals(str)) {
            return SVG.Style.TextDecoration.Overline;
        }
        if ("line-through".equals(str)) {
            return SVG.Style.TextDecoration.LineThrough;
        }
        if ("blink".equals(str)) {
            return SVG.Style.TextDecoration.Blink;
        }
        throw new SAXException(b.k("Invalid text-decoration property: ", str));
    }

    private static SVG.Style.TextDirection parseTextDirection(String str) throws SAXException {
        if ("ltr".equals(str)) {
            return SVG.Style.TextDirection.LTR;
        }
        if ("rtl".equals(str)) {
            return SVG.Style.TextDirection.RTL;
        }
        throw new SAXException(b.k("Invalid direction property: ", str));
    }

    private o2.b parseTransformList(String str) throws SAXException {
        AndroidMatrix androidMatrix = new AndroidMatrix();
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        while (!textScanner.empty()) {
            String strNextFunction = textScanner.nextFunction();
            if (strNextFunction == null) {
                throw new SAXException(b.k("Bad transform function encountered in transform list: ", str));
            }
            if (strNextFunction.equals("matrix")) {
                textScanner.skipWhitespace();
                float fNextFloat = textScanner.nextFloat();
                textScanner.skipCommaWhitespace();
                float fNextFloat2 = textScanner.nextFloat();
                textScanner.skipCommaWhitespace();
                float fNextFloat3 = textScanner.nextFloat();
                textScanner.skipCommaWhitespace();
                float fNextFloat4 = textScanner.nextFloat();
                textScanner.skipCommaWhitespace();
                float fNextFloat5 = textScanner.nextFloat();
                textScanner.skipCommaWhitespace();
                float fNextFloat6 = textScanner.nextFloat();
                textScanner.skipWhitespace();
                if (Float.isNaN(fNextFloat6) || !textScanner.consume(')')) {
                    throw new SAXException(b.k("Invalid transform list: ", str));
                }
                AndroidMatrix androidMatrix2 = new AndroidMatrix();
                androidMatrix2.setValues(new float[]{fNextFloat, fNextFloat2, fNextFloat3, fNextFloat4, fNextFloat5, fNextFloat6});
                androidMatrix.preConcat(androidMatrix2);
            } else if (strNextFunction.equals("translate")) {
                textScanner.skipWhitespace();
                float fNextFloat7 = textScanner.nextFloat();
                float fPossibleNextFloat = textScanner.possibleNextFloat();
                textScanner.skipWhitespace();
                if (Float.isNaN(fNextFloat7) || !textScanner.consume(')')) {
                    throw new SAXException(b.k("Invalid transform list: ", str));
                }
                if (Float.isNaN(fPossibleNextFloat)) {
                    androidMatrix.preTranslate(fNextFloat7, 0.0f);
                } else {
                    androidMatrix.preTranslate(fNextFloat7, fPossibleNextFloat);
                }
            } else if (strNextFunction.equals("scale")) {
                textScanner.skipWhitespace();
                float fNextFloat8 = textScanner.nextFloat();
                float fPossibleNextFloat2 = textScanner.possibleNextFloat();
                textScanner.skipWhitespace();
                if (Float.isNaN(fNextFloat8) || !textScanner.consume(')')) {
                    throw new SAXException(b.k("Invalid transform list: ", str));
                }
                if (Float.isNaN(fPossibleNextFloat2)) {
                    androidMatrix.preScale(fNextFloat8, fNextFloat8);
                } else {
                    androidMatrix.preScale(fNextFloat8, fPossibleNextFloat2);
                }
            } else if (strNextFunction.equals("rotate")) {
                textScanner.skipWhitespace();
                float fNextFloat9 = textScanner.nextFloat();
                float fPossibleNextFloat3 = textScanner.possibleNextFloat();
                float fPossibleNextFloat4 = textScanner.possibleNextFloat();
                textScanner.skipWhitespace();
                if (Float.isNaN(fNextFloat9) || !textScanner.consume(')')) {
                    throw new SAXException(b.k("Invalid transform list: ", str));
                }
                if (Float.isNaN(fPossibleNextFloat3)) {
                    androidMatrix.preRotate(fNextFloat9);
                } else {
                    if (Float.isNaN(fPossibleNextFloat4)) {
                        throw new SAXException(b.k("Invalid transform list: ", str));
                    }
                    androidMatrix.preRotate(fNextFloat9, fPossibleNextFloat3, fPossibleNextFloat4);
                }
            } else if (strNextFunction.equals("skewX")) {
                textScanner.skipWhitespace();
                float fNextFloat10 = textScanner.nextFloat();
                textScanner.skipWhitespace();
                if (Float.isNaN(fNextFloat10) || !textScanner.consume(')')) {
                    throw new SAXException(b.k("Invalid transform list: ", str));
                }
                androidMatrix.preSkew((float) Math.tan(Math.toRadians(fNextFloat10)), 0.0f);
            } else {
                if (!strNextFunction.equals("skewY")) {
                    throw new SAXException(b.l("Invalid transform list fn: ", strNextFunction, ")"));
                }
                textScanner.skipWhitespace();
                float fNextFloat11 = textScanner.nextFloat();
                textScanner.skipWhitespace();
                if (Float.isNaN(fNextFloat11) || !textScanner.consume(')')) {
                    throw new SAXException(b.k("Invalid transform list: ", str));
                }
                androidMatrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fNextFloat11)));
            }
            if (textScanner.empty()) {
                break;
            }
            textScanner.skipCommaWhitespace();
        }
        return androidMatrix;
    }

    private static SVG.Style.VectorEffect parseVectorEffect(String str) throws SAXException {
        if (NONE.equals(str)) {
            return SVG.Style.VectorEffect.None;
        }
        if ("non-scaling-stroke".equals(str)) {
            return SVG.Style.VectorEffect.NonScalingStroke;
        }
        throw new SAXException(b.k("Invalid vector-effect property: ", str));
    }

    private static SVG.Style.FontStyle parseFontStyle(String str) throws SAXException {
        SVG.Style.FontStyle fontStyleFontStyleKeyword = fontStyleKeyword(str);
        if (fontStyleFontStyleKeyword != null) {
            return fontStyleFontStyleKeyword;
        }
        throw new SAXException(b.k("Invalid font-style property: ", str));
    }

    private static Integer parseFontWeight(String str) throws SAXException {
        Integer num = FontWeightKeywords.get(str);
        if (num != null) {
            return num;
        }
        throw new SAXException(b.k("Invalid font-weight property: ", str));
    }
}
