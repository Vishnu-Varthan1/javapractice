package rahul;

import java.awt.*;

// ✅ Fix 1: Java uses `String` with a capital S
// ✅ Fix 2: Class name should be `Student` (capital S by convention)
// ✅ Fix 3: `System.out.println(...)` must be inside a method like `main()`
// ✅ Fix 4: Define `Student` class outside the `classs` class

class Student {
    int ro;
    String name;
    float mark;
}

public class classs {
    public static void main(String[] args) {
        int[] ro = new int[5];
        String[] name = new String[5];
        float[] mark = new float[5];
        Student[] students = new Student[5];

        Student rahul;
        Student vishnu = new Student();

        System.out.println(vishnu.ro);
    }
}