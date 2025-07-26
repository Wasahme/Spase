#!/bin/bash

# Space Social App - Comprehensive Build & Check Script
# This script performs comprehensive testing, building, and analysis

set -e  # Exit on any error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
PURPLE='\033[0;35m'
CYAN='\033[0;36m'
NC='\033[0m' # No Color

# Emoji for better visual feedback
CHECK_MARK="✅"
CROSS_MARK="❌"
WARNING="⚠️"
INFO="ℹ️"
ROCKET="🚀"
GEAR="⚙️"
MAGNIFYING_GLASS="🔍"
SHIELD="🛡️"
CHART="📊"

# Global variables
ERRORS=0
WARNINGS=0
BUILD_DIR="build"
REPORTS_DIR="reports"
LOG_FILE="build-check.log"

# Function to print colored output
print_status() {
    local color=$1
    local icon=$2
    local message=$3
    echo -e "${color}${icon} ${message}${NC}"
}

print_success() {
    print_status $GREEN $CHECK_MARK "$1"
}

print_error() {
    print_status $RED $CROSS_MARK "$1"
    ((ERRORS++))
}

print_warning() {
    print_status $YELLOW $WARNING "$1"
    ((WARNINGS++))
}

print_info() {
    print_status $BLUE $INFO "$1"
}

print_header() {
    echo
    echo -e "${PURPLE}================================================${NC}"
    echo -e "${PURPLE} $1${NC}"
    echo -e "${PURPLE}================================================${NC}"
    echo
}

# Function to check if a command exists
command_exists() {
    command -v "$1" >/dev/null 2>&1
}

# Function to check prerequisites
check_prerequisites() {
    print_header "${GEAR} Checking Prerequisites"
    
    local prerequisites_ok=true
    
    # Check Node.js
    if command_exists node; then
        local node_version=$(node --version)
        print_success "Node.js version: $node_version"
        
        # Check if version is >= 18
        local major_version=$(echo $node_version | cut -d'.' -f1 | cut -d'v' -f2)
        if [ "$major_version" -lt 18 ]; then
            print_error "Node.js version must be >= 18.0.0"
            prerequisites_ok=false
        fi
    else
        print_error "Node.js is not installed"
        prerequisites_ok=false
    fi
    
    # Check npm
    if command_exists npm; then
        local npm_version=$(npm --version)
        print_success "npm version: $npm_version"
    else
        print_error "npm is not installed"
        prerequisites_ok=false
    fi
    
    # Check Git
    if command_exists git; then
        print_success "Git is available"
    else
        print_warning "Git is not available (optional)"
    fi
    
    # Check MongoDB (optional for local development)
    if command_exists mongod; then
        print_success "MongoDB is available"
    else
        print_warning "MongoDB not found locally (using remote DB)"
    fi
    
    # Check Redis (optional for local development)
    if command_exists redis-server; then
        print_success "Redis is available"
    else
        print_warning "Redis not found locally (using remote Redis)"
    fi
    
    if [ "$prerequisites_ok" = false ]; then
        print_error "Prerequisites check failed"
        exit 1
    fi
    
    print_success "All prerequisites satisfied"
}

# Function to create necessary directories
create_directories() {
    print_header "${GEAR} Creating Directories"
    
    mkdir -p $REPORTS_DIR
    mkdir -p logs
    mkdir -p client/public
    mkdir -p server/dist
    mkdir -p server/uploads
    
    print_success "Directories created successfully"
}

# Function to install dependencies
install_dependencies() {
    print_header "${GEAR} Installing Dependencies"
    
    print_info "Installing root dependencies..."
    npm install --silent
    
    print_info "Installing client dependencies..."
    cd client && npm install --silent && cd ..
    
    print_info "Installing server dependencies..."
    cd server && npm install --silent && cd ..
    
    print_success "All dependencies installed successfully"
}

# Function to run linting
run_linting() {
    print_header "${MAGNIFYING_GLASS} Running Code Quality Checks"
    
    print_info "Linting client code..."
    cd client
    if npm run lint 2>&1 | tee ../$REPORTS_DIR/client-lint.log; then
        print_success "Client linting passed"
    else
        print_warning "Client linting found issues (see reports/client-lint.log)"
    fi
    cd ..
    
    print_info "Linting server code..."
    cd server
    if npm run lint 2>&1 | tee ../$REPORTS_DIR/server-lint.log; then
        print_success "Server linting passed"
    else
        print_warning "Server linting found issues (see reports/server-lint.log)"
    fi
    cd ..
}

# Function to run type checking
run_type_checking() {
    print_header "${MAGNIFYING_GLASS} Running TypeScript Type Checking"
    
    print_info "Type checking client..."
    cd client
    if npm run type-check 2>&1 | tee ../$REPORTS_DIR/client-typecheck.log; then
        print_success "Client type checking passed"
    else
        print_error "Client type checking failed (see reports/client-typecheck.log)"
    fi
    cd ..
    
    print_info "Type checking server..."
    cd server
    if npm run type-check 2>&1 | tee ../$REPORTS_DIR/server-typecheck.log; then
        print_success "Server type checking passed"
    else
        print_error "Server type checking failed (see reports/server-typecheck.log)"
    fi
    cd ..
}

# Function to run security audit
run_security_audit() {
    print_header "${SHIELD} Running Security Audit"
    
    print_info "Auditing root dependencies..."
    npm audit --audit-level=high 2>&1 | tee $REPORTS_DIR/root-audit.log || print_warning "Root dependencies have security issues"
    
    print_info "Auditing client dependencies..."
    cd client
    npm audit --audit-level=high 2>&1 | tee ../$REPORTS_DIR/client-audit.log || print_warning "Client dependencies have security issues"
    cd ..
    
    print_info "Auditing server dependencies..."
    cd server
    npm audit --audit-level=high 2>&1 | tee ../$REPORTS_DIR/server-audit.log || print_warning "Server dependencies have security issues"
    cd ..
    
    print_success "Security audit completed"
}

# Function to run tests
run_tests() {
    print_header "${MAGNIFYING_GLASS} Running Tests"
    
    print_info "Running client tests..."
    cd client
    if npm test 2>&1 | tee ../$REPORTS_DIR/client-tests.log; then
        print_success "Client tests passed"
    else
        print_error "Client tests failed (see reports/client-tests.log)"
    fi
    cd ..
    
    print_info "Running server tests..."
    cd server
    if npm test 2>&1 | tee ../$REPORTS_DIR/server-tests.log; then
        print_success "Server tests passed"
    else
        print_error "Server tests failed (see reports/server-tests.log)"
    fi
    cd ..
}

# Function to build applications
build_applications() {
    print_header "${ROCKET} Building Applications"
    
    print_info "Building client application..."
    cd client
    if npm run build 2>&1 | tee ../$REPORTS_DIR/client-build.log; then
        print_success "Client build completed successfully"
        
        # Check build size
        if [ -d "dist" ] || [ -d "build" ]; then
            local build_dir="dist"
            [ ! -d "dist" ] && build_dir="build"
            local build_size=$(du -sh $build_dir | cut -f1)
            print_info "Client build size: $build_size"
            
            # Warn if build is too large
            local size_num=$(echo $build_size | sed 's/[^0-9.]//g')
            local size_unit=$(echo $build_size | sed 's/[0-9.]//g')
            if [[ "$size_unit" == "M" && $(echo "$size_num > 50" | bc -l) == "1" ]] || [[ "$size_unit" == "G" ]]; then
                print_warning "Client build size is quite large ($build_size)"
            fi
        fi
    else
        print_error "Client build failed (see reports/client-build.log)"
    fi
    cd ..
    
    print_info "Building server application..."
    cd server
    if npm run build 2>&1 | tee ../$REPORTS_DIR/server-build.log; then
        print_success "Server build completed successfully"
    else
        print_error "Server build failed (see reports/server-build.log)"
    fi
    cd ..
}

# Function to analyze bundle size
analyze_bundle() {
    print_header "${CHART} Analyzing Bundle Size"
    
    cd client
    if command_exists npx && npm run analyze > /dev/null 2>&1; then
        print_info "Running bundle analyzer..."
        npm run analyze 2>&1 | tee ../$REPORTS_DIR/bundle-analysis.log
        print_success "Bundle analysis completed"
    else
        print_warning "Bundle analyzer not available"
    fi
    cd ..
}

# Function to check environment files
check_environment() {
    print_header "${MAGNIFYING_GLASS} Checking Environment Configuration"
    
    # Check server environment
    if [ ! -f "server/.env" ]; then
        if [ -f "server/.env.example" ]; then
            print_warning "server/.env not found, copying from example"
            cp server/.env.example server/.env
        else
            print_error "server/.env.example not found"
        fi
    else
        print_success "Server environment file exists"
    fi
    
    # Check client environment
    if [ ! -f "client/.env" ]; then
        if [ -f "client/.env.example" ]; then
            print_warning "client/.env not found, copying from example"
            cp client/.env.example client/.env
        else
            print_error "client/.env.example not found"
        fi
    else
        print_success "Client environment file exists"
    fi
}

# Function to validate package.json files
validate_package_json() {
    print_header "${MAGNIFYING_GLASS} Validating Package.json Files"
    
    local files=("package.json" "client/package.json" "server/package.json")
    
    for file in "${files[@]}"; do
        if [ -f "$file" ]; then
            if node -pe "JSON.parse(require('fs').readFileSync('$file', 'utf8'))" > /dev/null 2>&1; then
                print_success "$file is valid"
            else
                print_error "$file is invalid JSON"
            fi
        else
            print_error "$file not found"
        fi
    done
}

# Function to check for common issues
check_common_issues() {
    print_header "${MAGNIFYING_GLASS} Checking for Common Issues"
    
    # Check for node_modules in git
    if [ -f ".gitignore" ]; then
        if grep -q "node_modules" .gitignore; then
            print_success "node_modules is properly ignored in git"
        else
            print_warning "node_modules should be added to .gitignore"
        fi
    else
        print_warning ".gitignore file not found"
    fi
    
    # Check for sensitive files
    local sensitive_files=("server/.env" "client/.env" "*.key" "*.pem")
    for pattern in "${sensitive_files[@]}"; do
        if find . -name "$pattern" -not -path "./node_modules/*" | grep -q .; then
            if [ -f ".gitignore" ] && grep -q "$pattern" .gitignore; then
                print_success "Sensitive files ($pattern) are properly ignored"
            else
                print_warning "Sensitive files ($pattern) should be added to .gitignore"
            fi
        fi
    done
    
    # Check for large files
    print_info "Checking for large files..."
    find . -type f -size +10M -not -path "./node_modules/*" -not -path "./.git/*" | while read file; do
        print_warning "Large file found: $file ($(du -h "$file" | cut -f1))"
    done
}

# Function to generate final report
generate_report() {
    print_header "${CHART} Generating Final Report"
    
    local report_file="$REPORTS_DIR/build-report.md"
    
    cat > $report_file << EOF
# Space Social App - Build Report

Generated on: $(date)

## Summary
- **Errors**: $ERRORS
- **Warnings**: $WARNINGS
- **Status**: $([ $ERRORS -eq 0 ] && echo "✅ SUCCESS" || echo "❌ FAILED")

## Environment
- Node.js: $(node --version 2>/dev/null || echo "Not installed")
- npm: $(npm --version 2>/dev/null || echo "Not installed")
- OS: $(uname -s)

## Build Results

### Client Application
- Linting: $([ -f "$REPORTS_DIR/client-lint.log" ] && echo "📄 Available" || echo "❌ Not run")
- Type Checking: $([ -f "$REPORTS_DIR/client-typecheck.log" ] && echo "📄 Available" || echo "❌ Not run")
- Tests: $([ -f "$REPORTS_DIR/client-tests.log" ] && echo "📄 Available" || echo "❌ Not run")
- Build: $([ -f "$REPORTS_DIR/client-build.log" ] && echo "📄 Available" || echo "❌ Not run")

### Server Application
- Linting: $([ -f "$REPORTS_DIR/server-lint.log" ] && echo "📄 Available" || echo "❌ Not run")
- Type Checking: $([ -f "$REPORTS_DIR/server-typecheck.log" ] && echo "📄 Available" || echo "❌ Not run")
- Tests: $([ -f "$REPORTS_DIR/server-tests.log" ] && echo "📄 Available" || echo "❌ Not run")
- Build: $([ -f "$REPORTS_DIR/server-build.log" ] && echo "📄 Available" || echo "❌ Not run")

### Security
- Root Audit: $([ -f "$REPORTS_DIR/root-audit.log" ] && echo "📄 Available" || echo "❌ Not run")
- Client Audit: $([ -f "$REPORTS_DIR/client-audit.log" ] && echo "📄 Available" || echo "❌ Not run")
- Server Audit: $([ -f "$REPORTS_DIR/server-audit.log" ] && echo "📄 Available" || echo "❌ Not run")

## Recommendations

$([ $ERRORS -gt 0 ] && echo "### Critical Issues
Please fix all errors before proceeding to production." || echo "### Status: Ready for Production
All critical checks have passed successfully.")

$([ $WARNINGS -gt 0 ] && echo "
### Warnings
Please review and address warnings when possible to improve code quality." || echo "")

## Files Generated
EOF

    # List all generated files
    ls -la $REPORTS_DIR >> $report_file
    
    print_success "Build report generated: $report_file"
}

# Function to cleanup temporary files
cleanup() {
    print_header "${GEAR} Cleaning Up"
    
    # Remove temporary files if any
    find . -name "*.tmp" -delete 2>/dev/null || true
    find . -name ".DS_Store" -delete 2>/dev/null || true
    
    print_success "Cleanup completed"
}

# Main execution function
main() {
    echo
    echo -e "${CYAN}╔════════════════════════════════════════════════════════════╗${NC}"
    echo -e "${CYAN}║                                                            ║${NC}"
    echo -e "${CYAN}║        🚀 Space Social App - Comprehensive Check 🚀        ║${NC}"
    echo -e "${CYAN}║                                                            ║${NC}"
    echo -e "${CYAN}║     تطبيق شبكة اجتماعية متقدم - فحص شامل للبيلد           ║${NC}"
    echo -e "${CYAN}║                                                            ║${NC}"
    echo -e "${CYAN}╚════════════════════════════════════════════════════════════╝${NC}"
    echo
    
    # Record start time
    local start_time=$(date +%s)
    
    # Execute all checks
    check_prerequisites
    create_directories
    check_environment
    validate_package_json
    install_dependencies
    run_linting
    run_type_checking
    run_security_audit
    run_tests
    build_applications
    analyze_bundle
    check_common_issues
    generate_report
    cleanup
    
    # Calculate execution time
    local end_time=$(date +%s)
    local duration=$((end_time - start_time))
    local minutes=$((duration / 60))
    local seconds=$((duration % 60))
    
    # Final summary
    echo
    print_header "${CHART} Final Summary"
    echo -e "${BLUE}⏱️  Total execution time: ${minutes}m ${seconds}s${NC}"
    echo -e "${BLUE}📊 Errors: $ERRORS${NC}"
    echo -e "${BLUE}⚠️  Warnings: $WARNINGS${NC}"
    echo
    
    if [ $ERRORS -eq 0 ]; then
        echo -e "${GREEN}🎉 BUILD SUCCESSFUL! 🎉${NC}"
        echo -e "${GREEN}The application is ready for deployment.${NC}"
        echo
        print_info "Next steps:"
        echo -e "  ${BLUE}• Review warnings in reports/ directory${NC}"
        echo -e "  ${BLUE}• Run: npm start (to start the application)${NC}"
        echo -e "  ${BLUE}• Run: npm run deploy (to deploy to production)${NC}"
        echo
        exit 0
    else
        echo -e "${RED}💥 BUILD FAILED! 💥${NC}"
        echo -e "${RED}Please fix the errors above before proceeding.${NC}"
        echo
        print_info "Check the following files for details:"
        echo -e "  ${BLUE}• reports/build-report.md (comprehensive report)${NC}"
        echo -e "  ${BLUE}• reports/*.log (detailed logs)${NC}"
        echo
        exit 1
    fi
}

# Trap to ensure cleanup on exit
trap cleanup EXIT

# Run main function
main "$@"