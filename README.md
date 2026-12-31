# Job Portal
Java 17, Spring Boot, REST API, Spring Data JPA, MySQL, HTML/CSS/JavaScript.

Candidates search and apply for jobs. Employers post jobs and shortlist applicants.

## Run
Set DB_PASSWORD (and DB_USER if not root), then `mvn spring-boot:run` and open http://localhost:8080. Tests: `mvn test` (uses a separate MySQL database, jobportal_test).

## API
Public: POST /api/register, GET /api/jobs?q=
Auth: POST /api/login returns a token; send `Authorization: Bearer <token>`. POST /api/logout ends it.
Candidate withdraw: DELETE /api/candidate/applications/{id}
Employer: POST /api/employer/jobs, PUT|DELETE /api/employer/jobs/{id}, GET /api/employer/jobs/{id}/applications, PATCH /api/employer/applications/{id}?status=
Candidate: POST /api/candidate/jobs/{id}/apply, GET /api/candidate/applications

## Limitations
Custom token login, one session per user. Deploy only behind HTTPS. No resume upload or pagination.
