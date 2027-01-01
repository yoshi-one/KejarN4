package org.example.kejarn4.controller;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Labeled;
import javafx.scene.control.MenuItem;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.MouseEvent;

public final class CopyMenu {

    private CopyMenu() {
    }

    public static void install(Scene scene) {
        ContextMenu menu = new ContextMenu();
        MenuItem copy = new MenuItem("Salin");
        menu.getItems().add(copy);
        // Menu ditutup saat pengguna mengklik tempat lain
        scene.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> menu.hide());

        scene.addEventFilter(ContextMenuEvent.CONTEXT_MENU_REQUESTED, event -> {
            menu.hide();
            Node node = event.getTarget() instanceof Node target ? target : null;

            // Cari komponen berteks yang diklik
            while (node != null && !(node instanceof Labeled)) {
                node = node.getParent();
            }
            if (!(node instanceof Labeled labeled)) {
                return;
            }
            String text = labeled.getText();
            if (text == null || text.isBlank()) {
                return;
            }

            copy.setOnAction(action -> {
                ClipboardContent content = new ClipboardContent();
                content.putString(text);
                Clipboard.getSystemClipboard().setContent(content);
            });
            menu.show(scene.getWindow(), event.getScreenX(), event.getScreenY());
            event.consume();
        });
    }
}