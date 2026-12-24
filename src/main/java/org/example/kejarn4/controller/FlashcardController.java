package org.example.kejarn4.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import org.example.kejarn4.model.Sentence;
import org.example.kejarn4.service.LessonContentService;
import org.example.kejarn4.service.Romaji;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FlashcardController {

    @FXML private ComboBox<String> lessonChoice;
    @FXML private ProgressBar progressBar;
    @FXML private Label progressLabel;
    @FXML private Button card;
    @FXML private Button knownButton;
    @FXML private Button againButton;

    private final LessonContentService contentService = new LessonContentService();
    private final List<Sentence> deck = new ArrayList<>();
    private int total;
    private boolean showMeaning;

    @FXML
    private void initialize() {
        for (int lesson = 1; lesson <= 25; lesson++) {
            if (!contentService.getVocabulary(lesson).isEmpty()) {
                lessonChoice.getItems().add("Bab " + lesson);
            }
        }
        lessonChoice.valueProperty().addListener((obs, oldValue, newValue) -> handleRestart());
        lessonChoice.getSelectionModel().selectFirst();
    }

    @FXML
    private void handleRestart() {
        int lesson = Integer.parseInt(lessonChoice.getValue().replace("Bab ", ""));
        deck.clear();
        deck.addAll(contentService.getVocabulary(lesson));
        Collections.shuffle(deck);
        total = deck.size();
        showCard();
    }

    @FXML
    private void handleFlip() {
        if (deck.isEmpty()) return;
        showMeaning = !showMeaning;
        updateCardText();
    }

    @FXML
    private void handleKnown() {
        deck.remove(0);
        showCard();
    }

    @FXML
    private void handleAgain() {
        deck.add(deck.remove(0));
        showCard();
    }

    private void showCard() {
        showMeaning = false;
        int known = total - deck.size();
        progressBar.setProgress(total == 0 ? 0 : (double) known / total);
        progressLabel.setText("Sudah hafal " + known + " dari " + total);
        knownButton.setDisable(deck.isEmpty());
        againButton.setDisable(deck.isEmpty());
        updateCardText();
    }

    private void updateCardText() {
        if (deck.isEmpty()) {
            card.setText("Selesai! Semua kartu sudah hafal.");
            return;
        }
        Sentence word = deck.get(0);
        card.setText(showMeaning
                ? word.meaning()
                : word.japanese() + "\n" + Romaji.convert(word.japanese()));
    }
}