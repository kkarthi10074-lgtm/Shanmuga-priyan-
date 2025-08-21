// Student and Instructor Example 
class Student { 
String name; 
int id; 
String grade; 
// Constructor 
Student(String name, int id) { 
this.name = name; 
this.id = id; 
this.grade = "Not Assigned"; 
} 
// Method to view grade 
void viewGrade() { 
System.out.println("Student: " + name + " (ID: " + id + ") - Grade: " + grade); 
} 
} 
class Instructor { 
String name; 
// Constructor 
Instructor(String name) { 
this.name = name; 
} 
// Method to assign grade 
void assignGrade(Student s, String grade) { 
s.grade = grade; 
System.out.println("Instructor " + this.name + " assigned grade " + grade + " to " + s.name); 
} 
} 
public class Main { 
public static void main(String[] args) { 
// Create students 
Student s1 = new Student("Alice", 101); 
Student s2 = new Student("Bob", 102); 
// Create instructor 
Instructor inst = new Instructor("Dr. Smith"); 
// Assign grades 
inst.assignGrade(s1, "A"); 
inst.assignGrade(s2, "B+"); 
System.out.println("\n--- Students Viewing Grades ---"); 
s1.viewGrade(); 
s2.viewGrade(); 
} 
}
