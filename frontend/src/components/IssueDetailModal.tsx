'use client';
import { useState, useEffect } from 'react';
import type { Issue, User, IssueStatus, IssueType } from '@/types';
import { api } from '@/lib/api';
import { CommentThread } from './CommentThread';

const STATUSES: IssueStatus[] = ['TO_DO', 'IN_PROGRESS', 'REVIEW', 'DONE'];
const STATUS_LABELS: Record<IssueStatus, string> = {
  TO_DO: 'To Do',
  IN_PROGRESS: 'In Progress',
  REVIEW: 'Review',
  DONE: 'Done',
};

interface Props {
  issue: Issue;
  projectKey: string;
  onClose: () => void;
  onUpdated: (issue: Issue) => void;
}

export function IssueDetailModal({ issue, projectKey, onClose, onUpdated }: Props) {
  const [users, setUsers] = useState<User[]>([]);
  const [assigneeId, setAssigneeId] = useState<number | null>(issue.assigneeId);
  const [saving, setSaving] = useState(false);

  useEffect(() => {
    api.getUsers().then(setUsers);
  }, []);

  async function handleStatusChange(status: IssueStatus) {
    const updated = await api.updateIssueStatus(projectKey, issue.issueKey, status);
    onUpdated(updated);
  }

  async function handleAssigneeChange(id: string) {
    const newId = id === '' ? null : Number(id);
    setAssigneeId(newId);
    setSaving(true);
    try {
      const updated = await api.updateIssue(projectKey, issue.issueKey, {
        title: issue.title,
        description: issue.description,
        type: issue.type as IssueType,
        assigneeId: newId,
      });
      onUpdated(updated);
    } finally {
      setSaving(false);
    }
  }

  return (
    <div className="fixed inset-0 bg-black/40 flex items-center justify-center z-50 p-4">
      <div className="bg-white rounded-2xl shadow-xl w-full max-w-2xl max-h-[90vh] overflow-y-auto">
        <div className="p-6">
          <div className="flex items-start justify-between mb-4">
            <div>
              <span className="text-xs font-mono text-gray-400">{issue.issueKey}</span>
              <h2 className="text-xl font-bold text-gray-900 mt-1">{issue.title}</h2>
            </div>
            <button onClick={onClose} className="text-gray-400 hover:text-gray-600 text-xl leading-none">×</button>
          </div>

          {issue.description && (
            <p className="text-sm text-gray-600 mb-4">{issue.description}</p>
          )}

          <div className="grid grid-cols-2 gap-4 mb-4">
            <div>
              <label className="block text-xs font-medium text-gray-500 mb-1">Status</label>
              <select
                className="w-full border rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-indigo-500 focus:outline-none"
                value={issue.status}
                onChange={e => handleStatusChange(e.target.value as IssueStatus)}
              >
                {STATUSES.map(s => (
                  <option key={s} value={s}>{STATUS_LABELS[s]}</option>
                ))}
              </select>
            </div>
            <div>
              <label className="block text-xs font-medium text-gray-500 mb-1">
                Assignee {saving && <span className="text-indigo-400">saving...</span>}
              </label>
              <select
                className="w-full border rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-indigo-500 focus:outline-none"
                value={assigneeId ?? ''}
                onChange={e => handleAssigneeChange(e.target.value)}
              >
                <option value="">Unassigned</option>
                {users.map(u => (
                  <option key={u.id} value={u.id}>{u.name}</option>
                ))}
              </select>
            </div>
          </div>

          <CommentThread projectKey={projectKey} issueKey={issue.issueKey} />
        </div>
      </div>
    </div>
  );
}
