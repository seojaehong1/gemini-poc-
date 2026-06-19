package com.modulelink.gemini.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.List;

@Builder
public record GeminiRequest(
        List<Content> contents
) {
    @Builder
    public record Content(
            List<Part> parts
    ) {}

    @Builder
    public record Part(
            String text,
            @JsonProperty("inline_data") InlineData inlineData
    ) {}

    @Builder
    public record InlineData(
            @JsonProperty("mime_type") String mimeType,
            String data  // base64
    ) {}
}
