# MyNote

MyNote is a Kotlin Android app for creating and viewing notes. Each note has a title, content, and a priority.

## Key Features

`AddNoteActivity` handles note entry. `DetailActivity` displays the note selected from the list.

## Technology Stack

Kotlin, Android

## Run locally

Open the root Gradle project in Android Studio. Sync dependencies, select an emulator on API 33 or later and run the app configuration.

## User Flow and Note Model

```mermaid
%%{init: {"theme": "neutral"}}%%
flowchart TD
    A["Open the notes list"] --> B["Open Add Note"]
    B --> C["Enter title, content and priority"]
    C --> D["Save note and return to the list"]
    A --> E["Select an existing note"]
    E --> F["Read the note details"]
    D -.-> G["Note model: title, content, priority"]
    F -.-> G
```
