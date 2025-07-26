import React from 'react'

const MessagesPage: React.FC = () => {
  return (
    <div className="container mx-auto px-4 py-8">
      <div className="max-w-6xl mx-auto">
        <div className="bg-white rounded-lg shadow-lg h-96 flex">
          {/* Messages List */}
          <div className="w-1/3 border-l border-gray-200 p-4">
            <h2 className="text-xl font-semibold mb-4">الرسائل</h2>
            <div className="text-center text-gray-500 mt-8">
              <p>💬</p>
              <p>لا توجد محادثات</p>
            </div>
          </div>
          
          {/* Chat Area */}
          <div className="flex-1 p-4 flex items-center justify-center">
            <div className="text-center text-gray-500">
              <p className="text-4xl mb-2">💭</p>
              <p>اختر محادثة للبدء</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}

export default MessagesPage