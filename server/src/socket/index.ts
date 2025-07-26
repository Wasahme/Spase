import { Server as SocketIOServer, Socket } from 'socket.io';
import { logger } from '../config/logger.js';

interface AuthenticatedSocket extends Socket {
  userId?: string;
}

export const configureSocket = (io: SocketIOServer) => {
  // Middleware for authentication
  io.use((socket: AuthenticatedSocket, next) => {
    const userId = socket.handshake.auth.userId;
    
    if (!userId) {
      return next(new Error('Authentication error'));
    }
    
    socket.userId = userId;
    next();
  });

  io.on('connection', (socket: AuthenticatedSocket) => {
    logger.info(`User connected: ${socket.userId}`, {
      socketId: socket.id,
      userId: socket.userId
    });

    // Join user to their personal room
    if (socket.userId) {
      socket.join(`user:${socket.userId}`);
    }

    // Handle user going online
    socket.on('update_online_status', async (data) => {
      try {
        const { isOnline } = data;
        
        // Update user's online status in database
        // TODO: Implement database update
        
        // Broadcast to friends
        socket.broadcast.emit('user_status_changed', {
          userId: socket.userId,
          isOnline,
          lastSeen: new Date()
        });
        
        logger.info(`User ${socket.userId} status updated: ${isOnline ? 'online' : 'offline'}`);
      } catch (error) {
        logger.error('Error updating online status:', error);
      }
    });

    // Handle joining conversations
    socket.on('join_conversation', (data) => {
      const { conversationId } = data;
      socket.join(`conversation:${conversationId}`);
      
      logger.info(`User ${socket.userId} joined conversation ${conversationId}`);
    });

    // Handle leaving conversations
    socket.on('leave_conversation', (data) => {
      const { conversationId } = data;
      socket.leave(`conversation:${conversationId}`);
      
      logger.info(`User ${socket.userId} left conversation ${conversationId}`);
    });

    // Handle sending messages
    socket.on('send_message', async (data) => {
      try {
        const { conversationId, message } = data;
        
        // Save message to database
        // TODO: Implement message saving
        
        // Broadcast to conversation participants
        socket.to(`conversation:${conversationId}`).emit('new_message', {
          conversationId,
          message: {
            ...message,
            id: generateMessageId(),
            senderId: socket.userId,
            timestamp: new Date(),
            delivered: true
          }
        });
        
        // Send delivery confirmation to sender
        socket.emit('message_delivered', {
          conversationId,
          messageId: message.tempId,
          deliveredAt: new Date()
        });
        
        logger.info(`Message sent in conversation ${conversationId}`, {
          senderId: socket.userId,
          messageLength: message.content?.length || 0
        });
      } catch (error) {
        logger.error('Error sending message:', error);
        socket.emit('message_error', {
          error: 'Failed to send message',
          originalMessage: data
        });
      }
    });

    // Handle typing indicators
    socket.on('typing_start', (data) => {
      const { conversationId } = data;
      socket.to(`conversation:${conversationId}`).emit('user_typing', {
        userId: socket.userId,
        conversationId,
        isTyping: true
      });
    });

    socket.on('typing_stop', (data) => {
      const { conversationId } = data;
      socket.to(`conversation:${conversationId}`).emit('user_typing', {
        userId: socket.userId,
        conversationId,
        isTyping: false
      });
    });

    // Handle notifications
    socket.on('mark_notification_read', async (data) => {
      try {
        const { notificationId } = data;
        
        // Mark notification as read in database
        // TODO: Implement database update
        
        socket.emit('notification_marked_read', {
          notificationId,
          readAt: new Date()
        });
        
        logger.info(`Notification ${notificationId} marked as read by user ${socket.userId}`);
      } catch (error) {
        logger.error('Error marking notification as read:', error);
      }
    });

    // Handle group events
    socket.on('join_group', (data) => {
      const { groupId } = data;
      socket.join(`group:${groupId}`);
      
      // Notify group members
      socket.to(`group:${groupId}`).emit('user_joined_group', {
        userId: socket.userId,
        groupId,
        joinedAt: new Date()
      });
      
      logger.info(`User ${socket.userId} joined group ${groupId}`);
    });

    socket.on('leave_group', (data) => {
      const { groupId } = data;
      socket.leave(`group:${groupId}`);
      
      // Notify group members
      socket.to(`group:${groupId}`).emit('user_left_group', {
        userId: socket.userId,
        groupId,
        leftAt: new Date()
      });
      
      logger.info(`User ${socket.userId} left group ${groupId}`);
    });

    // Handle post interactions
    socket.on('post_reaction', (data) => {
      const { postId, reactionType, authorId } = data;
      
      // Notify post author if it's not the same user
      if (authorId !== socket.userId) {
        io.to(`user:${authorId}`).emit('new_notification', {
          type: 'post_reaction',
          fromUserId: socket.userId,
          postId,
          reactionType,
          createdAt: new Date()
        });
      }
      
      // Broadcast to interested users
      socket.broadcast.emit('post_updated', {
        postId,
        updateType: 'reaction',
        data: { reactionType, userId: socket.userId }
      });
    });

    // Handle comments
    socket.on('new_comment', (data) => {
      const { postId, comment, authorId } = data;
      
      // Notify post author
      if (authorId !== socket.userId) {
        io.to(`user:${authorId}`).emit('new_notification', {
          type: 'new_comment',
          fromUserId: socket.userId,
          postId,
          comment,
          createdAt: new Date()
        });
      }
      
      // Broadcast to interested users
      socket.broadcast.emit('post_updated', {
        postId,
        updateType: 'comment',
        data: comment
      });
    });

    // Handle live features
    socket.on('join_live_session', (data) => {
      const { sessionId } = data;
      socket.join(`live:${sessionId}`);
      
      // Notify other participants
      socket.to(`live:${sessionId}`).emit('user_joined_live', {
        userId: socket.userId,
        sessionId,
        joinedAt: new Date()
      });
      
      logger.info(`User ${socket.userId} joined live session ${sessionId}`);
    });

    // Handle disconnect
    socket.on('disconnect', (reason) => {
      logger.info(`User disconnected: ${socket.userId}`, {
        socketId: socket.id,
        userId: socket.userId,
        reason
      });

      // Update user's last seen and offline status
      if (socket.userId) {
        // TODO: Update database with offline status and last seen
        
        // Broadcast offline status to friends
        socket.broadcast.emit('user_status_changed', {
          userId: socket.userId,
          isOnline: false,
          lastSeen: new Date()
        });
      }
    });

    // Handle errors
    socket.on('error', (error) => {
      logger.error('Socket error:', {
        error,
        userId: socket.userId,
        socketId: socket.id
      });
    });
  });

  // Helper functions
  function generateMessageId(): string {
    return `msg_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`;
  }

  // Utility functions for broadcasting
  const broadcastToUsers = (userIds: string[], event: string, data: any) => {
    userIds.forEach(userId => {
      io.to(`user:${userId}`).emit(event, data);
    });
  };

  const broadcastToConversation = (conversationId: string, event: string, data: any) => {
    io.to(`conversation:${conversationId}`).emit(event, data);
  };

  const broadcastToGroup = (groupId: string, event: string, data: any) => {
    io.to(`group:${groupId}`).emit(event, data);
  };

  // Export utility functions for use in other parts of the application
  (io as any).broadcastToUsers = broadcastToUsers;
  (io as any).broadcastToConversation = broadcastToConversation;
  (io as any).broadcastToGroup = broadcastToGroup;

  logger.info('Socket.IO server configured successfully');
};