// User Types
export interface User {
  _id: string;
  username: string;
  email: string;
  phone?: string;
  displayName: string;
  bio?: string;
  avatar?: string;
  coverPhoto?: string;
  dateOfBirth?: Date;
  gender?: 'male' | 'female' | 'other' | 'prefer_not_to_say';
  location?: {
    city?: string;
    country?: string;
    coordinates?: [number, number]; // [longitude, latitude]
  };
  isVerified: boolean;
  isOnline: boolean;
  lastSeen: Date;
  privacySettings: PrivacySettings;
  preferences: UserPreferences;
  stats: UserStats;
  role: 'user' | 'admin' | 'moderator';
  status: 'active' | 'suspended' | 'deleted';
  createdAt: Date;
  updatedAt: Date;
}

export interface PrivacySettings {
  profileVisibility: 'public' | 'friends' | 'private';
  postVisibility: 'public' | 'friends' | 'private';
  contactInfo: 'public' | 'friends' | 'private';
  allowFriendRequests: boolean;
  allowMessages: 'everyone' | 'friends' | 'nobody';
  showOnlineStatus: boolean;
  allowTagging: boolean;
  showLocation: boolean;
}

export interface UserPreferences {
  theme: 'light' | 'dark' | 'auto';
  language: string;
  timeZone: string;
  notifications: NotificationSettings;
  autoPlayVideos: boolean;
  showSensitiveContent: boolean;
  dataUsage: 'high' | 'medium' | 'low';
}

export interface NotificationSettings {
  push: boolean;
  email: boolean;
  sms: boolean;
  inApp: boolean;
  types: {
    likes: boolean;
    comments: boolean;
    shares: boolean;
    mentions: boolean;
    messages: boolean;
    friendRequests: boolean;
    groupInvites: boolean;
    events: boolean;
    marketing: boolean;
  };
}

export interface UserStats {
  postsCount: number;
  friendsCount: number;
  followersCount: number;
  followingCount: number;
  likesReceived: number;
  commentsReceived: number;
  sharesReceived: number;
  reputation: number;
  level: number;
  badges: Badge[];
}

export interface Badge {
  id: string;
  name: string;
  description: string;
  icon: string;
  color: string;
  earnedAt: Date;
}

// Post Types
export interface Post {
  _id: string;
  author: User | string;
  content: string;
  type: 'text' | 'image' | 'video' | 'audio' | 'poll' | 'event' | 'article';
  media?: MediaFile[];
  poll?: Poll;
  event?: Event;
  location?: Location;
  tags: string[];
  mentions: string[];
  privacy: 'public' | 'friends' | 'private' | 'custom';
  customAudience?: string[];
  reactions: Reaction[];
  comments: Comment[];
  shares: Share[];
  views: number;
  isEdited: boolean;
  editHistory?: PostEdit[];
  isPinned: boolean;
  isDeleted: boolean;
  deletedAt?: Date;
  createdAt: Date;
  updatedAt: Date;
}

export interface MediaFile {
  id: string;
  type: 'image' | 'video' | 'audio' | 'document';
  url: string;
  thumbnailUrl?: string;
  filename: string;
  size: number;
  duration?: number; // for video/audio
  dimensions?: {
    width: number;
    height: number;
  };
  alt?: string;
  caption?: string;
}

export interface Poll {
  id: string;
  question: string;
  options: PollOption[];
  allowMultipleChoices: boolean;
  expiresAt?: Date;
  totalVotes: number;
}

export interface PollOption {
  id: string;
  text: string;
  votes: number;
  voters: string[]; // user IDs
}

export interface Event {
  id: string;
  title: string;
  description: string;
  startDate: Date;
  endDate?: Date;
  location?: Location;
  isOnline: boolean;
  onlineLink?: string;
  coverPhoto?: string;
  attendees: EventAttendee[];
  maxAttendees?: number;
  ticketPrice?: number;
  currency?: string;
  categories: string[];
}

export interface EventAttendee {
  userId: string;
  status: 'going' | 'interested' | 'not_going';
  attendedAt?: Date;
}

export interface Location {
  name: string;
  address?: string;
  coordinates: [number, number]; // [longitude, latitude]
  placeId?: string;
}

export interface Reaction {
  userId: string;
  type: 'like' | 'love' | 'laugh' | 'angry' | 'sad' | 'wow' | 'care';
  createdAt: Date;
}

export interface Comment {
  _id: string;
  author: User | string;
  content: string;
  media?: MediaFile[];
  parentComment?: string; // for replies
  replies: Comment[];
  reactions: Reaction[];
  mentions: string[];
  isEdited: boolean;
  editHistory?: CommentEdit[];
  isDeleted: boolean;
  deletedAt?: Date;
  createdAt: Date;
  updatedAt: Date;
}

export interface Share {
  userId: string;
  caption?: string;
  privacy: 'public' | 'friends' | 'private';
  sharedTo?: 'timeline' | 'group' | 'page' | 'message';
  targetId?: string; // group/page/conversation ID
  createdAt: Date;
}

export interface PostEdit {
  content: string;
  editedAt: Date;
  reason?: string;
}

export interface CommentEdit {
  content: string;
  editedAt: Date;
}

// Friendship & Follow Types
export interface Friendship {
  _id: string;
  requester: string; // user ID
  recipient: string; // user ID
  status: 'pending' | 'accepted' | 'blocked' | 'declined';
  category?: 'family' | 'close_friends' | 'work' | 'acquaintances';
  createdAt: Date;
  updatedAt: Date;
}

export interface Follow {
  _id: string;
  follower: string; // user ID
  following: string; // user ID
  notifications: boolean;
  createdAt: Date;
}

// Group Types
export interface Group {
  _id: string;
  name: string;
  description: string;
  type: 'public' | 'private' | 'secret';
  category: string;
  coverPhoto?: string;
  avatar?: string;
  location?: Location;
  rules: string[];
  members: GroupMember[];
  memberCount: number;
  posts: string[]; // post IDs
  events: string[]; // event IDs
  tags: string[];
  settings: GroupSettings;
  stats: GroupStats;
  createdBy: string; // user ID
  createdAt: Date;
  updatedAt: Date;
}

export interface GroupMember {
  userId: string;
  role: 'admin' | 'moderator' | 'member';
  joinedAt: Date;
  isActive: boolean;
  permissions: GroupPermissions;
}

export interface GroupPermissions {
  canPost: boolean;
  canComment: boolean;
  canInvite: boolean;
  canManageMembers: boolean;
  canManageContent: boolean;
  canManageEvents: boolean;
}

export interface GroupSettings {
  requireApproval: boolean;
  allowMemberInvites: boolean;
  allowEvents: boolean;
  allowPolls: boolean;
  autoArchivePosts: boolean;
  moderationLevel: 'low' | 'medium' | 'high';
}

export interface GroupStats {
  totalPosts: number;
  totalMembers: number;
  activeMembers: number;
  engagement: number;
  growth: number;
}

// Message Types
export interface Conversation {
  _id: string;
  type: 'direct' | 'group';
  participants: ConversationParticipant[];
  title?: string; // for group conversations
  avatar?: string; // for group conversations
  lastMessage?: Message;
  lastActivity: Date;
  isArchived: boolean;
  isMuted: boolean;
  settings: ConversationSettings;
  createdAt: Date;
  updatedAt: Date;
}

export interface ConversationParticipant {
  userId: string;
  role?: 'admin' | 'member'; // for group conversations
  joinedAt: Date;
  leftAt?: Date;
  isActive: boolean;
  permissions: ConversationPermissions;
  lastSeen?: Date;
  unreadCount: number;
}

export interface ConversationPermissions {
  canSendMessages: boolean;
  canSendMedia: boolean;
  canAddMembers: boolean;
  canRemoveMembers: boolean;
  canChangeSettings: boolean;
}

export interface ConversationSettings {
  allowFileSharing: boolean;
  allowVoiceMessages: boolean;
  allowVideoCall: boolean;
  messageEncryption: boolean;
  disappearingMessages: boolean;
  disappearingTime?: number; // in seconds
  language?: string;
  theme?: string;
}

export interface Message {
  _id: string;
  conversation: string;
  sender: User | string;
  content?: string;
  type: 'text' | 'image' | 'video' | 'audio' | 'file' | 'location' | 'contact' | 'system';
  media?: MediaFile[];
  location?: Location;
  contact?: Contact;
  replyTo?: string; // message ID
  forwardedFrom?: string; // message ID
  reactions: MessageReaction[];
  mentions: string[];
  isEdited: boolean;
  editHistory?: MessageEdit[];
  isDeleted: boolean;
  deletedAt?: Date;
  readBy: MessageReadStatus[];
  deliveredTo: string[]; // user IDs
  expiresAt?: Date; // for disappearing messages
  createdAt: Date;
  updatedAt: Date;
}

export interface Contact {
  name: string;
  phone?: string;
  email?: string;
  avatar?: string;
}

export interface MessageReaction {
  userId: string;
  emoji: string;
  createdAt: Date;
}

export interface MessageEdit {
  content: string;
  editedAt: Date;
}

export interface MessageReadStatus {
  userId: string;
  readAt: Date;
}

// Notification Types
export interface Notification {
  _id: string;
  recipient: string; // user ID
  sender?: string; // user ID
  type: NotificationType;
  title: string;
  message: string;
  data?: any; // additional data
  relatedEntity?: {
    type: 'post' | 'comment' | 'user' | 'group' | 'event' | 'message';
    id: string;
  };
  isRead: boolean;
  readAt?: Date;
  actionUrl?: string;
  priority: 'low' | 'medium' | 'high' | 'urgent';
  category: 'social' | 'system' | 'marketing' | 'security';
  expiresAt?: Date;
  createdAt: Date;
}

export type NotificationType = 
  | 'like' | 'comment' | 'share' | 'mention' | 'tag'
  | 'friend_request' | 'friend_accept' | 'follow'
  | 'message' | 'group_invite' | 'group_join' | 'group_request'
  | 'event_invite' | 'event_reminder' | 'event_update'
  | 'post_approved' | 'post_rejected' | 'content_flagged'
  | 'birthday' | 'anniversary' | 'achievement'
  | 'security_alert' | 'login_attempt' | 'password_changed'
  | 'system_update' | 'maintenance' | 'welcome';

// Search Types
export interface SearchResult {
  type: 'user' | 'post' | 'group' | 'event' | 'hashtag';
  id: string;
  title: string;
  description?: string;
  avatar?: string;
  relevanceScore: number;
  metadata?: any;
}

export interface SearchFilters {
  type?: 'user' | 'post' | 'group' | 'event' | 'hashtag';
  dateRange?: {
    from: Date;
    to: Date;
  };
  location?: {
    coordinates: [number, number];
    radius: number; // in kilometers
  };
  author?: string;
  tags?: string[];
  sortBy?: 'relevance' | 'date' | 'popularity';
  sortOrder?: 'asc' | 'desc';
}

// API Response Types
export interface ApiResponse<T = any> {
  success: boolean;
  data?: T;
  message?: string;
  error?: string;
  pagination?: PaginationInfo;
  metadata?: any;
}

export interface PaginationInfo {
  page: number;
  limit: number;
  total: number;
  totalPages: number;
  hasNext: boolean;
  hasPrev: boolean;
}

// Auth Types
export interface LoginCredentials {
  email?: string;
  phone?: string;
  username?: string;
  password: string;
  rememberMe?: boolean;
  twoFactorCode?: string;
}

export interface RegisterData {
  username: string;
  email: string;
  password: string;
  displayName: string;
  dateOfBirth: Date;
  acceptTerms: boolean;
  phoneNumber?: string;
  inviteCode?: string;
}

export interface AuthTokens {
  accessToken: string;
  refreshToken: string;
  expiresIn: number;
  tokenType: 'Bearer';
}

export interface AuthUser {
  user: User;
  tokens: AuthTokens;
  permissions: string[];
  subscription?: UserSubscription;
}

// Subscription Types
export interface UserSubscription {
  id: string;
  plan: 'free' | 'premium' | 'pro' | 'enterprise';
  status: 'active' | 'cancelled' | 'expired' | 'trial';
  startDate: Date;
  endDate?: Date;
  features: string[];
  usage: SubscriptionUsage;
  payment?: PaymentMethod;
}

export interface SubscriptionUsage {
  storage: number; // in bytes
  postsPerMonth: number;
  groupsCreated: number;
  eventsCreated: number;
  aiRequestsUsed: number;
}

export interface PaymentMethod {
  id: string;
  type: 'card' | 'paypal' | 'bank' | 'crypto';
  last4?: string;
  brand?: string;
  expiryMonth?: number;
  expiryYear?: number;
  isDefault: boolean;
}

// Analytics Types
export interface Analytics {
  userId: string;
  event: string;
  properties: Record<string, any>;
  timestamp: Date;
  sessionId: string;
  device: DeviceInfo;
  location?: Location;
}

export interface DeviceInfo {
  type: 'mobile' | 'tablet' | 'desktop';
  os: string;
  browser: string;
  version: string;
  userAgent: string;
}

// Error Types
export interface AppError {
  code: string;
  message: string;
  details?: any;
  timestamp: Date;
  userId?: string;
  requestId?: string;
  stack?: string;
}

// Real-time Events
export interface SocketEvent {
  type: string;
  data: any;
  timestamp: Date;
  userId?: string;
  roomId?: string;
}