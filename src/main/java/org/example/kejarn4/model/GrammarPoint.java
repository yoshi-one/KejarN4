package org.example.kejarn4.model;

import java.util.List;

public record GrammarPoint(String pattern, String explanation, List<Sentence> examples) {
}