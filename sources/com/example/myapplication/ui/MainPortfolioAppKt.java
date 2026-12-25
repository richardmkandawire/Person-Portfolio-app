package com.example.myapplication.ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.NavigationBarItemColors;
import androidx.compose.material3.NavigationBarItemDefaults;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.profileinstaller.ProfileVerifier;
import com.example.myapplication.ui.screens.AboutScreenKt;
import com.example.myapplication.ui.screens.AnimationsScreenKt;
import com.example.myapplication.ui.screens.ContactScreenKt;
import com.example.myapplication.ui.screens.CvScreenKt;
import com.example.myapplication.ui.screens.HomeScreenKt;
import com.example.myapplication.ui.screens.ProjectsScreenKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainPortfolioApp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003²\u0006\n\u0010\u0004\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"MainPortfolioApp", "", "(Landroidx/compose/runtime/Composer;I)V", "app", "selectedPage", "Lcom/example/myapplication/ui/PortfolioPage;"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class MainPortfolioAppKt {
    static final Unit MainPortfolioApp$lambda$20(int i, Composer composer, int i2) {
        MainPortfolioApp(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MainPortfolioApp(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(595380873);
        ComposerKt.sourceInformation($composer2, "C(MainPortfolioApp)32@1305L62,45@1810L1000,65@2817L956,34@1373L2400:MainPortfolioApp.kt#u5wl7z");
        if ($composer2.shouldExecute($changed != 0, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(595380873, $changed, -1, "com.example.myapplication.ui.MainPortfolioApp (MainPortfolioApp.kt:23)");
            }
            final List pages = CollectionsKt.listOf((Object[]) new PortfolioPage[]{PortfolioPage.Home.INSTANCE, PortfolioPage.About.INSTANCE, PortfolioPage.Projects.INSTANCE, PortfolioPage.Animations.INSTANCE, PortfolioPage.Cv.INSTANCE, PortfolioPage.Contact.INSTANCE});
            ComposerKt.sourceInformationMarkerStart($composer2, 930378567, "CC(remember):MainPortfolioApp.kt#9igjgp");
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(PortfolioPage.Home.INSTANCE, null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue = objMutableStateOf$default;
            }
            final MutableState selectedPage$delegate = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ScaffoldKt.m2760ScaffoldTvnljyQ(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableSingletons$MainPortfolioAppKt.INSTANCE.m8332getLambda$1458178235$app(), ComposableLambdaKt.rememberComposableLambda(1638053796, true, new Function2() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainPortfolioAppKt.MainPortfolioApp$lambda$9(pages, selectedPage$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer2, 54), null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1599308134, true, new Function3() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainPortfolioAppKt.MainPortfolioApp$lambda$19(selectedPage$delegate, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer2, 54), $composer2, 805306806, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainPortfolioAppKt.MainPortfolioApp$lambda$20($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PortfolioPage MainPortfolioApp$lambda$1(MutableState<PortfolioPage> mutableState) {
        return mutableState.getValue();
    }

    static final Unit MainPortfolioApp$lambda$9(final List $pages, final MutableState $selectedPage$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C47@1886L11,48@1920L880,46@1824L976:MainPortfolioApp.kt#u5wl7z");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1638053796, $changed, -1, "com.example.myapplication.ui.MainPortfolioApp.<anonymous> (MainPortfolioApp.kt:46)");
            }
            NavigationBarKt.m2629NavigationBarHsRjFd4(null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface(), 0L, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(960825437, true, new Function3() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainPortfolioAppKt.MainPortfolioApp$lambda$9$lambda$8($pages, $selectedPage$delegate, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 29);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$9$lambda$8(List $pages, final MutableState $selectedPage$delegate, RowScope NavigationBar, Composer $composer, int $changed) {
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter(NavigationBar, "$this$NavigationBar");
        ComposerKt.sourceInformation(composer, "C*56@2430L11,57@2515L11,58@2607L11,59@2692L11,55@2360L386,54@2276L23,51@2032L52,52@2118L65,50@1982L786:MainPortfolioApp.kt#u5wl7z");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= composer.changed(NavigationBar) ? 4 : 2;
        }
        boolean z = true;
        if (composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(960825437, $dirty, -1, "com.example.myapplication.ui.MainPortfolioApp.<anonymous>.<anonymous> (MainPortfolioApp.kt:49)");
            }
            Iterator it = $pages.iterator();
            while (it.hasNext()) {
                final PortfolioPage portfolioPage = (PortfolioPage) it.next();
                boolean zAreEqual = Intrinsics.areEqual(MainPortfolioApp$lambda$1($selectedPage$delegate), portfolioPage);
                int $dirty2 = $dirty;
                Composer composer2 = composer;
                NavigationBarItemColors navigationBarItemColorsM2627colors69fazGs = NavigationBarItemDefaults.INSTANCE.m2627colors69fazGs(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), 0L, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, 0L, composer2, NavigationBarItemDefaults.$stable << 21, 100);
                ComposerKt.sourceInformationMarkerStart(composer2, 2006157012, "CC(remember):MainPortfolioApp.kt#9igjgp");
                boolean zChanged = composer2.changed(portfolioPage);
                Object objRememberedValue = $composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainPortfolioAppKt.MainPortfolioApp$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(portfolioPage, $selectedPage$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                NavigationBarKt.NavigationBarItem(NavigationBar, zAreEqual, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(578069240, true, new Function2() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return MainPortfolioAppKt.MainPortfolioApp$lambda$9$lambda$8$lambda$7$lambda$5(portfolioPage, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), null, false, ComposableLambdaKt.rememberComposableLambda(1179158907, true, new Function2() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return MainPortfolioAppKt.MainPortfolioApp$lambda$9$lambda$8$lambda$7$lambda$6(portfolioPage, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), false, navigationBarItemColorsM2627colors69fazGs, null, composer2, ($dirty2 & 14) | 1575936, 344);
                composer = $composer;
                z = true;
                $dirty = $dirty2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$9$lambda$8$lambda$7$lambda$5(PortfolioPage $page, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C51@2034L48:MainPortfolioApp.kt#u5wl7z");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(578069240, $changed, -1, "com.example.myapplication.ui.MainPortfolioApp.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainPortfolioApp.kt:51)");
            }
            IconKt.m2515Iconww6aTOc($page.getIcon(), $page.getTitle(), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$9$lambda$8$lambda$7$lambda$6(PortfolioPage $page, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C52@2159L10,52@2120L61:MainPortfolioApp.kt#u5wl7z");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1179158907, $changed, -1, "com.example.myapplication.ui.MainPortfolioApp.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainPortfolioApp.kt:52)");
            }
            TextKt.m3067TextNvy7gAk($page.getTitle(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(PortfolioPage $page, MutableState $selectedPage$delegate) {
        $selectedPage$delegate.setValue($page);
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$19(final MutableState $selectedPage$delegate, PaddingValues innerPadding, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
        ComposerKt.sourceInformation($composer, "CN(innerPadding)70@2989L11,71@3022L745,66@2843L924:MainPortfolioApp.kt#u5wl7z");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(innerPadding) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if ($composer.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1599308134, $dirty2, -1, "com.example.myapplication.ui.MainPortfolioApp.<anonymous> (MainPortfolioApp.kt:66)");
            }
            SurfaceKt.m2924SurfaceT9BRK9s(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), innerPadding), null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getBackground(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1576260875, true, new Function2() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainPortfolioAppKt.MainPortfolioApp$lambda$19$lambda$18($selectedPage$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 12582912, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$19$lambda$18(final MutableState $selectedPage$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C:MainPortfolioApp.kt#u5wl7z");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1576260875, $changed, -1, "com.example.myapplication.ui.MainPortfolioApp.<anonymous>.<anonymous> (MainPortfolioApp.kt:72)");
            }
            PortfolioPage portfolioPageMainPortfolioApp$lambda$1 = MainPortfolioApp$lambda$1($selectedPage$delegate);
            if (Intrinsics.areEqual(portfolioPageMainPortfolioApp$lambda$1, PortfolioPage.Home.INSTANCE)) {
                $composer.startReplaceGroup(1336757349);
                ComposerKt.sourceInformation($composer, "74@3148L38,75@3231L41,76@3319L43,77@3406L40,73@3096L368");
                ComposerKt.sourceInformationMarkerStart($composer, 1336758683, "CC(remember):MainPortfolioApp.kt#9igjgp");
                Object objRememberedValue = $composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainPortfolioAppKt.MainPortfolioApp$lambda$19$lambda$18$lambda$11$lambda$10($selectedPage$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                Function0 function0 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, 1336761342, "CC(remember):MainPortfolioApp.kt#9igjgp");
                Object objRememberedValue2 = $composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainPortfolioAppKt.MainPortfolioApp$lambda$19$lambda$18$lambda$13$lambda$12($selectedPage$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj2);
                    objRememberedValue2 = obj2;
                }
                Function0 function1 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, 1336764160, "CC(remember):MainPortfolioApp.kt#9igjgp");
                Object objRememberedValue3 = $composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    Object obj3 = new Function0() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainPortfolioAppKt.MainPortfolioApp$lambda$19$lambda$18$lambda$15$lambda$14($selectedPage$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj3);
                    objRememberedValue3 = obj3;
                }
                Function0 function2 = (Function0) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, 1336766941, "CC(remember):MainPortfolioApp.kt#9igjgp");
                Object objRememberedValue4 = $composer.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    Object obj4 = new Function0() { // from class: com.example.myapplication.ui.MainPortfolioAppKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainPortfolioAppKt.MainPortfolioApp$lambda$19$lambda$18$lambda$17$lambda$16($selectedPage$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj4);
                    objRememberedValue4 = obj4;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                HomeScreenKt.HomeScreen(function0, function1, function2, (Function0) objRememberedValue4, $composer, 3510);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(portfolioPageMainPortfolioApp$lambda$1, PortfolioPage.About.INSTANCE)) {
                $composer.startReplaceGroup(1336770050);
                ComposerKt.sourceInformation($composer, "79@3504L13");
                AboutScreenKt.AboutScreen($composer, 0);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(portfolioPageMainPortfolioApp$lambda$1, PortfolioPage.Projects.INSTANCE)) {
                $composer.startReplaceGroup(1336771845);
                ComposerKt.sourceInformation($composer, "80@3560L16");
                ProjectsScreenKt.ProjectsScreen($composer, 0);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(portfolioPageMainPortfolioApp$lambda$1, PortfolioPage.Animations.INSTANCE)) {
                $composer.startReplaceGroup(1336773799);
                ComposerKt.sourceInformation($composer, "81@3621L18");
                AnimationsScreenKt.AnimationsScreen($composer, 0);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(portfolioPageMainPortfolioApp$lambda$1, PortfolioPage.Cv.INSTANCE)) {
                $composer.startReplaceGroup(1336775551);
                ComposerKt.sourceInformation($composer, "82@3676L10");
                CvScreenKt.CvScreen($composer, 0);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(portfolioPageMainPortfolioApp$lambda$1, PortfolioPage.Contact.INSTANCE)) {
                $composer.startReplaceGroup(1336777220);
                ComposerKt.sourceInformation($composer, "83@3728L15");
                ContactScreenKt.ContactScreen($composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1336755782);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$19$lambda$18$lambda$11$lambda$10(MutableState $selectedPage$delegate) {
        $selectedPage$delegate.setValue(PortfolioPage.About.INSTANCE);
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$19$lambda$18$lambda$13$lambda$12(MutableState $selectedPage$delegate) {
        $selectedPage$delegate.setValue(PortfolioPage.Projects.INSTANCE);
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$19$lambda$18$lambda$15$lambda$14(MutableState $selectedPage$delegate) {
        $selectedPage$delegate.setValue(PortfolioPage.Animations.INSTANCE);
        return Unit.INSTANCE;
    }

    static final Unit MainPortfolioApp$lambda$19$lambda$18$lambda$17$lambda$16(MutableState $selectedPage$delegate) {
        $selectedPage$delegate.setValue(PortfolioPage.Contact.INSTANCE);
        return Unit.INSTANCE;
    }
}
