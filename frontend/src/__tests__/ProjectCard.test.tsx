import { render, screen, fireEvent } from '@testing-library/react';
import { ProjectCard } from '@/components/ProjectCard';
import type { Project } from '@/types';

const project: Project = {
  key: 'NEX',
  name: 'NexTrack',
  description: 'Issue tracking system',
  createdAt: '2026-06-18T10:00:00',
};

describe('ProjectCard', () => {
  it('renders project name, key, and description', () => {
    render(<ProjectCard project={project} onSelect={() => {}} />);
    expect(screen.getByText('NexTrack')).toBeInTheDocument();
    expect(screen.getByText('NEX')).toBeInTheDocument();
    expect(screen.getByText('Issue tracking system')).toBeInTheDocument();
  });

  it('calls onSelect when clicked', () => {
    const onSelect = jest.fn();
    render(<ProjectCard project={project} onSelect={onSelect} />);
    fireEvent.click(screen.getByText('NexTrack'));
    expect(onSelect).toHaveBeenCalledWith(project);
  });
});
