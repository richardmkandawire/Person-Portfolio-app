package com.example.myapplication.ui.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.MotionEventCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnimationsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.example.myapplication.ui.screens.AnimationsScreenKt$AnimationsScreen$1$1", f = "AnimationsScreen.kt", i = {0, 0, 1, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_8, MotionEventCompat.AXIS_GENERIC_10, MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {"currentWord", "i", "currentWord", "currentWord", "i"}, s = {"L$0", "I$0", "L$0", "L$0", "I$0"})
final class AnimationsScreenKt$AnimationsScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $displayedText$delegate;
    final /* synthetic */ MutableState<Boolean> $isDeleting$delegate;
    final /* synthetic */ MutableState<Integer> $wordIndex$delegate;
    final /* synthetic */ List<String> $words;
    int I$0;
    int I$1;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimationsScreenKt$AnimationsScreen$1$1(List<String> list, MutableState<Integer> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, Continuation<? super AnimationsScreenKt$AnimationsScreen$1$1> continuation) {
        super(2, continuation);
        this.$words = list;
        this.$wordIndex$delegate = mutableState;
        this.$isDeleting$delegate = mutableState2;
        this.$displayedText$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnimationsScreenKt$AnimationsScreen$1$1(this.$words, this.$wordIndex$delegate, this.$isDeleting$delegate, this.$displayedText$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AnimationsScreenKt$AnimationsScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x007a -> B:17:0x007d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ca -> B:30:0x00cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.myapplication.ui.screens.AnimationsScreenKt$AnimationsScreen$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
