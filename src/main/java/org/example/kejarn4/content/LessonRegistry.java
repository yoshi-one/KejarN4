package org.example.kejarn4.content;

import java.util.Map;
import java.util.Optional;

/** Daftar bab yang materinya sudah tersedia. */
public final class LessonRegistry {
    private static final Map<Integer, LessonContent> LESSONS = Map.of(
            1, new Lesson01(),
            2, new Lesson02(),
            3, new Lesson03(),
            4, new Lesson04(),
            5, new Lesson05(),
            6, new Lesson06()
    );

    private LessonRegistry() {
    }

    public static Optional<LessonContent> find(int lessonNumber) {
        return Optional.ofNullable(LESSONS.get(lessonNumber));
    }
}