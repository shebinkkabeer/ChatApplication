# Offline Chatbot App (Android - MVVM + Room)

## Overview
This is a fully offline chatbot Android application built using MVVM Clean architecture.  
It uses a local Room database seeded from assets and performs simple keyword-based matching to return relevant answers.

---

## Features
- Offline Q&A chatbot
- Local Room database (seeded from assets)
- Keyword-based matching logic
- Search functionality over stored questions
- Feedback system (helpful / not helpful)
- MVVM architecture with Clean separation
- Kotlin Coroutines + Flow
- Hilt dependency injection

---

## Architecture
Presentation Layer:
- ChatScreen (Jetpack Compose)
- ChatViewModel

Domain Layer:
- UseCases:
  - GetBestAnswerUseCase
  - SearchQuestionsUseCase
  - MarkHelpfulUseCase
  - MarkNotHelpfulUseCase
- SimpleMatcher (keyword scoring logic)

Data Layer:
- Room Database
- DAO
- Seeder (loads JSON from assets)

---

## Matching Approach
A lightweight keyword-overlap scoring algorithm is used:
- Splits user query into words
- Matches words against stored questions
- Returns highest scoring answer
- Falls back to default message if no match found

---

## How to Run
1. Clone repository
2. Open in Android Studio
3. Build project (Gradle sync)
4. Run on emulator/device

---

## Future Improvements
- TF-IDF or embedding-based semantic search
- Better NLP-based intent detection
- Offline ML model integration
- Cloud sync for feedback learning

---

## Offline Sync Idea (Interview Question)
To sync user feedback across devices without sending raw queries:
- Store anonymized embeddings or hashed intent signals
- Sync only aggregated weights per QA item
- Use conflict-free replicated data structures (CRDTs)

---

## Tech Stack
- Kotlin
- Jetpack Compose
- Room DB
- Hilt
- Coroutines + Flow