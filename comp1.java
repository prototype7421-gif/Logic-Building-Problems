 import java.util.*;
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    @Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Student)) return false;

    Student other = (Student) obj;
    return this.id == other.id;
}

@Override
public int hashCode() {
    return Integer.hashCode(id);
}
}

public class comp1{
    public static void main(String[] args) {
        HashSet<Student> students = new HashSet<>();

        students.add(new Student(101, "Rahul"));
        students.add(new Student(101, "Rahul"));

        System.out.println(students.size());
    }
}
