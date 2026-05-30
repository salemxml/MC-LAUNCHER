package com.salemxml.mclauncher.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.salemxml.mclauncher.managers.GameManager;

public class MainWindow {
    private Stage stage;
    private GameManager gameManager;

    public MainWindow() {
        this.gameManager = new GameManager();
    }

    public void show(Stage stage) {
        this.stage = stage;
        stage.setTitle("MC-Launcher");
        stage.setWidth(900);
        stage.setHeight(600);
        stage.setMinWidth(800);
        stage.setMinHeight(500);

        BorderPane root = createLayout();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    private BorderPane createLayout() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 12;");

        // Top - Header
        root.setTop(createHeader());

        // Center - Main Content
        root.setCenter(createMainContent());

        // Bottom - Footer
        root.setBottom(createFooter());

        return root;
    }

    private VBox createHeader() {
        VBox header = new VBox();
        header.setStyle("-fx-background-color: #1e1e1e; -fx-text-fill: white; -fx-padding: 15;");
        
        Label title = new Label("MC-Launcher");
        title.setStyle("-fx-font-size: 24; -fx-font-weight: bold; -fx-text-fill: #00ff00;");
        
        Label subtitle = new Label("إصدار 1.0.0");
        subtitle.setStyle("-fx-text-fill: #999999; -fx-font-size: 11;");
        
        header.getChildren().addAll(title, subtitle);
        return header;
    }

    private VBox createMainContent() {
        VBox content = new VBox(15);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: #2d2d2d;");

        // Accounts Section
        VBox accountsSection = createAccountsSection();
        
        // Versions Section
        VBox versionsSection = createVersionsSection();
        
        // Settings Section
        VBox settingsSection = createSettingsSection();

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(new VBox(10, accountsSection, versionsSection, settingsSection));
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #2d2d2d; -fx-control-inner-background: #2d2d2d;");

        content.getChildren().add(scrollPane);
        return content;
    }

    private VBox createAccountsSection() {
        VBox section = new VBox(10);
        section.setStyle("-fx-border-color: #404040; -fx-border-radius: 5; -fx-padding: 15; -fx-background-color: #1e1e1e;");

        Label title = new Label("👤 حسابات اللاعب");
        title.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-text-fill: #00ff00;");

        ComboBox<String> accountCombo = new ComboBox<>();
        accountCombo.getItems().addAll("أضف حساب جديد", "حساب 1", "حساب 2");
        accountCombo.setValue("أضف حساب جديد");
        accountCombo.setStyle("-fx-font-size: 12;");

        Button addAccountBtn = new Button("➕ إضافة حساب");
        addAccountBtn.setStyle("-fx-font-size: 12; -fx-padding: 8;");
        addAccountBtn.setOnAction(e -> addNewAccount());

        HBox hbox = new HBox(10, accountCombo, addAccountBtn);
        hbox.setPrefWidth(Double.MAX_VALUE);

        section.getChildren().addAll(title, hbox);
        return section;
    }

    private VBox createVersionsSection() {
        VBox section = new VBox(10);
        section.setStyle("-fx-border-color: #404040; -fx-border-radius: 5; -fx-padding: 15; -fx-background-color: #1e1e1e;");

        Label title = new Label("📦 الإصدارات");
        title.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-text-fill: #00ff00;");

        ComboBox<String> versionCombo = new ComboBox<>();
        versionCombo.getItems().addAll("1.20.1", "1.19.2", "1.18.2", "1.17.1");
        versionCombo.setValue("1.20.1");
        versionCombo.setStyle("-fx-font-size: 12;");

        Button downloadBtn = new Button("⬇️ تحميل الإصدار");
        downloadBtn.setStyle("-fx-font-size: 12; -fx-padding: 8;");
        downloadBtn.setOnAction(e -> downloadVersion(versionCombo.getValue()));

        HBox hbox = new HBox(10, versionCombo, downloadBtn);
        hbox.setPrefWidth(Double.MAX_VALUE);

        section.getChildren().addAll(title, hbox);
        return section;
    }

    private VBox createSettingsSection() {
        VBox section = new VBox(10);
        section.setStyle("-fx-border-color: #404040; -fx-border-radius: 5; -fx-padding: 15; -fx-background-color: #1e1e1e;");

        Label title = new Label("⚙️ الإعدادات");
        title.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-text-fill: #00ff00;");

        CheckBox modCheckbox = new CheckBox("تفعيل المودات");
        modCheckbox.setStyle("-fx-font-size: 12; -fx-text-fill: white;");

        Slider ramSlider = new Slider(512, 16384, 2048);
        ramSlider.setShowTickLabels(true);
        ramSlider.setShowTickMarks(true);
        ramSlider.setMajorTickUnit(2048);

        HBox ramBox = new HBox(10);
        Label ramLabel = new Label("ذاكرة RAM:");
        ramLabel.setStyle("-fx-text-fill: white;");
        Label ramValue = new Label("2048 MB");
        ramValue.setStyle("-fx-text-fill: #00ff00;");
        ramSlider.valueProperty().addListener((obs, old, newVal) -> 
            ramValue.setText(String.format("%.0f MB", newVal.doubleValue())));
        ramBox.getChildren().addAll(ramLabel, ramSlider, ramValue);
        ramBox.setPrefWidth(Double.MAX_VALUE);

        section.getChildren().addAll(title, modCheckbox, ramBox);
        return section;
    }

    private HBox createFooter() {
        HBox footer = new HBox(10);
        footer.setPadding(new Insets(15));
        footer.setStyle("-fx-background-color: #1e1e1e; -fx-border-color: #404040; -fx-border-width: 1 0 0 0;");

        Button playBtn = new Button("▶️ لعب");
        playBtn.setStyle("-fx-font-size: 14; -fx-padding: 10 30; -fx-background-color: #00ff00; -fx-text-fill: black; -fx-font-weight: bold;");
        playBtn.setPrefWidth(150);
        playBtn.setOnAction(e -> launchGame());

        Button settingsBtn = new Button("⚙️ إعدادات");
        settingsBtn.setStyle("-fx-font-size: 12; -fx-padding: 10;");
        settingsBtn.setOnAction(e -> openSettings());

        Label status = new Label("جاهز للعب ✓");
        status.setStyle("-fx-text-fill: #00ff00; -fx-font-size: 12;");

        footer.getChildren().addAll(playBtn, settingsBtn, new Separator());
        footer.getChildren().add(status);

        return footer;
    }

    private void addNewAccount() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("إضافة حساب");
        alert.setHeaderText("إضافة حساب Minecraft جديد");
        alert.setContentText("سيتم فتح متصفح للمصادقة...");
        alert.showAndWait();
    }

    private void downloadVersion(String version) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("تحميل الإصدار");
        alert.setHeaderText("جاري تحميل الإصدار: " + version);
        alert.setContentText("يرجى الانتظار...");
        alert.showAndWait();
    }

    private void launchGame() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("تشغيل اللعبة");
        alert.setHeaderText("جاري تشغيل Minecraft...");
        alert.setContentText("اللعبة تبدأ الآن!");
        alert.showAndWait();
    }

    private void openSettings() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("الإعدادات");
        alert.setHeaderText("نافذة الإعدادات المتقدمة");
        alert.setContentText("قيد التطوير...");
        alert.showAndWait();
    }
}
