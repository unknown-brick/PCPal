# PCPal: Smart Build Checker for Beginner PC Builders

## 1. Project Title
**PCPal: Smart Build Checker for Beginner PC Builders**

## 2. Project Description
PCPal is a Java console-based application that helps beginner PC builders pick hardware parts, check compatibility, view estimated total cost and power draw, and save or load builds locally.

## 3. Problem Being Addressed
Choosing compatible PC parts can be confusing and costly for beginners due to socket rules, memory types, case form factors, GPU length limits, and power supply wattage requirements. A single mismatch can waste money or delay a build.

## 4. Project Objectives
- Let users select components by category or by typing a part name (`CPU`, `Motherboard`, `RAM`, `GPU`, `PSU`, `Storage`, and `Case`) with typo suggestions.
- Check compatibility across sockets, RAM types, motherboard/case form factors, GPU clearance, and PSU wattage draw.
- Display total estimated cost and total power draw (`W`) for the active build.
- Support saving and loading builds from a local text file (`saved_build.txt`) with input validation and custom exception handling.
- Apply core Object-Oriented Programming (OOP) principles across modular Java classes.

## 5. Target Users
- First-time PC builders checking part compatibility before buying
- Students learning hardware basics and Object-Oriented Programming
- Budget builders comparing build costs and power requirements

## 6. Main Features
- Boxed terminal menus with auto-sized borders for lists and build summaries.
- Category browsing and direct component name search with typo suggestions and `Y/N` replacement confirmation.
- Compatibility verification throwing `IncompatibleComponentException` with specific mismatch reasons.
- Cost and power summary (`$` and `W`).
- Save/load build persistence via `BuildStorage`.
- Input validation for blank entries, invalid numbers, menu ranges, `Y/N` prompts, and file errors.

## 7. Technologies Used
- Java (JDK)
- Visual Studio Code
- Git & GitHub

## 8. Team Members and Roles
- **[Member 1 Name]** – Core classes (`Component`, subclasses), compatibility checks
- **[Member 2 Name]** – `PartCatalog` search/suggestions, `BuildStorage` file I/O
- **[Member 3 Name]** – `Main` console UI, input validation, screenshots, documentation

## 9. OOP Concepts Demonstrated
- **Abstraction:** `Component` is an `abstract` class with shared fields and abstract methods (`getCategory()`, `getSpecs()`, `isCompatibleWith(Component)`).
- **Encapsulation:** Fields in `Component`, subclasses, `Build`, `PartCatalog`, and `BuildStorage` are `private` with controlled getters, setters, and checks.
- **Inheritance:** `CPU`, `Motherboard`, `RAM`, `GPU`, `PSU`, `Storage`, and `Case` extend `Component`.
- **Polymorphism:** Collections of `Component` call subclass implementations of `getSpecs()`, `getCategory()`, and `isCompatibleWith(Component)` at runtime.

## 10. Instructions for Running the Program
1. Open the `PCPal` project folder in Visual Studio Code or a terminal (with JDK installed).
2. Compile and run from `src/`:
   ```bash
   cd src
   javac *.java
   java Main

## 11. Sample Screenshots

### TC-01: Menu & Input Validation
![TC-01 Menu and Input Validation](screenshots/TC-01-Menu/Screenshot%202026-11-30%20211332.png)

### TC-02: Browse by Category & Replacement Prompt
![TC-02 Browse by Category](screenshots/TC-02-Category/Screenshot%202026-11-30%20212130.png)

### TC-03: Type Component Name & Typo Suggestions
![TC-03 Type Component Name](screenshots/TC-03-Type-Component-Name/Screenshot%202026-11-30%20213106.png)

### TC-04: Incompatible Build Check
![TC-04 Incompatible Build](screenshots/TC-04-Incompatible-Build/Screenshot%202026-11-30%20213729.png)

### TC-05: Compatible Build, Summary & Save/Load
![TC-05 Compatible Build and Save/Load](screenshots/TC-05-Compatible-Build/Screenshot%202026-11-30%20215009.png)