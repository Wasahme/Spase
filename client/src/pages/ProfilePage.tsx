import React from 'react'

const ProfilePage: React.FC = () => {
  return (
    <div className="container mx-auto px-4 py-8">
      <div className="max-w-4xl mx-auto">
        <div className="bg-white rounded-lg shadow-lg overflow-hidden">
          {/* Cover Photo */}
          <div className="h-48 bg-gradient-to-r from-blue-500 to-purple-600"></div>
          
          {/* Profile Info */}
          <div className="relative px-6 py-4">
            <div className="flex items-center gap-4">
              <div className="w-24 h-24 bg-gray-300 rounded-full -mt-12 border-4 border-white"></div>
              <div className="flex-1">
                <h1 className="text-2xl font-bold text-gray-800">الملف الشخصي</h1>
                <p className="text-gray-600">قيد التطوير...</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}

export default ProfilePage