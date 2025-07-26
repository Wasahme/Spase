import React from 'react'

const SettingsPage: React.FC = () => {
  return (
    <div className="container mx-auto px-4 py-8">
      <div className="max-w-4xl mx-auto">
        <h1 className="text-3xl font-bold text-gray-800 mb-6">الإعدادات</h1>
        
        <div className="grid md:grid-cols-2 gap-6">
          {/* Account Settings */}
          <div className="bg-white rounded-lg shadow-md p-6">
            <h2 className="text-xl font-semibold mb-4 flex items-center gap-2">
              👤 إعدادات الحساب
            </h2>
            <div className="space-y-3">
              <div className="flex justify-between items-center">
                <span>تغيير كلمة المرور</span>
                <button className="text-blue-600 hover:underline">تعديل</button>
              </div>
              <div className="flex justify-between items-center">
                <span>البريد الإلكتروني</span>
                <button className="text-blue-600 hover:underline">تعديل</button>
              </div>
              <div className="flex justify-between items-center">
                <span>رقم الهاتف</span>
                <button className="text-blue-600 hover:underline">إضافة</button>
              </div>
            </div>
          </div>

          {/* Privacy Settings */}
          <div className="bg-white rounded-lg shadow-md p-6">
            <h2 className="text-xl font-semibold mb-4 flex items-center gap-2">
              🔒 إعدادات الخصوصية
            </h2>
            <div className="space-y-3">
              <div className="flex justify-between items-center">
                <span>من يراني</span>
                <select className="border rounded px-2 py-1">
                  <option>الجميع</option>
                  <option>الأصدقاء</option>
                  <option>لا أحد</option>
                </select>
              </div>
              <div className="flex justify-between items-center">
                <span>الرسائل</span>
                <select className="border rounded px-2 py-1">
                  <option>الجميع</option>
                  <option>الأصدقاء</option>
                  <option>لا أحد</option>
                </select>
              </div>
            </div>
          </div>

          {/* Notification Settings */}
          <div className="bg-white rounded-lg shadow-md p-6">
            <h2 className="text-xl font-semibold mb-4 flex items-center gap-2">
              🔔 إعدادات الإشعارات
            </h2>
            <div className="space-y-3">
              <div className="flex justify-between items-center">
                <span>إشعارات الرسائل</span>
                <input type="checkbox" defaultChecked className="w-4 h-4" />
              </div>
              <div className="flex justify-between items-center">
                <span>إشعارات الإعجابات</span>
                <input type="checkbox" defaultChecked className="w-4 h-4" />
              </div>
              <div className="flex justify-between items-center">
                <span>إشعارات التعليقات</span>
                <input type="checkbox" defaultChecked className="w-4 h-4" />
              </div>
            </div>
          </div>

          {/* App Settings */}
          <div className="bg-white rounded-lg shadow-md p-6">
            <h2 className="text-xl font-semibold mb-4 flex items-center gap-2">
              ⚙️ إعدادات التطبيق
            </h2>
            <div className="space-y-3">
              <div className="flex justify-between items-center">
                <span>السمة</span>
                <select className="border rounded px-2 py-1">
                  <option>فاتح</option>
                  <option>داكن</option>
                  <option>تلقائي</option>
                </select>
              </div>
              <div className="flex justify-between items-center">
                <span>اللغة</span>
                <select className="border rounded px-2 py-1">
                  <option>العربية</option>
                  <option>English</option>
                </select>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}

export default SettingsPage