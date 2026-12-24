package org.example.kejarn4.model;

import org.example.kejarn4.service.Romaji;

public record Lesson(int number, String topic, String patterns) {

    @Override
    public String toString() {
        return "Bab " + number + " · " + topic + "\n" + Romaji.annotate(patterns);
    }
}