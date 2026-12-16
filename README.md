 1. Project Overview
This is a student management system I made in Java for OOP class. It runs in the console. You have students, they go into a course, and the program works out stuff like the average GPA and how many credits they have in total. We had to use normal arrays, so no ArrayList, and that made some parts more annoying than they should've been.
I could probably have crammed it all into one file, but the point was to do it with OOP. So `Student` and `Course` keep their fields private and you go through getters and setters. `Course` has an array of students inside it (that's the composition part). And when `Main` needs the average it just calls `courseAverageGPA()`, the math stays in `Course`. There's also `isHonors()` for GPA 3.5 and up, and I overrode `toString()` because otherwise Java prints a memory reference.

3. Class Walkthrough
*Student.java:One object of this class is one student: name, ID, major, GPA, credits. When you create a student you only pass the first three. GPA and credits start at 0.0 since they haven't studied anything yet, and later I change them with `updateGPA(double newGPA)` and `addCredits(int c)`. `isHonors()` tells you if the GPA is at least 3.5, `toString()` is for printing the student properly, and the rest is getters and setters.

*Course.java:A course has a name, an instructor and a `Student[]`. I set the size of the array in the constructor and fill it with `addStudent(Student s, int index)`, so you choose which slot the student goes into. Once they're in, `courseAverageGPA()` loops through them for the average and `highestCreditStudent()` finds whoever has the most credits. This class has its own `toString()` too, for the course summary.

*Main.java:`Main` is what you actually run. I make 7 students, give them GPAs and credits, put them in an array and register them in a course. I also wrote three static methods that take the array: `getTopStudent()` for the best GPA, `countHonors()` for how many are honors and `totalCredits()` for the sum of everyone's credits.

3. How to Compile and Run
Go into the `src` folder in the terminal and run
javac *.java
java Main
If you have IntelliJ you can skip that, just open the project and run `Main`.

4. Screenshots
The output is in `docs/screenshots/program-output.png`. You'll see all the students and the course info there, plus the average GPA, who has the most credits, how many honors students there are and the total credits.
 Program Output

![Program Output](docs/screenshots/2026-12-16_10-38-17.png)

![Student Management](docs/screenshots/2026-12-16_10-38-32.png)

![Course Information](docs/screenshots/2026-12-16_10-38-42.png)

5. Reflection

The bug I'll remember from this is the 0.0 one. `courseAverageGPA()` just kept giving me 0.0 and I reread it I don't know how many times. Turned out I'd made a new `Student` array inside the method by accident, so it was calculating from an empty array while my real one was sitting in the class. Deleted it, worked. I kind of knew what variable scope was before that but now I actually know.

NullPointerException was the other thing I saw a lot, mostly because I kept forgetting to initialize the objects in the array. And then dumb stuff like wrong method names and missing brackets. I used IntelliJ for that, and the debugger, which I should've started using way before I'd put println all over the place.

Constructors and `this` confused me at the start. Getters and setters too, I honestly thought why not just make everything public, it's less typing. I get it now, if it's public then any part of the program can mess with the data.

I'm not great at Java yet. But I can split a program into classes and find my way around it when something breaks, and at the beginning of this I couldn't really do that.
