package c;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.AppOpsManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.h1;
import c5.e;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import d2.r;
import d3.d;
import d3.k;
import d3.l;
import g0.p;
import g0.v;
import g0.w;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.security.Principal;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Stack;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLSession;
import o2.i;
import p.c;
import p.g;
import q.e;
import t2.a0;
import t2.b;
import t2.b0;
import t2.f;
import t2.m;
import t2.o;
import t2.u;
import t2.z;
import v1.f;
import v1.h;
import v2.j;
import w0.o4;
import w0.p4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class a implements r, w, b, d3.b, j, k, d, cz.msebera.android.httpclient.entity.d {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static Method f1934e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static boolean f1935f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static Field f1937g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static boolean f1939h0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f1925a = {R.attr.background, R.attr.backgroundSplit, R.attr.backgroundStacked, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.customNavigationLayout, R.attr.displayOptions, R.attr.divider, R.attr.elevation, R.attr.height, R.attr.hideOnContentScroll, R.attr.homeAsUpIndicator, R.attr.homeLayout, R.attr.icon, R.attr.indeterminateProgressStyle, R.attr.itemPadding, R.attr.logo, R.attr.navigationMode, R.attr.popupTheme, R.attr.progressBarPadding, R.attr.progressBarStyle, R.attr.subtitle, R.attr.subtitleTextStyle, R.attr.title, R.attr.titleTextStyle};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f1927b = {android.R.attr.layout_gravity};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f1929c = {android.R.attr.minWidth};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f1931d = {R.attr.background, R.attr.backgroundSplit, R.attr.closeItemLayout, R.attr.height, R.attr.subtitleTextStyle, R.attr.titleTextStyle};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f1933e = {android.R.attr.layout, R.attr.buttonIconDimen, R.attr.buttonPanelSideLayout, R.attr.listItemLayout, R.attr.listLayout, R.attr.multiChoiceItemLayout, R.attr.showTitle, R.attr.singleChoiceItemLayout};
    public static final int[] f = {android.R.attr.src, R.attr.srcCompat, R.attr.tint, R.attr.tintMode};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f1936g = {android.R.attr.thumb, R.attr.tickMark, R.attr.tickMarkTint, R.attr.tickMarkTintMode};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f1938h = {android.R.attr.textAppearance, android.R.attr.drawableTop, android.R.attr.drawableBottom, android.R.attr.drawableLeft, android.R.attr.drawableRight, android.R.attr.drawableStart, android.R.attr.drawableEnd};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f1940i = {android.R.attr.textAppearance, R.attr.autoSizeMaxTextSize, R.attr.autoSizeMinTextSize, R.attr.autoSizePresetSizes, R.attr.autoSizeStepGranularity, R.attr.autoSizeTextType, R.attr.drawableBottomCompat, R.attr.drawableEndCompat, R.attr.drawableLeftCompat, R.attr.drawableRightCompat, R.attr.drawableStartCompat, R.attr.drawableTint, R.attr.drawableTintMode, R.attr.drawableTopCompat, R.attr.firstBaselineToTopHeight, R.attr.fontFamily, R.attr.fontVariationSettings, R.attr.lastBaselineToBottomHeight, R.attr.lineHeight, R.attr.textAllCaps, R.attr.textLocale};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f1942j = {android.R.attr.windowIsFloating, android.R.attr.windowAnimationStyle, R.attr.actionBarDivider, R.attr.actionBarItemBackground, R.attr.actionBarPopupTheme, R.attr.actionBarSize, R.attr.actionBarSplitStyle, R.attr.actionBarStyle, R.attr.actionBarTabBarStyle, R.attr.actionBarTabStyle, R.attr.actionBarTabTextStyle, R.attr.actionBarTheme, R.attr.actionBarWidgetTheme, R.attr.actionButtonStyle, R.attr.actionDropDownStyle, R.attr.actionMenuTextAppearance, R.attr.actionMenuTextColor, R.attr.actionModeBackground, R.attr.actionModeCloseButtonStyle, R.attr.actionModeCloseContentDescription, R.attr.actionModeCloseDrawable, R.attr.actionModeCopyDrawable, R.attr.actionModeCutDrawable, R.attr.actionModeFindDrawable, R.attr.actionModePasteDrawable, R.attr.actionModePopupWindowStyle, R.attr.actionModeSelectAllDrawable, R.attr.actionModeShareDrawable, R.attr.actionModeSplitBackground, R.attr.actionModeStyle, R.attr.actionModeTheme, R.attr.actionModeWebSearchDrawable, R.attr.actionOverflowButtonStyle, R.attr.actionOverflowMenuStyle, R.attr.activityChooserViewStyle, R.attr.alertDialogButtonGroupStyle, R.attr.alertDialogCenterButtons, R.attr.alertDialogStyle, R.attr.alertDialogTheme, R.attr.autoCompleteTextViewStyle, R.attr.borderlessButtonStyle, R.attr.buttonBarButtonStyle, R.attr.buttonBarNegativeButtonStyle, R.attr.buttonBarNeutralButtonStyle, R.attr.buttonBarPositiveButtonStyle, R.attr.buttonBarStyle, R.attr.buttonStyle, R.attr.buttonStyleSmall, R.attr.checkboxStyle, R.attr.checkedTextViewStyle, R.attr.colorAccent, R.attr.colorBackgroundFloating, R.attr.colorButtonNormal, R.attr.colorControlActivated, R.attr.colorControlHighlight, R.attr.colorControlNormal, R.attr.colorError, R.attr.colorPrimary, R.attr.colorPrimaryDark, R.attr.colorSwitchThumbNormal, R.attr.controlBackground, R.attr.dialogCornerRadius, R.attr.dialogPreferredPadding, R.attr.dialogTheme, R.attr.dividerHorizontal, R.attr.dividerVertical, R.attr.dropDownListViewStyle, R.attr.dropdownListPreferredItemHeight, R.attr.editTextBackground, R.attr.editTextColor, R.attr.editTextStyle, R.attr.homeAsUpIndicator, R.attr.imageButtonStyle, R.attr.listChoiceBackgroundIndicator, R.attr.listChoiceIndicatorMultipleAnimated, R.attr.listChoiceIndicatorSingleAnimated, R.attr.listDividerAlertDialog, R.attr.listMenuViewStyle, R.attr.listPopupWindowStyle, R.attr.listPreferredItemHeight, R.attr.listPreferredItemHeightLarge, R.attr.listPreferredItemHeightSmall, R.attr.listPreferredItemPaddingEnd, R.attr.listPreferredItemPaddingLeft, R.attr.listPreferredItemPaddingRight, R.attr.listPreferredItemPaddingStart, R.attr.panelBackground, R.attr.panelMenuListTheme, R.attr.panelMenuListWidth, R.attr.popupMenuStyle, R.attr.popupWindowStyle, R.attr.radioButtonStyle, R.attr.ratingBarStyle, R.attr.ratingBarStyleIndicator, R.attr.ratingBarStyleSmall, R.attr.searchViewStyle, R.attr.seekBarStyle, R.attr.selectableItemBackground, R.attr.selectableItemBackgroundBorderless, R.attr.spinnerDropDownItemStyle, R.attr.spinnerStyle, R.attr.switchStyle, R.attr.textAppearanceLargePopupMenu, R.attr.textAppearanceListItem, R.attr.textAppearanceListItemSecondary, R.attr.textAppearanceListItemSmall, R.attr.textAppearancePopupMenuHeader, R.attr.textAppearanceSearchResultSubtitle, R.attr.textAppearanceSearchResultTitle, R.attr.textAppearanceSmallPopupMenu, R.attr.textColorAlertDialogListItem, R.attr.textColorSearchUrl, R.attr.toolbarNavigationButtonStyle, R.attr.toolbarStyle, R.attr.tooltipForegroundColor, R.attr.tooltipFrameBackground, R.attr.viewInflaterClass, R.attr.windowActionBar, R.attr.windowActionBarOverlay, R.attr.windowActionModeOverlay, R.attr.windowFixedHeightMajor, R.attr.windowFixedHeightMinor, R.attr.windowFixedWidthMajor, R.attr.windowFixedWidthMinor, R.attr.windowMinWidthMajor, R.attr.windowMinWidthMinor, R.attr.windowNoTitle};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f1943k = {R.attr.allowStacking};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f1944l = {android.R.attr.button, R.attr.buttonCompat, R.attr.buttonTint, R.attr.buttonTintMode};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f1945m = {android.R.attr.gravity, android.R.attr.orientation, android.R.attr.baselineAligned, android.R.attr.baselineAlignedChildIndex, android.R.attr.weightSum, R.attr.divider, R.attr.dividerPadding, R.attr.measureWithLargestChild, R.attr.showDividers};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f1946n = {android.R.attr.dropDownHorizontalOffset, android.R.attr.dropDownVerticalOffset};
    public static final int[] o = {android.R.attr.enabled, android.R.attr.id, android.R.attr.visible, android.R.attr.menuCategory, android.R.attr.orderInCategory, android.R.attr.checkableBehavior};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f1947p = {android.R.attr.icon, android.R.attr.enabled, android.R.attr.id, android.R.attr.checked, android.R.attr.visible, android.R.attr.menuCategory, android.R.attr.orderInCategory, android.R.attr.title, android.R.attr.titleCondensed, android.R.attr.alphabeticShortcut, android.R.attr.numericShortcut, android.R.attr.checkable, android.R.attr.onClick, R.attr.actionLayout, R.attr.actionProviderClass, R.attr.actionViewClass, R.attr.alphabeticModifiers, R.attr.contentDescription, R.attr.iconTint, R.attr.iconTintMode, R.attr.numericModifiers, R.attr.showAsAction, R.attr.tooltipText};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f1948q = {android.R.attr.windowAnimationStyle, android.R.attr.itemTextAppearance, android.R.attr.horizontalDivider, android.R.attr.verticalDivider, android.R.attr.headerBackground, android.R.attr.itemBackground, android.R.attr.itemIconDisabledAlpha, R.attr.preserveIconSpacing, R.attr.subMenuArrow};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f1949r = {android.R.attr.popupBackground, android.R.attr.popupAnimationStyle, R.attr.overlapAnchor};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f1950s = {R.attr.paddingBottomNoButtons, R.attr.paddingTopNoTitle};
    public static final int[] t = {android.R.attr.focusable, android.R.attr.maxWidth, android.R.attr.inputType, android.R.attr.imeOptions, R.attr.closeIcon, R.attr.commitIcon, R.attr.defaultQueryHint, R.attr.goIcon, R.attr.iconifiedByDefault, R.attr.layout, R.attr.queryBackground, R.attr.queryHint, R.attr.searchHintIcon, R.attr.searchIcon, R.attr.submitBackground, R.attr.suggestionRowLayout, R.attr.voiceIcon};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f1951u = {android.R.attr.entries, android.R.attr.popupBackground, android.R.attr.prompt, android.R.attr.dropDownWidth, R.attr.popupTheme};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f1952v = {android.R.attr.textOn, android.R.attr.textOff, android.R.attr.thumb, R.attr.showText, R.attr.splitTrack, R.attr.switchMinWidth, R.attr.switchPadding, R.attr.switchTextAppearance, R.attr.thumbTextPadding, R.attr.thumbTint, R.attr.thumbTintMode, R.attr.track, R.attr.trackTint, R.attr.trackTintMode};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f1953w = {android.R.attr.textSize, android.R.attr.typeface, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.textColorHint, android.R.attr.textColorLink, android.R.attr.shadowColor, android.R.attr.shadowDx, android.R.attr.shadowDy, android.R.attr.shadowRadius, android.R.attr.fontFamily, android.R.attr.textFontWeight, R.attr.fontFamily, R.attr.fontVariationSettings, R.attr.textAllCaps, R.attr.textLocale};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f1954x = {android.R.attr.gravity, android.R.attr.minHeight, R.attr.buttonGravity, R.attr.collapseContentDescription, R.attr.collapseIcon, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.logo, R.attr.logoDescription, R.attr.maxButtonHeight, R.attr.menu, R.attr.navigationContentDescription, R.attr.navigationIcon, R.attr.popupTheme, R.attr.subtitle, R.attr.subtitleTextAppearance, R.attr.subtitleTextColor, R.attr.title, R.attr.titleMargin, R.attr.titleMarginBottom, R.attr.titleMarginEnd, R.attr.titleMarginStart, R.attr.titleMarginTop, R.attr.titleMargins, R.attr.titleTextAppearance, R.attr.titleTextColor};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f1955y = {android.R.attr.theme, android.R.attr.focusable, R.attr.paddingEnd, R.attr.paddingStart, R.attr.theme};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f1956z = {android.R.attr.background, R.attr.backgroundTint, R.attr.backgroundTintMode};
    public static final int[] A = {android.R.attr.id, android.R.attr.layout, android.R.attr.inflatedId};
    public static final char[] B = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final int[] C = {android.R.attr.dither, android.R.attr.visible, android.R.attr.variablePadding, android.R.attr.constantSize, android.R.attr.enterFadeDuration, android.R.attr.exitFadeDuration};
    public static final int[] D = {android.R.attr.id, android.R.attr.drawable};
    public static final int[] E = {android.R.attr.drawable, android.R.attr.toId, android.R.attr.fromId, android.R.attr.reversible};
    public static final a F = new a();
    public static final int[] G = new int[0];
    public static final Object[] H = new Object[0];
    public static final int[] I = {android.R.attr.name, android.R.attr.id, android.R.attr.tag};
    public static final int[] J = {android.R.attr.name, android.R.attr.tag};
    public static final String[] K = {"standard", "accelerate", "decelerate", "linear"};
    public static final a L = new a();
    public static final a M = new a();
    public static final a N = new a();
    public static final a O = new a();
    public static final boolean[] P = new boolean[3];
    public static final int[] Q = {android.R.attr.orientation, android.R.attr.clipToPadding, android.R.attr.descendantFocusability, R.attr.fastScrollEnabled, R.attr.fastScrollHorizontalThumbDrawable, R.attr.fastScrollHorizontalTrackDrawable, R.attr.fastScrollVerticalThumbDrawable, R.attr.fastScrollVerticalTrackDrawable, R.attr.layoutManager, R.attr.reverseLayout, R.attr.spanCount, R.attr.stackFromEnd};
    public static final a R = new a();
    public static final int[] S = {android.R.attr.orientation, android.R.attr.id, android.R.attr.visibility, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_marginLeft, android.R.attr.layout_marginTop, android.R.attr.layout_marginRight, android.R.attr.layout_marginBottom, android.R.attr.maxWidth, android.R.attr.maxHeight, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.alpha, android.R.attr.transformPivotX, android.R.attr.transformPivotY, android.R.attr.translationX, android.R.attr.translationY, android.R.attr.scaleX, android.R.attr.scaleY, android.R.attr.rotation, android.R.attr.rotationX, android.R.attr.rotationY, android.R.attr.layout_marginStart, android.R.attr.layout_marginEnd, android.R.attr.translationZ, android.R.attr.elevation, R.attr.animate_relativeTo, R.attr.barrierAllowsGoneWidgets, R.attr.barrierDirection, R.attr.barrierMargin, R.attr.chainUseRtl, R.attr.constraint_referenced_ids, R.attr.constraint_referenced_tags, R.attr.drawPath, R.attr.flow_firstHorizontalBias, R.attr.flow_firstHorizontalStyle, R.attr.flow_firstVerticalBias, R.attr.flow_firstVerticalStyle, R.attr.flow_horizontalAlign, R.attr.flow_horizontalBias, R.attr.flow_horizontalGap, R.attr.flow_horizontalStyle, R.attr.flow_lastHorizontalBias, R.attr.flow_lastHorizontalStyle, R.attr.flow_lastVerticalBias, R.attr.flow_lastVerticalStyle, R.attr.flow_maxElementsWrap, R.attr.flow_verticalAlign, R.attr.flow_verticalBias, R.attr.flow_verticalGap, R.attr.flow_verticalStyle, R.attr.flow_wrapMode, R.attr.layout_constrainedHeight, R.attr.layout_constrainedWidth, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBaseline_toBaselineOf, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.layout_constraintCircle, R.attr.layout_constraintCircleAngle, R.attr.layout_constraintCircleRadius, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintEnd_toEndOf, R.attr.layout_constraintEnd_toStartOf, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHeight_default, R.attr.layout_constraintHeight_max, R.attr.layout_constraintHeight_min, R.attr.layout_constraintHeight_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_creator, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.layout_constraintStart_toEndOf, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTag, R.attr.layout_constraintTop_creator, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_constraintWidth_default, R.attr.layout_constraintWidth_max, R.attr.layout_constraintWidth_min, R.attr.layout_constraintWidth_percent, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop, R.attr.motionProgress, R.attr.motionStagger, R.attr.pathMotionArc, R.attr.pivotAnchor, R.attr.transitionEasing, R.attr.transitionPathRotate, R.attr.visibilityMode};
    public static final int[] T = {android.R.attr.orientation, android.R.attr.padding, android.R.attr.paddingLeft, android.R.attr.paddingTop, android.R.attr.paddingRight, android.R.attr.paddingBottom, android.R.attr.visibility, android.R.attr.maxWidth, android.R.attr.maxHeight, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.paddingStart, android.R.attr.paddingEnd, android.R.attr.elevation, R.attr.barrierAllowsGoneWidgets, R.attr.barrierDirection, R.attr.barrierMargin, R.attr.chainUseRtl, R.attr.constraintSet, R.attr.constraint_referenced_ids, R.attr.constraint_referenced_tags, R.attr.flow_firstHorizontalBias, R.attr.flow_firstHorizontalStyle, R.attr.flow_firstVerticalBias, R.attr.flow_firstVerticalStyle, R.attr.flow_horizontalAlign, R.attr.flow_horizontalBias, R.attr.flow_horizontalGap, R.attr.flow_horizontalStyle, R.attr.flow_lastHorizontalBias, R.attr.flow_lastHorizontalStyle, R.attr.flow_lastVerticalBias, R.attr.flow_lastVerticalStyle, R.attr.flow_maxElementsWrap, R.attr.flow_verticalAlign, R.attr.flow_verticalBias, R.attr.flow_verticalGap, R.attr.flow_verticalStyle, R.attr.flow_wrapMode, R.attr.layoutDescription, R.attr.layout_constrainedHeight, R.attr.layout_constrainedWidth, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBaseline_toBaselineOf, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.layout_constraintCircle, R.attr.layout_constraintCircleAngle, R.attr.layout_constraintCircleRadius, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintEnd_toEndOf, R.attr.layout_constraintEnd_toStartOf, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHeight_default, R.attr.layout_constraintHeight_max, R.attr.layout_constraintHeight_min, R.attr.layout_constraintHeight_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_creator, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.layout_constraintStart_toEndOf, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTag, R.attr.layout_constraintTop_creator, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_constraintWidth_default, R.attr.layout_constraintWidth_max, R.attr.layout_constraintWidth_min, R.attr.layout_constraintWidth_percent, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop, R.attr.layout_optimizationLevel};
    public static final int[] U = {android.R.attr.orientation, android.R.attr.id, android.R.attr.visibility, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_marginLeft, android.R.attr.layout_marginTop, android.R.attr.layout_marginRight, android.R.attr.layout_marginBottom, android.R.attr.maxWidth, android.R.attr.maxHeight, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.pivotX, android.R.attr.pivotY, android.R.attr.alpha, android.R.attr.transformPivotX, android.R.attr.transformPivotY, android.R.attr.translationX, android.R.attr.translationY, android.R.attr.scaleX, android.R.attr.scaleY, android.R.attr.rotation, android.R.attr.rotationX, android.R.attr.rotationY, android.R.attr.layout_marginStart, android.R.attr.layout_marginEnd, android.R.attr.translationZ, android.R.attr.elevation, R.attr.animate_relativeTo, R.attr.barrierAllowsGoneWidgets, R.attr.barrierDirection, R.attr.barrierMargin, R.attr.chainUseRtl, R.attr.constraint_referenced_ids, R.attr.constraint_referenced_tags, R.attr.deriveConstraintsFrom, R.attr.drawPath, R.attr.flow_firstHorizontalBias, R.attr.flow_firstHorizontalStyle, R.attr.flow_firstVerticalBias, R.attr.flow_firstVerticalStyle, R.attr.flow_horizontalAlign, R.attr.flow_horizontalBias, R.attr.flow_horizontalGap, R.attr.flow_horizontalStyle, R.attr.flow_lastHorizontalBias, R.attr.flow_lastHorizontalStyle, R.attr.flow_lastVerticalBias, R.attr.flow_lastVerticalStyle, R.attr.flow_maxElementsWrap, R.attr.flow_verticalAlign, R.attr.flow_verticalBias, R.attr.flow_verticalGap, R.attr.flow_verticalStyle, R.attr.flow_wrapMode, R.attr.layout_constrainedHeight, R.attr.layout_constrainedWidth, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBaseline_toBaselineOf, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.layout_constraintCircle, R.attr.layout_constraintCircleAngle, R.attr.layout_constraintCircleRadius, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintEnd_toEndOf, R.attr.layout_constraintEnd_toStartOf, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHeight_default, R.attr.layout_constraintHeight_max, R.attr.layout_constraintHeight_min, R.attr.layout_constraintHeight_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_creator, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.layout_constraintStart_toEndOf, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTag, R.attr.layout_constraintTop_creator, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_constraintWidth_default, R.attr.layout_constraintWidth_max, R.attr.layout_constraintWidth_min, R.attr.layout_constraintWidth_percent, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop, R.attr.motionProgress, R.attr.motionStagger, R.attr.pathMotionArc, R.attr.pivotAnchor, R.attr.transitionEasing, R.attr.transitionPathRotate};
    public static final int[] V = {R.attr.attributeName, R.attr.customBoolean, R.attr.customColorDrawableValue, R.attr.customColorValue, R.attr.customDimension, R.attr.customFloatValue, R.attr.customIntegerValue, R.attr.customPixelDimension, R.attr.customStringValue};
    public static final int[] W = {android.R.attr.orientation, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_marginLeft, android.R.attr.layout_marginTop, android.R.attr.layout_marginRight, android.R.attr.layout_marginBottom, android.R.attr.layout_marginStart, android.R.attr.layout_marginEnd, R.attr.barrierAllowsGoneWidgets, R.attr.barrierDirection, R.attr.barrierMargin, R.attr.chainUseRtl, R.attr.constraint_referenced_ids, R.attr.constraint_referenced_tags, R.attr.layout_constrainedHeight, R.attr.layout_constrainedWidth, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBaseline_toBaselineOf, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.layout_constraintCircle, R.attr.layout_constraintCircleAngle, R.attr.layout_constraintCircleRadius, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintEnd_toEndOf, R.attr.layout_constraintEnd_toStartOf, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHeight_default, R.attr.layout_constraintHeight_max, R.attr.layout_constraintHeight_min, R.attr.layout_constraintHeight_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_creator, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.layout_constraintStart_toEndOf, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTop_creator, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_constraintWidth_default, R.attr.layout_constraintWidth_max, R.attr.layout_constraintWidth_min, R.attr.layout_constraintWidth_percent, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop, R.attr.maxHeight, R.attr.maxWidth, R.attr.minHeight, R.attr.minWidth};
    public static final int[] X = {R.attr.animate_relativeTo, R.attr.drawPath, R.attr.motionPathRotate, R.attr.motionStagger, R.attr.pathMotionArc, R.attr.transitionEasing};
    public static final int[] Y = {android.R.attr.visibility, android.R.attr.alpha, R.attr.layout_constraintTag, R.attr.motionProgress, R.attr.visibilityMode};
    public static final int[] Z = {android.R.attr.id, R.attr.constraints};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int[] f1926a0 = {android.R.attr.transformPivotX, android.R.attr.transformPivotY, android.R.attr.translationX, android.R.attr.translationY, android.R.attr.scaleX, android.R.attr.scaleY, android.R.attr.rotation, android.R.attr.rotationX, android.R.attr.rotationY, android.R.attr.translationZ, android.R.attr.elevation};

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int[] f1928b0 = {R.attr.constraints, R.attr.region_heightLessThan, R.attr.region_heightMoreThan, R.attr.region_widthLessThan, R.attr.region_widthMoreThan};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int[] f1930c0 = {R.attr.keylines, R.attr.statusBarBackground};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int[] f1932d0 = {android.R.attr.layout_gravity, R.attr.layout_anchor, R.attr.layout_anchorGravity, R.attr.layout_behavior, R.attr.layout_dodgeInsetEdges, R.attr.layout_insetEdge, R.attr.layout_keyline};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final byte[] f1941i0 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    public /* synthetic */ a() {
    }

    public /* synthetic */ a(Serializable serializable) {
        serializable.toString();
    }

    public static boolean A(Object[] objArr, Object[] objArr2) {
        if (objArr == null) {
            return objArr2 == null;
        }
        if (objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        for (int i5 = 0; i5 < objArr.length; i5++) {
            if (!z(objArr[i5], objArr2[i5])) {
                return false;
            }
        }
        return true;
    }

    public static m B(URI uri) {
        int iIndexOf;
        if (uri == null || !uri.isAbsolute()) {
            return null;
        }
        int port = uri.getPort();
        String host = uri.getHost();
        if (host == null && (host = uri.getAuthority()) != null) {
            int iIndexOf2 = host.indexOf(64);
            if (iIndexOf2 >= 0) {
                int i5 = iIndexOf2 + 1;
                host = host.length() > i5 ? host.substring(i5) : null;
            }
            if (host != null && (iIndexOf = host.indexOf(58)) >= 0) {
                int i6 = iIndexOf + 1;
                int i7 = 0;
                for (int i8 = i6; i8 < host.length() && Character.isDigit(host.charAt(i8)); i8++) {
                    i7++;
                }
                if (i7 > 0) {
                    try {
                        port = Integer.parseInt(host.substring(i6, i7 + i6));
                    } catch (NumberFormatException unused) {
                    }
                }
                host = host.substring(0, iIndexOf);
            }
        }
        String scheme = uri.getScheme();
        if (P(host)) {
            return null;
        }
        try {
            return new m(host, port, scheme);
        } catch (IllegalArgumentException unused2) {
            return null;
        }
    }

    public static void C(StringBuilder sb, SocketAddress socketAddress) {
        if (!(socketAddress instanceof InetSocketAddress)) {
            sb.append(socketAddress);
            return;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
        InetAddress address = inetSocketAddress.getAddress();
        Object hostAddress = address;
        if (address != null) {
            hostAddress = address.getHostAddress();
        }
        sb.append(hostAddress);
        sb.append(':');
        sb.append(inetSocketAddress.getPort());
    }

    public static byte[] D(String str, String str2) {
        Z(str, "Input");
        V(str2, "Charset");
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    public static int E(View view, int i5) {
        return s1.b.b(view.getContext(), i5, view.getClass().getCanonicalName());
    }

    public static i H(List list) {
        i iVar = new i(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
        for (int i5 = 0; i5 < list.size(); i5++) {
            i iVarI = ((com.kvenjoy.drawsoft.lib.font.j) list.get(i5)).i();
            float f5 = iVar.f4110a;
            if (f5 > iVarI.f4110a || Float.isNaN(f5)) {
                iVar.f4110a = iVarI.f4110a;
            }
            float f6 = iVar.f4112c;
            if (f6 < iVarI.f4112c || Float.isNaN(f6)) {
                iVar.f4112c = iVarI.f4112c;
            }
            float f7 = iVar.f4111b;
            if (f7 > iVarI.f4111b || Float.isNaN(f7)) {
                iVar.f4111b = iVarI.f4111b;
            }
            float f8 = iVar.f4113d;
            if (f8 < iVarI.f4113d || Float.isNaN(f8)) {
                iVar.f4113d = iVarI.f4113d;
            }
        }
        return iVar;
    }

    public static TextView I(Toolbar toolbar, CharSequence charSequence) {
        for (int i5 = 0; i5 < toolbar.getChildCount(); i5++) {
            View childAt = toolbar.getChildAt(i5);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    return textView;
                }
            }
        }
        return null;
    }

    public static int K(double d5) {
        long jDoubleToLongBits = Double.doubleToLongBits(d5);
        return L((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
    }

    public static int L(int i5) {
        int i6 = 177573 + (i5 & 255);
        int i7 = (i6 << 5) + i6 + ((i5 >> 8) & 255);
        int i8 = (i7 << 5) + i7 + ((i5 >> 16) & 255);
        return Integer.MAX_VALUE & ((i8 << 5) + i8 + ((i5 >> 24) & 255));
    }

    public static int M(int i5, double d5) {
        long jDoubleToLongBits = Double.doubleToLongBits(d5);
        return N(i5, (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
    }

    public static int N(int i5, int i6) {
        int i7 = (i5 << 5) + i5 + (i6 & 255);
        int i8 = (i7 << 5) + i7 + ((i6 >> 8) & 255);
        int i9 = (i8 << 5) + i8 + ((i6 >> 16) & 255);
        return ((i9 << 5) + i9 + ((i6 >> 24) & 255)) & Integer.MAX_VALUE;
    }

    public static int O(int i5, Object obj) {
        return (i5 * 37) + (obj != null ? obj.hashCode() : 0);
    }

    public static boolean P(CharSequence charSequence) {
        if (charSequence == null) {
            return true;
        }
        for (int i5 = 0; i5 < charSequence.length(); i5++) {
            if (!Character.isWhitespace(charSequence.charAt(i5))) {
                return false;
            }
        }
        return true;
    }

    public static boolean Q(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean R(double d5, double d6) {
        if (d5 != d6) {
            return Double.isNaN(d5) && Double.isNaN(d6);
        }
        return true;
    }

    public static void U(CharSequence charSequence, String str) {
        if (charSequence == null) {
            throw new IllegalArgumentException(str.concat(" may not be null"));
        }
        if (P(charSequence)) {
            throw new IllegalArgumentException(str.concat(" may not be blank"));
        }
    }

    public static void V(CharSequence charSequence, String str) {
        if (charSequence == null) {
            throw new IllegalArgumentException(str.concat(" may not be null"));
        }
        if (Q(charSequence)) {
            throw new IllegalArgumentException(str.concat(" may not be empty"));
        }
    }

    public static void W(AbstractList abstractList, String str) {
        if (abstractList.isEmpty()) {
            throw new IllegalArgumentException(str.concat(" may not be empty"));
        }
    }

    public static void X(int i5, String str) {
        if (i5 < 0) {
            throw new IllegalArgumentException(str.concat(" may not be negative"));
        }
    }

    public static void Y(long j5) {
        if (j5 < 0) {
            throw new IllegalArgumentException("Content length may not be negative");
        }
    }

    public static void Z(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str.concat(" may not be null"));
        }
    }

    public static void a0(Object obj, String str) {
        if (obj == null) {
            throw new IllegalStateException(str.concat(" is null"));
        }
    }

    public static void b0(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof h1) {
                editorInfo.hintText = ((h1) parent).a();
                return;
            }
        }
    }

    public static boolean c0(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static void d0(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Animator animator = (Animator) arrayList.get(i5);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static void e0(int i5, String str) {
        if (i5 <= 0) {
            throw new IllegalArgumentException(str.concat(" may not be negative or zero"));
        }
    }

    public static StringBuilder f0(String str) {
        StringBuilder sb = new StringBuilder(str);
        int length = sb.length();
        do {
            length--;
        } while (sb.charAt(length) == '0');
        sb.delete(length + 1, sb.length());
        if (sb.charAt(length) == '.') {
            sb.deleteCharAt(length);
        }
        return sb;
    }

    public static void h(double d5, int i5, StringBuilder sb) {
        boolean z5 = false;
        if (i5 < 0) {
            i5 = 0;
        } else if (i5 > 17) {
            i5 = 17;
        }
        String str = String.format(Locale.US, "%." + i5 + "g", Double.valueOf(d5));
        boolean z6 = false;
        for (int i6 = 0; i6 < str.length(); i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt != '.') {
                if (cCharAt == 'e' || cCharAt == 'E') {
                    z5 = true;
                    break;
                }
            } else {
                z6 = true;
            }
        }
        if (!z6 || z5) {
            sb.append(str);
        } else {
            sb.append((CharSequence) f0(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0694 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0696 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x06eb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(e eVar, c cVar, ArrayList arrayList, int i5) {
        int i6;
        q.b[] bVarArr;
        int i7;
        int i8;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        q.c[] cVarArr;
        int i9;
        q.b[] bVarArr2;
        q.d dVar;
        int i10;
        q.d dVar2;
        q.d dVar3;
        int i11;
        g gVar;
        int i12;
        q.d dVar4;
        int i13;
        int i14;
        q.d dVar5;
        g gVar2;
        g gVar3;
        q.c cVar2;
        q.c cVar3;
        q.c cVar4;
        g gVar4;
        q.c cVar5;
        q.d dVar6;
        q.d dVar7;
        q.d dVar8;
        int size;
        float f5;
        ArrayList<q.d> arrayList2;
        int i15;
        q.d dVar9;
        g gVar5;
        g gVar6;
        int i16;
        int i17;
        q.d dVar10;
        q.d dVar11;
        q.d dVar12;
        int i18;
        g gVar7;
        g gVar8;
        int i19;
        int i20;
        q.d dVar13;
        int i21;
        e eVar2 = eVar;
        ArrayList arrayList3 = arrayList;
        int i22 = 2;
        if (i5 == 0) {
            i6 = eVar2.f4430u0;
            bVarArr = eVar2.x0;
            i7 = 0;
        } else {
            i6 = eVar2.f4431v0;
            bVarArr = eVar2.f4432w0;
            i7 = 2;
        }
        int i23 = 0;
        while (i23 < i6) {
            q.b bVar = bVarArr[i23];
            boolean z11 = bVar.f4373q;
            int i24 = 3;
            int i25 = 8;
            int i26 = 1;
            q.d dVar14 = bVar.f4359a;
            if (z11) {
                i8 = i23;
            } else {
                int i27 = bVar.f4369l;
                int i28 = i27 * 2;
                q.d dVar15 = dVar14;
                q.d dVar16 = dVar15;
                boolean z12 = false;
                while (!z12) {
                    bVar.f4366i += i26;
                    dVar15.f4408j0[i27] = null;
                    dVar15.f4406i0[i27] = null;
                    int i29 = dVar15.f4397d0;
                    q.c[] cVarArr2 = dVar15.M;
                    if (i29 != i25) {
                        dVar15.h(i27);
                        cVarArr2[i28].d();
                        int i30 = i28 + 1;
                        cVarArr2[i30].d();
                        cVarArr2[i28].d();
                        cVarArr2[i30].d();
                        if (bVar.f4360b == null) {
                            bVar.f4360b = dVar15;
                        }
                        bVar.f4362d = dVar15;
                        int i31 = dVar15.P[i27];
                        if (i31 == i24 && ((i21 = dVar15.o[i27]) == 0 || i21 == i24 || i21 == i22)) {
                            bVar.f4367j++;
                            float f6 = dVar15.f4404h0[i27];
                            if (f6 > 0.0f) {
                                bVar.f4368k += f6;
                            }
                            i20 = i23;
                            if (dVar15.f4397d0 != 8 && i31 == 3 && (i21 == 0 || i21 == 3)) {
                                if (f6 < 0.0f) {
                                    bVar.f4371n = true;
                                } else {
                                    bVar.o = true;
                                }
                                if (bVar.f4365h == null) {
                                    bVar.f4365h = new ArrayList<>();
                                }
                                bVar.f4365h.add(dVar15);
                            }
                            if (bVar.f == null) {
                                bVar.f = dVar15;
                            }
                            q.d dVar17 = bVar.f4364g;
                            if (dVar17 != null) {
                                dVar17.f4406i0[i27] = dVar15;
                            }
                            bVar.f4364g = dVar15;
                        } else {
                            i20 = i23;
                        }
                    }
                    q.d dVar18 = dVar16;
                    if (dVar18 != dVar15) {
                        dVar18.f4408j0[i27] = dVar15;
                    }
                    q.c cVar6 = cVarArr2[i28 + 1].f;
                    if (cVar6 != null) {
                        dVar13 = cVar6.f4377d;
                        q.c cVar7 = dVar13.M[i28].f;
                        if (cVar7 == null || cVar7.f4377d != dVar15) {
                            dVar13 = null;
                        }
                    }
                    if (dVar13 == null) {
                        dVar13 = dVar15;
                        z12 = true;
                    }
                    dVar16 = dVar15;
                    i23 = i20;
                    i26 = 1;
                    i25 = 8;
                    i22 = 2;
                    dVar15 = dVar13;
                    i24 = 3;
                }
                i8 = i23;
                q.d dVar19 = bVar.f4360b;
                if (dVar19 != null) {
                    dVar19.M[i28].d();
                }
                q.d dVar20 = bVar.f4362d;
                if (dVar20 != null) {
                    dVar20.M[i28 + 1].d();
                }
                bVar.f4361c = dVar15;
                if (i27 == 0 && bVar.f4370m) {
                    bVar.f4363e = dVar15;
                } else {
                    bVar.f4363e = dVar14;
                }
                bVar.f4372p = bVar.o && bVar.f4371n;
            }
            bVar.f4373q = true;
            if (arrayList3 == null || arrayList3.contains(dVar14)) {
                q.d dVar21 = bVar.f4361c;
                q.d dVar22 = bVar.f4360b;
                q.d dVar23 = bVar.f4362d;
                q.d dVar24 = bVar.f4363e;
                float f7 = bVar.f4368k;
                boolean z13 = eVar2.P[i5] == 2;
                if (i5 == 0) {
                    int i32 = dVar24.f4400f0;
                    boolean z14 = i32 == 0;
                    z6 = i32 == 1;
                    if (i32 == 2) {
                        z7 = z14;
                        z8 = z6;
                        z9 = z7;
                        z10 = true;
                    } else {
                        z5 = z14;
                        z8 = z6;
                        z9 = z5;
                        z10 = false;
                    }
                } else {
                    int i33 = dVar24.f4402g0;
                    boolean z15 = i33 == 0;
                    boolean z16 = i33 == 1;
                    if (i33 == 2) {
                        z7 = z15;
                        z6 = z16;
                        z8 = z6;
                        z9 = z7;
                        z10 = true;
                    } else {
                        z5 = z15;
                        z6 = z16;
                        z8 = z6;
                        z9 = z5;
                        z10 = false;
                    }
                }
                q.d dVar25 = dVar14;
                boolean z17 = false;
                while (true) {
                    cVarArr = eVar2.M;
                    if (z17) {
                        break;
                    }
                    boolean z18 = z17;
                    q.c cVar8 = dVar25.M[i7];
                    int i34 = z10 ? 1 : 4;
                    int iD = cVar8.d();
                    int[] iArr = dVar25.P;
                    int i35 = i6;
                    q.b[] bVarArr3 = bVarArr;
                    boolean z19 = iArr[i5] == 3 && dVar25.o[i5] == 0;
                    q.c cVar9 = cVar8.f;
                    if (cVar9 != null && dVar25 != dVar14) {
                        iD = cVar9.d() + iD;
                    }
                    int i36 = iD;
                    if (!z10 || dVar25 == dVar14 || dVar25 == dVar22) {
                        dVar10 = dVar24;
                    } else {
                        dVar10 = dVar24;
                        i34 = 8;
                    }
                    q.c cVar10 = cVar8.f;
                    q.d dVar26 = dVar14;
                    if (cVar10 != null) {
                        if (dVar25 == dVar22) {
                            gVar7 = cVar8.f4381i;
                            gVar8 = cVar10.f4381i;
                            dVar11 = dVar22;
                            i19 = 6;
                        } else {
                            dVar11 = dVar22;
                            gVar7 = cVar8.f4381i;
                            gVar8 = cVar10.f4381i;
                            i19 = 8;
                        }
                        cVar.f(gVar7, gVar8, i36, i19);
                        cVar.e(cVar8.f4381i, cVar8.f.f4381i, i36, (!z19 || z10) ? i34 : 5);
                    } else {
                        dVar11 = dVar22;
                    }
                    q.c[] cVarArr3 = dVar25.M;
                    if (z13) {
                        if (dVar25.f4397d0 == 8 || iArr[i5] != 3) {
                            i18 = 0;
                        } else {
                            i18 = 0;
                            cVar.f(cVarArr3[i7 + 1].f4381i, cVarArr3[i7].f4381i, 0, 5);
                        }
                        cVar.f(cVarArr3[i7].f4381i, cVarArr[i7].f4381i, i18, 8);
                    }
                    q.c cVar11 = cVarArr3[i7 + 1].f;
                    if (cVar11 != null) {
                        dVar12 = cVar11.f4377d;
                        q.c cVar12 = dVar12.M[i7].f;
                        if (cVar12 == null || cVar12.f4377d != dVar25) {
                            dVar12 = null;
                        }
                    }
                    if (dVar12 != null) {
                        dVar25 = dVar12;
                        z17 = z18;
                    } else {
                        z17 = true;
                    }
                    dVar24 = dVar10;
                    i6 = i35;
                    bVarArr = bVarArr3;
                    dVar14 = dVar26;
                    dVar22 = dVar11;
                }
                q.d dVar27 = dVar24;
                q.d dVar28 = dVar14;
                q.d dVar29 = dVar22;
                i9 = i6;
                bVarArr2 = bVarArr;
                if (dVar23 != null) {
                    int i37 = i7 + 1;
                    if (dVar21.M[i37].f != null) {
                        q.c cVar13 = dVar23.M[i37];
                        if (!(dVar23.P[i5] == 3 && dVar23.o[i5] == 0) || z10) {
                            if (z10) {
                                q.c cVar14 = cVar13.f;
                                if (cVar14.f4377d == eVar2) {
                                    gVar5 = cVar13.f4381i;
                                    gVar6 = cVar14.f4381i;
                                    i16 = -cVar13.d();
                                    i17 = 4;
                                    cVar.e(gVar5, gVar6, i16, i17);
                                }
                            }
                            cVar.g(cVar13.f4381i, dVar21.M[i37].f.f4381i, -cVar13.d(), 6);
                        } else {
                            q.c cVar15 = cVar13.f;
                            if (cVar15.f4377d == eVar2) {
                                gVar5 = cVar13.f4381i;
                                gVar6 = cVar15.f4381i;
                                i16 = -cVar13.d();
                                i17 = 5;
                            }
                            cVar.e(gVar5, gVar6, i16, i17);
                            cVar.g(cVar13.f4381i, dVar21.M[i37].f.f4381i, -cVar13.d(), 6);
                        }
                    }
                }
                if (z13) {
                    int i38 = i7 + 1;
                    g gVar9 = cVarArr[i38].f4381i;
                    q.c cVar16 = dVar21.M[i38];
                    cVar.f(gVar9, cVar16.f4381i, cVar16.d(), 8);
                }
                ArrayList<q.d> arrayList4 = bVar.f4365h;
                if (arrayList4 != null && (size = arrayList4.size()) > 1) {
                    float f8 = (!bVar.f4371n || bVar.f4372p) ? f7 : bVar.f4367j;
                    q.d dVar30 = null;
                    float f9 = 0.0f;
                    int i39 = 0;
                    while (i39 < size) {
                        q.d dVar31 = arrayList4.get(i39);
                        float f10 = dVar31.f4404h0[i5];
                        q.c[] cVarArr4 = dVar31.M;
                        if (f10 >= 0.0f) {
                            f5 = 0.0f;
                        } else if (bVar.f4372p) {
                            cVar.e(cVarArr4[i7 + 1].f4381i, cVarArr4[i7].f4381i, 0, 4);
                            arrayList2 = arrayList4;
                            i15 = size;
                            i39++;
                            arrayList4 = arrayList2;
                            size = i15;
                        } else {
                            f10 = 1.0f;
                            f5 = 0.0f;
                        }
                        if (f10 == f5) {
                            cVar.e(cVarArr4[i7 + 1].f4381i, cVarArr4[i7].f4381i, 0, 8);
                            arrayList2 = arrayList4;
                            i15 = size;
                            i39++;
                            arrayList4 = arrayList2;
                            size = i15;
                        } else {
                            if (dVar30 != null) {
                                q.c[] cVarArr5 = dVar30.M;
                                g gVar10 = cVarArr5[i7].f4381i;
                                int i40 = i7 + 1;
                                g gVar11 = cVarArr5[i40].f4381i;
                                g gVar12 = cVarArr4[i7].f4381i;
                                g gVar13 = cVarArr4[i40].f4381i;
                                arrayList2 = arrayList4;
                                p.b bVarM = cVar.m();
                                i15 = size;
                                bVarM.f4185b = 0.0f;
                                dVar9 = dVar31;
                                if (f8 == 0.0f || f9 == f10) {
                                    bVarM.f4187d.d(gVar10, 1.0f);
                                    bVarM.f4187d.d(gVar11, -1.0f);
                                    bVarM.f4187d.d(gVar13, 1.0f);
                                    bVarM.f4187d.d(gVar12, -1.0f);
                                } else if (f9 == 0.0f) {
                                    bVarM.f4187d.d(gVar10, 1.0f);
                                    bVarM.f4187d.d(gVar11, -1.0f);
                                } else if (f10 == f5) {
                                    bVarM.f4187d.d(gVar12, 1.0f);
                                    bVarM.f4187d.d(gVar13, -1.0f);
                                } else {
                                    float f11 = (f9 / f8) / (f10 / f8);
                                    bVarM.f4187d.d(gVar10, 1.0f);
                                    bVarM.f4187d.d(gVar11, -1.0f);
                                    bVarM.f4187d.d(gVar13, f11);
                                    bVarM.f4187d.d(gVar12, -f11);
                                }
                                cVar.c(bVarM);
                            } else {
                                arrayList2 = arrayList4;
                                i15 = size;
                                dVar9 = dVar31;
                            }
                            f9 = f10;
                            dVar30 = dVar9;
                            i39++;
                            arrayList4 = arrayList2;
                            size = i15;
                        }
                    }
                }
                if (dVar29 != null) {
                    dVar3 = dVar29;
                    if (dVar3 == dVar23 || z10) {
                        q.c cVar17 = dVar28.M[i7];
                        int i41 = i7 + 1;
                        q.c cVar18 = dVar21.M[i41];
                        q.c cVar19 = cVar17.f;
                        g gVar14 = cVar19 != null ? cVar19.f4381i : null;
                        q.c cVar20 = cVar18.f;
                        g gVar15 = cVar20 != null ? cVar20.f4381i : null;
                        q.c cVar21 = dVar3.M[i7];
                        q.c cVar22 = dVar23.M[i41];
                        if (gVar14 == null || gVar15 == null) {
                            dVar = dVar23;
                            i10 = i8;
                        } else {
                            dVar = dVar23;
                            i10 = i8;
                            cVar.b(cVar21.f4381i, gVar14, cVar21.d(), i5 == 0 ? dVar27.f4391a0 : dVar27.f4393b0, gVar15, cVar22.f4381i, cVar22.d(), 7);
                        }
                        i11 = i10;
                        if ((z9 || z8) && dVar3 != null && dVar3 != dVar) {
                            q.c[] cVarArr6 = dVar3.M;
                            q.c cVar23 = cVarArr6[i7];
                            int i42 = i7 + 1;
                            q.c cVar24 = dVar.M[i42];
                            q.c cVar25 = cVar23.f;
                            gVar = cVar25 != null ? cVar25.f4381i : null;
                            q.c cVar26 = cVar24.f;
                            g gVar16 = cVar26 != null ? cVar26.f4381i : null;
                            if (dVar21 != dVar) {
                                q.c cVar27 = dVar21.M[i42].f;
                                gVar16 = cVar27 != null ? cVar27.f4381i : null;
                            }
                            if (dVar3 == dVar) {
                                cVar24 = cVarArr6[i42];
                            }
                            if (gVar != null && gVar16 != null) {
                                cVar.b(cVar23.f4381i, gVar, cVar23.d(), 0.5f, gVar16, cVar24.f4381i, dVar.M[i42].d(), 5);
                            }
                        }
                    } else {
                        dVar = dVar23;
                        i10 = i8;
                        dVar2 = dVar28;
                    }
                } else {
                    dVar = dVar23;
                    i10 = i8;
                    dVar2 = dVar28;
                    dVar3 = dVar29;
                }
                if (!z9 || dVar3 == null) {
                    q.d dVar32 = dVar2;
                    int i43 = 8;
                    if (z8 && dVar3 != null) {
                        int i44 = bVar.f4367j;
                        boolean z20 = i44 > 0 && bVar.f4366i == i44;
                        q.d dVar33 = dVar3;
                        q.d dVar34 = dVar33;
                        while (dVar34 != null) {
                            q.d dVar35 = dVar34.f4408j0[i5];
                            while (dVar35 != null && dVar35.f4397d0 == i43) {
                                dVar35 = dVar35.f4408j0[i5];
                            }
                            if (dVar34 == dVar3 || dVar34 == dVar || dVar35 == null) {
                                dVar4 = dVar33;
                                i13 = i10;
                                i14 = 8;
                            } else {
                                q.d dVar36 = dVar35 == dVar ? null : dVar35;
                                q.c[] cVarArr7 = dVar34.M;
                                q.c cVar28 = cVarArr7[i7];
                                g gVar17 = cVar28.f4381i;
                                int i45 = i7 + 1;
                                g gVar18 = dVar33.M[i45].f4381i;
                                int iD2 = cVar28.d();
                                int iD3 = cVarArr7[i45].d();
                                if (dVar36 != null) {
                                    cVar2 = dVar36.M[i7];
                                    gVar2 = cVar2.f4381i;
                                    dVar5 = dVar36;
                                    q.c cVar29 = cVar2.f;
                                    gVar3 = cVar29 != null ? cVar29.f4381i : null;
                                } else {
                                    dVar5 = dVar36;
                                    q.c cVar30 = dVar.M[i7];
                                    gVar2 = cVar30 != null ? cVar30.f4381i : null;
                                    gVar3 = cVarArr7[i45].f4381i;
                                    cVar2 = cVar30;
                                }
                                int iD4 = cVar2 != null ? cVar2.d() + iD3 : iD3;
                                int iD5 = dVar33.M[i45].d() + iD2;
                                int i46 = z20 ? 8 : 4;
                                if (gVar17 == null || gVar18 == null || gVar2 == null || gVar3 == null) {
                                    dVar4 = dVar33;
                                    i13 = i10;
                                    i14 = 8;
                                } else {
                                    dVar4 = dVar33;
                                    int i47 = iD4;
                                    i13 = i10;
                                    i14 = 8;
                                    cVar.b(gVar17, gVar18, iD5, 0.5f, gVar2, gVar3, i47, i46);
                                }
                                dVar35 = dVar5;
                            }
                            dVar33 = dVar34.f4397d0 != i14 ? dVar34 : dVar4;
                            dVar34 = dVar35;
                            i10 = i13;
                            i43 = 8;
                        }
                        i11 = i10;
                        q.c cVar31 = dVar3.M[i7];
                        q.c cVar32 = dVar32.M[i7].f;
                        int i48 = i7 + 1;
                        q.c cVar33 = dVar.M[i48];
                        q.c cVar34 = dVar21.M[i48].f;
                        if (cVar32 == null) {
                            i12 = 5;
                        } else if (dVar3 != dVar) {
                            i12 = 5;
                            cVar.e(cVar31.f4381i, cVar32.f4381i, cVar31.d(), 5);
                        } else {
                            i12 = 5;
                            if (cVar34 != null) {
                                cVar.b(cVar31.f4381i, cVar32.f4381i, cVar31.d(), 0.5f, cVar33.f4381i, cVar34.f4381i, cVar33.d(), 5);
                            }
                        }
                        if (cVar34 != null && dVar3 != dVar) {
                            cVar.e(cVar33.f4381i, cVar34.f4381i, -cVar33.d(), i12);
                        }
                    }
                    if (z9) {
                        q.c[] cVarArr62 = dVar3.M;
                        q.c cVar232 = cVarArr62[i7];
                        int i422 = i7 + 1;
                        q.c cVar242 = dVar.M[i422];
                        q.c cVar252 = cVar232.f;
                        if (cVar252 != null) {
                        }
                        q.c cVar262 = cVar242.f;
                        if (cVar262 != null) {
                        }
                        if (dVar21 != dVar) {
                        }
                        if (dVar3 == dVar) {
                        }
                        if (gVar != null) {
                        }
                    } else {
                        q.c[] cVarArr622 = dVar3.M;
                        q.c cVar2322 = cVarArr622[i7];
                        int i4222 = i7 + 1;
                        q.c cVar2422 = dVar.M[i4222];
                        q.c cVar2522 = cVar2322.f;
                        if (cVar2522 != null) {
                        }
                        q.c cVar2622 = cVar2422.f;
                        if (cVar2622 != null) {
                        }
                        if (dVar21 != dVar) {
                        }
                        if (dVar3 == dVar) {
                        }
                        if (gVar != null) {
                        }
                    }
                } else {
                    int i49 = bVar.f4367j;
                    boolean z21 = i49 > 0 && bVar.f4366i == i49;
                    q.d dVar37 = dVar3;
                    q.d dVar38 = dVar37;
                    while (dVar38 != null) {
                        q.d dVar39 = dVar38.f4408j0[i5];
                        while (dVar39 != null && dVar39.f4397d0 == 8) {
                            dVar39 = dVar39.f4408j0[i5];
                        }
                        if (dVar39 != null || dVar38 == dVar) {
                            q.c[] cVarArr8 = dVar38.M;
                            q.c cVar35 = cVarArr8[i7];
                            g gVar19 = cVar35.f4381i;
                            q.c cVar36 = cVar35.f;
                            g gVar20 = cVar36 != null ? cVar36.f4381i : null;
                            if (dVar37 != dVar38) {
                                cVar3 = dVar37.M[i7 + 1];
                            } else {
                                if (dVar38 == dVar3 && dVar37 == dVar38) {
                                    cVar3 = dVar2.M[i7].f;
                                    if (cVar3 == null) {
                                        gVar20 = null;
                                    }
                                }
                                int iD6 = cVar35.d();
                                int i50 = i7 + 1;
                                int iD7 = cVarArr8[i50].d();
                                if (dVar39 == null) {
                                    cVar4 = dVar39.M[i7];
                                    gVar4 = cVar4.f4381i;
                                    cVar5 = cVarArr8[i50];
                                } else {
                                    cVar4 = dVar21.M[i50].f;
                                    gVar4 = cVar4 != null ? cVar4.f4381i : null;
                                    cVar5 = cVarArr8[i50];
                                }
                                g gVar21 = cVar5.f4381i;
                                if (cVar4 != null) {
                                    iD7 = cVar4.d() + iD7;
                                }
                                if (dVar37 != null) {
                                    iD6 += dVar37.M[i50].d();
                                }
                                if (gVar19 != null || gVar20 == null || gVar4 == null || gVar21 == null) {
                                    dVar6 = dVar2;
                                    dVar7 = dVar39;
                                    dVar8 = dVar37;
                                } else {
                                    if (dVar38 == dVar3) {
                                        iD6 = dVar3.M[i7].d();
                                    }
                                    int i51 = iD6;
                                    if (dVar38 == dVar) {
                                        iD7 = dVar.M[i50].d();
                                    }
                                    g gVar22 = gVar4;
                                    dVar6 = dVar2;
                                    dVar7 = dVar39;
                                    int i52 = iD7;
                                    dVar8 = dVar37;
                                    cVar.b(gVar19, gVar20, i51, 0.5f, gVar22, gVar21, i52, z21 ? 8 : 5);
                                }
                            }
                            gVar20 = cVar3.f4381i;
                            int iD62 = cVar35.d();
                            int i502 = i7 + 1;
                            int iD72 = cVarArr8[i502].d();
                            if (dVar39 == null) {
                            }
                            g gVar212 = cVar5.f4381i;
                            if (cVar4 != null) {
                            }
                            if (dVar37 != null) {
                            }
                            if (gVar19 != null) {
                                dVar6 = dVar2;
                                dVar7 = dVar39;
                                dVar8 = dVar37;
                            }
                        }
                        if (dVar38.f4397d0 == 8) {
                            dVar38 = dVar8;
                        }
                        dVar2 = dVar6;
                        dVar37 = dVar38;
                        dVar38 = dVar7;
                    }
                }
                i11 = i10;
                if (z9) {
                }
            } else {
                i9 = i6;
                bVarArr2 = bVarArr;
                i11 = i8;
            }
            i23 = i11 + 1;
            i22 = 2;
            eVar2 = eVar;
            arrayList3 = arrayList;
            i6 = i9;
            bVarArr = bVarArr2;
        }
    }

    public static void j(List list, o2.b bVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.kvenjoy.drawsoft.lib.font.j) it.next()).a(bVar);
        }
    }

    public static void j0(List list, float f5, float f6) {
        if (f5 == 0.0f) {
            return;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((com.kvenjoy.drawsoft.lib.font.j) list.get(i5)).p(f5, f6);
        }
    }

    public static int k(int i5, int i6, int[] iArr) {
        int i7 = i5 - 1;
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = (i8 + i7) >>> 1;
            int i10 = iArr[i9];
            if (i10 < i6) {
                i8 = i9 + 1;
            } else {
                if (i10 <= i6) {
                    return i9;
                }
                i7 = i9 - 1;
            }
        }
        return ~i8;
    }

    public static void k0(List list, float f5, float f6) {
        if (f5 == 1.0f && f6 == 1.0f) {
            return;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((com.kvenjoy.drawsoft.lib.font.j) list.get(i5)).q(f5, f6);
        }
    }

    public static int l(long[] jArr, int i5, long j5) {
        int i6 = i5 - 1;
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) >>> 1;
            long j6 = jArr[i8];
            if (j6 < j5) {
                i7 = i8 + 1;
            } else {
                if (j6 <= j5) {
                    return i8;
                }
                i6 = i8 - 1;
            }
        }
        return ~i7;
    }

    public static void m(androidx.lifecycle.j jVar, StringBuilder sb) {
        String hexString;
        int iLastIndexOf;
        if (jVar == null) {
            hexString = "null";
        } else {
            String simpleName = jVar.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = jVar.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(iLastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            hexString = Integer.toHexString(System.identityHashCode(jVar));
        }
        sb.append(hexString);
    }

    public static void n(String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void o(String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(str);
        }
    }

    public static void p(boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException();
        }
    }

    public static void q(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void q0(List list, float f5, float f6) {
        if (f5 == 0.0f && f6 == 0.0f) {
            return;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((com.kvenjoy.drawsoft.lib.font.j) list.get(i5)).s(f5, f6);
        }
    }

    public static void r(e eVar, c cVar, q.d dVar) {
        dVar.f4409k = -1;
        dVar.f4411l = -1;
        int i5 = eVar.P[0];
        int[] iArr = dVar.P;
        if (i5 != 2 && iArr[0] == 4) {
            q.c cVar2 = dVar.E;
            int i6 = cVar2.f4379g;
            int iK = eVar.k();
            q.c cVar3 = dVar.G;
            int i7 = iK - cVar3.f4379g;
            cVar2.f4381i = cVar.l(cVar2);
            cVar3.f4381i = cVar.l(cVar3);
            cVar.d(cVar2.f4381i, i6);
            cVar.d(cVar3.f4381i, i7);
            dVar.f4409k = 2;
            dVar.V = i6;
            int i8 = i7 - i6;
            dVar.R = i8;
            int i9 = dVar.Y;
            if (i8 < i9) {
                dVar.R = i9;
            }
        }
        if (eVar.P[1] == 2 || iArr[1] != 4) {
            return;
        }
        q.c cVar4 = dVar.F;
        int i10 = cVar4.f4379g;
        int i11 = eVar.i();
        q.c cVar5 = dVar.H;
        int i12 = i11 - cVar5.f4379g;
        cVar4.f4381i = cVar.l(cVar4);
        cVar5.f4381i = cVar.l(cVar5);
        cVar.d(cVar4.f4381i, i10);
        cVar.d(cVar5.f4381i, i12);
        if (dVar.X > 0 || dVar.f4397d0 == 8) {
            q.c cVar6 = dVar.I;
            g gVarL = cVar.l(cVar6);
            cVar6.f4381i = gVarL;
            cVar.d(gVarL, dVar.X + i10);
        }
        dVar.f4411l = 2;
        dVar.W = i10;
        int i13 = i12 - i10;
        dVar.S = i13;
        int i14 = dVar.Z;
        if (i13 < i14) {
            dVar.S = i14;
        }
    }

    public static Class r0(Class cls) {
        return cls == Integer.TYPE ? Integer.class : cls == Float.TYPE ? Float.class : cls == Byte.TYPE ? Byte.class : cls == Double.TYPE ? Double.class : cls == Long.TYPE ? Long.class : cls == Character.TYPE ? Character.class : cls == Boolean.TYPE ? Boolean.class : cls == Short.TYPE ? Short.class : cls == Void.TYPE ? Void.class : cls;
    }

    public static int t(int i5, int i6, int i7) {
        return i5 < i6 ? i6 : i5 > i7 ? i7 : i5;
    }

    public static Object u(Object obj) throws CloneNotSupportedException {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Cloneable)) {
            throw new CloneNotSupportedException();
        }
        try {
            try {
                return obj.getClass().getMethod("clone", null).invoke(obj, null);
            } catch (IllegalAccessException e5) {
                throw new IllegalAccessError(e5.getMessage());
            } catch (InvocationTargetException e6) {
                Throwable cause = e6.getCause();
                if (cause instanceof CloneNotSupportedException) {
                    throw ((CloneNotSupportedException) cause);
                }
                throw new Error("Unexpected exception", cause);
            }
        } catch (NoSuchMethodException e7) {
            throw new NoSuchMethodError(e7.getMessage());
        }
    }

    public static ArrayList v(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            arrayList.add(((com.kvenjoy.drawsoft.lib.font.j) list.get(i5)).clone());
        }
        return arrayList;
    }

    public static void w(t2.j jVar) throws IOException {
        InputStream content;
        if (jVar == null || !jVar.isStreaming() || (content = jVar.getContent()) == null) {
            return;
        }
        content.close();
    }

    public static final boolean y(int i5, int i6) {
        return (i5 & i6) == i6;
    }

    public static boolean z(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // cz.msebera.android.httpclient.entity.d
    public long b(o oVar) throws a0 {
        long j5;
        Z(oVar, "HTTP message");
        t2.e eVarJ = oVar.J("Transfer-Encoding");
        if (eVarJ != null) {
            try {
                f[] fVarArrB = eVarJ.b();
                int length = fVarArrB.length;
                return (!"identity".equalsIgnoreCase(eVarJ.getValue()) && length > 0 && "chunked".equalsIgnoreCase(fVarArrB[length + (-1)].getName())) ? -2L : -1L;
            } catch (z e5) {
                throw new a0("Invalid Transfer-Encoding header value: " + eVarJ, e5);
            }
        }
        if (oVar.J(HttpHeaders.CONTENT_LENGTH) == null) {
            return -1;
        }
        t2.e[] eVarArrP = oVar.P(HttpHeaders.CONTENT_LENGTH);
        int length2 = eVarArrP.length - 1;
        while (true) {
            if (length2 < 0) {
                j5 = -1;
                break;
            }
            try {
                j5 = Long.parseLong(eVarArrP[length2].getValue());
                break;
            } catch (NumberFormatException unused) {
                length2--;
            }
        }
        if (j5 >= 0) {
            return j5;
        }
        return -1L;
    }

    public void c(View view) {
    }

    @Override // d2.r
    public Object e() {
        return new ConcurrentHashMap();
    }

    public void g() {
    }

    public int g0(m mVar) throws l {
        Z(mVar, "HTTP host");
        int i5 = mVar.f4957d;
        if (i5 > 0) {
            return i5;
        }
        String str = mVar.f4958e;
        if (str.equalsIgnoreCase("http")) {
            return 80;
        }
        if (str.equalsIgnoreCase("https")) {
            return 443;
        }
        throw new l(str.concat(" protocol is not supported"));
    }

    public void n0(View view, int i5) {
        if (!f1939h0) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f1937g0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f1939h0 = true;
        }
        Field field = f1937g0;
        if (field != null) {
            try {
                f1937g0.setInt(view, i5 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public static o4 F() {
        p4.f5685d.getClass();
        return p4.f5683b;
    }

    public static o4 J(int i5) {
        o4 o4Var;
        p4 p4Var = p4.f5685d;
        p4Var.getClass();
        if (i5 == 1) {
            return p4.f5683b;
        }
        if (i5 == 3) {
            return p4.f5684c;
        }
        synchronized (p4Var) {
            o4 o4Var2 = p4Var.f5686a.get(Integer.valueOf(i5));
            if (o4Var2 == null) {
                o4Var2 = new o4(i5);
                p4Var.f5686a.put(Integer.valueOf(i5), o4Var2);
            }
            o4Var = o4Var2;
        }
        return o4Var;
    }

    public static int[] T(o4 o4Var, o4 o4Var2) {
        int[] iArr = new int[o4Var.f5674a];
        Arrays.fill(iArr, -1);
        for (int i5 = 0; i5 < o4Var.f5674a; i5++) {
            iArr[i5] = o4Var2.f5678e[o4Var.f[i5]];
        }
        return iArr;
    }

    public static void m0(View view, v1.f fVar) {
        m1.a aVar = fVar.f5220a.f5241b;
        if (aVar != null && aVar.f3870a) {
            float elevation = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                elevation += ((View) parent).getElevation();
            }
            f.b bVar = fVar.f5220a;
            if (bVar.f5251m != elevation) {
                bVar.f5251m = elevation;
                fVar.m();
            }
        }
    }

    public static String p0(t2.j jVar) throws IOException {
        Charset charsetForName = Charset.forName("utf-8");
        Z(jVar, "Entity");
        InputStream content = jVar.getContent();
        String string = null;
        charset = null;
        Charset charset = null;
        if (content != null) {
            try {
                n("HTTP entity too large to be buffered in memory", jVar.getContentLength() <= 2147483647L);
                int contentLength = (int) jVar.getContentLength();
                if (contentLength < 0) {
                    contentLength = 4096;
                }
                try {
                    cz.msebera.android.httpclient.entity.e eVarC = cz.msebera.android.httpclient.entity.e.c(jVar);
                    if (eVarC != null) {
                        charset = eVarC.f2849c;
                    }
                } catch (UnsupportedCharsetException e5) {
                    if (charsetForName == null) {
                        throw new UnsupportedEncodingException(e5.getMessage());
                    }
                }
                if (charset != null) {
                    charsetForName = charset;
                }
                if (charsetForName == null) {
                    charsetForName = y3.b.f6129a;
                }
                InputStreamReader inputStreamReader = new InputStreamReader(content, charsetForName);
                a4.b bVar = new a4.b(contentLength);
                char[] cArr = new char[1024];
                while (true) {
                    int i5 = inputStreamReader.read(cArr);
                    if (i5 == -1) {
                        break;
                    }
                    bVar.d(cArr, 0, i5);
                }
                string = bVar.toString();
            } finally {
                content.close();
            }
        }
        return string;
    }

    public static v.a x(int i5) {
        return i5 != 0 ? i5 != 1 ? new h() : new v1.d() : new h();
    }

    public long G(t2.r rVar) {
        v3.d dVar = new v3.d(rVar.y("Keep-Alive"));
        while (dVar.hasNext()) {
            if (dVar.f5326d == null) {
                dVar.a();
            }
            t2.f fVar = dVar.f5326d;
            if (fVar == null) {
                throw new NoSuchElementException("No more header elements available");
            }
            dVar.f5326d = null;
            String name = fVar.getName();
            String value = fVar.getValue();
            if (value != null && name.equalsIgnoreCase("timeout")) {
                try {
                    return Long.parseLong(value) * 1000;
                } catch (NumberFormatException unused) {
                }
            }
        }
        return -1L;
    }

    public void l0(View view, int i5, int i6, int i7, int i8) {
        if (!f1935f0) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
                f1934e0 = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e5) {
                Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e5);
            }
            f1935f0 = true;
        }
        Method method = f1934e0;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e6) {
                throw new RuntimeException(e6.getCause());
            }
        }
    }

    public static int S(int i5, int i6, float f5) {
        return z.a.a(z.a.c(i6, Math.round(Color.alpha(i6) * f5)), i5);
    }

    public static URI h0(URI uri, URI uri2) {
        String path;
        String string = uri2.toString();
        if (string.startsWith("?")) {
            String string2 = uri.toString();
            if (string2.indexOf(63) > -1) {
                string2 = string2.substring(0, string2.indexOf(63));
            }
            return URI.create(string2 + uri2.toString());
        }
        boolean zIsEmpty = string.isEmpty();
        if (zIsEmpty) {
            uri2 = URI.create("#");
        }
        URI uriResolve = uri.resolve(uri2);
        if (zIsEmpty) {
            String string3 = uriResolve.toString();
            uriResolve = URI.create(string3.substring(0, string3.indexOf(35)));
        }
        if (!uriResolve.isOpaque() && uriResolve.getAuthority() != null) {
            n("Base URI must be absolute", uriResolve.isAbsolute());
            if (uriResolve.getPath() == null) {
                path = GcodePreprocessorUtils.EMPTY;
            } else {
                path = uriResolve.getPath();
            }
            String[] strArrSplit = path.split("/");
            Stack<String> stack = new Stack();
            for (String str : strArrSplit) {
                if (!str.isEmpty() && !".".equals(str)) {
                    if ("..".equals(str)) {
                        if (!stack.isEmpty()) {
                            stack.pop();
                        }
                    } else {
                        stack.push(str);
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            for (String str2 : stack) {
                sb.append('/');
                sb.append(str2);
            }
            if (path.lastIndexOf(47) == path.length() - 1) {
                sb.append('/');
            }
            try {
                String scheme = uriResolve.getScheme();
                Locale locale = Locale.ROOT;
                URI uri3 = new URI(scheme.toLowerCase(locale), uriResolve.getAuthority().toLowerCase(locale), sb.toString(), null, null);
                if (uriResolve.getQuery() == null && uriResolve.getFragment() == null) {
                    return uri3;
                }
                StringBuilder sb2 = new StringBuilder(uri3.toASCIIString());
                if (uriResolve.getQuery() != null) {
                    sb2.append('?');
                    sb2.append(uriResolve.getRawQuery());
                }
                if (uriResolve.getFragment() != null) {
                    sb2.append('#');
                    sb2.append(uriResolve.getRawFragment());
                }
                return URI.create(sb2.toString());
            } catch (URISyntaxException e5) {
                throw new IllegalArgumentException(e5);
            }
        }
        return uriResolve;
    }

    public static URI i0(URI uri, m mVar, boolean z5) {
        int i5;
        if (uri.isOpaque()) {
            return uri;
        }
        a3.b bVar = new a3.b(uri);
        if (mVar != null) {
            bVar.f47a = mVar.f4958e;
            bVar.f = mVar.f4955a;
            bVar.f48b = null;
            bVar.f49c = null;
            i5 = mVar.f4957d;
        } else {
            bVar.f47a = null;
            bVar.f = null;
            bVar.f48b = null;
            bVar.f49c = null;
            i5 = -1;
        }
        bVar.c(i5);
        if (z5) {
            bVar.f58m = null;
            bVar.f59n = null;
        }
        if (Q(bVar.f53h)) {
            bVar.f53h = "/";
            bVar.f48b = null;
            bVar.f54i = null;
        }
        return new URI(bVar.a());
    }

    public static int[] o0(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        c5.e eVar = (c5.e) c5.b.f2000a;
        eVar.getClass();
        e.a aVar = new e.a(eVar, byteBufferWrap);
        if (aVar.f1998d) {
            aVar.f1997c = true;
            int[] iArr = new int[aVar.k()];
            int i5 = 0;
            while (aVar.k() - aVar.m() > 0) {
                iArr[i5] = aVar.j();
                i5++;
            }
            return iArr;
        }
        throw new IllegalStateException("Derived buffers and their parent can't be expanded.");
    }

    public static int s(Context context, String str) {
        String strPermissionToOp;
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 23) {
            strPermissionToOp = AppOpsManager.permissionToOp(str);
        } else {
            strPermissionToOp = null;
        }
        if (strPermissionToOp != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            if (i5 >= 23) {
                iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
            } else {
                iNoteProxyOpNoThrow = 1;
            }
            if (iNoteProxyOpNoThrow != 0) {
                return -2;
            }
        }
        return 0;
    }

    @Override // v2.j
    public Object d(y3.c cVar) {
        SSLSession sSLSessionO;
        Principal principalB;
        u2.i iVar;
        u2.i iVar2;
        z2.a aVarD = z2.a.d(cVar);
        u2.e eVar = (u2.e) aVarD.b(u2.e.class, "http.auth.target-scope");
        Principal principal = null;
        if (eVar != null) {
            u2.b bVar = eVar.f5120b;
            if (bVar != null && bVar.e() && bVar.d() && (iVar2 = eVar.f5121c) != null) {
                principalB = iVar2.b();
            } else {
                principalB = null;
            }
            if (principalB == null) {
                u2.e eVar2 = (u2.e) aVarD.b(u2.e.class, "http.auth.proxy-scope");
                u2.b bVar2 = eVar2.f5120b;
                if (bVar2 != null && bVar2.e() && bVar2.d() && (iVar = eVar2.f5121c) != null) {
                    principalB = iVar.b();
                    principal = principalB;
                }
            } else {
                principal = principalB;
            }
        }
        if (principal == null) {
            t2.i iVar3 = (t2.i) aVarD.b(t2.i.class, "http.connection");
            if (iVar3.isOpen() && (iVar3 instanceof d3.j) && (sSLSessionO = ((d3.j) iVar3).O()) != null) {
                return sSLSessionO.getLocalPrincipal();
            }
            return principal;
        }
        return principal;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (java.lang.Integer.parseInt(r0[0].getValue()) < 0) goto L23;
     */
    @Override // t2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean f(t2.r rVar, y3.c cVar) {
        boolean z5;
        b0 b0VarA = rVar.S().a();
        t2.e eVarJ = rVar.J("Transfer-Encoding");
        if (eVarJ != null) {
            if (!"chunked".equalsIgnoreCase(eVarJ.getValue())) {
                return false;
            }
        } else {
            int iB = rVar.S().b();
            if (iB >= 200 && iB != 204 && iB != 304 && iB != 205) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                t2.e[] eVarArrP = rVar.P(HttpHeaders.CONTENT_LENGTH);
                if (eVarArrP.length == 1) {
                }
                return false;
            }
        }
        t2.g gVarY = rVar.y("Connection");
        if (!gVarY.hasNext()) {
            gVarY = rVar.y("Proxy-Connection");
        }
        if (gVarY.hasNext()) {
            try {
                v3.m mVar = new v3.m(gVarY);
                boolean z6 = false;
                while (mVar.hasNext()) {
                    String str = mVar.f5355d;
                    if (str != null) {
                        mVar.f5356e = mVar.a(mVar.f5356e);
                        if ("Close".equalsIgnoreCase(str)) {
                            return false;
                        }
                        if ("Keep-Alive".equalsIgnoreCase(str)) {
                            z6 = true;
                        }
                    } else {
                        throw new NoSuchElementException("Iteration already finished.");
                    }
                }
                if (z6) {
                    return true;
                }
            } catch (z unused) {
                return false;
            }
        }
        return !b0VarA.b(u.f);
    }
}
