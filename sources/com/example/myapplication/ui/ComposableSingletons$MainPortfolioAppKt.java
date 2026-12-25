package com.example.myapplication.ui;

import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MainPortfolioApp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$MainPortfolioAppKt {
    public static final ComposableSingletons$MainPortfolioAppKt INSTANCE = new ComposableSingletons$MainPortfolioAppKt();

    /* JADX INFO: renamed from: lambda$-1291274231, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f148lambda$1291274231 = ComposableLambdaKt.composableLambdaInstance(-1291274231, false, new Function2() { // from class: com.example.myapplication.ui.ComposableSingletons$MainPortfolioAppKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainPortfolioAppKt.lambda__1291274231$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1458178235, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f149lambda$1458178235 = ComposableLambdaKt.composableLambdaInstance(-1458178235, false, new Function2() { // from class: com.example.myapplication.ui.ComposableSingletons$MainPortfolioAppKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainPortfolioAppKt.lambda__1458178235$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1291274231$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8331getLambda$1291274231$app() {
        return f148lambda$1291274231;
    }

    /* JADX INFO: renamed from: getLambda$-1458178235$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8332getLambda$1458178235$app() {
        return f149lambda$1458178235;
    }

    static final Unit lambda__1291274231$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C38@1494L38:MainPortfolioApp.kt#u5wl7z");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1291274231, $changed, -1, "com.example.myapplication.ui.ComposableSingletons$MainPortfolioAppKt.lambda$-1291274231.<anonymous> (MainPortfolioApp.kt:38)");
            }
            TextKt.m3067TextNvy7gAk("Richard Mkandawire | Portfolio", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1458178235$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C40@1647L11,41@1722L11,39@1579L185,37@1457L321:MainPortfolioApp.kt#u5wl7z");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1458178235, $changed, -1, "com.example.myapplication.ui.ComposableSingletons$MainPortfolioAppKt.lambda$-1458178235.<anonymous> (MainPortfolioApp.kt:37)");
            }
            ComposableSingletons$MainPortfolioAppKt composableSingletons$MainPortfolioAppKt = INSTANCE;
            AppBarKt.m2085TopAppBarGHTll3U(f148lambda$1291274231, null, null, null, 0.0f, null, TopAppBarDefaults.INSTANCE.m3282topAppBarColors5tl4gsc(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface(), 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnBackground(), 0L, 0L, $composer, TopAppBarDefaults.$stable << 18, 54), null, $composer, 6, 190);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
