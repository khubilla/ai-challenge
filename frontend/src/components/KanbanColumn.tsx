import type { Issue, IssueStatus } from '@/types';
import { IssueCard } from './IssueCard';

const STATUS_LABELS: Record<IssueStatus, string> = {
  TO_DO: 'To Do',
  IN_PROGRESS: 'In Progress',
  REVIEW: 'Review',
  DONE: 'Done',
};

interface Props {
  status: IssueStatus;
  issues: Issue[];
  onIssueClick: (issue: Issue) => void;
}

export function KanbanColumn({ status, issues, onIssueClick }: Props) {
  return (
    <div className="flex flex-col bg-gray-50 rounded-xl p-3 min-w-[260px] flex-1">
      <div className="flex items-center justify-between mb-3">
        <h3 className="text-sm font-semibold text-gray-700">{STATUS_LABELS[status]}</h3>
        <span className="text-xs bg-gray-200 text-gray-600 rounded-full px-2 py-0.5">{issues.length}</span>
      </div>
      <div className="flex flex-col gap-2 min-h-[100px]">
        {issues.map(issue => (
          <IssueCard key={issue.issueKey} issue={issue} onClick={onIssueClick} />
        ))}
      </div>
    </div>
  );
}
