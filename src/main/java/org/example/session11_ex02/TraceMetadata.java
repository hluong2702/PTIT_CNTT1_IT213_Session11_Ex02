package org.example.session11_ex02;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public record TraceMetadata(
        String department,
        String environment,
        String userId,
        String sessionId,
        String model,
        BigDecimal estimatedCost
) {

    private static final int COST_SCALE = 8;

    public TraceMetadata {
        department = requireText(department, "department");
        environment = requireText(environment, "environment");
        userId = requireText(userId, "userId");
        sessionId = requireText(sessionId, "sessionId");
        model = requireText(model, "model");
        estimatedCost = Objects.requireNonNull(estimatedCost, "estimatedCost must not be null")
                .setScale(COST_SCALE, RoundingMode.HALF_UP);
    }

    public Map<String, Object> toMap() {
        Map<String, Object> metadata = new LinkedHashMap<>();
        metadata.put("department", department);
        metadata.put("environment", environment);
        metadata.put("userId", userId);
        metadata.put("sessionId", sessionId);
        metadata.put("model", model);
        metadata.put("estimatedCost", estimatedCost);
        return metadata;
    }

    public String toJson() {
        return "{"
                + "\"department\":\"" + escapeJson(department) + "\","
                + "\"environment\":\"" + escapeJson(environment) + "\","
                + "\"userId\":\"" + escapeJson(userId) + "\","
                + "\"sessionId\":\"" + escapeJson(sessionId) + "\","
                + "\"model\":\"" + escapeJson(model) + "\","
                + "\"estimatedCost\":" + estimatedCost.toPlainString()
                + "}";
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value.trim();
    }

    private static String escapeJson(String value) {
        StringBuilder escaped = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            switch (current) {
                case '"' -> escaped.append("\\\"");
                case '\\' -> escaped.append("\\\\");
                case '\b' -> escaped.append("\\b");
                case '\f' -> escaped.append("\\f");
                case '\n' -> escaped.append("\\n");
                case '\r' -> escaped.append("\\r");
                case '\t' -> escaped.append("\\t");
                default -> {
                    if (current < 0x20) {
                        escaped.append(String.format("\\u%04x", (int) current));
                    } else {
                        escaped.append(current);
                    }
                }
            }
        }
        return escaped.toString();
    }
}
