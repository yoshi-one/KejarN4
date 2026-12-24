package org.example.kejarn4.controller;

import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;
import org.example.kejarn4.model.Sentence;
import org.example.kejarn4.service.FlashcardService;
import org.example.kejarn4.service.LessonContentService;
import org.example.kejarn4.service.Romaji;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class FlashcardController {

    @FXML private ComboBox<String> lessonChoice;
    @FXML private CheckBox reverseCheck;
    @FXML private CheckBox hideRomajiCheck;
    @FXML private ProgressBar progressBar;
    @FXML private Label progressLabel;
    @FXML private Button card;
    @FXML private Button knownButton;
    @FXML private Button againButton;

    private final LessonContentService contentService = new LessonContentService();
    private final FlashcardService flashcardService = new FlashcardService();
    private final List<Sentence> deck = new ArrayList<>();
    private int total;
    private boolean flipped;
    private boolean animating;

    @FXML
    private void initialize() {
        for (int lesson = 1; lesson <= 25; lesson++) {
            if (!contentService.getVocabulary(lesson).isEmpty()) {
                lessonChoice.getItems().add("Bab " + lesson);
            }
        }
        lessonChoice.valueProperty().addListener((obs, oldValue, newValue) -> loadDeck());
        lessonChoice.getSelectionModel().selectFirst();
    }

    private int selectedLesson() {
        return Integer.parseInt(lessonChoice.getValue().replace("Bab ", ""));
    }

    /** Mengambil kartu yang belum dihafal. */
    private void loadDeck() {
        List<Sentence> words = contentService.getVocabulary(selectedLesson());
        Set<String> known = flashcardService.getKnown(selectedLesson());
        total = words.size();
        deck.clear();
        for (Sentence word : words) {
            if (!known.contains(word.japanese())) {
                deck.add(word);
            }
        }
        Collections.shuffle(deck);
        showCard();
    }

    @FXML
    private void handleFlip() {
        if (deck.isEmpty() || animating) return;
        animating = true;

        // Kartu menyempit, isinya diganti, lalu melebar lagi
        ScaleTransition close = new ScaleTransition(Duration.millis(150), card);
        close.setToX(0);
        close.setOnFinished(event -> {
            flipped = !flipped;
            updateCardText();
            ScaleTransition open = new ScaleTransition(Duration.millis(150), card);
            open.setToX(1);
            open.setOnFinished(done -> animating = false);
            open.play();
        });
        close.play();
    }

    @FXML
    private void handleKnown() {
        if (deck.isEmpty() || animating) return;
        flashcardService.markKnown(selectedLesson(), deck.remove(0).japanese());
        showCard();
    }

    @FXML
    private void handleAgain() {
        if (deck.isEmpty() || animating) return;
        deck.add(deck.remove(0));
        showCard();
    }

    @FXML
    private void handleReset() {
        if (animating) return;
        flashcardService.reset(selectedLesson());
        loadDeck();
    }

    @FXML
    private void handleOption() {
        if (!animating) showCard();
    }

    private void showCard() {
        flipped = false;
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
        String japanese = word.japanese();
        if (!hideRomajiCheck.isSelected()) {
            japanese += "\n" + Romaji.convert(word.japanese());
        }
        // Mode terbalik menukar sisi depan dan belakang
        boolean showMeaning = flipped != reverseCheck.isSelected();
        card.setText(showMeaning ? word.meaning() : japanese);
    }
}