package org.example.kejarn4.model;

public record QuizItem(String prompt, String japanese, String correct,
                       String wrong1, String wrong2, String explanation) {
}