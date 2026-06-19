package com.modulelink.gemini.controller;

import com.modulelink.gemini.service.GeminiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Base64;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/gemini")
@RequiredArgsConstructor
public class GeminiController {

    private final GeminiService geminiService;

    // Day 1-2: 텍스트 테스트
    @PostMapping("/chat")
    public ResponseEntity<Map<String, String>> chat(@RequestBody Map<String, String> body) {
        String prompt = body.get("prompt");
        log.info("텍스트 요청: {}", prompt);
        String result = geminiService.chat(prompt);
        return ResponseEntity.ok(Map.of("response", result));
    }

    // Day 3-4: PDF 서류 판별
    @PostMapping("/classify-document")
    public ResponseEntity<Map<String, String>> classifyDocument(
            @RequestParam("file") MultipartFile file) throws Exception {
        log.info("PDF 판별 요청: {}, size: {}KB",
                file.getOriginalFilename(), file.getSize() / 1024);
        String base64 = Base64.getEncoder().encodeToString(file.getBytes());
        String result = geminiService.classifyDocument(base64);
        return ResponseEntity.ok(Map.of("result", result));
    }

    // Day 5: 자소서 생성
    @PostMapping("/personal-statement")
    public ResponseEntity<Map<String, String>> generatePersonalStatement(
            @RequestBody Map<String, String> body) {
        String studentInfo = body.get("studentInfo");
        String result = geminiService.generatePersonalStatement(studentInfo);
        return ResponseEntity.ok(Map.of("result", result));
    }
}
