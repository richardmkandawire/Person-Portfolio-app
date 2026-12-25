package com.example.myapplication.ui.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.OpenInNewKt;
import androidx.compose.material.icons.filled.CodeKt;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SinglePortfolioScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$SinglePortfolioScreenKt {
    public static final ComposableSingletons$SinglePortfolioScreenKt INSTANCE = new ComposableSingletons$SinglePortfolioScreenKt();

    /* JADX INFO: renamed from: lambda$-1920521811, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f159lambda$1920521811 = ComposableLambdaKt.composableLambdaInstance(-1920521811, false, new Function2() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$SinglePortfolioScreenKt.lambda__1920521811$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-788109983, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f160lambda$788109983 = ComposableLambdaKt.composableLambdaInstance(-788109983, false, new Function3() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$SinglePortfolioScreenKt.lambda__788109983$lambda$2((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1347902945, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f158lambda$1347902945 = ComposableLambdaKt.composableLambdaInstance(-1347902945, false, new Function3() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$SinglePortfolioScreenKt.lambda__1347902945$lambda$3((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$779497178 = ComposableLambdaKt.composableLambdaInstance(779497178, false, new Function3() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$SinglePortfolioScreenKt.lambda_779497178$lambda$8((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$726593120 = ComposableLambdaKt.composableLambdaInstance(726593120, false, new Function2() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$SinglePortfolioScreenKt.lambda_726593120$lambda$9((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1347902945$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8341getLambda$1347902945$app() {
        return f158lambda$1347902945;
    }

    /* JADX INFO: renamed from: getLambda$-1920521811$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8342getLambda$1920521811$app() {
        return f159lambda$1920521811;
    }

    /* JADX INFO: renamed from: getLambda$-788109983$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8343getLambda$788109983$app() {
        return f160lambda$788109983;
    }

    public final Function2<Composer, Integer, Unit> getLambda$726593120$app() {
        return lambda$726593120;
    }

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$779497178$app() {
        return lambda$779497178;
    }

    static final Unit lambda__1920521811$lambda$1(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        ComposerKt.sourceInformation($composer, "C71@2807L802:SinglePortfolioScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1920521811, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt.lambda$-1920521811.<anonymous> (SinglePortfolioScreen.kt:71)");
            }
            Modifier modifierM815paddingVpY3zN4 = PaddingKt.m815paddingVpY3zN4(Modifier.INSTANCE, Dp.m7900constructorimpl(10), Dp.m7900constructorimpl(4));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM815paddingVpY3zN4);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i3 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1755680904, "C79@3195L11,75@3005L234,81@3260L39,84@3425L10,85@3494L11,82@3320L271:SinglePortfolioScreen.kt#godn9k");
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m860size3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSecondary(), null, 2, null), $composer, 0);
            SpacerKt.Spacer(SizeKt.m865width3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(6)), $composer, 6);
            TextKt.m3067TextNvy7gAk("Available for Work", null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSecondary(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 1572870, 0, 131002);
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

    static final Unit lambda__788109983$lambda$2(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C167@6181L84,168@6282L39,169@6338L19:SinglePortfolioScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-788109983, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt.lambda$-788109983.<anonymous> (SinglePortfolioScreen.kt:167)");
            }
            IconKt.m2515Iconww6aTOc(CodeKt.getCode(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m860size3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(18)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m865width3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(6)), $composer, 6);
            TextKt.m3067TextNvy7gAk("View GitHub", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1347902945$lambda$3(RowScope OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C181@6752L85,182@6854L39,183@6910L18:SinglePortfolioScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1347902945, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt.lambda$-1347902945.<anonymous> (SinglePortfolioScreen.kt:181)");
            }
            IconKt.m2515Iconww6aTOc(EmailKt.getEmail(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m860size3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(18)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m865width3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(6)), $composer, 6);
            TextKt.m3067TextNvy7gAk("Contact Me", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_779497178$lambda$8(ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C200@7569L1824:SinglePortfolioScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(779497178, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt.lambda$779497178.<anonymous> (SinglePortfolioScreen.kt:200)");
            }
            Modifier modifierM814padding3ABfNKs = PaddingKt.m814padding3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(20));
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
            ComposerKt.sourceInformationMarkerStart($composer, -132077206, "C203@7745L10,205@7861L11,201@7630L270,207@7917L40,210@8269L10,211@8334L11,208@7974L406,213@8397L41,216@8495L884:SinglePortfolioScreen.kt#godn9k");
            TextKt.m3067TextNvy7gAk("Computer Science Student & Developer", null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 1572870, 0, 131002);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(8)), $composer, 6);
            TextKt.m3067TextNvy7gAk("Passionate about creating thoughtful digital experiences, robust software solutions, and clean, functional user interfaces. Focused on Python, software development, problem-solving, brand UX, and creative technology.", null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM684spacedBy0680j_4 = Arrangement.INSTANCE.m684spacedBy0680j_4(Dp.m7900constructorimpl(8));
            Composer composer = $composer;
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM684spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function1 = constructor2;
                composer.createNode(function1);
            } else {
                function1 = constructor2;
                composer.useNode();
            }
            Composer composerM4362constructorimpl2 = Updater.m4362constructorimpl(composer);
            Updater.m4370setimpl(composerM4362constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            int i6 = 0;
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i7 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 920994957, "C:SinglePortfolioScreen.kt#godn9k");
            composer.startReplaceGroup(-663025596);
            ComposerKt.sourceInformation(composer, "*223@8884L11,224@8939L400,221@8763L576");
            Iterable<String> iterableListOf = CollectionsKt.listOf((Object[]) new String[]{"Python", "Brand & UX", "Problem Solving"});
            int i8 = 0;
            for (final String str : iterableListOf) {
                Iterable iterable = iterableListOf;
                SurfaceKt.m2924SurfaceT9BRK9s(null, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(8)), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1625055755, true, new Function2() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$SinglePortfolioScreenKt.lambda_779497178$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(str, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 12582912, 121);
                composer = composer;
                iterableListOf = iterable;
                i8 = i8;
                i6 = i6;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit lambda_779497178$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(String $strength, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C227@9078L10,228@9155L11,225@8969L344:SinglePortfolioScreen.kt#godn9k");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1625055755, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt.lambda$779497178.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SinglePortfolioScreen.kt:225)");
            }
            TextKt.m3067TextNvy7gAk($strength, PaddingKt.m815paddingVpY3zN4(Modifier.INSTANCE, Dp.m7900constructorimpl(10), Dp.m7900constructorimpl(6)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnPrimaryFixed(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 48, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_726593120$lambda$9(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C272@11254L11,269@11063L305:SinglePortfolioScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(726593120, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$SinglePortfolioScreenKt.lambda$726593120.<anonymous> (SinglePortfolioScreen.kt:269)");
            }
            IconKt.m2515Iconww6aTOc(OpenInNewKt.getOpenInNew(Icons.AutoMirrored.Filled.INSTANCE), "GitHub", SizeKt.m860size3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
