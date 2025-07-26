import React from 'react'

const HomePage: React.FC = () => {
  return (
    <div className="min-h-screen bg-gray-50">
      <div className="container mx-auto px-4 py-8">
        <div className="text-center">
          <h1 className="text-4xl font-bold text-gray-800 mb-4">
            🚀 مرحباً بك في Space
          </h1>
          <p className="text-xl text-gray-600 mb-8">
            الشبكة الاجتماعية المتقدمة
          </p>
          
          <div className="max-w-2xl mx-auto bg-white rounded-lg shadow-lg p-6">
            <h2 className="text-2xl font-semibold mb-4">ميزات متقدمة قادمة</h2>
            <div className="grid md:grid-cols-2 gap-4 text-right">
              <div className="p-4 bg-blue-50 rounded-lg">
                <h3 className="font-semibold text-blue-800">منشورات ذكية</h3>
                <p className="text-blue-600 text-sm">محتوى مخصص بالذكاء الاصطناعي</p>
              </div>
              <div className="p-4 bg-green-50 rounded-lg">
                <h3 className="font-semibold text-green-800">رسائل فورية</h3>
                <p className="text-green-600 text-sm">تواصل سريع وآمن</p>
              </div>
              <div className="p-4 bg-purple-50 rounded-lg">
                <h3 className="font-semibold text-purple-800">مجموعات ذكية</h3>
                <p className="text-purple-600 text-sm">مجتمعات تفاعلية</p>
              </div>
              <div className="p-4 bg-orange-50 rounded-lg">
                <h3 className="font-semibold text-orange-800">إشعارات مخصصة</h3>
                <p className="text-orange-600 text-sm">تنبيهات ذكية ومفيدة</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}

export default HomePage