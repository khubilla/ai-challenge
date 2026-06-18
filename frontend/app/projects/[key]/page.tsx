'use client';
import { useState, useEffect } from 'react';
import { useParams } from 'next/navigation';
import type { IssueType } from '@/types';
import { api } from '@/lib/api';
import { KanbanBoard } from '@/components/KanbanBoard';

const TYPES: IssueType[] = ['BUG', 'TASK', 'STORY'];

export default function ProjectBoardPage() {
  const params = useParams();
  const key = params.key as string;
  const [projectName, setProjectName] = useState('');
  const [showAddForm, setShowAddForm] = useState(false);
  const [newTitle, setNewTitle] = useState('');
  const [newType, setNewType] = useState<IssueType>('TASK');
  const [refreshKey, setRefreshKey] = useState(0);

  useEffect(() => {
    api.getProject(key).then(p => setProjectName(p.name));
  }, [key]);

  async function handleCreateIssue(e: React.FormEvent) {
    e.preventDefault();
    await api.createIssue(key, { title: newTitle, description: '', type: newType, assigneeId: null });
    setNewTitle('');
    setShowAddForm(false);
    setRefreshKey(k => k + 1);
  }

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <div>
          <a href="/" className="text-sm text-indigo-600 hover:underline">← Projects</a>
          <h1 className="text-2xl font-bold text-gray-900 mt-1">
            {projectName || key}
            <span className="ml-2 text-base font-mono text-gray-400">{key}</span>
          </h1>
        </div>
        <button
          onClick={() => setShowAddForm(v => !v)}
          className="px-4 py-2 bg-indigo-600 text-white rounded-lg text-sm font-medium hover:bg-indigo-700"
        >
          + Add Issue
        </button>
      </div>

      {showAddForm && (
        <form onSubmit={handleCreateIssue} className="bg-white rounded-xl border p-4 mb-4 flex gap-3 items-end">
          <div className="flex-1">
            <label className="block text-xs font-medium text-gray-600 mb-1">Title</label>
            <input
              className="w-full border rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-indigo-500 focus:outline-none"
              value={newTitle}
              onChange={e => setNewTitle(e.target.value)}
              required
              placeholder="Issue title..."
            />
          </div>
          <div>
            <label className="block text-xs font-medium text-gray-600 mb-1">Type</label>
            <select
              className="border rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-indigo-500 focus:outline-none"
              value={newType}
              onChange={e => setNewType(e.target.value as IssueType)}
            >
              {TYPES.map(t => <option key={t} value={t}>{t}</option>)}
            </select>
          </div>
          <button type="submit" className="px-4 py-2 bg-indigo-600 text-white rounded-lg text-sm font-medium hover:bg-indigo-700">
            Create
          </button>
          <button type="button" onClick={() => setShowAddForm(false)} className="px-4 py-2 border rounded-lg text-sm hover:bg-gray-50">
            Cancel
          </button>
        </form>
      )}

      <KanbanBoard key={refreshKey} projectKey={key} />
    </div>
  );
}
