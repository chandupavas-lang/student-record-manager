import java.util.ArrayList;
public class Main {
 static ArrayList<String> students = new ArrayList<>();

 static void addStudent(String name) {
 students.add(name);
 System.out.println(name + " added.");

 static void viewStudents() {
 System.out.println("Student List:");
 for (String s : students) {
 System.out.println(s);
 }
}
static void deleteStudent(String name) {
 students.remove(name);
 System.out.println(name + " removed.");

 static void countStudents() {
 System.out.println("Total students: " + students.size());

}
static void searchStudent(String name) {
    for (String s : students) {
        if (s.equalsIgnoreCase(name)) {  // ✅ case-insensitive
            System.out.println(name + " found.");
            return;
        }
    }
    System.out.println(name + " not found.");
}
static void searchStudent(String name) {
    for (String s : students) {
        if (s.equalsIgnoreCase(name)) {  // ✅ case-insensitive
            System.out.println(name + " found.");
            return;
        }
    }

 public static void main(String[] args) {
 System.out.println("Student Record Manager");
     addStudent("Alice");
     addStudent("Bob");
 }
 viewStudents();
 deleteStudent("Alice");
 countStudents();
searchStudent("alice");

 
 
}
