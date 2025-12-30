package com.oops;

import java.util.Scanner;

class Student1 {
   
    private String name;
    private int age;
    private String course;
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

 
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

  
    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}


public class EncapsulationDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student1 s = new Student1();  

        int choice;

        do {
            
            System.out.println("1. Enter Student Details");
            System.out.println("2. Show Student Details");
            System.out.println("3. Sow the get Method ");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch(choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    
                    sc.nextLine();
                    
                    System.out.print("Enter Course: ");
                    String course = sc.next();

                    
                    s.setName(name);
                    s.setAge(age);
                    s.setCourse(course);
                    System.out.println(s.getName());
                    System.out.println(s.getAge());
                    System.out.println(s.getCourse());
                   
                    break;

                case 2:
                    
                    System.out.println(" Student Details --");
                    s.showDetails();
                    break;

                case 3:
                	 System.out.println(s.getName());
                     System.out.println(s.getAge());
                     System.out.println(s.getCourse());
                    break;
                    
                case 4:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 4);
    }
}

