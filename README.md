# Java Basics Learning Project

This project is organized for learning Java before Object-Oriented Programming.

## Learning order

1. Basics
   - Hello World
   - Variables and data types
   - Input and output
2. Control flow
   - If/else statements
   - Switch statements
3. Loops
   - For loop
   - While loop
   - Do-while loop
4. Arrays and methods
   - Arrays
   - Methods and return values
5. Then move into OOP
   - Classes
   - Objects
   - Encapsulation
   - Inheritance
   - Polymorphism

## Folder structure

```text
src/
|-- App.java                 # project entry point
|-- app/                     # runs the examples in learning order
|-- basics/                  # HelloWorld, variables, operators, input
|-- controlflow/             # if/else and switch examples
|-- loops/                   # for and while loop examples
|-- arrays/                  # one-dimensional and multidimensional arrays
|-- methods/                 # methods and encapsulation practice
`-- modifiers/               # access modifier practice
bin/                         # compiled .class files (generated)
```

Java files and classes use PascalCase names. Practice files are named by topic,
for example `IfElsePractice`, `SwitchCalculator`, and `ForLoopPractice`.

## Run the project

Compile and run the project from PowerShell:

```powershell
javac -d bin (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp bin App
```

To run one example, use its fully qualified class name, for example:

```powershell
java -cp bin loops.ForLoopDemo
```

## Java beginner rule

Before OOP, master:
- variables
- data types
- operators
- input/output
- conditionals
- loops
- arrays
- methods

This structure keeps your project simple and easier to understand.
