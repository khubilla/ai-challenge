import type { Issue, IssueType } from '@/types';

const TYPE_COLORS: Record<IssueType, string> = {
  BUG: 'bg-red-100 text-red-800',
  TASK: 'bg-blue-100 text-blue-800',
  STORY: 'bg-green-100 text-green-800',
};

interface Props {
  issue: Issue;
  onClick: (issue: Issue) => void;
}

export function IssueCard({ issue, onClick }: Props) {
  return (
    <div
      className="bg-white rounded-lg shadow-sm border border-gray-200 p-3 cursor-pointer hover:shadow-md transition-shadow"
      onClick={() => onClick(issue)}
    >
      <div className="flex items-center justify-between mb-1">
        <span className="text-xs text-gray-500 font-mono">{issue.issueKey}</span>
        <span className={`text-xs px-2 py-0.5 rounded-full font-medium ${TYPE_COLORS[issue.type]}`}>
          {issue.type}
        </span>
      </div>
      <p className="text-sm font-medium text-gray-900 line-clamp-2">{issue.title}</p>
    </div>
  );
}
