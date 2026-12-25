package com.example.myapplication.ui.screens;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material.icons.filled.PhoneKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.core.net.MailTo;
import com.example.myapplication.data.PortfolioRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a3\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"ContactScreen", "", "(Landroidx/compose/runtime/Composer;I)V", "ContactItem", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "value", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ContactScreenKt {
    static final Unit ContactItem$lambda$16(ImageVector imageVector, String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        ContactItem(imageVector, str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ContactScreen$lambda$12(int i, Composer composer, int i2) {
        ContactScreen(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ContactScreen(Composer $composer, final int $changed) {
        Composer $composer2;
        Function0<ComposeUiNode> function0;
        Composer $composer3 = $composer.startRestartGroup(800280130);
        ComposerKt.sourceInformation($composer3, "C(ContactScreen)24@972L7,25@1002L21,27@1029L2619:ContactScreen.kt#godn9k");
        if (!$composer3.shouldExecute($changed != 0, $changed & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(800280130, $changed, -1, "com.example.myapplication.ui.screens.ContactScreen (ContactScreen.kt:23)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
            Modifier modifierM814padding3ABfNKs = PaddingKt.m814padding3ABfNKs(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7900constructorimpl(24));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            $composer2 = $composer3;
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifierM814padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4370setimpl(composerM4362constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4370setimpl(composerM4362constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4366initimpl(composerM4362constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4368reconcileimpl(composerM4362constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4370setimpl(composerM4362constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 971951414, "C35@1252L10,37@1355L11,33@1177L212,39@1398L40,42@1562L10,43@1619L11,40@1447L210,45@1666L41,49@1846L11,49@1804L69,51@1932L1710,47@1717L1925:ContactScreen.kt#godn9k");
            TextKt.m3067TextNvy7gAk("Get in Touch", null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnBackground(), null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getHeadlineMedium(), $composer3, 1572870, 0, 131002);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(4)), $composer3, 6);
            TextKt.m3067TextNvy7gAk("Available for work, collaborations, and discussions.", null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.m846height3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(24)), $composer3, 6);
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(16)), CardDefaults.INSTANCE.m2139cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(685059930, true, new Function3() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ContactScreenKt.ContactScreen$lambda$11$lambda$10(context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer3, 196614, 24);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContactScreenKt.ContactScreen$lambda$12($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:29:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:30:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:34:0x021e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0228  */
    /* JADX WARN: Code duplicated, block: B:37:0x022b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0279  */
    /* JADX WARN: Code duplicated, block: B:44:0x0284  */
    /* JADX WARN: Code duplicated, block: B:48:0x02c3  */
    static final Unit ContactScreen$lambda$11$lambda$10(final Context $context, ColumnScope Card, Composer $composer, int $changed) {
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
        Composer composer6;
        boolean zChangedInstance3;
        Object objRememberedValue3;
        Composer composer7;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C52@1946L1686:ContactScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(685059930, $changed, -1, "com.example.myapplication.ui.screens.ContactScreen.<anonymous>.<anonymous> (ContactScreen.kt:52)");
            }
            Modifier modifierM814padding3ABfNKs = PaddingKt.m814padding3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(20));
            Arrangement.Vertical verticalM684spacedBy0680j_4 = Arrangement.INSTANCE.m684spacedBy0680j_4(Dp.m7900constructorimpl(16));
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
            ComposerKt.sourceInformationMarkerStart($composer, 1753245813, "C60@2277L241,56@2104L414,71@2726L175,67@2536L365,80@3093L158,76@2919L332,89@3451L167,85@3269L349:ContactScreen.kt#godn9k");
            ImageVector email = EmailKt.getEmail(Icons.INSTANCE.getDefault());
            String email2 = PortfolioRepository.INSTANCE.getEmail();
            ComposerKt.sourceInformationMarkerStart($composer, 1719128565, "CC(remember):ContactScreen.kt#9igjgp");
            boolean zChangedInstance4 = $composer.changedInstance($context);
            Object objRememberedValue4 = $composer.rememberedValue();
            if (!zChangedInstance4) {
                composer = $composer;
                if (objRememberedValue4 != Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                ContactItem(email, "Email Me", email2, (Function0) objRememberedValue4, composer2, 48);
                ImageVector language = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                String githubProfile = PortfolioRepository.INSTANCE.getGithubProfile();
                ComposerKt.sourceInformationMarkerStart(composer2, 1719142867, "CC(remember):ContactScreen.kt#9igjgp");
                zChangedInstance = composer2.changedInstance($context);
                objRememberedValue = composer2.rememberedValue();
                if (!zChangedInstance) {
                    composer3 = composer2;
                    if (objRememberedValue != Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer4 = composer3;
                    ContactItem(language, "GitHub Profile", githubProfile, (Function0) objRememberedValue, composer4, 48);
                    ImageVector phone = PhoneKt.getPhone(Icons.INSTANCE.getDefault());
                    ComposerKt.sourceInformationMarkerStart(composer4, 1719154594, "CC(remember):ContactScreen.kt#9igjgp");
                    zChangedInstance2 = composer4.changedInstance($context);
                    objRememberedValue2 = composer4.rememberedValue();
                    if (!zChangedInstance2) {
                        composer5 = composer4;
                        if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        composer6 = composer5;
                        ContactItem(phone, "WhatsApp Connect", "Chat on WhatsApp", (Function0) objRememberedValue2, composer6, 432);
                        ImageVector share = ShareKt.getShare(Icons.INSTANCE.getDefault());
                        String cvUrl = PortfolioRepository.INSTANCE.getCvUrl();
                        ComposerKt.sourceInformationMarkerStart(composer6, 1719166059, "CC(remember):ContactScreen.kt#9igjgp");
                        zChangedInstance3 = composer6.changedInstance($context);
                        objRememberedValue3 = composer6.rememberedValue();
                        if (!zChangedInstance3) {
                            composer7 = composer6;
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            Composer composer8 = composer7;
                            ContactItem(share, "Portfolio Website", cvUrl, (Function0) objRememberedValue3, composer8, 48);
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
                            composer7 = composer6;
                        }
                        objRememberedValue3 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7($context);
                            }
                        };
                        composer6.updateRememberedValue(objRememberedValue3);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        Composer composer9 = composer7;
                        ContactItem(share, "Portfolio Website", cvUrl, (Function0) objRememberedValue3, composer9, 48);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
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
                    objRememberedValue2 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5($context);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer6 = composer5;
                    ContactItem(phone, "WhatsApp Connect", "Chat on WhatsApp", (Function0) objRememberedValue2, composer6, 432);
                    ImageVector share2 = ShareKt.getShare(Icons.INSTANCE.getDefault());
                    String cvUrl2 = PortfolioRepository.INSTANCE.getCvUrl();
                    ComposerKt.sourceInformationMarkerStart(composer6, 1719166059, "CC(remember):ContactScreen.kt#9igjgp");
                    zChangedInstance3 = composer6.changedInstance($context);
                    objRememberedValue3 = composer6.rememberedValue();
                    if (!zChangedInstance3) {
                        composer7 = composer6;
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        Composer composer10 = composer7;
                        ContactItem(share2, "Portfolio Website", cvUrl2, (Function0) objRememberedValue3, composer10, 48);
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
                        composer7 = composer6;
                    }
                    objRememberedValue3 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7($context);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Composer composer11 = composer7;
                    ContactItem(share2, "Portfolio Website", cvUrl2, (Function0) objRememberedValue3, composer11, 48);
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
                objRememberedValue = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$4$lambda$3($context);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer4 = composer3;
                ContactItem(language, "GitHub Profile", githubProfile, (Function0) objRememberedValue, composer4, 48);
                ImageVector phone2 = PhoneKt.getPhone(Icons.INSTANCE.getDefault());
                ComposerKt.sourceInformationMarkerStart(composer4, 1719154594, "CC(remember):ContactScreen.kt#9igjgp");
                zChangedInstance2 = composer4.changedInstance($context);
                objRememberedValue2 = composer4.rememberedValue();
                if (!zChangedInstance2) {
                    composer5 = composer4;
                    if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer6 = composer5;
                    ContactItem(phone2, "WhatsApp Connect", "Chat on WhatsApp", (Function0) objRememberedValue2, composer6, 432);
                    ImageVector share3 = ShareKt.getShare(Icons.INSTANCE.getDefault());
                    String cvUrl3 = PortfolioRepository.INSTANCE.getCvUrl();
                    ComposerKt.sourceInformationMarkerStart(composer6, 1719166059, "CC(remember):ContactScreen.kt#9igjgp");
                    zChangedInstance3 = composer6.changedInstance($context);
                    objRememberedValue3 = composer6.rememberedValue();
                    if (!zChangedInstance3) {
                        composer7 = composer6;
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        Composer composer12 = composer7;
                        ContactItem(share3, "Portfolio Website", cvUrl3, (Function0) objRememberedValue3, composer12, 48);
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
                        composer7 = composer6;
                    }
                    objRememberedValue3 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7($context);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Composer composer13 = composer7;
                    ContactItem(share3, "Portfolio Website", cvUrl3, (Function0) objRememberedValue3, composer13, 48);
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
                    composer5 = composer4;
                }
                objRememberedValue2 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5($context);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer6 = composer5;
                ContactItem(phone2, "WhatsApp Connect", "Chat on WhatsApp", (Function0) objRememberedValue2, composer6, 432);
                ImageVector share4 = ShareKt.getShare(Icons.INSTANCE.getDefault());
                String cvUrl4 = PortfolioRepository.INSTANCE.getCvUrl();
                ComposerKt.sourceInformationMarkerStart(composer6, 1719166059, "CC(remember):ContactScreen.kt#9igjgp");
                zChangedInstance3 = composer6.changedInstance($context);
                objRememberedValue3 = composer6.rememberedValue();
                if (!zChangedInstance3) {
                    composer7 = composer6;
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Composer composer14 = composer7;
                    ContactItem(share4, "Portfolio Website", cvUrl4, (Function0) objRememberedValue3, composer14, 48);
                    ComposerKt.sourceInformationMarkerEnd(composer14);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7 = composer6;
                }
                objRememberedValue3 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7($context);
                    }
                };
                composer6.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Composer composer15 = composer7;
                ContactItem(share4, "Portfolio Website", cvUrl4, (Function0) objRememberedValue3, composer15, 48);
                ComposerKt.sourceInformationMarkerEnd(composer15);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
            }
            objRememberedValue4 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$2$lambda$1($context);
                }
            };
            $composer.updateRememberedValue(objRememberedValue4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer2 = composer;
            ContactItem(email, "Email Me", email2, (Function0) objRememberedValue4, composer2, 48);
            ImageVector language2 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
            String githubProfile2 = PortfolioRepository.INSTANCE.getGithubProfile();
            ComposerKt.sourceInformationMarkerStart(composer2, 1719142867, "CC(remember):ContactScreen.kt#9igjgp");
            zChangedInstance = composer2.changedInstance($context);
            objRememberedValue = composer2.rememberedValue();
            if (!zChangedInstance) {
                composer3 = composer2;
                if (objRememberedValue != Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer4 = composer3;
                ContactItem(language2, "GitHub Profile", githubProfile2, (Function0) objRememberedValue, composer4, 48);
                ImageVector phone3 = PhoneKt.getPhone(Icons.INSTANCE.getDefault());
                ComposerKt.sourceInformationMarkerStart(composer4, 1719154594, "CC(remember):ContactScreen.kt#9igjgp");
                zChangedInstance2 = composer4.changedInstance($context);
                objRememberedValue2 = composer4.rememberedValue();
                if (!zChangedInstance2) {
                    composer5 = composer4;
                    if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer6 = composer5;
                    ContactItem(phone3, "WhatsApp Connect", "Chat on WhatsApp", (Function0) objRememberedValue2, composer6, 432);
                    ImageVector share5 = ShareKt.getShare(Icons.INSTANCE.getDefault());
                    String cvUrl5 = PortfolioRepository.INSTANCE.getCvUrl();
                    ComposerKt.sourceInformationMarkerStart(composer6, 1719166059, "CC(remember):ContactScreen.kt#9igjgp");
                    zChangedInstance3 = composer6.changedInstance($context);
                    objRememberedValue3 = composer6.rememberedValue();
                    if (!zChangedInstance3) {
                        composer7 = composer6;
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        Composer composer16 = composer7;
                        ContactItem(share5, "Portfolio Website", cvUrl5, (Function0) objRememberedValue3, composer16, 48);
                        ComposerKt.sourceInformationMarkerEnd(composer16);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer7 = composer6;
                    }
                    objRememberedValue3 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7($context);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Composer composer17 = composer7;
                    ContactItem(share5, "Portfolio Website", cvUrl5, (Function0) objRememberedValue3, composer17, 48);
                    ComposerKt.sourceInformationMarkerEnd(composer17);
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
                objRememberedValue2 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5($context);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer6 = composer5;
                ContactItem(phone3, "WhatsApp Connect", "Chat on WhatsApp", (Function0) objRememberedValue2, composer6, 432);
                ImageVector share6 = ShareKt.getShare(Icons.INSTANCE.getDefault());
                String cvUrl6 = PortfolioRepository.INSTANCE.getCvUrl();
                ComposerKt.sourceInformationMarkerStart(composer6, 1719166059, "CC(remember):ContactScreen.kt#9igjgp");
                zChangedInstance3 = composer6.changedInstance($context);
                objRememberedValue3 = composer6.rememberedValue();
                if (!zChangedInstance3) {
                    composer7 = composer6;
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Composer composer18 = composer7;
                    ContactItem(share6, "Portfolio Website", cvUrl6, (Function0) objRememberedValue3, composer18, 48);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7 = composer6;
                }
                objRememberedValue3 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7($context);
                    }
                };
                composer6.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Composer composer19 = composer7;
                ContactItem(share6, "Portfolio Website", cvUrl6, (Function0) objRememberedValue3, composer19, 48);
                ComposerKt.sourceInformationMarkerEnd(composer19);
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
            objRememberedValue = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$4$lambda$3($context);
                }
            };
            composer2.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer4 = composer3;
            ContactItem(language2, "GitHub Profile", githubProfile2, (Function0) objRememberedValue, composer4, 48);
            ImageVector phone4 = PhoneKt.getPhone(Icons.INSTANCE.getDefault());
            ComposerKt.sourceInformationMarkerStart(composer4, 1719154594, "CC(remember):ContactScreen.kt#9igjgp");
            zChangedInstance2 = composer4.changedInstance($context);
            objRememberedValue2 = composer4.rememberedValue();
            if (!zChangedInstance2) {
                composer5 = composer4;
                if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer6 = composer5;
                ContactItem(phone4, "WhatsApp Connect", "Chat on WhatsApp", (Function0) objRememberedValue2, composer6, 432);
                ImageVector share7 = ShareKt.getShare(Icons.INSTANCE.getDefault());
                String cvUrl7 = PortfolioRepository.INSTANCE.getCvUrl();
                ComposerKt.sourceInformationMarkerStart(composer6, 1719166059, "CC(remember):ContactScreen.kt#9igjgp");
                zChangedInstance3 = composer6.changedInstance($context);
                objRememberedValue3 = composer6.rememberedValue();
                if (!zChangedInstance3) {
                    composer7 = composer6;
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Composer composer110 = composer7;
                    ContactItem(share7, "Portfolio Website", cvUrl7, (Function0) objRememberedValue3, composer110, 48);
                    ComposerKt.sourceInformationMarkerEnd(composer110);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7 = composer6;
                }
                objRememberedValue3 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7($context);
                    }
                };
                composer6.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Composer composer111 = composer7;
                ContactItem(share7, "Portfolio Website", cvUrl7, (Function0) objRememberedValue3, composer111, 48);
                ComposerKt.sourceInformationMarkerEnd(composer111);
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
            objRememberedValue2 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5($context);
                }
            };
            composer4.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer6 = composer5;
            ContactItem(phone4, "WhatsApp Connect", "Chat on WhatsApp", (Function0) objRememberedValue2, composer6, 432);
            ImageVector share8 = ShareKt.getShare(Icons.INSTANCE.getDefault());
            String cvUrl8 = PortfolioRepository.INSTANCE.getCvUrl();
            ComposerKt.sourceInformationMarkerStart(composer6, 1719166059, "CC(remember):ContactScreen.kt#9igjgp");
            zChangedInstance3 = composer6.changedInstance($context);
            objRememberedValue3 = composer6.rememberedValue();
            if (!zChangedInstance3) {
                composer7 = composer6;
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Composer composer112 = composer7;
                ContactItem(share8, "Portfolio Website", cvUrl8, (Function0) objRememberedValue3, composer112, 48);
                ComposerKt.sourceInformationMarkerEnd(composer112);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer7 = composer6;
            }
            objRememberedValue3 = new Function0() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ContactScreenKt.ContactScreen$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7($context);
                }
            };
            composer6.updateRememberedValue(objRememberedValue3);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            Composer composer113 = composer7;
            ContactItem(share8, "Portfolio Website", cvUrl8, (Function0) objRememberedValue3, composer113, 48);
            ComposerKt.sourceInformationMarkerEnd(composer113);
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

    static final Unit ContactScreen$lambda$11$lambda$10$lambda$9$lambda$2$lambda$1(Context $context) {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(MailTo.MAILTO_SCHEME + PortfolioRepository.INSTANCE.getEmail()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit ContactScreen$lambda$11$lambda$10$lambda$9$lambda$4$lambda$3(Context $context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(PortfolioRepository.INSTANCE.getGithubProfile()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit ContactScreen$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5(Context $context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/"));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit ContactScreen$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(Context $context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(PortfolioRepository.INSTANCE.getCvUrl()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    public static final void ContactItem(final ImageVector icon, final String label, final String value, final Function0<Unit> onClick, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer3 = $composer.startRestartGroup(734280479);
        ComposerKt.sourceInformation($composer3, "C(ContactItem)N(icon,label,value,onClick)108@3919L11,110@3989L938,105@3810L1117:ContactScreen.kt#godn9k");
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
                ComposerKt.traceEventStart(734280479, $dirty, -1, "com.example.myapplication.ui.screens.ContactItem (ContactScreen.kt:104)");
            }
            $composer2 = $composer3;
            SurfaceKt.m2927Surfaceo_FOJdg(onClick, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, RoundedCornerShapeKt.m1122RoundedCornerShape0680j_4(Dp.m7900constructorimpl(12)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0.0f, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-1785523030, true, new Function2() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContactScreenKt.ContactItem$lambda$15(icon, label, value, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), $composer2, (($dirty >> 9) & 14) | 48, 6, 996);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.myapplication.ui.screens.ContactScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContactScreenKt.ContactItem$lambda$16(icon, label, value, onClick, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ContactItem$lambda$15(ImageVector $icon, String $label, String $value, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        ComposerKt.sourceInformation($composer, "C111@3999L922:ContactScreen.kt#godn9k");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1785523030, $changed, -1, "com.example.myapplication.ui.screens.ContactItem.<anonymous> (ContactScreen.kt:111)");
            }
            Modifier modifierM814padding3ABfNKs = PaddingKt.m814padding3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16));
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
            ComposerKt.sourceInformationMarkerStart($composer, -976160659, "C118@4243L11,115@4135L190,121@4338L40,122@4391L520:ContactScreen.kt#godn9k");
            IconKt.m2515Iconww6aTOc($icon, (String) null, SizeKt.m860size3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(24)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.m865width3ABfNKs(Modifier.INSTANCE, Dp.m7900constructorimpl(16)), $composer, 6);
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
            ComposerKt.sourceInformationMarkerStart($composer, -1106456674, "C125@4530L10,126@4594L11,123@4448L192,130@4739L10,132@4858L11,128@4657L240:ContactScreen.kt#godn9k");
            TextKt.m3067TextNvy7gAk($label, null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 131066);
            TextKt.m3067TextNvy7gAk($value, null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), null, 0L, null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 1572864, 0, 131002);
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
