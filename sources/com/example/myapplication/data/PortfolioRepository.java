package com.example.myapplication.data;

import androidx.autofill.HintConstants;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: PortfolioData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0019¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0019¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0019¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001c¨\u0006*"}, d2 = {"Lcom/example/myapplication/data/PortfolioRepository;", "", "<init>", "()V", HintConstants.AUTOFILL_HINT_NAME, "", "getName", "()Ljava/lang/String;", "role", "getRole", "bio", "getBio", NotificationCompat.CATEGORY_EMAIL, "getEmail", HintConstants.AUTOFILL_HINT_PHONE, "getPhone", "location", "getLocation", "githubProfile", "getGithubProfile", "whatsappUrl", "getWhatsappUrl", "cvUrl", "getCvUrl", "educationList", "", "Lcom/example/myapplication/data/EducationItem;", "getEducationList", "()Ljava/util/List;", "technicalSkills", "getTechnicalSkills", "interests", "getInterests", "projects", "Lcom/example/myapplication/data/Project;", "getProjects", "designProjects", "Lcom/example/myapplication/data/DesignProject;", "getDesignProjects", "animatedConcepts", "Lcom/example/myapplication/data/AnimatedConcept;", "getAnimatedConcepts", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class PortfolioRepository {
    public static final PortfolioRepository INSTANCE = new PortfolioRepository();
    private static final String name = "Richard Mkandawire";
    private static final String role = "Computer Science Student & Developer";
    private static final String bio = "Computer Science student focused on building practical software, creating thoughtful digital experiences, and bringing ideas to life through design.";
    private static final String email = "richardntchindimkandawire@gmail.com";
    private static final String phone = "+265 993 840 839";
    private static final String location = "Domasi, Zomba, Malawi";
    private static final String githubProfile = "https://github.com/richardmkandawire";
    private static final String whatsappUrl = "https://wa.me/265993840839";
    private static final String cvUrl = "https://richardmkandawire.github.io/personal-portfolio/cv.html";
    private static final List<EducationItem> educationList = CollectionsKt.listOf((Object[]) new EducationItem[]{new EducationItem("DMI St. John The Baptist University", "Computer Science", "Bachelor's Degree (In Progress)", "2024 - Present"), new EducationItem("Vakusi Model High School", "General Studies", "MSCE", "2 Years"), new EducationItem("Domasi Demonstration Secondary School", "General Studies", "MSCE", "4 Years")});
    private static final List<String> technicalSkills = CollectionsKt.listOf((Object[]) new String[]{"Python programming", "HTML and CSS", "JavaScript", "Database management", "Tkinter GUI development", "Git and GitHub", "Adobe Photoshop and brand design"});
    private static final List<String> interests = CollectionsKt.listOf((Object[]) new String[]{"Learning new technology tools", "Building practical software projects", "Graphic design and branding", "Agriculture and land-focused technology (Nthaka Pulse)", "Creative problem solving"});
    private static final List<Project> projects = CollectionsKt.listOf((Object[]) new Project[]{new Project(1, "Secure Digital Communication Platform", "A secure communication and document-sharing system designed for authorized personnel in public institutions.", CollectionsKt.listOf((Object[]) new String[]{"React", "Python", "Django", "MySQL"}), "https://github.com/richardmkandawire/Secure-Digital-Communication-Platform-Frontend"), new Project(2, "GUI Email Sender Application", "A desktop application that simplifies the process of composing and sending emails through an intuitive interface.", CollectionsKt.listOf((Object[]) new String[]{"Python", "Tkinter", "SMTP"}), "https://github.com/richardmkandawire/GUI-Email-Sender-Application"), new Project(3, "Inventory Control System", "A system used to manage stock levels, track inventory, and generate reports efficiently.", CollectionsKt.listOf((Object[]) new String[]{"Python", "Database", "Reports"}), "https://github.com/richardmkandawire/Inventory-Control-System"), new Project(4, "Student Management System", "A record management platform for handling student and academic information efficiently.", CollectionsKt.listOf((Object[]) new String[]{"Web", "Database", "Management"}), "https://github.com/DMI-BSC-15/student-management-system"), new Project(5, "Dream Gadgets Store", "A full-stack e-commerce platform for discovering, comparing and purchasing gadgets, with carts, wishlists, and order management.", CollectionsKt.listOf((Object[]) new String[]{"React", "Vite", "Python", "Django"}), "https://github.com/richardmkandawire/Dream-Gadgets-Store")});
    private static final List<DesignProject> designProjects = CollectionsKt.listOf((Object[]) new DesignProject[]{new DesignProject("Logo", "Brand Mark", "logo"), new DesignProject("Colour Palette", "Brand Colour System", "colour_palette"), new DesignProject("Business Card", "Stationery", "business_card"), new DesignProject("Billboard", "Outdoor Mock-up", "billboard"), new DesignProject("T-Shirt", "Apparel Design", "t_shirt")});
    private static final List<AnimatedConcept> animatedConcepts = CollectionsKt.listOf((Object[]) new AnimatedConcept[]{new AnimatedConcept("Typing Effect", "Dynamic typewriter header animation rendering introductory statements character by character.", "Text Typing"), new AnimatedConcept("Hover Card Elevation", "Smooth card scaling and shadow elevation responding to cursor hover and touch gestures.", "Elevation & Glow"), new AnimatedConcept("Animated Skill Bars", "Progressive fill bars representing proficiency levels across software development and design domains.", "Progressive Fill")});
    public static final int $stable = 8;

    private PortfolioRepository() {
    }

    public final String getName() {
        return name;
    }

    public final String getRole() {
        return role;
    }

    public final String getBio() {
        return bio;
    }

    public final String getEmail() {
        return email;
    }

    public final String getPhone() {
        return phone;
    }

    public final String getLocation() {
        return location;
    }

    public final String getGithubProfile() {
        return githubProfile;
    }

    public final String getWhatsappUrl() {
        return whatsappUrl;
    }

    public final String getCvUrl() {
        return cvUrl;
    }

    public final List<EducationItem> getEducationList() {
        return educationList;
    }

    public final List<String> getTechnicalSkills() {
        return technicalSkills;
    }

    public final List<String> getInterests() {
        return interests;
    }

    public final List<Project> getProjects() {
        return projects;
    }

    public final List<DesignProject> getDesignProjects() {
        return designProjects;
    }

    public final List<AnimatedConcept> getAnimatedConcepts() {
        return animatedConcepts;
    }
}
