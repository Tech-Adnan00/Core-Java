package com.basic;
import java.util.Scanner;

class Member1 {
    String name;
    int age;
    String plan;

    Member1(String name, int age, String plan) {
        this.name = name;
        this.age = age;
        this.plan = plan;
    }

    void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Plan: " + plan);
    }
}

public class GymManagement2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Member[] members = new Member[10];
        int count = 0;

        while (true) {
            System.out.println("\n===== Gym Management System =====");
            System.out.println("1. Add Member");
            System.out.println("2. View All Members");
            System.out.println("3. Exit");
            System.out.println("4. Search Member by Name");
            System.out.println("5. Total Number of Members");
            System.out.println("6. Delete Last Member");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    if (count >= 10) {
                        System.out.println("Member limit reached!");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine(); // Clear buffer
                    System.out.print("Enter Plan (Gold/Silver/Platinum): ");
                    String plan = sc.nextLine();
                    members[count++] = new Member(name, age, plan);
                    System.out.println("Member added successfully.");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No members added yet.");
                    } else {
                        System.out.println("---- Member List ----");
                        for (int i = 0; i < count; i++) {
                            System.out.println("\nMember " + (i + 1) + ":");
                            members[i].showDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    return;

                case 4:
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (members[i].name.equalsIgnoreCase(searchName)) {
                            System.out.println("\nMember found:");
                            members[i].showDetails();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Member not found.");
                    }
                    break;

                case 5:
                    System.out.println("Total Members: " + count);
                    break;

                case 6:
                    if (count > 0) {
                        count--; // Just reduce count, array element will be ignored
                        System.out.println("Last member deleted.");
                    } else {
                        System.out.println("No members to delete.");
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
