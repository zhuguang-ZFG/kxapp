package v;

import a4.b;
import android.R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.kvenjoy.kdraw.svg.SVG;
import java.util.BitSet;
import t2.b0;
import t2.d;
import t2.d0;
import t2.e;
import t2.x;
import v1.l;
import v3.q;
import w0.c4;
import w0.f4;
import w0.o;
import w0.p;
import w0.r;
import w0.s3;
import w0.u3;
import w0.v;
import w0.v3;
import w0.w3;
import w0.z3;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f5183a = {R.attr.color, R.attr.alpha, com.kvenjoy.kdraw.R.attr.alpha};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f5184b = {com.kvenjoy.kdraw.R.attr.fontProviderAuthority, com.kvenjoy.kdraw.R.attr.fontProviderCerts, com.kvenjoy.kdraw.R.attr.fontProviderFetchStrategy, com.kvenjoy.kdraw.R.attr.fontProviderFetchTimeout, com.kvenjoy.kdraw.R.attr.fontProviderPackage, com.kvenjoy.kdraw.R.attr.fontProviderQuery, com.kvenjoy.kdraw.R.attr.fontProviderSystemFontFamily};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f5185c = {R.attr.font, R.attr.fontWeight, R.attr.fontStyle, R.attr.ttcIndex, R.attr.fontVariationSettings, com.kvenjoy.kdraw.R.attr.font, com.kvenjoy.kdraw.R.attr.fontStyle, com.kvenjoy.kdraw.R.attr.fontVariationSettings, com.kvenjoy.kdraw.R.attr.fontWeight, com.kvenjoy.kdraw.R.attr.ttcIndex};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f5186d = {R.attr.startColor, R.attr.endColor, R.attr.type, R.attr.centerX, R.attr.centerY, R.attr.gradientRadius, R.attr.tileMode, R.attr.centerColor, R.attr.startX, R.attr.startY, R.attr.endX, R.attr.endY};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f5187e = {R.attr.color, R.attr.offset};
    public static final a f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f5188g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f5189h = {com.kvenjoy.kdraw.R.attr.layout_scrollFlags, com.kvenjoy.kdraw.R.attr.layout_scrollInterpolator};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f5190i = {com.kvenjoy.kdraw.R.attr.itemHorizontalTranslationEnabled};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f5191j = {R.attr.maxWidth, R.attr.elevation, com.kvenjoy.kdraw.R.attr.backgroundTint, com.kvenjoy.kdraw.R.attr.behavior_draggable, com.kvenjoy.kdraw.R.attr.behavior_expandedOffset, com.kvenjoy.kdraw.R.attr.behavior_fitToContents, com.kvenjoy.kdraw.R.attr.behavior_halfExpandedRatio, com.kvenjoy.kdraw.R.attr.behavior_hideable, com.kvenjoy.kdraw.R.attr.behavior_peekHeight, com.kvenjoy.kdraw.R.attr.behavior_saveFlags, com.kvenjoy.kdraw.R.attr.behavior_skipCollapsed, com.kvenjoy.kdraw.R.attr.gestureInsetBottomIgnored, com.kvenjoy.kdraw.R.attr.paddingBottomSystemWindowInsets, com.kvenjoy.kdraw.R.attr.paddingLeftSystemWindowInsets, com.kvenjoy.kdraw.R.attr.paddingRightSystemWindowInsets, com.kvenjoy.kdraw.R.attr.paddingTopSystemWindowInsets, com.kvenjoy.kdraw.R.attr.shapeAppearance, com.kvenjoy.kdraw.R.attr.shapeAppearanceOverlay};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f5192k = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.ellipsize, R.attr.maxWidth, R.attr.text, R.attr.checkable, com.kvenjoy.kdraw.R.attr.checkedIcon, com.kvenjoy.kdraw.R.attr.checkedIconEnabled, com.kvenjoy.kdraw.R.attr.checkedIconTint, com.kvenjoy.kdraw.R.attr.checkedIconVisible, com.kvenjoy.kdraw.R.attr.chipBackgroundColor, com.kvenjoy.kdraw.R.attr.chipCornerRadius, com.kvenjoy.kdraw.R.attr.chipEndPadding, com.kvenjoy.kdraw.R.attr.chipIcon, com.kvenjoy.kdraw.R.attr.chipIconEnabled, com.kvenjoy.kdraw.R.attr.chipIconSize, com.kvenjoy.kdraw.R.attr.chipIconTint, com.kvenjoy.kdraw.R.attr.chipIconVisible, com.kvenjoy.kdraw.R.attr.chipMinHeight, com.kvenjoy.kdraw.R.attr.chipMinTouchTargetSize, com.kvenjoy.kdraw.R.attr.chipStartPadding, com.kvenjoy.kdraw.R.attr.chipStrokeColor, com.kvenjoy.kdraw.R.attr.chipStrokeWidth, com.kvenjoy.kdraw.R.attr.chipSurfaceColor, com.kvenjoy.kdraw.R.attr.closeIcon, com.kvenjoy.kdraw.R.attr.closeIconEnabled, com.kvenjoy.kdraw.R.attr.closeIconEndPadding, com.kvenjoy.kdraw.R.attr.closeIconSize, com.kvenjoy.kdraw.R.attr.closeIconStartPadding, com.kvenjoy.kdraw.R.attr.closeIconTint, com.kvenjoy.kdraw.R.attr.closeIconVisible, com.kvenjoy.kdraw.R.attr.ensureMinTouchTargetSize, com.kvenjoy.kdraw.R.attr.hideMotionSpec, com.kvenjoy.kdraw.R.attr.iconEndPadding, com.kvenjoy.kdraw.R.attr.iconStartPadding, com.kvenjoy.kdraw.R.attr.rippleColor, com.kvenjoy.kdraw.R.attr.shapeAppearance, com.kvenjoy.kdraw.R.attr.shapeAppearanceOverlay, com.kvenjoy.kdraw.R.attr.showMotionSpec, com.kvenjoy.kdraw.R.attr.textEndPadding, com.kvenjoy.kdraw.R.attr.textStartPadding};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f5193l = {com.kvenjoy.kdraw.R.attr.checkedChip, com.kvenjoy.kdraw.R.attr.chipSpacing, com.kvenjoy.kdraw.R.attr.chipSpacingHorizontal, com.kvenjoy.kdraw.R.attr.chipSpacingVertical, com.kvenjoy.kdraw.R.attr.selectionRequired, com.kvenjoy.kdraw.R.attr.singleLine, com.kvenjoy.kdraw.R.attr.singleSelection};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f5194m = {com.kvenjoy.kdraw.R.attr.clockFaceBackgroundColor, com.kvenjoy.kdraw.R.attr.clockNumberTextColor};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f5195n = {com.kvenjoy.kdraw.R.attr.clockHandColor, com.kvenjoy.kdraw.R.attr.materialCircleRadius, com.kvenjoy.kdraw.R.attr.selectorSize};
    public static final int[] o = {com.kvenjoy.kdraw.R.attr.behavior_autoHide, com.kvenjoy.kdraw.R.attr.behavior_autoShrink};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f5196p = {R.attr.enabled, com.kvenjoy.kdraw.R.attr.backgroundTint, com.kvenjoy.kdraw.R.attr.backgroundTintMode, com.kvenjoy.kdraw.R.attr.borderWidth, com.kvenjoy.kdraw.R.attr.elevation, com.kvenjoy.kdraw.R.attr.ensureMinTouchTargetSize, com.kvenjoy.kdraw.R.attr.fabCustomSize, com.kvenjoy.kdraw.R.attr.fabSize, com.kvenjoy.kdraw.R.attr.hideMotionSpec, com.kvenjoy.kdraw.R.attr.hoveredFocusedTranslationZ, com.kvenjoy.kdraw.R.attr.maxImageSize, com.kvenjoy.kdraw.R.attr.pressedTranslationZ, com.kvenjoy.kdraw.R.attr.rippleColor, com.kvenjoy.kdraw.R.attr.shapeAppearance, com.kvenjoy.kdraw.R.attr.shapeAppearanceOverlay, com.kvenjoy.kdraw.R.attr.showMotionSpec, com.kvenjoy.kdraw.R.attr.useCompatPadding};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f5197q = {com.kvenjoy.kdraw.R.attr.behavior_autoHide};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f5198r = {com.kvenjoy.kdraw.R.attr.itemSpacing, com.kvenjoy.kdraw.R.attr.lineSpacing};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f5199s = {R.attr.foreground, R.attr.foregroundGravity, com.kvenjoy.kdraw.R.attr.foregroundInsidePadding};
    public static final int[] t = {R.attr.inputType};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f5200u = {R.attr.background, R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, R.attr.checkable, com.kvenjoy.kdraw.R.attr.backgroundTint, com.kvenjoy.kdraw.R.attr.backgroundTintMode, com.kvenjoy.kdraw.R.attr.cornerRadius, com.kvenjoy.kdraw.R.attr.elevation, com.kvenjoy.kdraw.R.attr.icon, com.kvenjoy.kdraw.R.attr.iconGravity, com.kvenjoy.kdraw.R.attr.iconPadding, com.kvenjoy.kdraw.R.attr.iconSize, com.kvenjoy.kdraw.R.attr.iconTint, com.kvenjoy.kdraw.R.attr.iconTintMode, com.kvenjoy.kdraw.R.attr.rippleColor, com.kvenjoy.kdraw.R.attr.shapeAppearance, com.kvenjoy.kdraw.R.attr.shapeAppearanceOverlay, com.kvenjoy.kdraw.R.attr.strokeColor, com.kvenjoy.kdraw.R.attr.strokeWidth};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f5201v = {com.kvenjoy.kdraw.R.attr.checkedButton, com.kvenjoy.kdraw.R.attr.selectionRequired, com.kvenjoy.kdraw.R.attr.singleSelection};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f5202w = {R.attr.windowFullscreen, com.kvenjoy.kdraw.R.attr.dayInvalidStyle, com.kvenjoy.kdraw.R.attr.daySelectedStyle, com.kvenjoy.kdraw.R.attr.dayStyle, com.kvenjoy.kdraw.R.attr.dayTodayStyle, com.kvenjoy.kdraw.R.attr.nestedScrollable, com.kvenjoy.kdraw.R.attr.rangeFillColor, com.kvenjoy.kdraw.R.attr.yearSelectedStyle, com.kvenjoy.kdraw.R.attr.yearStyle, com.kvenjoy.kdraw.R.attr.yearTodayStyle};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f5203x = {R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, com.kvenjoy.kdraw.R.attr.itemFillColor, com.kvenjoy.kdraw.R.attr.itemShapeAppearance, com.kvenjoy.kdraw.R.attr.itemShapeAppearanceOverlay, com.kvenjoy.kdraw.R.attr.itemStrokeColor, com.kvenjoy.kdraw.R.attr.itemStrokeWidth, com.kvenjoy.kdraw.R.attr.itemTextColor};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f5204y = {com.kvenjoy.kdraw.R.attr.buttonTint, com.kvenjoy.kdraw.R.attr.useMaterialThemeColors};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f5205z = {com.kvenjoy.kdraw.R.attr.buttonTint, com.kvenjoy.kdraw.R.attr.useMaterialThemeColors};
    public static final int[] A = {com.kvenjoy.kdraw.R.attr.shapeAppearance, com.kvenjoy.kdraw.R.attr.shapeAppearanceOverlay};
    public static final int[] B = {R.attr.letterSpacing, R.attr.lineHeight, com.kvenjoy.kdraw.R.attr.lineHeight};
    public static final int[] C = {R.attr.textAppearance, R.attr.lineHeight, com.kvenjoy.kdraw.R.attr.lineHeight};
    public static final int[] D = {com.kvenjoy.kdraw.R.attr.navigationIconTint, com.kvenjoy.kdraw.R.attr.subtitleCentered, com.kvenjoy.kdraw.R.attr.titleCentered};
    public static final int[] E = {com.kvenjoy.kdraw.R.attr.backgroundTint, com.kvenjoy.kdraw.R.attr.elevation, com.kvenjoy.kdraw.R.attr.itemBackground, com.kvenjoy.kdraw.R.attr.itemIconSize, com.kvenjoy.kdraw.R.attr.itemIconTint, com.kvenjoy.kdraw.R.attr.itemRippleColor, com.kvenjoy.kdraw.R.attr.itemTextAppearanceActive, com.kvenjoy.kdraw.R.attr.itemTextAppearanceInactive, com.kvenjoy.kdraw.R.attr.itemTextColor, com.kvenjoy.kdraw.R.attr.labelVisibilityMode, com.kvenjoy.kdraw.R.attr.menu};
    public static final int[] F = {com.kvenjoy.kdraw.R.attr.materialCircleRadius};
    public static final int[] G = {com.kvenjoy.kdraw.R.attr.behavior_overlapTop};
    public static final int[] H = {com.kvenjoy.kdraw.R.attr.cornerFamily, com.kvenjoy.kdraw.R.attr.cornerFamilyBottomLeft, com.kvenjoy.kdraw.R.attr.cornerFamilyBottomRight, com.kvenjoy.kdraw.R.attr.cornerFamilyTopLeft, com.kvenjoy.kdraw.R.attr.cornerFamilyTopRight, com.kvenjoy.kdraw.R.attr.cornerSize, com.kvenjoy.kdraw.R.attr.cornerSizeBottomLeft, com.kvenjoy.kdraw.R.attr.cornerSizeBottomRight, com.kvenjoy.kdraw.R.attr.cornerSizeTopLeft, com.kvenjoy.kdraw.R.attr.cornerSizeTopRight};
    public static final int[] I = {R.attr.maxWidth, com.kvenjoy.kdraw.R.attr.actionTextColorAlpha, com.kvenjoy.kdraw.R.attr.animationMode, com.kvenjoy.kdraw.R.attr.backgroundOverlayColorAlpha, com.kvenjoy.kdraw.R.attr.backgroundTint, com.kvenjoy.kdraw.R.attr.backgroundTintMode, com.kvenjoy.kdraw.R.attr.elevation, com.kvenjoy.kdraw.R.attr.maxActionInlineWidth};
    public static final int[] J = {com.kvenjoy.kdraw.R.attr.useMaterialThemeColors};
    public static final int[] K = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.kvenjoy.kdraw.R.attr.fontFamily, com.kvenjoy.kdraw.R.attr.fontVariationSettings, com.kvenjoy.kdraw.R.attr.textAllCaps, com.kvenjoy.kdraw.R.attr.textLocale};
    public static final int[] L = {com.kvenjoy.kdraw.R.attr.textInputLayoutFocusedRectEnabled};
    public static final int[] M = {R.attr.enabled, R.attr.textColorHint, R.attr.maxWidth, R.attr.minWidth, R.attr.hint, com.kvenjoy.kdraw.R.attr.boxBackgroundColor, com.kvenjoy.kdraw.R.attr.boxBackgroundMode, com.kvenjoy.kdraw.R.attr.boxCollapsedPaddingTop, com.kvenjoy.kdraw.R.attr.boxCornerRadiusBottomEnd, com.kvenjoy.kdraw.R.attr.boxCornerRadiusBottomStart, com.kvenjoy.kdraw.R.attr.boxCornerRadiusTopEnd, com.kvenjoy.kdraw.R.attr.boxCornerRadiusTopStart, com.kvenjoy.kdraw.R.attr.boxStrokeColor, com.kvenjoy.kdraw.R.attr.boxStrokeErrorColor, com.kvenjoy.kdraw.R.attr.boxStrokeWidth, com.kvenjoy.kdraw.R.attr.boxStrokeWidthFocused, com.kvenjoy.kdraw.R.attr.counterEnabled, com.kvenjoy.kdraw.R.attr.counterMaxLength, com.kvenjoy.kdraw.R.attr.counterOverflowTextAppearance, com.kvenjoy.kdraw.R.attr.counterOverflowTextColor, com.kvenjoy.kdraw.R.attr.counterTextAppearance, com.kvenjoy.kdraw.R.attr.counterTextColor, com.kvenjoy.kdraw.R.attr.endIconCheckable, com.kvenjoy.kdraw.R.attr.endIconContentDescription, com.kvenjoy.kdraw.R.attr.endIconDrawable, com.kvenjoy.kdraw.R.attr.endIconMode, com.kvenjoy.kdraw.R.attr.endIconTint, com.kvenjoy.kdraw.R.attr.endIconTintMode, com.kvenjoy.kdraw.R.attr.errorContentDescription, com.kvenjoy.kdraw.R.attr.errorEnabled, com.kvenjoy.kdraw.R.attr.errorIconDrawable, com.kvenjoy.kdraw.R.attr.errorIconTint, com.kvenjoy.kdraw.R.attr.errorIconTintMode, com.kvenjoy.kdraw.R.attr.errorTextAppearance, com.kvenjoy.kdraw.R.attr.errorTextColor, com.kvenjoy.kdraw.R.attr.expandedHintEnabled, com.kvenjoy.kdraw.R.attr.helperText, com.kvenjoy.kdraw.R.attr.helperTextEnabled, com.kvenjoy.kdraw.R.attr.helperTextTextAppearance, com.kvenjoy.kdraw.R.attr.helperTextTextColor, com.kvenjoy.kdraw.R.attr.hintAnimationEnabled, com.kvenjoy.kdraw.R.attr.hintEnabled, com.kvenjoy.kdraw.R.attr.hintTextAppearance, com.kvenjoy.kdraw.R.attr.hintTextColor, com.kvenjoy.kdraw.R.attr.passwordToggleContentDescription, com.kvenjoy.kdraw.R.attr.passwordToggleDrawable, com.kvenjoy.kdraw.R.attr.passwordToggleEnabled, com.kvenjoy.kdraw.R.attr.passwordToggleTint, com.kvenjoy.kdraw.R.attr.passwordToggleTintMode, com.kvenjoy.kdraw.R.attr.placeholderText, com.kvenjoy.kdraw.R.attr.placeholderTextAppearance, com.kvenjoy.kdraw.R.attr.placeholderTextColor, com.kvenjoy.kdraw.R.attr.prefixText, com.kvenjoy.kdraw.R.attr.prefixTextAppearance, com.kvenjoy.kdraw.R.attr.prefixTextColor, com.kvenjoy.kdraw.R.attr.shapeAppearance, com.kvenjoy.kdraw.R.attr.shapeAppearanceOverlay, com.kvenjoy.kdraw.R.attr.startIconCheckable, com.kvenjoy.kdraw.R.attr.startIconContentDescription, com.kvenjoy.kdraw.R.attr.startIconDrawable, com.kvenjoy.kdraw.R.attr.startIconTint, com.kvenjoy.kdraw.R.attr.startIconTintMode, com.kvenjoy.kdraw.R.attr.suffixText, com.kvenjoy.kdraw.R.attr.suffixTextAppearance, com.kvenjoy.kdraw.R.attr.suffixTextColor};
    public static final int[] N = {R.attr.textAppearance, com.kvenjoy.kdraw.R.attr.enforceMaterialTheme, com.kvenjoy.kdraw.R.attr.enforceTextAppearance};
    public static final int[] O = {619, 720, 127, 481, 931, 816, 813, 233, 566, 247, 985, 724, 205, 454, 863, 491, 741, 242, 949, 214, 733, 859, 335, 708, 621, 574, 73, 654, 730, 472, 419, 436, 278, 496, 867, 210, 399, 680, 480, 51, 878, 465, 811, 169, 869, 675, 611, 697, 867, 561, 862, 687, 507, 283, 482, 129, 807, 591, 733, 623, 150, 238, 59, 379, 684, 877, 625, 169, 643, 105, 170, 607, 520, 932, 727, 476, 693, 425, 174, 647, 73, com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowFixedWidthMajor, 335, 530, 442, 853, 695, 249, 445, 515, 909, 545, 703, 919, 874, 474, 882, 500, 594, 612, 641, 801, 220, 162, 819, 984, 589, 513, 495, 799, 161, 604, 958, 533, 221, 400, 386, 867, 600, 782, 382, 596, 414, 171, 516, 375, 682, 485, 911, 276, 98, 553, 163, 354, 666, 933, 424, 341, 533, 870, 227, 730, 475, 186, 263, 647, 537, 686, 600, 224, 469, 68, 770, 919, 190, 373, 294, 822, 808, 206, 184, 943, 795, 384, 383, 461, 404, 758, 839, 887, 715, 67, 618, 276, 204, 918, 873, 777, 604, 560, 951, 160, 578, 722, 79, 804, 96, 409, 713, 940, 652, 934, 970, 447, 318, 353, 859, 672, com.kvenjoy.kdraw.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 785, 645, 863, 803, 350, 139, 93, 354, 99, 820, 908, 609, 772, 154, 274, 580, 184, 79, 626, 630, 742, 653, 282, 762, 623, 680, 81, 927, 626, 789, com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowMinWidthMinor, 411, 521, 938, 300, 821, 78, 343, 175, 128, 250, 170, 774, 972, 275, 999, 639, 495, 78, 352, com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowNoTitle, 857, 956, 358, 619, 580, com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowMinWidthMajor, 737, 594, 701, 612, 669, com.kvenjoy.kdraw.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 134, 694, 363, 992, 809, 743, 168, 974, 944, 375, 748, 52, 600, 747, 642, 182, 862, 81, 344, 805, 988, 739, 511, 655, 814, 334, 249, 515, 897, 955, 664, 981, 649, com.kvenjoy.kdraw.R.styleable.AppCompatTheme_toolbarStyle, 974, 459, 893, 228, 433, 837, 553, 268, 926, 240, 102, 654, 459, 51, 686, 754, 806, 760, 493, 403, 415, 394, 687, SVG.Style.FONT_WEIGHT_BOLD, 946, 670, 656, 610, 738, 392, 760, 799, 887, 653, 978, 321, 576, 617, 626, 502, 894, 679, 243, 440, 680, 879, 194, 572, 640, 724, 926, 56, 204, SVG.Style.FONT_WEIGHT_BOLD, 707, 151, 457, 449, 797, 195, 791, 558, 945, 679, 297, 59, 87, 824, 713, 663, 412, 693, 342, 606, 134, 108, 571, 364, 631, 212, 174, 643, 304, 329, 343, 97, 430, 751, 497, 314, 983, 374, 822, 928, 140, 206, 73, 263, 980, 736, 876, 478, 430, 305, 170, 514, 364, 692, 829, 82, 855, 953, 676, 246, 369, 970, 294, 750, 807, 827, 150, 790, 288, 923, 804, 378, 215, 828, 592, 281, 565, 555, 710, 82, 896, 831, 547, 261, 524, 462, 293, 465, 502, 56, 661, 821, 976, 991, 658, 869, 905, 758, 745, 193, 768, 550, 608, 933, 378, 286, 215, 979, 792, 961, 61, 688, 793, 644, 986, 403, 106, 366, 905, 644, 372, 567, 466, 434, 645, 210, 389, 550, 919, 135, 780, 773, 635, 389, 707, 100, 626, 958, 165, 504, 920, 176, 193, 713, 857, 265, 203, 50, 668, 108, 645, 990, 626, 197, 510, 357, 358, 850, 858, 364, 936, 638};

    public /* synthetic */ a() {
    }

    public static BitSet a(int... iArr) {
        BitSet bitSet = new BitSet();
        for (int i5 : iArr) {
            bitSet.set(i5);
        }
        return bitSet;
    }

    public static double d(f4 f4Var, w0.q qVar, boolean z5) {
        o oVar = new o();
        qVar.r(oVar);
        return c(f4Var, oVar, z5);
    }

    public static o i(w0.q qVar, w0.q qVar2) {
        o oVar = new o();
        qVar.s(oVar);
        o oVar2 = new o();
        qVar2.s(oVar2);
        oVar.j(oVar2);
        return oVar;
    }

    public static boolean j(char c6) {
        return c6 == ' ' || c6 == '\t' || c6 == '\r' || c6 == '\n';
    }

    public static double k(double d5, double d6, double d7) {
        if (d7 <= 0.5d) {
            return ((d6 - d5) * d7) + d5;
        }
        return d6 - ((1.0d - d7) * (d6 - d5));
    }

    public static void l(s3 s3Var, s3 s3Var2, double d5, s3 s3Var3) {
        double d6;
        double d7;
        if (d5 <= 0.5d) {
            double d8 = s3Var.f5730a;
            d6 = ((s3Var2.f5730a - d8) * d5) + d8;
            double d9 = s3Var.f5731c;
            d7 = ((s3Var2.f5731c - d9) * d5) + d9;
        } else {
            double d10 = s3Var2.f5730a;
            double d11 = 1.0d - d5;
            d6 = d10 - ((d10 - s3Var.f5730a) * d11);
            double d12 = s3Var2.f5731c;
            d7 = d12 - ((d12 - s3Var.f5731c) * d11);
        }
        s3Var3.f5730a = d6;
        s3Var3.f5731c = d7;
    }

    public void h(float f5, float f6, l lVar) {
        throw null;
    }

    public /* synthetic */ a(SwipeDismissBehavior swipeDismissBehavior) {
        swipeDismissBehavior.getClass();
        swipeDismissBehavior.f2043e = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        swipeDismissBehavior.f = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        swipeDismissBehavior.f2041c = 0;
    }

    public static void b(b bVar, b0 b0Var) {
        c.a.Z(b0Var, "Protocol version");
        String str = b0Var.f4949a;
        bVar.e(str.length() + 4);
        bVar.c(str);
        bVar.a('/');
        bVar.c(Integer.toString(b0Var.f4950c));
        bVar.a('.');
        bVar.c(Integer.toString(b0Var.f4951d));
    }

    public static void f(b bVar, x xVar, boolean z5) {
        c.a.Z(xVar, "Name / value pair");
        int length = xVar.getName().length();
        String value = xVar.getValue();
        if (value != null) {
            length += value.length() + 3;
        }
        bVar.e(length);
        bVar.c(xVar.getName());
        String value2 = xVar.getValue();
        if (value2 != null) {
            bVar.a('=');
            if (!z5) {
                for (int i5 = 0; i5 < value2.length() && !z5; i5++) {
                    z5 = " ;,:@()<>\\\"/[]?={}\t".indexOf(value2.charAt(i5)) >= 0;
                }
            }
            if (z5) {
                bVar.a('\"');
            }
            for (int i6 = 0; i6 < value2.length(); i6++) {
                char cCharAt = value2.charAt(i6);
                if ("\"\\".indexOf(cCharAt) >= 0) {
                    bVar.a('\\');
                }
                bVar.a(cCharAt);
            }
            if (z5) {
                bVar.a('\"');
            }
        }
    }

    public static String m(b bVar, l2.a aVar, BitSet bitSet) {
        StringBuilder sb = new StringBuilder();
        loop0: while (true) {
            boolean z5 = false;
            while (!aVar.a()) {
                char c6 = bVar.f68a[aVar.f3808d];
                if (bitSet != null && bitSet.get(c6)) {
                    break loop0;
                }
                boolean zJ = j(c6);
                int i5 = aVar.f3807c;
                if (zJ) {
                    int i6 = aVar.f3808d;
                    int i7 = i6;
                    while (i6 < i5 && j(bVar.f68a[i6])) {
                        i7++;
                        i6++;
                    }
                    aVar.b(i7);
                    z5 = true;
                } else {
                    if (z5 && sb.length() > 0) {
                        sb.append(' ');
                    }
                    int i8 = aVar.f3808d;
                    int i9 = i8;
                    while (i8 < i5) {
                        char c7 = bVar.f68a[i8];
                        if ((bitSet == null || !bitSet.get(c7)) && !j(c7)) {
                            i9++;
                            sb.append(c7);
                            i8++;
                        }
                    }
                    aVar.b(i9);
                }
            }
            break loop0;
        }
        return sb.toString();
    }

    public static String n(b bVar, l2.a aVar, BitSet bitSet) {
        StringBuilder sb = new StringBuilder();
        loop0: while (true) {
            boolean z5 = false;
            while (!aVar.a()) {
                char c6 = bVar.f68a[aVar.f3808d];
                if (bitSet != null && bitSet.get(c6)) {
                    break loop0;
                }
                boolean zJ = j(c6);
                int i5 = aVar.f3807c;
                if (zJ) {
                    int i6 = aVar.f3808d;
                    int i7 = i6;
                    while (i6 < i5 && j(bVar.f68a[i6])) {
                        i7++;
                        i6++;
                    }
                    aVar.b(i7);
                    z5 = true;
                } else if (c6 == '\"') {
                    if (z5 && sb.length() > 0) {
                        sb.append(' ');
                    }
                    if (!aVar.a()) {
                        int i8 = aVar.f3808d;
                        if (bVar.f68a[i8] == '\"') {
                            int i9 = i8 + 1;
                            int i10 = i9;
                            boolean z6 = false;
                            while (true) {
                                if (i9 >= i5) {
                                    break;
                                }
                                char c7 = bVar.f68a[i9];
                                if (z6) {
                                    if (c7 != '\"' && c7 != '\\') {
                                        sb.append('\\');
                                    }
                                    sb.append(c7);
                                    z6 = false;
                                } else {
                                    if (c7 == '\"') {
                                        i10++;
                                        break;
                                    }
                                    if (c7 == '\\') {
                                        z6 = true;
                                    } else if (c7 != '\r' && c7 != '\n') {
                                        sb.append(c7);
                                    }
                                }
                                i9++;
                                i10++;
                            }
                            aVar.b(i10);
                        }
                    }
                } else {
                    if (z5 && sb.length() > 0) {
                        sb.append(' ');
                    }
                    int i11 = aVar.f3808d;
                    int i12 = i11;
                    while (i11 < i5) {
                        char c8 = bVar.f68a[i11];
                        if ((bitSet != null && bitSet.get(c8)) || j(c8) || c8 == '\"') {
                            break;
                        }
                        i12++;
                        sb.append(c8);
                        i11++;
                    }
                    aVar.b(i12);
                }
            }
            break loop0;
        }
        return sb.toString();
    }

    public b e(b bVar, e eVar) {
        c.a.Z(eVar, "Header");
        if (eVar instanceof d) {
            return ((d) eVar).a();
        }
        if (bVar != null) {
            bVar.f69c = 0;
        } else {
            bVar = new b(64);
        }
        String name = eVar.getName();
        String value = eVar.getValue();
        int length = name.length() + 2;
        if (value != null) {
            length += value.length();
        }
        bVar.e(length);
        bVar.c(name);
        bVar.c(": ");
        if (value == null) {
            return bVar;
        }
        bVar.c(value);
        return bVar;
    }

    public b g(b bVar, d0 d0Var) {
        c.a.Z(d0Var, "Request line");
        if (bVar != null) {
            bVar.f69c = 0;
        } else {
            bVar = new b(64);
        }
        String strC = d0Var.c();
        String strB = d0Var.b();
        bVar.e(d0Var.a().f4949a.length() + 4 + strB.length() + strC.length() + 1 + 1);
        bVar.c(strC);
        bVar.a(' ');
        bVar.c(strB);
        bVar.a(' ');
        b(bVar, d0Var.a());
        return bVar;
    }

    public static double c(f4 f4Var, o oVar, boolean z5) {
        double dAbs;
        double dA;
        if (oVar.g()) {
            dAbs = 2.220446049250313E-14d;
        } else {
            dAbs = 100.0d * (Math.abs(oVar.f5669e) + Math.abs(oVar.f5667c) + Math.abs(oVar.f5668d) + Math.abs(oVar.f5666a) + 1.0d) * 2.220446049250313E-16d;
        }
        if (f4Var != null) {
            dA = f4Var.a();
        } else {
            dA = 0.0d;
        }
        if (z5) {
            dAbs *= 4.0d;
            dA *= 1.1d;
        }
        return Math.max(dA, dAbs);
    }

    public static void o(w0.q qVar, s3[] s3VarArr, int i5, double d5, int[] iArr) {
        int i6;
        int i7 = 0;
        if (qVar.m() == 7) {
            v3 v3Var = (v3) qVar;
            if (s3VarArr.length >= i5 && iArr.length >= i5) {
                while (i7 < i5) {
                    int iB = u3.b(v3Var, s3VarArr[i7], d5);
                    if (iB == 0) {
                        i6 = 1;
                    } else if (iB == 1) {
                        i6 = 2;
                    } else {
                        i6 = 3;
                    }
                    iArr[i7] = i6;
                    i7++;
                }
                return;
            }
            throw new IllegalArgumentException();
        }
        if (qVar.m() == 4) {
            o oVar = new o();
            ((p) qVar).r(oVar);
            if (s3VarArr.length >= i5 && iArr.length >= i5) {
                if (oVar.g()) {
                    while (i7 < i5) {
                        iArr[i7] = 1;
                        i7++;
                    }
                    return;
                }
                double d6 = (-d5) * 0.5d;
                oVar.e(d6, d6);
                double d7 = d5 * 0.5d;
                oVar.e(d7, d7);
                while (i7 < i5) {
                    if (oVar.d(s3VarArr[i7])) {
                        iArr[i7] = 2;
                    } else if (!oVar.d(s3VarArr[i7])) {
                        iArr[i7] = 1;
                    } else {
                        iArr[i7] = 3;
                    }
                    i7++;
                }
                return;
            }
            throw new IllegalArgumentException();
        }
        throw new r("invalid_call");
    }

    public static void p(w0.q qVar, s3[] s3VarArr, int i5, double d5, int[] iArr) {
        boolean z5;
        int iM = qVar.m();
        int i6 = 0;
        if (iM == 6) {
            w0.x xVar = ((w3) qVar).f5750d;
            xVar.getClass();
            for (int i7 = 0; i7 < i5; i7++) {
                iArr[i7] = 2;
            }
            if (i5 != 0) {
                c4 c4Var = new c4(xVar);
                int i8 = i5;
                while (c4Var.f() && i8 != 0) {
                    while (c4Var.e() && i8 != 0) {
                        v vVarG = c4Var.g();
                        for (int i9 = 0; i9 < i5 && i8 != 0; i9++) {
                            if (iArr[i9] == 2 && vVarG.z(d5, s3VarArr[i9], false)) {
                                iArr[i9] = 3;
                                i8--;
                            }
                        }
                    }
                }
            }
            while (i6 < i5) {
                if (iArr[i6] == 2) {
                    iArr[i6] = 1;
                }
                i6++;
            }
            return;
        }
        if ((androidx.activity.b.e(iM) & 256) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            z3 z3Var = (z3) qVar;
            while (i6 < i5) {
                if (z3Var.N(d5, s3VarArr[i6])) {
                    iArr[i6] = 3;
                } else {
                    iArr[i6] = 1;
                }
                i6++;
            }
            return;
        }
        throw new r("Invalid call.");
    }
}
