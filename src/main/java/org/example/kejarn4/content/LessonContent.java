package org.example.kejarn4.content;

import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Question;
import org.example.kejarn4.model.QuizItem;
import org.example.kejarn4.model.Sentence;

import java.util.List;

/** Bagian yang wajib dimiliki setiap bab. */
public interface LessonContent {
    List<Sentence> vocabulary();

    List<GrammarPoint> grammarPoints();

    List<Sentence> conversation();

    List<QuizItem> quiz();

    List<Question> questions();
}