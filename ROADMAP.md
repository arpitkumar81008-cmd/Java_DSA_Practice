# Full-Stack Java + DSA Mastery Roadmap

## Coaching Rules & Session Protocol
1. **Ask Before Acting (Strict Rule):** Never create/edit files, create folders, or run terminal commands without asking permission first.
2. **Always Maintain `MEMORY.md`:** At the start of any new chat/session, read `MEMORY.md` and `ROADMAP.md` first. At the end of **every** session, always update `MEMORY.md` (asking permission first) so nothing is ever forgotten.
3. **Hands-On Concept First (in VS Code):** Teach one focused concept and create a starter `.java` file (method stub + test cases, zero spoilers) in the workspace so the user codes directly in VS Code and the assistant reviews their saved file.
4. **LeetCode on `leetcode.com` (Zero Spoilers):** Provide exact LeetCode `#`, Title, and URL—no hints or solution code upfront. User solves & submits directly on LeetCode to build their profile.
5. **Socratic Debugging & Review:** Guide via questions, edge-case dry runs, and Big-O prompts rather than giving direct answers.
6. **Project-Driven Learning:** Build CLI, Web Frontend, and Full-Stack Java + HTML/CSS/JS projects continuously across stages.

---

## Weekly Study Timetable (Flexible 7-Day Rhythm)
Designed so Java + DSA momentum stays strong every week while building HTML, CSS, and JavaScript steadily from zero—converging into **Full-Stack Java Web Apps** by Stage 4–5.

| Day | Track | Focus | Daily Output |
| :--- | :--- | :--- | :--- |
| **Mon** | Java + DSA | New Core Java / OOP / Collections Concept | Hands-on snippet + 1 LeetCode problem |
| **Tue** | Java + DSA | DSA Pattern Practice & Edge-Case Mastery | 1–2 LeetCode problems on `leetcode.com` |
| **Wed** | **Web Dev (HTML/CSS/JS)** | Hands-on Frontend Lesson + Mini UI Build | Build/style an interactive web component |
| **Thu** | Java + DSA | New Java / DSA Concept | Hands-on snippet + 1 LeetCode problem |
| **Fri** | Java + DSA | DSA Revision / Timed Problem Solving | 1–2 LeetCode problems (no notes) |
| **Sat** | **Web Dev + Project Day** | Java CLI Project **OR** Frontend Mini-Project (later: connecting JS `fetch()` to Java Backend!) | Feature milestone in project folder |
| **Sun** | Light Review / Buffer | Catch-up day, revise `MEMORY.md` notes, or rest | Optional 1 easy LeetCode streak problem |

*(Note: If you drop in on any day regardless of schedule, just say **"Let's do Java/DSA"**, **"Let's do Web Dev"**, or **"Project mode"** and we pick up right from `MEMORY.md`!)*

---

## Dual-Track Curriculum & Progress Tracker

### Track A: Java, DSA & Backend Engineering

#### Stage 1: Core Java & OOP Upgrade
- [x] **1.1:** Edge-Case Thinking, `Integer.MIN_VALUE`, & Java Memory Model (Stack vs. Heap, `==` vs `.equals()`) *(Completed 2026-11-25 — Solved LeetCode #414)*
- [x] **1.2:** `String` Pool & Mastering `StringBuilder` for DSA *(Completed 2026-12-24 — Solved LeetCode #1768)*
- [x] **1.3:** Classes, Constructors, `this`, & `static` in JVM Memory *(Completed 2026-12-27 — Solved LeetCode #1603)*
- [x] **1.4:** Inheritance, `super`, & Runtime Polymorphism (Overloading vs. Overriding) *(Completed 2026-12-29 — Solved LeetCode #121)*
- [x] **1.5:** `abstract` Classes vs. `interface`s & Multi-File `package`s *(Completed 2026-12-29 — Solved LeetCode #283)*
- [x] **1.6:** Exception Handling (`try-catch-finally`, Checked vs. Unchecked, Custom Exceptions) *(Completed 2026-12-30 — Solved LeetCode #268)*
- [ ] **Project A1 (CLI):** Multi-Package *Campus / Personal Banking System* (`05-projects/`)

#### Stage 2: Java Collections & Modern Java Power-Up
- [ ] **2.1:** Generics `<T>`, Wrapper Classes (`Integer` vs `int`), Autoboxing, & `ArrayList`
- [ ] **2.2:** Hashing Internals, `HashSet`, & `HashMap` (`O(1)` Lookups & Frequency Maps)
- [ ] **2.3:** `Deque` (Stack & Queue) & `PriorityQueue` (Min-Heap / Max-Heap)
- [ ] **2.4:** Custom Sorting (`Comparable`, `Comparator`, Lambdas `->`) & Streams Intro
- [ ] **Project A2 (CLI):** *Smart Expense & Analytics Engine* (HashMap/PriorityQueue top-K analytics)

#### Stage 3: Placement DSA Mastery (on `leetcode.com`)
- [ ] **3.1:** Arrays — Prefix Sums, Kadane's Algorithm, Two Pointers, Sliding Window
- [ ] **3.2:** Binary Search — Classic, Search on Answer, Rotated Arrays
- [ ] **3.3:** Recursion, Merge/Quick Sort, & Backtracking
- [ ] **3.4:** Linked Lists — Fast/Slow Pointers, Reversal, Cycle Detection
- [ ] **3.5:** Stacks & Queues — Monotonic Stack, Next Greater Element, Valid Parentheses
- [ ] **3.6:** Binary Trees & BSTs — DFS/BFS Traversals, Height/Diameter, LCA
- [ ] **3.7:** Heaps, Greedy Algorithms, & Intervals
- [ ] **3.8:** Graphs — BFS, DFS, Topological Sort, Shortest Paths (Dijkstra)
- [ ] **3.9:** Dynamic Programming — Memoization to Tabulation (1D & 2D DP)
- [ ] **Project A3 (Library):** *Build Your Own Generic Collections* (`MyArrayList<T>`, `MyLinkedList<T>`, `MyHashMap<K,V>`)

#### Stage 4: Core Backend Foundations
- [ ] **4.1:** File I/O (`java.nio.file`), JSON Serialization, & Logging
- [ ] **4.2:** Maven Build Tool, JUnit 5 Testing, & Git Workflow
- [ ] **4.3:** Multithreading, Concurrency (`ExecutorService`), & Java `HttpServer` Basics
- [ ] **4.4:** Relational Databases, SQL, & JDBC
- [ ] **Project A4 (Bridge to Web!):** Connect your HTML/CSS/JS Frontend to a lightweight Java HTTP API!

#### Stage 5: Real-World Full-Stack Backend (Spring Boot + Web UI)
- [ ] **5.1:** Spring Boot Architecture, Dependency Injection, & REST Controllers (`@RestController`, CORS)
- [ ] **5.2:** Spring Data JPA + SQL Database, Validation, & Global Exception Handling
- [ ] **5.3:** Authentication (JWT / Spring Security) & Deployment
- [ ] **Project A5 (Full-Stack Capstone):** Complete **Spring Boot REST Backend + HTML/CSS/JS Frontend** Web Application

---

### Track B: Web Development Foundations (HTML, CSS, JavaScript)

#### Module W1: Semantic HTML5 & Page Structure (`06-web-dev/`)
- [ ] **W1.1:** How the Browser & HTTP Work, Semantic Tags (`header`, `main`, `section`, `article`), Links & Lists
- [x] **W1.2:** Forms, Inputs, Validation Attributes, & Tables *(Completed 2026-12-29 — `HTMLStep1` & `HTMLStep2`)*
- [ ] **Mini-Build W1:** Personal Developer Portfolio & DSA Progress Skeleton Page

#### Module W2: Modern CSS3 & Responsive Layouts
- [x] **W2.1:** Box Model (`margin`, `border`, `padding`), Selectors, Typography, & Colors/Variables *(Completed 2026-12-30 — Profile Card with Avatar)*
- [ ] **W2.2:** Flexbox Mastery (1D Alignment, Navbars, Cards)
- [ ] **W2.3:** CSS Grid & Responsive Design (`@media` queries, mobile-first layouts)
- [ ] **Mini-Build W2:** Styled Responsive Dashboard UI (which we will later power with Java!)

#### Module W3: JavaScript From Zero (Compared Side-by-Side with Java!)
- [ ] **W3.1:** JS Variables (`let`/`const`), Types, Functions, Arrays, & Objects (contrasted with Java's strict types)
- [ ] **W3.2:** DOM Manipulation & Event Listeners (clicking buttons, reading form inputs, updating the UI live)
- [ ] **W3.3:** `localStorage`, JSON, Promises, `async/await`, & `fetch()` API
- [ ] **Mini-Build W3:** Interactive Expense / Task Tracker UI in the Browser (ready to swap `localStorage` for your Java Backend API in Stage 4/5!)
