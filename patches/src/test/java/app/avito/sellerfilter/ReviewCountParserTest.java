package app.avito.sellerfilter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReviewCountParserTest {
    @Test
    void parsesParenthesisedRussianThousandsAndPlainCounts() {
        assertEquals(247, ReviewCountParser.parseReviewCount("(247)"));
        assertEquals(247, ReviewCountParser.parseReviewCount("4.9 (247)"));
        assertEquals(1234, ReviewCountParser.parseReviewCount("(1\u00a0234)"));
        assertEquals(1500, ReviewCountParser.parseReviewCount("4,8 · 1,5 тыс. отзывов"));
        assertEquals(1500, ReviewCountParser.parseReviewCount("1.5 тыс."));
        assertEquals(2000, ReviewCountParser.parseReviewCount("2 тыс. отзывов"));
        assertEquals(12, ReviewCountParser.parseReviewCount("12 отзывов"));
        assertEquals(1234, ReviewCountParser.parseReviewCount("1 234 отзыва"));
        assertEquals(1, ReviewCountParser.parseReviewCount("1 отзыв"));
        assertEquals(42, ReviewCountParser.parseReviewCount("42"));
    }

    @Test
    void rejectsBareRatingsAndEmptyPhrases() {
        assertEquals(-1, ReviewCountParser.parseReviewCount("нет отзывов"));
        assertEquals(-1, ReviewCountParser.parseReviewCount("4.9"));
        assertEquals(-1, ReviewCountParser.parseReviewCount("4,8"));
        assertEquals(-1, ReviewCountParser.parseReviewCount(""));
        assertEquals(-1, ReviewCountParser.parseReviewCount(null));
    }
}
