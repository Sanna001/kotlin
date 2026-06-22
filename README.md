# Practice 3 — Media Platform: Content Library

## Context

You are building the core domain layer of a streaming platform. The system handles content cataloguing, type-safe playback results, a generic content library, a ranked content library, and a playlist engine. Your task is to replace every `TODO()` with a correct implementation.

## Getting started

**Prerequisites:** JDK 21 and an internet connection (Gradle downloads dependencies automatically).

Clone the repository and open it in IntelliJ IDEA. The IDE will import the Gradle project automatically. Alternatively, build from the terminal:

```bash
./gradlew build
```

## Your task

There are four files to implement, each covering specific concepts from the lecture.

Do not modify the test files or any build configuration.

## Files to implement

### `ContentExceptions.kt` — custom exception hierarchy, `Nothing`, `require`, `check`, `Closeable`

The exception hierarchy is already defined. Implement the three top-level functions and `MediaSession`.

| Function | Behaviour |
|---|---|
| `notFound(id)` | Throws `ContentNotFoundException`. Return type must be annotated as `Nothing` |
| `validateDuration(seconds)` | Throws `IllegalArgumentException` if `seconds ≤ 0`. Use `require` |
| `requireSubscription(userId, hasSubscription)` | Throws `IllegalStateException` if `hasSubscription` is `false`. Use `check`. The message must include `userId` |

**Exception hierarchy:**

```
ContentException
├── ContentNotFoundException(id: String)
├── InvalidDurationException(seconds: Int)
└── AccessDeniedException(userId: String, contentId: String)
```

#### `MediaSession`

A class implementing `Closeable` that represents an active streaming session.

| What to implement | Behaviour |
|---|---|
| `stream()` | Returns a string containing `contentId`. Throws `IllegalStateException` if `isOpen` is `false` |
| `close()` | Sets `isOpen` to `false` |

Use `MediaSession` with the `use` extension to ensure it is always closed — even when `stream()` throws.

---

### `PlaybackResult.kt` — sealed classes, covariant `out T`, generic extension functions

The sealed class hierarchy is already defined. Implement the four extension functions.

```
PlaybackResult<out T>
├── Success<out T>(data: T)
└── Failure (: PlaybackResult<Nothing>)
      ├── NotFound(id: String)
      ├── AccessDenied(reason: String)
      ├── InvalidContent(reason: String)
      └── PlaybackError(reason: String)
```

| Function | Behaviour |
|---|---|
| `getOrNull()` | Returns `data` for `Success`, `null` for any `Failure` |
| `getOrDefault(default)` | Returns `data` for `Success`, `default` for any `Failure` |
| `isSuccess()` | Returns `true` for `Success`, `false` for any `Failure` |
| `errorMessageOrNull()` | Returns `null` for `Success`; for each `Failure` returns a message that includes the variant's field value (`id` or `reason`) |

Use a `when` expression — the compiler will warn you if a case is missing.

---

### `ContentLibrary.kt` — generic class with type constraint, `Nothing`, `runCatching`, `where`

The `Content` interface and the `Track`, `Podcast`, `Video` data classes are already provided. Implement `ContentLibrary<T : Content>`, the `safeFind` extension, and `RankedLibrary`.

#### `ContentLibrary<T : Content>`

| What to implement | Behaviour |
|---|---|
| `add(content)` | Stores content by `id`, returns it |
| `findById(id)` | Returns the content, or `null` if absent |
| `findByIdOrThrow(id)` | Returns the content, or calls `notFound(id)` |
| `remove(id)` | Removes content; returns `true` if it existed, `false` otherwise |
| `findAll()` | Returns all stored content as a list |
| `totalDuration()` | Sum of `durationSeconds` across all content |
| `count()` | Number of stored items |
| `safeFind(id)` | Wraps `findByIdOrThrow` with `runCatching`; returns `PlaybackResult.Success` on hit, `PlaybackResult.Failure.NotFound` on miss |

#### `RankedLibrary<T> where T : Content, T : Comparable<T>`

A generic library that requires its type parameter to be both `Content` and `Comparable`. Implement using the stored map.

| What to implement | Behaviour |
|---|---|
| `add(content)` | Stores content by `id`, returns it |
| `findTop()` | Returns the item with the highest natural order, or `null` if empty |
| `findBottom()` | Returns the item with the lowest natural order, or `null` if empty |
| `findInRange(from, to)` | Returns all items `x` where `from ≤ x ≤ to` |

---

### `Playlist.kt` — covariance (`out`), contravariance (`in`), `reified`

The `ContentSource<out T>` and `ContentProcessor<in T>` interfaces are already defined. Implement `Playlist<T : Content>` and the `asContentListOrNull` extension function.

| What to implement | Behaviour |
|---|---|
| `process(content)` | Adds content to the end of the queue |
| `peek()` | Returns the first item without removing it, or `null` if empty |
| `poll()` | Removes and returns the first item, or `null` if empty |
| `size()` | Number of items in the queue |
| `isEmpty()` | `true` if the queue has no items |
| `asContentListOrNull<T>()` | Extension on `List<*>` — returns the list cast to `List<T>` if **every** element is of type `T`, or `null` if any element is not |

**Variance:**

`ContentSource<out T>` is **covariant** — a `Playlist<Track>` can be assigned to a `ContentSource<Content>` variable.

`ContentProcessor<in T>` is **contravariant** — a `Playlist<Content>` can be assigned to a `ContentProcessor<Track>` variable.

---

## Running the tests

```bash
./gradlew test
```

Before you implement anything, almost all tests fail — that is expected. Your goal is to make **all 68 tests pass**.

```
> Task :test FAILED
68 tests completed, 65 failed   ← expected starting state
```

```
> Task :test
BUILD SUCCESSFUL                ← target state
```

You can also run tests from inside IntelliJ IDEA by clicking the green arrow next to the test class or individual test method.

## Rules

- Implement your solutions only inside the four source files.
- Do not modify the test files or any build configuration.
- Only language features from Lecture 3 are needed.
