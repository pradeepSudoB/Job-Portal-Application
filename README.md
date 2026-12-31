# Job Portal
Java 17, Spring Boot, REST API, Spring Data JPA, MySQL, HTML/CSS/JavaScript.

Candidates search and apply for jobs. Employers post jobs and shortlist applicants.

## Features
- Token-based login with session expiry and hashed passwords
- Paginated job search
- Apply, withdraw and track application status
- Post, update and close jobs

## Run
Set `DB_PASSWORD` (and `DB_USER` if not root), then run `mvn spring-boot:run` and open http://localhost:8080.

Tests: `mvn test` (uses a separate MySQL database, `jobportal_test`).

## API
| Access | Method | Path |
|---|---|---|
| Public | POST | /api/register, /api/login |
| Public | GET | /api/jobs?q=&page= |
| Logged in | POST | /api/logout |
| Employer | POST | /api/employer/jobs |
| Employer | PUT, DELETE | /api/employer/jobs/{id} |
| Employer | GET | /api/employer/jobs/{id}/applications |
| Employer | PATCH | /api/employer/applications/{id}?status= |
| Candidate | POST | /api/candidate/jobs/{id}/apply |
| Candidate | GET | /api/candidate/applications |
| Candidate | DELETE | /api/candidate/applications/{id} |

Send `Authorization: Bearer <token>` for protected requests.

## Limitations
One session per user. No resume upload. Deploy only behind HTTPS.
