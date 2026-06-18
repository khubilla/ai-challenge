import type { Project } from '@/types';

interface Props {
  project: Project;
  onSelect: (project: Project) => void;
}

export function ProjectCard({ project, onSelect }: Props) {
  return (
    <div
      className="bg-white rounded-xl shadow border border-gray-200 p-5 cursor-pointer hover:shadow-md transition-shadow"
      onClick={() => onSelect(project)}
    >
      <div className="flex items-center gap-2 mb-2">
        <span className="text-xs font-mono bg-indigo-100 text-indigo-700 px-2 py-0.5 rounded">
          {project.key}
        </span>
      </div>
      <h2 className="text-lg font-semibold text-gray-900">{project.name}</h2>
      {project.description && (
        <p className="text-sm text-gray-500 mt-1 line-clamp-2">{project.description}</p>
      )}
    </div>
  );
}
