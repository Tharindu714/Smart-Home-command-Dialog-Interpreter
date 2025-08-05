# Smart Home Command Interpreter

A **Smart Home Command Interpreter** is a desktop Java application that demonstrates the **Interpreter Design Pattern** in action. Through an intuitive Swing-based GUI, users can enter natural-language commands (e.g., "turn on kitchen light", "increase temperature by 5"), which are parsed, interpreted, and executed by the system.

---

## 📋 Table of Contents

1. [Introduction](#introduction)
2. [Features](#features)
3. [Interpreter Pattern Theory](#interpreter-pattern-theory)
4. [Architecture & Code Structure](#architecture--code-structure)
5. [Getting Started](#getting-started)
6. [Usage](#usage)
7. [UML Diagram](#uml-diagram)
8. [GUI Screenshot](#gui-screenshot)
9. [License](#license)

---

## Introduction

Modern smart homes rely on voice or text commands to control devices. Hard‑coding each possible command quickly becomes unmanageable. The **Interpreter Pattern** provides a flexible way to parse and execute user instructions by defining a language grammar and interpreter objects for each expression.

In this project, we implement an Interpreter that handles:

* Turning devices on/off (`TurnOnExpression`, `TurnOffExpression`)
* Adjusting temperature (`TemperatureExpression`)
* Easily extending to new commands without modifying core logic

A polished Swing GUI encapsulates the interpreter, offering a dropdown of common commands and a log of user inputs and system responses.

---

## Features

* **Editable Command Dropdown**: Quickly select or type any supported command.
* **Dynamic Log Area**: Real-time display of user commands and system feedback.
* **Interpreter Pattern Core**: Clean separation of parsing logic and expression evaluation.
* **Rounded, Undecorated Dialog**: Modern, dialog‑style window with custom shape.
* **Error Handling**: Graceful messages for unknown or malformed commands.

---

## Interpreter Pattern Theory

The **Interpreter Pattern** is a behavioral design pattern that defines a representation for a language's grammar along with an interpreter that uses this representation to interpret sentences in the language.

### Key Participants

1. **AbstractExpression** (`Expression` interface)

   * Declares an `interpret()` method that all concrete expressions implement.

2. **TerminalExpression** (`TurnOnExpression`, `TurnOffExpression`, `TemperatureExpression`)

   * Implements the `interpret()` method for each grammar rule (e.g., "turn on X").

3. **NonterminalExpression** (not explicitly required here)

   * Combines one or more expressions (useful for complex languages).

4. **Context** (`CommandInterpreter`)

   * Parses the raw input string, selects the appropriate `Expression`, and delegates interpretation.

5. **Client** (`CommandDialog` & `SmartHomeInterpreterApp`)

   * Builds the GUI, captures user input, and invokes the interpreter.

### Grammar & Parsing

| Rule                | Expression Class             |                         |
| ------------------- | ---------------------------- | ----------------------- |
| `turn on <device>`  | `TurnOnExpression`           |                         |
| `turn off <device>` | `TurnOffExpression`          |                         |
| `(increase)`         | `(decrease) temperature by N\` | `TemperatureExpression` |

The `CommandInterpreter` examines the lowercase input, matches it against the above rules, and uses a small helper method (`parseValue`) to extract numeric parameters.

---

## Architecture & Code Structure

```text
SmartHomeInterpreterApp.java
├── SmartHomeInterpreterApp (public class)
│   └─ main() → launches CommandDialog
│
├── CommandDialog (extends JDialog)
│   ├─ initComponents(): builds Swing UI
│   └─ processCommand(String): logs & interprets
│
├── Expression (interface)
│   └─ + interpret(): String
│
├── TurnOnExpression
├── TurnOffExpression
├── TemperatureExpression
│   └─ implement interpret() with business logic
│
└── CommandInterpreter
    ├─ interpret(String): dispatches to correct Expression
    └─ parseValue(String, String): helper for numeric args
```

---

## Getting Started

### Prerequisites

* Java Development Kit (JDK) 8 or above
* Maven or your preferred build tool (optional)

### Build & Run

1. **Clone the repository**

   ```bash
   git clone https://github.com/Tharindu714/Smart-Home-command-Dialog-Interpreter.git
   cd Smart-Home-command-Dialog-Interpreter
   ```
2. **Compile & Run**

   ```bash
   javac SmartHomeInterpreterApp.java
   java SmartHomeInterpreterApp
   ```

---

## Usage

1. Launch the application.
2. Select a quick command from the dropdown or type your own.
3. Click **Send**.
4. Observe the log area update with both your input and the system’s response.

---

## UML Diagram

<img width="993" height="688" alt="image" src="https://github.com/user-attachments/assets/f6a6226d-4147-47b6-bbbc-3487eb69209c" />

---

## GUI Screenshot

<img width="381" height="345" alt="image" src="https://github.com/user-attachments/assets/7bc41dbb-0b41-480b-9856-5cad2312ca26" />

---

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.

