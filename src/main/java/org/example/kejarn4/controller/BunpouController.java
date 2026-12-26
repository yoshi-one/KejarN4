package org.example.kejarn4.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.VBox;
import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Sentence;
import org.example.kejarn4.service.LessonContentService;
import org.example.kejarn4.service.Romaji;

public class BunpouController {

    private static final String ALL = "Semua bab";

    @FXML private ComboBox<String> lessonFilter;
    @FXML private TextField searchField;
    @FXML private Label countLabel;
    @FXML private ScrollPane scroll;
    @FXML private VBox grammarBox;

    private final LessonContentService contentService = new LessonContentService();

    @FXML
    private void initialize() {
        lessonFilter.getItems().add(ALL);
        for (int lesson = 1; lesson <= 25; lesson++) {
            if (!contentService.getGrammarPoints(lesson).isEmpty()) {
                lessonFilter.getItems().add("Bab " + lesson);
            }
        }
        lessonFilter.setValue(ALL);

        lessonFilter.valueProperty().addListener((obs, oldValue, newValue) -> showPoints());
        searchField.textProperty().addListener((obs, oldText, newText) -> showPoints());
        showPoints();
    }

    /** Menampilkan pola sesuai bab dan kata pencarian. */
    private void showPoints() {
        String key = searchField.getText().trim().toLowerCase();
        String selected = lessonFilter.getValue();
        grammarBox.getChildren().clear();

        for (int lesson = 1; lesson <= 25; lesson++) {
            if (!ALL.equals(selected) && !("Bab " + lesson).equals(selected)) {
                continue;
            }
            for (GrammarPoint point : contentService.getGrammarPoints(lesson)) {
                if (matches(point, key)) {
                    grammarBox.getChildren().add(createPane(lesson, point));
                }
            }
        }

        countLabel.setText(grammarBox.getChildren().size() + " pola tata bahasa");
        scroll.setVvalue(0);
    }

    private boolean matches(GrammarPoint point, String key) {
        StringBuilder text = new StringBuilder();
        text.append(Romaji.annotate(point.pattern())).append(' ');
        text.append(Romaji.annotate(point.explanation()));
        for (Sentence example : point.examples()) {
            text.append(' ').append(example.japanese())
                    .append(' ').append(Romaji.convert(example.japanese()))
                    .append(' ').append(example.meaning());
        }
        return text.toString().toLowerCase().contains(key);
    }

    private TitledPane createPane(int lesson, GrammarPoint point) {
        VBox content = new VBox(6);
        content.getChildren().add(label(Romaji.annotate(point.explanation()), "page-text"));
        content.getChildren().add(label("CONTOH", "grammar-pattern"));
        for (Sentence example : point.examples()) {
            content.getChildren().add(label(example.japanese(), "grammar-example"));
            content.getChildren().add(label(Romaji.convert(example.japanese()), "romaji"));
            content.getChildren().add(
                    label(Romaji.annotate(example.meaning()), "grammar-meaning"));
        }

        TitledPane pane = new TitledPane(
                "Bab " + lesson + " · " + Romaji.annotate(point.pattern()), content);
        pane.setExpanded(false);
        pane.setWrapText(true);
        return pane;
    }

    private Label label(String text, String styleClass) {
        Label label = new Label(text);
        label.setWrapText(true);
        label.getStyleClass().add(styleClass);
        return label;
    }
}