import type { Project, Issue, IssueStatus, IssueType, User, Comment } from '@/types';

const BASE_URL = process.env.NEXT_PUBLIC_API_URL ?? 'http://localhost:8080';

async function request<T>(path: string, options?: RequestInit): Promise<T> {
  const res = await fetch(`${BASE_URL}${path}`, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  });
  if (!res.ok) {
    const err = await res.json().catch(() => ({ error: res.statusText }));
    throw new Error((err as { error: string }).error ?? 'Request failed');
  }
  if (res.status === 204) return undefined as T;
  return res.json();
}

export const api = {
  getProjects: () => request<Project[]>('/api/projects'),
  getProject: (key: string) => request<Project>(`/api/projects/${key}`),
  createProject: (data: { key: string; name: string; description: string }) =>
    request<Project>('/api/projects', { method: 'POST', body: JSON.stringify(data) }),
  deleteProject: (key: string) => request<void>(`/api/projects/${key}`, { method: 'DELETE' }),

  getUsers: () => request<User[]>('/api/users'),

  getIssues: (projectKey: string) => request<Issue[]>(`/api/projects/${projectKey}/issues`),
  createIssue: (projectKey: string, data: { title: string; description: string; type: IssueType; assigneeId?: number | null }) =>
    request<Issue>(`/api/projects/${projectKey}/issues`, { method: 'POST', body: JSON.stringify(data) }),
  updateIssue: (projectKey: string, issueKey: string, data: { title: string; description: string; type: IssueType; assigneeId?: number | null }) =>
    request<Issue>(`/api/projects/${projectKey}/issues/${issueKey}`, { method: 'PUT', body: JSON.stringify(data) }),
  updateIssueStatus: (projectKey: string, issueKey: string, status: IssueStatus) =>
    request<Issue>(`/api/projects/${projectKey}/issues/${issueKey}/status`, {
      method: 'PATCH',
      body: JSON.stringify({ status }),
    }),

  getComments: (projectKey: string, issueKey: string) =>
    request<Comment[]>(`/api/projects/${projectKey}/issues/${issueKey}/comments`),
  addComment: (projectKey: string, issueKey: string, data: { body: string; authorId: number }) =>
    request<Comment>(`/api/projects/${projectKey}/issues/${issueKey}/comments`, {
      method: 'POST',
      body: JSON.stringify(data),
    }),
};
