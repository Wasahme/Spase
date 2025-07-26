#!/bin/bash

# Space Social App - Setup Script
echo "🚀 Space Social App - Setup"
echo "==========================="
echo

# Colors
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

# Helper functions
print_success() {
    echo -e "${GREEN}✅ $1${NC}"
}

print_error() {
    echo -e "${RED}❌ $1${NC}"
}

print_warning() {
    echo -e "${YELLOW}⚠️ $1${NC}"
}

print_info() {
    echo -e "${BLUE}ℹ️ $1${NC}"
}

# Step 1: Copy environment files
echo "📋 Step 1: Setting up environment files"
echo "======================================="

if [ -f "server/.env.example" ] && [ ! -f "server/.env" ]; then
    cp server/.env.example server/.env
    print_success "Created server/.env from example"
else
    print_info "Server .env already exists or no example found"
fi

if [ -f "client/.env.example" ] && [ ! -f "client/.env" ]; then
    cp client/.env.example client/.env
    print_success "Created client/.env from example"
else
    print_info "Client .env already exists or no example found"
fi

echo

# Step 2: Install dependencies
echo "📦 Step 2: Installing dependencies"
echo "=================================="

print_info "Installing root dependencies..."
npm install --silent

print_info "Installing client dependencies..."
cd client && npm install --silent && cd ..

print_info "Installing server dependencies..."
cd server && npm install --silent && cd ..

print_success "All dependencies installed!"
echo

# Step 3: Create missing directories
echo "📁 Step 3: Creating missing directories"
echo "======================================="

DIRS=(
    "client/public/icons"
    "server/uploads"
    "server/logs"
    "reports"
    "docs/api"
    "docs/guides"
)

for dir in "${DIRS[@]}"; do
    if [ ! -d "$dir" ]; then
        mkdir -p "$dir"
        print_success "Created directory: $dir"
    else
        print_info "Directory already exists: $dir"
    fi
done

echo

# Step 4: Create basic component stubs
echo "🧩 Step 4: Creating basic component stubs"
echo "========================================="

# Create basic stub files if they don't exist
create_stub_file() {
    local file=$1
    local content=$2
    
    if [ ! -f "$file" ]; then
        echo "$content" > "$file"
        print_success "Created stub: $file"
    else
        print_info "File already exists: $file"
    fi
}

# Basic component stubs
create_stub_file "client/src/components/UI/LoadingScreen.tsx" "import React from 'react'

const LoadingScreen: React.FC = () => {
  return (
    <div className=\"flex items-center justify-center min-h-screen\">
      <div className=\"animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600\"></div>
    </div>
  )
}

export default LoadingScreen"

create_stub_file "client/src/components/UI/ErrorBoundary.tsx" "import React, { Component, ReactNode } from 'react'

interface Props {
  children: ReactNode
}

interface State {
  hasError: boolean
}

class ErrorBoundary extends Component<Props, State> {
  constructor(props: Props) {
    super(props)
    this.state = { hasError: false }
  }

  static getDerivedStateFromError(): State {
    return { hasError: true }
  }

  render() {
    if (this.state.hasError) {
      return (
        <div className=\"flex items-center justify-center min-h-screen\">
          <div className=\"text-center\">
            <h2 className=\"text-xl font-semibold mb-2\">حدث خطأ غير متوقع</h2>
            <button 
              className=\"btn btn-primary\"
              onClick={() => window.location.reload()}
            >
              إعادة تحميل الصفحة
            </button>
          </div>
        </div>
      )
    }

    return this.props.children
  }
}

export default ErrorBoundary"

create_stub_file "client/src/components/UI/OfflineNotice.tsx" "import React from 'react'

const OfflineNotice: React.FC = () => {
  return (
    <div className=\"bg-orange-500 text-white px-4 py-2 text-center text-sm\">
      ⚠️ لا يوجد اتصال بالإنترنت. بعض الميزات قد لا تعمل بشكل صحيح.
    </div>
  )
}

export default OfflineNotice"

# Basic page stubs
create_stub_file "client/src/pages/LoginPage.tsx" "import React from 'react'

const LoginPage: React.FC = () => {
  return (
    <div className=\"min-h-screen flex items-center justify-center bg-gray-50\">
      <div className=\"max-w-md w-full space-y-8\">
        <div className=\"text-center\">
          <h2 className=\"text-3xl font-bold\">تسجيل الدخول</h2>
        </div>
        <form className=\"space-y-6\">
          <input
            type=\"email\"
            placeholder=\"البريد الإلكتروني\"
            className=\"input\"
          />
          <input
            type=\"password\"
            placeholder=\"كلمة المرور\"
            className=\"input\"
          />
          <button type=\"submit\" className=\"btn btn-primary w-full\">
            دخول
          </button>
        </form>
      </div>
    </div>
  )
}

export default LoginPage"

create_stub_file "client/src/pages/RegisterPage.tsx" "import React from 'react'

const RegisterPage: React.FC = () => {
  return (
    <div className=\"min-h-screen flex items-center justify-center bg-gray-50\">
      <div className=\"max-w-md w-full space-y-8\">
        <div className=\"text-center\">
          <h2 className=\"text-3xl font-bold\">إنشاء حساب جديد</h2>
        </div>
        <form className=\"space-y-6\">
          <input
            type=\"text\"
            placeholder=\"الاسم الكامل\"
            className=\"input\"
          />
          <input
            type=\"email\"
            placeholder=\"البريد الإلكتروني\"
            className=\"input\"
          />
          <input
            type=\"password\"
            placeholder=\"كلمة المرور\"
            className=\"input\"
          />
          <button type=\"submit\" className=\"btn btn-primary w-full\">
            إنشاء حساب
          </button>
        </form>
      </div>
    </div>
  )
}

export default RegisterPage"

# Create basic hooks and services
create_stub_file "client/src/hooks/useAuth.ts" "import { useState } from 'react'

export const useAuth = () => {
  const [user, setUser] = useState(null)
  const [isLoading, setIsLoading] = useState(false)

  const initializeAuth = async () => {
    setIsLoading(true)
    // TODO: Implement auth initialization
    setIsLoading(false)
  }

  return { user, isLoading, initializeAuth }
}"

create_stub_file "client/src/hooks/useTheme.ts" "import { useState } from 'react'

export const useTheme = () => {
  const [theme, setTheme] = useState('light')

  const initializeTheme = async () => {
    // TODO: Implement theme initialization
  }

  return { theme, setTheme, initializeTheme }
}"

create_stub_file "client/src/hooks/useOnlineStatus.ts" "import { useState, useEffect } from 'react'

export const useOnlineStatus = () => {
  const [isOnline, setIsOnline] = useState(navigator.onLine)

  useEffect(() => {
    const handleOnline = () => setIsOnline(true)
    const handleOffline = () => setIsOnline(false)

    window.addEventListener('online', handleOnline)
    window.addEventListener('offline', handleOffline)

    return () => {
      window.removeEventListener('online', handleOnline)
      window.removeEventListener('offline', handleOffline)
    }
  }, [])

  return isOnline
}"

# Create basic server files
create_stub_file "server/src/config/cloudinary.ts" "export const configureCloudinary = () => {
  // TODO: Configure Cloudinary
  console.log('Cloudinary configuration loaded')
}"

create_stub_file "server/src/config/passport.ts" "export const configurePassport = () => {
  // TODO: Configure Passport strategies
  console.log('Passport configuration loaded')
}"

echo

# Step 5: Provide final instructions
echo "🎉 Setup completed!"
echo "=================="

print_success "Project setup is complete!"
echo

print_info "Next steps to start development:"
echo "1. Configure your environment variables in .env files"
echo "2. Update database connection string"
echo "3. Add your API keys (Cloudinary, OAuth, etc.)"
echo "4. Run: npm run dev"
echo

print_info "Useful commands:"
echo "- npm run dev          # Start development servers"
echo "- npm run build        # Build for production"
echo "- npm run test         # Run tests"
echo "- npm run lint         # Check code quality"
echo

print_warning "Don't forget to:"
echo "- Set up your MongoDB database"
echo "- Configure Redis (optional)"
echo "- Add your OAuth app credentials"
echo "- Set up Cloudinary for media uploads"
echo

print_success "Happy coding! 🚀"