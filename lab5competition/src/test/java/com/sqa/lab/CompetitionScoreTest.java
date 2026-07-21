package com.sqa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class CompetitionScoreTest {

    private final CompetitionScore competition = new CompetitionScore();

    // =========================
    // findMaxScore(score1, score2, score3)
    // =========================

    @ParameterizedTest
    @CsvSource({
            "100,200,300,300",
            "500,300,100,500",
            "0,0,0,0",
            "250,500,400,500",
            "400,450,500,500"
    })
    void testFindMaxScoreValid(int score1, int score2, int score3, int expected) {
        assertEquals(expected,
                competition.findMaxScore(score1, score2, score3));
    }

    @ParameterizedTest
    @CsvSource({
            "-1,200,300",
            "100,-1,300",
            "100,200,-1",
            "501,200,300",
            "100,501,300",
            "100,200,501"
    })
    void testFindMaxScoreInvalid(int score1, int score2, int score3) {
        assertThrows(IllegalArgumentException.class,
                () -> competition.findMaxScore(score1, score2, score3));
    }

    // =========================
    // findMaxScore(int[] scores)
    // =========================

    static Stream<Object[]> validArrayData() {
        return Stream.of(
                new Object[]{new int[]{100, 200, 300}, 300},
                new Object[]{new int[]{500, 300, 100}, 500},
                new Object[]{new int[]{0, 0, 0}, 0},
                new Object[]{new int[]{250, 500, 400}, 500},
                new Object[]{new int[]{400, 450, 500}, 500}
        );
    }

    @ParameterizedTest
    @MethodSource("validArrayData")
    void testFindMaxScoreArrayValid(int[] scores, int expected) {
        assertEquals(expected,
                competition.findMaxScore(scores));
    }

    static Stream<int[]> invalidArrayData() {
        return Stream.of(
                new int[]{-1, 200, 300},
                new int[]{100, -1, 300},
                new int[]{100, 200, -1},
                new int[]{501, 200, 300},
                new int[]{100, 501, 300},
                new int[]{100, 200, 501},
                new int[]{100, 200},
                new int[]{100, 200, 300, 400}
        );
    }

    @ParameterizedTest
    @MethodSource("invalidArrayData")
    void testFindMaxScoreArrayInvalid(int[] scores) {
        assertThrows(IllegalArgumentException.class,
                () -> competition.findMaxScore(scores));
    }

    static Stream<int[]> nullArrayData() {
        return Stream.of((int[]) null);
    }

    @ParameterizedTest
    @MethodSource("nullArrayData")
    void testFindMaxScoreArrayNull(int[] scores) {
        assertThrows(IllegalArgumentException.class,
                () -> competition.findMaxScore(scores));
    }

}