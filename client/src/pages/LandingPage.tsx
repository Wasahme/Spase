import React from 'react'
import { Link } from 'react-router-dom'

const LandingPage: React.FC = () => {
  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-600 via-purple-600 to-blue-800">
      {/* Header */}
      <header className="container mx-auto px-4 py-6">
        <nav className="flex items-center justify-between">
          <div className="flex items-center gap-2">
            <div className="w-10 h-10 bg-white/20 backdrop-blur-sm rounded-lg flex items-center justify-center text-white text-xl font-bold">
              🚀
            </div>
            <span className="text-white text-xl font-bold">Space</span>
          </div>
          <div className="flex items-center gap-4">
            <Link 
              to="/login" 
              className="text-white hover:text-blue-200 transition-colors px-4 py-2 rounded-lg hover:bg-white/10"
            >
              تسجيل الدخول
            </Link>
            <Link 
              to="/register" 
              className="bg-white text-blue-600 hover:bg-blue-50 transition-colors px-6 py-2 rounded-lg font-medium"
            >
              إنشاء حساب
            </Link>
          </div>
        </nav>
      </header>

      {/* Hero Section */}
      <main className="container mx-auto px-4 py-16">
        <div className="text-center mb-16">
          <h1 className="text-5xl md:text-7xl font-bold text-white mb-6">
            مستقبل التواصل
            <br />
            <span className="bg-gradient-to-r from-yellow-400 to-orange-500 bg-clip-text text-transparent">
              الاجتماعي
            </span>
          </h1>
          <p className="text-xl md:text-2xl text-blue-100 mb-8 max-w-3xl mx-auto leading-relaxed">
            انضم إلى Space، الشبكة الاجتماعية المتقدمة التي تجمع بين الذكاء الاصطناعي والتفاعل الإنساني لتقدم لك تجربة تواصل لا مثيل لها
          </p>
          <div className="flex flex-col sm:flex-row gap-4 justify-center items-center">
            <Link 
              to="/register" 
              className="bg-gradient-to-r from-orange-500 to-pink-600 text-white px-8 py-4 rounded-xl font-semibold text-lg hover:shadow-lg transform hover:scale-105 transition-all duration-200"
            >
              ابدأ رحلتك الآن
            </Link>
            <button className="text-white border-2 border-white/30 px-8 py-4 rounded-xl font-semibold text-lg hover:bg-white/10 transition-all duration-200">
              شاهد العرض التوضيحي
            </button>
          </div>
        </div>

        {/* Features Grid */}
        <div className="grid md:grid-cols-3 gap-8 mb-16">
          <div className="bg-white/10 backdrop-blur-sm rounded-xl p-6 text-center">
            <div className="w-16 h-16 bg-gradient-to-r from-blue-500 to-purple-600 rounded-full flex items-center justify-center mx-auto mb-4 text-2xl">
              🤖
            </div>
            <h3 className="text-xl font-semibold text-white mb-3">ذكاء اصطناعي متقدم</h3>
            <p className="text-blue-100">
              اكتشف محتوى مخصص لك، واحصل على اقتراحات ذكية، وتفاعل مع مساعد شخصي يفهم احتياجاتك
            </p>
          </div>
          
          <div className="bg-white/10 backdrop-blur-sm rounded-xl p-6 text-center">
            <div className="w-16 h-16 bg-gradient-to-r from-green-500 to-teal-600 rounded-full flex items-center justify-center mx-auto mb-4 text-2xl">
              🔒
            </div>
            <h3 className="text-xl font-semibold text-white mb-3">خصوصية وأمان</h3>
            <p className="text-blue-100">
              بياناتك في أمان تام مع تشفير متقدم وإعدادات خصوصية شاملة تمنحك التحكم الكامل
            </p>
          </div>
          
          <div className="bg-white/10 backdrop-blur-sm rounded-xl p-6 text-center">
            <div className="w-16 h-16 bg-gradient-to-r from-orange-500 to-red-600 rounded-full flex items-center justify-center mx-auto mb-4 text-2xl">
              ⚡
            </div>
            <h3 className="text-xl font-semibold text-white mb-3">سرعة وأداء</h3>
            <p className="text-blue-100">
              تجربة سريعة وسلسة مع تحميل فوري للمحتوى وأداء محسن على جميع الأجهزة
            </p>
          </div>
        </div>

        {/* Stats Section */}
        <div className="bg-white/5 backdrop-blur-sm rounded-2xl p-8 mb-16">
          <div className="grid md:grid-cols-4 gap-8 text-center">
            <div>
              <div className="text-4xl font-bold text-white mb-2">1M+</div>
              <div className="text-blue-200">مستخدم نشط</div>
            </div>
            <div>
              <div className="text-4xl font-bold text-white mb-2">50M+</div>
              <div className="text-blue-200">منشور يومياً</div>
            </div>
            <div>
              <div className="text-4xl font-bold text-white mb-2">99.9%</div>
              <div className="text-blue-200">وقت التشغيل</div>
            </div>
            <div>
              <div className="text-4xl font-bold text-white mb-2">150+</div>
              <div className="text-blue-200">دولة حول العالم</div>
            </div>
          </div>
        </div>

        {/* Call to Action */}
        <div className="text-center">
          <h2 className="text-3xl md:text-4xl font-bold text-white mb-4">
            جاهز لتجربة مختلفة؟
          </h2>
          <p className="text-blue-100 text-lg mb-8">
            انضم إلى ملايين المستخدمين الذين اختاروا Space كمنصة التواصل المفضلة لديهم
          </p>
          <Link 
            to="/register" 
            className="inline-block bg-gradient-to-r from-purple-600 to-blue-600 text-white px-12 py-4 rounded-xl font-semibold text-lg hover:shadow-lg transform hover:scale-105 transition-all duration-200"
          >
            انضم إلى Space الآن
          </Link>
        </div>
      </main>

      {/* Footer */}
      <footer className="container mx-auto px-4 py-8 mt-16 border-t border-white/20">
        <div className="text-center text-blue-200">
          <p>&copy; 2024 Space. جميع الحقوق محفوظة.</p>
          <div className="flex justify-center gap-6 mt-4">
            <a href="#" className="hover:text-white transition-colors">الشروط</a>
            <a href="#" className="hover:text-white transition-colors">الخصوصية</a>
            <a href="#" className="hover:text-white transition-colors">الدعم</a>
            <a href="#" className="hover:text-white transition-colors">المدونة</a>
          </div>
        </div>
      </footer>
    </div>
  )
}

export default LandingPage