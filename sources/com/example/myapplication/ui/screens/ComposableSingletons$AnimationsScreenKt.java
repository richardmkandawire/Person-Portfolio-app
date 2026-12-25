package com.example.myapplication.ui.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.MenuKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$AnimationsScreenKt {
    public static final ComposableSingletons$AnimationsScreenKt INSTANCE = new ComposableSingletons$AnimationsScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$989976058 = ComposableLambdaKt.composableLambdaInstance(989976058, false, new Function2() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$AnimationsScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AnimationsScreenKt.lambda_989976058$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-694916117, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f154lambda$694916117 = ComposableLambdaKt.composableLambdaInstance(-694916117, false, new Function3() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$AnimationsScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AnimationsScreenKt.lambda__694916117$lambda$2((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-694916117$app, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m8337getLambda$694916117$app() {
        return f154lambda$694916117;
    }

    public final Function2<Composer, Integer, Unit> getLambda$989976058$app() {
        return lambda$989976058;
    }

    static final Unit lambda__694916117$lambda$2(ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C145@5984L1234:AnimationsScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-694916117, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$AnimationsScreenKt.lambda$-694916117.<anonymous> (AnimationsScreen.kt:145)");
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
            ComposerKt.sourceInformationMarkerStart($composer, -2016975537, "C146@6108L10,146@6049L112,147@6182L40,150@6356L11,148@6243L697,161@6961L40,162@7127L10,162@7171L11,162@7022L178:AnimationsScreen.kt#godn9k");
            TextKt.m3067TextNvy7gAk("Hover & Touch Effects", null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 1572870, 0, 131006);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(8)), $composer, 6);
            RoundedCornerShape roundedCornerShapeM1122RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(8));
            long primaryContainer = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimaryContainer();
            long jM5090copywmQWz5c = Color.m5090copywmQWz5c(primaryContainer, (14 & 1) != 0 ? Color.m5094getAlphaimpl(primaryContainer) : 0.3f, (14 & 2) != 0 ? Color.m5098getRedimpl(primaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m5097getGreenimpl(primaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m5095getBlueimpl(primaryContainer) : 0.0f);
            ComposableSingletons$AnimationsScreenKt composableSingletons$AnimationsScreenKt = INSTANCE;
            SurfaceKt.m2924SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), roundedCornerShapeM1122RoundedCornerShape0680j_4, jM5090copywmQWz5c, 0L, 0.0f, 0.0f, null, lambda$989976058, $composer, 12582918, MenuKt.InTransitionDuration);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(8)), $composer, 6);
            TextKt.m3067TextNvy7gAk("Cards, buttons, and navigation respond with smooth visual feedback.", null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 131066);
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

    static final Unit lambda_989976058$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C155@6663L10,156@6736L11,153@6512L406:AnimationsScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(989976058, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$AnimationsScreenKt.lambda$989976058.<anonymous> (AnimationsScreen.kt:153)");
            }
            TextKt.m3067TextNvy7gAk("Move your pointer or touch over this interactive element", PaddingKt.m814padding3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnPrimaryFixed(), null, 0L, null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 1572918, 0, 131000);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
