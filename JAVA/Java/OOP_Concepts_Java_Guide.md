# OOP Concepts — Complete Java Reference

A placement-interview-ready guide to Object-Oriented Programming, with Java code for every concept.

---

## 1. The Four Pillars (Quick Overview)

| Pillar | One-line meaning |
|---|---|
| Encapsulation | Bundling data + methods, hiding internal state |
| Abstraction | Hiding implementation, exposing only essentials |
| Inheritance | Acquiring properties/behavior of another class |
| Polymorphism | One interface, many implementations |

---

## 2. Class and Object

- **Class**: blueprint/template — defines fields (state) and methods (behavior).
- **Object**: runtime instance of a class, created using `new`.

```java
class Car {
    String model;
    int speed;

    void accelerate() {
        speed += 10;
        System.out.println(model + " speed: " + speed);
    }
}

public class Main {
    public static void main(String[] args) {
        Car c1 = new Car();   // object creation
        c1.model = "Tesla";
        c1.accelerate();
    }
}
```

**Interview point:** Object = state + identity + behavior. Class itself occupies no memory (except for `static` members); memory is allocated when objects are created.

---

## 3. Encapsulation

Wrapping data (fields) and code (methods) into a single unit, and restricting direct access to fields using access modifiers (`private`) + exposing controlled access via `getters/setters`.

```java
class Account {
    private double balance;   // hidden from outside

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;   // validation possible
    }
}
```

**Why it matters:**
- Protects data integrity (validation logic lives in one place).
- Reduces coupling — internal representation can change without breaking external code.

**Interview point:** Encapsulation ≠ just getters/setters. It's about *controlling* access, not just wrapping fields blindly.

---

## 4. Abstraction

Showing only relevant details, hiding complexity. Achieved via **abstract classes** and **interfaces**.

### Abstract class
```java
abstract class Shape {
    abstract double area();          // no body — must be implemented

    void display() {                 // can have concrete methods too
        System.out.println("Area = " + area());
    }
}

class Circle extends Shape {
    double radius;
    Circle(double r) { radius = r; }

    double area() { return Math.PI * radius * radius; }
}
```

### Interface
```java
interface Payable {
    void pay(double amount);         // implicitly public abstract (until Java 8)
}

class Employee implements Payable {
    public void pay(double amount) {
        System.out.println("Paid: " + amount);
    }
}
```

### Abstract class vs Interface (classic interview question)

| Feature | Abstract Class | Interface |
|---|---|---|
| Methods | Can have abstract + concrete | Abstract by default; `default`/`static` methods allowed since Java 8 |
| Fields | Any type (instance vars allowed) | Only `public static final` (constants) |
| Constructor | Yes | No |
| Multiple inheritance | Not supported (single class extends) | Supported (`implements A, B`) |
| Access modifiers on methods | Any | `public` (default in interface) |
| When to use | "is-a" relationship with shared code | Capability/contract ("can-do") |

---

## 5. Inheritance

Mechanism where one class (child/subclass) acquires fields & methods of another (parent/superclass), using `extends`.

```java
class Animal {
    void eat() { System.out.println("eats food"); }
}

class Dog extends Animal {
    void bark() { System.out.println("barks"); }
}

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();   // inherited
        d.bark();
    }
}
```

### Types of Inheritance
- **Single**: A → B
- **Multilevel**: A → B → C
- **Hierarchical**: A → B, A → C
- **Multiple** (via classes): **not supported** in Java (diamond problem) — achieved via interfaces instead.

```java
interface Flyable { void fly(); }
interface Swimmable { void swim(); }

class Duck implements Flyable, Swimmable {
    public void fly() { System.out.println("flying"); }
    public void swim() { System.out.println("swimming"); }
}
```

### `super` keyword
```java
class Animal {
    Animal() { System.out.println("Animal constructor"); }
    void sound() { System.out.println("some sound"); }
}

class Cat extends Animal {
    Cat() {
        super();                 // calls parent constructor (implicit if omitted)
        System.out.println("Cat constructor");
    }
    void sound() {
        super.sound();           // call parent's version
        System.out.println("meow");
    }
}
```

**Interview point:** Java uses `extends` for class inheritance (single) and `implements` for interfaces (multiple). Composition ("has-a") is often preferred over inheritance to avoid tight coupling — "favor composition over inheritance."

---

## 6. Polymorphism

"Many forms" — same method name behaves differently.

### 6a. Compile-time Polymorphism (Method Overloading)
Same method name, different parameter list, resolved at **compile time**.

```java
class Calculator {
    int add(int a, int b) { return a + b; }
    double add(double a, double b) { return a + b; }
    int add(int a, int b, int c) { return a + b + c; }
}
```
Rules: differ by number of params, type of params, or order — **not** by return type alone.

### 6b. Run-time Polymorphism (Method Overriding)
Subclass provides specific implementation of a method already defined in parent, resolved at **runtime** via dynamic method dispatch.

```java
class Shape {
    void draw() { System.out.println("Drawing a shape"); }
}

class Square extends Shape {
    @Override
    void draw() { System.out.println("Drawing a square"); }
}

public class Main {
    public static void main(String[] args) {
        Shape s = new Square();   // upcasting
        s.draw();                 // "Drawing a square" — decided at runtime (JVM checks actual object type)
    }
}
```

**Rules for overriding:**
- Same method signature (name + params).
- Return type same or covariant.
- Access modifier can't be more restrictive than parent's.
- Can't override `static`, `final`, or `private` methods.

### Overloading vs Overriding

| | Overloading | Overriding |
|---|---|---|
| Binding | Compile-time (static) | Runtime (dynamic) |
| Class | Same class | Parent-child classes |
| Signature | Must differ | Must be same |
| Also called | Static polymorphism | Dynamic polymorphism |

---

## 7. Constructors

Special method, same name as class, no return type, invoked automatically on `new`.

```java
class Student {
    String name;
    int age;

    Student() {                      // default constructor
        name = "Unknown";
    }

    Student(String name, int age) {  // parameterized constructor
        this.name = name;            // 'this' resolves field vs param naming conflict
        this.age = age;
    }

    Student(Student s) {             // copy constructor (not built-in in Java, user-defined)
        this.name = s.name;
        this.age = s.age;
    }
}
```

**Interview point:** If you define any constructor, Java does **not** auto-generate the no-arg default constructor. Constructors are not inherited, but a subclass constructor implicitly calls `super()` first.

---

## 8. `this` vs `super`

| `this` | `super` |
|---|---|
| Refers to current object | Refers to immediate parent object |
| `this()` calls another constructor in same class | `super()` calls parent's constructor |
| Resolves field-parameter name clash | Access parent's overridden method/field |

---

## 9. Static vs Instance Members

```java
class Counter {
    static int count = 0;   // shared across ALL objects — belongs to class
    int id;                 // unique per object — belongs to instance

    Counter() {
        count++;
        id = count;
    }
}
```

- `static` members: one copy per class, accessed via class name, loaded at class-load time.
- Instance members: one copy per object.
- `static` methods can't access instance (non-static) members directly, and can't use `this`/`super`.
- `static` methods **cannot be overridden** (they're resolved by compile-time type — this is called **method hiding**, not overriding).

---

## 10. Access Modifiers

| Modifier | Same class | Same package | Subclass (diff package) | World |
|---|---|---|---|---|
| `private` | ✅ | ❌ | ❌ | ❌ |
| default (no modifier) | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

---

## 11. Association, Aggregation, Composition

All describe "has-a" relationships between classes, differing in **strength of ownership**.

```java
// Association: two independent objects interacting (e.g., Teacher <-> Student)
class Teacher { }
class Student { Teacher teacher; }  // simple reference

// Aggregation: "has-a" but child can exist independently (weak ownership)
class Department {
    List<Professor> professors;   // Professor can exist without Department
}

// Composition: "part-of" — child cannot exist without parent (strong ownership)
class House {
    private final Room room = new Room();  // Room's lifecycle tied to House
}
```

| | Association | Aggregation | Composition |
|---|---|---|---|
| Ownership | None | Weak ("has-a") | Strong ("part-of") |
| Lifecycle dependency | Independent | Independent | Dependent |
| Example | Doctor–Patient | Department–Professor | House–Room, Car–Engine |

---

## 12. Object Class Methods (root of all Java classes)

Every class implicitly extends `Object`. Key methods often asked in interviews:

```java
class Point {
    int x, y;
    Point(int x, int y) { this.x = x; this.y = y; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point)) return false;
        Point p = (Point) o;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "Point(" + x + ", " + y + ")";
    }
}
```

**Interview point:** If you override `equals()`, you **must** override `hashCode()` too — objects that are equal must have equal hash codes (contract used by `HashMap`/`HashSet`).

---

## 13. Abstract Class / Interface Edge Cases (frequently asked)

```java
// Can an interface have a constructor? -> No.
// Can an abstract class have no abstract methods? -> Yes, still can't be instantiated.
abstract class Base {
    void greet() { System.out.println("hello"); }  // fully concrete, still abstract class
}

// Can we have a constructor in an abstract class?
abstract class Vehicle {
    Vehicle() { System.out.println("Vehicle created"); }  // runs when subclass is instantiated
}

// Diamond problem resolution in Java 8+ interfaces (default methods)
interface A { default void show() { System.out.println("A"); } }
interface B { default void show() { System.out.println("B"); } }

class C implements A, B {
    public void show() {          // MUST override to resolve ambiguity
        A.super.show();           // explicitly choose
    }
}
```

---

## 14. Common "Predict the Output" Style Traps

```java
class Parent {
    static void staticMethod() { System.out.println("Parent static"); }
    void instanceMethod() { System.out.println("Parent instance"); }
}

class Child extends Parent {
    static void staticMethod() { System.out.println("Child static"); }  // hiding, not overriding
    void instanceMethod() { System.out.println("Child instance"); }     // true overriding
}

public class Main {
    public static void main(String[] args) {
        Parent p = new Child();
        p.staticMethod();     // "Parent static" -> resolved by reference type (compile-time)
        p.instanceMethod();   // "Child instance" -> resolved by object type (runtime)
    }
}
```

**Why:** static methods are resolved via the **reference type** (compile-time binding); instance methods use **dynamic dispatch** based on the actual object.

---

## 15. Quick Interview Q&A

**Q: Why doesn't Java support multiple inheritance via classes?**
A: To avoid the diamond problem (ambiguity when two parent classes have the same method signature). Interfaces solve this because implementing classes must explicitly resolve conflicts.

**Q: Can a constructor be private? Why would you do that?**
A: Yes — used in Singleton pattern to prevent external instantiation.

```java
class Singleton {
    private static Singleton instance;
    private Singleton() { }

    public static Singleton getInstance() {
        if (instance == null) instance = new Singleton();
        return instance;
    }
}
```

**Q: Is Java "pure" OOP?**
A: No — it has primitive types (`int`, `char`, etc.) that aren't objects, breaking pure OOP.

**Q: What is coupling and cohesion?**
A: Coupling = degree of dependency between classes (aim: low). Cohesion = how focused a class's responsibility is (aim: high).

**Q: What's the difference between IS-A and HAS-A relationships?**
A: IS-A → inheritance (`Dog extends Animal`). HAS-A → composition/aggregation (`Car has an Engine`).

---

## 16. Summary Cheat Sheet

- **Encapsulation** → private fields + public getters/setters
- **Abstraction** → abstract class / interface, hide "how", show "what"
- **Inheritance** → `extends` (single, class), `implements` (multiple, interface)
- **Polymorphism** → Overloading (compile-time), Overriding (runtime)
- **this** → current object | **super** → parent object
- **static** → class-level, shared, no `this`
- **equals/hashCode/toString** → override together for correct collection behavior
- **Favor composition over inheritance** for flexible, loosely-coupled design

---

*Companion to your DBMS, C programming, and Regex guides — same structure for quick revision before interviews.*
