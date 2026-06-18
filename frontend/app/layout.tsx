import type { Metadata } from 'next';
import './globals.css';

export const metadata: Metadata = {
  title: 'NexTrack',
  description: 'Agile Issue Tracking',
};

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en">
      <body className="bg-gray-100 min-h-screen">
        <nav className="bg-white border-b border-gray-200 px-6 py-3 flex items-center gap-3">
          <a href="/" className="text-indigo-600 font-bold text-lg tracking-tight">NexTrack</a>
        </nav>
        <main className="max-w-7xl mx-auto px-4 py-6">
          {children}
        </main>
      </body>
    </html>
  );
}
