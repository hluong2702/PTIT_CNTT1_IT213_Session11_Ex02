package org.example.session11_ex02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class LlmCostCalculatorTest {

    @Test
    void calculateCostWithFifteenThousandInputAndTwelveHundredOutputTokens() {
        BigDecimal cost = LlmCostCalculator.calculateCost(
                15_000,
                1_200,
                LlmCostCalculator.GEMINI_2_5_FLASH
        );

        assertEquals(0, new BigDecimal("0.001485").compareTo(cost));
        assertEquals("$0.00148500", LlmCostCalculator.formatCost(cost));
    }

    @Test
    void calculateCostWithTwoHundredFiftyThousandInputAndFortyFiveThousandOutputTokens() {
        BigDecimal cost = LlmCostCalculator.calculateCost(
                250_000,
                45_000,
                LlmCostCalculator.GEMINI_2_5_FLASH
        );

        assertEquals(0, new BigDecimal("0.03225").compareTo(cost));
        assertEquals("$0.03225000", LlmCostCalculator.formatCost(cost));
    }

    @Test
    void traceMetadataCanBeConvertedToMapAndJson() {
        BigDecimal cost = LlmCostCalculator.calculateCost(
                15_000,
                1_200,
                LlmCostCalculator.GEMINI_2_5_FLASH
        );

        TraceMetadata metadata = new TraceMetadata(
                "Finance",
                "prod",
                "user-001",
                "session-abc",
                LlmCostCalculator.GEMINI_2_5_FLASH,
                cost
        );

        assertEquals("Finance", metadata.toMap().get("department"));
        assertEquals(new BigDecimal("0.00148500"), metadata.toMap().get("estimatedCost"));
        assertEquals(
                "{\"department\":\"Finance\",\"environment\":\"prod\",\"userId\":\"user-001\","
                        + "\"sessionId\":\"session-abc\",\"model\":\"gemini-2.5-flash\","
                        + "\"estimatedCost\":0.00148500}",
                metadata.toJson()
        );
    }
}
