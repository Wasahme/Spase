import io, { Socket } from 'socket.io-client'

class SocketService {
  private socket: Socket | null = null
  private userId: string | null = null

  connect(userId: string) {
    if (this.socket?.connected) {
      return this.socket
    }

    const serverUrl = import.meta.env.VITE_SOCKET_URL || 'http://localhost:3001'
    
    this.socket = io(serverUrl, {
      auth: {
        userId
      },
      transports: ['websocket', 'polling']
    })

    this.userId = userId
    this.setupEventListeners()
    
    return this.socket
  }

  disconnect() {
    if (this.socket) {
      this.socket.disconnect()
      this.socket = null
      this.userId = null
    }
  }

  emit(event: string, data: any) {
    if (this.socket) {
      this.socket.emit(event, data)
    }
  }

  on(event: string, callback: (data: any) => void) {
    if (this.socket) {
      this.socket.on(event, callback)
    }
  }

  off(event: string, callback?: (data: any) => void) {
    if (this.socket) {
      this.socket.off(event, callback)
    }
  }

  private setupEventListeners() {
    if (!this.socket) return

    this.socket.on('connect', () => {
      console.log('Connected to server')
    })

    this.socket.on('disconnect', () => {
      console.log('Disconnected from server')
    })

    this.socket.on('error', (error) => {
      console.error('Socket error:', error)
    })
  }

  // Message events
  sendMessage(conversationId: string, message: any) {
    this.emit('send_message', { conversationId, message })
  }

  joinConversation(conversationId: string) {
    this.emit('join_conversation', { conversationId })
  }

  leaveConversation(conversationId: string) {
    this.emit('leave_conversation', { conversationId })
  }

  // Notification events
  markNotificationAsRead(notificationId: string) {
    this.emit('mark_notification_read', { notificationId })
  }

  // Typing indicators
  startTyping(conversationId: string) {
    this.emit('typing_start', { conversationId })
  }

  stopTyping(conversationId: string) {
    this.emit('typing_stop', { conversationId })
  }

  // Online status
  updateOnlineStatus(isOnline: boolean) {
    this.emit('update_online_status', { isOnline })
  }

  get isConnected() {
    return this.socket?.connected || false
  }

  get currentUserId() {
    return this.userId
  }
}

export const socketService = new SocketService()