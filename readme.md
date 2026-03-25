# Java Undo-Redo Manager

This project is a clean and efficient demonstration of the **Stack data structure** in Java. It simulates the core logic of a text editor's "Undo" and "Redo" operations using two independent stacks to manage state transitions.

## 🚀 Features

* **Dual-Stack Architecture:** Utilizes one stack for tracking history (Undo) and another for future states (Redo).
* **State Persistence:** Every new action clears the Redo history while updating the Undo stack, mimicking professional software behavior.
* **Dynamic Command Simulation:** Supports adding text, reverting changes, and reapplying reverted actions seamlessly.
* **Edge Case Handling:** Includes checks to prevent errors when attempting to undo or redo with empty histories.

## 🧠 How It Works

The system operates on a simple yet powerful logic:
1.  **New Action:** The current state is pushed to the `undoStack` and the `redoStack` is cleared.
2.  **Undo:** The top state is popped from the `undoStack` and pushed to the `redoStack`.
3.  **Redo:** The top state is popped from the `redoStack` and pushed back to the `undoStack`.

## 🛠️ Technologies Used

* **Language:** Java
* **Data Structures:** `java.util.Stack`
* **Concepts:** LIFO (Last-In-First-Out) logic, State Management

## 💻 Usage Example

```java
// Logic snippet from the project
public void addAction(String action) {
    undoStack.push(action);
    redoStack.clear(); // Standard behavior for new actions
}