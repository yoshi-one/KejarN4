package org.example.kejarn4.service;

import org.example.kejarn4.content.LessonContent;
import org.example.kejarn4.content.LessonRegistry;
import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Sentence;

import java.util.List;

public class LessonContentService {

    public List<Sentence> getVocabulary(int lessonNumber) {
        return LessonRegistry.find(lessonNumber).map(LessonContent::vocabulary).orElse(List.of());
    }

    public List<GrammarPoint> getGrammarPoints(int lessonNumber) {
        return LessonRegistry.find(lessonNumber).map(LessonContent::grammarPoints).orElse(List.of());
    }

    public List<Sentence> getConversation(int lessonNumber) {
        return LessonRegistry.find(lessonNumber).map(LessonContent::conversation).orElse(List.of());
    }
}