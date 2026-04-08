# AI Agent Guide for JavaCollections

This repo is an IntelliJ IDEA Java module used as a small sandbox for experimenting with Java code (e.g., collections). It currently has a single source file and no build tool (no Maven/Gradle).

## Repo layout
- `JavaCollections.iml` – IntelliJ module configuration. **Do not edit** this file programmatically.
- `.idea/` – IDE metadata. Avoid automated edits.
- `src/` – all Java source files live here.
  - `src/Main.java` – current entry point and only source file.

## Execution model
- The project is intended to be run from **IntelliJ IDEA**, not the command line.
- `src/Main.java` currently uses IntelliJ template style with a top-level `void main()` and `IO.println(...)` calls, plus a simple `for` loop to print `i = 1..5`.
- When modifying `Main.java`, preserve at least one runnable `main`-style entry so existing run configurations continue to work.

## Adding new examples / code
- Place all new Java files under `src/` and keep package usage simple (or omit packages entirely, matching the current `Main.java`).
- Prefer small, focused examples that can be run individually from IntelliJ (each with its own `main` method) rather than complex frameworks.
- When adding collections-focused examples, rely on the standard library (`java.util.*`) and avoid introducing external dependencies or build tools unless explicitly requested.

## Conventions observed in this repo
- Very lightweight structure: a single source root and no tests or resources directories.
- No explicit JDK version in the repo; the module inherits the JDK from the IDE (`inheritedJdk` in `JavaCollections.iml`). Avoid features that require very new Java versions unless you also update project settings.
- Output is currently done via `IO.println(...)` in `Main.java`, which is part of the IntelliJ template. If you switch to standard Java (`System.out.println`), update all related calls consistently.

## Safe vs. risky edits for agents
- **Safe**
  - Adding new example classes under `src/`.
  - Refactoring `Main.java` to cleaner Java code as long as a runnable entry point remains and behavior stays simple and demonstrative.
  - Introducing basic packages (e.g., `collections.list`, `collections.map`) if you also move files consistently.
- **Risky**
  - Editing `JavaCollections.iml` or `.idea/` files.
  - Introducing Maven/Gradle or external libraries without clear instructions, as this changes how the project is built and run.
  - Removing or significantly changing the main entry point without updating IntelliJ run configurations.

## How agents can be most helpful here
- Generate small, self-contained Java examples (especially around collections) that can live under `src/`.
- Gradually evolve `Main.java` from the IntelliJ template into a clearer entry point (e.g., delegating to other demo classes), while keeping it runnable.
- Add inline comments that explain collection behaviors and iteration logic, keeping the code educational and easy to run from the IDE.

