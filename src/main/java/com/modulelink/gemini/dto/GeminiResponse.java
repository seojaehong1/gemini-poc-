package com.modulelink.gemini.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record GeminiResponse(
        List<Candidate> candidates,
        @JsonProperty("usageMetadata") UsageMetadata usageMetadata
) {
    public record Candidate(
            Content content,
            @JsonProperty("finishReason") String finishReason
    ) {}

    public record Content(
            List<Part> parts
    ) {}

    public record Part(
            String text
    ) {}

    public record UsageMetadata(
            @JsonProperty("promptTokenCount") int promptTokenCount,
            @JsonProperty("candidatesTokenCount") int candidatesTokenCount,
            @JsonProperty("totalTokenCount") int totalTokenCount
    ) {}

    // 응답 텍스트 추출 편의 메서드
    public String extractText() {
        if (candidates == null || candidates.isEmpty()) return "";
        var parts = candidates.get(0).content().parts();
        if (parts == null || parts.isEmpty()) return "";
        return parts.get(0).text();
    }
}
