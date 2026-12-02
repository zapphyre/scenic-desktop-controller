package org.remote.desktop.ui.scene;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class TrayExample extends Application {

    private Stage overlayStage;
    private TrayIcon trayIcon;

    @Override
    public void start(Stage stage) throws Exception {
        overlayStage = stage;
        overlayStage.setTitle("Overlay");
        overlayStage.setAlwaysOnTop(true);
        overlayStage.setResizable(false);
        overlayStage.setIconified(false);

        setupSystemTray();
    }

    private void setupSystemTray() throws IOException, AWTException {
        if (!SystemTray.isSupported()) {
            System.out.println("System tray not supported.");
            return;
        }

        // Load image safely
        BufferedImage image;
        try {
            image = ImageIO.read(getClass().getResource("/icon.png"));
        } catch (Exception e) {
            // fallback: small placeholder image
            image = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = image.createGraphics();
            g.setColor(Color.GREEN);
            g.fillOval(0, 0, 16, 16);
            g.dispose();
        }

        PopupMenu menu = new PopupMenu();

        MenuItem showItem = new MenuItem("Show overlay");
        showItem.addActionListener(e ->
                Platform.runLater(() -> overlayStage.show()));

        MenuItem hideItem = new MenuItem("Hide overlay");
        hideItem.addActionListener(e ->
                Platform.runLater(() -> overlayStage.hide()));

        MenuItem exitItem = new MenuItem("Exit");
        exitItem.addActionListener(e -> {
            SystemTray.getSystemTray().remove(trayIcon);
            Platform.exit();
        });

        menu.add(showItem);
        menu.add(hideItem);
        menu.addSeparator();
        menu.add(exitItem);

        // ✅ Create and configure TrayIcon
        trayIcon = new TrayIcon(image, "Overlay Control", menu);
        trayIcon.setImageAutoSize(true);

        SystemTray.getSystemTray().add(trayIcon);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
