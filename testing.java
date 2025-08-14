//implementing multiple inheritance

import java.io.*;

interface Exam {
    void totalcal();
}

class Student {
    String name;
    int rno, mark1, mark2;

    Student(String s, int r, int m1, int m2) {
        name = s;
        rno = r;
        mark1 = m1;
        mark2 = m2;
    }

    void display() {
        System.out.println("Details of the student are" + name + " " + rno + " " + mark1 + " " + mark2);
    }
}

class Results extends Student implements Exam {
    Results(String s, int r, int m1, int m2) {
        super(s, r, m1, m2);
    }

    void display() {
        super.display();
    }

    public void totalcal() {
        int total = mark1 + mark2;
        System.out.println("Total is" + total);
    }

    public static void main(String[] args) {
        Results R = new Results("athri", 23, 100, 130);
        R.display();
        R.totalcal();

    }
}