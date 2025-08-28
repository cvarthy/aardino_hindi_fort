# Aarino Hindi Educator - System Architecture

## 🏗️ High-Level Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Android App   │    │   Backend API   │    │  Content Mgmt   │
│   (Kotlin)      │◄──►│   (Node.js)     │◄──►│   (Admin UI)    │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         │                       │                       │
         ▼                       ▼                       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Local DB      │    │  PostgreSQL     │    │  Content CDN    │
│   (Room/SQLite) │    │   (Primary)     │    │   (AWS S3)      │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 📱 Android Application Architecture

### Technology Stack
- **Language**: Kotlin 1.8+
- **UI Framework**: Jetpack Compose
- **Architecture Pattern**: MVVM with Clean Architecture
- **Database**: Room (SQLite)
- **Networking**: Retrofit + OkHttp
- **Dependency Injection**: Hilt
- **Reactive Programming**: Kotlin Coroutines + Flow
- **Audio**: Android TTS + ML Kit STT
- **Image Loading**: Coil
- **Analytics**: Firebase Analytics

### Package Structure
```
com.aarino.hindi/
├── data/
│   ├── local/
│   │   ├── dao/
│   │   ├── entities/
│   │   └── database/
│   ├── remote/
│   │   ├── api/
│   │   ├── dto/
│   │   └── network/
│   └── repository/
├── domain/
│   ├── model/
│   ├── repository/
│   ├── usecase/
│   └── mapper/
├── presentation/
│   ├── ui/
│   │   ├── onboarding/
│   │   ├── learning/
│   │   ├── assessment/
│   │   └── profile/
│   ├── viewmodel/
│   ├── state/
│   └── theme/
├── core/
│   ├── audio/
│   ├── handwriting/
│   ├── analytics/
│   └── utils/
└── di/
```

### Key Components

#### 1. Data Layer
- **Room Database**: Local storage for user progress, content cache
- **Repository Pattern**: Abstraction for data operations
- **API Client**: RESTful communication with backend
- **Content Sync**: Offline-first content management

#### 2. Domain Layer
- **Use Cases**: Business logic implementation
- **Models**: Domain entities
- **Mappers**: Data transformation between layers

#### 3. Presentation Layer
- **Compose UI**: Modern declarative UI
- **ViewModels**: State management and business logic
- **Navigation**: Single Activity with Compose Navigation
- **Theme**: Material Design 3 with Devanagari support

## 🖥️ Backend Architecture

### Technology Stack
- **Runtime**: Node.js 16+
- **Framework**: Express.js
- **Language**: TypeScript
- **Database**: PostgreSQL 13+
- **ORM**: Prisma
- **Authentication**: JWT + bcrypt
- **File Storage**: AWS S3
- **Caching**: Redis
- **Queue**: Bull (Redis-based)
- **Monitoring**: Winston + Sentry

### Service Architecture
```
┌─────────────────┐
│   API Gateway   │
└─────────┬───────┘
          │
┌─────────▼───────┐
│   Auth Service  │
└─────────┬───────┘
          │
┌─────────▼───────┐
│  User Service   │
└─────────┬───────┘
          │
┌─────────▼───────┐
│ Content Service │
└─────────┬───────┘
          │
┌─────────▼───────┐
│Assessment Service│
└─────────┬───────┘
          │
┌─────────▼───────┐
│ Analytics Service│
└─────────────────┘
```

### API Design
- **RESTful**: Standard HTTP methods
- **GraphQL**: For complex queries (optional)
- **WebSocket**: Real-time features
- **Rate Limiting**: API protection
- **Versioning**: Semantic versioning

## 🗄️ Database Design

### Core Tables

#### Users
```sql
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email VARCHAR(255) UNIQUE NOT NULL,
    name VARCHAR(255) NOT NULL,
    locale VARCHAR(10) DEFAULT 'en',
    native_language VARCHAR(10),
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);
```

#### Levels
```sql
CREATE TABLE levels (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(50) NOT NULL, -- 'parichaya', 'prathmik', 'madhyama'
    display_name VARCHAR(100) NOT NULL,
    order_index INTEGER NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT NOW()
);
```

#### Modules
```sql
CREATE TABLE modules (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    level_id UUID REFERENCES levels(id),
    name VARCHAR(50) NOT NULL, -- 'm0', 'm1', 'm2', etc.
    title VARCHAR(255) NOT NULL,
    description TEXT,
    order_index INTEGER NOT NULL,
    created_at TIMESTAMP DEFAULT NOW()
);
```

#### Lessons
```sql
CREATE TABLE lessons (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    module_id UUID REFERENCES modules(id),
    title VARCHAR(255) NOT NULL,
    description TEXT,
    content JSONB NOT NULL,
    assets JSONB, -- audio, images, videos
    duration_minutes INTEGER,
    difficulty INTEGER CHECK (difficulty BETWEEN 1 AND 5),
    created_at TIMESTAMP DEFAULT NOW()
);
```

#### Assessment Items
```sql
CREATE TABLE assessment_items (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    level_id UUID REFERENCES levels(id),
    skill VARCHAR(50) NOT NULL, -- 'reading', 'listening', 'grammar', 'usage', 'writing'
    difficulty INTEGER CHECK (difficulty BETWEEN 1 AND 5),
    item_type VARCHAR(50) NOT NULL, -- 'mcq', 'cloze', 'matching', 'transformation'
    stem TEXT NOT NULL,
    options JSONB,
    correct_answer TEXT NOT NULL,
    rubric JSONB,
    source_reference VARCHAR(255),
    created_at TIMESTAMP DEFAULT NOW()
);
```

#### User Progress
```sql
CREATE TABLE user_progress (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id),
    level_id UUID REFERENCES levels(id),
    module_id UUID REFERENCES modules(id),
    lesson_id UUID REFERENCES lessons(id),
    status VARCHAR(50) DEFAULT 'not_started', -- 'not_started', 'in_progress', 'completed'
    score DECIMAL(5,2),
    time_spent_seconds INTEGER,
    completed_at TIMESTAMP,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);
```

#### Assessment Attempts
```sql
CREATE TABLE assessment_attempts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id),
    level_id UUID REFERENCES levels(id),
    test_id UUID,
    item_id UUID REFERENCES assessment_items(id),
    user_answer TEXT,
    is_correct BOOLEAN,
    time_taken_ms INTEGER,
    created_at TIMESTAMP DEFAULT NOW()
);
```

## 🎯 Content Management System

### Content Structure
```
content/
├── levels/
│   ├── parichaya/
│   │   ├── modules/
│   │   │   ├── m0-onboarding/
│   │   │   ├── m1-akshar-dhwani/
│   │   │   ├── m2-shabd-bhandar/
│   │   │   ├── m3-vyakaran/
│   │   │   ├── m4-prayog/
│   │   │   ├── m5-lekhan/
│   │   │   ├── m6-punaravritti/
│   │   │   └── m7-parikshan/
│   │   └── assets/
│   ├── prathmik/
│   └── madhyama/
├── assessment/
│   ├── item-bank/
│   ├── test-blueprints/
│   └── rubrics/
└── media/
    ├── audio/
    ├── images/
    └── videos/
```

### Content Format (JSON)
```json
{
  "version": "1.0.0",
  "level": "parichaya",
  "module": "m1",
  "lessons": [
    {
      "id": "lesson_001",
      "title": "स्वर अक्षर",
      "type": "interactive",
      "content": {
        "slides": [
          {
            "type": "text",
            "content": "आइए स्वर अक्षर सीखें",
            "audio": "audio/lesson_001_slide_1.mp3"
          },
          {
            "type": "interactive",
            "content": {
              "letters": ["अ", "आ", "इ", "ई"],
              "audio": "audio/lesson_001_slide_2.mp3"
            }
          }
        ]
      },
      "assessment": {
        "items": ["item_001", "item_002", "item_003"]
      }
    }
  ]
}
```

## 🔐 Security Architecture

### Authentication & Authorization
- **JWT Tokens**: Stateless authentication
- **Refresh Tokens**: Secure token renewal
- **Role-based Access**: User, Admin, Content Creator
- **API Security**: Rate limiting, input validation

### Data Protection
- **Encryption**: AES-256 for sensitive data
- **HTTPS**: TLS 1.3 for all communications
- **Data Privacy**: GDPR compliance
- **Audit Logging**: Complete activity tracking

## 📊 Analytics & Monitoring

### Learning Analytics
- **User Behavior**: Learning patterns, time spent
- **Performance Metrics**: Success rates, error analysis
- **Content Effectiveness**: Lesson completion rates
- **Adaptive Learning**: Difficulty adjustment algorithms

### System Monitoring
- **Application Performance**: Response times, error rates
- **Infrastructure**: Server health, database performance
- **User Experience**: App crashes, performance issues
- **Business Metrics**: User acquisition, retention

## 🚀 Deployment Architecture

### Android App Deployment
- **Build Pipeline**: GitHub Actions
- **Testing**: Unit tests, UI tests, integration tests
- **Distribution**: Google Play Console
- **Updates**: In-app updates with offline fallback

### Backend Deployment
- **Containerization**: Docker
- **Orchestration**: Kubernetes
- **Cloud Platform**: AWS/Azure
- **CI/CD**: Automated deployment pipeline

### Content Delivery
- **CDN**: Global content distribution
- **Caching**: Multi-layer caching strategy
- **Versioning**: Content version management
- **Rollback**: Emergency content rollback

## 🔄 Data Flow

### Learning Flow
1. User opens app → Check local content
2. If offline → Use cached content
3. If online → Sync with server
4. Start lesson → Load content from local DB
5. Complete lesson → Save progress locally
6. Sync progress → Upload to server when online

### Assessment Flow
1. Start assessment → Load items from local DB
2. Answer questions → Save responses locally
3. Submit assessment → Calculate score locally
4. Sync results → Upload to server when online
5. Check promotion → Auto-promote if ≥80%

### Content Sync Flow
1. App startup → Check for content updates
2. Download new content → Store in local DB
3. Update content index → Mark as available
4. Notify user → New content available
5. Background sync → Regular content checks

## 🎨 UI/UX Architecture

### Design System
- **Material Design 3**: Modern Android design
- **Devanagari Typography**: Noto Sans/Serif Devanagari
- **Color Palette**: Cultural and accessible colors
- **Iconography**: Custom Devanagari-aware icons

### Navigation
- **Single Activity**: Compose-based navigation
- **Bottom Navigation**: Main sections
- **Deep Linking**: Direct content access
- **Back Navigation**: Intuitive user flow

### Accessibility
- **WCAG 2.1 AA**: Full accessibility compliance
- **Screen Reader**: TalkBack support
- **High Contrast**: Visual accessibility
- **Font Scaling**: Dynamic text sizing

## 🔧 Development Workflow

### Code Quality
- **Static Analysis**: SonarQube integration
- **Code Review**: Pull request workflow
- **Testing**: Comprehensive test coverage
- **Documentation**: Inline and external docs

### Release Management
- **Version Control**: Semantic versioning
- **Release Notes**: Automated changelog
- **Rollback Strategy**: Emergency rollback procedures
- **Feature Flags**: Gradual feature rollout

