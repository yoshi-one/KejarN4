package org.example.kejarn4.controller;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.VBox;
import org.example.kejarn4.model.Question;
import org.example.kejarn4.service.Romaji;

import java.util.List;

public class QuestionSection extends VBox {

    private final VBox results = new VBox(6);
    private final List<Question> questions;

    public QuestionSection(List<Question> questions) {
        super(10);
        this.questions = questions;

        Label title = new Label("Tanya Jawab");
        title.getStyleClass().add("detail-title");

        TextField search = new TextField();
        search.setPromptText("Cari, misalnya: umur, san, sopan");
        search.textProperty().addListener((obs, oldText, text) -> showResults(text));

        getChildren().addAll(title, search, results);
        showResults("");
    }

    private void showResults(String keyword) {
        String key = keyword.trim().toLowerCase();
        results.getChildren().clear();

        for (Question item : questions) {
            String question = Romaji.annotate(item.question());
            String reply = Romaji.annotate(item.answer());
            String text = item.category() + " " + question + " " + reply;
            if (!text.toLowerCase().contains(key)) continue;

            Label answer = new Label(reply);
            answer.setWrapText(true);

            TitledPane pane = new TitledPane(item.category() + " · " + question, answer);
            pane.setExpanded(false);
            pane.setWrapText(true);
            results.getChildren().add(pane);
        }

        if (results.getChildren().isEmpty()) {
            results.getChildren().add(new Label("Pertanyaan tidak ditemukan."));
        }
    }
}