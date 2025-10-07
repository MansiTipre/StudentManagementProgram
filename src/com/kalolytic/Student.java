package com.kalolytic;

public class Student {
    int id;
    String name;
    private String number;
    private double fees=0;
    private double attendance=0;
    private char grade=' ';
    double totalFees= 1000.0;
    double remainingFees=1000.0;

    public Student(int id,String name, String number){
        this.id= id;
        this.name= name;
        this.number=number;
    }
    public Student() {

    }
    public void display() {
        System.out.println(id + " \n" +name + " \n" +number+ " \n"+
                " Fees: " + fees+" \n"
                + " Attendance: " + attendance +" \n"
                + grade +"\n" +" Total fees: "+totalFees+" \n"
                +" Remaining fees: "+remainingFees);
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public double getFees() {
        return fees;
    }

    public void payFees(double fee) {
        this.fees = this.fees + fee;
        setRemainingFees(fees);
    }
    public void setRemainingFees(double fees) {
        this.remainingFees = totalFees - fees;
    }

    public double getAttendance() {
        return attendance;
    }

    public void setAttendance(double attendance) {
        this.attendance = attendance;
    }

    public char getGrade() {
        return grade;
    }

    public void setGrade(char grade) {
        if(grade=='A' || grade=='B'|| grade=='C'|| grade=='D'){
            this.grade = grade;
        }
        else {
            return;
        }
    }

}
