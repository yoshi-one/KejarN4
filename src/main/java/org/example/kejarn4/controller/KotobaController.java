package org.example.kejarn4.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.example.kejarn4.model.Sentence;
import org.example.kejarn4.service.LessonContentService;
import org.example.kejarn4.service.Romaji;

import java.util.ArrayList;
import java.util.List;

public class KotobaController {

    private static final String ALL = "Semua bab";

    @FXML private ComboBox<String> lessonFilter;
    @FXML private TextField searchField;
    @FXML private Label countLabel;
    @FXML private ListView<Sentence> wordList;

    private final LessonContentService contentService = new LessonContentService();

    @FXML
    private void initialize() {
        lessonFilter.getItems().add(ALL);
        for (int lesson = 1; lesson <= 25; lesson++) {
            if (!contentService.getVocabulary(lesson).isEmpty()) {
                lessonFilter.getItems().add("Bab " + lesson);
            }
        }
        lessonFilter.setValue(ALL);

        wordList.setCellFactory(view -> new ListCell<>() {
            @Override
            protected void updateItem(Sentence word, boolean empty) {
                super.updateItem(word, empty);
                setText(empty || word == null ? null
                        : word.japanese() + "\n" + Romaji.convert(word.japanese())
                          + "\n" + word.meaning());
            }
        });

        lessonFilter.valueProperty().addListener((obs, oldValue, newValue) -> showWords());
        searchField.textProperty().addListener((obs, oldText, newText) -> showWords());
        showWords();
    }

    /** Menampilkan kosakata sesuai bab dan kata pencarian. */
    private void showWords() {
        String key = searchField.getText().trim().toLowerCase();
        List<Sentence> result = new ArrayList<>();

        for (int lesson = 1; lesson <= 25; lesson++) {
            String selected = lessonFilter.getValue();
            if (!ALL.equals(selected) && !("Bab " + lesson).equals(selected)) {
                continue;
            }
            for (Sentence word : contentService.getVocabulary(lesson)) {
                String text = word.japanese() + " " + Romaji.convert(word.japanese())
                        + " " + word.meaning();
                if (text.toLowerCase().contains(key)) {
                    result.add(word);
                }
            }
        }

        wordList.getItems().setAll(result);
        countLabel.setText(result.size() + " kosakata");
    }
}