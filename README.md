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
- Alday, Erick Matthew A. – Core classes (`Component`, subclasses), compatibility checks
- Bello, Jetli B. – `PartCatalog` search/suggestions, `BuildStorage` file I/O
- De Ramon, Carl Adrian A. – `Main` console UI, input validation, screenshots, documentation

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
![TC-01 Menu and Input Validation](https://github.com/unknown-brick/PCPal/tree/Screenshots/TC-01-Menu)

### TC-02: Browse by Category & Replacement Prompt
![TC-02 Browse by Category](https://github.com/unknown-brick/PCPal/tree/Screenshots/TC-02-Category)

### TC-03: Type Component Name & Typo Suggestions
![TC-03 Type Component Name](https://github.com/unknown-brick/PCPal/tree/Screenshots/TC-03-Type-Component-Name)

### TC-04: Incompatible Build Check
![TC-04 Incompatible Build](screenshots/TC-04-Incompatible-Build/Screenshot%202026-11-30%20213729.png)

### TC-05: Compatible Build, Summary & Save/Load
![TC-05 Compatible Build and Save/Load](https://github.com/unknown-brick/PCPal/tree/Screenshots/TC-05-Compatible-Build)

## 12. Known Limitations
* Console-based CLI interface only (no graphical user interface).
* Relies on a fixed/predefined component catalog rather than live online part pricing or real-time stock feeds.
* Compatibility rules cover core PC build checks (such as CPU socket, RAM type, case form factor, and wattage/compatibility constraints) rather than every niche edge case or physical clearance measurement.
* File save/load handles local text/file persistence rather than a full database or multi-user cloud sync.

## 13. Future Improvements
* Add a graphical user interface (GUI) using JavaFX or Swing.
* Expand the component catalog and add support for importing/exporting JSON or CSV part lists.
* Add deeper compatibility checks (such as cooler height vs. case clearance, GPU length, and exact PSU headroom recommendations).
* Support multiple named saved builds and build comparison.

## 14. Project Contributors
* **Erick Matthew Alday** ([@kazehxya](https://github.com/kazehxya)) — Project paper, presentation deck (PPT), and presentation flow/planning
* **Jetli Bello** ([@unknown-brick](https://github.com/unknown-brick)) — Initial concept and PC build compatibility idea (CPU, GPU, and part compatibility rules), Github release.
* **Adrian** ([@Cryptic-Fox-11](https://github.com/Cryptic-Fox-11)) — OOP architecture, compatibility & file I/O verification, test evidence (`TC-01`–`TC-05`), UML diagram, `README.md`.
  
