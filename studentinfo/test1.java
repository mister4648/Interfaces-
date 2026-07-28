package studentinfo;

public class test1 {
    public static void main(String[] args ){
        StudentManagement sm = new StudentManagement();
        sm.addStudent(new student1(22,"roni","pune"));
        sm.addStudent(new student1(23,"awanish","balewadi"));
        sm.addStudent(new student1(24,"sachin","delhi"));
        System.out.println("------student records------");
        sm.displaystudents();
        System.out.println("\nsearch rollno 22:" );
        sm.searchStudent(22);
        System.out.println("\nupdate student" );
        sm.updateStudent(22,"rudra","mumbai");
        System.out.println("\nupdated successfully" );
        sm.displaystudents();



    }
}
    