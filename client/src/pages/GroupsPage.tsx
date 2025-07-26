import React from 'react'

const GroupsPage: React.FC = () => {
  return (
    <div className="container mx-auto px-4 py-8">
      <div className="max-w-4xl mx-auto">
        <h1 className="text-3xl font-bold text-gray-800 mb-6">المجموعات</h1>
        
        <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
          {/* Sample Groups */}
          {[1, 2, 3].map((i) => (
            <div key={i} className="bg-white rounded-lg shadow-md p-6">
              <div className="w-16 h-16 bg-gradient-to-r from-green-400 to-blue-500 rounded-lg mx-auto mb-4 flex items-center justify-center text-white text-2xl">
                👥
              </div>
              <h3 className="text-lg font-semibold text-center mb-2">مجموعة تجريبية {i}</h3>
              <p className="text-gray-600 text-center text-sm">قيد التطوير...</p>
              <button className="w-full mt-4 bg-blue-600 text-white py-2 rounded-lg hover:bg-blue-700 transition-colors">
                انضم للمجموعة
              </button>
            </div>
          ))}
        </div>
      </div>
    </div>
  )
}

export default GroupsPage