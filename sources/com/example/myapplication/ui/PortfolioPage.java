package com.example.myapplication.ui;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AnimationKt;
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.MailKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.WorkKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MainPortfolioApp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u000e\u000f\u0010\u0011\u0012\u0013B!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0001\u0006\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/example/myapplication/ui/PortfolioPage;", "", "route", "", "title", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getRoute", "()Ljava/lang/String;", "getTitle", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "Home", "About", "Projects", "Animations", "Cv", "Contact", "Lcom/example/myapplication/ui/PortfolioPage$About;", "Lcom/example/myapplication/ui/PortfolioPage$Animations;", "Lcom/example/myapplication/ui/PortfolioPage$Contact;", "Lcom/example/myapplication/ui/PortfolioPage$Cv;", "Lcom/example/myapplication/ui/PortfolioPage$Home;", "Lcom/example/myapplication/ui/PortfolioPage$Projects;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class PortfolioPage {
    public static final int $stable = 0;
    private final ImageVector icon;
    private final String route;
    private final String title;

    public /* synthetic */ PortfolioPage(String str, String str2, ImageVector imageVector, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, imageVector);
    }

    /* JADX INFO: compiled from: MainPortfolioApp.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/myapplication/ui/PortfolioPage$Home;", "Lcom/example/myapplication/ui/PortfolioPage;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Home extends PortfolioPage {
        public static final int $stable = 0;
        public static final Home INSTANCE = new Home();

        private Home() {
            super("home", "Home", HomeKt.getHome(Icons.INSTANCE.getDefault()), null);
        }
    }

    private PortfolioPage(String route, String title, ImageVector icon) {
        this.route = route;
        this.title = title;
        this.icon = icon;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getRoute() {
        return this.route;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: compiled from: MainPortfolioApp.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/myapplication/ui/PortfolioPage$About;", "Lcom/example/myapplication/ui/PortfolioPage;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class About extends PortfolioPage {
        public static final int $stable = 0;
        public static final About INSTANCE = new About();

        private About() {
            super("about", "About Me", PersonKt.getPerson(Icons.INSTANCE.getDefault()), null);
        }
    }

    /* JADX INFO: compiled from: MainPortfolioApp.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/myapplication/ui/PortfolioPage$Projects;", "Lcom/example/myapplication/ui/PortfolioPage;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Projects extends PortfolioPage {
        public static final int $stable = 0;
        public static final Projects INSTANCE = new Projects();

        private Projects() {
            super("projects", "Projects", WorkKt.getWork(Icons.INSTANCE.getDefault()), null);
        }
    }

    /* JADX INFO: compiled from: MainPortfolioApp.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/myapplication/ui/PortfolioPage$Animations;", "Lcom/example/myapplication/ui/PortfolioPage;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Animations extends PortfolioPage {
        public static final int $stable = 0;
        public static final Animations INSTANCE = new Animations();

        private Animations() {
            super("animations", "Concepts", AnimationKt.getAnimation(Icons.INSTANCE.getDefault()), null);
        }
    }

    /* JADX INFO: compiled from: MainPortfolioApp.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/myapplication/ui/PortfolioPage$Cv;", "Lcom/example/myapplication/ui/PortfolioPage;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Cv extends PortfolioPage {
        public static final int $stable = 0;
        public static final Cv INSTANCE = new Cv();

        private Cv() {
            super("cv", "CV", DescriptionKt.getDescription(Icons.INSTANCE.getDefault()), null);
        }
    }

    /* JADX INFO: compiled from: MainPortfolioApp.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/myapplication/ui/PortfolioPage$Contact;", "Lcom/example/myapplication/ui/PortfolioPage;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Contact extends PortfolioPage {
        public static final int $stable = 0;
        public static final Contact INSTANCE = new Contact();

        private Contact() {
            super("contact", "Contact", MailKt.getMail(Icons.INSTANCE.getDefault()), null);
        }
    }
}
