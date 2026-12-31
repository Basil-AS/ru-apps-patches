package app.avito.sellerfilter;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Pure-Java parser for seller review counts formatted by Avito UI models.
 * Deliberately free of Android SDK dependencies so it can be exercised directly
 * in the JVM regression test suite.
 */
public final class ReviewCountParser {

    private static final Pattern PARENTHESISED_COUNT =
            Pattern.compile("\\(([\\d\\s\\u00a0\\u202f]+)\\)");
    private static final Pattern THOUSANDS_COUNT =
            Pattern.compile("(\\d+(?:[.,]\\d+)?)\\s*тыс\\.?(?![\\p{L}\\p{N}])",
                    Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    private static final Pattern REVIEWS_WORD_COUNT =
            Pattern.compile("(\\d[\\d\\s\\u00a0\\u202f]*)\\s*отзыв(?:а|ов)?(?![\\p{L}\\p{N}])",
                    Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    private static final Pattern PLAIN_INTEGER =
            Pattern.compile("^[\\d\\s\\u00a0\\u202f]+$");

    private ReviewCountParser() {
    }

    /**
     * Parses a seller review count while rejecting bare ratings such as {@code "4.9"}
     * or empty/negative phrases such as {@code "нет отзывов"}.
     *
     * @return non-negative review count, or {@code -1} when unrecognized.
     */
    public static int parseReviewCount(String text) {
        if (text == null) {
            return -1;
        }
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return -1;
        }
        String lower = trimmed.toLowerCase(Locale.ROOT);
        if (lower.contains("нет отзыв")) {
            return -1;
        }

        Matcher thousands = THOUSANDS_COUNT.matcher(trimmed);
        if (thousands.find()) {
            String raw = thousands.group(1).replace(',', '.');
            try {
                double value = Double.parseDouble(raw) * 1000.0;
                if (value >= 0.0 && value <= Integer.MAX_VALUE) {
                    return (int) Math.round(value);
                }
                return value > Integer.MAX_VALUE ? Integer.MAX_VALUE : -1;
            } catch (NumberFormatException ignored) {
                return -1;
            }
        }

        Matcher parenthesised = PARENTHESISED_COUNT.matcher(trimmed);
        if (parenthesised.find()) {
            return parseDigits(parenthesised.group(1));
        }

        Matcher reviewsWord = REVIEWS_WORD_COUNT.matcher(trimmed);
        if (reviewsWord.find()) {
            return parseDigits(reviewsWord.group(1));
        }

        if (PLAIN_INTEGER.matcher(trimmed).matches()) {
            return parseDigits(trimmed);
        }

        return -1;
    }

    private static int parseDigits(String text) {
        if (text == null || text.isEmpty()) {
            return -1;
        }
        long value = 0;
        boolean found = false;
        for (int i = 0; i < text.length(); i++) {
            int digit = Character.digit(text.charAt(i), 10);
            if (digit >= 0) {
                found = true;
                value = value * 10L + digit;
                if (value > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
            }
        }
        return found ? (int) value : -1;
    }
}
