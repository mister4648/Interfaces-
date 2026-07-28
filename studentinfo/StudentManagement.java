package studentinfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class StudentManagement {
    ArrayList<student1> studentlist = new ArrayList<>();
    HashMap<Integer, student1> studentMap = new HashMap<>();

    public void addStudent(student1 s) {
        studentlist.add(s);
        studentMap.put(s.getRollNo(), s);
    }

    public void displaystudents() {
        Iterator<student1> itr = studentlist.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }

    public void searchStudent(int rollNo) {
        student1 s = studentMap.get(rollNo);
        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("Student not found");
        }
    }

    public void updateStudent(int rollNo, String name, String address) {
        student1 s = studentMap.get(rollNo);
        if (s != null) {
            s.setName(name);
            s.setAddress(address);
            System.out.println("Student updated: " + s);
        } else {
            System.out.println("Student not found");
        }
    }
}