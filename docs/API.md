# API Overview

Base URL: `http://localhost:8080`

## Public Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/v1/healthcheck` | Checks application and database connectivity. |
| `POST` | `/v1/register` | Creates a user with a BCrypt-hashed password. |
| `POST` | `/v1/login` | Authenticates a user and returns a JWT. |
| `GET` | `/v2/metadata` | Returns EC2 instance metadata when running on AWS. |

## Authenticated Endpoints

Send `Authorization: Bearer <token>` with each request.

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/v1/movie/{id}` | Returns movie title and genres. |
| `GET` | `/v1/movie?id={id}` | Query-parameter version of movie lookup. |
| `GET` | `/v1/rating/{movieId}` | Returns average rating for a movie. |
| `GET` | `/v1/link/{movieId}` | Returns external movie links. |

## Example

```bash
curl -X POST http://localhost:8080/v1/register \
  -H "Content-Type: application/json" \
  -d '{"email":"demo@example.com","password":"password123"}'

TOKEN=$(curl -s -X POST http://localhost:8080/v1/login \
  -H "Content-Type: application/json" \
  -d '{"email":"demo@example.com","password":"password123"}' | jq -r .token)

curl http://localhost:8080/v1/movie/1 \
  -H "Authorization: Bearer ${TOKEN}"
```
