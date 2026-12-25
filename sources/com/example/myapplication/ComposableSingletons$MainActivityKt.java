package com.example.myapplication;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.example.myapplication.ui.MainPortfolioAppKt;
import com.example.myapplication.ui.screens.SplashScreenKt;
import com.example.myapplication.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$MainActivityKt {
    public static final ComposableSingletons$MainActivityKt INSTANCE = new ComposableSingletons$MainActivityKt();

    /* JADX INFO: renamed from: lambda$-470131821, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f146lambda$470131821 = ComposableLambdaKt.composableLambdaInstance(-470131821, false, new Function2() { // from class: com.example.myapplication.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__470131821$lambda$5((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-721276027, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f147lambda$721276027 = ComposableLambdaKt.composableLambdaInstance(-721276027, false, new Function2() { // from class: com.example.myapplication.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__721276027$lambda$6((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-470131821$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8329getLambda$470131821$app() {
        return f146lambda$470131821;
    }

    /* JADX INFO: renamed from: getLambda$-721276027$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8330getLambda$721276027$app() {
        return f147lambda$721276027;
    }

    static final Unit lambda__721276027$lambda$6(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C16@598L318:MainActivity.kt#ptgicz");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-721276027, $changed, -1, "com.example.myapplication.ComposableSingletons$MainActivityKt.lambda$-721276027.<anonymous> (MainActivity.kt:16)");
            }
            ComposableSingletons$MainActivityKt composableSingletons$MainActivityKt = INSTANCE;
            ThemeKt.MyApplicationTheme(f146lambda$470131821, $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__470131821$lambda$5(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C17@653L33:MainActivity.kt#ptgicz");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-470131821, $changed, -1, "com.example.myapplication.ComposableSingletons$MainActivityKt.lambda$-470131821.<anonymous> (MainActivity.kt:17)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -825112716, "CC(remember):MainActivity.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue = objMutableStateOf$default;
            }
            final MutableState showSplash$delegate = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (lambda__470131821$lambda$5$lambda$1(showSplash$delegate)) {
                $composer.startReplaceGroup(191377720);
                ComposerKt.sourceInformation($composer, "19@754L66,19@741L79");
                ComposerKt.sourceInformationMarkerStart($composer, -825109451, "CC(remember):MainActivity.kt#9igjgp");
                Object objRememberedValue2 = $composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.example.myapplication.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ComposableSingletons$MainActivityKt.lambda__470131821$lambda$5$lambda$4$lambda$3(showSplash$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue2 = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                SplashScreenKt.SplashScreen((Function0) objRememberedValue2, $composer, 6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(191499829);
                ComposerKt.sourceInformation($composer, "23@866L18");
                MainPortfolioAppKt.MainPortfolioApp($composer, 0);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean lambda__470131821$lambda$5$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void lambda__470131821$lambda$5$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit lambda__470131821$lambda$5$lambda$4$lambda$3(MutableState $showSplash$delegate) {
        lambda__470131821$lambda$5$lambda$2($showSplash$delegate, false);
        return Unit.INSTANCE;
    }
}
