import { Schema, model, Document } from 'mongoose';
import bcrypt from 'bcryptjs';
import { User, PrivacySettings, UserPreferences, NotificationSettings, UserStats, Badge } from '../../../shared/types/index.js';

// Badge Schema
const badgeSchema = new Schema<Badge>({
  id: { type: String, required: true },
  name: { type: String, required: true },
  description: { type: String, required: true },
  icon: { type: String, required: true },
  color: { type: String, required: true },
  earnedAt: { type: Date, required: true }
});

// User Stats Schema
const userStatsSchema = new Schema<UserStats>({
  postsCount: { type: Number, default: 0 },
  friendsCount: { type: Number, default: 0 },
  followersCount: { type: Number, default: 0 },
  followingCount: { type: Number, default: 0 },
  likesReceived: { type: Number, default: 0 },
  commentsReceived: { type: Number, default: 0 },
  sharesReceived: { type: Number, default: 0 },
  reputation: { type: Number, default: 0 },
  level: { type: Number, default: 1 },
  badges: [badgeSchema]
});

// Notification Settings Schema
const notificationSettingsSchema = new Schema<NotificationSettings>({
  push: { type: Boolean, default: true },
  email: { type: Boolean, default: true },
  sms: { type: Boolean, default: false },
  inApp: { type: Boolean, default: true },
  types: {
    likes: { type: Boolean, default: true },
    comments: { type: Boolean, default: true },
    shares: { type: Boolean, default: true },
    mentions: { type: Boolean, default: true },
    messages: { type: Boolean, default: true },
    friendRequests: { type: Boolean, default: true },
    groupInvites: { type: Boolean, default: true },
    events: { type: Boolean, default: true },
    marketing: { type: Boolean, default: false }
  }
});

// User Preferences Schema
const userPreferencesSchema = new Schema<UserPreferences>({
  theme: { 
    type: String, 
    enum: ['light', 'dark', 'auto'], 
    default: 'auto' 
  },
  language: { type: String, default: 'ar' },
  timeZone: { type: String, default: 'Asia/Riyadh' },
  notifications: { type: notificationSettingsSchema, default: {} },
  autoPlayVideos: { type: Boolean, default: true },
  showSensitiveContent: { type: Boolean, default: false },
  dataUsage: { 
    type: String, 
    enum: ['high', 'medium', 'low'], 
    default: 'medium' 
  }
});

// Privacy Settings Schema
const privacySettingsSchema = new Schema<PrivacySettings>({
  profileVisibility: { 
    type: String, 
    enum: ['public', 'friends', 'private'], 
    default: 'public' 
  },
  postVisibility: { 
    type: String, 
    enum: ['public', 'friends', 'private'], 
    default: 'friends' 
  },
  contactInfo: { 
    type: String, 
    enum: ['public', 'friends', 'private'], 
    default: 'friends' 
  },
  allowFriendRequests: { type: Boolean, default: true },
  allowMessages: { 
    type: String, 
    enum: ['everyone', 'friends', 'nobody'], 
    default: 'friends' 
  },
  showOnlineStatus: { type: Boolean, default: true },
  allowTagging: { type: Boolean, default: true },
  showLocation: { type: Boolean, default: false }
});

// Location Schema
const locationSchema = new Schema({
  city: { type: String },
  country: { type: String },
  coordinates: {
    type: [Number], // [longitude, latitude]
    validate: {
      validator: function(v: number[]) {
        return v.length === 2;
      },
      message: 'Coordinates must be an array of [longitude, latitude]'
    }
  }
});

// User Schema
export interface IUser extends User, Document {
  comparePassword(password: string): Promise<boolean>;
  generateProfileURL(): string;
  getFullName(): string;
  isActive(): boolean;
  incrementStats(field: keyof UserStats, amount?: number): Promise<void>;
  addBadge(badge: Badge): Promise<void>;
  updateLastSeen(): Promise<void>;
  toSafeObject(): Partial<User>;
}

const userSchema = new Schema<IUser>({
  username: {
    type: String,
    required: [true, 'اسم المستخدم مطلوب'],
    unique: true,
    trim: true,
    lowercase: true,
    minlength: [3, 'اسم المستخدم يجب أن يكون 3 أحرف على الأقل'],
    maxlength: [30, 'اسم المستخدم يجب أن يكون 30 حرف كحد أقصى'],
    match: [/^[a-zA-Z0-9_]+$/, 'اسم المستخدم يجب أن يحتوي على أحرف وأرقام فقط']
  },
  email: {
    type: String,
    required: [true, 'البريد الإلكتروني مطلوب'],
    unique: true,
    lowercase: true,
    trim: true,
    match: [/^\w+([.-]?\w+)*@\w+([.-]?\w+)*(\.\w{2,3})+$/, 'صيغة البريد الإلكتروني غير صحيحة']
  },
  phone: {
    type: String,
    trim: true,
    match: [/^\+?[1-9]\d{1,14}$/, 'صيغة رقم الهاتف غير صحيحة']
  },
  password: {
    type: String,
    required: [true, 'كلمة المرور مطلوبة'],
    minlength: [8, 'كلمة المرور يجب أن تكون 8 أحرف على الأقل'],
    select: false // Don't include password in queries by default
  },
  displayName: {
    type: String,
    required: [true, 'الاسم المعروض مطلوب'],
    trim: true,
    maxlength: [100, 'الاسم المعروض يجب أن يكون 100 حرف كحد أقصى']
  },
  bio: {
    type: String,
    maxlength: [500, 'النبذة الشخصية يجب أن تكون 500 حرف كحد أقصى'],
    trim: true
  },
  avatar: {
    type: String,
    default: ''
  },
  coverPhoto: {
    type: String,
    default: ''
  },
  dateOfBirth: {
    type: Date,
    validate: {
      validator: function(v: Date) {
        const today = new Date();
        const age = today.getFullYear() - v.getFullYear();
        return age >= 13; // Minimum age requirement
      },
      message: 'يجب أن يكون العمر 13 سنة على الأقل'
    }
  },
  gender: {
    type: String,
    enum: ['male', 'female', 'other', 'prefer_not_to_say'],
    default: 'prefer_not_to_say'
  },
  location: {
    type: locationSchema,
    default: {}
  },
  isVerified: {
    type: Boolean,
    default: false
  },
  isOnline: {
    type: Boolean,
    default: false
  },
  lastSeen: {
    type: Date,
    default: Date.now
  },
  privacySettings: {
    type: privacySettingsSchema,
    default: {}
  },
  preferences: {
    type: userPreferencesSchema,
    default: {}
  },
  stats: {
    type: userStatsSchema,
    default: {}
  },
  role: {
    type: String,
    enum: ['user', 'admin', 'moderator'],
    default: 'user'
  },
  status: {
    type: String,
    enum: ['active', 'suspended', 'deleted'],
    default: 'active'
  },
  
  // Security fields
  emailVerified: {
    type: Boolean,
    default: false
  },
  phoneVerified: {
    type: Boolean,
    default: false
  },
  twoFactorEnabled: {
    type: Boolean,
    default: false
  },
  twoFactorSecret: {
    type: String,
    select: false
  },
  passwordResetToken: {
    type: String,
    select: false
  },
  passwordResetExpires: {
    type: Date,
    select: false
  },
  emailVerificationToken: {
    type: String,
    select: false
  },
  emailVerificationExpires: {
    type: Date,
    select: false
  },
  phoneVerificationCode: {
    type: String,
    select: false
  },
  phoneVerificationExpires: {
    type: Date,
    select: false
  },
  loginAttempts: {
    type: Number,
    default: 0,
    select: false
  },
  lockUntil: {
    type: Date,
    select: false
  },
  
  // OAuth fields
  googleId: {
    type: String,
    sparse: true,
    select: false
  },
  facebookId: {
    type: String,
    sparse: true,
    select: false
  },
  appleId: {
    type: String,
    sparse: true,
    select: false
  },
  
  // Tracking fields
  registrationIP: {
    type: String,
    select: false
  },
  lastLoginIP: {
    type: String,
    select: false
  },
  lastLoginAt: {
    type: Date,
    default: Date.now,
    select: false
  },
  deviceTokens: [{
    token: String,
    platform: {
      type: String,
      enum: ['ios', 'android', 'web']
    },
    createdAt: {
      type: Date,
      default: Date.now
    }
  }],
  
  // Subscription info
  subscription: {
    plan: {
      type: String,
      enum: ['free', 'premium', 'pro', 'enterprise'],
      default: 'free'
    },
    status: {
      type: String,
      enum: ['active', 'cancelled', 'expired', 'trial'],
      default: 'active'
    },
    startDate: {
      type: Date,
      default: Date.now
    },
    endDate: Date,
    stripeCustomerId: String,
    stripeSubscriptionId: String
  }
}, {
  timestamps: true,
  toJSON: { 
    virtuals: true,
    transform: function(doc, ret) {
      delete ret.password;
      delete ret.__v;
      return ret;
    }
  },
  toObject: { virtuals: true }
});

// Indexes
userSchema.index({ username: 1 });
userSchema.index({ email: 1 });
userSchema.index({ phone: 1 });
userSchema.index({ 'location.coordinates': '2dsphere' });
userSchema.index({ createdAt: -1 });
userSchema.index({ isOnline: 1, lastSeen: -1 });
userSchema.index({ 'stats.reputation': -1 });
userSchema.index({ role: 1, status: 1 });

// Virtual for full name
userSchema.virtual('fullName').get(function(this: IUser) {
  return this.displayName;
});

// Virtual for age
userSchema.virtual('age').get(function(this: IUser) {
  if (!this.dateOfBirth) return null;
  const today = new Date();
  const birthDate = new Date(this.dateOfBirth);
  let age = today.getFullYear() - birthDate.getFullYear();
  const monthDiff = today.getMonth() - birthDate.getMonth();
  if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < birthDate.getDate())) {
    age--;
  }
  return age;
});

// Virtual for profile URL
userSchema.virtual('profileUrl').get(function(this: IUser) {
  return `/profile/${this.username}`;
});

// Pre-save middleware
userSchema.pre('save', async function(this: IUser, next) {
  // Hash password if modified
  if (!this.isModified('password')) return next();
  
  try {
    const saltRounds = parseInt(process.env.BCRYPT_SALT_ROUNDS || '12');
    this.password = await bcrypt.hash(this.password, saltRounds);
    next();
  } catch (error) {
    next(error as Error);
  }
});

// Instance methods
userSchema.methods.comparePassword = async function(this: IUser, password: string): Promise<boolean> {
  try {
    return await bcrypt.compare(password, this.password);
  } catch (error) {
    return false;
  }
};

userSchema.methods.generateProfileURL = function(this: IUser): string {
  return `/profile/${this.username}`;
};

userSchema.methods.getFullName = function(this: IUser): string {
  return this.displayName;
};

userSchema.methods.isActive = function(this: IUser): boolean {
  return this.status === 'active';
};

userSchema.methods.incrementStats = async function(this: IUser, field: keyof UserStats, amount: number = 1): Promise<void> {
  this.stats[field] = (this.stats[field] as number) + amount;
  await this.save();
};

userSchema.methods.addBadge = async function(this: IUser, badge: Badge): Promise<void> {
  const existingBadge = this.stats.badges.find(b => b.id === badge.id);
  if (!existingBadge) {
    this.stats.badges.push(badge);
    await this.save();
  }
};

userSchema.methods.updateLastSeen = async function(this: IUser): Promise<void> {
  this.lastSeen = new Date();
  this.isOnline = true;
  await this.save();
};

userSchema.methods.toSafeObject = function(this: IUser): Partial<User> {
  const userObject = this.toObject();
  
  // Remove sensitive fields
  delete userObject.password;
  delete userObject.twoFactorSecret;
  delete userObject.passwordResetToken;
  delete userObject.passwordResetExpires;
  delete userObject.emailVerificationToken;
  delete userObject.emailVerificationExpires;
  delete userObject.phoneVerificationCode;
  delete userObject.phoneVerificationExpires;
  delete userObject.loginAttempts;
  delete userObject.lockUntil;
  delete userObject.googleId;
  delete userObject.facebookId;
  delete userObject.appleId;
  delete userObject.registrationIP;
  delete userObject.lastLoginIP;
  delete userObject.lastLoginAt;
  delete userObject.deviceTokens;
  
  return userObject;
};

// Static methods
userSchema.statics.findByUsername = function(username: string) {
  return this.findOne({ username: username.toLowerCase() });
};

userSchema.statics.findByEmail = function(email: string) {
  return this.findOne({ email: email.toLowerCase() });
};

userSchema.statics.findByPhone = function(phone: string) {
  return this.findOne({ phone });
};

userSchema.statics.searchUsers = function(query: string, limit: number = 20) {
  return this.find({
    $or: [
      { username: { $regex: query, $options: 'i' } },
      { displayName: { $regex: query, $options: 'i' } },
      { email: { $regex: query, $options: 'i' } }
    ],
    status: 'active'
  }).limit(limit);
};

userSchema.statics.getTopUsers = function(limit: number = 10) {
  return this.find({ status: 'active' })
    .sort({ 'stats.reputation': -1 })
    .limit(limit);
};

userSchema.statics.getNearbyUsers = function(coordinates: [number, number], radius: number = 10) {
  return this.find({
    'location.coordinates': {
      $near: {
        $geometry: {
          type: 'Point',
          coordinates: coordinates
        },
        $maxDistance: radius * 1000 // Convert km to meters
      }
    },
    status: 'active'
  });
};

export const UserModel = model<IUser>('User', userSchema);