# ICSE BANK 2027
### Learn Smart. Practise Hard. Achieve More.

Complete full-stack educational, learning, examination, and student performance management platform for **ICSE Class 10 (Year 2027)** board exam candidates.

## Technology Stack
- **Backend:** Java 17, Spring Boot 3.4.2, Spring Security (BCrypt + JWT), Spring Data JPA / Hibernate, Bean Validation, Spring Mail (Gmail SMTP), OpenPDF 2.0, Spring Scheduler
- **Database:** MySQL 8.0 (`mysql` profile / Docker Compose) & H2 MySQL-mode (`dev` / `test` profiles) managed by **Flyway** (`db/migration`)
- **Frontend:** Responsive HTML5, CSS3, Bootstrap 5, Chart.js 4, Vanilla JavaScript SPA (24 dedicated pages & routes), Fetch API, Zoomable Scientific SVG Diagrams

## Prescribed Subjects & Syllabus Alignment (CISCE 2027)
- **Physics (Science Paper 1, Code 52):** 9 Chapters — *Selina Concise Physics Class 10*
- **Chemistry (Science Paper 2, Code 52):** 9 Chapters — *Selina Concise Chemistry Class 10*
- **Mathematics (Code 51):** 18 Chapters — *M.L. Aggarwal Class 10*

## Quick Start (Local Development — Zero External Setup)
```powershell
cd C:\Users\SOYEL\Downloads\ICSE-BANK-2027
.\.maven\apache-maven-3.9.6\bin\mvn.cmd spring-boot:run
```
Open `http://localhost:8080`.

### Pre-Seeded Verified Accounts
- **Student:** `arjun.mehta@icsebank.edu` / `Student@2027`
- **Administrator:** `admin@icsebank.edu` / `Admin@2027`

## Production Deployment with MySQL 8 & Docker Compose
1. Copy `.env.example` to `.env` and configure `JWT_SECRET`, `MAIL_ENABLED=true`, and your Gmail App Password.
2. Run:
```bash
docker compose up --build -d
```

## Running Automated Integration Tests
```powershell
.\.maven\apache-maven-3.9.6\bin\mvn.cmd test
```
