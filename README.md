# Petri Lab: Grow Your First Colony

OOP (Java) · Assignment 1

## 1. What the program does

The program simulates a small colony of microbes in a Petri dish. Each `Microbe` eats food, loses energy every tick
depending on its size, divides when it has at least 80 energy and dies when its energy reaches 0. The `PetriDish`
keeps microbes in a fixed-size array and moves time forward with `tick()`: all microbes live, then those that can
divide create daughters, which are added while there is free space. Both classes check every input, so invalid
values are replaced or rejected and never get into the objects.

## 2. How to compile and run

Java 17 or newer.

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

Class diagram: [docs/classes.png](docs/classes.png)

## 4. Questions

**Why is there no setter for species, energy and generation?**
Species is `final`: a microbe cannot turn into another species. Energy must change only through the rules in
`eat()` and `live()`; a setter would let anyone put any value there, for example give energy to a dead microbe.
Generation is set only once, when a daughter is created in `divide()`.

**Why does tick() save `before`?**
During the divide loop `add()` increases `count`. If the loop used `count`, it would also go over the daughters
that were just added in the same tick. With `before` the rule "new microbes start living and dividing from the next
tick" is guaranteed by the code itself, not only by the fact that a daughter has too little energy. It also keeps
new daughters out of the `live()` step of the tick they were born in.

**One bug I met and how I fixed it:**
In `eat()` I first wrote `if (energy + food > 100)`. For a very large `food` (like `Integer.MAX_VALUE`) the sum
overflows `int` and becomes negative, so the check failed. I changed it to `if (food >= 100 - energy)`, which
never overflows, and added a test for it.

## 5. AI use

Tool: Claude (Anthropic).

I used Claude as a learning assistant for this assignment. Based on the specification, it helped me
produce a first version of the code (Microbe, PetriDish, Main, PetriTests), the class diagram and a
README draft, and it guided me through Git and GitHub, which I was using from the terminal for the
first time.

I did not just copy the result: I went through every class and method with explanations, compiled and
ran the program and the tests myself, and checked that the output matches the rules (validation,
division, death, removeDead). I understand how the code works and I am ready to explain or change any
part of it at the defense. My prompts are saved and can be shown on request.
