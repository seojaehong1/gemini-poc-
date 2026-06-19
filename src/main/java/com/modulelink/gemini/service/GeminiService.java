package com.modulelink.gemini.service;

import com.modulelink.gemini.client.GeminiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class GeminiService {

    private final GeminiClient geminiClient;

    // Day 1-2: Hello 수준 텍스트 테스트
    public String chat(String prompt) {
        var response = geminiClient.sendText(prompt);
        return response.extractText();
    }

    // Day 3-4: PDF 서류 판별
    public String classifyDocument(String base64Pdf) {
        String prompt = """
                이 PDF 서류를 분석해서 아래 JSON 형식으로만 응답해줘. 다른 말 하지 마.
                
                {
                  "documentType": "서류 종류 (예: 여권, 성적증명서, 재학증명서, 은행잔고증명서, 기타)",
                  "confidence": "HIGH | MEDIUM | LOW",
                  "reason": "판단 근거 한 줄",
                  "detectedLanguage": "감지된 언어",
                  "hasHandwriting": true or false
                }
                """;

        var response = geminiClient.sendPdfWithPrompt(base64Pdf, prompt);
        return response.extractText();
    }

    // Day 5: 자소서 생성
    public String generatePersonalStatement(String studentInfo) {
        String prompt = """
                아래 학생 정보를 바탕으로 한국 대학교 입학용 자기소개서 초안을 작성해줘.
                
                학생 정보:
                %s
                
                작성 조건:
                - 한국어로 작성
                - 800~1000자
                - 지원 동기, 학업 계획, 졸업 후 계획 포함
                - 스리랑카 출신 유학생 관점에서 작성
                """.formatted(studentInfo);

        var response = geminiClient.sendText(prompt);
        return response.extractText();
    }
}
