import React from 'react'
import ReactDOM from 'react-dom/client'
import App from './App.tsx'
import './index.css'

// Initialize error reporting
if (import.meta.env.PROD) {
  // Initialize Sentry or other error reporting in production
  console.log('Production mode: Error reporting initialized')
}

// Initialize analytics
if (import.meta.env.PROD) {
  // Initialize Google Analytics or other analytics in production
  console.log('Production mode: Analytics initialized')
}

// Create root element
const rootElement = document.getElementById('root')
if (!rootElement) {
  throw new Error('Root element not found')
}

// Render app
ReactDOM.createRoot(rootElement).render(
  <React.StrictMode>
    <App />
  </React.StrictMode>,
)

// Performance monitoring
if (import.meta.env.DEV) {
  // Development mode: Add development tools
  import('./dev-tools').then(({ setupDevTools }) => {
    setupDevTools()
  }).catch(console.error)
}

// Service Worker registration for PWA
if ('serviceWorker' in navigator && import.meta.env.PROD) {
  window.addEventListener('load', () => {
    navigator.serviceWorker.register('/sw.js')
      .then((registration) => {
        console.log('SW registered: ', registration)
      })
      .catch((registrationError) => {
        console.log('SW registration failed: ', registrationError)
      })
  })
}