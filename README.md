# RadioAlura

Plain Java OOP exercise modeling a music and podcast streaming platform. Demonstrates inheritance, interfaces, and polymorphism through an audio content hierarchy.

---

## Technologies

| Technology | Detail |
|---|---|
| Java | 11+ |
| Plain Java (no framework) | — |

---

## Project Structure

```
src/com/aluracursos/radioalura/
├── modelos/
│   ├── Audio.java
│   ├── Cancion.java
│   ├── Podcast.java
│   └── MisFavoritos.java
└── principal/
    └── Principal.java
```

---

## Features

- `Audio` base class extended by `Cancion` (song) and `Podcast`
- `MisFavoritos` collection to manage and display favorite audio items
- Demonstrates polymorphism, encapsulation, and OOP hierarchy

---

## Getting Started

### Prerequisites

- Java 11+

### Run

Compile and run from your IDE or:

```bash
javac -d out src/com/aluracursos/radioalura/principal/Principal.java
java -cp out com.aluracursos.radioalura.principal.Principal
```

---

## Author

**C4mb3r0s** — [github.com/C4mb3r0s](https://github.com/C4mb3r0s)
