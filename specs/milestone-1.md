# Milestone 1 Spec: Project & User Foundation

## Overview
Establish the core domain entities and REST API for Projects and Users, plus the Next.js dashboard.

## Backend API Contracts

### Projects

| Method | Path | Request Body | Response | Notes |
|--------|------|-------------|----------|-------|
| GET | /api/projects | — | `Project[]` | List all projects |
| GET | /api/projects/{key} | — | `Project` | 404 if not found |
| POST | /api/projects | `ProjectRequest` | `Project` (201) | Key must be unique |
| PUT | /api/projects/{key} | `ProjectRequest` | `Project` | 404 if not found |
| DELETE | /api/projects/{key} | — | 204 | 404 if not found |

### Users

| Method | Path | Request Body | Response | Notes |
|--------|------|-------------|----------|-------|
| GET | /api/users | — | `User[]` | List all users |
| GET | /api/users/{id} | — | `User` | 404 if not found |
| POST | /api/users | `{ name, email }` | `User` (201) | Email must be unique |

## Data Models

### Project
```json
{
  "key": "NEX",
  "name": "NexTrack",
  "description": "Issue tracking system",
  "createdAt": "2026-06-18T10:00:00"
}
```

### User
```json
{
  "id": 1,
  "name": "Jane Doe",
  "email": "jane@example.com"
}
```

## Frontend Components

### Dashboard (`/`)
- Lists all projects as cards showing: Name, Key, Description
- "New Project" button opens CreateProjectModal
- On mount, fetches `GET /api/projects`

### CreateProjectModal
- Fields: Name (required), Key (required, uppercase, max 6 chars), Description
- Submit calls `POST /api/projects`
- On success, closes modal and refreshes project list

## Business Rules
- Project key must be unique; return 409 if duplicate
- Project key auto-uppercased on save
- User email must be unique; return 409 if duplicate
