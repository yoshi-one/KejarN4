package org.example.kejarn4.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Lesson;
import org.example.kejarn4.model.Sentence;
import org.example.kejarn4.service.LessonContentService;
import org.example.kejarn4.service.LessonService;
import org.example.kejarn4.service.ProgressService;
import org.example.kejarn4.service.QuestionService;
import org.example.kejarn4.service.QuizService;
import org.example.kejarn4.service.Romaji;

import java.util.List;

public class MaterialController {

    @FXML private ListView<Lesson> lessonList;
    @FXML private VBox detailPane;
    @FXML private ScrollPane detailScroll;
    @FXML private VBox detailBox;

    private final LessonService lessonService = new LessonService();
    private final LessonContentService contentService = new LessonContentService();
    private final QuestionService questionService = new QuestionService();
    private final QuizService quizService = new QuizService();

    @FXML
    private void initialize() {
        lessonList.setCellFactory(view -> new ListCell<>() {
            @Override
            protected void updateItem(Lesson lesson, boolean empty) {
                super.updateItem(lesson, empty);
                if (empty || lesson == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }
                setText(lesson + "\n" + ProgressService.getStatus(lesson.number()));
                ProgressBar bar = new ProgressBar(ProgressService.getBest(lesson.number()) / 100.0);
                bar.setPrefWidth(220);
                setGraphic(bar);
                setContentDisplay(ContentDisplay.BOTTOM);
            }
        });

        lessonList.getItems().setAll(lessonService.getLessons());
        lessonList.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldLesson, lesson) -> {
                    if (lesson != null) {
                        showDetail(lesson);
                    }
                });
        showList();
    }

    @FXML
    private void handleBack() {
        lessonList.getSelectionModel().clearSelection();
        showList();
    }

    private void showList() {
        lessonList.refresh();
        lessonList.setVisible(true);
        detailPane.setVisible(false);
    }

    private void showDetail(Lesson lesson) {
        detailBox.getChildren().clear();
        addLabel(detailBox, "Bab " + lesson.number() + " · " + lesson.topic(), "detail-title");

        List<GrammarPoint> points = contentService.getGrammarPoints(lesson.number());

        if (points.isEmpty()) {
            addLabel(detailBox, "Materi bab ini belum tersedia.", "page-text");
        } else {
            addLabel(detailBox, "Kosakata", "detail-title");
            addSentences(addCard(), contentService.getVocabulary(lesson.number()));

            addLabel(detailBox, "Tata Bahasa", "detail-title");
            for (GrammarPoint point : points) {
                VBox card = addCard();
                addLabel(card, Romaji.annotate(point.pattern()), "grammar-pattern");
                addLabel(card, Romaji.annotate(point.explanation()), "page-text");
                addSentences(card, point.examples());
            }

            addLabel(detailBox, "Percakapan", "detail-title");
            addSentences(addCard(), contentService.getConversation(lesson.number()));

            detailBox.getChildren().add(
                    new QuizSection(lesson.number(), quizService.getQuiz(lesson.number())));
            detailBox.getChildren().add(
                    new QuestionSection(questionService.getQuestions(lesson.number())));
        }

        detailScroll.setVvalue(0);
        lessonList.setVisible(false);
        detailPane.setVisible(true);
    }

    private VBox addCard() {
        VBox card = new VBox(6);
        card.getStyleClass().add("grammar-card");
        detailBox.getChildren().add(card);
        return card;
    }

    private void addSentences(VBox box, List<Sentence> sentences) {
        for (Sentence sentence : sentences) {
            addLabel(box, sentence.japanese(), "grammar-example");
            addLabel(box, Romaji.convert(sentence.japanese()), "romaji");
            addLabel(box, Romaji.annotate(sentence.meaning()), "grammar-meaning");
        }
    }

    private void addLabel(VBox box, String text, String styleClass) {
        Label label = new Label(text);
        label.setWrapText(true);
        label.getStyleClass().add(styleClass);
        box.getChildren().add(label);
    }
}