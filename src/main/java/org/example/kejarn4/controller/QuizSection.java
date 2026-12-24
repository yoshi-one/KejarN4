package org.example.kejarn4.controller;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import org.example.kejarn4.model.QuizItem;
import org.example.kejarn4.service.ProgressService;
import org.example.kejarn4.service.Romaji;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizSection extends VBox {

    private final int lesson;
    private final List<QuizItem> bank;
    private final ProgressBar bar = new ProgressBar(0);
    private final Label status = label("", "grammar-meaning");
    private final VBox body = new VBox(8);
    private List<QuizItem> items;
    private int index;
    private int score;

    public QuizSection(int lesson, List<QuizItem> bank) {
        super(10);
        this.lesson = lesson;
        this.bank = bank;
        bar.setMaxWidth(Double.MAX_VALUE);
        body.getStyleClass().add("grammar-card");
        getChildren().addAll(label("Latihan Soal", "detail-title"), status, bar, body);

        status.setText(ProgressService.getStatus(lesson));
        // Soal baru diambil setelah tombol diklik, agar tidak terbuang
        Button start = new Button("Mulai Latihan");
        start.setOnAction(e -> startRound());
        body.getChildren().addAll(label("Satu putaran 15 soal. Lulus jika skor minimal "
                + ProgressService.PASS_SCORE + "%.", "page-text"), start);
    }

    private void startRound() {
        items = ProgressService.nextRound(lesson, bank);
        index = 0;
        score = 0;
        showQuestion();
    }

    private void showQuestion() {
        bar.setProgress((double) index / items.size());
        body.getChildren().clear();

        if (index == items.size()) {
            showResult();
            return;
        }

        QuizItem item = items.get(index);
        body.getChildren().addAll(
                label("Soal " + (index + 1) + " dari " + items.size(), "grammar-meaning"),
                label(Romaji.annotate(item.prompt()), "page-text"));
        if (!item.japanese().isEmpty()) {
            body.getChildren().addAll(
                    label(item.japanese(), "grammar-example"),
                    label(Romaji.convert(item.japanese()), "romaji"));
        }

        List<String> options = new ArrayList<>(
                List.of(item.correct(), item.wrong1(), item.wrong2()));
        Collections.shuffle(options);

        VBox choices = new VBox(6);
        Label feedback = label("", "page-text");
        Button next = new Button("Lanjut →");
        next.setVisible(false);
        next.setOnAction(e -> {
            index++;
            showQuestion();
        });

        for (String option : options) {
            Button button = new Button(Romaji.annotate(option));
            button.setMaxWidth(Double.MAX_VALUE);
            button.setWrapText(true);
            button.getStyleClass().add("quiz-option");
            button.setOnAction(e -> {
                boolean right = option.equals(item.correct());
                if (right) {
                    score++;
                }
                String result = right ? "✓ Benar. "
                        : "✗ Kurang tepat. Jawaban: " + Romaji.annotate(item.correct()) + ". ";
                feedback.setText(result + Romaji.annotate(item.explanation()));
                choices.setDisable(true);
                next.setVisible(true);
                bar.setProgress((double) (index + 1) / items.size());
            });
            choices.getChildren().add(button);
        }
        body.getChildren().addAll(choices, feedback, next);
    }

    private void showResult() {
        int percent = score * 100 / items.size();
        ProgressService.save(lesson, percent);
        status.setText(ProgressService.getStatus(lesson));

        String result = percent >= ProgressService.PASS_SCORE ? "Lulus!" : "Belum lulus.";
        Button again = new Button("Latihan Lagi (soal berikutnya)");
        again.setOnAction(e -> startRound());
        body.getChildren().addAll(
                label(result + " Benar " + score + " dari " + items.size()
                        + " (" + percent + "%)", "grammar-pattern"),
                again);
    }

    private static Label label(String text, String styleClass) {
        Label label = new Label(text);
        label.setWrapText(true);
        label.getStyleClass().add(styleClass);
        return label;
    }
}