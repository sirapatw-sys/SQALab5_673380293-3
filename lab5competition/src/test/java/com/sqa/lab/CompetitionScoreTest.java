package com.sqa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;

public class CompetitionScoreTest {

    private final CompetitionScore competition = new CompetitionScore();

    // ==========================
    // TC001 - TC005 (Valid)
    // ==========================
    @ParameterizedTest
    @CsvSource({
            "100,200,300,300",
            "500,300,100,500",
            "0,0,0,0",
            "250,500,400,500",
            "400,450,500,500"
    })
    void testValidCases(int score1, int score2, int score3, int expected) {

        // findMaxScore(score1, score2, score3)
        assertEquals(expected,
                competition.findMaxScore(score1, score2, score3));

        // findMaxScore(int[] scores)
        assertEquals(expected,
                competition.findMaxScore(new int[]{score1, score2, score3}));
    }

    // ==========================
    // TC006 - TC011 (Invalid Score)
    // ==========================
    @ParameterizedTest
    @CsvSource({
            "-1,200,300",
            "100,-1,300",
            "100,200,-1",
            "501,200,300",
            "100,501,300",
            "100,200,501"
    })
    void testInvalidScoreCases(int score1, int score2, int score3) {

        // findMaxScore(score1, score2, score3)
        assertThrows(IllegalArgumentException.class,
                () -> competition.findMaxScore(score1, score2, score3));

        // findMaxScore(int[] scores)
        assertThrows(IllegalArgumentException.class,
                () -> competition.findMaxScore(new int[]{score1, score2, score3}));
    }

    // ==========================
    // TC012 (Null Array)
    // ==========================
    @Test
    void testNullArray() {
        assertThrows(IllegalArgumentException.class,
                () -> competition.findMaxScore((int[]) null));
    }

    // ==========================
    // TC013 (Array Size != 3)
    // ==========================
    @Test
    void testInvalidArraySize() {
        assertThrows(IllegalArgumentException.class,
                () -> competition.findMaxScore(new int[]{100, 200}));
    }

}