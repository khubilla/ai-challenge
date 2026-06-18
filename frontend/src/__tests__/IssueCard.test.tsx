import { render, screen } from '@testing-library/react';
import { IssueCard } from '@/components/IssueCard';
import type { Issue } from '@/types';

const baseIssue: Issue = {
  issueKey: 'NEX-1',
  title: 'Fix login bug',
  description: 'Login breaks on mobile',
  type: 'BUG',
  status: 'TO_DO',
  projectKey: 'NEX',
  assigneeId: null,
  createdAt: '2026-06-18T10:00:00',
};

describe('IssueCard', () => {
  it('renders the issue key and title', () => {
    render(<IssueCard issue={baseIssue} onClick={() => {}} />);
    expect(screen.getByText('NEX-1')).toBeInTheDocument();
    expect(screen.getByText('Fix login bug')).toBeInTheDocument();
  });

  it('renders BUG type with red badge', () => {
    render(<IssueCard issue={baseIssue} onClick={() => {}} />);
    const badge = screen.getByText('BUG');
    expect(badge).toHaveClass('bg-red-100');
  });

  it('renders TASK type with blue badge', () => {
    render(<IssueCard issue={{ ...baseIssue, type: 'TASK' }} onClick={() => {}} />);
    const badge = screen.getByText('TASK');
    expect(badge).toHaveClass('bg-blue-100');
  });

  it('renders STORY type with green badge', () => {
    render(<IssueCard issue={{ ...baseIssue, type: 'STORY' }} onClick={() => {}} />);
    const badge = screen.getByText('STORY');
    expect(badge).toHaveClass('bg-green-100');
  });
});
