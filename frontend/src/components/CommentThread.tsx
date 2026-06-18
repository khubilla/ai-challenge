'use client';
import { useState, useEffect } from 'react';
import type { Comment } from '@/types';
import { api } from '@/lib/api';

interface Props {
  projectKey: string;
  issueKey: string;
}

export function CommentThread({ projectKey, issueKey }: Props) {
  const [comments, setComments] = useState<Comment[]>([]);
  const [body, setBody] = useState('');
  const [submitting, setSubmitting] = useState(false);

  useEffect(() => {
    api.getComments(projectKey, issueKey).then(setComments);
  }, [projectKey, issueKey]);

  async function handleSubmit(e: React.FormEvent) {
    e.preventDefault();
    if (!body.trim()) return;
    setSubmitting(true);
    try {
      const comment = await api.addComment(projectKey, issueKey, { body, authorId: 1 });
      setComments(prev => [...prev, comment]);
      setBody('');
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <div className="mt-4">
      <h4 className="text-sm font-semibold text-gray-700 mb-2">Comments</h4>
      <div className="space-y-3 mb-3">
        {comments.map(c => (
          <div key={c.id} className="bg-gray-50 rounded-lg p-3">
            <div className="flex items-center gap-2 mb-1">
              <span className="text-xs font-semibold text-gray-800">{c.authorName}</span>
              <span className="text-xs text-gray-400">{new Date(c.createdAt).toLocaleString()}</span>
            </div>
            <p className="text-sm text-gray-700">{c.body}</p>
          </div>
        ))}
        {comments.length === 0 && <p className="text-xs text-gray-400">No comments yet.</p>}
      </div>
      <form onSubmit={handleSubmit} className="flex gap-2">
        <input
          className="flex-1 border rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-indigo-500 focus:outline-none"
          placeholder="Add a comment..."
          value={body}
          onChange={e => setBody(e.target.value)}
        />
        <button
          type="submit"
          disabled={submitting || !body.trim()}
          className="px-3 py-2 text-sm bg-indigo-600 text-white rounded-lg hover:bg-indigo-700 disabled:opacity-50"
        >
          {submitting ? '...' : 'Send'}
        </button>
      </form>
    </div>
  );
}
