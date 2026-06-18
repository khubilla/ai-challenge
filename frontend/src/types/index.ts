export interface Project {
  key: string;
  name: string;
  description: string;
  createdAt: string;
}

export interface User {
  id: number;
  name: string;
  email: string;
}

export type IssueStatus = 'TO_DO' | 'IN_PROGRESS' | 'REVIEW' | 'DONE';
export type IssueType = 'BUG' | 'TASK' | 'STORY';

export interface Issue {
  issueKey: string;
  title: string;
  description: string;
  type: IssueType;
  status: IssueStatus;
  projectKey: string;
  assigneeId: number | null;
  createdAt: string;
}

export interface Comment {
  id: number;
  body: string;
  authorId: number;
  authorName: string;
  issueKey: string;
  createdAt: string;
}
