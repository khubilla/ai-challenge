# Milestone 3 Spec: Issue Details & Assignment

## Overview
Add Comment sub-resource to Issues and build the Issue Detail view with assignee selection.

## Backend API Contracts

### Comments (sub-resource of Issues)

| Method | Path | Request Body | Response | Notes |
|--------|------|-------------|----------|-------|
| GET | /api/projects/{key}/issues/{issueKey}/comments | — | `Comment[]` | |
| POST | /api/projects/{key}/issues/{issueKey}/comments | `CommentRequest` | `Comment` (201) | author must be valid userId |
| DELETE | /api/projects/{key}/issues/{issueKey}/comments/{id} | — | 204 | |

## Comment Data Model
```json
{
  "id": 1,
  "body": "This is a comment",
  "authorId": 2,
  "authorName": "Jane Doe",
  "issueKey": "NEX-1",
  "createdAt": "2026-06-18T10:30:00"
}
```

## Frontend Components

### IssueDetailModal
- Opens when an IssueCard is clicked
- Shows: issue key, title, description, type badge, status dropdown, assignee dropdown
- Assignee dropdown fetches `GET /api/users`; selecting saves via `PUT .../issues/{key}`
- CommentThread section at the bottom

### CommentThread
- Lists all comments for the issue (fetched via `GET .../comments`)
- Input box + Submit button to add a new comment
- For simplicity, hardcode authorId=1 (or store in app-level context)

## Business Rules
- Comment author must be a valid user; 404 if not found
- Issue assignee must be a valid user or null (unassigned)
