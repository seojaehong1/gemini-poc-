# ADR-0001: Gemini API 선택

## Status
Accepted

## Context
유학원 관리 시스템에서 AI 기능 (서류 판별, 자소서 생성) 구현 필요.
OpenAI GPT-4, Claude, Gemini 중 선택해야 함.

## Decision
Gemini 1.5 Flash 선택.

이유:
- PDF 멀티모달 네이티브 지원 (base64 inline 전송)
- 무료 티어로 PoC 검증 가능
- 긴 컨텍스트 윈도우 (1M tokens) — 장문 서류 처리 유리

## Consequences
좋은 점:
- 비용 없이 검증 가능
- PDF를 별도 파싱 없이 직접 전송

나쁜 점:
- 한국어 성능 GPT-4 대비 검증 필요
- 손글씨 인식 한계 미확인 → Day 3-4에서 측정

주의:
- API 키 Google AI Studio에서 발급: https://aistudio.google.com
- 무료 티어 RPM 제한: 15 req/min
