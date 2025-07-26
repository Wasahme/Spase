// Development tools for Space Social App

export const setupDevTools = () => {
  if (import.meta.env.DEV) {
    console.log('🛠️ Development tools loaded')
    
    // Add global development helpers
    ;(window as any).__SPACE_DEV__ = {
      // Environment info
      env: import.meta.env,
      
      // Performance helpers
      performance: {
        mark: (name: string) => performance.mark(name),
        measure: (name: string, start: string, end?: string) => 
          performance.measure(name, start, end),
        clearMarks: () => performance.clearMarks(),
        clearMeasures: () => performance.clearMeasures(),
        getEntries: () => performance.getEntries()
      },
      
      // Component inspection
      inspect: {
        props: (component: any) => console.table(component.props),
        state: (component: any) => console.table(component.state),
        context: (component: any) => console.log(component.context)
      },
      
      // Network debugging
      network: {
        logRequests: true,
        logResponses: true,
        logErrors: true
      },
      
      // Feature flags for testing
      features: {
        darkMode: true,
        notifications: true,
        realTimeChat: true,
        aiFeatures: true
      },
      
      // Development utilities
      utils: {
        clearStorage: () => {
          localStorage.clear()
          sessionStorage.clear()
          console.log('✅ Storage cleared')
        },
        
        mockUser: () => ({
          id: 'dev-user-123',
          username: 'developer',
          email: 'dev@space-social.app',
          displayName: 'مطور التطبيق',
          avatar: '',
          isVerified: true
        }),
        
        generateTestData: () => {
          console.log('📊 Generating test data...')
          // TODO: Generate test posts, users, etc.
        },
        
        enableDebugMode: () => {
          console.log('🐛 Debug mode enabled')
          localStorage.setItem('SPACE_DEBUG', 'true')
        },
        
        disableDebugMode: () => {
          console.log('🐛 Debug mode disabled')
          localStorage.removeItem('SPACE_DEBUG')
        }
      }
    }
    
    // Log welcome message
    console.log(`
    🚀 Space Social App - Development Mode
    ====================================
    
    Available dev tools: window.__SPACE_DEV__
    
    Quick commands:
    - __SPACE_DEV__.utils.clearStorage()
    - __SPACE_DEV__.utils.enableDebugMode()
    - __SPACE_DEV__.utils.mockUser()
    - __SPACE_DEV__.performance.mark('test')
    
    Environment: ${import.meta.env.MODE}
    API URL: ${import.meta.env.VITE_API_URL}
    Socket URL: ${import.meta.env.VITE_SOCKET_URL}
    `)
    
    // Add CSS for development indicators
    const devStyles = document.createElement('style')
    devStyles.textContent = `
      /* Development indicator */
      body::after {
        content: 'DEV';
        position: fixed;
        top: 10px;
        left: 10px;
        background: #ff6b6b;
        color: white;
        padding: 4px 8px;
        border-radius: 4px;
        font-size: 12px;
        font-weight: bold;
        z-index: 9999;
        pointer-events: none;
      }
      
      /* Debug borders (enabled with debug mode) */
      body.debug-mode * {
        outline: 1px solid rgba(255, 0, 0, 0.1);
      }
      
      body.debug-mode *:hover {
        outline: 1px solid rgba(255, 0, 0, 0.3);
      }
    `
    document.head.appendChild(devStyles)
    
    // Enable debug mode if flag is set
    if (localStorage.getItem('SPACE_DEBUG') === 'true') {
      document.body.classList.add('debug-mode')
      console.log('🐛 Debug mode is active')
    }
    
    // Performance monitoring
    const observePerformance = () => {
      if ('PerformanceObserver' in window) {
        const observer = new PerformanceObserver((list) => {
          const entries = list.getEntries()
          entries.forEach((entry) => {
            if (entry.entryType === 'measure') {
              console.log(`⏱️ ${entry.name}: ${entry.duration.toFixed(2)}ms`)
            }
          })
        })
        
        observer.observe({ entryTypes: ['measure', 'navigation'] })
      }
    }
    
    observePerformance()
  }
}

// Hot reload indicator
if (import.meta.hot) {
  import.meta.hot.on('vite:beforeUpdate', () => {
    console.log('🔄 Hot reloading...')
  })
  
  import.meta.hot.on('vite:afterUpdate', () => {
    console.log('✅ Hot reload complete')
  })
}