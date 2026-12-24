package org.example.kejarn4.service;

import org.example.kejarn4.content.LessonContent;
import org.example.kejarn4.content.LessonRegistry;
import org.example.kejarn4.model.Question;

import java.util.List;

public class QuestionService {

    public List<Question> getQuestions(int lessonNumber) {
        return LessonRegistry.find(lessonNumber).map(LessonContent::questions).orElse(List.of());
    }
}