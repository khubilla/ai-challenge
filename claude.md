# NexTrack — Claude Context File

## Project Overview
NexTrack is a Jira-like issue tracking system built for the AI Architect Challenge.

## Stack
- **Backend:** Java 17, Spring Boot 3, Spring Data JPA, H2 (in-memory), Maven
- **Frontend:** Next.js 14 (App Router), TypeScript, TailwindCSS
- **Testing:** JUnit 5 + Mockito (backend), Jest + React Testing Library (frontend)

## Repository Structure
```
backend/    Spring Boot REST API (port 8080)
frontend/   Next.js app (port 3000)
specs/      Milestone spec files (generated before coding each milestone)
docs/       Design docs and implementation plans
```

## Coding Rules
1. Backend follows strict Controller → Service → Repository layers. No business logic in controllers.
2. Controllers handle HTTP only; Services handle all business logic.
3. Every service method has a corresponding unit test using Mockito mocks.
4. Frontend uses TypeScript strict mode. No `any` types.
5. React state lives in hooks (`useState`, `useEffect`). No prop drilling beyond 2 levels — use context.
6. All API calls go through `src/lib/api.ts`. No raw `fetch` in components.

## API Base URL
Backend runs at `http://localhost:8080`. Frontend proxies `/api/*` to backend in development.

## Current State
- [x] Milestone 1: Project & User Foundation
- [x] Milestone 2: Kanban Board
- [x] Milestone 3: Issue Details & Assignment

## Key Domain Rules
- Issue keys are auto-generated: `{projectKey}-{sequentialNumber}` (e.g., NEX-1, NEX-2)
- Issue statuses: TO_DO, IN_PROGRESS, REVIEW, DONE
- Issue types: BUG, TASK, STORY
- An issue cannot be assigned to a non-existent user (validated in IssueService)
