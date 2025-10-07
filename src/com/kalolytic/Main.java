package com.kalolytic;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void menu() {
        System.out.println("-----Menu----");
        System.out.println("1. To add student\n"
                + "2. Display all student \n"
                + "3. Update student\n"
                + "4. exit\n");
    }

    public static void updateMenu() {
        System.out.println("-----Update Menu----");
        System.out.println("31. To update fees \n"
                + "32. To update grades \n"
                + "33. To update attendance \n"
                + "34. exit\n");
    }
    public static void main(String[] args) {
        StudentManagement studentManage= new StudentManagement();
        Student student= new Student();

        Boolean flag= true;
        menu();
        Scanner scan= new Scanner(System.in);
        while(flag) {
            int choice=scan.nextInt();
            switch(choice) {
                case 1:
                    System.out.println("Enter student details : \n"
                            + "enter id : ");
                    int id=scan.nextInt();
                    scan.nextLine();
                    System.out.println("enter student name : ");
                    String name=scan.nextLine();
                    System.out.println("enter student number : ");
                    String number=scan.nextLine();

                    Student st= new Student(id, name, number);
                    studentManage.addStudent(st);
                    menu();
                    break;
                case 2:
                    studentManage.allStudents();
                    menu();
                    break;
                case 4:
                    System.out.println("Thank you...");
                    flag=false;
                    break;
                case 3:
                    updateMenu();
                    choice=scan.nextInt();

                    switch(choice) {
                        case 31:
                            System.out.println("Plaese enter student id : ");
                            int uid=scan.nextInt();
                            System.out.println("How much fees are you paying..");
                            Double fee=scan.nextDouble();
                            studentManage.updateFeesWithId(uid, fee);
                            updateMenu();
                            break;
                        case 33:
                            System.out.println("Plaese enter student id : ");
                            int aid=scan.nextInt();
                            System.out.println("Attendance : ");
                            Double attendance=scan.nextDouble();
                            studentManage.attendance(aid, attendance);
                        case 34:
                            menu();
                            break;
                    }

                    System.out.println();
            }
        }

    }
}