package com.modulelink.gemini.client;

import com.modulelink.gemini.dto.GeminiRequest;
import com.modulelink.gemini.dto.GeminiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class GeminiClient {

    private final WebClient geminiWebClient;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.model}")
    private String model;

    @Value("${gemini.api.timeout.read}")
    private int readTimeout;

    // Day 1-2: 텍스트 프롬프트
    public GeminiResponse sendText(String prompt) {
        log.debug("Gemini 텍스트 요청: {}", prompt);

        GeminiRequest request = GeminiRequest.builder()
                .contents(List.of(
                        GeminiRequest.Content.builder()
                                .parts(List.of(
                                        GeminiRequest.Part.builder()
                                                .text(prompt)
                                                .build()
                                ))
                                .build()
                ))
                .build();

        return call(request);
    }

    // Day 3-4: PDF 멀티모달
    public GeminiResponse sendPdfWithPrompt(String base64Pdf, String prompt) {
        log.debug("Gemini PDF 요청, 프롬프트: {}", prompt);

        GeminiRequest request = GeminiRequest.builder()
                .contents(List.of(
                        GeminiRequest.Content.builder()
                                .parts(List.of(
                                        GeminiRequest.Part.builder()
                                                .inlineData(GeminiRequest.InlineData.builder()
                                                        .mimeType("application/pdf")
                                                        .data(base64Pdf)
                                                        .build())
                                                .build(),
                                        GeminiRequest.Part.builder()
                                                .text(prompt)
                                                .build()
                                ))
                                .build()
                ))
                .build();

        return call(request);
    }

    private GeminiResponse call(GeminiRequest request) {
        String url = "/v1beta/models/{model}:generateContent?key={key}";

        return geminiWebClient.post()
                .uri(url, model, apiKey)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GeminiResponse.class)
                .timeout(Duration.ofSeconds(readTimeout))
                .doOnError(e -> log.error("Gemini API 호출 실패: {}", e.getMessage()))
                .block();
    }
}
