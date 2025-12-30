package com.hashset;
import java.util.HashSet;
class Employee{
    int id;
    String name;
    Employee(int id, String name){
        this.id=id;
        this.name=name;
    }
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "'}";
    }
    
}
class Managment {
    public static void main(String[] args) {
        HashSet<Employee> employees=new HashSet<>(); 
        employees.add(new Employee(1, "Sameer"));
        employees.add(new Employee(2, "Khan"));
        employees.add(new Employee(1, "Sameer"));
        System.out.println(employees);
        
        
    }     
}
