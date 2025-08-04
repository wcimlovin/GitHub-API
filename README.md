# GitHub API Task

## Description

A Spring Boot REST API that returns all **public repositories (excluding forks)** for a given GitHub username.

For each repository, the response includes:
- `repositoryName` – name of the repository
- `ownerLogin` – login of the repository owner
- `branches` – a list of:
  - `name` – branch name
  - `lastCommitSha` – SHA of the latest commit on that branch

If the user does not exist, a custom `404` response is returned as specified.

---

## Technologies Used

- Java 21
- Spring Boot 3.5.x
- Spring Web
- RestTemplate
- JUnit 5 (integration testing)

---

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/your-username/github-api-task.git
cd github-api-task
```

### 2. Run the application

```bash
./mvnw spring-boot:run
```

The application will start on port `8080`.

---

## API Endpoint

### `GET /api/github/{username}`

Returns a list of non-fork public repositories for the given GitHub user.  
Each repository includes all its branches and their latest commit SHA.

---

## Example Successful Response

```json
[
  {
    "repositoryName": "Hello-World",
    "ownerLogin": "octocat",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "e5bd3914e2e596debea16f433f57875b5b90bcd6"
      }
    ]
  }
]
```

---

## Example Error Response (User Not Found)

```json
{
  "status": 404,
  "message": "User not found"
}
```

---

## How to Test

### Run the integration test

```bash
./mvnw test
```

It verifies that the API returns correct data for a known GitHub user (`octocat`).

---

## Notes

- Uses GitHub REST API v3.
- Pagination is not handled (by design).
- Forked repositories are excluded from the response.
- No use of WebFlux, DDD, or additional architectural patterns — per task instructions.
