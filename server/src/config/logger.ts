import winston from 'winston';
import DailyRotateFile from 'winston-daily-rotate-file';
import path from 'path';
import fs from 'fs';

// Create logs directory if it doesn't exist
const logsDir = 'logs';
if (!fs.existsSync(logsDir)) {
  fs.mkdirSync(logsDir);
}

// Custom format for logs
const logFormat = winston.format.combine(
  winston.format.timestamp({
    format: 'YYYY-MM-DD HH:mm:ss'
  }),
  winston.format.errors({ stack: true }),
  winston.format.json(),
  winston.format.printf((info) => {
    const { timestamp, level, message, stack, ...meta } = info;
    
    let log = `${timestamp} [${level.toUpperCase()}]: ${message}`;
    
    if (stack) {
      log += `\nStack: ${stack}`;
    }
    
    if (Object.keys(meta).length > 0) {
      log += `\nMeta: ${JSON.stringify(meta, null, 2)}`;
    }
    
    return log;
  })
);

// Console format for development
const consoleFormat = winston.format.combine(
  winston.format.colorize(),
  winston.format.timestamp({
    format: 'HH:mm:ss'
  }),
  winston.format.printf((info) => {
    const { timestamp, level, message, stack } = info;
    let log = `${timestamp} ${level}: ${message}`;
    
    if (stack && process.env.NODE_ENV === 'development') {
      log += `\n${stack}`;
    }
    
    return log;
  })
);

// Transport configurations
const transports: winston.transport[] = [];

// Console transport
if (process.env.NODE_ENV !== 'production') {
  transports.push(
    new winston.transports.Console({
      level: process.env.LOG_LEVEL || 'info',
      format: consoleFormat,
      handleExceptions: true,
      handleRejections: true
    })
  );
}

// File transports for production and development
if (process.env.NODE_ENV === 'production' || process.env.LOG_FILE) {
  // Combined logs (all levels)
  transports.push(
    new DailyRotateFile({
      filename: path.join(logsDir, 'app-%DATE%.log'),
      datePattern: 'YYYY-MM-DD',
      maxSize: '20m',
      maxFiles: '14d',
      level: 'info',
      format: logFormat,
      handleExceptions: true,
      handleRejections: true,
      zippedArchive: true
    })
  );

  // Error logs (error level only)
  transports.push(
    new DailyRotateFile({
      filename: path.join(logsDir, 'error-%DATE%.log'),
      datePattern: 'YYYY-MM-DD',
      maxSize: '20m',
      maxFiles: '30d',
      level: 'error',
      format: logFormat,
      handleExceptions: true,
      handleRejections: true,
      zippedArchive: true
    })
  );

  // Access logs for HTTP requests
  transports.push(
    new DailyRotateFile({
      filename: path.join(logsDir, 'access-%DATE%.log'),
      datePattern: 'YYYY-MM-DD',
      maxSize: '50m',
      maxFiles: '7d',
      level: 'http',
      format: winston.format.combine(
        winston.format.timestamp(),
        winston.format.json()
      ),
      zippedArchive: true
    })
  );
}

// Create logger instance
export const logger = winston.createLogger({
  level: process.env.LOG_LEVEL || 'info',
  format: logFormat,
  defaultMeta: {
    service: 'space-social-api',
    environment: process.env.NODE_ENV || 'development',
    version: process.env.npm_package_version || '1.0.0'
  },
  transports,
  exitOnError: false
});

// Security and audit logging
export const securityLogger = winston.createLogger({
  level: 'info',
  format: winston.format.combine(
    winston.format.timestamp(),
    winston.format.json(),
    winston.format.label({ label: 'SECURITY' })
  ),
  defaultMeta: {
    service: 'space-social-security',
    environment: process.env.NODE_ENV || 'development'
  },
  transports: [
    new DailyRotateFile({
      filename: path.join(logsDir, 'security-%DATE%.log'),
      datePattern: 'YYYY-MM-DD',
      maxSize: '10m',
      maxFiles: '90d',
      zippedArchive: true
    })
  ]
});

// Performance logging
export const performanceLogger = winston.createLogger({
  level: 'info',
  format: winston.format.combine(
    winston.format.timestamp(),
    winston.format.json(),
    winston.format.label({ label: 'PERFORMANCE' })
  ),
  defaultMeta: {
    service: 'space-social-performance',
    environment: process.env.NODE_ENV || 'development'
  },
  transports: [
    new DailyRotateFile({
      filename: path.join(logsDir, 'performance-%DATE%.log'),
      datePattern: 'YYYY-MM-DD',
      maxSize: '20m',
      maxFiles: '30d',
      zippedArchive: true
    })
  ]
});

// Custom log levels
const customLevels = {
  levels: {
    error: 0,
    warn: 1,
    info: 2,
    http: 3,
    verbose: 4,
    debug: 5,
    silly: 6
  },
  colors: {
    error: 'red',
    warn: 'yellow',
    info: 'green',
    http: 'magenta',
    verbose: 'cyan',
    debug: 'blue',
    silly: 'grey'
  }
};

winston.addColors(customLevels.colors);

// Helper functions for structured logging
export const logError = (message: string, error?: Error, meta?: any) => {
  logger.error(message, {
    error: error ? {
      name: error.name,
      message: error.message,
      stack: error.stack
    } : undefined,
    ...meta
  });
};

export const logInfo = (message: string, meta?: any) => {
  logger.info(message, meta);
};

export const logWarn = (message: string, meta?: any) => {
  logger.warn(message, meta);
};

export const logDebug = (message: string, meta?: any) => {
  if (process.env.NODE_ENV === 'development' || process.env.DEBUG_MODE === 'true') {
    logger.debug(message, meta);
  }
};

// Security logging helpers
export const logSecurityEvent = (event: string, userId?: string, meta?: any) => {
  securityLogger.info('Security Event', {
    event,
    userId,
    timestamp: new Date().toISOString(),
    ip: meta?.ip,
    userAgent: meta?.userAgent,
    ...meta
  });
};

export const logLoginAttempt = (email: string, success: boolean, ip?: string, userAgent?: string) => {
  securityLogger.info('Login Attempt', {
    event: 'login_attempt',
    email,
    success,
    ip,
    userAgent,
    timestamp: new Date().toISOString()
  });
};

export const logPasswordReset = (email: string, ip?: string) => {
  securityLogger.info('Password Reset', {
    event: 'password_reset_request',
    email,
    ip,
    timestamp: new Date().toISOString()
  });
};

export const logSuspiciousActivity = (description: string, userId?: string, meta?: any) => {
  securityLogger.warn('Suspicious Activity', {
    event: 'suspicious_activity',
    description,
    userId,
    timestamp: new Date().toISOString(),
    ...meta
  });
};

// Performance logging helpers
export const logPerformance = (operation: string, duration: number, meta?: any) => {
  performanceLogger.info('Performance Metric', {
    operation,
    duration,
    timestamp: new Date().toISOString(),
    ...meta
  });
};

export const logSlowQuery = (query: string, duration: number, collection?: string) => {
  performanceLogger.warn('Slow Query', {
    event: 'slow_query',
    query,
    duration,
    collection,
    timestamp: new Date().toISOString()
  });
};

export const logApiCall = (method: string, path: string, statusCode: number, duration: number, userId?: string) => {
  performanceLogger.info('API Call', {
    event: 'api_call',
    method,
    path,
    statusCode,
    duration,
    userId,
    timestamp: new Date().toISOString()
  });
};

// Request logger middleware
export const requestLogger = (req: any, res: any, next: any) => {
  const start = Date.now();
  
  res.on('finish', () => {
    const duration = Date.now() - start;
    const { method, originalUrl, ip } = req;
    const { statusCode } = res;
    const userId = req.user?.id;
    
    // Log API call performance
    logApiCall(method, originalUrl, statusCode, duration, userId);
    
    // Log slow requests
    if (duration > 1000) {
      logger.warn('Slow Request', {
        method,
        url: originalUrl,
        statusCode,
        duration,
        userId,
        ip
      });
    }
    
    // Log HTTP request
    logger.http('HTTP Request', {
      method,
      url: originalUrl,
      statusCode,
      duration,
      userId,
      ip,
      userAgent: req.get('User-Agent')
    });
  });
  
  next();
};

// Cleanup old logs
export const cleanupLogs = () => {
  const maxAge = 30 * 24 * 60 * 60 * 1000; // 30 days
  const now = Date.now();
  
  try {
    const files = fs.readdirSync(logsDir);
    files.forEach((file) => {
      const filePath = path.join(logsDir, file);
      const stats = fs.statSync(filePath);
      
      if (now - stats.mtime.getTime() > maxAge) {
        fs.unlinkSync(filePath);
        logger.info(`Deleted old log file: ${file}`);
      }
    });
  } catch (error) {
    logger.error('Failed to cleanup old logs:', error);
  }
};

// Run cleanup daily
if (process.env.NODE_ENV === 'production') {
  setInterval(cleanupLogs, 24 * 60 * 60 * 1000); // Run daily
}

// Handle process exit
process.on('exit', () => {
  logger.info('Application shutting down');
});

process.on('SIGINT', () => {
  logger.info('Received SIGINT, shutting down gracefully');
});

process.on('SIGTERM', () => {
  logger.info('Received SIGTERM, shutting down gracefully');
});