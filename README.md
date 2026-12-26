# CompanyAdmin

Spring Boot 기반 사내 자산 및 결재 관리 애플리케이션입니다. 관리자 계정과 공통 코드를 관리하고, 자산 등록·조회와 자산 관련 결재 요청 및 처리를 제공합니다.

## 주요 기능

- 관리자 로그인 및 JWT 액세스/리프레시 토큰 발급
- 대시보드 통계와 최근 결재 목록 조회
- 사용자 자산 및 전체 자산 관리, 보유 자산 현황 조회
- 자산 제안서 작성, 결재 대기 목록·상세 조회, 승인·반려 및 결재 이력 조회
- 관리자 계정과 그룹/상세 공통 코드 관리
- 파일 업로드 및 Swagger 기반 API 문서

## 기술 스택

- Java 17
- Spring Boot 3.4.3, Spring MVC, Spring Security, Spring Data JPA
- 전자정부프레임워크 RTE 4.3.0
- PostgreSQL
- Thymeleaf, JSP/JSTL
- Gradle Wrapper
- JWT (JJWT), springdoc OpenAPI

## 요구 사항

- JDK 17
- PostgreSQL 데이터베이스
- 데이터베이스 스키마와 초기 데이터

애플리케이션의 JPA 스키마 모드 기본값은 `validate`입니다. 따라서 실행 전에 엔티티에 맞는 테이블이 데이터베이스에 준비되어 있어야 합니다. 이 저장소에는 별도의 DB 생성·마이그레이션 스크립트가 포함되어 있지 않습니다.

## 설정

프로젝트 루트에 `.env` 파일을 만들거나 아래 환경 변수를 실행 환경에 설정합니다. `.env`는 Spring 설정에서 선택적으로 읽으며, 비밀 값은 저장소에 커밋하지 마세요.

| 변수 | 설명 |
| --- | --- |
| `DB_URL` | PostgreSQL JDBC URL (예: `jdbc:postgresql://localhost:5432/company_admin`) |
| `DB_USERNAME` | 데이터베이스 사용자 |
| `DB_PASSWORD` | 데이터베이스 비밀번호 |
| `JWT_SECRET` | JWT 서명용 비밀 키 |
| `FILE_UPLOAD_PATH` | 업로드 파일을 저장할 경로 |
| `FILE_SUB_FOLDER_BASE` | 업로드 하위 폴더 기준값 |
| `FILE_SERVER_URL` | 파일 접근에 사용할 서버 URL |
| `SERVER_URL` | 애플리케이션 기본 서버 URL |

선택 환경 변수:

| 변수 | 기본값 | 설명 |
| --- | --- | --- |
| `SERVER_PORT` | `8080` | 애플리케이션 포트 |
| `JPA_DDL_AUTO` | `validate` | Hibernate DDL 모드 |
| `SHOW_SQL` | `false` | Hibernate SQL 출력 여부 |
| `JWT_ACCESS_EXPIRATION` | `1800000` | 액세스 토큰 만료 시간(밀리초, 기본 30분) |
| `JWT_REFRESH_EXPIRATION` | `604800000` | 리프레시 토큰 만료 시간(밀리초, 기본 7일) |

## 실행

저장소 루트에서 실행합니다.

```bash
./gradlew bootRun
```

Windows에서는 다음 명령을 사용합니다.

```bat
gradlew.bat bootRun
```

기본 주소는 `http://localhost:8080`입니다. 배포용 WAR 파일은 다음 명령으로 빌드할 수 있습니다.

```bash
./gradlew clean build
```

## 주요 화면 경로

| 경로 | 설명 |
| --- | --- |
| `/auth/login` | 로그인 화면 |
| `/dashboard` | 대시보드 |
| `/asset/my` | 내 자산 화면 |
| `/asset/all` | 전체 자산 관리 화면 |
| `/approval/write` | 자산 제안서 작성 화면 |
| `/approval/pending` | 결재 대기 화면 |
| `/approval/history` | 결재 이력 화면 |
| `/system/user` | 관리자 계정 관리 화면 |
| `/system/code` | 공통 코드 관리 화면 |

## API 영역

- `/api/auth`: 로그인, 토큰 갱신
- `/api/common`: 메뉴, 사용자 정보, 대시보드 및 공통 코드 조회
- `/api/asset/manager`: 자산 등록·삭제·목록·상세 관리
- `/api/asset/retention`: 보유 자산 통계와 목록
- `/api/approval/proposal-write`: 자산 제안서 작성과 자산 검색
- `/api/approval/pending`: 대기 결재 조회, 승인, 반려
- `/api/approval/history`: 결재 이력
- `/api/system/users`: 관리자 계정 관리
- `/api/system/codes`: 공통 코드 관리

정확한 요청 파라미터와 응답 형식은 각 컨트롤러 및 DTO를 참고하세요. API 문서 UI 경로는 `SwaggerConfig` 설정에 따라 제공됩니다.

## 프로젝트 구조

```text
src/main/java/com/example/companyadmin/
├── domain/       # auth, asset, approval, common, system 기능
└── global/       # 보안, JPA, 공통 응답, 파일 처리, 예외 처리 설정
src/main/resources/
└── application.yaml
```

## 테스트

```bash
./gradlew test
```
