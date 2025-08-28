# Aarino Hindi Educator

A comprehensive Hindi learning app that mirrors the DBHPS pathway—Parichaya → Prathmik → Madhyama—with auto-promotion when users score ≥80%.

## 🎯 App Overview

**Aarino Hindi Educator** is an Android-first, offline-friendly Hindi learning application designed to provide structured learning following the official DBHPS (Delhi Board of Hindi Public Schools) curriculum pathway.

### Learning Levels
- **Parichaya (Beginner)**: Devanagari letters, mātrā-s, barakhadi, basic greetings, numbers, simple sentences
- **Prathmik (Level-1)**: Fluent akshara-to-sound mapping, common vocabulary, simple grammar, sentence patterns
- **Madhyama (Level-2)**: Advanced grammar, narrative writing, translation, comprehension, oral viva

## 🏗️ Project Structure

```
AI_Hindi/
├── android-app/                 # Android application (Kotlin + Jetpack Compose)
├── backend/                     # Backend services and APIs
├── content-management/          # Content creation and management tools
├── database/                    # Database schemas and migrations
├── docs/                        # Documentation and specifications
├── resources/                   # Learning resources and assets
└── tools/                       # Development and deployment tools
```

## 🚀 Quick Start

### Prerequisites
- Android Studio Arctic Fox or later
- Kotlin 1.8+
- Java 11+
- Node.js 16+ (for backend)
- PostgreSQL 13+ (for database)

### Installation
1. Clone the repository
2. Set up the Android project in `android-app/`
3. Configure the backend in `backend/`
4. Initialize the database
5. Import learning content

## 📱 Features

### Core Learning Modules
- **M0. Onboarding**: Placement quiz with adaptive assessment
- **M1. अक्षर & ध्वनि**: Letters, mātrā-s, conjuncts with tracing
- **M2. शब्द भंडार**: Themed vocabulary packs
- **M3. व्याकरण**: Bite-size grammar lessons
- **M4. प्रयोग/उपयोग**: Dialogues, role-plays, reading aloud
- **M5. लेखन**: Progressive writing exercises
- **M6. पुनरावृत्ति**: Spaced repetition and revision
- **M7. परीक्षण**: Level-based assessments

### Technical Features
- Offline-first architecture
- Devanagari font support (Noto Sans/Serif)
- Text-to-Speech (TTS) for pronunciation
- Speech-to-Text (STT) for dictation
- Handwriting recognition for Devanagari
- Adaptive learning algorithms
- Progress tracking and analytics

## 🎓 Assessment System

### Test Structure (60-90 minutes)
- **Reading (20%)**: Letters/words → passages (timed)
- **Listening (15%)**: Dictation, minimal pairs
- **Grammar (25%)**: MCQ, cloze, matching, transformations
- **Usage (20%)**: Dialogue choice, picture-based prompts
- **Writing (20%)**: Sentence → short paragraph

### Promotion Criteria
- **Auto-promotion**: Score ≥80% unlocks next level
- **Remediation**: <80% triggers targeted practice modules
- **Certificate**: Level badges upon completion

## 🔧 Technology Stack

### Frontend
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with Clean Architecture
- **Database**: Room (SQLite)
- **Networking**: Retrofit + OkHttp
- **Audio**: Android TTS + ML Kit STT

### Backend
- **Language**: Node.js/TypeScript
- **Framework**: Express.js
- **Database**: PostgreSQL
- **Authentication**: JWT
- **File Storage**: AWS S3

### Content Management
- **Format**: JSON-based content packs
- **Versioning**: Semantic versioning
- **Distribution**: CDN with offline fallback

## 📊 Data Model

### Core Entities
- **User**: Profile, progress, preferences
- **Level**: Parichaya, Prathmik, Madhyama
- **Module**: Learning modules (M0-M7)
- **Lesson**: Individual learning units
- **Item**: Assessment questions and exercises
- **Attempt**: User responses and performance
- **Test**: Assessment sessions
- **Score**: Performance metrics

## 🎨 UI/UX Design

### Design Principles
- **Accessibility**: WCAG 2.1 AA compliance
- **Responsive**: Adaptive layouts for different screen sizes
- **Cultural**: Devanagari-first design language
- **Progressive**: Clear learning pathways with visual progress

### Color Scheme
- Primary: Deep Blue (#1E3A8A)
- Secondary: Warm Orange (#F59E0B)
- Success: Green (#059669)
- Warning: Amber (#D97706)
- Error: Red (#DC2626)

## 📚 Content Sources

### Official References
- DBHPS (Delhi Board of Hindi Public Schools) curriculum
- Kendriya Hindi Sansthan materials
- Central Hindi Training Institute resources

### Textbook Mapping
- DBHPS Parichaya "new syllabus" books
- DBHPS Madhyama curriculum materials
- Public domain Hindi learning resources

## 🔒 Security & Privacy

- **Data Encryption**: AES-256 for sensitive data
- **User Privacy**: GDPR-compliant data handling
- **Content Protection**: DRM for premium content
- **Secure Sync**: End-to-end encrypted data synchronization

## 📈 Analytics & Insights

### Learning Analytics
- Skill mastery tracking
- Error pattern analysis
- Learning path optimization
- A/B testing for lesson effectiveness

### Performance Metrics
- User engagement rates
- Completion rates by level
- Time-to-mastery analysis
- Drop-off point identification

## 🚀 Deployment

### Android App
- **Distribution**: Google Play Store
- **Updates**: In-app updates with offline fallback
- **Monitoring**: Firebase Crashlytics

### Backend Services
- **Hosting**: AWS/Azure cloud infrastructure
- **Scaling**: Auto-scaling based on demand
- **Monitoring**: Application performance monitoring

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- DBHPS for curriculum structure
- Kendriya Hindi Sansthan for educational resources
- Open source community for development tools
- Hindi language experts for content validation

## 📞 Support

For support and questions:
- Email: support@aarino-hindi.com
- Documentation: [docs.aarino-hindi.com](https://docs.aarino-hindi.com)
- Community: [community.aarino-hindi.com](https://community.aarino-hindi.com) 
