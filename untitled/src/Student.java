import java.util.Locale;
import java.util.Scanner;

import static java.util.Locale.*;

public class Student {
    private String name;
    private double mark;
    private double ship;

    Scanner sc = new Scanner(System.in);

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    public double getShip() {
        return ship;
    }

    public void setShip(double ship) {
        this.ship = ship;
    }

    public void addStudent(){
        System.out.print("N = ");
        int n  = sc.nextInt();
        Student[] students = new Student[n];
        for(int i = 0; i < n; i++ ){
            students[i] = new Student();
            System.out.print("Name: ");
            students[i].setName(sc.next());
            System.out.print("Mark: ");
            students[i].setMark(sc.nextDouble());
            System.out.print("Ship: ");
            students[i].setShip(sc.nextDouble());
        }

        for(int i  = 0; i<n; i++){
            if(students[i].getMark() >= 4.5){
                double sum = 0;
                sum = students[i].getShip()*1.3;
                students[i].setShip(sum);
                System.out.println(students[i].getName() + "will take " + students[i].getShip() + "(" + students[i].getMark() + ")");
            }
            else if (students[i].getMark() <=2) {

            }
            else {
                double sum = 0;
                sum = students[i].getShip() *1.1;
                students[i].setShip(sum);
                System.out.println(students[i].getName() + "will take " + students[i].getShip() + "(" + students[i].getMark() + ")");

            }
        }
    }
}
