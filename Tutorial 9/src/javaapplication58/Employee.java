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
public class Employee {
     protected String name ;
     protected double salary ;
      public Employee (String name , double salary){
          this.name=name;
          this.salary=salary;
      }
      protected void displayInfo(){
          System.out.println("Employee name :"+ name);
          System.out.println("Salary :"+ salary);
      }
     
    
}
