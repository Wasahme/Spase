import React, { useState, useEffect } from 'react'
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom'
import { QueryClient, QueryClientProvider } from '@tanstack/react-query'
import { ReactQueryDevtools } from '@tanstack/react-query-devtools'
import { Toaster } from 'react-hot-toast'

// Pages
import LandingPage from '@/pages/LandingPage'
import LoginPage from '@/pages/LoginPage'
import RegisterPage from '@/pages/RegisterPage'
import HomePage from '@/pages/HomePage'
import ProfilePage from '@/pages/ProfilePage'
import MessagesPage from '@/pages/MessagesPage'
import GroupsPage from '@/pages/GroupsPage'
import NotificationsPage from '@/pages/NotificationsPage'
import SettingsPage from '@/pages/SettingsPage'

// Components
import Layout from '@/components/Layout/Layout'
import LoadingScreen from '@/components/UI/LoadingScreen'
import ErrorBoundary from '@/components/UI/ErrorBoundary'
import OfflineNotice from '@/components/UI/OfflineNotice'

// Hooks
import { useAuth } from '@/hooks/useAuth'
import { useTheme } from '@/hooks/useTheme'
import { useOnlineStatus } from '@/hooks/useOnlineStatus'

// Services
import { socketService } from '@/services/socket'

// Styles
import './App.css'

// Create a client for React Query
const queryClient = new QueryClient({
  defaultOptions: {
    queries: {
      retry: 2,
      staleTime: 5 * 60 * 1000, // 5 minutes
      cacheTime: 10 * 60 * 1000, // 10 minutes
      refetchOnWindowFocus: false,
    },
    mutations: {
      retry: 1,
    },
  },
})

function App() {
  const [isInitialized, setIsInitialized] = useState(false)
  const { user, isLoading: authLoading, initializeAuth } = useAuth()
  const { theme, initializeTheme } = useTheme()
  const isOnline = useOnlineStatus()

  // Initialize app
  useEffect(() => {
    const initializeApp = async () => {
      try {
        // Initialize theme
        await initializeTheme()
        
        // Initialize authentication
        await initializeAuth()
        
        // Initialize socket connection if user is logged in
        if (user) {
          socketService.connect(user.id)
        }
        
        setIsInitialized(true)
      } catch (error) {
        console.error('Failed to initialize app:', error)
        setIsInitialized(true) // Still show the app even if initialization fails
      }
    }

    initializeApp()
  }, [initializeAuth, initializeTheme, user])

  // Show loading screen while initializing
  if (!isInitialized || authLoading) {
    return <LoadingScreen />
  }

  return (
    <ErrorBoundary>
      <QueryClientProvider client={queryClient}>
        <div className={`app ${theme}`} data-theme={theme}>
          <Router>
            {/* Offline notice */}
            {!isOnline && <OfflineNotice />}
            
            <Routes>
              {/* Public routes */}
              <Route 
                path="/" 
                element={user ? <Navigate to="/home" replace /> : <LandingPage />} 
              />
              <Route 
                path="/login" 
                element={user ? <Navigate to="/home" replace /> : <LoginPage />} 
              />
              <Route 
                path="/register" 
                element={user ? <Navigate to="/home" replace /> : <RegisterPage />} 
              />
              
              {/* Protected routes */}
              <Route
                path="/home"
                element={
                  user ? (
                    <Layout>
                      <HomePage />
                    </Layout>
                  ) : (
                    <Navigate to="/login" replace />
                  )
                }
              />
              
              <Route
                path="/profile/:username?"
                element={
                  user ? (
                    <Layout>
                      <ProfilePage />
                    </Layout>
                  ) : (
                    <Navigate to="/login" replace />
                  )
                }
              />
              
              <Route
                path="/messages/:conversationId?"
                element={
                  user ? (
                    <Layout>
                      <MessagesPage />
                    </Layout>
                  ) : (
                    <Navigate to="/login" replace />
                  )
                }
              />
              
              <Route
                path="/groups/:groupId?"
                element={
                  user ? (
                    <Layout>
                      <GroupsPage />
                    </Layout>
                  ) : (
                    <Navigate to="/login" replace />
                  )
                }
              />
              
              <Route
                path="/notifications"
                element={
                  user ? (
                    <Layout>
                      <NotificationsPage />
                    </Layout>
                  ) : (
                    <Navigate to="/login" replace />
                  )
                }
              />
              
              <Route
                path="/settings/*"
                element={
                  user ? (
                    <Layout>
                      <SettingsPage />
                    </Layout>
                  ) : (
                    <Navigate to="/login" replace />
                  )
                }
              />
              
              {/* Catch all route */}
              <Route 
                path="*" 
                element={<Navigate to={user ? "/home" : "/"} replace />} 
              />
            </Routes>
          </Router>
          
          {/* Global notifications */}
          <Toaster
            position="top-center"
            reverseOrder={false}
            gutter={8}
            containerClassName=""
            containerStyle={{}}
            toastOptions={{
              // Default options for all toasts
              className: '',
              duration: 4000,
              style: {
                background: theme === 'dark' ? '#1f2937' : '#ffffff',
                color: theme === 'dark' ? '#f9fafb' : '#1f2937',
                border: `1px solid ${theme === 'dark' ? '#374151' : '#e5e7eb'}`,
                fontFamily: 'Cairo, sans-serif',
                fontSize: '14px',
                borderRadius: '12px',
                padding: '12px 16px',
                boxShadow: '0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05)',
              },
              // Custom styles for different types
              success: {
                iconTheme: {
                  primary: '#10b981',
                  secondary: '#ffffff',
                },
              },
              error: {
                iconTheme: {
                  primary: '#ef4444',
                  secondary: '#ffffff',
                },
              },
              loading: {
                iconTheme: {
                  primary: '#3b82f6',
                  secondary: '#ffffff',
                },
              },
            }}
          />
          
          {/* React Query Devtools (only in development) */}
          {import.meta.env.DEV && (
            <ReactQueryDevtools initialIsOpen={false} />
          )}
        </div>
      </QueryClientProvider>
    </ErrorBoundary>
  )
}

export default App