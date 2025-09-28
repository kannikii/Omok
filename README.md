
<img width="596" height="621" alt="스크린샷 2025-09-28 오후 7 39 23" src="https://github.com/user-attachments/assets/670e9023-c14e-4b60-8e75-117d17beb717" />

# 오목 게임 (Omok)

*Simple Omok Game implemented in Java Swing*

![last commit](https://img.shields.io/badge/last%20commit-latest-informational)
![language](https://img.shields.io/badge/Java-100%25-orange)
![platform](https://img.shields.io/badge/Platform-Swing-blue)

---

## 목차

- [소개](#소개)  
- [주요 기능](#주요-기능)  
- [설치 및 실행 방법](#설치-및-실행-방법)  
- [코드 구조](#코드-구조)  
- [설명 예시 코드](#설명-예시-코드)  
- [기여 방법](#기여-방법)  
- [라이선스](#라이선스)  

---

## 소개

간단한 **Java Swing** 기반의 **오목 게임** 구현체입니다.  
GUI 환경에서 마우스로 흑/백 돌을 번갈아 놓으며, 다섯 개 연속으로 놓이면 승리 메시지를 띄워줍니다.

---

## 주요 기능

- 19×19 격자판 구현  
- 마우스 클릭으로 돌 배치 (좌클릭: 검은 돌 / 우클릭: 흰 돌)  
- 돌이 이미 놓인 칸 경고  
- 가로, 세로, 대각선 방향으로 다섯 연속 돌 놓으면 승리 판정  
- Swing 프레임 내에서 실시간 그래픽 렌더링  

---

## 설치 및 실행 방법

```bash
# 프로젝트 클론
git clone https://github.com/kannikii/Omok.git

# 프로젝트 폴더로 이동
cd Omok

# 컴파일 (예: javac 사용)
javac OmokMini.java

# 실행
java OmokMini
