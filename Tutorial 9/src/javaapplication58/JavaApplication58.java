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
public class JavaApplication58 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Employee emp = new Manager ("haneen ",50000,"IT");
      emp.displayInfo();
      if(emp instanceof Manager){
          Manager m=(Manager) emp;
          m.getDepartment();
      }
    }
    
}
