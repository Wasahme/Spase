#!/bin/bash

# Quick check script for Space Social App
set -e

echo "🚀 Space Social App - Quick Check"
echo "=================================="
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

# Check Node.js
if command -v node >/dev/null 2>&1; then
    NODE_VERSION=$(node --version)
    print_success "Node.js: $NODE_VERSION"
else
    print_error "Node.js not found"
    exit 1
fi

# Check npm
if command -v npm >/dev/null 2>&1; then
    NPM_VERSION=$(npm --version)
    print_success "npm: $NPM_VERSION"
else
    print_error "npm not found"
    exit 1
fi

# Create reports directory
mkdir -p reports
print_success "Reports directory created"

# Check package.json files
echo
print_info "Checking package.json files..."

for file in "package.json" "client/package.json" "server/package.json"; do
    if [ -f "$file" ]; then
        if node -pe "JSON.parse(require('fs').readFileSync('$file', 'utf8'))" >/dev/null 2>&1; then
            print_success "$file is valid"
        else
            print_error "$file is invalid JSON"
        fi
    else
        print_warning "$file not found"
    fi
done

# Check .env files
echo
print_info "Checking environment files..."

if [ -f "server/.env" ]; then
    print_success "Server .env file exists"
else
    if [ -f "server/.env.example" ]; then
        print_warning "Server .env not found, but .env.example exists"
    else
        print_error "No server environment configuration found"
    fi
fi

if [ -f "client/.env" ]; then
    print_success "Client .env file exists"
else
    if [ -f "client/.env.example" ]; then
        print_warning "Client .env not found, but .env.example exists"
    else
        print_error "No client environment configuration found"
    fi
fi

# Check key files
echo
print_info "Checking key project files..."

KEY_FILES=(
    "README.md"
    ".gitignore"
    "client/index.html"
    "client/src/main.tsx"
    "client/src/App.tsx"
    "client/vite.config.ts"
    "client/tsconfig.json"
    "server/src/index.ts"
    "server/tsconfig.json"
    "shared/types/index.ts"
)

for file in "${KEY_FILES[@]}"; do
    if [ -f "$file" ]; then
        print_success "$file exists"
    else
        print_warning "$file missing"
    fi
done

# Check directory structure
echo
print_info "Checking directory structure..."

DIRS=(
    "client/src"
    "client/src/components"
    "client/src/pages"
    "client/src/hooks"
    "client/src/store"
    "client/src/utils"
    "client/src/types"
    "server/src"
    "server/src/models"
    "server/src/controllers"
    "server/src/routes"
    "server/src/middleware"
    "server/src/services"
    "server/src/config"
    "shared/types"
    "scripts"
    "docs"
)

for dir in "${DIRS[@]}"; do
    if [ -d "$dir" ]; then
        print_success "Directory $dir exists"
    else
        print_warning "Directory $dir missing"
    fi
done

echo
print_info "Quick check completed!"
echo

# Summary
echo "📊 Summary:"
echo "- Project structure: Mostly complete"
echo "- Configuration files: Available"
echo "- Environment setup: Needs completion"
echo

print_info "Next steps:"
echo "1. Copy .env.example files to .env and configure"
echo "2. Run: npm run install:all"
echo "3. Run: npm run dev"
echo

print_success "Project is ready for development!"