package com.example.myapplication.data;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PortfolioData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/example/myapplication/data/EducationItem;", "", "institution", "", "programme", "qualification", "period", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstitution", "()Ljava/lang/String;", "getProgramme", "getQualification", "getPeriod", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class EducationItem {
    public static final int $stable = 0;
    private final String institution;
    private final String period;
    private final String programme;
    private final String qualification;

    public static /* synthetic */ EducationItem copy$default(EducationItem educationItem, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = educationItem.institution;
        }
        if ((i & 2) != 0) {
            str2 = educationItem.programme;
        }
        if ((i & 4) != 0) {
            str3 = educationItem.qualification;
        }
        if ((i & 8) != 0) {
            str4 = educationItem.period;
        }
        return educationItem.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInstitution() {
        return this.institution;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProgramme() {
        return this.programme;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQualification() {
        return this.qualification;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPeriod() {
        return this.period;
    }

    public final EducationItem copy(String institution, String programme, String qualification, String period) {
        Intrinsics.checkNotNullParameter(institution, "institution");
        Intrinsics.checkNotNullParameter(programme, "programme");
        Intrinsics.checkNotNullParameter(qualification, "qualification");
        Intrinsics.checkNotNullParameter(period, "period");
        return new EducationItem(institution, programme, qualification, period);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EducationItem)) {
            return false;
        }
        EducationItem educationItem = (EducationItem) other;
        return Intrinsics.areEqual(this.institution, educationItem.institution) && Intrinsics.areEqual(this.programme, educationItem.programme) && Intrinsics.areEqual(this.qualification, educationItem.qualification) && Intrinsics.areEqual(this.period, educationItem.period);
    }

    public int hashCode() {
        return (((((this.institution.hashCode() * 31) + this.programme.hashCode()) * 31) + this.qualification.hashCode()) * 31) + this.period.hashCode();
    }

    public String toString() {
        return "EducationItem(institution=" + this.institution + ", programme=" + this.programme + ", qualification=" + this.qualification + ", period=" + this.period + ")";
    }

    public EducationItem(String institution, String programme, String qualification, String period) {
        Intrinsics.checkNotNullParameter(institution, "institution");
        Intrinsics.checkNotNullParameter(programme, "programme");
        Intrinsics.checkNotNullParameter(qualification, "qualification");
        Intrinsics.checkNotNullParameter(period, "period");
        this.institution = institution;
        this.programme = programme;
        this.qualification = qualification;
        this.period = period;
    }

    public final String getInstitution() {
        return this.institution;
    }

    public final String getProgramme() {
        return this.programme;
    }

    public final String getQualification() {
        return this.qualification;
    }

    public final String getPeriod() {
        return this.period;
    }
}
