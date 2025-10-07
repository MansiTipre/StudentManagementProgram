package com.kalolytic;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class StudentManagement implements AttendanceManagement{
    private ArrayList<Student> student= new ArrayList<>();
    Student st=new Student();
    public void addStudent(Student st) {
        student.add(st);
        System.out.println("Admission successful for : "+st.name);
    }
    public void allStudents() {
        for(Student s : student)
            s.display();
    }
    public void updateFeesWithId(int id, double amount) {
        for(Student s: student) {
            if(s.id==id) {
                s.payFees(amount);
                System.out.println("Fees updated for student with id :"+s.id);
                System.out.println("Remaining fee is "+s.remainingFees);
            }
        }

    }

    @Override
    public void attendance(int id,double attendance) {
        for(Student s:student) {
            if(s.id==id) {
                double newAttendance = s.getAttendance();
                s.setAttendance(newAttendance+attendance);
                System.out.println("Attendace for student with id "+s.id +" is updated successfuly..");
                attendance(id);
            }
        }
    }

    @Override
    public void attendance(int id) {
        for(Student s:student) {
            if(s.id==id) {
                System.out.println("Total Attendance: " + s.getAttendance());
            }
        }
    }


}

