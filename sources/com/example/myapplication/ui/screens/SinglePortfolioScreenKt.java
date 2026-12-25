package com.example.myapplication.ui.screens;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AnimationKt;
import androidx.compose.material.icons.filled.CodeKt;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.core.net.MailTo;
import com.example.myapplication.data.AnimatedConcept;
import com.example.myapplication.data.PortfolioRepository;
import com.example.myapplication.data.Project;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SinglePortfolioScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a3\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002"}, d2 = {"SinglePortfolioScreen", "", "(Landroidx/compose/runtime/Composer;I)V", "SectionHeader", "title", "", "subtitle", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ContactRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "value", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "pulseScale", ""}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class SinglePortfolioScreenKt {
    static final Unit ContactRow$lambda$38(ImageVector imageVector, String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        ContactRow(imageVector, str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SectionHeader$lambda$34(String str, String str2, int i, Composer composer, int i2) {
        SectionHeader(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SinglePortfolioScreen$lambda$32(int i, Composer composer, int i2) {
        SinglePortfolioScreen(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:51:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:56:0x0a99 A[LOOP:0: B:54:0x0a93->B:56:0x0a99, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0baf A[LOOP:1: B:58:0x0ba9->B:60:0x0baf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0da5  */
    public static final void SinglePortfolioScreen(Composer $composer, final int $changed) {
        Composer $composer2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Composer composer;
        Composer composer2;
        boolean zChangedInstance;
        Object objRememberedValue;
        Composer composer3;
        Iterable projects;
        int i;
        Iterator it;
        Iterable animatedConcepts;
        int i2;
        Iterator it2;
        Composer $composer3 = $composer.startRestartGroup(-1152811582);
        ComposerKt.sourceInformation($composer3, "C(SinglePortfolioScreen)30@1242L7,31@1272L21,34@1365L43,35@1450L273,49@1871L11,45@1729L15082:SinglePortfolioScreen.kt#godn9k");
        if (!$composer3.shouldExecute($changed != 0, $changed & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1152811582, $changed, -1, "com.example.myapplication.ui.screens.SinglePortfolioScreen (SinglePortfolioScreen.kt:29)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
            InfiniteTransition infiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition("pulse", $composer3, 6, 0);
            State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(infiniteTransition, 0.95f, 1.05f, AnimationSpecKt.m168infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(ProgressIndicatorKt.CircularAnimationAdditionalRotationDelay, 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "pulseScale", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            Modifier modifierM815paddingVpY3zN4 = PaddingKt.m815paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground(), null, 2, null), Dp.m7900constructorimpl(20), Dp.m7900constructorimpl(24));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifierM815paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            Composer composerM4362constructorimpl = Updater.m4362constructorimpl($composer3);
            $composer2 = $composer3;
            Updater.m4370setimpl(composerM4362constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1336840678, "C54@2088L1545,92@3643L41,102@4029L11,102@4064L11,95@3729L698,115@4437L41,119@4561L10,120@4617L11,117@4488L160,123@4658L40,127@4793L10,130@4937L11,125@4708L263,133@4981L40,137@5116L10,138@5174L11,135@5031L260,143@5301L41,147@5436L10,149@5535L11,145@5352L281,153@5643L41,156@5717L1235,187@6962L41,188@7052L11,188@7012L86,189@7107L41,192@7197L90,193@7296L41,197@7476L11,197@7434L62,195@7347L2056,237@9413L41,238@9503L11,238@9463L86,239@9558L41,242@9657L106,243@9772L41,303@12665L41,304@12755L11,304@12715L86,305@12810L41,308@12909L96,309@13014L41,345@14615L41,346@14705L11,346@14665L86,347@14760L41,350@14858L94,351@14961L41,355@15141L11,355@15099L62,357@15220L1109,353@15012L1317,379@16339L41,384@16599L10,385@16655L11,382@16442L312,389@16764L41:SinglePortfolioScreen.kt#godn9k");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer3, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor2;
                $composer3.createNode(function1);
            } else {
                function1 = constructor2;
                $composer3.useNode();
            }
            Composer composerM4362constructorimpl2 = Updater.m4362constructorimpl($composer3);
            Updater.m4370setimpl(composerM4362constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i8 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -218341630, "C61@2375L10,63@2483L11,59@2286L235,68@2633L11,69@2733L11,66@2535L1088:SinglePortfolioScreen.kt#godn9k");
            TextKt.m3067TextNvy7gAk("Richard Mkandawire", null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnBackground(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleMedium(), $composer3, 1572870, 0, 131002);
            RoundedCornerShape roundedCornerShapeM1122RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(20));
            long secondary = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSecondary();
            long jM5090copywmQWz5c = Color.m5090copywmQWz5c(secondary, (14 & 1) != 0 ? Color.m5094getAlphaimpl(secondary) : 0.2f, (14 & 2) != 0 ? Color.m5098getRedimpl(secondary) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(secondary) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(secondary) : 0.0f);
            float fM7900constructorimpl = Dp.m7900constructorimpl(1);
            long secondary2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSecondary();
            SurfaceKt.m2924SurfaceT9BRK9s(null, roundedCornerShapeM1122RoundedCornerShape0680j_4, jM5090copywmQWz5c, 0L, 0.0f, 0.0f, BorderStrokeKt.m286BorderStrokecXLIe8U(fM7900constructorimpl, Color.m5090copywmQWz5c(secondary2, (14 & 1) != 0 ? Color.m5094getAlphaimpl(secondary2) : 0.5f, (14 & 2) != 0 ? Color.m5098getRedimpl(secondary2) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(secondary2) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(secondary2) : 0.0f)), ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.m8342getLambda$1920521811$app(), $composer3, 12582912, 57);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(36)), $composer3, 6);
            Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(GraphicsLayerModifierKt.m5257graphicsLayer_6ThJ44$default(SizeKt.m860size3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(100)), SinglePortfolioScreen$lambda$0(stateAnimateFloat), SinglePortfolioScreen$lambda$0(stateAnimateFloat), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524284, null), RoundedCornerShapeKt.getCircleShape()), Brush.INSTANCE.m5052linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m5082boximpl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary()), Color.m5082boximpl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getTertiary())}), (14 & 2) != 0 ? Offset.INSTANCE.m4863getZeroF1C5BW0() : 0L, (14 & 4) != 0 ? Offset.INSTANCE.m4861getInfiniteF1C5BW0() : 0L, (14 & 8) != 0 ? TileMode.INSTANCE.m5487getClamp3opZhB0() : 0), null, 0.0f, 6, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer3, modifierBackground$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i9 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor3;
                $composer3.createNode(function2);
            } else {
                function2 = constructor3;
                $composer3.useNode();
            }
            Composer composerM4362constructorimpl3 = Updater.m4362constructorimpl($composer3);
            Updater.m4370setimpl(composerM4362constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = (i9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i11 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1365042397, "C109@4272L10,110@4336L11,107@4199L218:SinglePortfolioScreen.kt#godn9k");
            TextKt.m3067TextNvy7gAk("RM", null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnPrimary(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineLarge(), $composer3, 1572870, 0, 131002);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(20)), $composer3, 6);
            TextKt.m3067TextNvy7gAk("Hello, I'm", null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSecondary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(4)), $composer3, 6);
            TextKt.m3067TextNvy7gAk(PortfolioRepository.INSTANCE.getName(), null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnBackground(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, TextAlign.m7746boximpl(TextAlign.INSTANCE.m7753getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineLarge(), $composer3, 1572864, 0, 129978);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(6)), $composer3, 6);
            TextKt.m3067TextNvy7gAk(PortfolioRepository.INSTANCE.getRole(), null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary(), null, 0L, null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, TextAlign.m7746boximpl(TextAlign.INSTANCE.m7753getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleMedium(), $composer3, 1572864, 0, 129978);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(14)), $composer3, 6);
            TextKt.m3067TextNvy7gAk(PortfolioRepository.INSTANCE.getBio(), PaddingKt.m816paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7900constructorimpl(8), 0.0f, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, TextAlign.m7746boximpl(TextAlign.INSTANCE.m7753getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 48, 0, 130040);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(24)), $composer3, 6);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM685spacedByD5KLDUw = Arrangement.INSTANCE.m685spacedByD5KLDUw(Dp.m7900constructorimpl(12), Alignment.INSTANCE.getCenterHorizontally());
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalM685spacedByD5KLDUw, Alignment.INSTANCE.getTop(), $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer3, modifierFillMaxWidth$default2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i12 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor4;
                $composer3.createNode(function3);
            } else {
                function3 = constructor4;
                $composer3.useNode();
            }
            Composer composerM4362constructorimpl4 = Updater.m4362constructorimpl($composer3);
            Updater.m4370setimpl(composerM4362constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = (i12 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i14 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -656779020, "C161@5922L175,160@5888L483,173@6427L241,172@6385L557:SinglePortfolioScreen.kt#godn9k");
            ComposerKt.sourceInformationMarkerStart($composer3, -991017536, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
            boolean zChangedInstance2 = $composer3.changedInstance(context);
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (!zChangedInstance2) {
                composer = $composer3;
                if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.Button((Function0) objRememberedValue2, null, false, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(12)), null, null, null, null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.m8343getLambda$788109983$app(), composer, 805306368, 502);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -991001310, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
                zChangedInstance = composer2.changedInstance(context);
                objRememberedValue = composer2.rememberedValue();
                if (!zChangedInstance) {
                    composer3 = composer2;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue, null, false, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(12)), null, null, null, null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.m8341getLambda$1347902945$app(), composer3, 805306368, 502);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                    long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                    DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant) : 0.0f), $composer3, 0, 3);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                    SectionHeader("About Me", "Background, skills, and career aspirations", $composer3, 54);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.getLambda$779497178$app(), $composer3, 196614, 24);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                    long outlineVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                    DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant2, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant2) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant2) : 0.0f), $composer3, 0, 3);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                    SectionHeader("Featured Projects", "Explore code, creativity, and practical solutions", $composer3, 54);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                    $composer3.startReplaceGroup(2035322623);
                    ComposerKt.sourceInformation($composer3, "*248@10022L11,248@9980L62,252@10176L2469,246@9885L2760");
                    projects = PortfolioRepository.INSTANCE.getProjects();
                    i = 0;
                    for (it = projects.iterator(); it.hasNext(); it = it) {
                        final Project project = (Project) it.next();
                        CardKt.Card(PaddingKt.m816paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7900constructorimpl(8), 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1390861864, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$17$lambda$16(project, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, $composer3, 54), $composer3, 196614, 24);
                        projects = projects;
                        i = i;
                    }
                    $composer3.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                    long outlineVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                    DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant3, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant3) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant3) : 0.0f), $composer3, 0, 3);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                    SectionHeader("Animated Concepts", "Typing, hover, and skill-bar animations", $composer3, 54);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                    $composer3.startReplaceGroup(2035425323);
                    ComposerKt.sourceInformation($composer3, "*314@13272L11,314@13230L69,318@13433L1162,312@13135L1460");
                    animatedConcepts = PortfolioRepository.INSTANCE.getAnimatedConcepts();
                    i2 = 0;
                    for (it2 = animatedConcepts.iterator(); it2.hasNext(); it2 = it2) {
                        final AnimatedConcept animatedConcept = (AnimatedConcept) it2.next();
                        CardKt.Card(PaddingKt.m816paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7900constructorimpl(6), 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1443858603, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$21$lambda$20(animatedConcept, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, $composer3, 54), $composer3, 196614, 24);
                        animatedConcepts = animatedConcepts;
                        i2 = i2;
                    }
                    $composer3.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                    long outlineVariant4 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                    DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant4, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant4) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant4) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant4) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant4) : 0.0f), $composer3, 0, 3);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                    SectionHeader("Connect & Contact", "Get in touch or explore portfolio web", $composer3, 54);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(1979609475, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30(context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer3, 54), $composer3, 196614, 24);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    TextKt.m3067TextNvy7gAk("© Richard Mkandawire. All Rights Reserved.\nDesigned and built with HTML, CSS, and JavaScript.", null, Color.m5090copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5094getAlphaimpl(onSurfaceVariant) : 0.7f, (14 & 2) != 0 ? Color.m5098getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(onSurfaceVariant) : 0.0f), null, 0L, null, null, null, 0L, null, TextAlign.m7746boximpl(TextAlign.INSTANCE.m7753getCentere0LSkKk()), 0L, 0, false, 0, 0, null, bodySmall, $composer3, 6, 0, 130042);
                    SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3 = composer2;
                }
                objRememberedValue = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$8$lambda$7$lambda$6(context);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.OutlinedButton((Function0) objRememberedValue, null, false, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(12)), null, null, null, null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.m8341getLambda$1347902945$app(), composer3, 805306368, 502);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                long outlineVariant5 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant5, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant5) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant5) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant5) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant5) : 0.0f), $composer3, 0, 3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                SectionHeader("About Me", "Background, skills, and career aspirations", $composer3, 54);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.getLambda$779497178$app(), $composer3, 196614, 24);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                long outlineVariant6 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant6, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant6) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant6) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant6) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant6) : 0.0f), $composer3, 0, 3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                SectionHeader("Featured Projects", "Explore code, creativity, and practical solutions", $composer3, 54);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                $composer3.startReplaceGroup(2035322623);
                ComposerKt.sourceInformation($composer3, "*248@10022L11,248@9980L62,252@10176L2469,246@9885L2760");
                projects = PortfolioRepository.INSTANCE.getProjects();
                i = 0;
                while (it.hasNext()) {
                    final Project project2 = (Project) it.next();
                    CardKt.Card(PaddingKt.m816paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7900constructorimpl(8), 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1390861864, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$17$lambda$16(project2, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer3, 54), $composer3, 196614, 24);
                    projects = projects;
                    i = i;
                }
                $composer3.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                long outlineVariant7 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant7, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant7) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant7) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant7) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant7) : 0.0f), $composer3, 0, 3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                SectionHeader("Animated Concepts", "Typing, hover, and skill-bar animations", $composer3, 54);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                $composer3.startReplaceGroup(2035425323);
                ComposerKt.sourceInformation($composer3, "*314@13272L11,314@13230L69,318@13433L1162,312@13135L1460");
                animatedConcepts = PortfolioRepository.INSTANCE.getAnimatedConcepts();
                i2 = 0;
                while (it2.hasNext()) {
                    final AnimatedConcept animatedConcept2 = (AnimatedConcept) it2.next();
                    CardKt.Card(PaddingKt.m816paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7900constructorimpl(6), 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1443858603, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$21$lambda$20(animatedConcept2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer3, 54), $composer3, 196614, 24);
                    animatedConcepts = animatedConcepts;
                    i2 = i2;
                }
                $composer3.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                long outlineVariant8 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant8, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant8) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant8) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant8) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant8) : 0.0f), $composer3, 0, 3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                SectionHeader("Connect & Contact", "Get in touch or explore portfolio web", $composer3, 54);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(1979609475, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30(context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer3, 54), $composer3, 196614, 24);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                TextKt.m3067TextNvy7gAk("© Richard Mkandawire. All Rights Reserved.\nDesigned and built with HTML, CSS, and JavaScript.", null, Color.m5090copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5094getAlphaimpl(onSurfaceVariant2) : 0.7f, (14 & 2) != 0 ? Color.m5098getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(onSurfaceVariant2) : 0.0f), null, 0L, null, null, null, 0L, null, TextAlign.m7746boximpl(TextAlign.INSTANCE.m7753getCentere0LSkKk()), 0L, 0, false, 0, 0, null, bodySmall2, $composer3, 6, 0, 130042);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer3;
            }
            objRememberedValue2 = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$8$lambda$4$lambda$3(context);
                }
            };
            $composer3.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue2, null, false, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(12)), null, null, null, null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.m8343getLambda$788109983$app(), composer, 805306368, 502);
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -991001310, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
            zChangedInstance = composer2.changedInstance(context);
            objRememberedValue = composer2.rememberedValue();
            if (!zChangedInstance) {
                composer3 = composer2;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.OutlinedButton((Function0) objRememberedValue, null, false, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(12)), null, null, null, null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.m8341getLambda$1347902945$app(), composer3, 805306368, 502);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                long outlineVariant9 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant9, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant9) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant9) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant9) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant9) : 0.0f), $composer3, 0, 3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                SectionHeader("About Me", "Background, skills, and career aspirations", $composer3, 54);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.getLambda$779497178$app(), $composer3, 196614, 24);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                long outlineVariant10 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant10, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant10) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant10) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant10) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant10) : 0.0f), $composer3, 0, 3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                SectionHeader("Featured Projects", "Explore code, creativity, and practical solutions", $composer3, 54);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                $composer3.startReplaceGroup(2035322623);
                ComposerKt.sourceInformation($composer3, "*248@10022L11,248@9980L62,252@10176L2469,246@9885L2760");
                projects = PortfolioRepository.INSTANCE.getProjects();
                i = 0;
                while (it.hasNext()) {
                    final Project project3 = (Project) it.next();
                    CardKt.Card(PaddingKt.m816paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7900constructorimpl(8), 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1390861864, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$17$lambda$16(project3, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer3, 54), $composer3, 196614, 24);
                    projects = projects;
                    i = i;
                }
                $composer3.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                long outlineVariant11 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant11, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant11) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant11) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant11) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant11) : 0.0f), $composer3, 0, 3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                SectionHeader("Animated Concepts", "Typing, hover, and skill-bar animations", $composer3, 54);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                $composer3.startReplaceGroup(2035425323);
                ComposerKt.sourceInformation($composer3, "*314@13272L11,314@13230L69,318@13433L1162,312@13135L1460");
                animatedConcepts = PortfolioRepository.INSTANCE.getAnimatedConcepts();
                i2 = 0;
                while (it2.hasNext()) {
                    final AnimatedConcept animatedConcept3 = (AnimatedConcept) it2.next();
                    CardKt.Card(PaddingKt.m816paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7900constructorimpl(6), 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1443858603, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$21$lambda$20(animatedConcept3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer3, 54), $composer3, 196614, 24);
                    animatedConcepts = animatedConcepts;
                    i2 = i2;
                }
                $composer3.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                long outlineVariant12 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant12, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant12) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant12) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant12) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant12) : 0.0f), $composer3, 0, 3);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                SectionHeader("Connect & Contact", "Get in touch or explore portfolio web", $composer3, 54);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(1979609475, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30(context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer3, 54), $composer3, 196614, 24);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
                TextStyle bodySmall3 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                long onSurfaceVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                TextKt.m3067TextNvy7gAk("© Richard Mkandawire. All Rights Reserved.\nDesigned and built with HTML, CSS, and JavaScript.", null, Color.m5090copywmQWz5c(onSurfaceVariant3, (14 & 1) != 0 ? Color.m5094getAlphaimpl(onSurfaceVariant3) : 0.7f, (14 & 2) != 0 ? Color.m5098getRedimpl(onSurfaceVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(onSurfaceVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(onSurfaceVariant3) : 0.0f), null, 0L, null, null, null, 0L, null, TextAlign.m7746boximpl(TextAlign.INSTANCE.m7753getCentere0LSkKk()), 0L, 0, false, 0, 0, null, bodySmall3, $composer3, 6, 0, 130042);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer3 = composer2;
            }
            objRememberedValue = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$8$lambda$7$lambda$6(context);
                }
            };
            composer2.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, null, false, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(12)), null, null, null, null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.m8341getLambda$1347902945$app(), composer3, 805306368, 502);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
            long outlineVariant13 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
            DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant13, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant13) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant13) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant13) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant13) : 0.0f), $composer3, 0, 3);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
            SectionHeader("About Me", "Background, skills, and career aspirations", $composer3, 54);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.getLambda$779497178$app(), $composer3, 196614, 24);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
            long outlineVariant14 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
            DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant14, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant14) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant14) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant14) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant14) : 0.0f), $composer3, 0, 3);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
            SectionHeader("Featured Projects", "Explore code, creativity, and practical solutions", $composer3, 54);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
            $composer3.startReplaceGroup(2035322623);
            ComposerKt.sourceInformation($composer3, "*248@10022L11,248@9980L62,252@10176L2469,246@9885L2760");
            projects = PortfolioRepository.INSTANCE.getProjects();
            i = 0;
            while (it.hasNext()) {
                final Project project4 = (Project) it.next();
                CardKt.Card(PaddingKt.m816paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7900constructorimpl(8), 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1390861864, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$17$lambda$16(project4, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer3, 54), $composer3, 196614, 24);
                projects = projects;
                i = i;
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
            long outlineVariant15 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
            DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant15, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant15) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant15) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant15) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant15) : 0.0f), $composer3, 0, 3);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
            SectionHeader("Animated Concepts", "Typing, hover, and skill-bar animations", $composer3, 54);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
            $composer3.startReplaceGroup(2035425323);
            ComposerKt.sourceInformation($composer3, "*314@13272L11,314@13230L69,318@13433L1162,312@13135L1460");
            animatedConcepts = PortfolioRepository.INSTANCE.getAnimatedConcepts();
            i2 = 0;
            while (it2.hasNext()) {
                final AnimatedConcept animatedConcept4 = (AnimatedConcept) it2.next();
                CardKt.Card(PaddingKt.m816paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7900constructorimpl(6), 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1443858603, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$21$lambda$20(animatedConcept4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer3, 54), $composer3, 196614, 24);
                animatedConcepts = animatedConcepts;
                i2 = i2;
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
            long outlineVariant16 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
            DividerKt.m2394HorizontalDivider9IZ8Weo(null, 0.0f, Color.m5090copywmQWz5c(outlineVariant16, (14 & 1) != 0 ? Color.m5094getAlphaimpl(outlineVariant16) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(outlineVariant16) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(outlineVariant16) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(outlineVariant16) : 0.0f), $composer3, 0, 3);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
            SectionHeader("Connect & Contact", "Get in touch or explore portfolio web", $composer3, 54);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer3, 6);
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(1979609475, true, new Function3() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30(context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer3, 196614, 24);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(40)), $composer3, 6);
            TextStyle bodySmall4 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
            long onSurfaceVariant4 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
            TextKt.m3067TextNvy7gAk("© Richard Mkandawire. All Rights Reserved.\nDesigned and built with HTML, CSS, and JavaScript.", null, Color.m5090copywmQWz5c(onSurfaceVariant4, (14 & 1) != 0 ? Color.m5094getAlphaimpl(onSurfaceVariant4) : 0.7f, (14 & 2) != 0 ? Color.m5098getRedimpl(onSurfaceVariant4) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(onSurfaceVariant4) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(onSurfaceVariant4) : 0.0f), null, 0L, null, null, null, 0L, null, TextAlign.m7746boximpl(TextAlign.INSTANCE.m7753getCentere0LSkKk()), 0L, 0, false, 0, 0, null, bodySmall4, $composer3, 6, 0, 130042);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(32)), $composer3, 6);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$32($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float SinglePortfolioScreen$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    static final Unit SinglePortfolioScreen$lambda$31$lambda$8$lambda$4$lambda$3(Context $context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(PortfolioRepository.INSTANCE.getGithubProfile()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit SinglePortfolioScreen$lambda$31$lambda$8$lambda$7$lambda$6(Context $context) {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(MailTo.MAILTO_SCHEME + PortfolioRepository.INSTANCE.getEmail()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x042a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0436  */
    /* JADX WARN: Code duplicated, block: B:38:0x043c  */
    /* JADX WARN: Code duplicated, block: B:42:0x04cd A[LOOP:0: B:40:0x04c7->B:42:0x04cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x056c  */
    static final Unit SinglePortfolioScreen$lambda$31$lambda$17$lambda$16(final Project $project, final Context $context, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer composer;
        int i;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Iterable<String> techStack;
        int i2;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C253@10194L2437:SinglePortfolioScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1390861864, $changed, -1, "com.example.myapplication.ui.screens.SinglePortfolioScreen.<anonymous>.<anonymous>.<anonymous> (SinglePortfolioScreen.kt:253)");
            }
            Modifier modifierM814padding3ABfNKs = PaddingKt.m814padding3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(20));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM814padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor2;
                $composer.createNode(function0);
            } else {
                function0 = constructor2;
                $composer.useNode();
            }
            Composer composerM4362constructorimpl = Updater.m4362constructorimpl($composer);
            Updater.m4370setimpl(composerM4362constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((6 >> 6) & 112) | 6;
            Composer composer2 = $composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -2062138769, "C254@10259L1157,277@11437L40,280@11602L10,281@11671L11,278@11498L223,283@11742L41,284@11804L809:SinglePortfolioScreen.kt#godn9k");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function1 = constructor3;
                composer2.createNode(function1);
            } else {
                function1 = constructor3;
                composer2.useNode();
            }
            Composer composerM4362constructorimpl2 = Updater.m4362constructorimpl(composer2);
            Updater.m4370setimpl(composerM4362constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i8 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 20501112, "C261@10623L10,263@10755L11,259@10517L285,265@10848L183,265@10827L567:SinglePortfolioScreen.kt#godn9k");
            TextKt.m3067TextNvy7gAk($project.getTitle(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurface(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 1572864, 0, 131002);
            ComposerKt.sourceInformationMarkerStart(composer2, 970502549, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance($project) | composer2.changedInstance($context);
            Object objRememberedValue = composer2.rememberedValue();
            if (!zChangedInstance) {
                composer = composer2;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Composer composer3 = composer;
                IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.getLambda$726593120$app(), composer3, 1572864, 62);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(6)), composer2, 6);
                TextKt.m3067TextNvy7gAk($project.getDescription(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 0, 131066);
                SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(12)), composer2, 6);
                Arrangement.Horizontal horizontalM684spacedBy0680j_4 = Arrangement.INSTANCE.m684spacedBy0680j_4(Dp.m7900constructorimpl(8));
                i = 48;
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalM684spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifier);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i9 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function2 = constructor;
                    composer2.createNode(function2);
                } else {
                    function2 = constructor;
                    composer2.useNode();
                }
                Composer composerM4362constructorimpl3 = Updater.m4362constructorimpl(composer2);
                Updater.m4370setimpl(composerM4362constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4370setimpl(composerM4362constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4366initimpl(composerM4362constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4368reconcileimpl(composerM4362constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4370setimpl(composerM4362constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i11 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1900325221, "C:SinglePortfolioScreen.kt#godn9k");
                composer2.startReplaceGroup(1739815062);
                ComposerKt.sourceInformation(composer2, "*288@12079L11,289@12140L425,286@11950L615");
                techStack = $project.getTechStack();
                i2 = 0;
                for (final String str : techStack) {
                    Iterable iterable = techStack;
                    SurfaceKt.m2924SurfaceT9BRK9s(null, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(6)), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getSecondaryContainer(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1782183246, true, new Function2() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(str, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, 12582912, 121);
                    techStack = iterable;
                    i2 = i2;
                    i = i;
                    composer2 = composer2;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = composer2;
            }
            objRememberedValue = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$17$lambda$16$lambda$15$lambda$11$lambda$10$lambda$9($project, $context);
                }
            };
            composer2.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Composer composer4 = composer;
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableSingletons$SinglePortfolioScreenKt.INSTANCE.getLambda$726593120$app(), composer4, 1572864, 62);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(6)), composer2, 6);
            TextKt.m3067TextNvy7gAk($project.getDescription(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 0, 131066);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(12)), composer2, 6);
            Arrangement.Horizontal horizontalM684spacedBy0680j_5 = Arrangement.INSTANCE.m684spacedBy0680j_4(Dp.m7900constructorimpl(8));
            i = 48;
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalM684spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifier2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i12 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function2 = constructor;
                composer2.createNode(function2);
            } else {
                function2 = constructor;
                composer2.useNode();
            }
            Composer composerM4362constructorimpl4 = Updater.m4362constructorimpl(composer2);
            Updater.m4370setimpl(composerM4362constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = (i12 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            int i14 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -1900325221, "C:SinglePortfolioScreen.kt#godn9k");
            composer2.startReplaceGroup(1739815062);
            ComposerKt.sourceInformation(composer2, "*288@12079L11,289@12140L425,286@11950L615");
            techStack = $project.getTechStack();
            i2 = 0;
            while (r67.hasNext()) {
                Iterable iterable2 = techStack;
                SurfaceKt.m2924SurfaceT9BRK9s(null, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(6)), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getSecondaryContainer(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1782183246, true, new Function2() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(str, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, 12582912, 121);
                techStack = iterable2;
                i2 = i2;
                i = i;
                composer2 = composer2;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SinglePortfolioScreen$lambda$31$lambda$17$lambda$16$lambda$15$lambda$11$lambda$10$lambda$9(Project $project, Context $context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse($project.getGithubUrl()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit SinglePortfolioScreen$lambda$31$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(String $tech, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C292@12287L10,293@12368L11,290@12174L361:SinglePortfolioScreen.kt#godn9k");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1782183246, $changed, -1, "com.example.myapplication.ui.screens.SinglePortfolioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SinglePortfolioScreen.kt:290)");
            }
            TextKt.m3067TextNvy7gAk($tech, PaddingKt.m815paddingVpY3zN4(Modifier.INSTANCE, Dp.m7900constructorimpl(8), Dp.m7900constructorimpl(4)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSecondaryContainer(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 48, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit SinglePortfolioScreen$lambda$31$lambda$21$lambda$20(AnimatedConcept $concept, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C319@13451L1130:SinglePortfolioScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1443858603, $changed, -1, "com.example.myapplication.ui.screens.SinglePortfolioScreen.<anonymous>.<anonymous>.<anonymous> (SinglePortfolioScreen.kt:319)");
            }
            Modifier modifierM814padding3ABfNKs = PaddingKt.m814padding3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(18));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM814padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composerM4362constructorimpl = Updater.m4362constructorimpl($composer);
            Updater.m4370setimpl(composerM4362constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 952550925, "C320@13516L743,335@14280L40,338@14445L10,339@14513L11,336@14341L222:SinglePortfolioScreen.kt#godn9k");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer composerM4362constructorimpl2 = Updater.m4362constructorimpl($composer);
            Updater.m4370setimpl(composerM4362constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -568595707, "C324@13757L11,321@13594L270,327@13889L39,330@14059L10,332@14190L11,328@13953L284:SinglePortfolioScreen.kt#godn9k");
            IconKt.m2515Iconww6aTOc(AnimationKt.getAnimation(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m860size3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getTertiary(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.m865width3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(8)), $composer, 6);
            TextKt.m3067TextNvy7gAk($concept.getTitle(), null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 1572864, 0, 131002);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(6)), $composer, 6);
            TextKt.m3067TextNvy7gAk($concept.getDescription(), null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:29:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:30:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:34:0x021f  */
    /* JADX WARN: Code duplicated, block: B:37:0x022a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0269  */
    static final Unit SinglePortfolioScreen$lambda$31$lambda$30(final Context $context, ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Composer composer;
        Composer composer2;
        boolean zChangedInstance;
        Object objRememberedValue;
        Composer composer3;
        Composer composer4;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        Composer composer5;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C358@15234L1085:SinglePortfolioScreen.kt#godn9k");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1979609475, $changed, -1, "com.example.myapplication.ui.screens.SinglePortfolioScreen.<anonymous>.<anonymous> (SinglePortfolioScreen.kt:358)");
            }
            Modifier modifierM814padding3ABfNKs = PaddingKt.m814padding3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(20));
            Arrangement.Vertical verticalM684spacedBy0680j_4 = Arrangement.INSTANCE.m684spacedBy0680j_4(Dp.m7900constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM684spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM814padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composerM4362constructorimpl = Updater.m4362constructorimpl($composer);
            Updater.m4370setimpl(composerM4362constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 622866277, "C362@15483L241,362@15392L332,368@15840L175,368@15741L274,372@16138L167,372@16032L273:SinglePortfolioScreen.kt#godn9k");
            ImageVector email = EmailKt.getEmail(Icons.INSTANCE.getDefault());
            String email2 = PortfolioRepository.INSTANCE.getEmail();
            ComposerKt.sourceInformationMarkerStart($composer, 1682662686, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
            boolean zChangedInstance3 = $composer.changedInstance($context);
            Object objRememberedValue3 = $composer.rememberedValue();
            if (zChangedInstance3) {
                composer = $composer;
            } else {
                composer = $composer;
                if (objRememberedValue3 != Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                ContactRow(email, "Email", email2, (Function0) objRememberedValue3, composer2, 48);
                ImageVector code = CodeKt.getCode(Icons.INSTANCE.getDefault());
                String githubProfile = PortfolioRepository.INSTANCE.getGithubProfile();
                ComposerKt.sourceInformationMarkerStart(composer2, 1682674044, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
                zChangedInstance = composer2.changedInstance($context);
                objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance) {
                    composer3 = composer2;
                } else {
                    composer3 = composer2;
                    if (objRememberedValue != Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer4 = composer3;
                    ContactRow(code, "GitHub", githubProfile, (Function0) objRememberedValue, composer4, 48);
                    ImageVector language = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                    String cvUrl = PortfolioRepository.INSTANCE.getCvUrl();
                    ComposerKt.sourceInformationMarkerStart(composer4, 1682683572, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
                    zChangedInstance2 = composer4.changedInstance($context);
                    objRememberedValue2 = composer4.rememberedValue();
                    if (zChangedInstance2) {
                        composer5 = composer4;
                    } else {
                        composer5 = composer4;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        Composer composer6 = composer5;
                        ContactRow(language, "Portfolio Website", cvUrl, (Function0) objRememberedValue2, composer6, 48);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    objRememberedValue2 = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($context);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    Composer composer7 = composer5;
                    ContactRow(language, "Portfolio Website", cvUrl, (Function0) objRememberedValue2, composer7, 48);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                objRememberedValue = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25($context);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer4 = composer3;
                ContactRow(code, "GitHub", githubProfile, (Function0) objRememberedValue, composer4, 48);
                ImageVector language2 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                String cvUrl2 = PortfolioRepository.INSTANCE.getCvUrl();
                ComposerKt.sourceInformationMarkerStart(composer4, 1682683572, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
                zChangedInstance2 = composer4.changedInstance($context);
                objRememberedValue2 = composer4.rememberedValue();
                if (zChangedInstance2) {
                    composer5 = composer4;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    Composer composer8 = composer5;
                    ContactRow(language2, "Portfolio Website", cvUrl2, (Function0) objRememberedValue2, composer8, 48);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5 = composer4;
                }
                objRememberedValue2 = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($context);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                Composer composer9 = composer5;
                ContactRow(language2, "Portfolio Website", cvUrl2, (Function0) objRememberedValue2, composer9, 48);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            objRememberedValue3 = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23($context);
                }
            };
            $composer.updateRememberedValue(objRememberedValue3);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer2 = composer;
            ContactRow(email, "Email", email2, (Function0) objRememberedValue3, composer2, 48);
            ImageVector code2 = CodeKt.getCode(Icons.INSTANCE.getDefault());
            String githubProfile2 = PortfolioRepository.INSTANCE.getGithubProfile();
            ComposerKt.sourceInformationMarkerStart(composer2, 1682674044, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
            zChangedInstance = composer2.changedInstance($context);
            objRememberedValue = composer2.rememberedValue();
            if (zChangedInstance) {
                composer3 = composer2;
                if (objRememberedValue != Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer4 = composer3;
                ContactRow(code2, "GitHub", githubProfile2, (Function0) objRememberedValue, composer4, 48);
                ImageVector language3 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                String cvUrl3 = PortfolioRepository.INSTANCE.getCvUrl();
                ComposerKt.sourceInformationMarkerStart(composer4, 1682683572, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
                zChangedInstance2 = composer4.changedInstance($context);
                objRememberedValue2 = composer4.rememberedValue();
                if (zChangedInstance2) {
                    composer5 = composer4;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    Composer composer10 = composer5;
                    ContactRow(language3, "Portfolio Website", cvUrl3, (Function0) objRememberedValue2, composer10, 48);
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5 = composer4;
                }
                objRememberedValue2 = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($context);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                Composer composer11 = composer5;
                ContactRow(language3, "Portfolio Website", cvUrl3, (Function0) objRememberedValue2, composer11, 48);
                ComposerKt.sourceInformationMarkerEnd(composer11);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer3 = composer2;
            }
            objRememberedValue = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25($context);
                }
            };
            composer2.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer4 = composer3;
            ContactRow(code2, "GitHub", githubProfile2, (Function0) objRememberedValue, composer4, 48);
            ImageVector language4 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
            String cvUrl4 = PortfolioRepository.INSTANCE.getCvUrl();
            ComposerKt.sourceInformationMarkerStart(composer4, 1682683572, "CC(remember):SinglePortfolioScreen.kt#9igjgp");
            zChangedInstance2 = composer4.changedInstance($context);
            objRememberedValue2 = composer4.rememberedValue();
            if (zChangedInstance2) {
                composer5 = composer4;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                Composer composer12 = composer5;
                ContactRow(language4, "Portfolio Website", cvUrl4, (Function0) objRememberedValue2, composer12, 48);
                ComposerKt.sourceInformationMarkerEnd(composer12);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer5 = composer4;
            }
            objRememberedValue2 = new Function0() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SinglePortfolioScreenKt.SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($context);
                }
            };
            composer4.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            Composer composer13 = composer5;
            ContactRow(language4, "Portfolio Website", cvUrl4, (Function0) objRememberedValue2, composer13, 48);
            ComposerKt.sourceInformationMarkerEnd(composer13);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23(Context $context) {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(MailTo.MAILTO_SCHEME + PortfolioRepository.INSTANCE.getEmail()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(Context $context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(PortfolioRepository.INSTANCE.getGithubProfile()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit SinglePortfolioScreen$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27(Context $context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(PortfolioRepository.INSTANCE.getCvUrl()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    public static final void SectionHeader(final String title, String subtitle, Composer $composer, final int $changed) {
        final String str;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Composer $composer3 = $composer.startRestartGroup(-692772064);
        ComposerKt.sourceInformation($composer3, "C(SectionHeader)N(title,subtitle)395@16884L482:SinglePortfolioScreen.kt#godn9k");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(subtitle) ? 32 : 16;
        }
        if (!$composer3.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            str = subtitle;
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-692772064, $dirty, -1, "com.example.myapplication.ui.screens.SectionHeader (SinglePortfolioScreen.kt:394)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer composerM4362constructorimpl = Updater.m4362constructorimpl($composer3);
            Updater.m4370setimpl(composerM4362constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1831272666, "C398@17003L10,400@17105L11,396@16937L202,402@17148L40,405@17266L10,406@17322L11,403@17197L163:SinglePortfolioScreen.kt#godn9k");
            $composer2 = $composer3;
            TextKt.m3067TextNvy7gAk(title, null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnBackground(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineSmall(), $composer3, ($dirty & 14) | 1572864, 0, 131002);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(2)), $composer3, 6);
            str = subtitle;
            TextKt.m3067TextNvy7gAk(str, null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty >> 3) & 14, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SinglePortfolioScreenKt.SectionHeader$lambda$34(title, str, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ContactRow(final ImageVector icon, final String label, final String value, final Function0<Unit> onClick, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer3 = $composer.startRestartGroup(656159298);
        ComposerKt.sourceInformation($composer3, "C(ContactRow)N(icon,label,value,onClick)416@17618L11,417@17651L733,413@17509L875:SinglePortfolioScreen.kt#godn9k");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(value) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onClick) ? 2048 : 1024;
        }
        if (!$composer3.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(656159298, $dirty, -1, "com.example.myapplication.ui.screens.ContactRow (SinglePortfolioScreen.kt:412)");
            }
            $composer2 = $composer3;
            SurfaceKt.m2927Surfaceo_FOJdg(onClick, null, false, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(10)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0.0f, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-2451881, true, new Function2() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SinglePortfolioScreenKt.ContactRow$lambda$37(icon, label, value, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), $composer2, ($dirty >> 9) & 14, 6, 998);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.myapplication.ui.screens.SinglePortfolioScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SinglePortfolioScreenKt.ContactRow$lambda$38(icon, label, value, onClick, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ContactRow$lambda$37(ImageVector $icon, String $label, String $value, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        ComposerKt.sourceInformation($composer, "C418@17661L717:SinglePortfolioScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2451881, $changed, -1, "com.example.myapplication.ui.screens.ContactRow.<anonymous> (SinglePortfolioScreen.kt:418)");
            }
            Modifier modifierM814padding3ABfNKs = PaddingKt.m814padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7900constructorimpl(14));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM814padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((390 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composerM4362constructorimpl = Updater.m4362constructorimpl($composer);
            Updater.m4370setimpl(composerM4362constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((390 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1773747418, "C424@17905L11,424@17846L112,425@17971L40,426@18024L344:SinglePortfolioScreen.kt#godn9k");
            IconKt.m2515Iconww6aTOc($icon, (String) null, SizeKt.m860size3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.m865width3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(12)), $composer, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer composerM4362constructorimpl2 = Updater.m4362constructorimpl($composer);
            Updater.m4370setimpl(composerM4362constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 900128245, "C427@18122L10,427@18167L11,427@18081L115,428@18254L10,428@18332L11,428@18213L141:SinglePortfolioScreen.kt#godn9k");
            TextKt.m3067TextNvy7gAk($label, null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 131066);
            TextKt.m3067TextNvy7gAk($value, null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), null, 0L, null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 1572864, 0, 131002);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
