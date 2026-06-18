# Milestone 2 Spec: The Kanban Board

## Overview
Implement Issue CRUD with project-scoped sequential keys and a Kanban board frontend.

## Backend API Contracts

### Issues (scoped to a project)

| Method | Path | Request Body | Response | Notes |
|--------|------|-------------|----------|-------|
| GET | /api/projects/{key}/issues | — | `Issue[]` | All issues for project |
| GET | /api/projects/{key}/issues/{issueKey} | — | `Issue` | e.g., NEX-1 |
| POST | /api/projects/{key}/issues | `IssueRequest` | `Issue` (201) | Auto-assigns issue key |
| PUT | /api/projects/{key}/issues/{issueKey} | `IssueRequest` | `Issue` | Update title/desc/type |
| PATCH | /api/projects/{key}/issues/{issueKey}/status | `StatusUpdateRequest` | `Issue` | Move across columns |
| DELETE | /api/projects/{key}/issues/{issueKey} | — | 204 | |

## Issue Data Model
```json
{
  "issueKey": "NEX-1",
  "title": "Fix login bug",
  "description": "...",
  "type": "BUG",
  "status": "TO_DO",
  "projectKey": "NEX",
  "assigneeId": null,
  "createdAt": "2026-06-18T10:00:00"
}
```

## Issue Key Generation
- Each project maintains a counter (stored on the Project entity as `issueCounter`)
- On issue creation: `counter++`, key = `{projectKey}-{counter}`
- Counter is incremented atomically in IssueService

## Frontend Components

### Kanban Board (`/projects/[key]`)
- Fetches issues for the project on mount: `GET /api/projects/{key}/issues`
- Shows 4 columns: To Do | In Progress | Review | Done
- Each column lists IssueCards matching that status
- "Add Issue" button per column (or global) opens a creation form
- Clicking status button on an issue calls `PATCH .../status`

### IssueCard
- Displays: issue key (NEX-1), title, type badge (colored by type)
- BUG = red badge, TASK = blue badge, STORY = green badge

## Business Rules
- Issue status starts as `TO_DO`
- Issue must belong to an existing project; 404 if project not found
