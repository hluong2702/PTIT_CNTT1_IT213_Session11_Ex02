package org.example.session11_ex02;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Locale;

public final class LlmCostCalculator {

    public static final String GEMINI_2_5_FLASH = "gemini-2.5-flash";

    private static final BigDecimal ONE_MILLION = new BigDecimal("1000000");
    private static final BigDecimal INPUT_TOKEN_PRICE_PER_MILLION = new BigDecimal("0.075");
    private static final BigDecimal OUTPUT_TOKEN_PRICE_PER_MILLION = new BigDecimal("0.300");
    private static final int CALCULATION_SCALE = 12;
    private static final int DISPLAY_SCALE = 8;
    private static final MathContext MONEY_CONTEXT = new MathContext(34, RoundingMode.HALF_UP);

    private LlmCostCalculator() {
    }

    public static BigDecimal calculateCost(long inputTokens, long outputTokens, String model) {
        if (inputTokens < 0 || outputTokens < 0) {
            throw new IllegalArgumentException("Token counts must be non-negative");
        }
        validateModel(model);

        BigDecimal inputCost = BigDecimal.valueOf(inputTokens)
                .multiply(INPUT_TOKEN_PRICE_PER_MILLION, MONEY_CONTEXT)
                .divide(ONE_MILLION, CALCULATION_SCALE, RoundingMode.HALF_UP);

        BigDecimal outputCost = BigDecimal.valueOf(outputTokens)
                .multiply(OUTPUT_TOKEN_PRICE_PER_MILLION, MONEY_CONTEXT)
                .divide(ONE_MILLION, CALCULATION_SCALE, RoundingMode.HALF_UP);

        return inputCost.add(outputCost, MONEY_CONTEXT);
    }

    public static String formatCost(BigDecimal cost) {
        if (cost == null) {
            throw new IllegalArgumentException("Cost must not be null");
        }
        return "$" + cost.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP).toPlainString();
    }

    private static void validateModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model must not be blank");
        }

        String normalizedModel = model.trim().toLowerCase(Locale.ROOT);
        if (!GEMINI_2_5_FLASH.equals(normalizedModel)
                && !("google/" + GEMINI_2_5_FLASH).equals(normalizedModel)) {
            throw new IllegalArgumentException("Unsupported model: " + model);
        }
    }
}
