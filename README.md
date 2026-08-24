# CodeTantra Practice Programs

A collection of beginner Java and Python programs created while practicing programming fundamentals and object-oriented programming concepts.

## Contents

### Java programs

- `HelloWorld.java` - Basic console output.
- `Main.java` - Classes, objects, instance fields, and static fields.
- `function.java` - Recursive method execution.
- `SumNatural.java` - Sum of natural numbers.
- `Demo1.java` - Single inheritance, method overriding, and `super`.
- `Demo2.java` - Constructors, inheritance, and method overriding.
- `Demo3.java` - A custom exception and exception handling.
- `ExceptionH.java` - Handling invalid input and division by zero.
- `ThrowException.java` - Explicitly throwing an exception.
- `AbsDemo1.java` - Abstract classes and methods.
- `single_level.java` - Single-level inheritance.
- `Multi_Level_Inheritance.java` - Multilevel inheritance.
- `Hierarchical.java` - Hierarchical inheritance.
- `Polydemo1.java` - Polymorphism.
- `MapDemo.java` - Java `Map` collections.
- `SetDemo.java` - Java `Set` collections.
- `Q.java` and `Solution.java` - Additional practice problems.

### Python programs

The `D2` directory contains introductory Python exercises:

- `D2/demo.py` - Basic console output.
- `D2/EvenOdd.py` - Checks whether a number is even or odd.
- `D2/pumates.py` - Additional Python practice.

## Prerequisites

- Java Development Kit (JDK) 8 or newer
- Python 3.8 or newer
- A terminal or an IDE such as Visual Studio Code

Check your installed versions:

```bash
java -version
javac -version
python --version
```

## Running Java programs

Open a terminal in the project directory, then compile and run a file. The class name is the same as the filename without `.java`.

```bash
javac HelloWorld.java
java HelloWorld
```

For example, to run the inheritance demo:

```bash
javac Demo1.java
java Demo1
```

Some programs read input from the console. For `ExceptionH.java`, enter a number after starting it:

```bash
javac ExceptionH.java
java ExceptionH
```

To remove compiled Java files created in the project directory:

```bash
# Windows PowerShell
Remove-Item *.class
```

## Running Python programs

Run a script from the project directory with Python 3:

```bash
python D2/demo.py
python D2/EvenOdd.py
python D2/pumates.py
```

## Notes

- Each Java file is an independent practice program unless it defines helper classes used by that file.
- Compiled `.class` files are generated artifacts and do not need to be edited.
- Program output may vary for scripts that accept user input.
