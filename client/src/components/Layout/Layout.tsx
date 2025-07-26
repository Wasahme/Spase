import React, { ReactNode } from 'react'

interface LayoutProps {
  children: ReactNode
}

const Layout: React.FC<LayoutProps> = ({ children }) => {
  return (
    <div className="min-h-screen bg-gray-50">
      {/* Navigation Header */}
      <header className="bg-white shadow-sm border-b">
        <div className="container mx-auto px-4 py-3">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-3">
              <div className="w-8 h-8 bg-blue-600 rounded-lg flex items-center justify-center text-white font-bold">
                🚀
              </div>
              <h1 className="text-xl font-bold text-gray-800">Space</h1>
            </div>
            
            <nav className="flex items-center gap-4">
              <button className="p-2 text-gray-600 hover:text-blue-600 transition-colors">
                🏠
              </button>
              <button className="p-2 text-gray-600 hover:text-blue-600 transition-colors">
                💬
              </button>
              <button className="p-2 text-gray-600 hover:text-blue-600 transition-colors">
                👥
              </button>
              <button className="p-2 text-gray-600 hover:text-blue-600 transition-colors">
                🔔
              </button>
              <button className="p-2 text-gray-600 hover:text-blue-600 transition-colors">
                ⚙️
              </button>
            </nav>
          </div>
        </div>
      </header>

      {/* Main Content */}
      <main className="flex-1">
        {children}
      </main>

      {/* Footer */}
      <footer className="bg-white border-t mt-auto">
        <div className="container mx-auto px-4 py-4 text-center text-gray-600 text-sm">
          <p>&copy; 2024 Space. جميع الحقوق محفوظة.</p>
        </div>
      </footer>
    </div>
  )
}

export default Layout