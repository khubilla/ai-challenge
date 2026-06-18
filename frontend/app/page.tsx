'use client';
import { useState, useEffect } from 'react';
import { useRouter } from 'next/navigation';
import type { Project } from '@/types';
import { api } from '@/lib/api';
import { ProjectCard } from '@/components/ProjectCard';
import { CreateProjectModal } from '@/components/CreateProjectModal';

export default function Dashboard() {
  const [projects, setProjects] = useState<Project[]>([]);
  const [showModal, setShowModal] = useState(false);
  const [loading, setLoading] = useState(true);
  const router = useRouter();

  useEffect(() => {
    api.getProjects().then(setProjects).finally(() => setLoading(false));
  }, []);

  function handleProjectCreated(project: Project) {
    setProjects(prev => [...prev, project]);
    setShowModal(false);
  }

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold text-gray-900">Projects</h1>
        <button
          onClick={() => setShowModal(true)}
          className="px-4 py-2 bg-indigo-600 text-white rounded-lg text-sm font-medium hover:bg-indigo-700"
        >
          + New Project
        </button>
      </div>

      {loading && <p className="text-gray-400">Loading...</p>}

      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4">
        {projects.map(project => (
          <ProjectCard
            key={project.key}
            project={project}
            onSelect={p => router.push(`/projects/${p.key}`)}
          />
        ))}
        {!loading && projects.length === 0 && (
          <p className="text-gray-400 col-span-full text-center py-12">
            No projects yet. Create your first project!
          </p>
        )}
      </div>

      {showModal && (
        <CreateProjectModal
          onCreated={handleProjectCreated}
          onClose={() => setShowModal(false)}
        />
      )}
    </div>
  );
}
