# JAVA-TO-DO-list
The program runs completely in the command-line interface, ensuring simplicity and compatibility. Users interact by selecting menu options, and the program responds immediately based on their input. This makes the project easy to run and understand, even for those who are new to Java.
# TODO List Application

A simple console-based TODO list application written in Java that demonstrates Object-Oriented Programming concepts.

## Features

- ✅ Add new tasks with descriptions
- 📋 View all tasks with their status
- ✔ Mark tasks as completed
- 🔢 Simple numbered task management
- 🎯 User-friendly console interface

## Project Structure


TodoListProject/
├── README.md
├── project_description.md
└── src/
    ├── Task.java
    ├── TodoList.java
    └── Main.java


## Prerequisites

- Java Development Kit (JDK) 8 or higher
- A text editor or IDE (IntelliJ IDEA, Eclipse, VS Code, etc.)
- Command line/terminal access

## How to Compile

Navigate to the project directory and compile all Java files:

bash
cd TodoListProject/src
javac Task.java TodoList.java Main.java


## How to Run

After compilation, run the main class:

bash
java Main


## Usage

Once the application starts, you'll see a menu with the following options:

1. *Add Task* - Enter a task description to add it to your list
2. *View Tasks* - Display all tasks with their completion status
3. *Mark Task as Completed* - Enter a task number to mark it as done
4. *Exit* - Close the application

## Example Session


=== TODO List Application ===
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Exit
Choose an option: 1
Enter task description: Buy groceries
Task added successfully!

Choose an option: 2
=== Your Tasks ===
1. [ ] Buy groceries


## OOP Concepts Used

- *Encapsulation*: Task class with private fields and public methods
- *Abstraction*: TodoList class manages task operations
- *Objects*: Task instances represent individual tasks
- *Collections*: ArrayList to store and manage tasks

## Learning Outcomes

This project helps you understand:
- Class design and object creation
- Data encapsulation and access control
- Collection framework usage
- User input handling
- Basic application flow control

## Author

Created as an educational project to demonstrate Java OOP principles.

## License

Free to use for educational purposes.
