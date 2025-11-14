# Spring Boot Demo 프로젝트

스프링부트 기본 기술들을 학습하기 위한 데모 프로젝트입니다.

## 📋 프로젝트 개요

이 프로젝트는 스프링부트의 핵심 기능들을 단계별로 학습할 수 있도록 구성된 예제 프로젝트입니다.

## 🛠️ 사용 기술

### Core Technologies
- **Spring Boot 3.5.7** - 스프링부트 프레임워크
- **Java 17** - 프로그래밍 언어
- **Gradle** - 빌드 도구

### Web & View
- **Spring Boot Web** - 웹 애플리케이션 개발
- **Thymeleaf** - 서버 사이드 템플릿 엔진
- **Spring Boot DevTools** - 개발 도구 (핫 리로드)

### Database
- **Oracle Database** - 관계형 데이터베이스
- **MyBatis 3.0.3** - SQL 매퍼 프레임워크
- **log4jdbc** - SQL 로깅 도구

### 기타
- **Lombok** - 보일러플레이트 코드 제거
- **Spring AOP** - 관점 지향 프로그래밍
- **JUnit** - 단위 테스트

## 📁 프로젝트 구조

```
src/main/java/com/example/basic/
├── chap01/          # Request 처리 (요청 파라미터, VO 객체)
├── chap02/          # Response 처리 (응답 데이터 전달)
├── chap03/          # View 처리 (Thymeleaf 템플릿)
├── chap04/          # Book 관리 (MyBatis CRUD 예제)
├── chap05/          # Memo 관리 (MyBatis CRUD 예제)
├── chap06/          # REST API 기본
├── chap07/          # 파일 업로드
├── config/          # 설정 (AOP, WebConfig)
└── quiz/            # 퀴즈 예제
```

## 🚀 실행 방법

### 1. 사전 요구사항
- Java 17 이상
- Oracle Database (또는 다른 데이터베이스)
- Gradle

### 2. 데이터베이스 설정
`src/main/resources/application.properties` 파일에서 데이터베이스 연결 정보를 수정하세요:

```properties
spring.datasource.url=jdbc:log4jdbc:oracle:thin:@localhost:1521/XEPDB1
spring.datasource.username=SPRING
spring.datasource.password=SPRING
```

### 3. 프로젝트 실행
```bash
# Gradle Wrapper 사용
./gradlew bootRun

# 또는
gradle bootRun
```

### 4. 접속
- 서버 포트: `8181`
- 접속 URL: `http://localhost:8181`

## 📚 주요 학습 내용

### Chapter 01: Request 처리
- HTTP 요청 파라미터 받기
- VO 객체를 통한 데이터 바인딩
- `@RequestParam`, `@ModelAttribute` 사용법

### Chapter 02: Response 처리
- 컨트롤러에서 뷰로 데이터 전달
- Model 객체 활용

### Chapter 03: View 처리
- Thymeleaf 템플릿 엔진 사용
- 템플릿 레이아웃 구성

### Chapter 04: Book 관리 (MyBatis)
- MyBatis 설정 및 사용
- Mapper 인터페이스와 XML 매핑
- CRUD 기능 구현
- Repository 패턴 적용

### Chapter 05: Memo 관리 (MyBatis)
- MyBatis를 활용한 메모 관리 시스템
- Service 계층 구조

### Chapter 06: REST API
- RESTful API 설계
- JSON 데이터 처리

### Chapter 07: 파일 업로드
- 멀티파트 파일 업로드 처리
- 파일 저장 및 관리

### Config: AOP
- AOP를 활용한 로깅
- `@Aspect`, `@Around` 어노테이션 사용

## 🔧 설정 파일

### application.properties
- 서버 포트: 8181
- 데이터베이스 연결 설정
- MyBatis 매퍼 위치 설정
- 파일 업로드 설정

## 📝 참고사항

- 이 프로젝트는 학습 목적으로 작성되었습니다.
- 실제 운영 환경에서는 보안 설정을 추가로 구성해야 합니다.
- 데이터베이스 스키마는 별도로 생성해야 합니다.

## 📄 라이선스

이 프로젝트는 교육 목적으로 자유롭게 사용할 수 있습니다.

