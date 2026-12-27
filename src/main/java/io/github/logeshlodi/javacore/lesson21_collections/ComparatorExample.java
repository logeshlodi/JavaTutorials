package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
 
class Employee{
    
    private String name;
    private int salary;
    private int age;
    
    public Employee(String name, int salary, int age){
        this.name = name;
        this.salary = salary;
        this.age = age;
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    
    public String toString(){
        return "(" + getName() + ", " + getAge() + ", " + getSalary() + ")";
    }
}
 
/*
 * To create custom comparator class, implement Comparator interface
 * and implement compareTo method. 
 */
 
/*
 * 1. this comparator will sort employee objects according to
 * their age.
 */
class EmployeeAgeComparator implements Comparator<Employee>{
    
    public int compare(Employee employee, Employee e2) {
        // Integer.compare instead of e1 - e2: subtraction can overflow for large or negative values.
        return Integer.compare(employee.getAge(), e2.getAge());
    }    
}
 
/*
 * 2. this comparator will sort employee objects according to
 * their salary.
 */
class EmployeeSalaryComparator implements Comparator<Employee>{
    
    public int compare(Employee employee, Employee e2) {
        return Integer.compare(employee.getSalary(), e2.getSalary());
    }    
}
 
public class ComparatorExample {
    public static void main(String[] args) {
        
        //create some Employee objects
        ArrayList<Employee> listEmp = new ArrayList<Employee>();
        listEmp.add( new Employee("John", 98000, 40) );
        listEmp.add( new Employee("Mark", 67000, 42) );
        listEmp.add( new Employee("Oliver", 120000, 28) );
        
        //list without sorting
        System.out.println("Emp list without sorting");
        System.out.println( listEmp );
        
        //sort the list using age comparator
        Collections.sort( listEmp, new EmployeeAgeComparator() );
        
        System.out.println("Emp list after sorting by age");
        System.out.println(listEmp);
        
        //sort the list using salary comparator
        Collections.sort( listEmp, new EmployeeSalaryComparator() );
        
        System.out.println("Emp list after sorting by salary");
        System.out.println(listEmp);
 
    }
}