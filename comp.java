
import java.util.HashMap;

class student{
    int id;
    String name;

    student(int id ,String name) {
       this.id = id;
       this.name=name;
    }

@Override
public int hashCode() {
    return Integer.hashCode(id);
}
@Override
public boolean equals(Object obj){
    if(this == obj)return true;
    if(!(obj instanceof student))return false;
    student other = (student)obj;
    return this.id == other.id;
}


}
public class comp {
    public static void main(String[] args) {
        student s1 = new student(101, "aayush");
        student s2 = new student(101,"aayush");
        student s3 = new student(102, "arnavi");
    HashMap<student,String> students= new HashMap<>();
        students.put(s1,"first");
        students.put(s2,"second");
        System.out.println(students.size());
        System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode()==s2.hashCode());
    }
}
