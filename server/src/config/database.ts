import mongoose from 'mongoose';
import { logger } from './logger.js';

export const connectDatabase = async (): Promise<void> => {
  try {
    const dbURI = process.env.DATABASE_URL || process.env.MONGODB_URI || 'mongodb://localhost:27017/space-social';
    
    const options = {
      // Connection options
      maxPoolSize: 50, // Maintain up to 50 socket connections
      serverSelectionTimeoutMS: 5000, // Keep trying to send operations for 5 seconds
      socketTimeoutMS: 45000, // Close sockets after 45 seconds of inactivity
      family: 4, // Use IPv4, skip trying IPv6
      
      // Buffering options
      bufferMaxEntries: 0, // Disable mongoose buffering
      bufferCommands: false, // Disable mongoose buffering
      
      // Write concern options
      w: 'majority',
      wtimeoutMS: 5000,
      
      // Read preference
      readPreference: 'primary',
      
      // Authentication (if required)
      authSource: 'admin',
      
      // SSL/TLS options (for production)
      ssl: process.env.NODE_ENV === 'production',
      sslValidate: process.env.NODE_ENV === 'production',
      
      // Compression
      compressors: ['zstd', 'zlib'],
      
      // Retry writes
      retryWrites: true,
      retryReads: true,
      
      // Heartbeat frequency
      heartbeatFrequencyMS: 10000,
      
      // Connection name for debugging
      appName: `Space-Social-${process.env.NODE_ENV || 'development'}`
    };

    // Connect to MongoDB
    await mongoose.connect(dbURI, options);

    // Connection event handlers
    mongoose.connection.on('connected', () => {
      logger.info(`🍃 MongoDB connected to: ${dbURI.replace(/\/\/.*@/, '//***:***@')}`);
    });

    mongoose.connection.on('error', (error) => {
      logger.error('MongoDB connection error:', error);
    });

    mongoose.connection.on('disconnected', () => {
      logger.warn('🍃 MongoDB disconnected');
    });

    mongoose.connection.on('reconnected', () => {
      logger.info('🍃 MongoDB reconnected');
    });

    mongoose.connection.on('close', () => {
      logger.info('🍃 MongoDB connection closed');
    });

    // Enable mongoose debugging in development
    if (process.env.NODE_ENV === 'development' && process.env.DEBUG_MODE === 'true') {
      mongoose.set('debug', true);
    }

    // Graceful shutdown
    process.on('SIGINT', async () => {
      try {
        await mongoose.connection.close();
        logger.info('🍃 MongoDB connection closed through app termination');
      } catch (error) {
        logger.error('Error during MongoDB disconnection:', error);
      }
    });

    // Performance monitoring
    if (process.env.NODE_ENV === 'production') {
      // Monitor slow queries
      mongoose.connection.on('slow', (query) => {
        logger.warn('Slow query detected:', {
          query: query.query,
          duration: query.duration,
          collection: query.collection
        });
      });
    }

    logger.info('✅ Database configuration completed');

  } catch (error) {
    logger.error('❌ Database connection failed:', error);
    
    // Retry connection after delay
    setTimeout(() => {
      logger.info('🔄 Retrying database connection...');
      connectDatabase();
    }, 5000);
    
    throw error;
  }
};

// Database health check
export const checkDatabaseHealth = async (): Promise<boolean> => {
  try {
    const adminDb = mongoose.connection.db.admin();
    const result = await adminDb.ping();
    return result.ok === 1;
  } catch (error) {
    logger.error('Database health check failed:', error);
    return false;
  }
};

// Get database statistics
export const getDatabaseStats = async () => {
  try {
    const stats = await mongoose.connection.db.stats();
    return {
      collections: stats.collections,
      dataSize: stats.dataSize,
      storageSize: stats.storageSize,
      indexes: stats.indexes,
      indexSize: stats.indexSize,
      objects: stats.objects,
      avgObjSize: stats.avgObjSize
    };
  } catch (error) {
    logger.error('Failed to get database stats:', error);
    return null;
  }
};

// Create database indexes
export const createIndexes = async (): Promise<void> => {
  try {
    const collections = await mongoose.connection.db.listCollections().toArray();
    logger.info(`Creating indexes for ${collections.length} collections...`);

    // Users indexes
    await mongoose.connection.db.collection('users').createIndexes([
      { key: { username: 1 }, unique: true },
      { key: { email: 1 }, unique: true },
      { key: { phone: 1 }, sparse: true },
      { key: { 'location.coordinates': '2dsphere' } },
      { key: { createdAt: -1 } },
      { key: { isOnline: 1, lastSeen: -1 } },
      { key: { 'stats.reputation': -1 } },
      { key: { role: 1, status: 1 } }
    ]);

    // Posts indexes
    await mongoose.connection.db.collection('posts').createIndexes([
      { key: { author: 1, createdAt: -1 } },
      { key: { createdAt: -1 } },
      { key: { tags: 1 } },
      { key: { mentions: 1 } },
      { key: { privacy: 1, createdAt: -1 } },
      { key: { type: 1, createdAt: -1 } },
      { key: { 'location.coordinates': '2dsphere' } },
      { key: { views: -1 } }
    ]);

    // Messages indexes
    await mongoose.connection.db.collection('messages').createIndexes([
      { key: { conversation: 1, createdAt: -1 } },
      { key: { sender: 1, createdAt: -1 } },
      { key: { createdAt: -1 } },
      { key: { type: 1 } },
      { key: { mentions: 1 } }
    ]);

    // Conversations indexes
    await mongoose.connection.db.collection('conversations').createIndexes([
      { key: { 'participants.userId': 1 } },
      { key: { type: 1 } },
      { key: { lastActivity: -1 } },
      { key: { createdAt: -1 } }
    ]);

    // Groups indexes
    await mongoose.connection.db.collection('groups').createIndexes([
      { key: { name: 'text', description: 'text' } },
      { key: { type: 1 } },
      { key: { category: 1 } },
      { key: { 'members.userId': 1 } },
      { key: { createdAt: -1 } },
      { key: { memberCount: -1 } }
    ]);

    // Notifications indexes
    await mongoose.connection.db.collection('notifications').createIndexes([
      { key: { recipient: 1, createdAt: -1 } },
      { key: { isRead: 1, recipient: 1 } },
      { key: { type: 1 } },
      { key: { createdAt: -1 } },
      { key: { expiresAt: 1 }, expireAfterSeconds: 0 }
    ]);

    logger.info('✅ Database indexes created successfully');
  } catch (error) {
    logger.error('❌ Failed to create database indexes:', error);
  }
};

// Drop database (for development/testing)
export const dropDatabase = async (): Promise<void> => {
  if (process.env.NODE_ENV === 'production') {
    throw new Error('Cannot drop database in production environment');
  }
  
  try {
    await mongoose.connection.dropDatabase();
    logger.info('🗑️ Database dropped successfully');
  } catch (error) {
    logger.error('❌ Failed to drop database:', error);
    throw error;
  }
};