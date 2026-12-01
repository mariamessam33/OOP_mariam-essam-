/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication58;

/**
 *
 * @author STUDENT
 */
public class Manager extends Employee{
    private String department;

    public Manager( String name, double salary,String department) {
        super(name, salary);
        this.department = department;
    }
     protected void displayInfo (){
             System.out.println("Employee name :"+ name);
          System.out.println("Salary :"+ salary);
         System.out.println("Department :"+ department );
     }
     public String getDepartment(){
         return department;
     }
    
}
