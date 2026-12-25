package androidx.compose.ui.layout;

import androidx.collection.IntList;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeLayoutPausableCompositionException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "operations", "Landroidx/collection/IntList;", "slotId", "", "cause", "", "<init>", "(Landroidx/collection/IntList;Ljava/lang/Object;Ljava/lang/Throwable;)V", "operationsList", "", "", "message", "getMessage$annotations", "()V", "getMessage", "()Ljava/lang/String;", "ui"}, k = 1, mv = {2, 0, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
final class SubcomposeLayoutPausableCompositionException extends IllegalStateException {
    private final IntList operations;
    private final Object slotId;

    public static /* synthetic */ void getMessage$annotations() {
    }

    public SubcomposeLayoutPausableCompositionException(IntList operations, Object slotId, Throwable cause) {
        super(cause);
        this.operations = operations;
        this.slotId = slotId;
    }

    private final List<String> operationsList() {
        String stringValue;
        List $this$operationsList_u24lambda_u240 = CollectionsKt.createListBuilder();
        IntList this_$iv = this.operations;
        for (int currentOperation = this_$iv._size - 1; currentOperation >= 0; currentOperation--) {
            int operation = this.operations.get(currentOperation);
            int iM6619constructorimpl = SLOperation.m6619constructorimpl(operation);
            if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6626getCancelPausedPrecompositionNjRlDlw())) {
                stringValue = "CancelPausedPrecomposition";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6632getReuseForceSyncDeactivationNjRlDlw())) {
                stringValue = "ReuseForceSyncDeactivation";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6633getReuseScheduleOutOfFrameDeactivationNjRlDlw())) {
                stringValue = "ReuseScheduleOutOfFrameDeactivation";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6634getReuseSyncDeactivationNjRlDlw())) {
                stringValue = "ReuseSyncDeactivation";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6631getReuseDeactivationViaHostNjRlDlw())) {
                stringValue = "ReuseDeactivationViaHost";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6642getTookFromPrecomposeMapNjRlDlw())) {
                stringValue = "TookFromPrecomposeMap";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6638getSubcomposeNjRlDlw())) {
                stringValue = "Subcompose";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6640getSubcomposeNewNjRlDlw())) {
                stringValue = "SubcomposeNew";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6641getSubcomposePausableNjRlDlw())) {
                stringValue = "SubcomposePausable";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6639getSubcomposeForceReuseNjRlDlw())) {
                stringValue = "SubcomposeForceReuse";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6627getDeactivateOutOfFrameNjRlDlw())) {
                stringValue = "DeactivateOutOfFrame";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6628getDeactivateOutOfFrameCancelledNjRlDlw())) {
                stringValue = "DeactivateOutOfFrameCancelled";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6636getSlotToReusedFromOnDeactivateNjRlDlw())) {
                stringValue = "SlotToReusedFromOnDeactivate";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6637getSlotToReusedFromOnReuseNjRlDlw())) {
                stringValue = "SlotToReusedFromOnReuse";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6635getReusedNjRlDlw())) {
                stringValue = "Reused";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6630getResumePausedNjRlDlw())) {
                stringValue = "ResumePaused";
            } else if (SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6629getPausePausedNjRlDlw())) {
                stringValue = "PausePaused";
            } else {
                stringValue = SLOperation.m6621equalsimpl0(iM6619constructorimpl, SLOperation.INSTANCE.m6625getApplyPausedNjRlDlw()) ? "ApplyPaused" : "Unexpected " + operation;
            }
            $this$operationsList_u24lambda_u240.add(currentOperation + ": " + stringValue);
        }
        return CollectionsKt.build($this$operationsList_u24lambda_u240);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return StringsKt.trimMargin$default("\n            |slotid=" + this.slotId + ". Last operations:\n            |" + CollectionsKt.joinToString$default(operationsList(), "\n", null, null, 0, null, null, 62, null) + "\n            ", null, 1, null);
    }
}
