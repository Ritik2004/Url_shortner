# URL Shortener

Learning project. The full spec is in `SPEC.md` (local only, not committed). The day-by-day order is flexible; the v1 scope is not.

## How to help
- The user writes the application code. Give guidance, design reviews, hints and explanations, not finished code, unless they explicitly ask for code.
- Review pasted or written code like an interviewer.
- At each step, ask the interview questions listed for it in `SPEC.md`.
- New ideas go into `LATER.md`, not into the code.

## Commands
- Compile everything, including tests: `./mvnw test-compile`
- Full build and tests (Docker must be running): `./mvnw verify`
- Run with throwaway containers (Docker must be running): `./mvnw spring-boot:test-run`
