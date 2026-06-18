'use client';
import { useState, useEffect } from 'react';
import type { Issue, IssueStatus } from '@/types';
import { api } from '@/lib/api';
import { KanbanColumn } from './KanbanColumn';
import { IssueDetailModal } from './IssueDetailModal';

const STATUSES: IssueStatus[] = ['TO_DO', 'IN_PROGRESS', 'REVIEW', 'DONE'];

interface Props {
  projectKey: string;
}

export function KanbanBoard({ projectKey }: Props) {
  const [issues, setIssues] = useState<Issue[]>([]);
  const [selectedIssue, setSelectedIssue] = useState<Issue | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    api.getIssues(projectKey).then(setIssues).finally(() => setLoading(false));
  }, [projectKey]);

  function getIssuesByStatus(status: IssueStatus) {
    return issues.filter(i => i.status === status);
  }

  function handleIssueUpdated(updated: Issue) {
    setIssues(prev => prev.map(i => i.issueKey === updated.issueKey ? updated : i));
    setSelectedIssue(updated);
  }

  if (loading) return <div className="text-center py-12 text-gray-400">Loading board...</div>;

  return (
    <div className="flex gap-4 overflow-x-auto pb-4">
      {STATUSES.map(status => (
        <KanbanColumn
          key={status}
          status={status}
          issues={getIssuesByStatus(status)}
          onIssueClick={setSelectedIssue}
        />
      ))}
      {selectedIssue && (
        <IssueDetailModal
          issue={selectedIssue}
          projectKey={projectKey}
          onClose={() => setSelectedIssue(null)}
          onUpdated={handleIssueUpdated}
        />
      )}
    </div>
  );
}
