package org.example.kejarn4.service;

import org.example.kejarn4.content.LessonContent;
import org.example.kejarn4.content.LessonRegistry;
import org.example.kejarn4.model.QuizItem;

import java.util.List;

public class QuizService {

    public List<QuizItem> getQuiz(int lessonNumber) {
        return LessonRegistry.find(lessonNumber).map(LessonContent::quiz).orElse(List.of());
    }
}