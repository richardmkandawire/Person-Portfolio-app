package com.example.myapplication.ui.screens;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.OpenInNewKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProjectsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$ProjectsScreenKt {
    public static final ComposableSingletons$ProjectsScreenKt INSTANCE = new ComposableSingletons$ProjectsScreenKt();

    /* JADX INFO: renamed from: lambda$-110652513, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f157lambda$110652513 = ComposableLambdaKt.composableLambdaInstance(-110652513, false, new Function3() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$ProjectsScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$ProjectsScreenKt.lambda__110652513$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1128314056 = ComposableLambdaKt.composableLambdaInstance(1128314056, false, new Function3() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$ProjectsScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$ProjectsScreenKt.lambda_1128314056$lambda$1((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1915165057 = ComposableLambdaKt.composableLambdaInstance(1915165057, false, new Function2() { // from class: com.example.myapplication.ui.screens.ComposableSingletons$ProjectsScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ProjectsScreenKt.lambda_1915165057$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-110652513$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8340getLambda$110652513$app() {
        return f157lambda$110652513;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1128314056$app() {
        return lambda$1128314056;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1915165057$app() {
        return lambda$1915165057;
    }

    static final Unit lambda__110652513$lambda$0(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C73@2822L10,75@2945L11,71@2706L285,77@3012L40:ProjectsScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-110652513, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$ProjectsScreenKt.lambda$-110652513.<anonymous> (ProjectsScreen.kt:71)");
            }
            TextKt.m3067TextNvy7gAk("Featured Programming Projects", null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnBackground(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), $composer, 1572870, 0, 131002);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(8)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1128314056$lambda$1(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C88@3395L41,91@3588L10,93@3711L11,89@3457L300,95@3778L40,98@3987L10,99@4055L11,96@3839L266,101@4126L41:ProjectsScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1128314056, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$ProjectsScreenKt.lambda$1128314056.<anonymous> (ProjectsScreen.kt:88)");
            }
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(24)), $composer, 6);
            TextKt.m3067TextNvy7gAk("Nthaka Pulse Brand Identity & Graphic Design", null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnBackground(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), $composer, 1572870, 0, 131002);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(4)), $composer, 6);
            TextKt.m3067TextNvy7gAk("Visual identity and design assets created in Adobe Photoshop.", null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(12)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1915165057$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C198@8754L11,195@8582L270:ProjectsScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1915165057, $changed, -1, "com.example.myapplication.ui.screens.ComposableSingletons$ProjectsScreenKt.lambda$1915165057.<anonymous> (ProjectsScreen.kt:195)");
            }
            IconKt.m2515Iconww6aTOc(OpenInNewKt.getOpenInNew(Icons.AutoMirrored.Filled.INSTANCE), "Open GitHub", SizeKt.m860size3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
