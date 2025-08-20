package assign;
abstract class Course {
 int courseId;
 String courseName;
 String duration;

 public Course(int courseId, String courseName, String duration) {
     this.courseId = courseId;
     this.courseName = courseName;
     this.duration = duration;
 }

 abstract void displayCourseDetails();
}

//Subclass
class ProgrammingCourse extends Course {
 public ProgrammingCourse(int courseId, String courseName, String duration) {
     super(courseId, courseName, duration);
 }

 @Override
 void displayCourseDetails() {
     System.out.println("Course ID: " + courseId);
     System.out.println("Course Name: " + courseName);
     System.out.println("Duration: " + duration);
     System.out.println("---------------------------");
 }

 public static void main(String[] args) {
     Course c1 = new ProgrammingCourse(101, "Java Programming", "3 Months");
     Course c2 = new ProgrammingCourse(102, "Data Structures", "4 Months");

     c1.displayCourseDetails();
     c2.displayCourseDetails();
 
}
}
