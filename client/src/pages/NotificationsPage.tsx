import React from 'react'

const NotificationsPage: React.FC = () => {
  return (
    <div className="container mx-auto px-4 py-8">
      <div className="max-w-2xl mx-auto">
        <h1 className="text-3xl font-bold text-gray-800 mb-6">الإشعارات</h1>
        
        <div className="bg-white rounded-lg shadow-lg p-6">
          <div className="text-center text-gray-500">
            <div className="text-6xl mb-4">🔔</div>
            <h2 className="text-xl font-semibold mb-2">لا توجد إشعارات</h2>
            <p>ستظهر الإشعارات هنا عند توفرها</p>
          </div>
        </div>
      </div>
    </div>
  )
}

export default NotificationsPage