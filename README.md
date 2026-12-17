# Smart Recruitment Management System

A full-stack web-based recruitment system built with **Java 17**, **Spring Boot 3**, **Spring Security (RBAC)**, **Spring Data JPA**, and an embedded **H2 database** (MySQL-compatible mode).

## Features
- **Candidate Portal**: Register, browse open job postings, apply with a resume URL, and track real-time application status (`APPLIED`, `SHORTLISTED`, `REJECTED`, `HIRED`).
- **Recruiter Portal**: Post new jobs, review applicants for each listing, and update candidate application statuses.
- **Role-Based Access Control (RBAC)**: Secure BCrypt password hashing and endpoint protection across `CANDIDATE`, `RECRUITER`, and `ADMIN` roles.
- **Zero-Setup Database**: Runs out of the box using H2 file storage (`./data/recruitment_db`) with `MODE=MySQL` compatibility and an enabled H2 web console.

## Tech Stack
- **Backend**: Java 17, Spring Boot 3.2.5, Spring Web, Spring Data JPA, Spring Security
- **Database**: H2 Database (MySQL-compatible mode; easily swappable to MySQL)
- **Frontend**: HTML5, CSS3, Vanilla JavaScript (served from `src/main/resources/static/`)
- **Build Tool**: Maven

## API Endpoints
| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| `POST` | `/api/auth/register` | Public | Register a new user |
| `GET` | `/api/auth/me` | Authenticated | Get current logged-in user |
| `GET` | `/api/jobs` | Public | List all open jobs |
| `POST` | `/api/jobs` | Recruiter / Admin | Create a new job posting |
| `POST` | `/api/applications/apply/{jobId}` | Candidate | Apply for a job |
| `GET` | `/api/applications/my` | Candidate | View my submitted applications |
| `GET` | `/api/applications/job/{jobId}` | Recruiter / Admin | View applicants for a job |
| `PATCH` | `/api/applications/{appId}/status` | Recruiter / Admin | Update application status |

## How to Run Locally
1. Ensure **Java 17+** and **Maven** are installed.
2. Clone the repository:
   ```bash
   git clone [https://github.com/kavir032-code/smart-recruitment-system.git](https://github.com/kavir032-code/smart-recruitment-system.git)
   cd smart-recruitment-system
